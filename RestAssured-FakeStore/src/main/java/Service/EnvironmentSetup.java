package Service;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class EnvironmentSetup {

    private RequestSpecification req_spec;
    private RequestSpecification req_spec2;

    public EnvironmentSetup() {
        this.req_spec = RestAssured.given().baseUri("https://fakestoreapi.com/products/1");
        this.req_spec2 = RestAssured.given().baseUri("https://fakestoreapi.com/products");
    }

    public RequestSpecification get_spec() {
        return req_spec;
    }
    public RequestSpecification get_add_product_spec() {
        return req_spec2;
    }

}
