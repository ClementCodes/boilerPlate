mrdom@Cl▒ment MINGW64 ~/Documents/WorkSpaces/pokes (main)
$ docker-compose down
error during connect: Get "http://%2F%2F.%2Fpipe%2FdockerDesktopLinuxEngine/v1.50/containers/json?all=1&filters=%7B%22label%22%3A%7B%22com.docker.compose.config-hash%22%3Atrue%2C%22com.docker.compose.oneoff%3DFalse%22%3Atrue%2C%22com.docker.compose.project%3Dpokes%22%3Atrue%7D%7D": open //./pipe/dockerDesktopLinuxEngine: The system cannot find the file specified.

mrdom@Cl▒ment MINGW64 ~/Documents/WorkSpaces/pokes (main)
$ docker-compose up
unable to get image 'pokes-frontend': error during connect: Get "http://%2F%2F.%2Fpipe%2FdockerDesktopLinuxEngine/v1.50/images/pokes-frontend/json": open //./pipe/dockerDesktopLinuxEngine: The system cannot find the file specified.

