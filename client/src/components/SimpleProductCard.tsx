import type { IProduct } from "@type/product";
import { Rate } from "antd";
import { formatCurrency } from "@utils/common";

interface SimpleProductCardProps {
  product: IProduct;
}

const SimpleProductCard: React.FC<SimpleProductCardProps> = ({ product }) => {

  return (
    <div className="product-card flex gap-3.5  relative cursor-pointer">
      <img
        className="w-28 h-28 rounded-xl border border-light-gray-200"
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
    </div>
  );
};
export default SimpleProductCard;
