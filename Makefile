all: compile run

compile:
	mvn package

run:
	java -jar target/gravitoids-1.0.0-SNAPSHOT.jar
