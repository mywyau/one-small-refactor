import { headers } from "next/headers";
import { canUseLocalRunner, getLeetCodeQuestions, getQuestionProgress } from "../../lib/practice.js";
import QuestionList from "../components/QuestionList.jsx";

export const dynamic = "force-dynamic";
export const metadata = { title: "LeetCode Top Interview 150" };

export default async function LeetCodePractice() {
  const [questions, requestHeaders] = await Promise.all([getLeetCodeQuestions(), headers()]);
  const progress = canUseLocalRunner(requestHeaders.get("host")) ? await getQuestionProgress(questions) : null;
  return (
    <QuestionList
      title="LeetCode Top Interview 150"
      questions={questions}
      exercisePath="/leetcode/exercises"
      problemNumbers
      scrollableTopics
      progress={progress}
    />
  );
}
