package tests;

import helpers.PersonServiceHelper;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class TestPOSTPerson {

    private static PersonServiceHelper helperObject;


    @BeforeAll
    public static void setup(){

        helperObject = new PersonServiceHelper();

    }

    @Test
    public void testPost(){

        Response rsp = helperObject.postRequest();
        System.out.println(rsp.getStatusCode());
    }
}
