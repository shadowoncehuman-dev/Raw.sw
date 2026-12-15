package defpackage;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p92 implements q92 {
    public static final Object m = new Object();
    public final l92 a;
    public final n92 b;
    public final be1 c;
    public final br7 d;
    public final ro3 e;
    public final ql5 f;
    public final Object g;
    public final ExecutorService h;
    public final oj6 i;
    public String j;
    public final HashSet k;
    public final ArrayList l;

    static {
        new AtomicInteger(1);
    }

    public p92(l92 l92Var, wg5 wg5Var, ExecutorService executorService, oj6 oj6Var) {
        l92Var.a();
        n92 n92Var = new n92(l92Var.a, wg5Var);
        be1 be1Var = new be1(l92Var);
        if (dk4.y == null) {
            dk4.y = new dk4(8);
        }
        dk4 dk4Var = dk4.y;
        if (br7.c == null) {
            br7.c = new br7(dk4Var);
        }
        br7 br7Var = br7.c;
        ro3 ro3Var = new ro3(new xn0(2, l92Var));
        ql5 ql5Var = new ql5();
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = l92Var;
        this.b = n92Var;
        this.c = be1Var;
        this.d = br7Var;
        this.e = ro3Var;
        this.f = ql5Var;
        this.h = executorService;
        this.i = oj6Var;
    }

    public final void a() {
        ju juVarU;
        synchronized (m) {
            try {
                l92 l92Var = this.a;
                l92Var.a();
                ba5 ba5VarI0 = ba5.i0(l92Var.a);
                try {
                    juVarU = this.c.u();
                    int i = juVarU.b;
                    if (i == 2 || i == 1) {
                        String strF = f(juVarU);
                        be1 be1Var = this.c;
                        iu iuVarA = juVarU.a();
                        iuVarA.a = strF;
                        iuVarA.b = 3;
                        juVarU = iuVarA.a();
                        be1Var.r(juVarU);
                    }
                    if (ba5VarI0 != null) {
                        ba5VarI0.X0();
                    }
                } catch (Throwable th) {
                    if (ba5VarI0 != null) {
                        ba5VarI0.X0();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        i(juVarU);
        this.i.execute(new o92(this, 1));
    }

    public final ju b(ju juVar) {
        int i;
        ou ouVar;
        ou ouVarF;
        n92 n92Var = this.b;
        l92 l92Var = this.a;
        l92Var.a();
        String str = l92Var.c.a;
        String str2 = juVar.a;
        l92 l92Var2 = this.a;
        l92Var2.a();
        String str3 = l92Var2.c.g;
        String str4 = juVar.d;
        ud0 ud0Var = n92Var.c;
        if (!ud0Var.a()) {
            throw new r92("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = n92.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i2 = 0;
        while (true) {
            if (i2 > 1) {
                throw new r92("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionC = n92Var.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    n92.h(httpURLConnectionC);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    ud0Var.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        ouVarF = n92.f(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    n92.b(httpURLConnectionC, null, str, str3);
                    i = i2;
                    try {
                        if (responseCode == 401 || responseCode == 404) {
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            ouVar = new ou(0L, null, 3);
                        } else {
                            if (responseCode == 429) {
                                throw new r92("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                if (((byte) (0 | 1)) != 1) {
                                    throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                                }
                                ouVar = new ou(0L, null, 2);
                            }
                            httpURLConnectionC.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            i2 = i + 1;
                        }
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        ouVarF = ouVar;
                        break;
                    } catch (IOException | AssertionError unused) {
                    }
                } catch (Throwable th) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused2) {
                i = i2;
            }
        }
        int iY = bv0.y(ouVarF.c);
        if (iY == 0) {
            String str5 = ouVarF.a;
            long j = ouVarF.b;
            this.d.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            iu iuVarA = juVar.a();
            iuVarA.c = str5;
            iuVarA.e = j;
            byte b = (byte) (iuVarA.h | 1);
            iuVarA.f = jCurrentTimeMillis;
            iuVarA.h = (byte) (b | 2);
            return iuVarA.a();
        }
        if (iY == 1) {
            iu iuVarA2 = juVar.a();
            iuVarA2.g = "BAD CONFIG";
            iuVarA2.b = 5;
            return iuVarA2.a();
        }
        if (iY != 2) {
            throw new r92("Firebase Installations Service is unavailable. Please try again later.");
        }
        synchronized (this) {
            this.j = null;
        }
        iu iuVarA3 = juVar.a();
        iuVarA3.b = 2;
        return iuVarA3.a();
    }

    public final or8 c() {
        String str;
        e();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return q23.r(str);
        }
        t77 t77Var = new t77();
        sm2 sm2Var = new sm2(t77Var);
        synchronized (this.g) {
            this.l.add(sm2Var);
        }
        or8 or8Var = t77Var.a;
        this.h.execute(new o92(this, 0));
        return or8Var;
    }

    public final or8 d() {
        e();
        t77 t77Var = new t77();
        rm2 rm2Var = new rm2(this.d, t77Var);
        synchronized (this.g) {
            this.l.add(rm2Var);
        }
        or8 or8Var = t77Var.a;
        this.h.execute(new o92(this, 2));
        return or8Var;
    }

    public final void e() {
        l92 l92Var = this.a;
        l92Var.a();
        lq7.j(l92Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        l92Var.a();
        lq7.j(l92Var.c.g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        l92Var.a();
        lq7.j(l92Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        l92Var.a();
        String str = l92Var.c.b;
        Pattern pattern = br7.b;
        lq7.f("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        l92Var.a();
        lq7.f("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", br7.b.matcher(l92Var.c.a).matches());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d */
    /* JADX WARN: Code duplicated, block: B:19:0x0041 */
    /* JADX WARN: Code duplicated, block: B:23:0x004c */
    /* JADX WARN: Code duplicated, block: B:25:0x0056 */
    /* JADX WARN: Code duplicated, block: B:33:0x0031 */
    /* JADX WARN: Code duplicated, block: B:35:0x002e */
    /* JADX WARN: Code duplicated, block: B:6:0x001e */
    /* JADX WARN: Code duplicated, block: B:8:0x0023 */
    public final String f(ju juVar) {
        xy2 xy2Var;
        String string;
        l92 l92Var = this.a;
        l92Var.a();
        if (!l92Var.b.equals("CHIME_ANDROID_SDK")) {
            l92 l92Var2 = this.a;
            l92Var2.a();
            if ("[DEFAULT]".equals(l92Var2.b)) {
                if (juVar.b == 1) {
                    xy2Var = (xy2) this.e.get();
                    synchronized (xy2Var.a) {
                        try {
                            synchronized (xy2Var.a) {
                                string = xy2Var.a.getString("|S|id", null);
                            }
                            if (string != null) {
                                string = xy2Var.a();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    this.f.getClass();
                    return ql5.a();
                }
            }
        } else if (juVar.b == 1) {
            xy2Var = (xy2) this.e.get();
            synchronized (xy2Var.a) {
                try {
                    synchronized (xy2Var.a) {
                        string = xy2Var.a.getString("|S|id", null);
                        if (string != null) {
                            string = xy2Var.a();
                        }
                        if (TextUtils.isEmpty(string)) {
                            return string;
                        }
                        this.f.getClass();
                        return ql5.a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f.getClass();
        return ql5.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [n92] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [au] */
    public final ju g(ju juVar) {
        String str = juVar.a;
        String string = null;
        if (str != null && str.length() == 11) {
            xy2 xy2Var = (xy2) this.e.get();
            synchronized (xy2Var.a) {
                try {
                    String[] strArr = xy2.c;
                    int i = 0;
                    while (true) {
                        if (i >= 4) {
                            break;
                        }
                        String str2 = strArr[i];
                        String string2 = xy2Var.a.getString("|T|" + xy2Var.b + "|" + str2, null);
                        if (string2 != null && !string2.isEmpty()) {
                            if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString("token");
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        n92 n92Var = this.b;
        l92 l92Var = this.a;
        l92Var.a();
        String str3 = l92Var.c.a;
        String str4 = juVar.a;
        l92 l92Var2 = this.a;
        l92Var2.a();
        String str5 = l92Var2.c.g;
        l92 l92Var3 = this.a;
        l92Var3.a();
        String str6 = l92Var3.c.b;
        ud0 ud0Var = n92Var.c;
        if (!ud0Var.a()) {
            throw new r92("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = n92.a("projects/" + str5 + "/installations");
        int i2 = 0;
        au auVar = n92Var;
        while (i2 <= 1) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = auVar.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    n92.g(httpURLConnectionC, str4, str6);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    ud0Var.b(responseCode);
                    try {
                        if (responseCode >= 200 && responseCode < 300) {
                            au auVarE = n92.e(httpURLConnectionC);
                            httpURLConnectionC.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            auVar = auVarE;
                        } else {
                            n92.b(httpURLConnectionC, str6, str3, str5);
                            if (responseCode == 429) {
                                throw new r92("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                au auVar2 = new au(null, null, null, null, 2);
                                httpURLConnectionC.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                auVar = auVar2;
                            } else {
                                httpURLConnectionC.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                i2++;
                                auVar = auVar;
                            }
                        }
                        int iY = bv0.y(((au) auVar).e);
                        if (iY != 0) {
                            if (iY != 1) {
                                throw new r92("Firebase Installations Service is unavailable. Please try again later.");
                            }
                            iu iuVarA = juVar.a();
                            iuVarA.g = "BAD CONFIG";
                            iuVarA.b = 5;
                            return iuVarA.a();
                        }
                        String str7 = ((au) auVar).b;
                        String str8 = ((au) auVar).c;
                        this.d.a.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        ou ouVar = ((au) auVar).d;
                        String str9 = ouVar.a;
                        long j = ouVar.b;
                        iu iuVarA2 = juVar.a();
                        iuVarA2.a = str7;
                        iuVarA2.b = 4;
                        iuVarA2.c = str9;
                        iuVarA2.d = str8;
                        iuVarA2.e = j;
                        byte b = (byte) (iuVarA2.h | 1);
                        iuVarA2.f = jCurrentTimeMillis;
                        iuVarA2.h = (byte) (b | 2);
                        return iuVarA2.a();
                    } catch (IOException | AssertionError unused2) {
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                } catch (Throwable th2) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th2;
                }
            } catch (IOException | AssertionError unused3) {
            }
        }
        throw new r92("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void h(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((vz6) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(ju juVar) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((vz6) it.next()).b(juVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
