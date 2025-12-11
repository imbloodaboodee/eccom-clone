import CategoryIcon from "@icons/CategoryIcon";
import DropdownIcon from "@icons/DropdownIcon";
import NavigationItem from "./NavigationItem";
import { Link } from "react-router-dom";

const NavigationBar = () => {
  return (
    <div className="w-full bg-primary-200">
      <div className=" w-full h-16 flex items-center justify-between max-w-5xl mx-auto">
        <div className="flex justify-between items-center bg-secondary-100 rounded-full w-3xs h-11 px-4 cursor-pointer">
          <div className="flex gap-4 items-center">
            <CategoryIcon />
            <p className="text-sm font-bold">Shop by Categories</p>
          </div>
          <DropdownIcon />
        </div>
        <div className="flex gap-10">
          <Link to="/" className="text-white font-bold">
            Home
          </Link>
          <NavigationItem text="Shop" />
          <NavigationItem text="Special" tagColor="green" tag="SALE" />
          <NavigationItem text="Top Deals" />
          <NavigationItem text="Categories" tagColor="red" tag="HOT" />
          <NavigationItem text="Blog" />
        </div>
      </div>
    </div>
  );
};

export default NavigationBar;
