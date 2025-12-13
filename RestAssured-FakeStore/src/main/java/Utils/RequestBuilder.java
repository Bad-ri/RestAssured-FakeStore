package Utils;

import Specs.EnvironmentSetup;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class RequestBuilder {
    Response api_response;
    EnvironmentSetup setup_environment = new EnvironmentSetup();
    public Response GetRequest(){
        String url = setup_environment.GetUrl();
        api_response = given().baseUri(url).when().get().then().extract().response();
        return api_response;
    }
}
