.PHONY: build run package

MAIN_CLASS = com.gravitoids.Gravitoids
JAR = target/gravitoids-2.0.0.jar

run: build
	mvn exec:java -Dexec.mainClass="$(MAIN_CLASS)"

build:
	mvn compile

package:
	mvn package
	@echo "JAR ready: $(JAR)"
