package com.alipay.sofa.demo;

import com.alipay.cloud.common.logging.SpringCloudSofaLogger;
import com.alipay.cloud.sofaservice.log.ServiceGovernLogger;
import com.alipay.cloud.sofaservice.log.ServiceGovernLoggerFactory;
import com.alipay.cloud.sofaservice.log.ServiceGovernStatistics;
import com.alipay.cloud.sofaservice.log.ServiceGovernStatistics;
import com.alipay.cloud.sofaservice.log.ServiceGovernStatistics.StaticEntry;
import com.alipay.cloud.sofaservice.model.service.ServiceGovernType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * @author xueliu
 * @version Main.java, v 0.1 2024/11/19 15:36 xueliu Exp $
 */
public class Main {
//    private static final
    public static void main(String[] args) {
        System.setProperty("logging.level.com.alipay.cloud.servicegovern", "error");
        System.setProperty("logging.path", "./log");
//        LoggerFactory.getLogger(Main.class).error("testtttt");
        ServiceGovernLogger.AUTHORITY.info("77788877777777");
        ServiceGovernLogger.AUTHORITY.error("77777777777");


//        ServiceGovernLogger.SENTINEL_RATELIMIT.info("[RateLimit] Request rate is within the allowed limit.");
//        ServiceGovernLogger.SENTINEL_RATELIMIT.warn("[RateLimit] Request rate is nearing the limit!");
//        ServiceGovernLogger.SENTINEL_RATELIMIT.error("[RateLimit] Request rate exceeded the limit.");
//
//        ServiceGovernLogger.SENTINEL_DEGRADE.info("[Degrade] System is operating normally.");
//        ServiceGovernLogger.SENTINEL_DEGRADE.warn("[Degrade] System is under heavy load, starting degrade measures.");
//        ServiceGovernLogger.SENTINEL_DEGRADE.error("[Degrade] System degradation has occurred due to excessive load.");
//
//        ServiceGovernLogger.AUTHORITY.info("[Authority] User authentication successful.");
//        ServiceGovernLogger.AUTHORITY.warn("[Authority] User permissions are insufficient for this operation.");
//        ServiceGovernLogger.AUTHORITY.error("[Authority] User authentication failed.");
//
//        ServiceGovernLogger.ROUTER.info("[Router] Successfully routed the request.");
//        ServiceGovernLogger.ROUTER.warn("[Router] Routing might be delayed due to network issues.");
//        ServiceGovernLogger.ROUTER.error("[Router] Failed to route the request.");
//
//
//        ServiceGovernLogger.FAULT_TOLERANCE.info("[FaultTolerance] System is fault-tolerant.");
//        ServiceGovernLogger.FAULT_TOLERANCE.warn("[FaultTolerance] System fault tolerance measures are suboptimal.");
//        ServiceGovernLogger.FAULT_TOLERANCE.error("[FaultTolerance] System fault tolerance failed.");
//
//        ServiceGovernLogger.CLUSTER_RATELIMIT.info("[ClusterRateLimit] Cluster rate limit successfully maintained.");
//        ServiceGovernLogger.CLUSTER_RATELIMIT.warn("[ClusterRateLimit] Cluster rate limit is about to be reached.");
//        ServiceGovernLogger.CLUSTER_RATELIMIT.error("[ClusterRateLimit] Cluster rate limit exceeded.");
//
//
//        ServiceGovernLogger.GUARDIAN_RATELIMIT.info("[GuardianRateLimit] Guardian rate limiting is effective.");
//        ServiceGovernLogger.GUARDIAN_RATELIMIT.warn("[GuardianRateLimit] Approaching guardian rate limit.");
//        ServiceGovernLogger.GUARDIAN_RATELIMIT.error("[GuardianRateLimit] Guardian rate limit breached.");
//
//        ServiceGovernLogger.GUARDIAN_CIRCUITBREAK.info("[GuardianCircuitBreak] Circuit is closed; operations normal.");
//        ServiceGovernLogger.GUARDIAN_CIRCUITBREAK.warn("[GuardianCircuitBreak] Circuit half-open; monitoring state.");
//        ServiceGovernLogger.GUARDIAN_CIRCUITBREAK.error("[GuardianCircuitBreak] Circuit is open; service call failed.");
//
//        ServiceGovernLogger.GUARDIAN_FAULTINJECT.info("[GuardianFaultInject] No fault injection active.");
//        ServiceGovernLogger.GUARDIAN_FAULTINJECT.warn("[GuardianFaultInject] Fault injection may affect performance.");
//        ServiceGovernLogger.GUARDIAN_FAULTINJECT.error("[GuardianFaultInject] Fault injection caused a system failure.");
//
//        SpringCloudSofaLogger.RESTFUL_INVOKE.info("FeignClient start executing request");
//        SpringCloudSofaLogger.RESTFUL_INVOKE.warn("FeignClient start executing request");
//        SpringCloudSofaLogger.RESTFUL_INVOKE.error("FeignClient start executing request");
//        SpringCloudSofaLogger.DYNAMIC_CONFIG.info("[NacosDynamicConfigDataSource] init nacos config client for (properties: {})", "config");
//        SpringCloudSofaLogger.DYNAMIC_CONFIG.warn("[NacosDynamicConfigDataSource] init nacos config client for (properties: {})", "config");
//        SpringCloudSofaLogger.DYNAMIC_CONFIG.error("[NacosDynamicConfigDataSource] Invalid dataId, can not get config from nacos server!");

//
//        ServiceGovernStatistics sts = new ServiceGovernStatistics();
//        StaticEntry staticEntry = new StaticEntry("demo-server","/hello","30.249.145.126","30.234.145.126", "i");
//        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
//        scheduler.scheduleAtFixedRate(() -> {
//            sts.statSuccess(ServiceGovernType.DOWNGRADE, staticEntry);
//            sts.statSuccess(ServiceGovernType.AUTHORITY, staticEntry);
//            sts.statSuccess(ServiceGovernType.FAULTTOLERANCE, staticEntry);
//            sts.statSuccess(ServiceGovernType.CLUSTER_RATELIMIT, staticEntry);
//            sts.statSuccess(ServiceGovernType.GUARDIAN_RATELIMIT, staticEntry);
//            sts.statSuccess(ServiceGovernType.GUARDIAN_CIRCUITBREAK, staticEntry);
//            sts.statSuccess(ServiceGovernType.GUARDIAN_FAULTINJECT, staticEntry);
//        }, 0, 5, TimeUnit.SECONDS);
//        scheduler.scheduleAtFixedRate(() -> {
//            sts.statFail(ServiceGovernType.DOWNGRADE, staticEntry);
//            sts.statFail(ServiceGovernType.DOWNGRADE, staticEntry);
//            sts.statFail(ServiceGovernType.AUTHORITY, staticEntry);
//            sts.statFail(ServiceGovernType.FAULTTOLERANCE, staticEntry);
//            sts.statFail(ServiceGovernType.CLUSTER_RATELIMIT, staticEntry);
//            sts.statFail(ServiceGovernType.GUARDIAN_RATELIMIT, staticEntry);
//            sts.statFail(ServiceGovernType.GUARDIAN_CIRCUITBREAK, staticEntry);
//            sts.statFail(ServiceGovernType.GUARDIAN_FAULTINJECT, staticEntry);
//        }, 5, 10, TimeUnit.SECONDS);
//        scheduler.scheduleAtFixedRate(() -> {
//            sts.statObserver(ServiceGovernType.DOWNGRADE, staticEntry);
//            sts.statObserver(ServiceGovernType.DOWNGRADE, staticEntry);
//            sts.statObserver(ServiceGovernType.AUTHORITY, staticEntry);
//            sts.statObserver(ServiceGovernType.FAULTTOLERANCE, staticEntry);
//            sts.statObserver(ServiceGovernType.CLUSTER_RATELIMIT, staticEntry);
//            sts.statObserver(ServiceGovernType.GUARDIAN_RATELIMIT, staticEntry);
//            sts.statObserver(ServiceGovernType.GUARDIAN_CIRCUITBREAK, staticEntry);
//            sts.statObserver(ServiceGovernType.GUARDIAN_FAULTINJECT, staticEntry);
//        }, 5, 15, TimeUnit.SECONDS);


    }
}
