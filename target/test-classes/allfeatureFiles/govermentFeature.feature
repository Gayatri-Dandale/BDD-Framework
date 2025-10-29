Feature: Goverment copyright application

  Scenario Outline: Test goverment register page 
    Given user is on register page of goverment website
    When user enter title as "<Title>" and firstname as "<Name>" and lastname as "<SirName>"
    And user adresss as "<Adresss1>" and town as "<City>"
    And user select  contrii as "<Country>" and statee as "<State>"
    And user select nationalityy as "<Nationality>" and zip as "<PinCode>"
    And user enter mail as "<EmailID>" and Number As "<MobileNo>"
    And user select UserButton as "<userType>"
    And user validate currentURL

    Examples:
      | Title | Name    | SirName | Adresss1 | City  | Country | State       | Nationality | PinCode | EmailID               | MobileNo   | userType     |
      | Mr.   | Ranjeet | Patil   | Satara   | Karad | India   | MAHARASHTRA | Indian      | 415114  | ranjeet@123.gmail.com | 9146694093 | Society User |
