package Service;

import Utils.RequestBodyBuilder;
import Utils.RequestBuilder;
import io.restassured.response.Response;

public class AddProduct {
    public Response AddNewProduct(){
        RequestBodyBuilder req_body = new RequestBodyBuilder();
        RequestBuilder builder_Object = new RequestBuilder(req_body.GetReqBody());
        return builder_Object.PostRequest();
    }
}
