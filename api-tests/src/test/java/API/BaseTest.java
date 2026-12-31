package API;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BaseTest {
    protected static final String BASE = "https://restful-booker.herokuapp.com";

    protected RequestSpecification req=new RequestSpecBuilder()
            .setBaseUri(BASE)
            .setContentType("application/json")
            .addHeader("Accept", "application/json")
            .build();

    List<Integer> listsBookings() {
        List<Integer> count=given().baseUri(BASE)
                .when().get("/booking")
                .then().statusCode(200).body("size()", greaterThan(0))
                .extract().jsonPath().getList("bookingid");
        return count;
    }

    void getbooking(int id,int Status){
        given().spec(req)
                .when().get("/booking/"+id)
                .then().statusCode(Status);
    }

    int createBooking(){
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
        int bookingid=given().spec(req)
                .body(body)
                .when().post("/booking")
                .then().statusCode(200)
                .body("bookingid",notNullValue())
                .body("booking.firstname",equalTo("Mahesh"))
                .body("booking.bookingdates.checkin",equalTo("2027-01-10"))
                .extract().path("bookingid");
        return bookingid;
    }


    String getToken(){
        String credentials="""
                {
                "username":"admin",
                "password":"password123"
                }
                """;

        Response response= given().spec(req)
                .body(credentials)
                .when().post("/auth");

        String token=response
                .then().statusCode(200)
                .body("token",notNullValue()).extract().path("token");
        return token;
    }
    void postBooking(int id,String token){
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
        given().spec(req)
                .body(UpdatedBody)
                .header("Cookie","token="+token)
                .when().put("booking/"+id)
                .then().statusCode(200)
                .body("lastname",equalTo("M"));

    }
    void patchBooking(int id, String token){
        String patchBody= """
                {
                "firstname": "Maheshwar"
                }""";
        String name=given().spec(req)
                .body(patchBody)
                .header("Cookie","token="+token)
                .when().patch("/booking/"+id)
                .then().statusCode(200)
                .body("firstname",equalTo("Maheshwar"))
                .extract().path("firstname");
        System.out.println(name);

    }
    void deleteBooking(int id, String token){
        given().spec(req)
                .header("Cookie","token="+token)
                .when().delete("/booking/"+id)
                .then().statusCode(201);

    }
}
