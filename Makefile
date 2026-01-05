all: compile createRedistributable

compile:
	mvn package

createRedistributable:
	mkdir -p redistributable/game/src
	cp target/gravitoids-1.0.0-SNAPSHOT.jar redistributable/game/gravitoids.jar
	cp -r src/sprites redistributable/game/src/
	rm -r redistributable/game/src/sprites/menu/source redistributable/game/src/sprites/hpBar/source redistributable/game/src/sprites/ammoBar/source
	zip -rp redistributable/gravitoids.zip redistributable/game/
	rm -r redistributable/game/

run:
	java -jar target/gravitoids-1.0.0-SNAPSHOT.jar
