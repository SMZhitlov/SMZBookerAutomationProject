package core.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class BookingId {
    private String firstname;

    private String lastname;

    private int totalprice;

    private boolean depositpaid;

    private String additionalneeds;

    private Bookingdates bookingdates;



    @JsonCreator
    public BookingId(
            @JsonProperty ("firstname") String firstname,
            @JsonProperty ("lastname") String lastname,
            @JsonProperty ("totalprice") int totalprice,
            @JsonProperty ("depositpaid") boolean depositpaid,
            @JsonProperty ("additionalneeds") String additionalneeds,
            @JsonProperty("bookingdates") Bookingdates bookingdates) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.totalprice = totalprice;
        this.depositpaid = depositpaid;
        this.additionalneeds = additionalneeds;
        this.bookingdates = bookingdates;

    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public int getTotalprice() {
        return totalprice;
    }

    public void setTotalprice(int totalprice) {
        this.totalprice = totalprice;
    }

    public Boolean getDepositpaid() {
        return depositpaid;
    }

    public void setDepositpaid(Boolean depositpaid) {
        this.depositpaid = depositpaid;
    }

    public String getAdditionalneeds() {
        return additionalneeds;
    }

    public void setAdditionalneeds(String additionalneeds) {
        this.additionalneeds = additionalneeds;
    }

    public Bookingdates getBookingdates() {
        return bookingdates;
    }

    public void setBookingdates(Bookingdates bookingdates) {
        this.bookingdates = bookingdates;
    }

    public static class Bookingdates {
    private String checkin;

    private String checkout;

        @JsonCreator
        public Bookingdates(
                @JsonProperty ("checkin") String checkin,
                @JsonProperty ("checkout") String checkout) {
            this.checkin = checkin;
            this.checkout = checkout;
        }

        public String getCheckin() {
            return checkin;
        }

        public void setCheckin(String checkin) {
            this.checkin = checkin;
        }

        public String getCheckout() {
            return checkout;
        }

        public void setCheckout(String checkout) {
            this.checkout = checkout;
        }
    }
}