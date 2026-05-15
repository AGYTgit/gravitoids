.PHONY: run package clean check

JAR = target/gravitoids-2.0.0.jar

run: package
	java -jar $(JAR)

package:
	mvn package
	@echo "JAR ready: $(JAR)"

clean:
	rm -r target

uml.png: uml.mmd
	mmdc -i uml.mmd -o uml.png --scale 10 --backgroundColor "#1a1a1a"

gravitoidsRedistributable.zip: package
	rm gravitoidsRedistributable.zip
	cp target/gravitoids-2.0.0.jar gravitoids-2_0.jar
	zip -rp gravitoidsRedistributable.zip gravitoids-2_0.jar
	rm gravitoids-2_0.jar

check:
	checkstyle -c https://raw.githubusercontent.com/infjava/BlueJFRI/master/data/checkstyle/default_checks.xml src/gravitoids/
