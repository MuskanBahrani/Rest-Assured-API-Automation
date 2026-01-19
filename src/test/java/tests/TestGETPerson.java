package tests;

import helpers.PersonServiceHelper;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

public class TestGETPerson {

    private static PersonServiceHelper helperObject;


    @BeforeAll
    public static void setup(){
        helperObject = new PersonServiceHelper();
    }

    @Test
    public void testGetPerson(){

        Response rsp = helperObject.getRequest();
        System.out.println("From test class" + rsp.asString());
    }


}
