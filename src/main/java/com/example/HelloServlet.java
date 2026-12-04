package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "HelloServlet", urlPatterns = {"/hello"})
public class HelloServlet extends HttpServlet {

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("EEEE, MMM dd, yyyy • HH:mm:ss");

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        response.setHeader("Cache-Control", "no-store");

        String rawName = request.getParameter("name");
        String visitorName = (rawName == null || rawName.isBlank())
                ? "Developer"
                : escapeHtml(rawName.trim());

        String serverTime = LocalDateTime.now().format(TIME_FORMAT);
        String serverInfo = escapeHtml(getServletContext().getServerInfo());
        String contextPath = request.getContextPath();

        try (PrintWriter out = response.getWriter()) {
            out.println("""
                <!DOCTYPE html>
                <html lang="en">
                <head>
                  <meta charset="UTF-8" />
                  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
                  <title>Maven Web App • Live Status</title>
                  <style>
                    :root {
                      --bg-1: #0b1020;
                      --bg-2: #16213e;
                      --card: rgba(255, 255, 255, 0.06);
                      --border: rgba(255, 255, 255, 0.14);
                      --text: #f8fafc;
                      --muted: #94a3b8;
                      --accent: #38bdf8;
                      --accent-2: #a855f7;
                      --success: #22c55e;
                    }
                    * { box-sizing: border-box; margin: 0; padding: 0; }
                    body {
                      min-height: 100vh;
                      display: grid;
                      place-items: center;
                      padding: 24px;
                      font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
                      color: var(--text);
                      background:
                        radial-gradient(circle at 15% 20%, rgba(56, 189, 248, 0.22), transparent 40%),
                        radial-gradient(circle at 85% 80%, rgba(168, 85, 247, 0.22), transparent 45%),
                        linear-gradient(135deg, var(--bg-1), var(--bg-2));
                    }
                    .card {
                      width: 100%;
                      max-width: 560px;
                      background: var(--card);
                      backdrop-filter: blur(16px);
                      -webkit-backdrop-filter: blur(16px);
                      border: 1px solid var(--border);
                      border-radius: 20px;
                      padding: 36px;
                      box-shadow: 0 24px 60px rgba(0, 0, 0, 0.45);
                      animation: fadeUp 0.45s ease-out;
                    }
                    @keyframes fadeUp {
                      from { opacity: 0; transform: translateY(12px); }
                      to { opacity: 1; transform: translateY(0); }
                    }
                    .badge {
                      display: inline-flex;
                      align-items: center;
                      gap: 8px;
                      padding: 6px 12px;
                      border-radius: 999px;
                      font-size: 0.8rem;
                      font-weight: 600;
                      background: rgba(34, 197, 94, 0.14);
                      color: #86efac;
                      border: 1px solid rgba(34, 197, 94, 0.3);
                      margin-bottom: 18px;
                    }
                    .dot {
                      width: 8px;
                      height: 8px;
                      border-radius: 50%;
                      background: var(--success);
                      box-shadow: 0 0 10px var(--success);
                    }
                    h1 {
                      font-size: 1.9rem;
                      line-height: 1.2;
                      margin-bottom: 10px;
                      background: linear-gradient(90deg, #ffffff, var(--accent), var(--accent-2));
                      -webkit-background-clip: text;
                      -webkit-text-fill-color: transparent;
                    }
                    p.subtitle {
                      color: var(--muted);
                      font-size: 1rem;
                      line-height: 1.6;
                      margin-bottom: 24px;
                    }
                    .meta {
                      display: grid;
                      gap: 10px;
                      background: rgba(15, 23, 42, 0.55);
                      border: 1px solid var(--border);
                      border-radius: 14px;
                      padding: 16px;
                      margin-bottom: 24px;
                      font-size: 0.88rem;
                    }
                    .meta-row {
                      display: flex;
                      justify-content: space-between;
                      gap: 12px;
                    }
                    .meta-label { color: var(--muted); }
                    .meta-value { color: var(--text); font-weight: 500; text-align: right; }
                    form {
                      display: flex;
                      gap: 10px;
                      margin-bottom: 22px;
                    }
                    input[type="text"] {
                      flex: 1;
                      padding: 11px 14px;
                      border-radius: 10px;
                      border: 1px solid var(--border);
                      background: rgba(15, 23, 42, 0.7);
                      color: var(--text);
                      font-size: 0.92rem;
                      outline: none;
                    }
                    input[type="text"]:focus {
                      border-color: var(--accent);
                    }
                    button, .btn-link {
                      padding: 11px 18px;
                      border-radius: 10px;
                      font-size: 0.92rem;
                      font-weight: 600;
                      text-decoration: none;
                      cursor: pointer;
                      transition: transform 0.15s ease, opacity 0.15s ease;
                    }
                    button {
                      border: none;
                      color: #06101d;
                      background: linear-gradient(90deg, var(--accent), #7dd3fc);
                    }
                    button:hover, .btn-link:hover {
                      transform: translateY(-1px);
                      opacity: 0.95;
                    }
                    .footer {
                      display: flex;
                      justify-content: space-between;
                      align-items: center;
                    }
                    .btn-link {
                      color: var(--text);
                      background: rgba(255, 255, 255, 0.08);
                      border: 1px solid var(--border);
                    }
                  </style>
                </head>
                <body>
                  <main class="card">
                    <div class="badge">
                      <span class="dot"></span>
                      Servlet Online
                    </div>
                    <h1>Welcome, %s!</h1>
                    <p class="subtitle">
                      Your Jakarta Servlet on Maven is up and serving dynamic responses cleanly.
                    </p>
                    <div class="meta">
                      <div class="meta-row">
                        <span class="meta-label">Server Timestamp</span>
                        <span class="meta-value">%s</span>
                      </div>
                      <div class="meta-row">
                        <span class="meta-label">Container</span>
                        <span class="meta-value">%s</span>
                      </div>
                    </div>
                    <form method="get" action="">
                      <input type="text" name="name" placeholder="Try your name (e.g. Maya)..." />
                      <button type="submit">Personalize</button>
                    </form>
                    <div class="footer">
                      <a class="btn-link" href="%s/index.html">Back to Home</a>
                    </div>
                  </main>
                </body>
                </html>
                """.formatted(visitorName, serverTime, serverInfo, contextPath));
        }
    }

    private static String escapeHtml(String input) {
        StringBuilder sb = new StringBuilder(input.length());
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            switch (c) {
                case '&'  -> sb.append("&amp;");
                case '<'  -> sb.append("&lt;");
                case '>'  -> sb.append("&gt;");
                case '"'  -> sb.append("&quot;");
                case '\'' -> sb.append("&#x27;");
                default   -> sb.append(c);
            }
        }
        return sb.toString();
    }
}
