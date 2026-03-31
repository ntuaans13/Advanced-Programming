ROOT_DIR=$(pwd)
SRC_DIR="$ROOT_DIR/src"
BUILD_DIR="$ROOT_DIR/build"

mkdir -p "$BUILD_DIR"

javac -d "$BUILD_DIR" -sourcepath "$SRC_DIR" "$SRC_DIR/Task"/*.java

java -cp "$BUILD_DIR" Task.WordCounter