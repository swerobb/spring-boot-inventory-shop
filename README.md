# READ ME FILE FOR D287 JAVA FRAMEWORKS PROJECT

#### SECTION C
*C. Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.*
*Note: Do not remove any elements that were included in the screen. You may add any additional elements you would like or any images, colors, and styles, although it is not required.*

                                        SECTION C NOTES

    FILE NAME   
        mainscreen.html

    CHANGES MADE
        Lines 13 to 17, I added a style rule to set the backgound color to blanchedalmond
        Line 18 edited the title shown on the browser tab  to "Sunny Sneakers"
        Line 23 edited the H1 heading name to "Sunny Sneaker Shop"
        Line 23 added a style attribute to center the H1 heading
        Line 25 changed h2 heading to "Sneaker Accessories"
        Line 57 changed h2 heading to "Sneakers"

#### SECTION  D 
*D. Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.*

                                        SECTION D NOTES

    FIlE NAMES
        about.html
        mainscreen.html
        AboutController.java

    CHANGES MADE
         In path /main/resources/templates I created an about.html file
         On lines 21-23 on the about page I added a nav buton to redirect back to the main screen
         On lines 95-99 on the main screen I added a nav button that redirects to the about page
         In path /src/main/java/controllers I created AboutController file to handle the about page

#### SECTION  E
*E. Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.*

*Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.*
    
                                        SECTION E NOTES

    FILE NAME
          BootStrapData.java

    CHANGES MADE
          On line 43 added an if statement to check if the partRepository and productRepository are empty before adding sample inventory
          On lines 45-79 created instances of the OutsourcedPart class, representing sneaker accessories
          On lines 82-118 created instances of the Product class, represents sneaker products
          On line 112 I created a print statement to the console to verify the inventory was added to the database

#### SECTION  F
*F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:*

*- The “Buy Now” button must be next to the buttons that update and delete products.*

*- The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.*

*- Display a message that indicates the success or failure of a purchase.*
    
                                        SECTION F NOTES

        FILE NAMES
            AddPartController.java
            AddProductController.java
            EnufPartsValidator.java
            mainscreen.html
            MainScreenController.java
            PartService.java
            PartServiceImpl.java
            PriceProductValidator.java
            ProductService.java
            ProductServiceImpl.java

        CHANGES MADE
            *In AddPartController.java
                On line 56 I changed the 'findById' method to use 'Long'/ swapped the use of int data type for long data type 
            
            *In AddProductController.java
                On line 59 updated the method call to remove a cast to 'int' and added .orElse(null) for support to 'Optional'
                On line 78 updated the method call to remove a cast to 'int' and added .orElse(null) for support to 'Optional'
                On line 97 updated the parameter in this method to change the data type from 'int' to 'Long'
                On line 100 added .orElse(null) for support to 'Optional'
                On line 116 updated the parameter in this method to change the data type from 'int' to 'Long'
                On line 118 On line 100 added .orElse(null) for support to 'Optional'
                On line 136 updated the parameter in this method to change the data type from 'int' to 'Long'
                On line 159 updated the parameter in this method to change the data type from 'int' to 'Long'
            
            *In EnufPartsValidator.java
                On line 34 updated EnufPartsValidator class to use Long instead of int for product IDs and added .orElse(null) to handle 'Optional'

            *In mainscreen.html 
                On line 24-26 added a bootstrap alert box that will show success or failure of each product purchase
                On lines 91-94 Added "Buy Now" button that will work for each product

            *In MainScreenController.java
                On line 13 imported the 'PostMapping' annotation to map HTTP POST requests 
                On line 14 imported the 'RequestParam' annotation to extract and bind web request parameters
                On line 15 imported the 'RedirectAttributes' interface to manages attributes during redirects
                On line 19 imported the 'Optional' class to handle absent values
                On line 60-84 created a controller method to check if product exist and has available inventory
                On line 61 passed in new parameter "RedirectAttributes" in method signature 
                On line 62 check if product is present
                On line 64-69 check inventory and process the purchase by decrementing, updating and printing success message
                On line 70-72 check for out of stock occurances, print message if product is out of stock
                On line 72,75,79 changed theModel.addAttribute to redirectAttributes.addFlashAttribute
                On line 77-80 handled for product not being found in database and print message
                On line 83 redirect back to the main screen displaying updated product information

            *In PartService.java
                On line 16 updated the 'findById'methods parameter to accept 'Long' and not 'int'
                On line 18 updated the 'deleteById'methods parameter to accept 'Long' and not 'int'

            *In PartServiceImpl.java
                On line 40 updated the 'findById'methods parameter to accept 'Long' and not 'int'
                On line 64 updated the 'deleteById'methods parameter to accept 'Long' and not 'int' 

            *In ProductPriceValidator.java
                On line 40 updated the method call to remove a cast to 'int' and added .orElse(null) for support to 'Optional'

            *In ProductService.java
                On line 7 imported 'Optional' class 
                On line 17 I changed the return type from Product to Optional<Product> and the parameter type was changed from int to Long
                On line 19 I changed the parameter type of the 'deleteById' method from int to Long
            
            *In ProductServiceImpl.java
                On line 35 simplified the 'findById' method by updating it to return an 'Optional<Product>' and accept a Long parameter
                On line 46 the deleteById methods parameter was updated to accept a Long and removed the cast from int to Long 
            

