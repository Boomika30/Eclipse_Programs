
// plugins are used to add additional features into the project
plugins {
    id("java")
}

// location of where the project dependencies are stored and resolved
repositories {
    mavenCentral()
}

// JDK version
java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

// dependencies are used to build and run a software project
dependencies {
    implementation("commons-codec:commons-codec:1.18.0")
}

// default task
tasks.jar {

    // refers to the MANIFEST.MF file which is metadata file included in jar and war archives.
    // used to store the information about the archive such as the implementation title and version.
    manifest {
        // it defines the main class details and we can also put version information, dependencies, etc.,
        attributes["Main-Class"] = "com.gradleencode.TestMain"
    }
    
    // used to specify the source of the manifest file which means it points to the directory which contains the manifest file.
    // The configuration includes all the dependencies which are needed to run the application in runtime.
    // get() - retrieves the actual file collections returns from the configurations.runtimeClasspath.
    // It applies the transformation from each item.
    // the core condition checks if the (it) is a directory or not, if it is a directory it directly use that or else it takes the zipTree.
    from (configurations.runtimeClasspath.get().map{if(it.isDirectory()) it else zipTree(it)})
}

// we can also create a custom tasks
