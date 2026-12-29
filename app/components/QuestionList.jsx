"use client";

import Link from "next/link";
import { useState } from "react";
import { matchesTerms, searchTerms } from "../../lib/topics.js";

const difficulties = ["Easy", "Medium", "Hard"];

export default function QuestionList({ title, questions, problemNumbers = false, exercisePath = "/exercises", scrollableTopics = false }) {
  const [search, setSearch] = useState("");
  const [topic, setTopic] = useState("");
  const [difficulty, setDifficulty] = useState("");
  const topics = [...new Set(questions.map((question) => question.topic))];
  const terms = searchTerms(search);
  const matching = questions.filter((question) =>
    (!topic || question.topic === topic)
    && (!difficulty || question.difficulty === difficulty)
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
      </div>

      <p className="interview-question-count" role="status">
        {matching.length === questions.length ? `${questions.length} questions` : `${matching.length} of ${questions.length} questions`}
      </p>

      {matching.length === 0 ? <p className="topics-empty">No questions match your filters.</p> : null}

      <div className="interview-groups" data-scrollable={scrollableTopics || undefined}>
        {[...groups].map(([name, group]) => (
          <section className="panel interview-group" key={name}>
            <h2>{name}</h2>
            <ol>
              {group.map(({ id, title, topic, difficulty: level, number }) => (
                <li key={id} value={number}>
                  <Link href={{ pathname: exercisePath, query: { exercise: id, topic } }} prefetch={false}>
                    <span className="exercise-number" aria-hidden={!problemNumbers}>{problemNumbers ? `#${number}` : `${number}.`}</span>
                    <span className="interview-question-title">{title}</span>
                    <span className="difficulty" data-difficulty={level.toLowerCase()}>{level}</span>
                  </Link>
                </li>
              ))}
            </ol>
          </section>
        ))}
      </div>
    </main>
  );
}
