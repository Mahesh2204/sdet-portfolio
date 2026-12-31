package API;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
        getToken();
    }

    @Test
    void streamDistinctCountCheck(){
        List<Integer> count=listsBookings();
        long expected=count.stream().distinct().count();
        long actual=count.size();
        assertEquals(expected,actual);
    }

    @Test
    void BookingLifecycle(){

       int id= createBooking();
       String token=getToken();
       postBooking(id,token);
       patchBooking(id,token);
       deleteBooking(id,token);
       getbooking(id,404);
        streamDistinctCountCheck();
    }
}
