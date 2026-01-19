package tests;

import helpers.PersonServiceHelper;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class TestPUTPerson {

    private static PersonServiceHelper helperObject;

    @BeforeAll
    public static void setup() {
        helperObject = new PersonServiceHelper();
    }

    @Test
    public void testPutPerson() {

        Response rsp = helperObject.putRequest();
        System.out.println(rsp.getStatusCode());
    }
}
