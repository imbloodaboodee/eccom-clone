import { routers } from "@constants/routes";
import { Route, Routes } from "react-router-dom";

const Routers: React.FC = () => {
  return (
    <Routes>
      {routers.map((router) => {
        const Element = router.element;

        if (router.layout) {
          const Layout = router.layout;

          return (
            <Route
              key={router.name}
              path={router.path}
              element={
                <Layout>
                  <Element />
                </Layout>
              }
            />
          );
        }

        return (
          <Route key={router.name} path={router.path} element={<Element />} />
        );
      })}
    </Routes>
  );
};

export default Routers;
