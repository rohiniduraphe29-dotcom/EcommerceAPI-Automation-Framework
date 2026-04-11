package tests;
import files.Payload;
import io.restassured.path.json.JsonPath;

	public class NestedJson {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			JsonPath js = new JsonPath(Payload.CoursePrice());
			
			//1. Print No of courses returned by API
			int size= js.getInt("courses.size()");
			System.out.println(size);
			
			//2.Print Purchase Amount
		int purchasecount=	js.getInt("dashboard.purchaseAmount");
		System.out.println(purchasecount);
		
		
		//3. Print Title of the first course
		String firstTitle = js.getString("courses[1].title");
		System.out.println("First Title of course:" + firstTitle);
		
		//4. Print All course titles and their respective Prices
		
		for (int i = 0; i< size; i++)
		{
			
		String courseTitle = js.getString("courses[" + i + "].title");
		   System.out.println(courseTitle);
		  int price= js.getInt("courses ["+ i +"].price");
		  System.out.println(price);
		  int soldCopies = js.getInt("courses ["+ i +"].copies");
			System.out.println(soldCopies);
		}
		
		System.out.println("Print no of copies sold by RPA Course");
		for (int i = 0; i< size; i++)
		{
				String courseTitle = js.getString("courses[" + i + "].title");
				if (courseTitle.equalsIgnoreCase("RPA"))
				{
					int soldCopies = js.getInt("courses ["+ i +"].copies");
					System.out.println(soldCopies);
					break;
				}
		}
		System.out.println("Verify if Sum of all Course prices matches with Purchase Amount");
		int totalSum =0;
		for (int i = 0; i< size; i++) {
			 int price= js.getInt("courses ["+ i +"].price");
			 int soldCopies = js.getInt("courses ["+ i +"].copies");
			 totalSum = totalSum + price * soldCopies;
		}
		System.out.println("Print total sum: " + totalSum);
			 
			 if(purchasecount ==totalSum) {
				 System.out.println("Purchase amount matches ✅");
			 }
				 else {
					 System.out.println("Purchase amount does not Match");
				 }
			 }
			
		
				
			}

