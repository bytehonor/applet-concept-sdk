package com.bytehonor.sdk.concept.applet.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class StandardExceptionTest {

	@Test
	public void testGetCode() {
		int code = 1;
		StandardException se = new StandardException(code, "test");

		assertTrue(se.getCode() == code, "testGetCode should return 'true'");
	}

}
