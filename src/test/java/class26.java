import Files.payload;
import io.restassured.path.json.JsonPath;

public class class26 {
    public static void main(String[] args) {
        JsonPath js=new JsonPath(payload.neatedJson());
        int count=js.getInt("courses.size()");
        System.out.println(count);
        String amount=js.getString("dashboard.purchaseAmount");
        System.out.println(amount);
        System.out.println(js.getString("courses[0].title").toString());
        for(int i=0;i<count;i++){
       String title=js.get("courses["+i+"].title").toString();
       if(title.equalsIgnoreCase("Selenium")){
           System.out.println("Price of selenium os: :"+js.get("courses["+i+"].price"));

       }
            System.out.println(js.getString("courses["+i+"].price").toString());

        }
        

    }
}
