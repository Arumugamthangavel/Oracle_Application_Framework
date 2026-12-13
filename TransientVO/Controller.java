//AM connection
    LeadReviewAMImpl am = LeadReviewAMImpl)pageContext.getApplicationModule(webBean);
//VO connection
    OAViewObject transientVO = am.getTransientVO();
//VO execution
    transientVO.executeQuery();
    transientVO.first();

    String mode = pageContext.getParameter("Mode");
    System.out.println("Lead Review Mode --> " + mode);

        if(event.equals("create"))
        {
            writeLog(pageContext,"inside view event", 4);
            
            transientVO.getCurrentRow().setAttribute("ShowApprove", Boolean.FALSE);
            transientVO.getCurrentRow().setAttribute("ShowReject", Boolean.FALSE);
            
            transientVO.getCurrentRow().setAttribute("ShowDraft", Boolean.TRUE);
            transientVO.getCurrentRow().setAttribute("ShowSave", Boolean.TRUE);
            transientVO.getCurrentRow().setAttribute("ShowSubmit", Boolean.TRUE);

        }
    else if ("VIEW".equalsIgnoreCase(mode))
    {
        System.out.println("Inside VIEW Mode");

        transientVO.getCurrentRow().setAttribute("ShowApprove", Boolean.TRUE);
        transientVO.getCurrentRow().setAttribute("ShowReject", Boolean.TRUE);

        transientVO.getCurrentRow().setAttribute("ShowDraft", Boolean.FALSE);
        transientVO.getCurrentRow().setAttribute("ShowSave", Boolean.FALSE);
        transientVO.getCurrentRow().setAttribute("ShowSubmit", Boolean.FALSE);
    }
}
