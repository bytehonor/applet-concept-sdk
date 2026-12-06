package com.bytehonor.sdk.concept.applet.result;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.concept.applet.response.JsonResponse;

public class JsonResponseTest {

	@Test
	public void testGetCode() {
		JsonResponse<String> res = new JsonResponse<String>();
		int code = 1;
		res.setCode(code);
		assertTrue(res.getCode() == code, "testGetCode should return 'true'");
	}

	@Test
	public void testGetMessage() {
		JsonResponse<String> res = new JsonResponse<String>();
		String msg = "test";
		res.setMessage(msg);
		assertTrue(msg.equals(res.getMessage()), "testGetMessage should return 'true'");
	}

}
