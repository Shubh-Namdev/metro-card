#!/bin/bash


./gradlew clean build -x test --no-daemon

java -jar /tmp/gradle_builds/backend/backend/libs/geektrust.jar sample_input/input1.txt

#java -jar build/libs/geektrust.jar sample_input/input1.txt
