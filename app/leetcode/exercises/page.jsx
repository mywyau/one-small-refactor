import { headers } from "next/headers";
import { selectLanguage } from "../../../lib/languages.js";
import { canUseLocalRunner, getExercise, getLeetCodeQuestions, getQuestionProgress, hostedPracticeEnabled } from "../../../lib/practice.js";
import PracticeWorkspace from "../../components/PracticeWorkspace.jsx";

export const dynamic = "force-dynamic";
export const metadata = { title: "LeetCode exercises" };

export default async function LeetCodeExercises({ searchParams }) {
  const [questions, query, requestHeaders] = await Promise.all([getLeetCodeQuestions(), searchParams, headers()]);
  const picked = questions.find(({ id, variants }) => id === query.exercise || Object.values(variants).includes(query.exercise));
  const initial = picked ?? questions.find(({ topic }) => topic === query.topic) ?? questions[0];
  if (!initial) return <main className="empty-workspace">No LeetCode exercises found.</main>;

  const byTopic = new Map();
  for (const question of questions) {
    if (!byTopic.has(question.topic)) byTopic.set(question.topic, []);
    byTopic.get(question.topic).push(question);
  }
  const linkedLanguage = Object.keys(initial.variants).find((language) => initial.variants[language] === query.exercise);
  const language = selectLanguage(initial, query.language ?? linkedLanguage);
  const localRunner = canUseLocalRunner(requestHeaders.get("host"));
  const [initialExercise, progress] = await Promise.all([
    getExercise(initial.variants[language], null, { includeAttempts: localRunner }),
    localRunner ? getQuestionProgress(questions) : null,
  ]);

  return (
    <PracticeWorkspace
      groups={[...byTopic].map(([label, exercises]) => ({ label, exercises }))}
      initial={initial}
      initialExercise={initialExercise}
      localRunner={localRunner}
      hostedPractice={!localRunner && hostedPracticeEnabled()}
      libraryTitle="LeetCode"
      libraryLink={{ href: "/leetcode", label: "All LeetCode problems" }}
      initialCompletedVariants={progress && Object.values(progress).flatMap(({ completedVariants }) => completedVariants)}
    />
  );
}
