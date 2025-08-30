List the services : `brew services list`
It will list the services running and postgres should be running
postgresql@14 started jayaraj ~/.config/systemd/user/homebrew.postgresql@14.service
If not run `brew services start postgresql`


psql postgres
ALTER USER postgres WITH PASSWORD 'Test123$';
\q

devuser
devdb
test123