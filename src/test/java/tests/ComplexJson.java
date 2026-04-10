package tests;

import org.testng.annotations.Test;

import files.Payload;
import io.restassured.path.json.JsonPath;

public class ComplexJson {

	@Test
	public void NestedComplexJson() {

		JsonPath js = new JsonPath(Payload.CoursePrice());

		// 1. Print No of courses returned by API
		int size = js.getInt("courses.size()");
		System.out.println(size);

		// 2.Print Purchase Amount
		int purchaseAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println(purchaseAmount);

		// 3. Print Title of the first course
		String fristtitle = js.getString("courses[0].title");
		System.out.println("Title of the first course: " + fristtitle);

		// 4. Print All course titles and their respective Prices

		for (int i = 0; i < size; i++) {
			String CourseName = js.getString("courses[" + i + "].title");
			System.out.println(CourseName);
			int CoursePrice = js.getInt("courses[" + i + "].price");
			System.out.println(CoursePrice);

			// Print Copies
			int CourseCopies = js.getInt("courses[" + i + "].copies");
			System.out.println(CourseCopies);

		}
		System.out.println("Print no of copies sold by RPA Course");
		for (int i = 0; i < size; i++) {
			String CourseName = js.getString("courses[" + i + "].title");
			if (CourseName.equalsIgnoreCase("RPA")) {
				String SoldCopies = js.getString("courses[" + i + "].copies");
				System.out.println(SoldCopies);
			}
		}

	}

}
