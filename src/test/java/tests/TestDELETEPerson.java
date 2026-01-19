package tests;

import helpers.PersonServiceHelper;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class TestDELETEPerson {

    private static PersonServiceHelper helperObject;

    @BeforeAll
    public static void setup() {
        helperObject = new PersonServiceHelper();
    }

    @Test
    public void testDeletePerson() {
         Response rsp = helperObject.deleteRequest();
        System.out.println(rsp.getStatusCode());

    }
}
