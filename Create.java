
        if(event.equals("create"))
        {
            writeLog(pageContext,"inside view event", 4);

            if(reviewVO.isPreparedForExecution())
            {
            reviewEVO.setMaxFetchSize(0);
            reviewEVO.executeQuery();
            
            }
            
            OARow row = (OARow)reviewVO.createRow();
            reviewVO.insertRow(row);
            
            row.setNewRowState(row.STATUS_INITIALIZED);
            writeLog(pageContext, "Ready for data insertion" , 4);
        }
