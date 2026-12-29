import { getLeetCodeQuestions } from "../../lib/practice.js";
import QuestionList from "../components/QuestionList.jsx";

export const dynamic = "force-dynamic";
export const metadata = { title: "LeetCode Top Interview 150" };

export default async function LeetCodePractice() {
  return <QuestionList title="LeetCode Top Interview 150" questions={await getLeetCodeQuestions()} exercisePath="/leetcode/exercises" problemNumbers scrollableTopics />;
}
