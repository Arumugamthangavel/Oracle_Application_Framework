            //(Select Flag Deletion) Still in Progress
          if ("alldelete".equals(event))
          {
              writeLog(pageContext, "Inside Select Flag Delete", 4);

              Row[] selectedRows = hVO.getFilteredRows("SelectFlag", "Y");

              writeLog(pageContext,"Selected Invoice Count --> " + selectedRows.length, 4);

              if (selectedRows.length == 0)
              {
                  throw new OAException("Please select at least one invoice to delete.",OAException.WARNING);
              }

              PreparedStatement deleteLinePS = null;
              PreparedStatement deleteHeaderPS = null;

              try
              {
                  String deleteLineSQL = "delete from xxits_ims_inv_line_t_t where invoice_id = ?";
                  String deleteHeaderSQL = "delete from xxits_ims_inv_header_t_t where invoice_id = ?";

                  deleteLinePS = invAM.getOADBTransaction().createPreparedStatement( deleteLineSQL, 1);
                  deleteHeaderPS = invAM.getOADBTransaction().createPreparedStatement(deleteHeaderSQL, 1);

                  for (int i = 0; selectedRows.length > i; i++)
                  {
                      String invIdFordele = null;
                      
                      try
                      {
                      invIdFordele = selectedRows[i].getAttribute("InvoiceId").toString();
                      //employeeNumber = rows[i].getAttribute("EmployeeNumber").toString();
                      }
                      catch(Exception e)
                      {
                                     writeLog(pageContext,"Invoice is null or can't retrived " + e, 4);
                                     invAM.getOADBTransaction().rollback();
                      }
                      
                      if (invIdFordele == null)
                      {
                          throw new SQLException("Invoice ID is null.");
                      }

                      writeLog(pageContext,"Deleting Invoice ID --> " + invIdFordele, 4);

                      // Deleting the invoice lines that have same Invoice ID from header

                      deleteLinePS.setString(1, invIdFordele); //we still inside for loop/ we setting inv line ID for delete PS
                      int deletedLines = deleteLinePS.executeUpdate(); // changing into integer and passing to DB For getting Inv line iD that we need
                      writeLog(pageContext,"Deleted Line Count --> " + deletedLines, 4);

                      // Deleting invoice header of inv ID

                      deleteHeaderPS.setString(1, invIdFordele);
                      int deletedHeaders = deleteHeaderPS.executeUpdate();
                      writeLog(pageContext,"Deleted Header Count --> " + deletedHeaders, 4);
                  }
                  invAM.getOADBTransaction().commit();
                  writeLog(pageContext,"Multiple Invoice Deletion Committed", 4);
              }
              catch (SQLException e)
              {
                  invAM.getOADBTransaction().rollback();
                  writeLog(pageContext,"Multiple Delete Exception --> " + e, 4);
                  throw new OAException("Error occurred while deleting invoices.", OAException.ERROR);
              }
              finally
              {
                  try
                  {
                      if (deleteLinePS != null)
                      {
                          deleteLinePS.close();
                      }
                      if (deleteHeaderPS != null)
                       {
                          deleteHeaderPS.close();
                       }
                  }
                  catch (Exception e)
                  {
                      writeLog(pageContext, "Statement Close Exception --> " + e, 4);
                  }
              }

              // after delete or can't delete. we refresh both View Objects

              hVO.executeQuery();
              lVO.executeQuery();

               // Reset remaining selection flags

              RowSetIterator resetIterator = hVO.createRowSetIterator("ResetSelectFlagIterator"); //Create a separate iterator named StatusIterator.(as placing your finger at the beginning of the book)

              while (resetIterator.hasNext()) //asks if next is available. if so
              {
                  Row row = resetIterator.next(); //get the next row
                  row.setAttribute("SelectFlag", "N");
              }

              resetIterator.closeRowSetIterator();

              throw new OAException("Selected invoices deleted successfully.",OAException.CONFIRMATION);
          }

