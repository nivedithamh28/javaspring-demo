# Deploy to Render

Since Vercel is optimized for frontend/static sites, we will use **Render** to host this Java backend. Render allows you to host Dockerized applications easily.

## Prerequisites
1.  A **GitHub** account.
2.  A [Render](https://render.com) account (Free).

## Step 1: Push Code to GitHub
If you haven't already, push this project to a new GitHub repository.

```bash
git init
git add .
git commit -m "Initial commit"
# Create a new repo on GitHub.com and follow instructions to adding remote
git remote add origin https://github.com/YOUR_USERNAME/javaspring-demo.git
git push -u origin master
```

## Step 2: Deploy on Render
1.  Log in to your **Render Dashboard**.
2.  Click **New +** and select **Web Service**.
3.  Choose **Build and deploy from a Git repository**.
4.  Connect your GitHub account and select your `javaspring-demo` repository.
5.  **Configure the Service**:
    *   **Name**: `my-java-app` (or any unique name)
    *   **Region**: Closest to you (e.g., Singapore, Frankfurt)
    *   **Runtime**: Select **Docker** (Render will automatically detect the `Dockerfile` we created).
    *   **Instance Type**: **Free**
6.  Click **Create Web Service**.

## Step 3: Wait & Verify
Render will now start building your Docker image. This might take 3-5 minutes.
*   Watch the logs. You should eventually see `Started DemoApplication...`.
*   Render will give you a URL like `https://my-java-app.onrender.com`.

## Step 4: Test
Open that URL in your browser. You should see the Item Manager interface!
