# 使用官方 OpenJDK 17 镜像作为基础镜像
FROM openjdk:17

# 安装字体库（验证码）
#RUN apt-get update && apt-get install -y \
#    ttf-dejavu \
#    fontconfig \
#    && rm -rf /var/lib/apt/lists/*

# 在运行时自动挂载 /tmp 目录为匿名卷，提高可移植性
VOLUME /tmp

# 将构建的 Spring Boot 可执行 JAR 复制到容器中，重命名为 app.jar
ADD target/robot-boot.jar robot-boot.jar

# 指定容器启动时执行的命令
CMD java \
    -Djava.security.egd=file:/dev/./urandom \
    -jar /robot-boot.jar

# 暴露容器的端口
EXPOSE 8989
