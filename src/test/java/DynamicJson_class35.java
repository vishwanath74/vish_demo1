import Files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.lang.reflect.Array;

import static io.restassured.RestAssured.given;

public class DynamicJson_class35 {
    @Test(dataProvider = "booksData")
    public void addBook(String isbn,String aisle) {
        RestAssured.baseURI = "http://216.10.245.166/";
        Response response = given().header("Content-Type", "application/json").body(payload.addBook(isbn, aisle))
                .when().post("/Library/Addbook.php").then().log().all().assertThat().statusCode(200).extract().response();
        String ResponseBody = response.getBody().asString();
        System.out.println(ResponseBody);
        JsonPath js= new JsonPath(ResponseBody);
        String valu=js.getString("ID");
        System.out.println(valu);

    }

    @DataProvider(name="booksData")
    public Object [][] getData(){
        return new Object [][] {{"vish","123"},{"Vish1","124"},{"Vish2","125"}};
    }

}
