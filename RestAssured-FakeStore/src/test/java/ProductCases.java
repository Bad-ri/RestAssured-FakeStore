import Utils.RequestBodyBuilder;
import Utils.RequestBuilder;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ProductCases {
    RequestBuilder req_body;
    RequestBuilder builder_Object;

    @Test
    public void GetProducts(){
        builder_Object = new RequestBuilder();
        System.out.println(builder_Object.GetRequest().asString());
    }
    @Test
    public void AddProduct(){
        RequestBodyBuilder req_body = new RequestBodyBuilder();
        // true if its post request
        builder_Object = new RequestBuilder(req_body.GetReqBody());
        System.out.println(builder_Object.PostRequest().asString());
    }
}
