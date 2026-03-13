.PHONY: build run package clean

MAIN_CLASS = gravitoids.Gravitoids
JAR = target/gravitoids-2.0.0.jar

run: build
	mvn exec:java -Dexec.mainClass="$(MAIN_CLASS)"

build:
	mvn compile

package:
	mvn package
	@echo "JAR ready: $(JAR)"

clean:
	rm -r target
