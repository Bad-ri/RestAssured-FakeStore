package TestCases;

import Service.AddProduct;
import Service.SearchProducts;
import Utils.RequestBodyBuilder;
import Utils.RequestBuilder;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ProductCases {
    RequestBuilder req_body;
    RequestBuilder builder_Object;

    //SearchProducts current_request;
    Response current_response;

    @Test
    public void GetProducts(){
        SearchProducts current_request = new SearchProducts();
        current_response = current_request.GetSingleProduct();
        Assert.assertEquals(current_response.statusCode(),200);
    }
    @Test
    public void AddProduct(){
        AddProduct current_request = new AddProduct();
        current_response = current_request.AddNewProduct();
        Assert.assertEquals(current_response.statusCode(),201);
    }
}
