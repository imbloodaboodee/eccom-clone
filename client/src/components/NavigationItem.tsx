import DropdownIcon from "@icons/DropdownIcon";

interface NavigationItemProps {
  tag?: string;
  text: string;
  tagColor?: "red" | "green";
}

const NavigationItem: React.FC<NavigationItemProps> = ({
  tag,
  text,
  tagColor = "green",
}) => {
  return (
    <div className="flex gap-2.5 items-center cursor-pointer">
      <div className="flex items-center gap-1">
        <p className="text-white font-bold">{text}</p>
        {tag && (
          <div
            className={`rounded-sm text-2xs h-fit w-fit px-1.5 py-0.5 ${
              tagColor == "red"
                ? "text-danger-100 bg-light-red-bg"
                : "bg-light-green-bg text-secondary-200"
            }`}
          >
            {tag}
          </div>
        )}
      </div>
      <DropdownIcon color="white" />
    </div>
  );
};

export default NavigationItem;
