# 1. 使用官方 Tomcat 镜像（带 JDK8）
FROM tomcat:9.0-jdk8

# 2. 删除默认应用
RUN rm -rf /usr/local/tomcat/webapps/*

# 3. 拷贝你的 war 包
COPY HospitalManager.war /usr/local/tomcat/webapps/HospitalManager.war

# 4. 暴露端口
EXPOSE 8080

# 5. 启动 Tomcat
CMD ["catalina.sh", "run"]
