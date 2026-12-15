package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.AudioDeviceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.util.RCTLog;
import com.google.firebase.messaging.FirebaseMessaging;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class u53 {
    public static Context a = null;
    public static Boolean b = null;
    public static final int[] c = new int[0];
    public static final long[] d = new long[0];
    public static final Object[] e = new Object[0];
    public static final int[] f = {1, 5, 9, 13, 17, 25, 33, 41, 49, 65, 81, 97, 113, 145, 177, 209, 241, 305, 369, 497, 753, 1265, 2289, 4337, 8433, 16625};
    public static final int[] g = {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 7, 8, 9, 10, 11, 12, 13, 24};
    public static final int[] h = {0, 1, 2, 3, 4, 5, 6, 8, 10, 14, 18, 26, 34, 50, 66, 98, 130, 194, 322, 578, 1090, 2114, 6210, 22594};
    public static final int[] i = {0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 12, 14, 24};
    public static final int[] j = {2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 14, 18, 22, 30, 38, 54, 70, 102, 134, 198, 326, 582, 1094, 2118};
    public static final int[] k = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9, 10, 24};
    public static final int[] l = {0, 0, 8, 8, 0, 16, 8, 16, 16};
    public static final int[] m = {0, 8, 0, 8, 16, 0, 16, 8, 16};
    public static volatile boolean n = true;
    public static r57 o;

    public static jd4 C(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = (String) list.get(i2);
            String str2 = sq7.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                q40.I("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(r35.d(new y05(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e2) {
                    q40.J("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new e08(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new jd4(arrayList);
    }

    public static fv0 D(dv0 dv0Var, fv0 fv0Var) {
        fv0Var.getClass();
        return fv0Var == ar1.x ? dv0Var : (fv0) fv0Var.fold(dv0Var, new im0(1));
    }

    public static mv1 E(y05 y05Var, boolean z, boolean z2) throws b15 {
        if (z) {
            H(3, y05Var, false);
        }
        y05Var.y((int) y05Var.r(), StandardCharsets.UTF_8);
        long jR = y05Var.r();
        String[] strArr = new String[(int) jR];
        for (int i2 = 0; i2 < jR; i2++) {
            strArr[i2] = y05Var.y((int) y05Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (y05Var.A() & 1) == 0) {
            throw b15.a(null, "framing bit expected to be set");
        }
        return new mv1(1, strArr);
    }

    public static boolean F(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    public static final String G(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static boolean H(int i2, y05 y05Var, boolean z) throws b15 {
        if (y05Var.a() < 7) {
            if (z) {
                return false;
            }
            throw b15.a(null, "too short header: " + y05Var.a());
        }
        if (y05Var.A() != i2) {
            if (z) {
                return false;
            }
            throw b15.a(null, "expected header type " + Integer.toHexString(i2));
        }
        if (y05Var.A() == 118 && y05Var.A() == 111 && y05Var.A() == 114 && y05Var.A() == 98 && y05Var.A() == 105 && y05Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw b15.a(null, "expected characters 'vorbis'");
    }

    public static final void I(ReactContext reactContext, String str) {
        if (reactContext != null && reactContext.hasActiveReactInstance()) {
            ((RCTLog) reactContext.getJSModule(RCTLog.class)).logIfNoNativeHook("warn", str);
        }
        g12.s("ReactNative", str);
    }

    public static final int a(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static void b(Context context) {
        PowerManager.WakeLock wakeLock = nr2.y;
        if (wakeLock == null || !wakeLock.isHeld()) {
            Object systemService = context.getSystemService("power");
            systemService.getClass();
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, nr2.class.getCanonicalName());
            wakeLockNewWakeLock.setReferenceCounted(false);
            wakeLockNewWakeLock.acquire();
            nr2.y = wakeLockNewWakeLock;
        }
    }

    public static final int c(int i2, int i3, int[] iArr) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static final int d(long[] jArr, int i2, long j2) {
        jArr.getClass();
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final t64 e(ReactApplicationContext reactApplicationContext, q55 q55Var, pj2 pj2Var) {
        q55Var.getClass();
        i71 i71Var = new i71(reactApplicationContext, new q45(q55Var, pj2Var));
        i71Var.B = pa3.g(q55Var.hashCode(), "ExpoAudioBasicMediaSession_");
        return i71Var.a();
    }

    public static final String f(String str) {
        char cCharAt;
        str.getClass();
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(Character.toUpperCase(cCharAt));
        sb.append((CharSequence) str, 1, str.length());
        return sb.toString();
    }

    public static final void g(int i2) {
        if (i2 >= 1) {
            return;
        }
        p70.q(pa3.g(i2, "Expected positive parallelism level, but got "));
    }

    public static final boolean h(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    public static float[] i(float[] fArr, int i2) {
        if (i2 < 0) {
            a66.i();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i2, length);
        float[] fArr2 = new float[i2];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c */
    /* JADX WARN: Code duplicated, block: B:17:0x0042 */
    /* JADX WARN: Code duplicated, block: B:41:0x0091 */
    /* JADX WARN: Code duplicated, block: B:46:0x009c */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6 */
    public static v15[] j(String str) {
        int i2;
        String strTrim;
        float[] fArrI;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char cCharAt = str.charAt(i5);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i4, i5).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i3) != 'z' || strTrim.charAt(i3) == 'Z') {
                                fArrI = new float[i3];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i6 = i3;
                                    int i7 = 1;
                                    while (i7 < length) {
                                        int i8 = i3;
                                        int i9 = i8;
                                        int i10 = i9;
                                        int i11 = i10;
                                        for (int i12 = i7; i12 < strTrim.length(); i12++) {
                                            char cCharAt2 = strTrim.charAt(i12);
                                            if (cCharAt2 == ' ') {
                                                i8 = 0;
                                                i10 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i8 = 0;
                                                        i10 = 1;
                                                        break;
                                                    case '-':
                                                        if (i12 == i7 || i8 != 0) {
                                                            i8 = 0;
                                                        } else {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i9 == 0) {
                                                            i8 = 0;
                                                            i9 = 1;
                                                        } else {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i8 = 0;
                                                        break;
                                                }
                                            } else {
                                                i8 = 1;
                                            }
                                            if (i10 != 0) {
                                                if (i7 < i12) {
                                                    fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                                    i6++;
                                                }
                                                if (i11 != 0) {
                                                    i7 = i12;
                                                } else {
                                                    i7 = i12 + 1;
                                                }
                                                i3 = 0;
                                            }
                                        }
                                        if (i7 < i12) {
                                            fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                            i6++;
                                        }
                                        if (i11 != 0) {
                                            i7 = i12;
                                        } else {
                                            i7 = i12 + 1;
                                        }
                                        i3 = 0;
                                    }
                                    fArrI = i(fArr, i6);
                                    i3 = 0;
                                } catch (NumberFormatException e2) {
                                    a66.h(dr0.j("error in parsing \"", strTrim, "\""), e2);
                                    return null;
                                }
                            }
                            arrayList.add(new v15(strTrim.charAt(i3), fArrI));
                        }
                        i4 = i5;
                        i5++;
                        i3 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i5++;
            }
            strTrim = str.substring(i4, i5).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i3) != 'z') {
                    fArrI = new float[i3];
                } else {
                    fArrI = new float[i3];
                }
                arrayList.add(new v15(strTrim.charAt(i3), fArrI));
            }
            i4 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i4 != 1 || i4 >= str.length()) {
            i2 = 0;
        } else {
            i2 = 0;
            arrayList.add(new v15(str.charAt(i4), new float[0]));
        }
        return (v15[]) arrayList.toArray(new v15[i2]);
    }

    public static final b66 k(Context context, Class cls, String str) {
        if (m17.s0(str)) {
            p70.s("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            return null;
        }
        if (!str.equals(":memory:")) {
            return new b66(context, cls, str);
        }
        p70.s("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        return null;
    }

    public static boolean n() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            l92.d();
            l92 l92VarD = l92.d();
            l92VarD.a();
            Context context = l92VarD.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    public static Object o(dv0 dv0Var, Object obj, Function2 function2) {
        function2.getClass();
        return function2.invoke(obj, dv0Var);
    }

    public static dv0 p(dv0 dv0Var, ev0 ev0Var) {
        ev0Var.getClass();
        if (t73.d(dv0Var.getKey(), ev0Var)) {
            return dv0Var;
        }
        return null;
    }

    public static Drawable q(Context context, Context context2, int i2, Resources.Theme theme) {
        try {
            if (n) {
                return v(context2, i2, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e2) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e2;
            }
            return context2.getDrawable(i2);
        } catch (NoClassDefFoundError unused2) {
            n = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = i46.a;
        return resources.getDrawable(i2, theme);
    }

    public static final Bundle r(AudioDeviceInfo audioDeviceInfo) {
        String str;
        Bundle bundle = new Bundle();
        int type = audioDeviceInfo.getType();
        if (type == 3) {
            str = "MicrophoneWired";
        } else if (type == 15) {
            str = "MicrophoneBuiltIn";
        } else if (type == 18) {
            str = "Telephony";
        } else if (type != 7) {
            str = type != 8 ? "Unknown device type" : "BluetoothA2DP";
        } else {
            str = "BluetoothSCO";
        }
        bundle.putString("name", audioDeviceInfo.getProductName().toString());
        bundle.putString("type", str);
        bundle.putString("uid", String.valueOf(audioDeviceInfo.getId()));
        return bundle;
    }

    public static r57 s() {
        r57 r57Var;
        r57 r57Var2 = o;
        if (r57Var2 != null) {
            return r57Var2;
        }
        try {
            r57Var = new r57(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 13);
        } catch (NoSuchMethodException unused) {
            r57Var = new r57(null, null, null, null, 13);
        }
        o = r57Var;
        return r57Var;
    }

    public static synchronized boolean t(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = a;
        if (context2 != null && (bool = b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        b = null;
        if (v05.S()) {
            b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                b = Boolean.FALSE;
            }
        }
        a = applicationContext;
        return b.booleanValue();
    }

    public static final boolean u(int i2, String str) {
        char cCharAt = str.charAt(i2);
        return 'A' <= cCharAt && cCharAt < '[';
    }

    public static Drawable v(Context context, int i2, Resources.Theme theme) {
        if (theme != null) {
            ot0 ot0Var = new ot0(context);
            ot0Var.b = theme;
            ot0Var.a(theme.getResources().getConfiguration());
            context = ot0Var;
        }
        return l70.o(context, i2);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017c */
    /* JADX WARN: Code duplicated, block: B:108:0x0195 */
    /* JADX WARN: Code duplicated, block: B:110:0x019e */
    /* JADX WARN: Code duplicated, block: B:111:0x01a1 */
    /* JADX WARN: Code duplicated, block: B:138:0x0171 */
    /* JADX WARN: Code duplicated, block: B:148:0x01aa */
    /* JADX WARN: Code duplicated, block: B:150:0x018b */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee */
    /* JADX WARN: Multi-variable type inference failed */
    public static void w(Intent intent) {
        int iIntValue;
        int i2;
        Throwable e2;
        Object[] objArr;
        long j2;
        l92 l92VarD;
        y92 y92Var;
        String str;
        String str2;
        String[] strArrSplit;
        String str3;
        if (F(intent)) {
            x("_nr", intent.getExtras());
        }
        int i3 = 0;
        if ((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : n()) {
            lf7 lf7Var = (lf7) FirebaseMessaging.l.get();
            if (lf7Var == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            yc4 yc4Var = null;
            str = null;
            String str4 = null;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                    i2 = iIntValue;
                } else if (obj instanceof String) {
                    try {
                        iIntValue = Integer.parseInt((String) obj);
                        i2 = iIntValue;
                    } catch (NumberFormatException unused) {
                        Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                }
                String string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    try {
                        l92 l92VarD2 = l92.d();
                        try {
                            Object obj2 = p92.m;
                            string = (String) q23.d(((p92) l92VarD2.b(q92.class)).c());
                        } catch (InterruptedException e3) {
                            e2 = e3;
                            c82.o(e2);
                            return;
                        }
                    } catch (InterruptedException | ExecutionException e4) {
                        e2 = e4;
                    }
                }
                String str5 = string;
                l92 l92VarD3 = l92.d();
                l92VarD3.a();
                String packageName = l92VarD3.a.getPackageName();
                wc4 wc4Var = lq4.k(extras) ? wc4.z : wc4.y;
                String string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                    objArr = 2;
                } else {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                }
                if (objArr == 2) {
                    i3 = 5;
                } else if (objArr == 1) {
                    i3 = 10;
                }
                int i4 = i3;
                String string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                String str6 = string3 != null ? string3 : "";
                String string4 = extras.getString("from");
                if (string4 != null && string4.startsWith("/topics/")) {
                    str4 = string4;
                }
                String str7 = str4 != null ? str4 : "";
                String string5 = extras.getString("collapse_key");
                String str8 = string5 != null ? string5 : "";
                String string6 = extras.getString("google.c.a.m_l");
                String str9 = string6 != null ? string6 : "";
                String string7 = extras.getString("google.c.a.c_l");
                String str10 = string7 != null ? string7 : "";
                if (extras.containsKey("google.c.sender.id")) {
                    try {
                        j2 = Long.parseLong(extras.getString("google.c.sender.id"));
                    } catch (NumberFormatException e5) {
                        Log.w("FirebaseMessaging", "error parsing project number", e5);
                        l92VarD = l92.d();
                        y92Var = l92VarD.c;
                        l92VarD.a();
                        str = y92Var.e;
                        if (str != null) {
                            try {
                                j2 = Long.parseLong(str);
                            } catch (NumberFormatException e6) {
                                Log.w("FirebaseMessaging", "error parsing sender ID", e6);
                                l92VarD.a();
                                str2 = y92Var.b;
                                if (str2.startsWith("1:")) {
                                    strArrSplit = str2.split(":");
                                    if (strArrSplit.length < 2) {
                                        j2 = 0;
                                    } else {
                                        str3 = strArrSplit[1];
                                        if (str3.isEmpty()) {
                                            j2 = 0;
                                        } else {
                                            try {
                                                j2 = Long.parseLong(str3);
                                            } catch (NumberFormatException e7) {
                                                Log.w("FirebaseMessaging", "error parsing app ID", e7);
                                                j2 = 0;
                                            }
                                        }
                                    }
                                } else {
                                    try {
                                        j2 = Long.parseLong(str2);
                                    } catch (NumberFormatException e8) {
                                        Log.w("FirebaseMessaging", "error parsing app ID", e8);
                                        j2 = 0;
                                    }
                                }
                            }
                        } else {
                            l92VarD.a();
                            str2 = y92Var.b;
                            if (str2.startsWith("1:")) {
                                try {
                                    j2 = Long.parseLong(str2);
                                } catch (NumberFormatException e9) {
                                    Log.w("FirebaseMessaging", "error parsing app ID", e9);
                                    j2 = 0;
                                }
                            } else {
                                strArrSplit = str2.split(":");
                                if (strArrSplit.length < 2) {
                                    j2 = 0;
                                } else {
                                    str3 = strArrSplit[1];
                                    if (str3.isEmpty()) {
                                        j2 = 0;
                                    } else {
                                        try {
                                            j2 = Long.parseLong(str3);
                                        } catch (NumberFormatException e10) {
                                            Log.w("FirebaseMessaging", "error parsing app ID", e10);
                                            j2 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    l92VarD = l92.d();
                    y92Var = l92VarD.c;
                    l92VarD.a();
                    str = y92Var.e;
                    if (str != null) {
                        try {
                            j2 = Long.parseLong(str);
                        } catch (NumberFormatException e11) {
                            Log.w("FirebaseMessaging", "error parsing sender ID", e11);
                            l92VarD.a();
                            str2 = y92Var.b;
                            if (str2.startsWith("1:")) {
                                strArrSplit = str2.split(":");
                                if (strArrSplit.length < 2) {
                                    j2 = 0;
                                } else {
                                    str3 = strArrSplit[1];
                                    if (str3.isEmpty()) {
                                        j2 = 0;
                                    } else {
                                        try {
                                            j2 = Long.parseLong(str3);
                                        } catch (NumberFormatException e12) {
                                            Log.w("FirebaseMessaging", "error parsing app ID", e12);
                                            j2 = 0;
                                        }
                                    }
                                }
                            } else {
                                try {
                                    j2 = Long.parseLong(str2);
                                } catch (NumberFormatException e13) {
                                    Log.w("FirebaseMessaging", "error parsing app ID", e13);
                                    j2 = 0;
                                }
                            }
                        }
                    } else {
                        l92VarD.a();
                        str2 = y92Var.b;
                        if (str2.startsWith("1:")) {
                            try {
                                j2 = Long.parseLong(str2);
                            } catch (NumberFormatException e14) {
                                Log.w("FirebaseMessaging", "error parsing app ID", e14);
                                j2 = 0;
                            }
                        } else {
                            strArrSplit = str2.split(":");
                            if (strArrSplit.length < 2) {
                                j2 = 0;
                            } else {
                                str3 = strArrSplit[1];
                                if (str3.isEmpty()) {
                                    j2 = 0;
                                } else {
                                    try {
                                        j2 = Long.parseLong(str3);
                                    } catch (NumberFormatException e15) {
                                        Log.w("FirebaseMessaging", "error parsing app ID", e15);
                                        j2 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
                yc4Var = new yc4(j2 > 0 ? j2 : 0L, str6, str5, wc4Var, packageName, str8, i4, i2, str7, str9, str10);
            }
            if (yc4Var == null) {
                return;
            }
            try {
                ku kuVar = new ku(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)));
                yr1 yr1Var = new yr1("proto");
                new g84(29);
                mf7 mf7Var = (mf7) lf7Var;
                Set set = mf7Var.a;
                if (!set.contains(yr1Var)) {
                    throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", yr1Var, set));
                }
                pu puVar = mf7Var.b;
                pf7 pf7Var = mf7Var.c;
                aw4 aw4Var = new aw4();
                aw4Var.x = puVar;
                aw4Var.y = yr1Var;
                aw4Var.z = pf7Var;
                aw4Var.i(new wt(new zc4(yc4Var), kuVar));
            } catch (RuntimeException e16) {
                Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e16);
            }
        }
    }

    public static void x(String str, Bundle bundle) {
        try {
            l92.d();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e2) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e2);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e3) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e3);
                }
            }
            String str2 = lq4.k(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            w9 w9Var = (w9) l92.d().b(w9.class);
            if (w9Var != null) {
                ((x9) w9Var).a(str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static Typeface y(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || h64.b(configuration) == Integer.MAX_VALUE || h64.b(configuration) == 0 || typeface == null) {
            return null;
        }
        return vv3.e(typeface, to.c(h64.b(configuration) + vv3.a(typeface), 1, 1000), typeface.isItalic());
    }

    public static fv0 z(dv0 dv0Var, ev0 ev0Var) {
        ev0Var.getClass();
        return t73.d(dv0Var.getKey(), ev0Var) ? ar1.x : dv0Var;
    }

    public abstract void A(int i2);

    public abstract void B(Typeface typeface, boolean z);

    public jd4 l(od4 od4Var) {
        ByteBuffer byteBuffer = ((i61) od4Var).B;
        byteBuffer.getClass();
        t78.g(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return m(od4Var, byteBuffer);
    }

    public abstract jd4 m(od4 od4Var, ByteBuffer byteBuffer);
}
