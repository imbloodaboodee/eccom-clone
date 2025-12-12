import AccountIcon from "@icons/AccountIcon";
import DropdownIcon from "@icons/DropdownIcon";
import FresholicIcon from "@icons/FresholicIcon";
import SearchBar from "./SearchBar";
import HelpIcon from "@icons/HelpIcon";
import { Link } from "react-router-dom";
import CartIcon from "@icons/CartIcon";
import NavigationBar from "./NavigationBar";
import { useScrollDirection } from "@hooks/useScrollDirection";

const Header = () => {
  const scrollDirection = useScrollDirection();

  return (
    <div className="sticky top-0 w-full left-0 z-100">
      <div
        className={`bg-gray-bg ${scrollDirection == "down" ? "hidden" : ""}`}
      >
        <div className="py-3.5 px-5 flex justify-between max-w-7xl mx-auto">
          <p className="text-sm">
            Save up to 20% on all Toys & Accessories with “FLAT26OFF” code
          </p>
          <div className="flex gap-6">
            <div className="flex justify-between items-center w-20">
              <p className="text-sm">English</p>
              <DropdownIcon />
            </div>
            <div className="flex items-center w-28 justify-between">
              <AccountIcon />
              <p className="text-sm">My Account</p>
              <DropdownIcon />
            </div>
          </div>
        </div>
      </div>
      <div className={`bg-white ${scrollDirection == "down" ? "hidden" : ""}`}>
        <div className="flex justify-between px-7 max-w-7xl mx-auto">
          <div className="flex gap-12 py-7 items-center">
            <FresholicIcon />
            <SearchBar />
          </div>
          <div className="flex py-7 gap-9">
            <Link to={"/helpdesk"} className="flex gap-1.5 items-center">
              <HelpIcon />
              <p className="font-bold">Helpdesk</p>
            </Link>
            <Link to={"/cart"} className="flex gap-1.5 items-center">
              <CartIcon />
              <div className="flex flex-col justify-start">
                <div className="flex items-center justify-center gap-2">
                  <p className="text-sm">Cart</p>
                  <p className="bg-primary-100 rounded-full w-5 h-5 flex items-center justify-center text-white text-sm">
                    0
                  </p>
                </div>
                <p className="font-bold text-start">$0.00</p>
              </div>
            </Link>
          </div>
        </div>
      </div>
      <NavigationBar />
    </div>
  );
};

export default Header;
