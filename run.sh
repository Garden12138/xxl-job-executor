#!/bin/bash
docker stop xxl-job-executor-springboot
docker rm xxl-job-executor-springboot
docker rmi garden12138/xxl-job-executor-springboot:2.4.0
docker build -t garden12138/xxl-job-executor-springboot:2.4.0 .
docker run --name xxl-job-executor-springboot --restart=always -d -p 18083:8081 -e PARAMS="--xxl.job.admin.addresses=http://114.132.78.39:18081/xxl-job-admin --xxl.job.accessToken=CsjnD0xFU4JfDjQR23UB7YxGoYVcaRx --xxl.job.executor.port=9999" garden12138/xxl-job-executor-springboot:2.4.0