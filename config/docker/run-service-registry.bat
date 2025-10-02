cd ../../service-registry
call mvn install
cd ../config/docker
call docker-compose build big8-service-registry
call docker-compose up -d
