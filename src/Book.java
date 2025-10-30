public class Book {
    // Khai báo các biến instance
    private String name;
    private Author[] authors; // Mảng các tác giả
    private double price;
    private int qty;

    // Constructor (1)
    public Book(String name, Author[] authors, double price) {
        this.name = name;
        this.authors = authors;
        this.price = price;
        this.qty = 0; // Giá trị mặc định
    }

    // Constructor (2)
    public Book(String name, Author[] authors, double price, int qty) {
        this.name = name;
        this.authors = authors;
        this.price = price;
        this.qty = qty;
    }

    // Các phương thức getter
    public String getName() {
        return name;
    }

    public Author[] getAuthors() {
        return authors;
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    // Các phương thức setter
    public void setPrice(double price) {
        this.price = price;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public String getAuthorNames() {
        String authorNames = "";
        for (int i = 0; i < authors.length; i++) {
            Author author = authors[i];
            authorNames += author.getName() + ", ";
        }
        if (authorNames.length() > 0) {
            authorNames = authorNames.substring(0, authorNames.length() - 2);
        }

        return authorNames;
    }

    @Override
    public String toString() {
        StringBuilder authorsStr = new StringBuilder();
        authorsStr.append("{");
        for (int i = 0; i < authors.length; i++) {
            authorsStr.append(authors[i].toString());
            if (i < authors.length - 1) {
                authorsStr.append(", ");
            }
        }
        authorsStr.append("}");

        return "Book[name=" + name + ", authors=" + authorsStr.toString() + ", price=" + price + ", qty=" + qty + "]";
    }
}