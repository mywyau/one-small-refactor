import { getInterviewQuestions } from "../../../lib/interview-practice.js";
import { getCatalog } from "../../../lib/practice.js";
import QuestionList from "./QuestionList.jsx";

export const dynamic = "force-dynamic";
export const metadata = { title: "FAANG interview practice" };

export default async function FaangPractice() {
  return <QuestionList questions={getInterviewQuestions(await getCatalog())} />;
}
