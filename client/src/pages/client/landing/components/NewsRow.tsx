import NewsCard from "@components/NewsCard";
import { newsMock } from "@constants/mockData";

const NewsRow = () => {
  return (
    <div className="flex flex-col justify-center items-center gap-6 px-8">
      <p className="text-2xl font-bold">Our Latest News</p>
      <div className="flex gap-5 max-w-full">
        {newsMock.slice(0, 3).map((news, index) => {
          return <NewsCard news={news} key={index} />;
        })}
      </div>
    </div>
  );
};
export default NewsRow;
