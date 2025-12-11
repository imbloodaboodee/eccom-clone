import ProductMainCard from "@components/ProductMainCard";
import { categoryMock, productMock } from "@constants/mockData";
import { useState } from "react";

const ShopByCategory = () => {
  const [categorySelect, setCategorySelect] = useState<number | string>(
    categoryMock[0].id
  );
  return (
    <div className="flex flex-col justify-center items-center gap-6 px-8">
      <p className="text-2xl font-bold">Shop by Categories</p>
      <div className="flex justify-center items-center gap-2.5">
        {categoryMock.map((category, index) => {
          return (
            <button
              onClick={() => setCategorySelect(category.id)}
              key={index}
              className={`flex items-center font-bold justify-center rounded-full py-2.5 px-5 ${
                category.id == categorySelect
                  ? "bg-secondary-100 text-white"
                  : "bg-light-gray"
              }`}
            >
              {category.name}
            </button>
          );
        })}
      </div>
      <div className="flex gap-5 max-w-full">
        {productMock.slice(0, 5).map((product, index) => {
          return <ProductMainCard product={product} key={index} />;
        })}
      </div>
    </div>
  );
};
export default ShopByCategory;
