import type { ICategory } from "./category";
import type { ProductRating } from "./rating";

export interface IProduct {
  id: string | number;
  name: string;
  price: number;
  salePercent?: number;
  rating: ProductRating;
  image: string;
  stock: number;
  saleUntil?: Date;
  category?: ICategory
}
