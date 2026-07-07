package tests;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.clients.APIClient;
import core.models.BookingById;
import core.models.BookingById;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.assertj.core.api.Assertions.assertThat;

public class GetBookingByIdTest {

    private APIClient apiClient;
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        apiClient = new APIClient();
        objectMapper = new ObjectMapper();
    }

    @Test
    public void testGetBookingId() throws Exception {
        Response response = apiClient.getBookingById();
        assertThat(response.getStatusCode()).isEqualTo(200);

        BookingById bookingById = objectMapper.readValue(response.getBody().asString(), BookingById.class);

        assertThat(bookingById.getFirstname()).isEqualTo("Sally");
        assertThat(bookingById.getLastname()).isEqualTo("Brown");
        assertThat(bookingById.getTotalprice()).isEqualTo(111);
        assertThat(bookingById.getDepositpaid()).isTrue();
        assertThat(bookingById.getAdditionalneeds()).isEqualTo("Breakfast");

        BookingById.Bookingdates bookingDates = bookingById.getBookingdates();
        assertThat(bookingDates.getCheckin()).isEqualTo("2013-02-23");
        assertThat(bookingDates.getCheckout()).isEqualTo("2014-10-23");
    }

}
