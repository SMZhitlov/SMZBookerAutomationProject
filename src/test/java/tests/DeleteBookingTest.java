package tests;

import core.clients.APIClient;
import core.models.Booking;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class DeleteBookingTest {
    private APIClient apiClient;
    private ObjectMapper objectMapper;

    //Инициализируем  API клиента перед каждым тестом
    @BeforeEach
    public void setup() {
        apiClient = new APIClient();
        objectMapper = new ObjectMapper();
        apiClient.createToken("admin", "password123");
    }

    @Test
    public void testDeleteBooking() throws Exception {
        Response response = apiClient.getBooking();
        assertThat(response.getStatusCode()).isEqualTo(200);

        //Десериализум тело ответа в список объектов Booking
        String responseBody = response.getBody().asString();
        List<Booking> bookings = objectMapper.readValue(responseBody, new TypeReference<List<Booking>>() {
        });

        //Проверяем, что тело ответа содержит обьекты Booking
        assertThat(bookings).isNotEmpty();

        int bookingId = bookings.get(28).getBookingid();

        // Удаление выбранного бронирования

        Response deleteResponse = apiClient.deleteBooking(bookingId);
        assertThat(deleteResponse.getStatusCode()).isEqualTo(201);

        // Проверим, что бронирования с этим id больше не существует
        Response getDeletedBookingResponse = apiClient.getBookingById(bookingId);
        assertThat(getDeletedBookingResponse.getStatusCode()).isEqualTo(404);
    }
}
