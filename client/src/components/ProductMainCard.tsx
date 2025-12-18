import type { IProduct } from "@type/product";
import { Rate } from "antd";
import { formatCurrency, getCountdown } from "@utils/common";
import { useEffect, useState } from "react";

interface ProductMainCardProps {
  product: IProduct;
}

const ProductMainCard: React.FC<ProductMainCardProps> = ({ product }) => {
  const [timeLeft, setTimeLeft] = useState(
    getCountdown(product.saleUntil as Date)
  );

  useEffect(() => {
    const timer = setInterval(() => {
      setTimeLeft(getCountdown(product.saleUntil as Date));
    }, 1000);

    return () => clearInterval(timer);
  }, []);

  return (
    <div className="product-card flex flex-col gap-3.5 max-w-56 relative cursor-pointer">
      {(product.salePercent || !product.stock) && (
        <p className="px-1.5 py-px text-xs text-white h-fit bg-danger-200 rounded-md absolute top-0 left-0 ml-1.5 mt-1.5">
          {product.salePercent ? "Sale" : !product.stock ? "Sold out" : ""}
        </p>
      )}
      {product.salePercent &&
        product.saleUntil &&
        ((timeLeft?.days ?? 0) > 0 ||
          (timeLeft?.hours ?? 0) > 0 ||
          (timeLeft?.minutes ?? 0) > 0 ||
          (timeLeft?.seconds ?? 0) > 0) && (
          <div className="flex w-full justify-center items-center gap-2 absolute top-56 -translate-y-full pb-4">
            <p className="min-w-7.5 flex justify-center items-center p-1.5 font-bold text-danger-200 text-xs rounded-md bg-light-red-bg border border-light-red-100">
              {timeLeft?.days}
            </p>
            <p className="min-w-7.5 flex justify-center items-center p-1.5 font-bold text-danger-200 text-xs rounded-md bg-light-red-bg border border-light-red-100">
              {timeLeft?.hours}
            </p>
            <p className="min-w-7.5 flex justify-center items-center p-1.5 font-bold text-danger-200 text-xs rounded-md bg-light-red-bg border border-light-red-100">
              {timeLeft?.minutes}
            </p>
            <p className="min-w-7.5 flex justify-center items-center p-1.5 font-bold text-danger-200 text-xs rounded-md bg-light-red-bg border border-light-red-100">
              {timeLeft?.seconds}
            </p>
          </div>
        )}
      <img
        className="w-56 h-56 rounded-xl border border-light-gray-200"
        src={product.image}
        alt=""
      />
      <div className="flex gap-2 flex-col">
        <p className="font-bold text-sm max-w-56">{product.name}</p>
        <div className="flex gap-1 items-center">
          <Rate allowHalf disabled defaultValue={product.rating.rating} />
          <p className="text-sm">{`(${product.rating.ratingCount})`}</p>
        </div>
        {!product.salePercent ? (
          <p className="text-base font-bold text-primary-100">
            {formatCurrency(product.price)}
          </p>
        ) : (
          <div className="flex gap-1.5">
            <p className="line-through">{formatCurrency(product.price)}</p>
            <p className="font-bold text-danger-200">
              {formatCurrency(
                product.price - (product.price * product.salePercent) / 100
              )}
            </p>
            <p className="font-bold text-white py-px px-1.5 rounded-md bg-primary-100 text-xs flex items-center">
              {product.salePercent}%
            </p>
          </div>
        )}
      </div>
      <button className="font-bold text-base bg-light-gray rounded-full h-10 flex items-center justify-center">
        Add to Cart
      </button>
    </div>
  );
};
export default ProductMainCard;
