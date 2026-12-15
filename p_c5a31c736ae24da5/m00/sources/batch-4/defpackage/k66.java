package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.AtomicFile;
import android.util.Base64;
import android.util.Log;
import android.view.MenuItem;
import com.testranker.android.R;
import expo.modules.securestore.SecureStoreOptions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k66 implements wa7, jv4, oq1, o12, li1, sk3, ph, ki1, hb4, ln3 {
    public static volatile k66 B;
    public static k66 y;
    public Object x;
    public static final l66 z = new l66(0, 0, 0, false, false);
    public static final Object A = new Object();
    public static final String[] C = {"_data"};

    public k66(int i) {
        switch (i) {
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                this.x = new AtomicInteger(0);
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                this.x = new Float[zx3.values().length];
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                this.x = new LinkedHashMap();
                break;
            case 9:
                this.x = new HashSet();
                break;
            case 10:
                this.x = new pz6(zk7.b);
                break;
            case 12:
                this.x = new ArrayDeque();
                break;
            case 17:
                this.x = new hj2(5, 1.0f, false, 0);
                break;
            case 21:
                this.x = e33.j();
                break;
            default:
                this.x = new ConcurrentHashMap();
                break;
        }
    }

    public static synchronized k66 r() {
        try {
            if (y == null) {
                y = new k66();
            }
        } catch (Throwable th) {
            throw th;
        }
        return y;
    }

    public static k66 s() {
        if (B == null) {
            synchronized (A) {
                try {
                    if (B == null) {
                        B = new k66(1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        k66 k66Var = B;
        lq7.l(k66Var);
        return k66Var;
    }

    public mn3 A(vi4 vi4Var) {
        String strB = vi4Var.b();
        if ("d1".equals(strB)) {
            return new av5(this, 0);
        }
        if ("d2".equals(strB)) {
            return new av5(this, 1);
        }
        return null;
    }

    public ln3 M(uh0 uh0Var, vi4 vi4Var) {
        return null;
    }

    public File P(rk3 rk3Var) {
        rk3Var.getClass();
        return ((li1) this.x).P(rk3Var);
    }

    public void T(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        p00 p00Var = (p00) this.x;
        if (charSequence != null) {
            if (p00Var.e0()) {
                p00Var.j0(charSequence);
            }
            p00Var.u0.d(null);
        }
    }

    @Override // defpackage.sk3
    public String b(SecureStoreOptions secureStoreOptions) {
        secureStoreOptions.getClass();
        return dr0.i("RSA/None/PKCS1Padding:", secureStoreOptions.getKeychainService());
    }

    @Override // defpackage.ki1
    public li1 build() {
        File cacheDir = ((vf0) this.x).x.getCacheDir();
        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
        if (file == null || (!file.isDirectory() && !file.mkdirs())) {
            return null;
        }
        gj1 gj1Var = new gj1();
        gj1Var.A = new be1(12);
        gj1Var.z = file;
        gj1Var.x = 262144000L;
        gj1Var.y = new be1(28);
        return gj1Var;
    }

    @Override // defpackage.sk3
    public KeyStore.Entry c(KeyStore keyStore, SecureStoreOptions secureStoreOptions) throws bl3 {
        keyStore.getClass();
        secureStoreOptions.getClass();
        throw new bl3("Tried to initialize HybridAESEncryptor key store entry on Android SDK >= 23. This shouldn't happen. If you see this message report an issue at https://github.com/expo/expo.");
    }

    public void clear() {
        ((li1) this.x).clear();
    }

    @Override // defpackage.o12
    public Object create() {
        oc7 oc7Var = (oc7) this.x;
        return new ls1((ao2) oc7Var.b, (ao2) oc7Var.c, (ao2) oc7Var.d, (ao2) oc7Var.e, (hs1) oc7Var.f, (hs1) oc7Var.g, (t58) oc7Var.h);
    }

    @Override // defpackage.sk3
    public String d(SecureStoreOptions secureStoreOptions, boolean z2) {
        secureStoreOptions.getClass();
        return bv0.i(b(secureStoreOptions), ":", z2 ? "keystoreAuthenticated" : "keystoreUnauthenticated");
    }

    public void e(pg0 pg0Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.x;
        long[] jArr = pg0Var.e;
        if (jArr.length <= 0 || linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        linkedHashMap.put(Long.valueOf(pg0Var.e[0]), pg0Var);
    }

    @Override // defpackage.wa7
    public Cursor f(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.x).query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, C, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, null);
    }

    public boolean g(jb4 jb4Var, MenuItem menuItem) {
        vl4 vl4Var = ((xl4) ((z30) this.x)).B;
        return (vl4Var == null || k67.d((k67) ((k84) vl4Var).y, menuItem)) ? false : true;
    }

    public boolean h(CharSequence charSequence, int i, int i2, dj7 dj7Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), (String) this.x)) {
            return true;
        }
        dj7Var.c = (dj7Var.c & 3) | 4;
        return false;
    }

    public void h0(rk3 rk3Var, t58 t58Var) {
        rk3Var.getClass();
        li1 li1Var = (li1) this.x;
        li1Var.y0(rk3Var);
        li1Var.h0(rk3Var, t58Var);
    }

    public void i(Serializable serializable, Object obj) {
        f13 f13Var = (f13) obj;
        f13Var.getClass();
        n13.b((n13) this.x, f13Var, ((lx0) serializable).y);
    }

    public void k(vi4 vi4Var, Object obj) {
        cv5 cv5Var = (cv5) this.x;
        String strB = vi4Var.b();
        if ("k".equals(strB)) {
            if (obj instanceof Integer) {
                hn3.y.getClass();
                hn3 hn3Var = (hn3) hn3.z.get((Integer) obj);
                if (hn3Var == null) {
                    hn3Var = hn3.A;
                }
                cv5Var.D = hn3Var;
                return;
            }
            return;
        }
        if ("mv".equals(strB)) {
            if (obj instanceof int[]) {
                cv5Var.x = (int[]) obj;
            }
        } else {
            if ("xs".equals(strB)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    cv5Var.y = str;
                    return;
                }
                return;
            }
            if (!"xi".equals(strB)) {
                "pn".equals(strB);
            } else if (obj instanceof Integer) {
                cv5Var.z = ((Integer) obj).intValue();
            }
        }
    }

    public boolean l(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return z(context, context.getClass().getName(), intent, serviceConnection, i, null);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002b */
    public String m(ue2 ue2Var) {
        String displayName;
        String str = ue2Var.d;
        String str2 = ue2Var.b;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            displayName = "";
        } else {
            Locale localeForLanguageTag = Locale.forLanguageTag(str);
            String str3 = sq7.a;
            Locale locale = Locale.getDefault(Locale.Category.DISPLAY);
            displayName = localeForLanguageTag.getDisplayName(locale);
            if (TextUtils.isEmpty(displayName)) {
                displayName = "";
            } else {
                try {
                    int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
                    displayName = displayName.substring(0, iOffsetByCodePoints).toUpperCase(locale) + displayName.substring(iOffsetByCodePoints);
                } catch (IndexOutOfBoundsException unused) {
                }
            }
        }
        String strT = t(displayName, n(ue2Var));
        if (!TextUtils.isEmpty(strT)) {
            return strT;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return str2;
    }

    public String n(ue2 ue2Var) {
        Resources resources = (Resources) this.x;
        int i = ue2Var.f;
        String string = (i & 2) != 0 ? resources.getString(R.string.exo_track_role_alternate) : "";
        if ((i & 4) != 0) {
            string = t(string, resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i & 8) != 0) {
            string = t(string, resources.getString(R.string.exo_track_role_commentary));
        }
        return (i & 1088) != 0 ? t(string, resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    public Object p(String str, JSONObject jSONObject, KeyStore.PrivateKeyEntry privateKeyEntry, SecureStoreOptions secureStoreOptions, wq6 wq6Var, uh6 uh6Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrDecode = Base64.decode(jSONObject.getString("esk"), 0);
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        cipher.getClass();
        cipher.init(2, privateKeyEntry.getPrivateKey());
        return ((to4) this.x).q(str, jSONObject, new KeyStore.SecretKeyEntry(new SecretKeySpec(cipher.doFinal(bArrDecode), "AES")), secureStoreOptions, wq6Var, uh6Var);
    }

    public mz6 q() {
        return (mz6) ((pz6) this.x).h();
    }

    public String t(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : ((Resources) this.x).getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    public RectF u(Context context, int i) {
        float fFloatValue;
        float fFloatValue2;
        Float[] fArr = (Float[]) this.x;
        context.getClass();
        float fFloatValue3 = 0.0f;
        if (i == 0) {
            Float f = fArr[5];
            float fFloatValue4 = (f == null && (f = fArr[1]) == null && (f = fArr[7]) == null && (f = fArr[0]) == null) ? 0.0f : f.floatValue();
            Float f2 = fArr[9];
            float fFloatValue5 = (f2 == null && (f2 = fArr[3]) == null && (f2 = fArr[11]) == null && (f2 = fArr[8]) == null && (f2 = fArr[0]) == null) ? 0.0f : f2.floatValue();
            Float f3 = fArr[6];
            float fFloatValue6 = (f3 == null && (f3 = fArr[2]) == null && (f3 = fArr[7]) == null && (f3 = fArr[0]) == null) ? 0.0f : f3.floatValue();
            Float f4 = fArr[10];
            if (f4 != null) {
                fFloatValue3 = f4.floatValue();
            } else {
                Float f5 = fArr[4];
                if (f5 == null && (f5 = fArr[11]) == null && (f5 = fArr[8]) == null) {
                    Float f6 = fArr[0];
                    if (f6 != null) {
                        fFloatValue3 = f6.floatValue();
                    }
                } else {
                    fFloatValue3 = f5.floatValue();
                }
            }
            return new RectF(fFloatValue4, fFloatValue5, fFloatValue6, fFloatValue3);
        }
        if (i != 1) {
            p70.s("Expected resolved layout direction");
            return null;
        }
        if (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
            Float f7 = fArr[6];
            float fFloatValue7 = (f7 == null && (f7 = fArr[2]) == null && (f7 = fArr[7]) == null && (f7 = fArr[0]) == null) ? 0.0f : f7.floatValue();
            Float f8 = fArr[9];
            if (f8 != null) {
                fFloatValue2 = f8.floatValue();
            } else {
                Float f9 = fArr[3];
                fFloatValue2 = (f9 == null && (f9 = fArr[11]) == null && (f9 = fArr[8]) == null && (f9 = fArr[0]) == null) ? 0.0f : f9.floatValue();
            }
            Float f10 = fArr[5];
            float fFloatValue8 = (f10 == null && (f10 = fArr[1]) == null && (f10 = fArr[7]) == null && (f10 = fArr[0]) == null) ? 0.0f : f10.floatValue();
            Float f11 = fArr[10];
            if (f11 != null) {
                fFloatValue3 = f11.floatValue();
            } else {
                Float f12 = fArr[4];
                if (f12 == null && (f12 = fArr[11]) == null && (f12 = fArr[8]) == null) {
                    Float f13 = fArr[0];
                    if (f13 != null) {
                        fFloatValue3 = f13.floatValue();
                    }
                } else {
                    fFloatValue3 = f12.floatValue();
                }
            }
            return new RectF(fFloatValue7, fFloatValue2, fFloatValue8, fFloatValue3);
        }
        Float f14 = fArr[6];
        float fFloatValue9 = (f14 == null && (f14 = fArr[1]) == null && (f14 = fArr[7]) == null && (f14 = fArr[0]) == null) ? 0.0f : f14.floatValue();
        Float f15 = fArr[9];
        if (f15 != null) {
            fFloatValue = f15.floatValue();
        } else {
            Float f16 = fArr[3];
            fFloatValue = (f16 == null && (f16 = fArr[11]) == null && (f16 = fArr[8]) == null && (f16 = fArr[0]) == null) ? 0.0f : f16.floatValue();
        }
        Float f17 = fArr[5];
        float fFloatValue10 = (f17 == null && (f17 = fArr[2]) == null && (f17 = fArr[7]) == null && (f17 = fArr[0]) == null) ? 0.0f : f17.floatValue();
        Float f18 = fArr[10];
        if (f18 != null) {
            fFloatValue3 = f18.floatValue();
        } else {
            Float f19 = fArr[4];
            if (f19 == null && (f19 = fArr[11]) == null && (f19 = fArr[8]) == null) {
                Float f20 = fArr[0];
                if (f20 != null) {
                    fFloatValue3 = f20.floatValue();
                }
            } else {
                fFloatValue3 = f19.floatValue();
            }
        }
        return new RectF(fFloatValue9, fFloatValue, fFloatValue10, fFloatValue3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027 */
    public void v(mz6 mz6Var) {
        Object objH;
        Object obj;
        mz6Var.getClass();
        pz6 pz6Var = (pz6) this.x;
        do {
            objH = pz6Var.h();
            mz6 mz6Var2 = (mz6) objH;
            if (mz6Var2 instanceof zu5 ? true : t73.d(mz6Var2, zk7.b)) {
                obj = mz6Var;
            } else if (mz6Var2 instanceof b21) {
                int i = mz6Var.a;
                int i2 = mz6Var2.a;
                obj = mz6Var2;
                if (i > i2) {
                    obj = mz6Var;
                }
            } else {
                boolean z2 = mz6Var2 instanceof b92;
                obj = mz6Var2;
                if (!z2) {
                    c82.b();
                    return;
                }
            }
            ic3 ic3Var = sn2.b;
            if (objH == null) {
                objH = ic3Var;
            }
            if (obj == null) {
                obj = ic3Var;
            }
        } while (!pz6Var.i(objH, obj));
    }

    public void x(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.x;
        if ((serviceConnection instanceof sn8) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    public void y(Throwable th, String str, String str2, int i, long j) {
        File file = (File) this.x;
        try {
            if (file.isDirectory() || file.mkdirs()) {
                File file2 = new File(file, "crash-" + i + "-" + j + ".json");
                String name = th.getClass().getName();
                qw0.Companion.getClass();
                StringBuilder sb = new StringBuilder(th.toString());
                Throwable cause = th.getCause();
                for (int i2 = 0; cause != null && i2 < 5; i2++) {
                    sb.append("\nCaused by: ");
                    sb.append(cause.toString());
                    cause = cause.getCause();
                }
                String string = sb.toString();
                StackTraceElement[] stackTrace = th.getStackTrace();
                stackTrace.getClass();
                ArrayList arrayList = new ArrayList(stackTrace.length);
                for (StackTraceElement stackTraceElement : stackTrace) {
                    String string2 = stackTraceElement.toString();
                    string2.getClass();
                    arrayList.add(string2);
                }
                f25 f25Var = new f25(str2, i, j, name, string, str, arrayList);
                AtomicFile atomicFile = new AtomicFile(file2);
                FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                try {
                    yd3 yd3Var = bw0.a;
                    yd3Var.getClass();
                    byte[] bytes = yd3Var.d(f25.Companion.serializer(), f25Var).getBytes(qf0.a);
                    bytes.getClass();
                    fileOutputStreamStartWrite.write(bytes);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                } catch (Throwable unused) {
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public void y0(rk3 rk3Var) {
        rk3Var.getClass();
        ((li1) this.x).y0(rk3Var);
    }

    public boolean z(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, Executor executor) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.x;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((m68.a(context).b(0, packageName).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof sn8) {
            if (executor == null) {
                executor = null;
            }
            return (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i) : e20.o(context, intent, i, executor, serviceConnection);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean zBindService = (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i) : e20.o(context, intent, i, executor, serviceConnection);
            if (zBindService) {
                return zBindService;
            }
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th) {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            throw th;
        }
    }

    public Object a() {
        return this;
    }

    public void j() {
    }

    public void o(jb4 jb4Var) {
    }

    public void w(vi4 vi4Var, xh0 xh0Var) {
    }

    public void E(vi4 vi4Var, uh0 uh0Var, vi4 vi4Var2) {
    }

    public /* synthetic */ k66(Object obj) {
        this.x = obj;
    }

    public k66(Class cls) {
        cls.getClass();
        this.x = cls;
    }

    public k66(Context context) {
        this.x = new vf0(context);
    }
}
