package defpackage;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mv2 extends v05 {
    public final int g;
    public final ExecutorService h;
    public final RealtimeSinceBootClock i;

    public mv2(int i) {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
        this.h = Executors.newFixedThreadPool(3);
        this.i = realtimeSinceBootClock;
        this.g = i;
    }

    public final b32 H(ax axVar, ky kyVar) {
        return new lv2(axVar, kyVar);
    }

    public final void N(b32 b32Var, s58 s58Var) {
        lv2 lv2Var = (lv2) b32Var;
        lv2Var.f = this.i.now();
        ((b32) lv2Var).b.a(new kv2(this.h.submit(new cr0(2, this, lv2Var, s58Var, false)), 0, s58Var));
    }

    public final Map P(b32 b32Var, int i) {
        lv2 lv2Var = (lv2) b32Var;
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(lv2Var.g - lv2Var.f));
        map.put("fetch_time", Long.toString(lv2Var.h - lv2Var.g));
        map.put("total_time", Long.toString(lv2Var.h - lv2Var.f));
        map.put("image_size", Integer.toString(i));
        return map;
    }

    public final void U(b32 b32Var) {
        ((lv2) b32Var).h = this.i.now();
    }

    public final HttpURLConnection d0(Uri uri, int i) throws IOException {
        String str;
        Uri uri2 = dq7.a;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri.toString()).openConnection();
            httpURLConnection.setConnectTimeout(this.g);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 200 && responseCode < 300) {
                return httpURLConnection;
            }
            if (responseCode != 307 && responseCode != 308) {
                switch (responseCode) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        httpURLConnection.disconnect();
                        throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
                }
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            httpURLConnection.disconnect();
            Uri uri3 = headerField == null ? null : Uri.parse(headerField);
            String scheme = uri.getScheme();
            if (i > 0 && uri3 != null && !hl0.F(uri3.getScheme(), scheme)) {
                return d0(uri3, i - 1);
            }
            if (i == 0) {
                String string = uri.toString();
                Locale.getDefault();
                str = "URL " + string + " follows too many redirects";
            } else {
                str = String.format(Locale.getDefault(), "URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode));
            }
            c82.l(str);
            return null;
        } catch (MalformedURLException e) {
            c82.o(e);
            return null;
        }
    }
}
