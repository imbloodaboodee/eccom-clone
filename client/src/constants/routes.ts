import LandingPage from "@pages/client/landing/LandingPage";
import { RoleEnum, type RouterType } from "../type/common";
import HomeLayout from "@components/layouts/HomeLayout";

export const rootPath = {
  home: {
    index: "/",
  },
};
export const routers: RouterType[]=[
    {  
      role: RoleEnum.ADMIN,
      path: rootPath.home.index,
      name: "Home",
      element: LandingPage,
      layout: HomeLayout,
    }
]