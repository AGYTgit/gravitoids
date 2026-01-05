all: compile createRedistributable

compile:
	mvn package

createRedistributable:
	mkdir -p gravitoids/src
	cp target/gravitoids-1.0.0-SNAPSHOT.jar gravitoids/gravitoids.jar
	cp -r src/sprites gravitoids/src/
	rm -r gravitoids/src/sprites/menu/source gravitoids/src/sprites/hpBar/source gravitoids/src/sprites/ammoBar/source
	zip -rp gravitoidsRedistributable.zip gravitoids/
	rm -r gravitoids/

run:
	java -jar target/gravitoids-1.0.0-SNAPSHOT.jar
