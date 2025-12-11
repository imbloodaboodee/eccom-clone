import { categoryMock } from "@constants/mockData";
import Banner from "./components/Banner";
import CategoryCardRow from "./components/CategoryCardRow";

const LandingPage = () => {
  return (
    <div className="">
      <Banner />
      <CategoryCardRow categories={categoryMock} />
    </div>
  );
};

export default LandingPage;
