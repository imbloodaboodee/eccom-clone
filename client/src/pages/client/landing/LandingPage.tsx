import { categoryMock } from "@constants/mockData";
import Banner from "./components/Banner";
import CategoryCardRow from "./components/CategoryCardRow";
import ShopByCategory from "./components/ShopByCategory";
import BestSeller from "./components/BestSeller";
import Recommend from "./components/Recommend";

const LandingPage = () => {
  return (
    <div className="flex flex-col gap-14 mb-10">
      <Banner />
      <CategoryCardRow categories={categoryMock} />
      <ShopByCategory />
      <BestSeller />
      <Recommend />
    </div>
  );
};

export default LandingPage;
