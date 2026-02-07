# Use Jetty 10 as it supports the javax.servlet namespace used by Wicket 9
FROM jetty:10-jr17-alpine

# Remove default webapps and copy our WAR as the ROOT application
RUN rm -rf /var/lib/jetty/webapps/*
COPY target/ing-recreate.war /var/lib/jetty/webapps/ROOT.war

# Port 8080 is the default for both Jetty and Cloud Run
EXPOSE 8080

# The entrypoint is inherited from the base image
