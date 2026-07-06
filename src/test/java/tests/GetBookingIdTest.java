package tests;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.clients.APIClient;
import core.models.BookingId;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.assertj.core.api.Assertions.assertThat;

public class GetBookingIdTest {

    private APIClient apiClient;
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        apiClient = new APIClient();
        objectMapper = new ObjectMapper();
    }

    @Test
    public void testGetBookingId() throws Exception {
        Response response = apiClient.getBookingId();
        assertThat(response.getStatusCode()).isEqualTo(200);

        BookingId bookingId = objectMapper.readValue(response.getBody().asString(), BookingId.class);

        assertThat(bookingId.getFirstname()).isEqualTo("Sally");
        assertThat(bookingId.getLastname()).isEqualTo("Brown");
        assertThat(bookingId.getTotalprice()).isEqualTo(111);
        assertThat(bookingId.getDepositpaid()).isTrue();
        assertThat(bookingId.getAdditionalneeds()).isEqualTo("Breakfast");

        BookingId.Bookingdates bookingDates = bookingId.getBookingdates();
        assertThat(bookingDates.getCheckin()).isEqualTo("2013-02-23");
        assertThat(bookingDates.getCheckout()).isEqualTo("2014-10-23");
    }

}
