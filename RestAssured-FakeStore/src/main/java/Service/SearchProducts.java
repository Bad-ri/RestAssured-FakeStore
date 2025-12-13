package Service;

import Utils.RequestBuilder;
import io.restassured.response.Response;

public class SearchProducts {
    public Response GetSingleProduct(){
        RequestBuilder builder_Object = new RequestBuilder();
        return builder_Object.GetRequest();
    }
}
