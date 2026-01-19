package helpers;

import constants.Endpoints;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.Person;
import utils.ConfigManager;

import java.io.IOException;
import static io.restassured.RestAssured.*;

public class PersonServiceHelper {

    private static final String fetchedBaseUrl;

    static {
        try {
            fetchedBaseUrl = ConfigManager.getInstance().getString("baseUrl");
            System.out.println("Fetched BaseUrl: " + fetchedBaseUrl);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public PersonServiceHelper(){

        baseURI =  fetchedBaseUrl;

    }

    public Response getRequest(){
         Response rsp = RestAssured
                 .given()
                         .when()
                         .get(Endpoints.getSingleResource)
                         .then()
                        .log().all()
                         .statusCode(200)
                        .extract().response();

        System.out.println("From helper class" + rsp.asString());

         return rsp;
    }

    public Response postRequest(){

        Person body = new Person();

        body.setId(230);
        body.setUserId(230);
        body.setBody("Body of Trial post request");
        body.setTitle("Title of trial post request");

        Response rsp = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post()
                .then()
                .statusCode(201)
                .log().all()
                .extract().response();



                return rsp;
    }


    public Response putRequest(){
        Person body = new Person();
        body.setId(1);
        body.setUserId(1);
        body.setBody("Body of Trial put request");
        body.setTitle("Title of trial put request");

        Response rsp = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put(Endpoints.getSingleResource)
                .then()
                .statusCode(200)
                .log().all()
                .extract().response();

        return rsp;

    }

    public Response patchRequest(){

        Person body = new Person();
        body.setTitle("Title of trial patch request");

        Response rsp = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .patch(Endpoints.getSingleResource)
                .then()
                .statusCode(200)
                .log().all()
                .extract().response();

        return rsp;
    }

    public Response deleteRequest(){

        Response rsp = given()
                .when()
                .delete(Endpoints.getSingleResource)
                .then()
                .statusCode(200)
                .log().all()
                .extract().response();

        return rsp;
    }
}
