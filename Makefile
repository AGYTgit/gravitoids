.PHONY: run package clean check

JAR = target/gravitoids-2.0.0.jar

package: clean
	mvn package
	@echo "JAR ready: $(JAR)"

run:
	java -jar $(JAR)

clean:
	rm -r target

uml.png: uml.mmd
	mmdc -i uml.mmd -o uml.png --scale 10 --backgroundColor "#1a1a1a"

check:
	checkstyle -c https://raw.githubusercontent.com/infjava/BlueJFRI/master/data/checkstyle/default_checks.xml src/gravitoids/
