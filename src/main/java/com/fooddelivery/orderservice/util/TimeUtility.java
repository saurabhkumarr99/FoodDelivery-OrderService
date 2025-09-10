package com.fooddelivery.orderservice.util;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class TimeUtility {

	private static final String TIMEZONE_IST = "Asia/Kolkata";
	private static final String TIMESTAMP_FORMAT = "yyyy-MM-dd HH:mm:ss";

	/**
	 * Get current timestamp in IST as formatted String.
	 * @return current timestamp in yyyy-MM-dd HH:mm:ss format
	 */
	public static String getCurrentTimestamp() {
		LocalDateTime now = LocalDateTime.now(ZoneId.of(TIMEZONE_IST));
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TIMESTAMP_FORMAT);
		return now.format(formatter);
	}
}
