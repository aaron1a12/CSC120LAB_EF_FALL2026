public class Kindle {
    int pageCount;
    int currentPage;

    public Kindle(int numberOfPages) {
        pageCount = numberOfPages;
        currentPage = 1;
    }

    public String toString() {
        return "Kindle book";
    }
}
