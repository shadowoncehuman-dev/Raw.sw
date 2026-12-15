package com.razorpay;

import android.os.AsyncTask;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Owl extends AsyncTask<String, Void, ResponseObject> {
    private Callback l$1_I$l$;
    private String __l1_ = null;
    private Map<String, String> _llI = new HashMap();
    private String _l_1l__ = null;

    private Owl(Callback callback) {
        this.l$1_I$l$ = callback;
    }

    public static AsyncTask get(String str, String str2, Map<String, String> map, Callback callback) {
        return new Owl(callback).method("GET").data(str2).headers(map).execute(str);
    }

    private String l$1_I$l$(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line);
        }
    }

    public static AsyncTask post(String str, String str2, Map<String, String> map, Callback callback) {
        return new Owl(callback).method("POST").data(str2).headers(map).execute(str);
    }

    public Owl data(String str) {
        this._l_1l__ = str;
        return this;
    }

    @Override // android.os.AsyncTask
    public ResponseObject doInBackground(String... strArr) {
        ResponseObject responseObject = new ResponseObject();
        InputStream errorStream = null;
        try {
            try {
                try {
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(strArr[0]).openConnection();
                    for (Map.Entry<String, String> entry : this._llI.entrySet()) {
                        httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpsURLConnection.setRequestMethod(this.__l1_);
                    if (this._l_1l__ != null) {
                        httpsURLConnection.setDoOutput(true);
                        httpsURLConnection.getOutputStream().write(this._l_1l__.getBytes(StandardCharsets.UTF_8));
                    }
                    httpsURLConnection.setConnectTimeout(15000);
                    httpsURLConnection.setReadTimeout(20000);
                    httpsURLConnection.connect();
                    int responseCode = httpsURLConnection.getResponseCode();
                    responseObject.setResponseCode(responseCode);
                    Map<String, String> map = this._llI;
                    errorStream = (map == null || !map.containsKey("accept-encoding") || this._llI.get("accept-encoding") == null || !this._llI.get("accept-encoding").equalsIgnoreCase("gzip")) ? responseCode >= 400 ? httpsURLConnection.getErrorStream() : httpsURLConnection.getInputStream() : responseCode > 400 ? httpsURLConnection.getErrorStream() : new GZIPInputStream(httpsURLConnection.getInputStream());
                    responseObject.setHeaders(httpsURLConnection.getHeaderFields());
                    responseObject.setResponseResult(l$1_I$l$(errorStream));
                    if (errorStream != null) {
                        errorStream.close();
                        return responseObject;
                    }
                } catch (Exception e) {
                    AnalyticsUtil.reportError(getClass().getName(), "S2", e.getMessage());
                }
            } catch (Exception e2) {
                Logger.e("Input Stream: " + e2.getLocalizedMessage());
                AnalyticsUtil.reportError(getClass().getName(), "S2", e2.getMessage());
                if (errorStream != null) {
                    errorStream.close();
                }
            }
            return responseObject;
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    errorStream.close();
                } catch (Exception e3) {
                    AnalyticsUtil.reportError(getClass().getName(), "S2", e3.getMessage());
                }
            }
            throw th;
        }
    }

    public Owl headers(Map<String, String> map) {
        this._llI = map;
        return this;
    }

    public Owl method(String str) {
        this.__l1_ = str;
        return this;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(ResponseObject responseObject) {
        Callback callback = this.l$1_I$l$;
        if (callback != null) {
            callback.run(responseObject);
        }
    }

    public static AsyncTask get(String str, Map<String, String> map, Callback callback) {
        return new Owl(callback).method("GET").headers(map).execute(str);
    }

    public static AsyncTask post(String str, String str2, Callback callback) {
        return new Owl(callback).method("POST").data(str2).execute(str);
    }

    public static AsyncTask get(String str, Callback callback) {
        return new Owl(callback).method("GET").execute(str);
    }
}
