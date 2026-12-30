package API;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class BookingTest extends BaseTest{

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
    void createToken(){
        getToken();
    }

    @Test
    void BookingLifecycle(){

       int id= createBooking();
       String token=getToken();
       postBooking(id,token);
       patchBooking(id,token);
       deleteBooking(id,token);
       getbooking(id,404);
    }
}
