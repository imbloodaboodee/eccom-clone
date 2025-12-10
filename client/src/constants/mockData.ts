import type { IBanner } from "@type/banner";
import type { ICategory } from "@type/category";

export const categoryMock: ICategory[] = [
  {
    id: 1,
    name: "Vegetables",
  },
  {
    id: 2,
    name: "Cream",
  },
  {
    id: 3,
    name: "Milk Items",
  },
  {
    id: 4,
    name: "Fruits",
  },
  {
    id: 5,
    name: "Healthy Food",
  },
];
export const bannerMock: IBanner[] = [
  {
    id: 1,
    imageLink: "https://picsum.photos/200/300",
    smallText: "Get Flat 25% Discount!",
    mainText: "100% Natural & Organic Potato Chips",
  },
  {
    id: 2,
    imageLink: "https://picsum.photos/200/300",
    smallText: "Get Flat 30% Discount!",
    mainText: "100% Natural & Organic Potato Chips",
  },
  {
    id: 3,
    imageLink: "https://picsum.photos/200/300",
    smallText: "Get Flat 35% Discount!",
    mainText: "100% Natural & Organic Potato Chips",
  },
];
