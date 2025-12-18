export interface INews {
  id: number | string;
  title: string;
  author?: string;
  image?: string;
  datePublish: Date;
}
