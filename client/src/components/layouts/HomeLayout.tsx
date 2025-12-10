import Header from "@components/Header";
import type { LayoutProps } from "@type/common";

const HomeLayout: React.FC<LayoutProps> = ({ children }) => {
  return (
    <>
      <Header />
      {children}
    </>
  );
};
export default HomeLayout;
