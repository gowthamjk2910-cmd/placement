package oops;

class Mobilee{
	private String brand;
	private String model;
	private double price;
	//setter for brand
	public void setBrand(String brand) {
		this.brand=brand;
	}
	//getter for brand
	public String getBrand() {
		return brand;
	}
	public void setModel(String model) {
		this.model=model;
	}
	public String getModel() {
		return model;
	}
    public void setprice(double price) {
    	this.price=price;
    }
    public double getprice() {
    	return price;
    }
}

public class mobile {
	public static void main(String[] args) {
		Mobilee m=new Mobilee();
		m.setBrand("oppo");
		m.setModel("f31pro");
		m.setprice(30000);
		System.out.println("Brand:"+m.getBrand());
		System.out.println("Model:"+m.getModel());
	    System.out.println("price"+m.getprice());
		
	}
}
