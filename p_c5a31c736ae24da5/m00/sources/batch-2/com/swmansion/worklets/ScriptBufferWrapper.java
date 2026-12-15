package com.swmansion.worklets;

import android.content.Context;
import android.content.res.AssetManager;
import com.facebook.jni.HybridData;
import com.facebook.react.runtime.ReactHostImpl;
import com.testranker.android.MainApplication;
import defpackage.so5;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\u0082 J\u0019\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0082 R\u0010\u0010\b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/swmansion/worklets/ScriptBufferWrapper;", "", "uri", "", "context", "Landroid/content/Context;", "<init>", "(Ljava/lang/String;Landroid/content/Context;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "initHybridFromAssets", "assetManager", "Landroid/content/res/AssetManager;", "assetURL", "initHybridFromFile", "fileName", "sourceURL", "Companion", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScriptBufferWrapper {
    private static final int CONNECT_TIMEOUT_MS = 5000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEV_BUNDLE_FILE_NAME = "WorkletsDevBundle.js";
    private final HybridData mHybridData;

    public ScriptBufferWrapper(String str, Context context) throws IOException {
        HybridData hybridDataInitHybridFromFile;
        context.getClass();
        if (str == null) {
            a66.m("[Worklets] No script URL provided. Make sure the packager is running or you have embedded a JS bundle in your application bundle.");
            throw null;
        }
        if (u17.h0(str, "file://", false)) {
            String strSubstring = str.substring(7);
            hybridDataInitHybridFromFile = initHybridFromFile(strSubstring, strSubstring);
        } else if (u17.h0(str, "assets://", false)) {
            String strSubstring2 = str.substring(9);
            AssetManager assets = context.getAssets();
            assets.getClass();
            hybridDataInitHybridFromFile = initHybridFromAssets(assets, strSubstring2);
        } else if (u17.h0(str, "/", false)) {
            hybridDataInitHybridFromFile = initHybridFromFile(str, str);
        } else {
            Companion companion = INSTANCE;
            File fileReactNativeDownloadedBundleFile = companion.reactNativeDownloadedBundleFile(context);
            if (fileReactNativeDownloadedBundleFile == null) {
                fileReactNativeDownloadedBundleFile = new File(context.getCacheDir(), DEV_BUNDLE_FILE_NAME);
                companion.downloadScriptToFile(str, fileReactNativeDownloadedBundleFile);
            }
            String absolutePath = fileReactNativeDownloadedBundleFile.getAbsolutePath();
            absolutePath.getClass();
            hybridDataInitHybridFromFile = initHybridFromFile(absolutePath, str);
        }
        this.mHybridData = hybridDataInitHybridFromFile;
    }

    private final native HybridData initHybridFromAssets(AssetManager assetManager, String assetURL);

    private final native HybridData initHybridFromFile(String fileName, String sourceURL);

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\tH\u0002J \u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/swmansion/worklets/ScriptBufferWrapper$Companion;", "", "<init>", "()V", "DEV_BUNDLE_FILE_NAME", "", "CONNECT_TIMEOUT_MS", "", "reactNativeDownloadedBundleFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "downloadScriptToFile", "", "url", "outputFile", "serverErrorMessage", "statusCode", "connection", "Ljava/net/HttpURLConnection;", "parseMetroError", "body", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void downloadScriptToFile(String url, File outputFile) throws IOException {
            URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(ScriptBufferWrapper.CONNECT_TIMEOUT_MS);
            try {
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        throw new RuntimeException(serverErrorMessage(url, responseCode, httpURLConnection));
                    }
                    try {
                        File file = new File(outputFile.getPath() + ".tmp");
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                inputStream.getClass();
                                a51.d(inputStream, fileOutputStream, 8192);
                                fileOutputStream.close();
                                inputStream.close();
                                if (file.renameTo(outputFile)) {
                                    httpURLConnection.disconnect();
                                    return;
                                }
                                throw new IOException("Couldn't rename " + file + " to " + outputFile);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    qj8.f(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                qj8.f(inputStream, th3);
                                throw th4;
                            }
                        }
                    } catch (IOException e) {
                        throw new RuntimeException("[Worklets] Failed to store worklets bundle from URL " + url + ": " + e.getMessage(), e);
                    }
                } catch (IOException e2) {
                    throw new RuntimeException("[Worklets] Could not connect to development server.\n", e2);
                }
            } catch (Throwable th5) {
                httpURLConnection.disconnect();
                throw th5;
            }
        }

        private final String parseMetroError(String body) {
            if (body == null || body.length() == 0) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(body);
                String string = jSONObject.getString("filename");
                string.getClass();
                String strH0 = m17.H0(string, '/');
                return jSONObject.getString("message") + "\n  at " + strH0 + ":" + jSONObject.getInt("lineNumber") + ":" + jSONObject.getInt("column");
            } catch (JSONException unused) {
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final File reactNativeDownloadedBundleFile(Context context) {
            so5 so5Var;
            rg1 rg1Var;
            String strA;
            Context applicationContext = context.getApplicationContext();
            MainApplication mainApplication = applicationContext instanceof MainApplication ? (MainApplication) applicationContext : null;
            if (mainApplication != null && (so5Var = (so5) mainApplication.x.getValue()) != null && (rg1Var = ((ReactHostImpl) so5Var).f) != null && (strA = rg1Var.a()) != null) {
                File file = new File(strA);
                if (file.exists()) {
                    return file;
                }
            }
            return null;
        }

        private final String serverErrorMessage(String url, int statusCode, HttpURLConnection connection) throws IOException {
            String str;
            InputStream errorStream = connection.getErrorStream();
            if (errorStream != null) {
                try {
                    byte[] bArrT = a51.t(errorStream);
                    Charset charset = StandardCharsets.UTF_8;
                    charset.getClass();
                    str = new String(bArrT, charset);
                    errorStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(errorStream, th);
                        throw th2;
                    }
                }
            } else {
                str = null;
            }
            String metroError = parseMetroError(str);
            if (metroError != null) {
                return "[Worklets] ".concat(metroError);
            }
            return "[Worklets] The development server returned response error code: " + statusCode + "\n\nURL: " + url + "\n\nBody:\n" + str;
        }

        private Companion() {
        }
    }
}
