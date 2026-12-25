package CafeShopManagementSystem;

public abstract class  user {


	    private String userId;
	    private String name;
	    private String phoneNumber;

	    public user(String userId, String name,
	                String phoneNumber) {

	        this.userId = userId;
	        this.name = name;
	        this.phoneNumber = phoneNumber;
	    }

	    public String getUserId() {
	        return userId;
	    }

	    public String getName() {
	        return name;
	    }

	    public String getPhoneNumber() {
	        return phoneNumber;
	    }

	    public abstract void displayRole();
	}