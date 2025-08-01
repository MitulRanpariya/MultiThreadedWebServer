# MultiThreaded Web Server

This project implements a simple multithreaded HTTP web server in Java. It listens for client connections on a specified port and serves HTTP responses concurrently using threads.

## 📌 Features

* Handles multiple client requests using threads
* Serves static HTML files from a local `static/` directory
* Basic HTTP 1.0 support (GET method)
* Logging of incoming connections and requested resources

## 🛠️ Technologies Used

* Java
* Sockets (Java Networking)
* Multithreading (Java Threads)

## 🚀 Getting Started

### Prerequisites

* Java (JDK 8 or above)
* Git

### Clone the Repository

```bash
git clone https://github.com/MitulRanpariya/MultiThreadedWebServer.git
cd MultiThreadedWebServer
```

### Compile and Run the Server

```bash
javac WebServer.java
java WebServer <port>
```

Replace `<port>` with the desired port number (e.g., 8080).

### Test the Server

* Open a browser and navigate to:
  `http://localhost:<port>/index.html`

* Or use `curl`:

  ```bash
  curl http://localhost:<port>/index.html
  ```

> Make sure the `static/index.html` file exists in the server's working directory.

## 🧪 Example Output

```
[INFO] Connection accepted from 127.0.0.1:51342
[INFO] Requested: /index.html
[INFO] Served: index.html (200 OK)
```

## 🧰 Load Testing Tool

To test the server's performance under multiple concurrent connections, you can use **Apache JMeter**, a Java-based performance testing tool:

### Using Apache JMeter

1. Download from: [https://jmeter.apache.org/](https://jmeter.apache.org/)
2. Extract and run:

   ```bash
   ./bin/jmeter.sh   # on macOS/Linux
   jmeter.bat        # on Windows
   ```
3. Create a new Test Plan:

   * Add Thread Group (set number of users and loop count)
   * Add HTTP Request:

     * Server: `localhost`
     * Port: `<your-port>`
     * Path: `/index.html`
   * Add Listener (e.g., View Results Tree or Summary Report)
4. Run the test and observe performance

> JMeter allows simulating hundreds or thousands of requests and provides real-time performance metrics.

## 📁 Project Structure

```
├── ClientHandler.java
├── ClientHandler.class
├── Logger.java
├── MimeTypes.java
├── WebServer.java
├── static/
│   └── index.html
└── README.md
```

## ✅ Key Outcomes

* Learned how to handle client-server communication using Java Sockets
* Implemented multithreading to serve multiple clients simultaneously
* Built a basic understanding of HTTP protocol handling
* Understood how to simulate concurrent load using Apache JMeter

## 📄 License

This project is licensed under the MIT License.
Feel free to use, modify, and distribute.

---

Created by [Mitul Ranpariya](https://github.com/MitulRanpariya)
