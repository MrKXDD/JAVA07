public class KidsMagazine extends Publication {
    private int rec_age;

    // Implement KidsMagazine.java
    public KidsMagazine() {
    }

    public KidsMagazine(int rec_age) {
        this.rec_age = rec_age;
    }

    public KidsMagazine(int rec_age, String publisher, int page_no, double price, String title) {
        super(publisher, page_no, price, title);
        this.rec_age = rec_age;
    }

    public int getRec_Age() {
        return rec_age;
    }

    @Override
    public String pubPrint() {
        return super.pubPrint() + "\nThis KidMagazine Recommended Age is " + rec_age;
    }
}