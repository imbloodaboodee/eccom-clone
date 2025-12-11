import Footer from "@components/Footer";
import Header from "@components/Header";
import type { LayoutProps } from "@type/common";

const HomeLayout: React.FC<LayoutProps> = ({ children }) => {
  return (
    <div className="min-h-screen flex flex-col bg-white">
      <Header />
      <main className="">{children}</main>
      <Footer />
    </div>
  );
};
export default HomeLayout;
