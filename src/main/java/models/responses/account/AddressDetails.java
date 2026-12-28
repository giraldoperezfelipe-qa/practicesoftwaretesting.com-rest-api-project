package models.responses.account;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AddressDetails {
	@JsonProperty("country")
	private String country;

	@JsonProperty("city")
	private String city;

	@JsonProperty("street")
	private String street;

	@JsonProperty("house_number")
	private String houseNumber;

	@JsonProperty("state")
	private String state;

	@JsonProperty("postal_code")
	private Integer postalCode;
}