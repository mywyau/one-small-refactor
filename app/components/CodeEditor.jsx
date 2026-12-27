"use client";

import { useEffect, useLayoutEffect, useRef, useState } from "react";
import { acceptCompletion } from "@codemirror/autocomplete";
import { defaultKeymap, indentSelection, indentWithTab } from "@codemirror/commands";
import { java } from "@codemirror/lang-java";
import { javascript } from "@codemirror/lang-javascript";
import { python } from "@codemirror/lang-python";
import { forceParsing, HighlightStyle, indentRange, indentService, indentUnit, StreamLanguage, syntaxHighlighting, syntaxTree } from "@codemirror/language";
import { scala } from "@codemirror/legacy-modes/mode/clike";
import { go } from "@codemirror/legacy-modes/mode/go";
import { Compartment, EditorState, Prec } from "@codemirror/state";
import { drawSelection, EditorView, keymap, lineNumbers } from "@codemirror/view";
import { tags } from "@lezer/highlight";
import { basicSetup } from "codemirror";
import { indentationGuides } from "./indent-guides.js";
import { javaAssist } from "./java-assist.js";

const editorLanguages = {
  java,
  javascript,
  python,
  scala: () => StreamLanguage.define(scala),
  typescript: () => javascript({ typescript: true }),
  go: () => StreamLanguage.define(go),
};

const indentation = { java: "    ", javascript: "  ", python: "    ", scala: "  ", typescript: "  ", go: "\t" };
const preserveJavaTextBlocks = indentService.of((context, position) => {
  if (syntaxTree(context.state).resolveInner(position, 1).name === "TextBlock") return null;
});

const codeHighlighting = syntaxHighlighting(HighlightStyle.define([
  { tag: [tags.keyword, tags.modifier], class: "syntax-keyword" },
  { tag: [tags.typeName, tags.className, tags.namespace], class: "syntax-type" },
  { tag: tags.function(tags.variableName), class: "syntax-method" },
  { tag: [tags.string, tags.character], class: "syntax-string" },
  { tag: [tags.number, tags.bool, tags.null], class: "syntax-literal" },
  { tag: tags.comment, class: "syntax-comment" },
]));

function codePresentation(language) {
  return [
    editorLanguages[language](),
    codeHighlighting,
    drawSelection({ cursorBlinkRate: 0 }),
    EditorView.lineWrapping,
    EditorState.tabSize.of(4),
    indentUnit.of(indentation[language]),
    language === "java" ? preserveJavaTextBlocks : [],
    indentationGuides,
  ];
}

function editability(readOnly) {
  return [
    EditorState.readOnly.of(readOnly),
    EditorView.editable.of(!readOnly),
    EditorView.contentAttributes.of({ "aria-readonly": String(readOnly) }),
  ];
}

function reindent(view) {
  if (view.state.readOnly) return false;
  const { doc, selection } = view.state;
  const wholeFile = selection.ranges.every((range) => range.empty);
  const end = wholeFile ? doc.length : doc.lineAt(selection.ranges.at(-1).to).to;
  if (!forceParsing(view, end, 250)) return false;

  if (!wholeFile) return indentSelection(view);
  const changes = indentRange(view.state, 0, doc.length);
  if (!changes.empty) view.dispatch({ changes, userEvent: "indent" });
  return true;
}

const reindentShortcut = Prec.high(EditorView.domEventHandlers({
  keydown(event, view) {
    // macOS can report a symbol in event.key when Option and Shift are held.
    if (event.isComposing || !event.altKey || !event.shiftKey || event.ctrlKey || event.metaKey
        || (event.code !== "KeyF" && event.key.toLowerCase() !== "f")) return false;
    if (view.state.readOnly) return false;
    reindent(view);
    return true;
  },
}));

export function ReadOnlyCode({ code, language, label }) {
  const host = useRef(null);

  useEffect(() => {
    const editor = new EditorView({
      parent: host.current,
      doc: code,
      extensions: [
        lineNumbers(),
        keymap.of(defaultKeymap),
        codePresentation(language),
        editability(true),
        EditorView.contentAttributes.of({ "aria-label": label, tabindex: "0" }),
      ],
    });
    return () => editor.destroy();
  }, [code, language, label]);

  return <div className="code-editor" ref={host} />;
}

