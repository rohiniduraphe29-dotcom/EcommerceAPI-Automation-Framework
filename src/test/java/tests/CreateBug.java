package tests;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class CreateBug {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RestAssured.baseURI = "https://rohiniduraphe29.atlassian.net";
	String createIssueResponse=	given()
		.header("Content-Type", "application/json")
		.header("Authorization", "Basic cm9oaW5pZHVyYXBoZTI5LmNvbTpRVlJCVkZRemVFWm1SMFl3UTNaQ1drNUVObnBKT1hCRE9EaHRjVnBFVGxNeldYcHlhbmxhUVdWWFJreERNVjlVWXpWS09FZE1NSEZzU0cxZlNEUkdTMDAwVlRRMWREZFpOazB6ZERaYWQyOHhlV0pXTmxocWJYbFJZMkZ0VmtJMVkydEhVbGwzYms1YVNEZFNUWFpMWVMxVVppMDVPV0pOTUVGM2MyZzVhM3AyTUVaME0zQXRjQzB3Y0UxaVYwWnZjbWRoUW5KV1YxVkxNWFpKTkhSalF6QTRNVUkxTWtsTWFETkdTM1p2YTJacGVqUkNTR0ZyUFRsRVJEbEZORVJD")
		.body("{\r\n"
				+ "  \"fields\": {\r\n"
				+ "    \"project\": {\r\n"
				+ "      \"key\": \"SCRUM\"\r\n"
				+ "    },\r\n"
				+ "    \"summary\": \"Create issue using API\",\r\n"
				+ "    \"description\": {\r\n"
				+ "      \"type\": \"doc\",\r\n"
				+ "      \"version\": 1,\r\n"
				+ "      \"content\": [\r\n"
				+ "        {\r\n"
				+ "          \"type\": \"paragraph\",\r\n"
				+ "          \"content\": [\r\n"
				+ "            {\r\n"
				+ "              \"text\": \"Creating issue from Postman API\",\r\n"
				+ "              \"type\": \"text\"\r\n"
				+ "            }\r\n"
				+ "          ]\r\n"
				+ "        }\r\n"
				+ "      ]\r\n"
				+ "    },\r\n"
				+ "    \"issuetype\": {\r\n"
				+ "      \"name\": \"Task\"\r\n"
				+ "    }\r\n"
				+ "  }\r\n"
				+ "}\r\n"
				+ " ")
		.log().all()
		.when()
		.post("rest/api/3/issue").
		then().log().all().assertThat().statusCode(201).contentType("application/json")		
		.extract().response().asString();		 	
		JsonPath js = new JsonPath(createIssueResponse);		
		String issueId = js.getString("id");		
		System.out.println(issueId);	
	}

}
