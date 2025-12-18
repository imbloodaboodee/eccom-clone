import SimpleProductCard from "@components/SimpleProductCard";
import { saleProductMock } from "@constants/mockData";

const Recommend = () => {
  return (
    <div className="flex flex-col justify-center items-center gap-6 px-8">
      <p className="text-2xl font-bold">Don't Miss Our Products</p>
      <div className="grid grid-cols-3 gap-5 max-w-full w-7xl">
        {saleProductMock.slice(0, 9).map((product, index) => {
          return <SimpleProductCard product={product} key={index} />;
        })}
      </div>
      <button className="font-bold text-sm bg-primary-100 py-2.5 px-5 text-white rounded-full">
        View all
      </button>
    </div>
  );
};
export default Recommend;
