package com.thesis.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * MyBatis工具类
 */
public class MyBatisUtil {

    private static SqlSessionFactory sqlSessionFactory;

    static {
        try {
            // 加载db.properties配置文件
            InputStream propsIn = Resources.getResourceAsStream("db.properties");
            Properties props = new Properties();
            props.load(propsIn);

            // 构建包含数据源的配置，需要转义XML特殊字符
            String url = props.getProperty("db.url").replace("&", "&amp;");
            String configContent =
                "<?xml version=\"1.0\" encoding=\"UTF-8\" ?>" +
                "<!DOCTYPE configuration PUBLIC \"-//mybatis.org//DTD Config 3.0//EN\" " +
                "\"http://mybatis.org/dtd/mybatis-3-config.dtd\">" +
                "<configuration>" +
                "  <settings>" +
                "    <setting name=\"mapUnderscoreToCamelCase\" value=\"true\"/>" +
                "    <setting name=\"logImpl\" value=\"STDOUT_LOGGING\"/>" +
                "  </settings>" +
                "  <typeAliases>" +
                "    <typeAlias type=\"com.thesis.entity.User\" alias=\"User\"/>" +
                "    <typeAlias type=\"com.thesis.entity.Thesis\" alias=\"Thesis\"/>" +
                "    <typeAlias type=\"com.thesis.entity.Student\" alias=\"Student\"/>" +
                "    <typeAlias type=\"com.thesis.entity.Selection\" alias=\"Selection\"/>" +
                "  </typeAliases>" +
                "  <environments default=\"development\">" +
                "    <environment id=\"development\">" +
                "      <transactionManager type=\"JDBC\"/>" +
                "      <dataSource type=\"POOLED\">" +
                "        <property name=\"driver\" value=\"" + props.getProperty("db.driver") + "\"/>" +
                "        <property name=\"url\" value=\"" + url + "\"/>" +
                "        <property name=\"username\" value=\"" + props.getProperty("db.username") + "\"/>" +
                "        <property name=\"password\" value=\"" + props.getProperty("db.password") + "\"/>" +
                "      </dataSource>" +
                "    </environment>" +
                "  </environments>" +
                "  <mappers>" +
                "    <mapper resource=\"mapper/UserMapper.xml\"/>" +
                "    <mapper resource=\"mapper/ThesisMapper.xml\"/>" +
                "    <mapper resource=\"mapper/StudentMapper.xml\"/>" +
                "    <mapper resource=\"mapper/SelectionMapper.xml\"/>" +
                "  </mappers>" +
                "</configuration>";

            InputStream configStream = new java.io.ByteArrayInputStream(configContent.getBytes("UTF-8"));
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(configStream);
        } catch (IOException e) {
            throw new RuntimeException("MyBatis初始化失败", e);
        }
    }

    /**
     * 获取SqlSession
     */
    public static SqlSession getSqlSession() {
        return sqlSessionFactory.openSession(true); // 自动提交事务
    }

    /**
     * 获取SqlSessionFactory
     */
    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }

    /**
     * 关闭SqlSession
     */
    public static void close(SqlSession session) {
        if (session != null) {
            session.close();
        }
    }
}
