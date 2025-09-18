INSERT IGNORE INTO `sentinel_degrade_rule` (instance_id, app_name, `rule_name`, enable, rule_config, operator, gmt_create, gmt_modified)
VALUES
('b74e8ce0ed', 'provider-App', 'testCircuitbreak0', '0', '{"resource":"/getdata","limitApp":"default","grade":0,"count":5000,"slowRatioThreshold":0.8,"timeWindow":20,"minRequestAmount":5,"statIntervalMs":10000}', NULL,NOW(), NOW()),
('b74e8ce0ed', 'provider-App', 'testCircuitbreak1', '0', '{"resource":"/getdata","limitApp":"default","grade":1,"timeWindow":20,"minRequestAmount":5,"statIntervalMs":10000,"count":0.8}', NULL,NOW(), NOW()),
('b74e8ce0ed', 'provider-App', 'testCircuitbreak2', '0', '{"resource":"/getdata","limitApp":"default","grade":2,"timeWindow":20,"minRequestAmount":5,"statIntervalMs":10000,"count":20}', NULL,NOW(), NOW());

INSERT IGNORE INTO `sentinel_flow_rule` (instance_id, app_name, `rule_name`, enable, rule_config, operator, gmt_create, gmt_modified)
VALUES
('b74e8ce0ed', 'provider-App', 'testLimit', '0', '{"flowType":0,"resource":"/getdata","limitApp":"default","grade":1,"strategy":0,"controlBehavior":0,"count":10}', NULL,NOW(), NOW()),
('b74e8ce0ed', 'provider-App', 'testParamLimit', '0', '{"flowType":1,"resource":"/getdata","limitApp":"default","grade":1,"strategy":0,"durationInSec":30,"count":20,"paramIdx":"0"}', NULL,NOW(), NOW()),
('b74e8ce0ed', 'provider-App', 'testSystem', '0', '{"flowType":2,"resource":"-","limitApp":"default","grade":1,"strategy":0,"count":"100"}', NULL,NOW(), NOW());

INSERT IGNORE INTO router_object (instance_id, object_id, type, operator, gmt_create, gmt_modified)
VALUES
('b74e8ce0ed', '1', '0', 'operator-openapi', NOW(), NOW())
('b74e8ce0ed', 'provider-App', '1', 'operator-openapi', NOW(), NOW())


INSERT IGNORE INTO `router_rule` (instance_id , app_name, enabled, priority, dispatch_object_id, version, content, name, operator, gray_condition, gmt_create, gmt_modified)
VALUES
('b74e8ce0ed', 'provider-App', '0', '1', '1', '1', '[{"id":"4bf1fe0dd02e4bbc8702b03e1a982184","type":"router_normal","conditions":[{"type":"system","field":"sourceIp","operation":"equal","value":["172.24.129.204"]}],"destinations":[{"weight":100,"action":"FORWARD","destination":[{"type":"system","field":"routeLabel","operation":"equal","value":["1"]}]}],"name":"rule1","orderNum":6,"faultProtection":1,"fallback":1,"enabled":1}]', 'testRoute0', 'operator-openapi', '{"ips":[],"zones":[]}',NOW(), NOW()),
('b74e8ce0ed', 'provider-App', '0', '1', '2', '1', '[{"id":"f7d56718709c45f29f535582eab6af9f","type":"router_normal","conditions":[],"destinations":[{"weight":100,"action":"FORWARD","destination":[{"type":"system","field":"routeLabel","operation":"equal","value":["2"]}]}],"name":"rule1","orderNum":5,"faultProtection":1,"fallback":1,"enabled":1}]', 'testRoute1', 'operator-openapi', '{"ips":[],"zones":[]}',NOW(), NOW());

INSERT IGNORE INTO `auth_rule` (auth_rule_group_id, name, mode, enabled, gmt_create, gmt_modified)
VALUES
('1', 'testAppBlacklist', 'REJECT', '0', NOW(), NOW()),
('2', 'testAppWhitelist', 'REJECT', '0', NOW(), NOW()),
('3', 'testServiceBlacklist', 'REJECT', '0', NOW(), NOW()),
('4', 'testServiceWhitelist', 'REJECT', '0', NOW(), NOW());

INSERT IGNORE INTO `auth_rule_group` (instance_id, app_name, data_id, service_id, type, scope, enabled, gmt_create, gmt_modified)
VALUES
('b74e8ce0ed', 'provider-App', 'provider-App', 'provider-App', 'BLACKLIST', 'app', '0', NOW(), NOW()),
('b74e8ce0ed', 'provider-App', 'provider-App', 'provider-App', 'WHITELIST', 'app', '0', NOW(), NOW()),
('b74e8ce0ed', 'provider-App', 'provider-App', 'provider-App', 'BLACKLIST', 'service', '0', NOW(), NOW()),
('b74e8ce0ed', 'provider-App', 'provider-App', 'provider-App', 'WHITELIST', 'service', '0', NOW(), NOW());

INSERT IGNORE INTO `downgrade_rule` (instance_id, group_id, data_id, description, mode, rule_body, operator, gmt_create, gmt_modified, resource_id)
VALUES
('b74e8ce0ed', '1', 'provider-App/provider/postdata','testDegrade', 'intercept', '{"actions":[{"enabled":true,"extension":[{}],"type":"REJECT"}],"conditions":[{"field":"destination.service.name","operation":"EQUAL","type":"SYSTEM","value":["provider-App/provider/postdata"]},{"field":"destination.method.name","operation":"EQUAL","type":"SYSTEM","value":["POST"]}],"desc":"testDegrade","enabled":true,"logConfig":{"enabled":true,"level":"WARN"},"modifiedTime":1731292908441,"ruleDbId":0}', NULL, NOW(), NOW(), 'b74e8ce0ed|consumer-App|provider-App/provider/postdata|GET');


INSERT IGNORE INTO `downgrade_rule_group` (instance_id, app_name, type, enabled, operator, gmt_create, gmt_modified)
VALUES
('b74e8ce0ed', 'consumer-App', 'SOFA', '1', NULL, NOW(), NOW());



INSERT IGNORE INTO `fault_tolerance_rule` (instance_id, app_name, rule_name, enabled, rule_config, operator, gmt_create, gmt_modified, direction)
VALUES
('b74e8ce0ed', 'consumer-App', 'testFaulttolerance','0', '{"direction":"client","ruleItemList":[{"action":{"type":"REJECT"},"configs":{"exceptionRateMultiple":1.0,"exceptionTypes":["500","501","502","503","504","505","506","507","508","509","510","511"],"leastExceptionRate":20.0,"leastWindowCount":10,"maxIpCount":3,"recoverTime":180,"timeWindow":30},"ruleDbId":0}]}',NULL,NOW(), NOW(), 'client');
