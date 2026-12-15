package ex2;

import java.util.*;

public class Configuration {
	public int interval;

	public int duration;

	public int departure;

	// Refactored: separate method for getting int properties
	public int getIntProp(Properties props, String prop) throws ConfigurationException {
		String valueString = props.getProperty(prop);
		if (valueString == null) {
			throw new ConfigurationException(prop);
		}
		int value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new ConfigurationException(prop + " > 0");
		}
		return value;
	}

	// Code smell: long method
	// Code smell: code duplication
	public void load(Properties props) throws ConfigurationException {
		interval = getIntProp(props, "interval");
		duration = getIntProp(props, "duration");
		if ((duration % interval) != 0) {
			throw new ConfigurationException("duration % interval");
		}
		departure = getIntProp(props, "departure");
		if ((departure % interval) != 0) {
			throw new ConfigurationException("departure % interval");
		}
	}
}
