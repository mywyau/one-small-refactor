import { getInterviewQuestions } from "../../../lib/interview-practice.js";
import { getCatalog } from "../../../lib/practice.js";
import QuestionList from "../../components/QuestionList.jsx";

export const dynamic = "force-dynamic";
export const metadata = { title: "FAANG interview practice" };

export default async function FaangPractice() {
  return <QuestionList title="FAANG interview practice" questions={getInterviewQuestions(await getCatalog())} />;
}
