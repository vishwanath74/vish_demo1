package Files;

public class payload {
    public static String body(){

        return "{\n" +
                "    \"location\": {\n" +
                "        \"lat\": -38.383494,\n" +
                "        \"lng\": 33.427362\n" +
                "    },\n" +
                "    \"accuracy\": 50,\n" +
                "    \"name\": \"Frontline house\",\n" +
                "    \"phone_number\": \"(+91) 983 893 3937\",\n" +
                "    \"address\": \"29, siddappa layout, cohen 09\",\n" +
                "    \"types\": [\n" +
                "        \"shoe park\",\n" +
                "        \"shop\"\n" +
                "    ],\n" +
                "    \"website\": \"http://google.com\",\n" +
                "    \"language\": \"French-IN\"\n" +
                "}";
    }

    public static String neatedJson(){
        return "{\n" +
                "    \"dashboard\":{\n" +
                "        \"purchaseAmount\":910,\n" +
                "        \"website\":\"Rahulshetty.com\"\n" +
                "        },\n" +
                "        \"courses\":[\n" +
                "        {\n" +
                "            \"title\":\"Selenium\",\n" +
                "            \"price\":50,\n" +
                "            \"copies\":6\n" +
                "        },\n" +
                "        {\n" +
                "        \"title\":\"python\",\n" +
                "        \"price\":40,\n" +
                "        \"copies\":4\n" +
                "        },\n" +
                "        {\n" +
                "        \"title\":\"Ruby\",\n" +
                "        \"price\":45,\n" +
                "        \"copies\":10\n" +
                "        }]\n" +
                "        }";
    }


    public static String addBook(String isbn,String aisle){
        String value=" {\n" +
                "    \"name\": \"Learn Appium Automationwith Java\",\n" +
                "    \"isbn\":\""+isbn+"\",\n" +
                "    \"aisle\":\""+aisle+"\",\n" +
                "    \"author\":\"John foe\"\n" +
                "}";
        return  value;
    }
 }


