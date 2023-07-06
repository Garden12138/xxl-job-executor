package com.garden.xxljob.executor.jobhandler;

import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;

public class StartXxlJob {

    @XxlJob("startXxlJobHandler")
    public void startXxlJobHandler() throws Exception {
        XxlJobHelper.log("xxl-job glue starting...");
        // default success
    }

}
