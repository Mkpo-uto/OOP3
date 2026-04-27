package module2;

// concrete class Guitar that extends StringedInstrument and implements interfaces
public class Guitar extends StringedInstrument implements Tunable, Maintainable {

	// additional field specific to Guitar
	private String guitarType;
	
	// constructor
	public Guitar(String name, int year, int numberOfStrings, String guitarType) {
		super(name, year, numberOfStrings); // call parent constructor
		this.guitarType = guitarType;
	}
	
	// Implement methods from Maintainable interface
	@Override
	public String clean() {
		return "Cleaning the " + guitarType + " guitar";
	}

	@Override
	public String inspect() {
		return "Inspecting the " + guitarType + " guitar from " + year;
	}

	// implement methods from Tunable interface
	@Override
	public String tune() {
		return "Tuning the " + guitarType + " guitar";
	}

	@Override
	public String adjustPitch(boolean up) {
		return up ? "Increasing pitch of the guitar" : "Decreasing pitch of the guitar";
	}
	
	// override parent method to add more details
	@Override
	public String getInstrumentDetails() {
		return super.getInstrumentDetails() + "\nType: " + guitarType;
	}
	
	// override play method to be more specific
	@Override
	public String play() {
		return "Playing the " + guitarType + " guitar with " + getNumberOfStrings() + " strings";
	}

}
