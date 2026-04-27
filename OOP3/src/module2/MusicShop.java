package module2;

public class MusicShop {

	public static void main(String[] args) {
		// Create an array of Instrument objects
		Instrument[] instruments = new Instrument[3];
		instruments[0] = new Guitar("Fender Stratocaster", 2020, 6, "electric");
		instruments[1] = new Piano("Steinway", 2015, true);
		instruments[2] = new Guitar("Martin", 2018, 12, "acoustic");

		// demonstrate polymorphism by calling play() for each instrument
		System.out.println("===== PLAYING INSTRUMENTS =====");
		for (Instrument instrument : instruments) {
			System.out.println(instrument.play());
			System.out.println(instrument.getInstrumentDetails());
			
		}
		
		// demonstrate interface type checking and method calling
		System.out.println("\n===== MAINTAINING INSTRUMENTS =====");
		for (Instrument instrument : instruments) {
			System.out.println("Working with: " + instrument.getName());
			
			// check if this instrument is Tunable
			if(instrument instanceof Tunable) {
				Tunable tunableInstrument = (Tunable) instrument;
				System.out.println(tunableInstrument.tune());
				System.out.println(tunableInstrument.adjustPitch(true));
			}
			
			// check if this instrument is Maintainable
			if(instrument instanceof Maintainable) {
				Maintainable maintainableInstrument = (Maintainable) instrument;
				System.out.println(maintainableInstrument.clean());
				System.out.println(maintainableInstrument.inspect());
			}
			
			System.out.println("-----");
		}
	}

}
