package StringPrograms;

public class Book {

	private int pages;

	private String color;

	public Book(String color, int pages) {
		this.pages = pages;
		this.color = color;
	}

	public int getPages() {
		return pages;
	}

	public void setPages(int newPages) {
		if (pages == newPages)
		{
			System.out.println("Already same value is assigned");
		}	
		else
		{
			pages = newPages;
			System.out.println("The pages value is updated with"+newPages);
		}
			
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		color = color;
	}

	public static void main(String[] args) {
		Book b = new Book("Blue", 190);
		b.setPages(190);
		b.setPages(900);
		System.out.println(b.getPages());
	}

}
