all: compile run

compile:
	mvn package

run:
	java -jar target/gravity-asteroids-clone-1.0.0-SNAPSHOT.jar
