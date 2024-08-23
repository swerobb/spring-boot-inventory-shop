# READ ME FILE FOR D287 JAVA FRAMEWORKS PROJECT

    SECTION C NOTES
*C. Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.*
*Note: Do not remove any elements that were included in the screen. You may add any additional elements you would like or any images, colors, and styles, although it is not required.*

    FILE NAME   
        mainscreen.html

    LINE NUMBERS 
        13 - 17, 18, 19, 25, 57

    CHANGES MADE
        Lines 13 to 17, I added a style rule to set the backgound color to blanchedalmond
        Line 18 edited the title shown on the browser tab  to "Sunny Sneakers"
        Line 23 edited the H1 heading name to "Sunny Sneaker Shop"
        Line 23 added a style attribute to center the H1 heading
        Line 25 changed h2 heading to "Sneaker Accessories"
        Line 57 changed h2 heading to "Sneakers" 


###
    SECTION  D NOTES 
*D. Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.*
    
    FIlE NAMES
        about.html
        mainscreen.html
        AboutController.java
    
    LINE NUMBERS
        1 - 26 on about.html
        95-99 on mainscreen.html
        1-13 on AboutController.java
        
    
    CHANGES MADE
         In path /main/resources/templates I created an about.html file
         On lines 21-23 on the about page I added a nav buton to redirect back to the main screen
         On lines 95-99 on the main screen I added a nav button that redirects to the about page
         In path /src/main/java/controllers I created AboutController file to handle the about page
### 
    SECTION  E NOTES 

*E. Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.*

*Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.*

    FILE NAME
        BootStrapData.java

    LINE NUMBERS
        44-127 on BootStrapData.java

    CHANGES MADE
        On line 43 added an if statement to check if the partRepository and productRepository are empty before adding sample inventory
        On lines 45-79 created instances of the OutsourcedPart class, representing sneaker accessories
        On lines 82-118 created instances of the Product class, represents sneaker products
        On line 112 I created a print statement to the console to verify the inventory was added to the database


### SECTION  F NOTES 
F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
- The “Buy Now” button must be next to the buttons that update and delete products.
- The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
- Display a message that indicates the success or failure of a purchase. 
    

        FILE NAME
            mainscreen.html

        LINE NUMBERS
            91-94 on mainscreen.html

        CHANGES MADE
            Added "Buy Now" button that will work for each product
            

### SECTION  G NOTES
G.  Modify the parts to track maximum and minimum inventory by doing the following:
•  Add additional fields to the part entity for maximum and minimum inventory.
•  Modify the sample inventory to include the maximum and minimum fields.
•  Add to the In housePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
•  Rename the file the persistent storage is saved to.
•  Modify the code to enforce that the inventory is between or at the minimum and maximum value.


### SECTION H NOTES
H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:
•  Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
•  Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
•  Display error messages when adding and updating parts if the inventory is greater than the maximum.


### SECTION I NOTES
I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.


### SECTION J NOTES
J.  Remove the class files for any unused validators in order to clean your code.