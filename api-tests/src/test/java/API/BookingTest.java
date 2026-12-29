package API;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class BookingTest {
    private static final String BASE = "https://restful-booker.herokuapp.com";
    String body = """
            {
              "firstname": "Mahesh",
              "lastname": "Test",
              "totalprice": 100,
              "depositpaid": true,
              "bookingdates": { "checkin": "2027-01-10", "checkout": "2027-01-12" },
              "additionalneeds": "Breakfast"
            }
            """;

    @Test
    void listsBookings() {
        given().baseUri(BASE)
                .when().get("/booking")
                .then().statusCode(200).body("size()", greaterThan(0));
    }

    @Test
    void getsOneBooking() {
        int id = given().baseUri(BASE)
                .when().get("/booking")
                .then().statusCode(200)
                .extract().path("[0].bookingid");

        given().baseUri(BASE).accept("application/json")
                .when().get("/booking/{id}", id)
                .then().statusCode(200)
                .body("firstname", notNullValue())
                .body("lastname", notNullValue())
                .body("totalprice", notNullValue());
    }
    @Test
    void postOneBooking(){
        String body = """
            {
              "firstname": "Mahesh",
              "lastname": "Test",
              "totalprice": 100,
              "depositpaid": true,
              "bookingdates": { "checkin": "2027-01-10", "checkout": "2027-01-12" },
              "additionalneeds": "Breakfast"
            }
            """;
       given().baseUri(BASE)
               .accept("application/json")
               .contentType("application/json")
               .body(body)
       .when().post("/booking")
       .then().statusCode(200)
               .body("bookingid",notNullValue())
               .body("booking.firstname",equalTo("Mahesh"))
               .body("booking.bookingdates.checkin",equalTo("2027-01-10"));


    }
}
