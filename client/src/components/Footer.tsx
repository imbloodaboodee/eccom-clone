import { categoryMock } from "@constants/mockData";
import ATMIcon from "@icons/ATMIcon";
import FacebookIcon from "@icons/FacebookIcon";
import InstagramIcon from "@icons/InstagramIcon";
import MailIcon from "@icons/MailIcon";
import PinterestIcon from "@icons/PinterestIcon";
import TwitterIcon from "@icons/TwitterIcon";
import { Link } from "react-router-dom";

const Footer = () => {
  return (
    <div className="w-full bg-primary-200 mt-auto">
      <div className=" h-72 flex max-w-7xl mx-auto py-12 px-8">
        <div className="flex gap-2.5 flex-col w-1/4 border-r border-r-[rgba(0,0,0,0.1)]">
          <p className="text-white text-2xl">FRESHOLIC</p>
          <div className="flex">
            <MailIcon />
            <p className="text-white text-sm">fresholic@gmail.com</p>
          </div>
        </div>
        <div className="flex w-3/4 justify-evenly">
          <div className="flex flex-col gap-5">
            <p className="text-white text-xl font-bold">Policy</p>
            <div className="flex flex-col gap-3.5">
              <Link to={"/info"} className="text-white text-sm font-bold">
                Information
              </Link>
              <Link to={"/privacy"} className="text-white text-sm font-bold">
                Privacy
              </Link>
              <Link to={"/refund"} className="text-white text-sm font-bold">
                Refund
              </Link>
              <Link to={"/shipping"} className="text-white text-sm font-bold">
                Shipping
              </Link>
              <Link to={"/service"} className="text-white text-sm font-bold">
                Service
              </Link>
            </div>
          </div>
          <div className="flex flex-col gap-5">
            <p className="text-white text-xl font-bold">Quick links</p>
            <div className="flex flex-col gap-3.5">
              <Link to={"/brands"} className="text-white text-sm font-bold">
                Brands
              </Link>
              <Link to={"/helpdesk"} className="text-white text-sm font-bold">
                Helpdesk
              </Link>
              <Link to={"/faqs"} className="text-white text-sm font-bold">
                FAQs
              </Link>
              <Link to={"/wishlist"} className="text-white text-sm font-bold">
                Wishlist
              </Link>
              <Link to={"/my-account"} className="text-white text-sm font-bold">
                My Account
              </Link>
            </div>
          </div>
          <div className="flex flex-col gap-5">
            <p className="text-white text-xl font-bold">Collection</p>
            <div className="flex flex-col gap-3.5">
              {categoryMock.slice(0, 5).map((category) => {
                return (
                  <Link
                    key={category.id}
                    to={`/category/${category.id}`}
                    className="text-white text-sm font-bold"
                  >
                    {category.name}
                  </Link>
                );
              })}
            </div>
          </div>
        </div>
      </div>
      <div className="bg-white flex justify-between px-6 py-5">
        <p className="text-gray-text">
          © 2025, Fresholic Powered by BlackRise Themes
        </p>
        <div className="flex gap-7 items-center">
          <TwitterIcon />
          <FacebookIcon />
          <PinterestIcon />
          <InstagramIcon />
        </div>
        <ATMIcon />
      </div>
    </div>
  );
};
export default Footer;
