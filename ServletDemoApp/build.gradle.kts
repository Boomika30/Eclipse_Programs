plugins {
    id("java")
    // plugin for web apps
    id("war")
    // running web apps on server here i used tomcat10
    id("org.gretty") version "4.1.6"
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

repositories {
    mavenCentral()
}

dependencies {
    compileOnly("jakarta.servlet:jakarta.servlet-api:6.1.0")
}

tasks.withType<War>{
    archiveFileName = "sample.war"
}

gretty {
    httpPort = 8080
    contextPath = "/"
    servletContainer = "tomcat10"
}
    
