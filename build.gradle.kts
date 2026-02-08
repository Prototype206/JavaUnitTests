
 plugins{
 	id("java")
	id("application")
}
	
	repositories {
    mavenCentral()
}

dependencies {
	testImplementation("org.junit.jupiter:junit-jupiter:5.10.3")
	testImplementation("org.assertj:assertj-core:3.26.3")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

application{
	mainClass.set("hexlet.code.SomeClass")
}