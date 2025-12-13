package Specs;

public class EnvironmentSetup {
    public String GetUrl(){
        String base_url = "https://fakestoreapi.com";
        String service_path = "/products/1";
        return base_url + service_path;
    }
}
