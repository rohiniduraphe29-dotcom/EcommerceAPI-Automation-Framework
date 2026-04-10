package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.Payload;
import io.restassured.path.json.JsonPath;

public class SumValidation {

	    @Test
	    public void coursessumValidation()
		{
			JsonPath js = new JsonPath(Payload.CoursePrice());
	        int size = js.getInt("courses.size()");
	        int totalSum = 0;


	        for (int i = 0; i < size; i++) {
	            int price = js.getInt("courses[" + i + "].price");
	            int soldCopies = js.getInt("courses[" + i + "].copies");
	            totalSum = totalSum + price * soldCopies;
	            System.out.println(totalSum);
	        }

	        System.out.println("Total Sum: " + totalSum);
	        int purchasecount=	js.getInt("dashboard.purchaseAmount");
	        Assert.assertEquals(totalSum, purchasecount);
			 }
			
	    }
	


