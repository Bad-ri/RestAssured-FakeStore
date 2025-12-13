package Service;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class EnvironmentSetup {

    private RequestSpecification req_spec;

    public EnvironmentSetup() {
        this.req_spec = RestAssured.given().baseUri("https://fakestoreapi.com/products/1");
    }

    public RequestSpecification get_spec() {
        return req_spec;
    }
}
