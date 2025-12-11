import type { ICategory } from "@type/category";

interface CategoryCardProps {
  categories: ICategory[];
}

const CategoryCardRow: React.FC<CategoryCardProps> = ({ categories }) => {
  const bgColor = [
    "bg-light-orange",
    "bg-light-red",
    "bg-light-green",
    "bg-light-blue",
  ];

  return (
    <div className="flex flex-col gap-6 justify-center items-center px-8 w-full">
      <p className="text-2xl font-bold">Top Categories</p>

      <div className="flex gap-5 justify-center items-center max-w-full">
        {categories.map((category, index) => {
          const colorIndex = index % bgColor.length;
          return (
            <div
              key={category.id}
              className={`flex flex-col h-28 w-40 items-center justify-center rounded-xl cursor-pointer gap-4 ${bgColor[colorIndex]}`}
            >
              <img src={category.icon} />
              <p className="text-sm font-bold">{category.name}</p>
            </div>
          );
        })}
      </div>
    </div>
  );
};
export default CategoryCardRow;
