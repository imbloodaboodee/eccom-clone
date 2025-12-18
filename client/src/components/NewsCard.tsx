import type { INews } from "@type/news";
import { Link } from "react-router-dom";

interface NewsCardProps {
  news: INews;
}

const NewsCard: React.FC<NewsCardProps> = ({ news }) => {
  return (
    <div className="product-card flex flex-col gap-3.5 max-w-[400px] relative cursor-pointer">
      <img
        className="w-[400px] h-60 rounded-xl border border-light-gray-200"
        src={news.image}
        alt=""
      />
      <div className="flex gap-2 flex-col">
        <div className="flex items-center justify-start gap-3.5">
          <p>{news.datePublish.toLocaleDateString()}</p>
          <p>•</p>
          <p>{news.author}</p>
        </div>
        <p className="font-bold text-lg max-w-56">{news.title}</p>
      </div>
      <Link className="underline" to={`/news/${news.id}`}>
        Read more
      </Link>
    </div>
  );
};
export default NewsCard;
