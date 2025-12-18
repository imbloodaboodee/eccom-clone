import { bannerMock } from "@constants/mockData";
import { Carousel } from "antd";

const Banner = () => {
  return (
    <div>
      <Carousel>
        {bannerMock.map((banner) => {
          return (
            <div
              className="flex relative justify-center items-center"
              key={banner.id}
            >
              <div className="absolute flex items-center h-full w-full justify-center">
                <div className="flex gap-3 flex-col  w-full max-w-5xl px-8">
                  <p className="text-base max-w-md">{banner.smallText}</p>
                  <p className="font-bold text-5xl max-w-md">
                    {banner.mainText}
                  </p>
                  <button className="py-3 mt-2.5 rounded-full bg-primary-100 text-white px-8 w-fit">
                    {banner.buttonText}
                  </button>
                </div>
              </div>
              <img
                className="w-full h-[500px] object-cover"
                src={banner.imageLink}
              />
            </div>
          );
        })}
      </Carousel>
    </div>
  );
};
export default Banner;
