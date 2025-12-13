import Utils.RequestBuilder;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ProductCases {
    @Test
    public void GetProducts(){
        RequestBuilder builder_Object = new RequestBuilder();
        System.out.println(builder_Object.GetRequest().asString());
    }
}
