cd ../../api-gateway
call mvn install
cd ../config/docker
call docker-compose build big8-api-gateway
call docker-compose up -d
