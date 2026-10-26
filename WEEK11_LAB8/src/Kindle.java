public class Kindle {

    // Class data members

    int pageCount;
    int currentPage;

    public Kindle() {
        this.pageCount = 0;
        this.currentPage = 0;
    }

    public Kindle(int numberOfPages) {
        this.pageCount = numberOfPages;
        this.currentPage = 1;
    }

    public String toString() {
        //return String.format("Page %3d of %3d.", currentPage, pageCount);
        return "Page "+currentPage+" of "+pageCount+".";
    }


    public void turnPages(int numberOfPages) {
        int requestedPage = currentPage + numberOfPages;

        if (requestedPage > pageCount) {
            System.out.println("You were on : " + this);
            System.out.println("Turning " + numberOfPages + " would take you past the last page.");

            currentPage = pageCount;

            System.out.println("You are now on : " + this);

        } else {
            currentPage = requestedPage;
        }
    }

    public void turnPages() {
        turnPages(1);
    }
}
