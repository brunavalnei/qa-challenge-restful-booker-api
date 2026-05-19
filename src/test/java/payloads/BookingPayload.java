package payloads;

public class BookingPayload {

    public static String createBookingPayload() {

        return """
                {
                    "firstname": "Bruna",
                    "lastname": "Valnei",
                    "totalprice": 1500,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-05-12",
                        "checkout": "2026-05-20"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;
    }
}