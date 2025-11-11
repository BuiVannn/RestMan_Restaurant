package buivan.pttk.model;
import java.util.Date;

public class Dish {
    private int id;
    private String name;
    private double price;
    private String size;
    private String category;
    private String imageUrl;
    private String description;
    private String status;
    private Date createdAt;
    private Date updatedAt;

    public Dish() {}

    public Dish(int id, String name, double price, String size, String category,
                String imageUrl, String description, String status, Date createdAt, Date updatedAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.size = size;
        this.category = category;
        this.imageUrl = imageUrl;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Dish{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}




//package buivan.pttk.model;
//import java.util.Date;
//
//public class Dish {
//    private int id;
//    private String name;
//    private double price;
//    private String size;
//    private String category;
//    private String imageUrl;
//    private String description;
//    private Date createdAt;
//    private Date updatedAt;
//
//    public Dish() {}
//
//    public Dish(int id, String name, double price, String size, String category,
//                String imageUrl, String description, Date createdAt, Date updatedAt) {
//        this.id = id;
//        this.name = name;
//        this.price = price;
//        this.size = size;
//        this.category = category;
//        this.imageUrl = imageUrl;
//        this.description = description;
//        this.createdAt = createdAt;
//        this.updatedAt = updatedAt;
//    }
//
//    // Getters and Setters
//    public int getId() { return id; }
//    public void setId(int id) { this.id = id; }
//
//    public String getName() { return name; }
//    public void setName(String name) { this.name = name; }
//
//    public double getPrice() { return price; }
//    public void setPrice(double price) { this.price = price; }
//
//    public String getSize() { return size; }
//    public void setSize(String size) { this.size = size; }
//
//    public String getCategory() { return category; }
//    public void setCategory(String category) { this.category = category; }
//
//    public String getImageUrl() { return imageUrl; }
//    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
//
//    public String getDescription() { return description; }
//    public void setDescription(String description) { this.description = description; }
//
//    public Date getCreatedAt() { return createdAt; }
//    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
//
//    public Date getUpdatedAt() { return updatedAt; }
//    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }
//
//    @Override
//    public String toString() {
//        return "Dish{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", price=" + price +
//                ", category='" + category + '\'' +
//                '}';
//    }
//}
//
