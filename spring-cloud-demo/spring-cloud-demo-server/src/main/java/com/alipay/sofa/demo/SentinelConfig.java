package com.alipay.sofa.demo;
//
//import com.alibaba.cloud.sentinel.SentinelProperties;
//import com.alibaba.cloud.sentinel.datasource.RuleType;
//import com.alibaba.cloud.sentinel.datasource.config.DataSourcePropertiesConfiguration;
//import com.alibaba.cloud.sentinel.datasource.config.NacosDataSourceProperties;
//import com.alibaba.csp.sentinel.datasource.Converter;
//import com.alibaba.csp.sentinel.datasource.nacos.NacosDataSource;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.TreeMap;

/**
 * @author xueliu
 * @version SentinelConfig.java, v 0.1 2024/9/23 14:32 xueliu Exp $
 */
//@Configuration
//public class SentinelConfig {
//
//    @Value("${registry.address}")
//    private String serverAddr;
//
//    @Value("${registry.username}")
//    private String username;
//
//    @Value("${registry.password}")
//    private String password;
//
//    @Value("${registry.tenant}")
//    private String namespace;
//
//    @Value("${spring.application.name}")
//    private String appName;
//
//    @Autowired
//    private SentinelProperties properties;
//
//
//    @Bean
//    public void flowDataSource() {
//        String dataId = namespace + "-" + appName;
//        String groupId = "FLOW_RULES";
//        String ruleType = "flow";
//        String dataType = "json";
//        TreeMap<String, DataSourcePropertiesConfiguration> datasourceMap = new TreeMap<>();
//
//        NacosDataSourceProperties propertie = new NacosDataSourceProperties();
//        propertie.setDataId(dataId);
//        propertie.setGroupId(groupId);
//        propertie.setRuleType(RuleType.FLOW);
//        propertie.setDataType(dataType);
//        propertie.setNamespace(namespace);
//
//        DataSourcePropertiesConfiguration dataSourceConfig1 = new DataSourcePropertiesConfiguration(propertie);
//        datasourceMap.put("flow", dataSourceConfig1);
//        properties.setDatasource(datasourceMap);
//    }
//}
