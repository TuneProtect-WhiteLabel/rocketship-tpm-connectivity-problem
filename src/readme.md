
To compile:

docker build -t tuneprotectgroup/rocketcore-https-test .

docker run --rm  tuneprotectgroup/rocketcore-https-test


docker run -it --rm \
  -e JAVA_TOOL_OPTIONS="-Djavax.net.debug=ssl:handshake:verbose" \
  -e INTERVAL_SECONDS=300 \
  tuneprotectgroup/rocketcore-https-test:latest
  
docker push tuneprotectgroup/rocketcore-https-test
