package buivan.pttk.model;

public class InventoryStaff {
    private int userId;

    private User user;

    public InventoryStaff() {}

    public InventoryStaff(int userId) {
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}


//package buivan.pttk.model;
//
//public class InventoryStaff {
//    private int userId;
//
//    public InventoryStaff() {};
//
//    public InventoryStaff(int userId) {
//        this.userId = userId;
//    };
//    public int getUserId() {
//        return userId;
//    }
//    public void setUserId (int id) {
//        this.userId = id;
//    }
//}
