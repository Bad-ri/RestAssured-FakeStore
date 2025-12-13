package Utils;

import org.json.JSONObject;

public class RequestBodyBuilder {
    JSONObject req_body;
    public JSONObject GetReqBody(){
        req_body = new JSONObject();
        req_body.put("id",101);
        req_body.put("title","Badri");
        req_body.put("price",1);
        req_body.put("description","Badri");
        req_body.put("category","string");
        req_body.put("image","http://example.com");
        return req_body;
    }
}
