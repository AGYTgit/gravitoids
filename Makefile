.PHONY: build run package clean

JAR = target/gravitoids-2.0.0.jar

run: package
	java -jar $(JAR)

package:
	mvn package
	@echo "JAR ready: $(JAR)"

clean:
	rm -r target

uml.png:
	mmdc -i uml.mmd -o uml.png --scale 5 --backgroundColor "#1a1a1a"
