public class Restaurant {
	private String name;
	private int rating;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setRating(int rating) {
		this.rating = rating;
	}
	
	public void print() {
		System.out.println("My restaurant name is " + name + 
							" and the rating is " + rating + " stars.");
	}
}