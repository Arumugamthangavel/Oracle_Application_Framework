          // HEADER SEARCH EVENT
           if("searchHeader".equals(event))
          {
              writeLog(pageContext, "INSIDE HEADER SEARCH", 4);

              String invoiceNum = null;
              String vendorName = null;
              String vendorSite = null;
              String invoiceDate = null;
              String invoiceAmount = null;
              String invoiceType = null;
              String invoiceCurrencyCode = null;
              String fromDate = null;
              String toDate = null;


              // parameter from items

              try
              {
                  invoiceNum = pageContext.getParameter("InvoiceNumberIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Number Exception --> " + e, 4);
              }

              try
              {
                  vendorName = pageContext.getParameter("VendorNameIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Vendor Name Exception --> " + e, 4);
              }

              try
              {
                  vendorSite = pageContext.getParameter("VendorSiteIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Vendor Site Exception --> " + e, 4);
              }

              try
              {
                  invoiceDate = pageContext.getParameter("InvoiceDateIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Date Exception --> " + e, 4);
              }

              try
              {
                  invoiceAmount = pageContext.getParameter("InvoiceAmountIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Amount Exception --> " + e, 4);
              }

              try
              {
                  invoiceType = pageContext.getParameter("InvoiceTypeIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Type Exception --> " + e, 4);
              }

              try
              {
                  invoiceCurrencyCode = pageContext.getParameter("InvoiceCurCodeIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "Invoice Currency Exception --> " + e, 4);
              }

              try
              {
                  fromDate = pageContext.getParameter("FromDateIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "From Date Exception --> " + e, 4);
              }

              try
              {
                  toDate = pageContext.getParameter("ToDateIT");
              }
              catch(Exception e)
              {
                  writeLog(pageContext, "To Date Exception --> " + e, 4);
              }
              
              writeLog(pageContext, "Vendor name from user ---> " + vendorName, 4);


                //Callable statement
                

                 //Callable statement
                
              //where class for header invoice table

              String whereClause = "1=1";
                
                
                
              if(invoiceNum != null && !invoiceNum.equals(""))
              {
                  whereClause = whereClause + " and invoice_num = '" + invoiceNum + "'";
              }

              if(vendorName != null && !vendorName.equals(""))
              {
                  whereClause = whereClause + " and vendor_name = '" + vendorName + "'";
              }

              if(vendorSite != null && !vendorSite.equals(""))
              {
                  whereClause = whereClause + " and vendor_site = '" + vendorSite + "'";
              }

              if(invoiceAmount != null && !invoiceAmount.equals(""))
              {
                  whereClause = whereClause + " and invoice_amount = " + invoiceAmount;
              }

              if(invoiceType != null && !invoiceType.equals(""))
              {
                  whereClause = whereClause +  " and invoice_type_lookup_code = '" + invoiceType + "'";
              }

              if(invoiceCurrencyCode != null && !invoiceCurrencyCode.equals(""))
              {
                  whereClause = whereClause +  " and invoice_currency_code = '" + invoiceCurrencyCode + "'";
              }

              if(invoiceDate != null && !invoiceDate.equals(""))
              {
                  whereClause = whereClause +   " and invoice_date >= TO_DATE('" + invoiceDate + "','DD-Mon-YYYY')" +
                                                " and invoice_date < TO_DATE('" + invoiceDate + "','DD-Mon-YYYY') + 1";
              }

              if(fromDate != null && !fromDate.equals("") &&
                 toDate != null && !toDate.equals(""))
              {
                  whereClause = whereClause +   " and invoice_date >= TO_DATE('" + fromDate + "','DD-Mon-YYYY')" +
                                                " and invoice_date < TO_DATE('" + toDate + "','DD-Mon-YYYY') + 1";
              }
              else if(fromDate != null && !fromDate.equals(""))
              {
                  whereClause = whereClause + " and invoice_date >= TO_DATE('" + fromDate + "','DD-MON-YYYY')";
              }
              else if(toDate != null && !toDate.equals(""))
              {
                  whereClause = whereClause + " and invoice_date < TO_DATE('" + toDate + "','DD-MON-YYYY') + 1";
              }


              //header table execute

              writeLog(pageContext, "HEADER WHERE CLAUSE --> " + whereClause, 4);

              hVO.setWhereClause(whereClause);
              hVO.executeQuery();

              writeLog(pageContext, "HEADER SEARCH COMPLETED", 4);
          }

