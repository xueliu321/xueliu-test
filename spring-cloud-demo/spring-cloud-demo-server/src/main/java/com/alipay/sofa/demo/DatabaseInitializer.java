package com.alipay.sofa.demo;

//import org.springframework.beans.factory.InitializingBean;
//import org.springframework.stereotype.Component;
//import javax.sql.DataSource;
//import java.sql.*;
//
////@Component
//public class DatabaseInitializer implements InitializingBean {
//
//    private final DataSource dataSource;
//
//    public DatabaseInitializer(DataSource dataSource) {
//        this.dataSource = dataSource;
//    }
//
//    @Override
//    public void afterPropertiesSet() throws Exception {
//        String sql = "INSERT INTO registry_namespace(instance_id, cluster_name, namespace, namespace_name, detail, gmt_create, gmt_modified, project_id) " +
//                "VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, ?)";
//        try (Connection connection = dataSource.getConnection();
//             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
//            // 设置参数值
//            preparedStatement.setString(1, "1"); // 比如设置第一个参数为整数值 1
//            preparedStatement.setString(2, "000001"); // 设置第二个参数
//            preparedStatement.setString(3, "xueliu"); // 设置第三个参数
//            preparedStatement.setString(4, "xueliu"); // 设置第四个参数为 NULL
//            preparedStatement.setString(5, "xueliu"); // 设置第五个参数为 NULL
//            preparedStatement.setString(6, "xueliu"); // 设置最后一个参数为 NULL
//            // 执行初始化 SQL 语句
//            preparedStatement.executeUpdate();
//        } catch (SQLException e) {
//            // 日志记录或抛出适当的异常
//            throw new Exception("Initialization of database properties failed", e);
//        }
//    }
//}

