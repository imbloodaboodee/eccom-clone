import ProductMainCard from "@components/ProductMainCard";
import { saleProductMock } from "@constants/mockData";

const BestSeller = () => {
  return (
    <div className="flex flex-col justify-center items-center gap-6 px-8">
      <p className="text-2xl font-bold">Best Selling Products</p>
      <div className="flex gap-5 max-w-full">
        {saleProductMock.slice(0, 5).map((product, index) => {
          return <ProductMainCard product={product} key={index} />;
        })}
      </div>
    </div>
  );
};
export default BestSeller;
