package module2;

// abstract class Instrument
public abstract class Instrument {
	
	//private and protected fields
	private String name;
	protected int year;//(year of manufacture)
	
	// constructor that initializes both fields
	public Instrument(String name, int year) {
		this.name = name;
		this.year = year;
	}

	// abstract method that returns a string
	public abstract String play();
	
	// concrete method that returns information about the instrument
	public String getInstrumentDetails() {
		return "Name: " + this.name +
				"\nYear of Manufacture: " + this.year;
	}
	
	// getter for name
	public String getName() {
		return name;
	}
}
