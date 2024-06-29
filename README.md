Rebecca Ovalles - D287 - Java Frameworks

Commit with a message and push when you complete each of the tasks listed below (e.g., parts C to J).
Each note should include the prompt, file name, line number, and change. 

C. Customize the HTML user interface for your customer's application. The user interface should include the
   shop name, the product names, and the names of the parts. 
   File name: mainscreen.html, line 14 - updated Title to Your Laptop Shop
   File name: mainscreen.html, line 19 - updated h1 to Shop Laptops
   File name: mainscreen.html, line 21 - updated h2 to Parts & Accessories

D. Add an "About" page to the application to describe your chosen customer;s company to web viewers and include
   navigation to and from the "About" page and the main screen.
   File name: about.html, line 14 - added About as title name
   File name: about.html, line 16-22 - added a div container with a few sentences about the company
   File name: about.html, line 19 - added a button to the mainscreen.html page that links to the about.html page
   File name: mainscreen.html, line 21 - added a button to the about.html page that links to the mainscreen.html page

E. Add a sample inventory appropraite for your chosen store to the application. You should have five parts and five
   products in your sample inventory and should not overwrite existing data in the database. Note: Make sure the sample
   inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate
   for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate
   items are added, make a "multi-pack" part.
   File name: BootStrapData.java, line 42 - added an if statement so parts are added only when lists are empty
   File name: BootStrapData.java, line 43-49 - added part 1: motherboard
   File name: BootStrapData.java, line 51-57 - added part 2: privacy screen
   File name: BootStrapData.java, line 59-65 - added part 3: charger
   File name: BootStrapData.java, line 67-73 - added part 4: keyboard
   File name: BootStrapData.java, line 75-81 - added part 5: ssd
   File name: BootStrapData.java, line 83-87 - added a print statement for outsourced parts
   File name: BootStrapData.java, line 89 - added an if statement so products are only added when lists are empty
   File name: BootStrapData.java, line 90-99 - added and saved 5 products: lenovo, dell, asus, alienware, macbook

F. Add a "Buy Now" button to your product list. Your "Buy Now" button must meet each of the following parameters: 
   The "Buy Now" button must be next to the buttons that update and delete products. The button should decrement the 
   inventory of that product by one. It should not affect the inventory of any of the associated parts. Display a message
   that indicates the success or failure of a purchase. 
   File name: mainscreen.html, line 87 - added a Buy Now button right after the update and delete buttons
   File name: BuyNowController.java, line 1-17 - created a method called BuyNowController and imported necessary packages
   File name: BuyNowController.java, line 19-20 - notated the controller and public class BuyNowController
   File name: BuyNowController.java, line 22-23 - notated the autowired and created a private object to call on decrementing inventory
   File name: BuyNowController.java, line 25 - created the GetMapping /buynow URL for the Buy Now button
   File name: BuyNowController.java, line 26-27 - created a public string method buynow with a requestparam to grab the productID
   File name: BuyNowController.java, line 28 - used an optional product object to get its value from the product repository's productID
   File name: BuyNowController.java, line 30 - created a product object and set it equal to the optional product
   File name: BuyNowController.java, line 31-34 - used an if statement to decrement the inventory by one
   File name: BuyNowController.java, line 35 - used a return statement to return successfulpurchase.html page for successful purchase
   File name: BuyNowController.java, line 36 - used a return statement to return a failedpurchase.html page for purchase failure
   File name: successfulpurchase.html, line 14 - added a title 'Success!'
   File name: successfulpurchase.html, line 17-21 - added a container to add a thank you for your purchase and a button to link back to mainscreen.html
   File name: failedpurchase.html, line 14 - added a title 'Something went wrong!'
   File name: failedpurchase.html, line 17-21 - added a container stating something went wrong and a button to return to mainscreen.html