export default function CodeEditor({ exerciseId, language, sourceFile, initialCode, readOnly, javaAssistance, onChange, onSave, onRun }) {
  const host = useRef(null);
  const view = useRef(null);
  const callbacks = useRef({ onChange, onSave, onRun, readOnly });
  const [source] = useState(() => initialCode);
  const [access] = useState(() => new Compartment());
  const [position, setPosition] = useState("Ln 1, Col 1");
  const [assistUnavailable, setAssistUnavailable] = useState(false);
  // The Scala stream mode does not model Scala 3's significant indentation.
  const canReindent = language !== "scala";
  const macKeyboard = typeof navigator !== "undefined" && /mac/i.test(navigator.userAgentData?.platform ?? navigator.platform);

  useLayoutEffect(() => {
    callbacks.current = { onChange, onSave, onRun, readOnly };
  }, [onChange, onSave, onRun, readOnly]);

  useEffect(() => {
    const lineBreak = source.includes("\r\n") ? "\r\n" : "\n";
    const assist = javaAssistance && language === "java" ? javaAssist(exerciseId, setAssistUnavailable) : null;
    const editor = new EditorView({
      parent: host.current,
      doc: source,
      extensions: [
        basicSetup,
        codePresentation(language),
        assist?.extensions ?? [],
        canReindent ? reindentShortcut : [],
        access.of(editability(callbacks.current.readOnly)),
        EditorView.contentAttributes.of(({ state }) => ({
          "data-has-selection": String(state.selection.ranges.some((range) => !range.empty)),
        })),
        EditorView.contentAttributes.of({
          "aria-label": "Edit " + sourceFile,
          "aria-describedby": "editor-keyboard-help",
          ...(canReindent ? { "aria-keyshortcuts": "Alt+Shift+F" } : {}),
          autocapitalize: "off",
          autocomplete: "off",
          tabindex: "0",
        }),
        Prec.high(keymap.of([
          { key: "Mod-s", run: () => {
            if (!callbacks.current.onSave) return false;
            callbacks.current.onSave();
            return true;
          } },
          { key: "Mod-Enter", run: () => {
            if (!callbacks.current.onRun) return false;
            callbacks.current.onRun();
            return true;
          } },
          { key: "Tab", run: acceptCompletion },
          indentWithTab,
        ])),
        EditorView.updateListener.of((update) => {
          if (update.docChanged) {
            const doc = update.state.doc;
            callbacks.current.onChange(doc.sliceString(0, doc.length, lineBreak));
          }
          if (update.docChanged || update.selectionSet) {
            const cursor = update.state.selection.main.head;
            const line = update.state.doc.lineAt(cursor);
            setPosition("Ln " + line.number + ", Col " + (cursor - line.from + 1));
          }
        }),
      ],
    });
    view.current = editor;
    return () => {
      view.current = null;
      assist?.dispose();
      editor.destroy();
    };
  }, [access, canReindent, exerciseId, javaAssistance, language, source, sourceFile]);

  useEffect(() => {
    view.current?.dispatch({ effects: access.reconfigure(editability(readOnly)) });
  }, [access, readOnly]);

  return (
    <>
      <div className="code-editor" ref={host} />
      <div className="code-status">
        <span>{assistUnavailable ? position + " · Live Java checks unavailable" : position}</span>
        <div className="code-status-actions">
          {canReindent ? (
            <span className="code-reindent-control">
              <button className="code-reindent-link" type="button" disabled={readOnly}
                title="Reindent the selection or the entire file" aria-keyshortcuts="Alt+Shift+F"
                onClick={() => {
                  const editor = view.current;
                  if (editor && reindent(editor)) editor.focus();
                }}>
                Reindent
              </button>
              <kbd aria-hidden="true">{macKeyboard ? "Option+Shift+F" : "Alt+Shift+F"}</kbd>
            </span>
          ) : null}
          <span id="editor-keyboard-help">Esc then Tab to leave the editor</span>
        </div>
      </div>
    </>
  );
}
