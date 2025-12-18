import { CategoryImg, ProductImage } from "@assets/index";
import type { IBanner } from "@type/banner";
import type { ICategory } from "@type/category";
import type { INews } from "@type/news";
import type { IProduct } from "@type/product";

export const categoryMock: ICategory[] = [
  {
    id: 1,
    name: "Vegetables",
    icon: CategoryImg,
  },
  {
    id: 2,
    name: "Cream",
    icon: CategoryImg,
  },
  {
    id: 3,
    name: "Milk Items",
    icon: CategoryImg,
  },
  {
    id: 4,
    name: "Fruits",
    icon: CategoryImg,
  },
  {
    id: 5,
    name: "Healthy Food",
    icon: CategoryImg,
  },
  {
    id: 6,
    name: "Spices",
    icon: CategoryImg,
  },
  {
    id: 7,
    name: "Snack",
    icon: CategoryImg,
  },
];
export const bannerMock: IBanner[] = [
  {
    id: 1,
    imageLink: "https://picsum.photos/200/300",
    smallText: "Get Flat 25% Discount!",
    mainText: "100% Natural & Organic Potato Chips",
    buttonText: "Buy it Now",
  },
  {
    id: 2,
    imageLink: "https://picsum.photos/200/300",
    smallText: "Get Flat 30% Discount!",
    mainText: "100% Natural & Organic Potato Chips",
    buttonText: "Buy it Now",
  },
  {
    id: 3,
    imageLink: "https://picsum.photos/200/300",
    smallText: "Get Flat 35% Discount!",
    mainText: "100% Natural & Organic Potato Chips",
    buttonText: "Buy it Now",
  },
];

export const productMock: IProduct[] = [
  {
    id: 1,
    name: "Vplab Protein Cookies Choco Chips (Pack of 6)",
    price: 40000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 1,
  },
  {
    id: 2,
    name: "Multi Millet Strawberry Pancake Back & Go",
    price: 20000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 1,
  },
  {
    id: 3,
    name: "Vplab Protein Cookies Choco Chips (Pack of 6)",
    price: 50000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 1,
  },
  {
    id: 4,
    name: "Milky Mist Mango Fruit Yogurt 100g (Cup)",
    price: 40000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 0,
  },
  {
    id: 5,
    name: "Monterra Jumbo California Walnuts in Shell 1 kg",
    price: 30000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 1,
    salePercent: 10,
    saleUntil: new Date("2026-12-11T07:34:08.057Z"),
  },
];
export const saleProductMock: IProduct[] = [
  {
    id: 1,
    name: "Vplab Protein Cookies Choco Chips (Pack of 6)",
    price: 40000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 1,
    salePercent: 20,
    saleUntil: new Date("2026-12-11T07:34:08.057Z"),
  },
  {
    id: 2,
    name: "Multi Millet Strawberry Pancake Back & Go",
    price: 20000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 1,
    salePercent: 10,
    saleUntil: new Date("2026-12-11T07:34:08.057Z"),
  },
  {
    id: 3,
    name: "Vplab Protein Cookies Choco Chips (Pack of 6)",
    price: 50000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 1,
    salePercent: 30,
    saleUntil: new Date("2026-12-11T07:34:08.057Z"),
  },
  {
    id: 4,
    name: "Milky Mist Mango Fruit Yogurt 100g (Cup)",
    price: 40000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 0,
    salePercent: 35,
    saleUntil: new Date("2026-12-11T07:34:08.057Z"),
  },
  {
    id: 5,
    name: "Monterra Jumbo California Walnuts in Shell 1 kg",
    price: 30000,
    rating: { rating: 4, ratingCount: 10 },
    image: ProductImage,
    stock: 1,
    salePercent: 10,
    saleUntil: new Date("2026-12-11T07:34:08.057Z"),
  },
];

export const newsMock: INews[] = [
  {
    id: 1,
    title: "9 Content Marketing Trends and Ideas to Increase Traffic",
    author: "Huy Tran Quang",
    image: "https://picsum.photos/200/300",
    datePublish: new Date(),
  },
  {
    id: 2,
    title: "9 Content Marketing Trends and Ideas to Increase Traffic",
    author: "Huy Tran Quang",
    image: "https://picsum.photos/200/300",

    datePublish: new Date(),
  },
  {
    id: 3,
    title: "9 Content Marketing Trends and Ideas to Increase Traffic",
    author: "Huy Tran Quang",
    image: "https://picsum.photos/200/300",
    datePublish: new Date(),
  },
];
