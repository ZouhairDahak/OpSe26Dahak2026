package business;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

class BahnhofTest {

	@Test
	void kontruktorName() {
		 Bahnhof bahnhof= new Bahnhof("Essen-HBF","Essen",21,2000,new String[] {"ICE","IC","RE","RB","S"});
		 BooleanSupplier nameIstKorrekt = () -> "Essen-HBF".equals(bahnhof.getName());
		 assertTrue(nameIstKorrekt);
	}
	@Test
	void konstruktorZugarten() {
		assertThrows(IllegalArgumentException.class,()->{new Bahnhof("Essen-HBF","Essen",21,2000,null);});
	}

}
