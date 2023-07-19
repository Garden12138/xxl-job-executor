package com.garden.xxljob.executor.config;

import com.garden.xxljob.executor.jobhandler.StartXxlJob;
import com.xxl.job.core.executor.impl.XxlJobSimpleExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Properties;

public class XxlJobConfig {
    private static Logger logger = LoggerFactory.getLogger(XxlJobConfig.class);


    private static XxlJobConfig instance = new XxlJobConfig();

    public static XxlJobConfig getInstance() {
        return instance;
    }


    private XxlJobSimpleExecutor xxlJobExecutor = null;

    /**
     * init
     */
    public void initXxlJobExecutor(String[] args) {

        // load executor prop from args
        Properties propFromArgs = loadArgs(args);
        // load executor prop from properties
        Properties propFromProperties = loadProperties("xxl-job-executor.properties");
        // init executor
        xxlJobExecutor = new XxlJobSimpleExecutor();
        xxlJobExecutor.setAdminAddresses(null == propFromArgs.getProperty("xxl.job.admin.addresses") ? propFromProperties.getProperty("xxl.job.admin.addresses") : propFromArgs.getProperty("xxl.job.admin.addresses"));
        xxlJobExecutor.setAccessToken(null == propFromArgs.getProperty("xxl.job.accessToken") ? propFromProperties.getProperty("xxl.job.accessToken") : propFromArgs.getProperty("xxl.job.accessToken") );
        xxlJobExecutor.setAppname(null == propFromArgs.getProperty("xxl.job.executor.appname") ? propFromProperties.getProperty("xxl.job.executor.appname") : propFromArgs.getProperty("xxl.job.executor.appname"));
        xxlJobExecutor.setAddress(null == propFromArgs.getProperty("xxl.job.executor.address") ? propFromProperties.getProperty("xxl.job.executor.address") : propFromArgs.getProperty("xxl.job.executor.address"));
        xxlJobExecutor.setIp(null == propFromArgs.getProperty("xxl.job.executor.ip") ? propFromProperties.getProperty("xxl.job.executor.ip") : propFromArgs.getProperty("xxl.job.executor.ip"));
        xxlJobExecutor.setPort(null == propFromArgs.getProperty("xxl.job.executor.port") ? Integer.valueOf(propFromProperties.getProperty("xxl.job.executor.port")) : Integer.valueOf(propFromArgs.getProperty("xxl.job.executor.port")));
        xxlJobExecutor.setLogPath(null == propFromArgs.getProperty("xxl.job.executor.logpath") ? propFromProperties.getProperty("xxl.job.executor.logpath") : propFromArgs.getProperty("xxl.job.executor.logpath"));
        xxlJobExecutor.setLogRetentionDays(null == propFromArgs.getProperty("xxl.job.executor.logretentiondays") ? Integer.valueOf(propFromProperties.getProperty("xxl.job.executor.logretentiondays")) : Integer.valueOf(propFromArgs.getProperty("xxl.job.executor.logretentiondays")));
        // registry job bean
        xxlJobExecutor.setXxlJobBeanList(Arrays.<Object>asList(new StartXxlJob()));
        // start executor
        try {
            xxlJobExecutor.start();
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
        }
    }

    /**
     * destroy
     */
    public void destroyXxlJobExecutor() {
        if (xxlJobExecutor != null) {
            xxlJobExecutor.destroy();
        }
    }


    public static Properties loadProperties(String propertyFileName) {
        InputStreamReader in = null;
        try {
            ClassLoader loder = Thread.currentThread().getContextClassLoader();

            in = new InputStreamReader(loder.getResourceAsStream(propertyFileName), "UTF-8");
            ;
            if (in != null) {
                Properties prop = new Properties();
                prop.load(in);
                return prop;
            }
        } catch (IOException e) {
            logger.error("load {} error!", propertyFileName);
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    logger.error("close {} error!", propertyFileName);
                }
            }
        }
        return null;
    }

    public static Properties loadArgs(String[] args) {
        Properties prop = new Properties();
        for (String arg : args) {
            int eqIndex = arg.indexOf("=");
            prop.setProperty(arg.substring(0, eqIndex), arg.substring(eqIndex + 1));
            logger.info(prop.toString());
        }
        return prop;
    }

}
