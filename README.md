# My First App — Java backend

This is the small Java Spring Boot server that the "My First App" web page talks to.
It stores one name in memory and gives it back.

| Address          | What it does                                                        |
| ---------------- | ------------------------------------------------------------------- |
| `POST /api/name` | Receives `{ "name": "Indhu" }` and stores the name                  |
| `GET /api/name`  | Answers `{ "name": "Indhu" }`                                       |
| `GET /health`    | Answers `{ "status": "ok" }` — a quick check that the server is up |

## Folder structure

```text
backend/
├── pom.xml                      <- the list of libraries (Maven)
├── Dockerfile                   <- recipe Render uses to build and run the server
├── .dockerignore                <- files Docker can skip
├── README.md                    <- this file
└── src/
    ├── main/
    │   ├── java/com/indhu/myfirstapp/
    │   │   ├── MyFirstAppApplication.java  <- starts the server
    │   │   ├── NameController.java         <- POST and GET /api/name
    │   │   ├── NameData.java               <- the { "name": "..." } shape
    │   │   ├── HealthController.java       <- GET /health
    │   │   ├── CorsConfig.java             <- which web pages may call the server
    │   │   └── ErrorHandler.java           <- tidy error answers
    │   └── resources/
    │       └── application.properties      <- port and allowed web addresses
    └── test/java/com/indhu/myfirstapp/
        └── NameApiTest.java                <- automatic checks (mvn test)
```

## Good to know

- The name lives in the server's memory. It is forgotten when the server restarts,
  and everyone who uses the app shares the same single name.
- An empty name is refused with a `400` answer; asking for the name before one is
  stored gives `404`; an unexpected problem gives `500`. Each comes with a short
  `{ "error": "..." }` message.
- Only these web pages may call the server (see `application.properties`):
  - `https://bloomiesss.lovable.app` (the published app)
  - `https://id-preview--0def19ba-89e2-4656-8ac5-82a14885c1a4.lovable.app` (the Lovable preview)

  To change the list without editing code, add an environment variable on Render
  called `ALLOWED_ORIGINS` with the addresses separated by commas (no spaces, no `/` at the end).

## Run it on your own computer (optional)

You need Java 17 and Maven installed.

```sh
cd backend
mvn spring-boot:run
```

Then open http://localhost:8080/health — you should see `{"status":"ok"}`.

Try the name endpoints from a terminal:

```sh
curl -X POST http://localhost:8080/api/name -H "Content-Type: application/json" -d '{"name":"Indhu"}'
curl http://localhost:8080/api/name
```

## Deploy on Render (free) with Docker

### 1. Put the backend on GitHub

1. Sign in at https://github.com and create a **New repository** (for example `my-first-app-backend`). Leave it empty.
2. On the new repository page, choose **uploading an existing file**.
3. Unzip the backend download on your computer, open the `backend` folder, select
   **everything inside it** and drag it onto the GitHub page.
   `pom.xml` and `Dockerfile` must end up at the top level of the repository.
4. Press **Commit changes**.

### 2. Create the server on Render

1. Sign in at https://render.com (you can sign in with GitHub).
2. Choose **New** → **Web Service** and pick your `my-first-app-backend` repository.
3. Render should detect the `Dockerfile`. If it asks for a language/runtime, choose **Docker**.
4. Choose the **Free** instance type.
5. Optional: set **Health Check Path** to `/health`.
6. Press **Create Web Service** and wait for the first build (a few minutes).
7. Render shows your server's address at the top, like `https://my-first-app-backend.onrender.com`.
8. Open that address with `/health` on the end. Seeing `{"status":"ok"}` means it works.

You do not need to set `PORT`; Render sets it and the server reads it.

### 3. Connect the web page

1. In the Lovable project, open the file `.env` and change the line to your Render address
   (https, no `/` at the end):

   ```
   VITE_API_BASE_URL=https://my-first-app-backend.onrender.com
   ```

2. Publish the app again. The address is fixed into the app at publish time,
   so the change only takes effect after publishing.
3. Open https://bloomiesss.lovable.app, type a name and press **Get Name**.

### About the free server going to sleep

A free Render server goes to sleep when nobody has used it for a while, and waking it
can take up to about a minute. The web page gives up after 10 seconds, so the first
press of **Get Name** after a pause may show "Could not reach the server".
Open the `/health` address once to wake it (or wait a minute) and press the button again.
