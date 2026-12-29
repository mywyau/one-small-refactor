"use client";

import Link from "next/link";
import { useRouter } from "next/navigation";
import { useEffect, useState } from "react";
import { matchesTerms, searchTerms } from "../../lib/topics.js";

const difficulties = ["Easy", "Medium", "Hard"];

function progressStatus(progress) {
  if (progress?.completed) return "completed";
  if (progress?.attempts) return "in-progress";
  return "not-started";
}

export default function QuestionList({
  title, questions, problemNumbers = false, exercisePath = "/exercises", scrollableTopics = false, progress = null,
}) {
  const router = useRouter();
  const [search, setSearch] = useState("");
  const [topic, setTopic] = useState("");
  const [difficulty, setDifficulty] = useState("");
  const [status, setStatus] = useState("");
  const tracksProgress = progress !== null;

  useEffect(() => {
    if (!tracksProgress) return;
    // Returning through browser history can restore an older question list.
    router.refresh();
    function refreshRestoredPage(event) {
      if (event.persisted) router.refresh();
    }
    window.addEventListener("pageshow", refreshRestoredPage);
    return () => window.removeEventListener("pageshow", refreshRestoredPage);
  }, [router, tracksProgress]);

  const topics = [...new Set(questions.map((question) => question.topic))];
  const terms = searchTerms(search);
  const completedCount = progress && Object.values(progress).filter(({ completed }) => completed).length;
  const matching = questions.filter((question) =>
    (!topic || question.topic === topic)
    && (!difficulty || question.difficulty === difficulty)
    && (!status || progressStatus(progress?.[question.id]) === status)
    && matchesTerms(`${question.title} ${question.topic} ${question.id}`, terms, problemNumbers ? question.number : undefined),
  );
  const groups = new Map();
  for (const question of matching) {
    const group = groups.get(question.topic);
    if (group) group.push(question);
    else groups.set(question.topic, [question]);
  }

  return (
    <main className="practice-home interview-page">
      <header className="topics-header">
        <h1>{title}</h1>
      </header>

      <div className="interview-filters">
        <label className="search-field">
          <span className="search-icon" aria-hidden="true" />
          <span className="sr-only">Search questions</span>
          <input type="search" placeholder={problemNumbers ? "Search by title or number…" : "Search questions…"} value={search} onChange={(event) => setSearch(event.target.value)} />
        </label>
        <select aria-label="Topic" value={topic} onChange={(event) => setTopic(event.target.value)}>
          <option value="">All topics</option>
          {topics.map((name) => <option key={name}>{name}</option>)}
        </select>
        <select aria-label="Difficulty" value={difficulty} onChange={(event) => setDifficulty(event.target.value)}>
          <option value="">All difficulties</option>
          {difficulties.map((name) => <option key={name}>{name}</option>)}
        </select>
        {progress && (
          <select aria-label="Progress" value={status} onChange={(event) => setStatus(event.target.value)}>
            <option value="">All progress</option>
            <option value="completed">Completed</option>
            <option value="in-progress">In progress</option>
            <option value="not-started">Not started</option>
          </select>
        )}
      </div>

      <p className="interview-question-count" role="status">
        {matching.length === questions.length ? `${questions.length} questions` : `${matching.length} of ${questions.length} questions`}
        {progress && ` · ${completedCount} completed`}
      </p>

      {matching.length === 0 ? <p className="topics-empty">No questions match your filters.</p> : null}

      <div className="interview-groups" data-scrollable={scrollableTopics || undefined}>
        {[...groups].map(([name, group]) => (
          <section className="panel interview-group" key={name}>
            <h2>{name}</h2>
            <ol>
              {group.map(({ id, title, topic, difficulty: level, number }) => {
                const attemptProgress = progress?.[id];
                return (
                  <li key={id} value={number}>
                    <Link href={{ pathname: exercisePath, query: { exercise: id, topic } }} prefetch={false}>
                      <span className="exercise-number" aria-hidden={!problemNumbers}>{problemNumbers ? `#${number}` : `${number}.`}</span>
                      <span className="interview-question-title">
                        {title}
                        {attemptProgress?.attempts > 0 && (
                          <span className="interview-question-progress" data-completed={attemptProgress.completed || undefined}>
                            {attemptProgress.completed ? "Completed" : "In progress"}
                            {" · "}{attemptProgress.attempts}{attemptProgress.attempts === 1 ? " attempt" : " attempts"}
                          </span>
                        )}
                      </span>
                      <span className="difficulty" data-difficulty={level.toLowerCase()}>{level}</span>
                    </Link>
                  </li>
                );
              })}
            </ol>
          </section>
        ))}
      </div>
    </main>
  );
}
