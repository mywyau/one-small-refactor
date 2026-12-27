import { getIndentation, getIndentUnit, syntaxTree } from "@codemirror/language";
import { countColumn, RangeSetBuilder } from "@codemirror/state";
import { Decoration, ViewPlugin } from "@codemirror/view";

function visibleIndentGuides(view) {
  const { state } = view;
  const unit = getIndentUnit(state);
  const guides = new RangeSetBuilder();
  let lastLine = 0;

  for (const { from, to } of view.visibleRanges) {
    for (let position = from; position <= to;) {
      const line = state.doc.lineAt(position);
      position = line.to + 1;
      if (line.number === lastLine) continue;
      lastLine = line.number;

      const leadingLength = /^[ \t]*/.exec(line.text)[0].length;
      let columns = countColumn(line.text, state.tabSize, leadingLength);
      if (leadingLength === line.text.length) {
        columns = Math.max(columns, getIndentation(state, line.from) ?? 0);
      }
      const width = columns - columns % unit;
      if (width === 0) continue;
      guides.add(line.from, line.from, Decoration.line({
        attributes: { class: "cm-indent-guides", style: `--indent-guide-step: ${unit}ch; --indent-guide-width: ${width}ch` },
      }));
    }
  }

  return guides.finish();
}

export const indentationGuides = ViewPlugin.fromClass(class {
  constructor(view) {
    this.decorations = visibleIndentGuides(view);
  }

  update(update) {
    if (update.docChanged || update.viewportChanged || syntaxTree(update.startState) !== syntaxTree(update.state)) {
      this.decorations = visibleIndentGuides(update.view);
    }
  }
}, { decorations: (plugin) => plugin.decorations });
