package defpackage;

import android.net.Uri;
import android.util.Log;
import com.facebook.jni.HybridData;
import expo.modules.kotlin.jni.JNIDeallocator;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i93 extends Thread {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i93(JNIDeallocator jNIDeallocator) {
        super("Expo JNI deallocator");
        this.x = 0;
        this.y = jNIDeallocator;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Throwable e;
        switch (this.x) {
            case 0:
                JNIDeallocator jNIDeallocator = (JNIDeallocator) this.y;
                while (!isInterrupted()) {
                    try {
                        Reference referenceRemove = jNIDeallocator.x.remove();
                        HybridData hybridData = (HybridData) jNIDeallocator.y.get(referenceRemove);
                        if (hybridData != null) {
                            hybridData.resetNative();
                        }
                        synchronized (jNIDeallocator) {
                            try {
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
                return;
            case 1:
                do {
                    try {
                    } catch (InterruptedException e2) {
                        throw new IllegalStateException(e2);
                    }
                    break;
                } while (((up6) this.y).k());
                return;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ((so0) this.y).invoke();
                return;
            default:
                HashMap map = (HashMap) this.y;
                Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
                for (String str : map.keySet()) {
                    builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
                }
                String string = builderBuildUpon.build().toString();
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
                    try {
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode < 200 || responseCode >= 300) {
                            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 65);
                            sb.append("Received non-success response code ");
                            sb.append(responseCode);
                            sb.append(" from pinging URL: ");
                            sb.append(string);
                            Log.w("HttpUrlPinger", sb.toString());
                            break;
                        }
                        return;
                    } finally {
                        httpURLConnection.disconnect();
                    }
                } catch (IOException e3) {
                    e = e3;
                    String message = e.getMessage();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + String.valueOf(string).length() + 27);
                    sb2.append("Error while pinging URL: ");
                    sb2.append(string);
                    sb2.append(". ");
                    sb2.append(message);
                    Log.w("HttpUrlPinger", sb2.toString(), e);
                    return;
                } catch (IndexOutOfBoundsException e4) {
                    String message2 = e4.getMessage();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + String.valueOf(string).length() + 32);
                    sb3.append("Error while parsing ping URL: ");
                    sb3.append(string);
                    sb3.append(". ");
                    sb3.append(message2);
                    Log.w("HttpUrlPinger", sb3.toString(), e4);
                    return;
                } catch (RuntimeException e5) {
                    e = e5;
                    String message3 = e.getMessage();
                    StringBuilder sb4 = new StringBuilder(String.valueOf(message3).length() + String.valueOf(string).length() + 27);
                    sb4.append("Error while pinging URL: ");
                    sb4.append(string);
                    sb4.append(". ");
                    sb4.append(message3);
                    Log.w("HttpUrlPinger", sb4.toString(), e);
                    return;
                }
        }
    }

    public /* synthetic */ i93(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i93(up6 up6Var) {
        super("ExoPlayer:SimpleDecoder");
        this.x = 1;
        this.y = up6Var;
    }
}
