package me.dio.academia.digital.infra.utils;

import java.time.chrono.IsoEra;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoField;
import java.util.Locale;

/**
 * @author Venilton Falvo Jr
 */
public class JavaTimeUtils {
	
	private JavaTimeUtils() {}
	
	private  static final Locale LOCALE_BR = new Locale("pt", "BR");
	
	public static final DateTimeFormatter LOCAL_DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss", LOCALE_BR);
	public static final DateTimeFormatter LOCAL_DATE_FORMATTER = new DateTimeFormatterBuilder()
			.appendPattern("dd/MM/yyyy")
			.parseDefaulting(ChronoField.ERA, IsoEra.CE.getValue())
			.toFormatter(LOCALE_BR)
			.withResolverStyle(ResolverStyle.STRICT);

}
