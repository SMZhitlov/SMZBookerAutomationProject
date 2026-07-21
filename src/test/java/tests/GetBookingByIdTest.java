package tests;

import com.fasterxml.jackson.databind.ObjectMapper;
import core.clients.APIClient;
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
        Response response = apiClient.getBookingById(10);
        assertThat(response.getStatusCode()).isEqualTo(200);

        BookingById bookingById = objectMapper.readValue(response.getBody().asString(), BookingById.class);

        assertThat(bookingById.getFirstname()).isEqualTo("Mary");
        assertThat(bookingById.getLastname()).isEqualTo("Wilson");
        assertThat(bookingById.getTotalprice()).isEqualTo(491);
        assertThat(bookingById.getDepositpaid()).isTrue();
        assertThat(bookingById.getAdditionalneeds()).isEqualTo(null);

        BookingById.Bookingdates bookingDates = bookingById.getBookingdates();
        assertThat(bookingDates.getCheckin()).isEqualTo("2025-03-23");
        assertThat(bookingDates.getCheckout()).isEqualTo("2026-07-05");
    }

}
