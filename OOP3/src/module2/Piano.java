package module2;

// concrete class Piano that extends Instrument and implements interfaces
public class Piano extends Instrument implements Tunable, Maintainable {

	// additional field specific to Piano
	private boolean isGrand;
	
	// constructor
	public Piano(String name, int year, boolean isGrand) {
		super(name, year);// call parent constructor
		this.isGrand = isGrand;
	}
	
	// implement methods from Maintainable interface
	@Override
	public String clean() {
		return "Cleaning the piano keys and interior";
	}

	@Override
	public String inspect() {
		return "Inspecting the " + (isGrand ? "grand" : "upright") + " piano from " + year;
	}

	// implement methods from Tunable interface
	@Override
	public String tune() {
		return "Tuning the piano";
	}

	@Override
	public String adjustPitch(boolean up) {
		return up ? "Increasing pitch of the piano" : "Decreasing the pitch of the piano";
	}

	// implementation of abstract method from parent
	@Override
	public String play() {
		return "Playing the " + (isGrand ? "grand" : "upright") + "piano";
	}
	
	// override parent method to add more details
	@Override
	public String getInstrumentDetails() {
		return super.getInstrumentDetails() + "\nType: " + (isGrand ? "Grand" : "Upright");
	}

}
