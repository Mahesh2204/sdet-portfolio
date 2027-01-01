package API;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.junit.jupiter.api.Assertions.assertEquals;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class BookingTest extends BaseTest{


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
    void createToken(){
        String credentials="""
                {
                "username":"admin",
                "password":"password123"
                }
                """;
        getToken(credentials,200);
    }

    @Test
    void streamDistinctCountCheck(){
        List<Integer> count=listsBookings();
        long expected=count.stream().distinct().count();
        long actual=count.size();
        assertEquals(expected,actual);
    }

    @Test
    void unknownBookingReturnsError() {
        getbooking(999999999,404);
    }
    @Test
    void deleteWithoutTokenIsRejected(){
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
        int id=createBooking(body,200);
            given().spec(req)
                    .when().delete("/booking/" + id)
                    .then().statusCode(403);
            given().spec(req)
                    .when().get("/booking/"+id)
                    .then().statusCode(200);
    }
    @Test
    void createWithoutFirstnameIsRejected(){
        String body= """
                {
                               "lastname": "M",
                               "totalprice": 100,
                               "depositpaid": true,
                               "bookingdates": { "checkin": "2027-01-10", "checkout": "2027-01-12" },
                               "additionalneeds": "Breakfast"
                             }
                """;
          createBooking(body,500) ; // expected 400: API crashes on missing field
    }

    @Test
    void bookingMatchesSchema(){
        String body = """
            {
              "firstname": "Mahesh",
              "lastname": "Test",
              "totalprice": 100,
              "depositpaid": true,
              "bookingdates": { "checkin": "2027-01-10", "checkout": "2027-01-12" }
            }
            """;
        int id=createBooking(body,200);
        getbooking(id,200)
                .body(matchesJsonSchemaInClasspath("booking-schema.json"));
    }

    @Test
    void BookingLifecycle(){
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
        String credentials="""
                {
                "username":"admin",
                "password":"password123"
                }
                """;
        String UpdatedBody = """
            {
              "firstname": "Mahesh",
              "lastname": "M",
              "totalprice": 100,
              "depositpaid": true,
              "bookingdates": { "checkin": "2027-01-10", "checkout": "2027-01-12" },
              "additionalneeds": "Breakfast"
            }
            """;
        String patchBody= """
                {
                "firstname": "Maheshwar"
                }""";
       int id= createBooking(body,200);
       String token=getToken(credentials,200);
       putBooking(UpdatedBody,id,token,200);
       patchBooking(patchBody,id,token,200);
       deleteBooking(id,token,201);
       getbooking(id,404);
        streamDistinctCountCheck();
    }
}
