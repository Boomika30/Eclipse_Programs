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
    implementation("mysql:mysql-connector-java:8.0.33")
}

tasks.jar {
    manifest {
        attributes ["Main-Class"] = "com.demojdbc.Main"
    }
    
    from (configurations.runtimeClasspath.get().map{if(it.isDirectory()) it else zipTree(it)})
}
