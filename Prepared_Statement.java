//Prepared Statement
       PreparedStatement welcomeUser = null;
       ResultSet rs = null;

       try
       {
           String sqlStatement =
               "select user_name " +
               "from fnd_user " +
               "where user_id = ?";

           welcomeUser = invAM.getOADBTransaction().createPreparedStatement(sqlStatement, 1); ///preparing the PS to perform the transaction with Db
           
           writeLog(pageContext,"User Id ---> " + pageContext.getUserId(), 4); //After prepare.We getting the user ID with "getUserId()"

           welcomeUser.setInt(1, pageContext.getUserId()); //set it up againts welcomeUser
           //Assigns the logged-in user ID to the first '1'= place userId = actual value SQL placeholder

           rs = welcomeUser.executeQuery(); //transfer the UserId and SQL query to DB to Execute

           if (rs.next()) //Checking if the Excution worked
           {
                writeLog(pageContext,"Row Exist, So stored it in next row of Result Set", 4);
               
               String userName = rs.getString("user_name"); //Store the getted User_name in userName

               if (userName != null && !userName.equals(""))
               {
                   OAHeaderBean welcomeRegion = (OAHeaderBean)webBean.findChildRecursive("WelcomeRN"); //Web Beans is an application class in Java that holds business logic and can be called directly from Java code or through Unified Expression Language (EL)
                   //above finally which Region is to be used to ddisplay gotten UserID
                   //webBean: Represents the OAF page's web bean hierarchy.
                   // findChildRecursive(): Searches for a child component inside the page hierarchy.
                   // "WelcomeRN": The ID of the component being searched for.
                   // OAHeaderBean: The OAF bean class used for the header.
                   
                   
                   writeLog(pageContext,"User name ---> " + welcomeRegion, 4);
                   
                   if (welcomeRegion != null)
                   {
                       welcomeRegion.setText("Welcome " + userName);
                       
                   }
               }
           }
       }
       catch (Exception e)
       {
           writeLog(pageContext,"can't execute the USER ID Mission.(Failed) " +e , 4);
           e.printStackTrace();
       }
       finally
       {
           try
           {
               if (rs != null)
                   rs.close();

               if (welcomeUser != null)
                   welcomeUser.close();
           }
           catch (Exception e)
           {
               e.printStackTrace(); //this exception give the error log with path of where it is coming from
           }
       }
                    
        // End of Prepared Statement
