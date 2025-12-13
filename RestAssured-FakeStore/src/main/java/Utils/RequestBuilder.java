package Utils;

import Service.EnvironmentSetup;
import io.restassured.response.Response;
import org.json.JSONObject;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.requestSpecification;

public class RequestBuilder extends EnvironmentSetup{
    Response api_response;
    //EnvironmentSetup setup_environment = new EnvironmentSetup();
    //String url = setup_environment.GetUrl();
    JSONObject reqBody ;
    boolean current_method_type ;

    public RequestBuilder(JSONObject reqBody) {
        this.reqBody = reqBody;
    }
    public RequestBuilder() {
    }

    public Response GetRequest(){
        //url += "/products/1";
        api_response = given()
                .spec(get_spec())
                .when().get().then().extract().response();
        return api_response;
    }
    public Response PostRequest(){
        //url += "/products";
        //api_response = given().baseUri(url).body(reqBody).when().post().then().extract().response();
        return api_response;
    }
}
