
import Files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class class21 {
    public static void main(String[] args){
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String response=given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
                .body(payload.body()).when().post("/maps/api/place/add/json")
                .then().assertThat().statusCode(200).extract().response().asString();
        System.out.println(response);
        JsonPath js= new JsonPath(response);
       String PlaceID= js.getString("place_id");
       System.out.println("place id is: "+PlaceID);

       //update the Api

//        System.out.println("Update url");
//        given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
//                .body("{\n" +
//                        "    \"place_id\":\""+PlaceID+",\n" +
//                        "    \"address\":\"70 konanakunte cross\",\n" +
//                        "    \"key\":\"qaclick123\"\n" +
//                        "}")
//                .when().put("maps/api/place/update/json").then().assertThat().statusCode(200)
//                .body("msg",equalTo("Address successfully updated"));

        //get place
        System.out.println("get url");
        given().log().all().queryParam("key","qaclick123").queryParam("place_id","4fcb0262a9720517396dee2bdf694396")
                .when().get("maps/api/place/get/json")
                .then().log().all().assertThat().statusCode(200);

    }
}
