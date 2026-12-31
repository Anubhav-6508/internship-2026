package com.zen;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {
	App a;
	@Test
	public void isNullCheck() {
		a=new App();
		assertNull(a.isNull());
	}
}
///	@Test
//public void checkaddLogic() {
//	a=new App();
//  assertEquals(10,a.add(6, 4),"6 + 4 Must be 10");
//  assertNotEquals(10,a.add(6, 4),"2 + 2 can't be 10");
//}

//
//@Test
//public void checkEquals() {
//	assertSame("bcdABC", App.str(),"bcdABC must come");
//}