G. Modify the parts to track maximum and minimum inventory by doing the following: Add additional fields to the part
   entity for maximum and minimum inventory. Modify the sample inventory to include the maximum and minimum fields. Add
   to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the
   maximum and minimum values. Rename the file the persistent storage is saved to. Modify the code to enforce that the 
   inventory is between or at the minimum and maximum value.
   File name: Part.java, line 32-34 - added int minimum and private int maximum
   File name: Part.java, line 44 - added int minimum and int maximum as parameters to the constructor
   File name: Part.java, line 48-49 - added the new int minimum and int maximum fields in constructor
   File name: Part.java, line 89-95 - added getter and setter for both minimum and maximum fields
   File name: BootStrapData.java, line 47-48 - set the min and max inventory for motherboard
   File name: BootStrapData.java, line 57-58 - set the min and max inventory for privacy screen
   File name: BootStrapData.java, line 67-68 - set the min and max inventory for charger
   File name: BootStrapData.java, line 77-78 - set the min and max inventory for keyboard
   File name: BootStrapData.java, line 87-88 - set the min and max inventory for ssd
   File name: InhousePartForm.html, line 24-25 - added text input so the user can set the minimum and max inventory
   File name: OutsourchedPartForm.html, line 25-26 - added text input so the user can set the minimum and max inventory
   File name: mainscreen.html, line 40-41 - added minimum and maximum product column headers to mainscreen
   File name: mainscreen.html, line 50-51 - added minimum and maximum product table values to mainscreen
   File name: application.properties, line 6 - renamed the file to D287-Ovalles
   File name: Part.java, line 99 - added a method to check if inventory is between minimum and maximum inventory
   File name: AddInhousePartController.java, line 45-51 - used isInventoryValid method to ensure minimum and maximum inventory is within 0 and 100
   File name: AddOutsourcedPartController.java, line 46-52 - used isInventoryValid method to ensure minimum and maximum inventory is within 0 and 100

H. Add validation for between or at the max and min fields. The validation must include the following: Display error
   messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
   Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
   Display error messages when adding and updating parts if the inventory is greater than the maximum. 
   File name: productForm.html, line 40-41 - added minimum and maximum columns headers to available parts
   File name: productForm.html, line 50-51 - added minimum and maximum rows and temp values to available parts
   File name: productForm.html, line 64-65 - added minimum and maximum column headers to associated parts
   File name: productForm.html, line 74-75 - added minimum and maximum rows and temp values to associated parts
   File name: AddInhousePartController.java, line 47 - added bindingResult to display an error message when adding updating products or parts is less than the minimum number in inventory 
   File name: AddInhousePartController.java, line 49 - added bindingResult to display an error message when adding updating products or parts is greater than the maximum number in inventory
   File name: AddOutsourcedPartController.java, line 48 - used bindingResult to display error message when adding updating products or parts is less than the minimum number in inventory
   File name: AddOutsourcedPartController.java, line 50 - used bindingResult to display error message when adding updating products or parts is greater than the maximum number in inventory
   File name: EnufPartsValidator.java, line 37 - added an if statement that would return false so as to ensure associated parts for the product wouldn't fall below the minimum inventory
   File name: ValidEnufParts.java, line 20 - fixed the error message to replace 'aren't' with 'are not' since apostrophe's do not show on localhost:8080
   File name: AddInhousePartController.java, line 47 & 49 - updated error messages to state inventory cannot below or above maximum inventory
   File name:AddOutsourcedPartController.java, line 48 & 50 - updated error messages to state inventory cannot be below or above maximum inventory
   REVISION TO STEP H: 
   File name: AddOutsourcedPartController.java, line 46 - updated the else if statement to just an if statement and added in a missing ! to accurately display error messages
   File name: AddOutsourcedPartController.java, line 53 - removed the else bracket entirely
   File name: AddInhousePartController.java, line 52 - removed the else bracket entirely
   File name: AddInhousePartController.java, line 45 - updated the else if statement to just an if statement
   File name: ValidEnufParts.java, line 20 - added onto error message indicating part inventory would be less than the minimum inventory
   File name: Part.java, line 32 & 34 - added private to int minimum and int maximum
   File name: Part.java, line 44 - added in the int minimum, int maximum as parameters to the constructor
   File name: Part.java, line 52 - removed the int minimum and int maximum parameters from the constructor
   File name: Part.java, line 48-49 - added int minimum and int maximum to the constructor fields
   File name: Part.java, line 57-58 - removed the int minimum and int maximum from the constructor fields

I. Add at least two unit tests for the maximum and minimum fields to PartTest class in the test package. 
   File name: PartTest.java, line 160-167 - created first unit test for the maximum field
   File name: PartTest.java, line 169-176 - created second unit test for the minimum field

J. Remove the class files for any unused validators in order to clean your code. 
   File name: DeletePartsValidator.java, all lines - deleted entire validator as there were no usages in code