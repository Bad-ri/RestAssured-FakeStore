package Utils;

import Service.EnvironmentSetup;
import io.restassured.response.Response;
import org.json.JSONObject;

import static io.restassured.RestAssured.given;

public class RequestBuilder extends EnvironmentSetup{
    JSONObject reqBody ;
    public RequestBuilder(JSONObject reqBody) {
        this.reqBody = reqBody;
    }
    public RequestBuilder() {
    }

    public Response GetRequest(){
        return   given()
                .spec(get_spec())
                .when().get().then().extract().response();
    }
    public Response PostRequest(){
        return   given()
                .spec(get_add_product_spec())
                .body(reqBody)
                .when().post().then().extract().response();
    }
}
