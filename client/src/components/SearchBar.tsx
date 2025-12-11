const SearchBar = () => {
  return (
    <div className="flex">
      <input
        placeholder="Search for items..."
        className="placeholder:text-black px-4 outline-none border-2 border-primary-100 focus:border-primary-100 h-10 rounded-l-full w-lg"
      />
      <button className="bg-primary-100 text-white h-10 rounded-l-none rounded-r-full cursor-pointer px-5 font-bold text-base">
        Search
      </button>
    </div>
  );
};
export default SearchBar;
