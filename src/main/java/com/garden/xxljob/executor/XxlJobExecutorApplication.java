package com.garden.xxljob.executor;

import com.garden.xxljob.executor.config.XxlJobConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;


public class XxlJobExecutorApplication {

    private static Logger logger = LoggerFactory.getLogger(XxlJobConfig.class);

    public static void main(String[] args) {

        try {
            // start
            // TODO 需解决启动时未初始化执行器信息问题
            XxlJobConfig.getInstance().initXxlJobExecutor();

            // Blocks until interrupted
            while (true) {
                try {
                    TimeUnit.HOURS.sleep(1);
                } catch (InterruptedException e) {
                    break;
                }
            }
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
        } finally {
            // destroy
            XxlJobConfig.getInstance().destroyXxlJobExecutor();
        }

    }

}
