cd ../../auth
call mvn install
cd ../config/docker
call docker-compose build big8-auth
call docker-compose up -d
