          if("create".equals(event))
          {
              writeLog(pageContext, "Inside Create Event", 4);

              pageContext.setForwardURL
              (
                  "OA.jsp?page=/xxitscust/oracle/apps/xxitscust/invoice/webui/CreatePG",
                  null,
                  OAWebBeanConstants.KEEP_MENU_CONTEXT,  //Web Beans is an application class in Java that holds business logic and can be called directly from Java code or through Unified Expression Language (EL)
                  null,
                  null,
                  false,
                  OAWebBeanConstants.ADD_BREAD_CRUMB_YES,
                  OAWebBeanConstants.IGNORE_MESSAGES
              );
          }