#### SECTION  G 
*G.  Modify the parts to track maximum and minimum inventory by doing the following:*

*•  Add additional fields to the part entity for maximum and minimum inventory.*

*•  Modify the sample inventory to include the maximum and minimum fields.*

*•  Add to the In housePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.*

*•  Rename the file the persistent storage is saved to.*

*•  Modify the code to enforce that the inventory is between or at the minimum and maximum value.*

                                        SECTION G NOTES

    FILE NAMES  
        BootStrapData.java
        InHousePartForm.html
        OutsourcedPartForm.html
        Part.java
        PartServiceImpl.java

    CHANGES MADE 

        *In BootStrapData.java
                On line 51 set the minimum inventory amount for part1 of the Outsourced object 
                On line 52 set the maximum inventory amount for part1 of the Outsourced object 
                On line 60 set the minimum inventory amount for part2 of the Outsourced object 
                On line 61 set the maximum inventory amount for part2 of the Outsourced object 
                On line 69 set the minimum inventory amount for part3 of the Outsourced object 
                On line 70 set the maximum inventory amount for part3 of the Outsourced object 
                On line 78 set the minimum inventory amount for part4 of the Outsourced object 
                On line 79 set the maximum inventory amount for part4 of the Outsourced object 
                On line 87 set the minimum inventory amount for part5 of the Outsourced object 
                On line 88 set the maximum inventory amount for part6 of the Outsourced object 

        *In InHousePartForm
                On line 26 added an input field for entering the minimum inventory value with the placeholder "Minimum Inventory"
                On line 27 added an error message if a validation error for minimum inventory value occurs
                On line 29 added an input field for entering the maximum inventory value with the placeholder "Maximum Inventory"
                On line 30 added an error message if a validation error for maximum inventory value occurs
       
         *In OutSourcedPartForm
                On line 27 added an input field for entering the minimum inventory value with the placeholder "Minimum Inventory"
                On line 28 added an error message if a validation error for minimum inventory value occurs
                On line 30 added an input field for entering the maximum inventory value with the placeholder "Maximum Inventory"
                On line 31 added an error message if a validation error for maximum inventory value occurs

        *In Part.java
                On lines 32-37 Added two new fields, minInv and maxInv to the Part class.These fields are annotated with @Column(nullable = true) to show that they can accept null values in the database
                On line 40 added parameters minInv and maxInv to the constructor to allow these fields to be initialized when a new Part object is created
                On lines 55-69 created getters and setters for minInv and maxInv
                On lines 72 -73 created a method to validate if inventory is within the min-max range

        *In PartServiceImpl.java
                On lines 60-61 added a validation step before saving a Part object to the database.

#### SECTION H
*H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:*

*•  Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.*

*•  Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.*

*•  Display error messages when adding and updating parts if the inventory is greater than the maximum.*

                                        SECTION H NOTES

    FILE NAME
        AddInHousePartController.java
        AddOutSourcedPartController.java
        EnufPartsValidator.java
        Part.java 
        BootstrapData.java

    CHANGES MADE
        *In AddInhousePartController.java
                On lines 42-47 added logic to check if inventory is less than min inventory or greater than invetory.If either condition is met then an error message is added to BindingResult object
       
         *In AddOutSourcedPartController.java
                On lines 43-48 added logic to check if inventory is less than min inventory or greater than invetory.If either condition is met then an error message is added to BindingResult object
        
        *In EnufPartsValidator.java
                On line 36 added code to calculate the change (reduction) in inventory if the product object is updated
                On line 37 added a conditional check to see if the inventory reduction would cause any of the parts' inventory to drop below their minimum required inventory level
                On lines 38-41 added constraint violation handling if the case where the inventory reduction would lead to an invalid state by creating a custom validation error
      
        *In Part.java
                On line 51 corrected prior typo, fixed it by assigning the value of minInv to minInv
                On line 52 corrected prior typo, fixed it by assigning the value of maxInv to maxInv
        *In BootstrapData.java
                Lines 49,51,60,69,76,78,85, 87 edited the parts values for setInv and setMinInv

#### SECTION I
*I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.*

                                        SECTION I NOTES

    FILE NAME
        PartTest.java

    CHANGES MADE
        On line 10 added a static import to use the assertThrows method directly in your JUnit 5 test cases
        On line 104-144 added 2 unit tests (testMinInventory and testMaxInventory) to check that the inventory of the Part object does not fall below the defined minimum inventory and does not excced the maximum inventory.an IllegalArgumentException will be thrown and isInvValid() called if conditions are not met

#### SECTION J
*J.  Remove the class files for any unused validators in order to clean your code.*

                                        SECTION J NOTES
    FILE NAME
        DeletePartValidator.java

    CHANGES MADE
         Removed entire file since it was unused to clean up code
        