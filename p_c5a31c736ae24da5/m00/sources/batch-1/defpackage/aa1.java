package defpackage;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aa1 implements Closeable {
    public final HttpURLConnection x;

    public aa1(HttpURLConnection httpURLConnection) {
        this.x = httpURLConnection;
    }

    public static String i(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.x.disconnect();
    }

    public final String e() {
        Throwable e;
        boolean z;
        HttpURLConnection httpURLConnection = this.x;
        try {
            if (httpURLConnection.getResponseCode() / 100 == 2) {
                z = true;
            } else {
                z = false;
            }
        } catch (IOException unused) {
        } catch (NullPointerException e2) {
            e = e2;
            mx3.c("get error failed ", e);
            return e.getMessage();
        }
        if (z) {
            return null;
        }
        try {
            return "Unable to fetch " + httpURLConnection.getURL() + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + i(httpURLConnection);
        } catch (IOException | NullPointerException e3) {
            e = e3;
            mx3.c("get error failed ", e);
            return e.getMessage();
        }
    }
}
