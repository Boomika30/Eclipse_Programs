plugins {
    id("java")
}

repositories {
    mavenCentral()
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

dependencies {
    implementation("org.hibernate:hibernate-core:7.0.0.Final")
    implementation("mysql:mysql-connector-java:8.0.33")
}

