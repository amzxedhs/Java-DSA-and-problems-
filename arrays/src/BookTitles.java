public class BookTitles {
    String title;
    double price;
    public static void main(String[] args) {
        BookTitles[] obj = new BookTitles[]{new BookTitles(),new BookTitles(),new BookTitles()};
        obj[0].title = "Java";
        obj[0].price = 350;
        obj[1].title = "Spring";
        obj[1].price = 450;
        obj[2].title = "Jsoup";
        obj[2].price = 550;
        double Average=0;
        for(BookTitles obj1:obj){
            Average+=obj1.price;
        }
        System.out.print("The title of the array is : ");
        for(BookTitles obj1:obj){
            System.out.print(obj1.title+" ");
        }
        System.out.println("The Average Price of the books are : "+Average);
    }
}
