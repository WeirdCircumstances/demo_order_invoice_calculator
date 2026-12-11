.PHONY: build run clean
build:
	mkdir -p build
	javac --release 17 -d build src/main/java/demo/*.java
run: build
	java -cp build demo.Main
clean:
	rm -rf build
