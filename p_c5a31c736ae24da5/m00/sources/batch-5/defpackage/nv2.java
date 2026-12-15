package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nv2 implements i21 {
    public InputStream A;
    public volatile boolean B;
    public final go2 x;
    public final int y;
    public HttpURLConnection z;

    public nv2(go2 go2Var, int i) {
        this.x = go2Var;
        this.y = i;
    }

    public static int a(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    public final Class b() {
        return InputStream.class;
    }

    public final void c() {
        InputStream inputStream = this.A;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.z;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.z = null;
    }

    public final void cancel() {
        this.B = true;
    }

    public final void d(ib5 ib5Var, h21 h21Var) {
        go2 go2Var = this.x;
        int i = hx3.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            if (go2Var.f == null) {
                go2Var.f = new URL(go2Var.d());
            }
            h21Var.s(e(go2Var.f, 0, null, go2Var.b.a()));
        } catch (IOException e) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e);
            }
            h21Var.e(e);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + hx3.a(jElapsedRealtimeNanos));
            }
        }
    }

    public final InputStream e(URL url, int i, URL url2, Map map) throws cv2 {
        if (i >= 5) {
            throw new cv2(-1, null, "Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new cv2(-1, null, "In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        int i2 = this.y;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setConnectTimeout(i2);
            httpURLConnection.setReadTimeout(i2);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.z = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.A = this.z.getInputStream();
                if (this.B) {
                    return null;
                }
                int iA = a(this.z);
                int i3 = iA / 100;
                if (i3 == 2) {
                    HttpURLConnection httpURLConnection2 = this.z;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.A = new us0(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            this.A = httpURLConnection2.getInputStream();
                        }
                        return this.A;
                    } catch (IOException e) {
                        throw new cv2(a(httpURLConnection2), e, "Failed to obtain InputStream");
                    }
                }
                if (i3 != 3) {
                    if (iA == -1) {
                        throw new cv2(iA, null, "Http request failed");
                    }
                    try {
                        throw new cv2(iA, null, this.z.getResponseMessage());
                    } catch (IOException e2) {
                        throw new cv2(iA, e2, "Failed to get a response message");
                    }
                }
                String headerField = this.z.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new cv2(iA, null, "Received empty or null redirect url");
                }
                try {
                    URL url3 = new URL(url, headerField);
                    c();
                    return e(url3, i + 1, url, map);
                } catch (MalformedURLException e3) {
                    throw new cv2(iA, e3, dr0.i("Bad redirect url: ", headerField));
                }
            } catch (IOException e4) {
                throw new cv2(a(this.z), e4, "Failed to connect or obtain data");
            }
        } catch (IOException e5) {
            throw new cv2(0, e5, "URL.openConnection threw");
        }
    }

    public final u21 f() {
        return u21.y;
    }
}
