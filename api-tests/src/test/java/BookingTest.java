import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class BookingTest {
    private static final String BASE = "https://restful-booker.herokuapp.com";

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
}
