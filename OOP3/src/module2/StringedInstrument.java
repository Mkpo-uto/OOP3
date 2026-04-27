package module2;

// concrete class StringedInstrument that extends Instrument
public class StringedInstrument extends Instrument {
	
	// additional field for this specific type
	private int numberOfStrings;
	
	// constructor
	public StringedInstrument(String name, int year, int numberOfStrings) {
		super(name, year);// call parent constructor
		this.numberOfStrings = numberOfStrings;
		
	}

	// implementation of abstract method from parent
	@Override
	public String play() {
		return "playing the stringed instrument";
	}
	
	// override parent method to add additional information
	@Override
	public String getInstrumentDetails() {
		return super.getInstrumentDetails() + "\nNumber of Strings: " + this.numberOfStrings;
	}
	
	// getter for number of strings
	public int getNumberOfStrings() {
		return numberOfStrings;
	}

}
