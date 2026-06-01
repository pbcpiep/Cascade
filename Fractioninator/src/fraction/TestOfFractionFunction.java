package fraction;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import static java.time.Duration.ofMillis;

class TestOfFractionFunction {

	private Fraction testObject;

	private Fraction oneHalf;

	private Fraction oneThird;

	private Fraction oneFourth;

	private Fraction zero;// equates to 0

	private int denominator;

	private int other;

	@BeforeEach
	public void setup() {
		// testObject = new Fraction(numerator, denominator); //Create a fresh object
		// every time
		oneHalf = new Fraction(1, 2);
		oneThird = new Fraction(1, 3);
		oneFourth = new Fraction(1, 4);
		zero = new Fraction(0, 3); // round down to 0

	}

	@AfterEach
	public void cleanUp() {
	}

	@Test
	public static void assertFractionEquals(int desiredNumerator, int desiredDenominator, Fraction actual) {
		assertEquals(desiredNumerator, actual.getNumerator());
		assertEquals(desiredDenominator, actual.getDenominator());

	}

	@Test
	public void testAdd() {
		testObject.setNumerator(10);
		testObject.setDenominator(12);
		Fraction other = new Fraction(12, 3);
		Fraction result = testObject.add(other);
		System.out.println("Result = " + result);
		assertEquals(29, testObject.getNumerator());
		assertEquals(6, testObject.getDenominator());
	}

	@Test
	public void ReduceCommon() {
		Fraction f = new Fraction(10, 12); // 10/12 -> 5/6
		assertFractionEquals(5, 6, f);
	}

	@Test
	public void reduceNegative() {
		Fraction f1 = new Fraction(1, -2); // -> -1/2
		assertFractionEquals(-1, 2, f1);

		Fraction f2 = new Fraction(-1, -2); // -> 1/2
		assertFractionEquals(1, 2, f2);
	}

	@Test
	public void reduce0Numerator() {
		Fraction f = assertTimeoutPreemptively(Duration.ofMillis(200), () -> new Fraction(0, 7),
				"Construction should not hang when numerator is zero");
		assertFractionEquals(0, 1, f);

	}

	@Test
	public void reducedStaysPut() {
		Fraction f = new Fraction(13, 17);
		assertFractionEquals(13, 17, f);
	}

	// HAPPY PATH ONES
	@Test
	public void HappyAdd() {
		Fraction r = oneHalf.add(oneThird);
		assertFractionEquals(5,6,r);
	}
	@Test
	public void HappyAddReduceResult() {
		Fraction r = oneFourth.add(oneFourth);
		assertFractionEquals(1, 8, r);
	}
	@Test
	public void addNegative() {
		Fraction minusOneThird = new Fraction(-1, 3);
		Fraction r = minusOneThird.add(new Fraction(1, 6));
		assertFractionEquals(-1, 6, r);
	}
	@Test
	public void add_0(){
		Fraction r1 = oneHalf.add(zero);
		assertFractionEquals(1, 2, r1);
		
		Fraction r2 = zero.add(oneHalf);
		assertFractionEquals(1, 2, r2);
	}
	
	@Test
	public void add_Commutatively_small() {
		Fraction a = new Fraction (2, 5);
		Fraction b = new Fraction (3, 10);
		
		Fraction ab = a.add(b);
		Fraction ba = b.add(a);
		
		assertFractionEquals(ab.getNumerator(), ab.getDenominator(),  ba);
	}
	@Test
	void add_null_throws() {
		assertThrows(NullPointerException.class, () -> oneHalf.add(null));
	}
	@Test
	void add_numeratorOverflowthrows() {
		Fraction a = new Fraction(Integer.MAX_VALUE /2, 1);
		Fraction b = new Fraction(Integer.MAX_VALUE /2 +10, 1);
		assertThrows(ArithmeticException.class, () -> a.add(b));

	}
	@Test
	void add_denominatorOverflow_throws() {
		Fraction a = new Fraction(1, 50_000);
		Fraction b = new Fraction(1, 50_000);
		assertThrows(ArithmeticException.class, () -> a.add(b));
	}
	@Test
	void add_opposites_cancelToZero() {
		Fraction a = new Fraction(5, 6);
		Fraction b = new Fraction(-5, 6);
		Fraction r = a.add(b);
		assertFractionEquals(0, 1, r);
		
	}
	@Test
	void add_largestButSafe() {
		Fraction a = new Fraction(999_999, 1_000_000);
		Fraction b = new Fraction(1, 1_000_000);
		Fraction r = a.add(b);
		assertFractionEquals(1, 1, r);
	}
}

//	@Test
//	public void testReduce() {
//		assertTrue(Fraction.reduce());
//	}
//	//Make sure that the Exception is thrown
//	@Test
//	public void testThrowing() {
//		assertThrows(ArithmeticException.class,
//				() -> testObject.reduce(true));
//	}
//	@Test
//	public void testIsOddTimeOut() {
//		assertTimeout(ofMillis(10), () -> {
//			
//		
//	});
//	}
