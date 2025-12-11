export const formatCurrency = (value: number | string): string => {
  if (value === null || value === undefined) return "0 ₫";

  const num = Number(value);
  if (isNaN(num)) return "0 ₫";

  return num.toLocaleString("vi-VN") + " ₫";
};

export const getCountdown = (deadline: Date) => {
  if (deadline) {
    const now = new Date().getTime();
    const dl = deadline.getTime();

    let diff = dl - now;
    if (diff < 0) diff = 0; // không về số âm

    const days = Math.floor(diff / (1000 * 60 * 60 * 24));
    const hours = Math.floor((diff % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60));
    const minutes = Math.floor((diff % (1000 * 60 * 60)) / (1000 * 60));
    const seconds = Math.floor((diff % (1000 * 60)) / 1000);

    return { days, hours, minutes, seconds };
  }
};
