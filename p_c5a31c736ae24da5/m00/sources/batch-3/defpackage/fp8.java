package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fp8 implements nj8 {
    public static volatile fp8 h0;
    public ih8 A;
    public do8 B;
    public ua8 C;
    public final dh8 D;
    public dh8 E;
    public dn8 F;
    public jv6 H;
    public final ni8 I;
    public boolean K;
    public long L;
    public ArrayList M;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public FileLock T;
    public FileChannel U;
    public ArrayList V;
    public ArrayList W;
    public final HashMap Y;
    public final HashMap Z;
    public final HashMap a0;
    public pl8 c0;
    public String d0;
    public qn8 e0;
    public long f0;
    public final ai8 x;
    public final dh8 y;
    public ec8 z;
    public final AtomicBoolean J = new AtomicBoolean(false);
    public final LinkedList N = new LinkedList();
    public final HashMap b0 = new HashMap();
    public final d66 g0 = new d66(this);
    public long X = -1L;
    public final so8 G = new so8(this);

    public fp8(s00 s00Var) {
        this.I = ni8.m(s00Var.a, null, null);
        dh8 dh8Var = new dh8(this, 2);
        dh8Var.i1();
        this.D = dh8Var;
        dh8 dh8Var2 = new dh8(this, 0);
        dh8Var2.i1();
        this.y = dh8Var2;
        ai8 ai8Var = new ai8(this);
        ai8Var.i1();
        this.x = ai8Var;
        this.Y = new HashMap();
        this.Z = new HashMap();
        this.a0 = new HashMap();
        z().p1(new d97(this, s00Var));
    }

    public static final void A(yh8 yh8Var, int i, String str) {
        List listG = yh8Var.g();
        for (int i2 = 0; i2 < listG.size(); i2++) {
            if ("_err".equals(((ei8) listG.get(i2)).p())) {
                return;
            }
        }
        ci8 ci8VarA = ei8.A();
        ci8VarA.g("_err");
        ci8VarA.j(i);
        ei8 ei8Var = (ei8) ci8VarA.d();
        ci8 ci8VarA2 = ei8.A();
        ci8VarA2.g("_ev");
        ci8VarA2.h(str);
        ei8 ei8Var2 = (ei8) ci8VarA2.d();
        yh8Var.k(ei8Var);
        yh8Var.k(ei8Var2);
    }

    public static final void B(yh8 yh8Var, String str) {
        List listG = yh8Var.g();
        for (int i = 0; i < listG.size(); i++) {
            if (str.equals(((ei8) listG.get(i)).p())) {
                yh8Var.m(i);
                return;
            }
        }
    }

    public static String J(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    public static final boolean Q(uq8 uq8Var) {
        return !TextUtils.isEmpty(uq8Var.y);
    }

    public static final void R(oo8 oo8Var) {
        if (oo8Var == null) {
            a66.m("Upload Component not created");
        } else {
            if (oo8Var.A) {
                return;
            }
            a66.m("Component not initialized: ".concat(String.valueOf(oo8Var.getClass())));
        }
    }

    public static final Boolean S(uq8 uq8Var) {
        Boolean bool = uq8Var.M;
        String str = uq8Var.Z;
        if (!TextUtils.isEmpty(str)) {
            int iOrdinal = ((pj8) hq6.b(str).x).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return null;
            }
            if (iOrdinal == 2) {
                return Boolean.TRUE;
            }
            if (iOrdinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    public static fp8 y(Context context) {
        lq7.l(context);
        lq7.l(context.getApplicationContext());
        if (h0 == null) {
            synchronized (fp8.class) {
                try {
                    if (h0 == null) {
                        h0 = new fp8(new s00(context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return h0;
    }

    public final int C(String str, o66 o66Var) {
        pj8 pj8VarK1;
        ai8 ai8Var = this.x;
        gg8 gg8VarB1 = ai8Var.B1(str);
        sj8 sj8Var = sj8.B;
        if (gg8VarB1 == null) {
            o66Var.k(sj8Var, rb8.G);
            return 1;
        }
        ec8 ec8Var = this.z;
        R(ec8Var);
        fh8 fh8VarI2 = ec8Var.i2(str);
        if (fh8VarI2 == null || ((pj8) hq6.b(fh8VarI2.s()).x) != pj8.z || (pj8VarK1 = ai8Var.k1(str, sj8Var)) == pj8.y) {
            o66Var.k(sj8Var, rb8.z);
            if (ai8Var.A1(str, sj8Var)) {
                return 0;
            }
        } else {
            o66Var.k(sj8Var, rb8.F);
            if (pj8VarK1 == pj8.B) {
                return 0;
            }
        }
        return 1;
    }

    public final HashMap D(zh8 zh8Var) {
        Serializable serializableV1;
        HashMap map = new HashMap();
        i0();
        HashMap map2 = new HashMap();
        for (ei8 ei8Var : zh8Var.o()) {
            if (ei8Var.p().startsWith("gad_") && (serializableV1 = dh8.v1(ei8Var)) != null) {
                map2.put(ei8Var.p(), serializableV1);
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    public final void E() {
        z().f1();
        if (this.N.isEmpty()) {
            return;
        }
        if (this.e0 == null) {
            this.e0 = new qn8(this, this.I, 2);
        }
        if (((fc8) this.e0).c != 0) {
            return;
        }
        h0().getClass();
        long jMax = Math.max(0L, ((long) ((Integer) xf8.B0.a(null)).intValue()) - (SystemClock.elapsedRealtime() - this.f0));
        q().L.c(Long.valueOf(jMax), "Scheduling notify next app runnable, delay in ms");
        if (this.e0 == null) {
            this.e0 = new qn8(this, this.I, 2);
        }
        this.e0.b(jMax);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x03f6 */
    /* JADX WARN: Code duplicated, block: B:115:0x0415 */
    /* JADX WARN: Code duplicated, block: B:117:0x0430 */
    /* JADX WARN: Code duplicated, block: B:121:0x0446 */
    /* JADX WARN: Code duplicated, block: B:123:0x0456 */
    /* JADX WARN: Code duplicated, block: B:124:0x0458 */
    /* JADX WARN: Code duplicated, block: B:126:0x0468 */
    /* JADX WARN: Code duplicated, block: B:130:0x046f */
    /* JADX WARN: Code duplicated, block: B:131:0x0471 */
    /* JADX WARN: Code duplicated, block: B:136:0x049f */
    /* JADX WARN: Code duplicated, block: B:139:0x04a4 */
    /* JADX WARN: Code duplicated, block: B:140:0x04a5 */
    /* JADX WARN: Code duplicated, block: B:142:0x04b6 */
    /* JADX WARN: Code duplicated, block: B:145:0x04bd */
    /* JADX WARN: Code duplicated, block: B:147:0x04c7 */
    /* JADX WARN: Code duplicated, block: B:151:0x04ef */
    /* JADX WARN: Code duplicated, block: B:153:0x04fe */
    /* JADX WARN: Code duplicated, block: B:160:0x052a */
    /* JADX WARN: Code duplicated, block: B:161:0x0532 */
    /* JADX WARN: Code duplicated, block: B:162:0x0534 */
    /* JADX WARN: Code duplicated, block: B:163:0x0538 */
    /* JADX WARN: Code duplicated, block: B:165:0x0546 */
    /* JADX WARN: Code duplicated, block: B:167:0x0555 */
    /* JADX WARN: Code duplicated, block: B:173:0x057b */
    /* JADX WARN: Code duplicated, block: B:174:0x0583 */
    /* JADX WARN: Code duplicated, block: B:188:0x05c3 */
    /* JADX WARN: Code duplicated, block: B:191:0x05de */
    /* JADX WARN: Code duplicated, block: B:195:0x05e8 */
    /* JADX WARN: Code duplicated, block: B:198:0x05fa */
    /* JADX WARN: Code duplicated, block: B:211:0x067e */
    /* JADX WARN: Code duplicated, block: B:213:0x068a */
    /* JADX WARN: Code duplicated, block: B:218:0x06c9 */
    /* JADX WARN: Code duplicated, block: B:224:0x06f3 */
    /* JADX WARN: Code duplicated, block: B:225:0x06fd */
    /* JADX WARN: Code duplicated, block: B:235:0x074f */
    /* JADX WARN: Code duplicated, block: B:237:0x0758 */
    /* JADX WARN: Code duplicated, block: B:239:0x075e */
    /* JADX WARN: Code duplicated, block: B:240:0x0767 */
    /* JADX WARN: Code duplicated, block: B:44:0x017e */
    /* JADX WARN: Code duplicated, block: B:489:0x0469 */
    /* JADX WARN: Code duplicated, block: B:493:0x069f */
    /* JADX WARN: Code duplicated, block: B:497:0x06dc */
    /* JADX WARN: Code duplicated, block: B:499:0x06c3 */
    /* JADX WARN: Code duplicated, block: B:503:0x05d3 */
    /* JADX WARN: Code duplicated, block: B:505:0x04cd */
    /* JADX WARN: Code duplicated, block: B:509:0x0777 */
    public final boolean F(long j, String str) {
        boolean z;
        int i;
        Long l;
        ni8 ni8Var;
        long j2;
        int i2;
        Long l2;
        long j3;
        long j4;
        long j5;
        int iX1;
        HashMap map;
        long jP;
        Long l3;
        ei8 ei8VarO1;
        Long lValueOf;
        String str2;
        oi8 oi8Var;
        String str3;
        String str4;
        int i3;
        int i4;
        ei8 ei8VarJ;
        String str5;
        int i5;
        Bundle bundleN1;
        int i6;
        dh8 dh8VarI0;
        ArrayList arrayList;
        Iterator it;
        ci8 ci8VarA;
        Object obj;
        ei8 ei8VarJ2;
        String str6;
        int i7;
        ArrayList arrayList2;
        int i8;
        int i9;
        int i10;
        String strR;
        int iCharCount;
        int iCodePointAt;
        oi8 oi8Var2;
        fp8 fp8Var = this;
        String str7 = "1";
        String str8 = "_ai";
        String str9 = "purchase";
        String str10 = "items";
        Long l4 = 1L;
        fp8Var.e0().S1();
        try {
            gj1 gj1Var = new gj1(fp8Var);
            fp8Var.e0().O1(str, j, fp8Var.X, gj1Var);
            ArrayList arrayList3 = (ArrayList) gj1Var.A;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                e0().T1();
                z = false;
            } else {
                oi8 oi8Var3 = (oi8) ((qi8) gj1Var.y).h();
                oi8Var3.b();
                ((qi8) ((xl8) oi8Var3).y).Z();
                int i11 = -1;
                int i12 = -1;
                int i13 = 0;
                int i14 = 0;
                boolean z2 = false;
                boolean z3 = false;
                yh8 yh8Var = null;
                yh8 yh8Var2 = null;
                while (true) {
                    int size = ((ArrayList) gj1Var.A).size();
                    i = i14;
                    l = l4;
                    ni8Var = fp8Var.I;
                    if (i13 >= size) {
                        break;
                    }
                    yh8 yh8Var3 = (yh8) ((zh8) ((ArrayList) gj1Var.A).get(i13)).h();
                    int i15 = i13;
                    String str11 = str10;
                    if (fp8Var.c0().v1(((qi8) gj1Var.y).o(), yh8Var3.n())) {
                        fp8Var.q().l1().d(yg8.o1(((qi8) gj1Var.y).o()), ni8Var.h().a(yh8Var3.n()), "Dropping blocked raw event. appId");
                        if (!str7.equals(fp8Var.c0().S(((qi8) gj1Var.y).o(), "measurement.upload.blacklist_internal")) && !str7.equals(fp8Var.c0().S(((qi8) gj1Var.y).o(), "measurement.upload.blacklist_public")) && !"_err".equals(yh8Var3.n())) {
                            fp8Var.j0();
                            qp8.w1(fp8Var.g0, ((qi8) gj1Var.y).o(), 11, "_ev", yh8Var3.n(), 0);
                        }
                        str4 = str8;
                        str3 = str9;
                        i14 = i;
                        i5 = i15;
                        str5 = str11;
                    } else {
                        String strN = yh8Var3.n();
                        if (strN.equals(str9) || strN.equals("_iap") || strN.equals("ecommerce_purchase")) {
                            ci8 ci8VarA2 = ei8.A();
                            ci8VarA2.g("_ct");
                            if (z2) {
                                str2 = "returning";
                            } else {
                                String strO = ((qi8) gj1Var.y).o();
                                if (fp8Var.P(strO, str9) && fp8Var.P(strO, "_iap") && fp8Var.P(strO, "ecommerce_purchase")) {
                                    str2 = "new";
                                } else {
                                    str2 = "returning";
                                }
                            }
                            ci8VarA2.h(str2);
                            yh8Var3.k((ei8) ci8VarA2.d());
                            z2 = true;
                        }
                        if (yh8Var3.n().equals(to.I(str8, sn2.f, sn2.d))) {
                            yh8Var3.b();
                            ((zh8) ((xl8) yh8Var3).y).E(str8);
                            fp8Var.q().n1().b("Renaming ad_impression to _ai");
                            if (Log.isLoggable(fp8Var.q().q1(), 5)) {
                                for (int i16 = 0; i16 < yh8Var3.h(); i16++) {
                                    if ("ad_platform".equals(yh8Var3.j(i16).p()) && !yh8Var3.j(i16).r().isEmpty() && "admob".equalsIgnoreCase(yh8Var3.j(i16).r())) {
                                        fp8Var.q().I.b("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                }
                            }
                        }
                        boolean zW1 = fp8Var.c0().w1(((qi8) gj1Var.y).o(), yh8Var3.n());
                        if (!zW1) {
                            fp8Var.i0();
                            String strN2 = yh8Var3.n();
                            lq7.i(strN2);
                            if (strN2.hashCode() != 95027 || !strN2.equals("_ui")) {
                                str4 = str8;
                                str3 = str9;
                                oi8Var = oi8Var3;
                                zW1 = false;
                            }
                            if (zW1) {
                                arrayList2 = new ArrayList(yh8Var3.g());
                                i9 = -1;
                                i10 = -1;
                                for (i8 = 0; i8 < arrayList2.size(); i8++) {
                                    if ("value".equals(((ei8) arrayList2.get(i8)).p())) {
                                        i9 = i8;
                                    } else if ("currency".equals(((ei8) arrayList2.get(i8)).p())) {
                                        i10 = i8;
                                    }
                                }
                                if (i9 != -1) {
                                    if (!((ei8) arrayList2.get(i9)).s() || ((ei8) arrayList2.get(i9)).w()) {
                                        if (i10 == -1) {
                                            strR = ((ei8) arrayList2.get(i10)).r();
                                            if (strR.length() == 3) {
                                                iCharCount = 0;
                                                while (iCharCount < strR.length()) {
                                                    iCodePointAt = strR.codePointAt(iCharCount);
                                                    if (Character.isLetter(iCodePointAt)) {
                                                        iCharCount += Character.charCount(iCodePointAt);
                                                    }
                                                }
                                            }
                                        }
                                        fp8Var.q().I.b("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                        yh8Var3.m(i9);
                                        B(yh8Var3, "_c");
                                        A(yh8Var3, 19, "currency");
                                        break;
                                    }
                                    fp8Var.q().I.b("Value must be specified with a numeric type.");
                                    yh8Var3.m(i9);
                                    B(yh8Var3, "_c");
                                    A(yh8Var3, 18, "value");
                                }
                            }
                            if ("_e".equals(yh8Var3.n())) {
                                fp8Var.i0();
                                if (dh8.o1("_fr", (zh8) yh8Var3.d()) == null) {
                                    oi8Var3 = oi8Var;
                                    i3 = i11;
                                    i11 = i3;
                                } else if (yh8Var2 != null || Math.abs(yh8Var2.o() - yh8Var3.o()) > 1000) {
                                    oi8Var3 = oi8Var;
                                    yh8Var = yh8Var3;
                                    i11 = i;
                                } else {
                                    yh8 yh8Var4 = (yh8) yh8Var2.c();
                                    if (fp8Var.H(yh8Var3, yh8Var4)) {
                                        oi8Var3 = oi8Var;
                                        oi8Var3.X(i12, yh8Var4);
                                        yh8Var = null;
                                        yh8Var2 = null;
                                    } else {
                                        oi8Var3 = oi8Var;
                                        yh8Var = yh8Var3;
                                        i11 = i;
                                    }
                                }
                            } else {
                                oi8Var3 = oi8Var;
                                if ("_vs".equals(yh8Var3.n())) {
                                    fp8Var.i0();
                                    if (dh8.o1("_et", (zh8) yh8Var3.d()) == null) {
                                        i3 = i11;
                                        i11 = i3;
                                    } else if (yh8Var != null || Math.abs(yh8Var.o() - yh8Var3.o()) > 1000) {
                                        i11 = i11;
                                        yh8Var2 = yh8Var3;
                                        i12 = i;
                                    } else {
                                        yh8 yh8Var5 = (yh8) yh8Var.c();
                                        if (fp8Var.H(yh8Var5, yh8Var3)) {
                                            oi8Var3.X(i11, yh8Var5);
                                            yh8Var = null;
                                            yh8Var2 = null;
                                        } else {
                                            i11 = i11;
                                            yh8Var2 = yh8Var3;
                                            i12 = i;
                                        }
                                    }
                                } else {
                                    i3 = i11;
                                    if (fp8Var.b0().q1(null, xf8.j1) && (("_f".equals(yh8Var3.n()) || "_v".equals(yh8Var3.n())) && ("_f".equals(yh8Var3.n()) || "_v".equals(yh8Var3.n())))) {
                                        for (i4 = 0; i4 < yh8Var3.h(); i4++) {
                                            ei8VarJ = yh8Var3.j(i4);
                                            if ("_elt".equals(ei8VarJ.p())) {
                                                yh8Var3.q(ei8VarJ.t());
                                                yh8Var3.m(i4);
                                                break;
                                            }
                                        }
                                    }
                                    i11 = i3;
                                }
                            }
                            if (yh8Var3.h() != 0) {
                                fp8Var.i0();
                                bundleN1 = dh8.n1(yh8Var3.g());
                                i6 = 0;
                                while (i6 < yh8Var3.h()) {
                                    ei8VarJ2 = yh8Var3.j(i6);
                                    str6 = str11;
                                    if (ei8VarJ2.p().equals(str6) || ei8VarJ2.y().isEmpty()) {
                                        i7 = i6;
                                        if (!ei8VarJ2.p().equals(str6)) {
                                            fp8Var.t(yh8Var3.n(), (ci8) ei8VarJ2.h(), bundleN1, ((qi8) gj1Var.y).o());
                                        }
                                    } else {
                                        String strO2 = ((qi8) gj1Var.y).o();
                                        List listY = ei8VarJ2.y();
                                        Bundle[] bundleArr = new Bundle[listY.size()];
                                        int i17 = 0;
                                        while (i17 < listY.size()) {
                                            ei8 ei8Var = (ei8) listY.get(i17);
                                            fp8Var.i0();
                                            Bundle bundleN2 = dh8.n1(ei8Var.y());
                                            Iterator it2 = ei8Var.y().iterator();
                                            while (it2.hasNext()) {
                                                fp8Var.t(yh8Var3.n(), (ci8) ((ei8) it2.next()).h(), bundleN2, strO2);
                                                i6 = i6;
                                                listY = listY;
                                            }
                                            bundleArr[i17] = bundleN2;
                                            i17++;
                                            i6 = i6;
                                            listY = listY;
                                        }
                                        i7 = i6;
                                        bundleN1.putParcelableArray(str6, bundleArr);
                                    }
                                    i6 = i7 + 1;
                                    str11 = str6;
                                }
                                str5 = str11;
                                yh8Var3.b();
                                ((zh8) ((xl8) yh8Var3).y).C();
                                dh8VarI0 = fp8Var.i0();
                                arrayList = new ArrayList();
                                for (String str12 : bundleN1.keySet()) {
                                    ci8VarA = ei8.A();
                                    ci8VarA.g(str12);
                                    obj = bundleN1.get(str12);
                                    if (obj != null) {
                                        dh8VarI0.G1(ci8VarA, obj);
                                        arrayList.add((ei8) ci8VarA.d());
                                    }
                                }
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    yh8Var3.k((ei8) it.next());
                                }
                            } else {
                                str5 = str11;
                            }
                            i5 = i15;
                            ((ArrayList) gj1Var.A).set(i5, (zh8) yh8Var3.d());
                            oi8Var3.Y(yh8Var3);
                            i14 = i + 1;
                        }
                        str4 = str8;
                        int i18 = 0;
                        boolean z4 = false;
                        boolean z5 = false;
                        while (true) {
                            str3 = str9;
                            if (i18 >= yh8Var3.h()) {
                                break;
                            }
                            if ("_c".equals(yh8Var3.j(i18).p())) {
                                ci8 ci8Var = (ci8) yh8Var3.j(i18).h();
                                oi8Var2 = oi8Var3;
                                ci8Var.j(1L);
                                ei8 ei8Var2 = (ei8) ci8Var.d();
                                yh8Var3.b();
                                ((zh8) ((xl8) yh8Var3).y).z(i18, ei8Var2);
                                z4 = true;
                            } else {
                                oi8Var2 = oi8Var3;
                                if ("_r".equals(yh8Var3.j(i18).p())) {
                                    ci8 ci8Var2 = (ci8) yh8Var3.j(i18).h();
                                    ci8Var2.j(1L);
                                    ei8 ei8Var3 = (ei8) ci8Var2.d();
                                    yh8Var3.b();
                                    ((zh8) ((xl8) yh8Var3).y).z(i18, ei8Var3);
                                    z5 = true;
                                    z4 = z4;
                                }
                            }
                            i18++;
                            str9 = str3;
                            oi8Var3 = oi8Var2;
                        }
                        oi8Var = oi8Var3;
                        if (!z4 && zW1) {
                            fp8Var.q().n1().c(ni8Var.h().a(yh8Var3.n()), "Marking event as conversion");
                            ci8 ci8VarA3 = ei8.A();
                            ci8VarA3.g("_c");
                            ci8VarA3.j(1L);
                            yh8Var3.l(ci8VarA3);
                        }
                        if (!z5) {
                            fp8Var.q().n1().c(ni8Var.h().a(yh8Var3.n()), "Marking event as real-time");
                            ci8 ci8VarA4 = ei8.A();
                            ci8VarA4.g("_r");
                            ci8VarA4.j(1L);
                            yh8Var3.l(ci8VarA4);
                        }
                        if (fp8Var.e0().k2(fp8Var.b(), ((qi8) gj1Var.y).o(), false, true, false, false).e > fp8Var.b0().o1(((qi8) gj1Var.y).o(), xf8.p)) {
                            B(yh8Var3, "_r");
                        } else {
                            z3 = true;
                        }
                        if (qp8.e2(yh8Var3.n()) && zW1 && fp8Var.e0().k2(fp8Var.b(), ((qi8) gj1Var.y).o(), true, false, false, false).c > fp8Var.b0().o1(((qi8) gj1Var.y).o(), xf8.o)) {
                            fp8Var.q().l1().c(yg8.o1(((qi8) gj1Var.y).o()), "Too many conversions. Not logging as conversion. appId");
                            boolean z6 = false;
                            ci8 ci8Var3 = null;
                            int i19 = -1;
                            for (int i20 = 0; i20 < yh8Var3.h(); i20++) {
                                ei8 ei8VarJ3 = yh8Var3.j(i20);
                                if ("_c".equals(ei8VarJ3.p())) {
                                    ci8Var3 = (ci8) ei8VarJ3.h();
                                    i19 = i20;
                                } else if ("_err".equals(ei8VarJ3.p())) {
                                    z6 = true;
                                }
                            }
                            if (z6) {
                                if (ci8Var3 != null) {
                                    yh8Var3.m(i19);
                                } else {
                                    ci8Var3 = null;
                                    if (ci8Var3 != null) {
                                        ci8 ci8Var4 = (ci8) ci8Var3.c();
                                        ci8Var4.g("_err");
                                        ci8Var4.j(10L);
                                        ei8 ei8Var4 = (ei8) ci8Var4.d();
                                        yh8Var3.b();
                                        ((zh8) ((xl8) yh8Var3).y).z(i19, ei8Var4);
                                    } else {
                                        fp8Var.q().k1().c(yg8.o1(((qi8) gj1Var.y).o()), "Did not find conversion parameter. appId");
                                    }
                                }
                            } else if (ci8Var3 != null) {
                                ci8 ci8Var5 = (ci8) ci8Var3.c();
                                ci8Var5.g("_err");
                                ci8Var5.j(10L);
                                ei8 ei8Var5 = (ei8) ci8Var5.d();
                                yh8Var3.b();
                                ((zh8) ((xl8) yh8Var3).y).z(i19, ei8Var5);
                            } else {
                                fp8Var.q().k1().c(yg8.o1(((qi8) gj1Var.y).o()), "Did not find conversion parameter. appId");
                            }
                        }
                        if (zW1) {
                            arrayList2 = new ArrayList(yh8Var3.g());
                            i9 = -1;
                            i10 = -1;
                            while (i8 < arrayList2.size()) {
                                if ("value".equals(((ei8) arrayList2.get(i8)).p())) {
                                    i9 = i8;
                                } else if ("currency".equals(((ei8) arrayList2.get(i8)).p())) {
                                    i10 = i8;
                                }
                            }
                            if (i9 != -1) {
                                if (((ei8) arrayList2.get(i9)).s()) {
                                }
                                if (i10 == -1) {
                                    strR = ((ei8) arrayList2.get(i10)).r();
                                    if (strR.length() == 3) {
                                        iCharCount = 0;
                                        while (iCharCount < strR.length()) {
                                            iCodePointAt = strR.codePointAt(iCharCount);
                                            if (Character.isLetter(iCodePointAt)) {
                                                iCharCount += Character.charCount(iCodePointAt);
                                            }
                                        }
                                    }
                                }
                                fp8Var.q().I.b("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                yh8Var3.m(i9);
                                B(yh8Var3, "_c");
                                A(yh8Var3, 19, "currency");
                                break;
                            }
                        }
                        if ("_e".equals(yh8Var3.n())) {
                            fp8Var.i0();
                            if (dh8.o1("_fr", (zh8) yh8Var3.d()) == null) {
                                oi8Var3 = oi8Var;
                                i3 = i11;
                                i11 = i3;
                            } else if (yh8Var2 != null) {
                                oi8Var3 = oi8Var;
                                yh8Var = yh8Var3;
                                i11 = i;
                            } else {
                                oi8Var3 = oi8Var;
                                yh8Var = yh8Var3;
                                i11 = i;
                            }
                        } else {
                            oi8Var3 = oi8Var;
                            if ("_vs".equals(yh8Var3.n())) {
                                fp8Var.i0();
                                if (dh8.o1("_et", (zh8) yh8Var3.d()) == null) {
                                    i3 = i11;
                                    i11 = i3;
                                } else if (yh8Var != null) {
                                    i11 = i11;
                                    yh8Var2 = yh8Var3;
                                    i12 = i;
                                } else {
                                    i11 = i11;
                                    yh8Var2 = yh8Var3;
                                    i12 = i;
                                }
                            } else {
                                i3 = i11;
                                if (fp8Var.b0().q1(null, xf8.j1)) {
                                    while (i4 < yh8Var3.h()) {
                                        ei8VarJ = yh8Var3.j(i4);
                                        if ("_elt".equals(ei8VarJ.p())) {
                                            yh8Var3.q(ei8VarJ.t());
                                            yh8Var3.m(i4);
                                            break;
                                        }
                                    }
                                }
                                i11 = i3;
                            }
                        }
                        if (yh8Var3.h() != 0) {
                            fp8Var.i0();
                            bundleN1 = dh8.n1(yh8Var3.g());
                            i6 = 0;
                            while (i6 < yh8Var3.h()) {
                                ei8VarJ2 = yh8Var3.j(i6);
                                str6 = str11;
                                if (ei8VarJ2.p().equals(str6)) {
                                    i7 = i6;
                                    if (!ei8VarJ2.p().equals(str6)) {
                                        fp8Var.t(yh8Var3.n(), (ci8) ei8VarJ2.h(), bundleN1, ((qi8) gj1Var.y).o());
                                    }
                                } else {
                                    i7 = i6;
                                    if (!ei8VarJ2.p().equals(str6)) {
                                        fp8Var.t(yh8Var3.n(), (ci8) ei8VarJ2.h(), bundleN1, ((qi8) gj1Var.y).o());
                                    }
                                }
                                i6 = i7 + 1;
                                str11 = str6;
                            }
                            str5 = str11;
                            yh8Var3.b();
                            ((zh8) ((xl8) yh8Var3).y).C();
                            dh8VarI0 = fp8Var.i0();
                            arrayList = new ArrayList();
                            while (r5.hasNext()) {
                                ci8VarA = ei8.A();
                                ci8VarA.g(str12);
                                obj = bundleN1.get(str12);
                                if (obj != null) {
                                    dh8VarI0.G1(ci8VarA, obj);
                                    arrayList.add((ei8) ci8VarA.d());
                                }
                            }
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                yh8Var3.k((ei8) it.next());
                            }
                        } else {
                            str5 = str11;
                        }
                        i5 = i15;
                        ((ArrayList) gj1Var.A).set(i5, (zh8) yh8Var3.d());
                        oi8Var3.Y(yh8Var3);
                        i14 = i + 1;
                    }
                    i13 = i5 + 1;
                    str10 = str5;
                    l4 = l;
                    str7 = str7;
                    str8 = str4;
                    str9 = str3;
                }
                long j6 = 0;
                long jLongValue = 0;
                int i21 = i;
                int i22 = 0;
                while (i22 < i21) {
                    zh8 zh8VarS1 = ((qi8) ((xl8) oi8Var3).y).S1(i22);
                    if ("_e".equals(zh8VarS1.r())) {
                        fp8Var.i0();
                        if (dh8.o1("_fr", zh8VarS1) != null) {
                            oi8Var3.Z(i22);
                            i21--;
                            i22--;
                        } else {
                            fp8Var.i0();
                            ei8VarO1 = dh8.o1("_et", zh8VarS1);
                            if (ei8VarO1 == null) {
                                if (ei8VarO1.s()) {
                                    lValueOf = Long.valueOf(ei8VarO1.t());
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf == null && lValueOf.longValue() > 0) {
                                    jLongValue += lValueOf.longValue();
                                }
                            }
                        }
                    } else {
                        fp8Var.i0();
                        ei8VarO1 = dh8.o1("_et", zh8VarS1);
                        if (ei8VarO1 == null) {
                            if (ei8VarO1.s()) {
                                lValueOf = Long.valueOf(ei8VarO1.t());
                            } else {
                                lValueOf = null;
                            }
                            if (lValueOf == null) {
                            }
                        }
                    }
                    i22++;
                }
                fp8Var.G(oi8Var3, jLongValue, false);
                Iterator it3 = oi8Var3.V().iterator();
                while (it3.hasNext()) {
                    if ("_s".equals(((zh8) it3.next()).r())) {
                        fp8Var.e0().Y1(oi8Var3.o(), "_se");
                        break;
                    }
                }
                if (dh8.U1("_sid", oi8Var3) >= 0) {
                    fp8Var.G(oi8Var3, jLongValue, true);
                } else {
                    int iU1 = dh8.U1("_se", oi8Var3);
                    if (iU1 >= 0) {
                        oi8Var3.b();
                        ((qi8) ((xl8) oi8Var3).y).d0(iU1);
                        fp8Var.q().k1().c(yg8.o1(((qi8) gj1Var.y).o()), "Session engagement user property is in the bundle without session ID. appId");
                    }
                }
                String strO3 = ((qi8) gj1Var.y).o();
                fp8Var.z().f1();
                fp8Var.k0();
                fh8 fh8VarI2 = fp8Var.e0().i2(strO3);
                if (fh8VarI2 == null) {
                    fp8Var.q().k1().c(yg8.o1(strO3), "Cannot fix consent fields without appInfo. appId");
                } else {
                    fp8Var.h(fh8VarI2, oi8Var3);
                }
                String strO4 = ((qi8) gj1Var.y).o();
                fp8Var.z().f1();
                fp8Var.k0();
                fh8 fh8VarI3 = fp8Var.e0().i2(strO4);
                if (fh8VarI3 == null) {
                    fp8Var.q().l1().c(yg8.o1(strO4), "Cannot populate ad_campaign_info without appInfo. appId");
                } else {
                    fp8Var.i(fh8VarI3, oi8Var3);
                }
                oi8Var3.b();
                ((qi8) ((xl8) oi8Var3).y).g0(Long.MAX_VALUE);
                oi8Var3.b();
                ((qi8) ((xl8) oi8Var3).y).h0(Long.MIN_VALUE);
                for (int i23 = 0; i23 < oi8Var3.W(); i23++) {
                    zh8 zh8VarS2 = ((qi8) ((xl8) oi8Var3).y).S1(i23);
                    if (zh8VarS2.t() < ((qi8) ((xl8) oi8Var3).y).Z1()) {
                        long jT = zh8VarS2.t();
                        oi8Var3.b();
                        ((qi8) ((xl8) oi8Var3).y).g0(jT);
                    }
                    if (zh8VarS2.t() > ((qi8) ((xl8) oi8Var3).y).b2()) {
                        long jT2 = zh8VarS2.t();
                        oi8Var3.b();
                        ((qi8) ((xl8) oi8Var3).y).h0(jT2);
                    }
                }
                oi8Var3.N();
                uj8 uj8Var = uj8.c;
                uj8 uj8VarJ = fp8Var.a(((qi8) gj1Var.y).o()).j(uj8.c(100, ((qi8) gj1Var.y).t0()));
                uj8 uj8VarL1 = fp8Var.e0().L1(((qi8) gj1Var.y).o());
                fp8Var.e0().K1(((qi8) gj1Var.y).o(), uj8VarJ);
                sj8 sj8Var = sj8.z;
                if (!uj8VarJ.i(sj8Var) && uj8VarL1.i(sj8Var)) {
                    fp8Var.e0().W1(((qi8) gj1Var.y).o());
                } else if (uj8VarJ.i(sj8Var) && !uj8VarL1.i(sj8Var)) {
                    fp8Var.e0().X1(((qi8) gj1Var.y).o());
                }
                sj8 sj8Var2 = sj8.y;
                if (!uj8VarJ.i(sj8Var2)) {
                    oi8Var3.b();
                    ((qi8) ((xl8) oi8Var3).y).y1();
                    oi8Var3.b();
                    ((qi8) ((xl8) oi8Var3).y).A1();
                    oi8Var3.b();
                    ((qi8) ((xl8) oi8Var3).y).R0();
                }
                if (!uj8VarJ.i(sj8Var)) {
                    oi8Var3.b();
                    ((qi8) ((xl8) oi8Var3).y).C1();
                    oi8Var3.b();
                    ((qi8) ((xl8) oi8Var3).y).Y0();
                }
                mq8.a();
                if (fp8Var.b0().q1(((qi8) gj1Var.y).o(), xf8.P0)) {
                    fp8Var.j0();
                    if (qp8.C1(((qi8) gj1Var.y).o()) && fp8Var.a(((qi8) gj1Var.y).o()).i(sj8Var2) && ((qi8) gj1Var.y).y0()) {
                        fp8Var.s(oi8Var3, gj1Var);
                    }
                }
                oi8Var3.b();
                ((qi8) ((xl8) oi8Var3).y).K1();
                oi8Var3.K(fp8Var.g0().k1(oi8Var3.o(), oi8Var3.V(), Collections.unmodifiableList(((qi8) ((xl8) oi8Var3).y).T1()), Long.valueOf(((qi8) ((xl8) oi8Var3).y).Z1()), Long.valueOf(((qi8) ((xl8) oi8Var3).y).b2()), !uj8VarJ.i(sj8Var)));
                if (fp8Var.b0().i1(((qi8) gj1Var.y).o())) {
                    HashMap map2 = new HashMap();
                    ArrayList arrayList4 = new ArrayList();
                    SecureRandom secureRandomD2 = fp8Var.j0().d2();
                    int i24 = 0;
                    while (i24 < oi8Var3.W()) {
                        yh8 yh8Var6 = (yh8) ((qi8) ((xl8) oi8Var3).y).S1(i24).h();
                        if (yh8Var6.n().equals("_ep")) {
                            fp8Var.i0();
                            String str13 = (String) dh8.p1("_en", (zh8) yh8Var6.d());
                            rc8 rc8VarE1 = (rc8) map2.get(str13);
                            if (rc8VarE1 == null) {
                                ec8 ec8VarE0 = fp8Var.e0();
                                String strO5 = ((qi8) gj1Var.y).o();
                                lq7.l(str13);
                                rc8VarE1 = ec8VarE0.E1("events", strO5, str13);
                                if (rc8VarE1 != null) {
                                    map2.put(str13, rc8VarE1);
                                }
                            }
                            if (rc8VarE1 == null || rc8VarE1.i != null) {
                                l2 = l;
                            } else {
                                Long l5 = rc8VarE1.j;
                                if (l5 != null && l5.longValue() > 1) {
                                    fp8Var.i0();
                                    dh8.m1(yh8Var6, "_sr", l5);
                                }
                                Boolean bool = rc8VarE1.k;
                                if (bool == null || !bool.booleanValue()) {
                                    l2 = l;
                                } else {
                                    fp8Var.i0();
                                    l2 = l;
                                    dh8.m1(yh8Var6, "_efs", l2);
                                }
                                arrayList4.add((zh8) yh8Var6.d());
                            }
                            oi8Var3.X(i24, yh8Var6);
                            j3 = j6;
                        } else {
                            l2 = l;
                            ai8 ai8VarC0 = fp8Var.c0();
                            j3 = j6;
                            String strO6 = ((qi8) gj1Var.y).o();
                            String strS = ai8VarC0.S(strO6, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(strS)) {
                                j4 = j3;
                            } else {
                                try {
                                    j4 = Long.parseLong(strS);
                                } catch (NumberFormatException e) {
                                    ((ni8) ((ko8) ai8VarC0).y).q().l1().d(yg8.o1(strO6), e, "Unable to parse timezone offset. appId");
                                    j4 = j3;
                                }
                            }
                            fp8Var.j0();
                            long j7 = j4 * 60000;
                            long jO = (yh8Var6.o() + j7) / 86400000;
                            zh8 zh8Var = (zh8) yh8Var6.d();
                            if (TextUtils.isEmpty("_dbg")) {
                                j5 = j7;
                                iX1 = c0().x1(((qi8) gj1Var.y).o(), yh8Var6.n());
                            } else {
                                Iterator it4 = zh8Var.o().iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        ei8 ei8Var6 = (ei8) it4.next();
                                        j5 = j7;
                                        if (!"_dbg".equals(ei8Var6.p())) {
                                            j7 = j5;
                                        } else if (l2.equals(Long.valueOf(ei8Var6.t()))) {
                                            iX1 = 1;
                                        } else {
                                            iX1 = c0().x1(((qi8) gj1Var.y).o(), yh8Var6.n());
                                        }
                                    } else {
                                        j5 = j7;
                                        iX1 = c0().x1(((qi8) gj1Var.y).o(), yh8Var6.n());
                                    }
                                }
                            }
                            if (iX1 <= 0) {
                                q().l1().d(yh8Var6.n(), Integer.valueOf(iX1), "Sample rate must be positive. event, rate");
                                arrayList4.add((zh8) yh8Var6.d());
                                oi8Var3.X(i24, yh8Var6);
                            } else {
                                rc8 rc8VarB = (rc8) map2.get(yh8Var6.n());
                                if (rc8VarB == null && (rc8VarB = e0().E1("events", ((qi8) gj1Var.y).o(), yh8Var6.n())) == null) {
                                    q().l1().d(((qi8) gj1Var.y).o(), yh8Var6.n(), "Event being bundled has no eventAggregate. appId, eventName");
                                    rc8VarB = new rc8(((qi8) gj1Var.y).o(), yh8Var6.n(), 1L, 1L, 1L, yh8Var6.o(), 0L, null, null, null, null);
                                }
                                i0();
                                Long l6 = (Long) dh8.p1("_eid", (zh8) yh8Var6.d());
                                boolean z7 = l6 != null;
                                if (iX1 == 1) {
                                    arrayList4.add((zh8) yh8Var6.d());
                                    if (z7 && (rc8VarB.i != null || rc8VarB.j != null || rc8VarB.k != null)) {
                                        map2.put(yh8Var6.n(), rc8VarB.b(null, null, null));
                                    }
                                    oi8Var3.X(i24, yh8Var6);
                                } else {
                                    if (secureRandomD2.nextInt(iX1) == 0) {
                                        i0();
                                        HashMap map3 = map2;
                                        Long lValueOf2 = Long.valueOf(iX1);
                                        dh8.m1(yh8Var6, "_sr", lValueOf2);
                                        arrayList4.add((zh8) yh8Var6.d());
                                        if (z7) {
                                            rc8VarB = rc8VarB.b(null, lValueOf2, null);
                                        }
                                        map = map3;
                                        map.put(yh8Var6.n(), new rc8(rc8VarB.a, rc8VarB.b, rc8VarB.c, rc8VarB.d, rc8VarB.e, rc8VarB.f, yh8Var6.o(), Long.valueOf(jO), rc8VarB.i, rc8VarB.j, rc8VarB.k));
                                        l3 = l2;
                                    } else {
                                        map = map2;
                                        Long l7 = rc8VarB.h;
                                        if (l7 != null) {
                                            jP = l7.longValue();
                                        } else {
                                            j0();
                                            jP = (j5 + yh8Var6.p()) / 86400000;
                                        }
                                        if (jP != jO) {
                                            i0();
                                            dh8.m1(yh8Var6, "_efs", l2);
                                            i0();
                                            l3 = l2;
                                            Long lValueOf3 = Long.valueOf(iX1);
                                            dh8.m1(yh8Var6, "_sr", lValueOf3);
                                            arrayList4.add((zh8) yh8Var6.d());
                                            if (z7) {
                                                rc8VarB = rc8VarB.b(null, lValueOf3, Boolean.TRUE);
                                            }
                                            map.put(yh8Var6.n(), new rc8(rc8VarB.a, rc8VarB.b, rc8VarB.c, rc8VarB.d, rc8VarB.e, rc8VarB.f, yh8Var6.o(), Long.valueOf(jO), rc8VarB.i, rc8VarB.j, rc8VarB.k));
                                        } else {
                                            l3 = l2;
                                            if (z7) {
                                                map.put(yh8Var6.n(), rc8VarB.b(l6, null, null));
                                            }
                                        }
                                    }
                                    oi8Var3.X(i24, yh8Var6);
                                }
                            }
                            i24++;
                            fp8Var = this;
                            l = l3;
                            map2 = map;
                            j6 = j3;
                        }
                        map = map2;
                        l3 = l2;
                        i24++;
                        fp8Var = this;
                        l = l3;
                        map2 = map;
                        j6 = j3;
                    }
                    j2 = j6;
                    HashMap map4 = map2;
                    if (arrayList4.size() < oi8Var3.W()) {
                        oi8Var3.b();
                        ((qi8) ((xl8) oi8Var3).y).Z();
                        oi8Var3.b();
                        ((qi8) ((xl8) oi8Var3).y).Y(arrayList4);
                    }
                    Iterator it5 = map4.entrySet().iterator();
                    while (it5.hasNext()) {
                        e0().F1("events", (rc8) ((Map.Entry) it5.next()).getValue());
                    }
                } else {
                    j2 = 0;
                }
                String strO7 = ((qi8) gj1Var.y).o();
                fh8 fh8VarI4 = e0().i2(strO7);
                if (fh8VarI4 == null) {
                    q().k1().c(yg8.o1(((qi8) gj1Var.y).o()), "Bundling raw events w/o app info. appId");
                    i2 = 0;
                } else if (oi8Var3.W() > 0) {
                    ii8 ii8Var = fh8VarI4.a.D;
                    ni8.g(ii8Var);
                    ii8Var.f1();
                    long j8 = fh8VarI4.i;
                    if (j8 != j2) {
                        oi8Var3.g(j8);
                    } else {
                        oi8Var3.h();
                    }
                    ii8 ii8Var2 = fh8VarI4.a.D;
                    ni8.g(ii8Var2);
                    ii8Var2.f1();
                    long j9 = fh8VarI4.h;
                    if (j9 != j2) {
                        j8 = j9;
                    }
                    if (j8 != j2) {
                        oi8Var3.c0(j8);
                    } else {
                        oi8Var3.d0();
                    }
                    fh8VarI4.h(oi8Var3.W());
                    ii8 ii8Var3 = fh8VarI4.a.D;
                    ni8.g(ii8Var3);
                    ii8Var3.f1();
                    int i25 = (int) fh8VarI4.F;
                    oi8Var3.b();
                    ((qi8) ((xl8) oi8Var3).y).i1(i25);
                    ii8 ii8Var4 = fh8VarI4.a.D;
                    ni8.g(ii8Var4);
                    ii8Var4.f1();
                    oi8Var3.x((int) fh8VarI4.g);
                    fh8VarI4.L(((qi8) ((xl8) oi8Var3).y).Z1());
                    fh8VarI4.M(((qi8) ((xl8) oi8Var3).y).b2());
                    String strU = fh8VarI4.u();
                    if (strU != null) {
                        oi8Var3.F(strU);
                    } else {
                        oi8Var3.H();
                    }
                    i2 = 0;
                    e0().j2(fh8VarI4, false);
                } else {
                    i2 = 0;
                }
                if (oi8Var3.W() > 0) {
                    ni8Var.getClass();
                    pg8 pg8VarS1 = c0().s1(((qi8) gj1Var.y).o());
                    if (pg8VarS1 != null && pg8VarS1.o()) {
                        long jP2 = pg8VarS1.p();
                        oi8Var3.b();
                        ((qi8) ((xl8) oi8Var3).y).P0(jP2);
                    } else if (((qi8) gj1Var.y).D().isEmpty()) {
                        oi8Var3.b();
                        ((qi8) ((xl8) oi8Var3).y).P0(-1L);
                    } else {
                        q().l1().c(yg8.o1(((qi8) gj1Var.y).o()), "Did not find measurement config or missing version info. appId");
                    }
                    e0().n2((qi8) oi8Var3.d(), z3);
                }
                ec8 ec8VarE1 = e0();
                ArrayList arrayList5 = (ArrayList) gj1Var.z;
                lq7.l(arrayList5);
                ec8VarE1.f1();
                ec8VarE1.h1();
                StringBuilder sb = new StringBuilder("rowid in (");
                for (int i26 = i2; i26 < arrayList5.size(); i26++) {
                    if (i26 != 0) {
                        sb.append(",");
                    }
                    sb.append(((Long) arrayList5.get(i26)).longValue());
                }
                sb.append(")");
                int iDelete = ec8VarE1.V1().delete("raw_events", sb.toString(), null);
                if (iDelete != arrayList5.size()) {
                    ((ni8) ((ko8) ec8VarE1).y).q().k1().d(Integer.valueOf(iDelete), Integer.valueOf(arrayList5.size()), "Deleted fewer rows from raw events table than expected");
                }
                ec8 ec8VarE2 = e0();
                try {
                    ec8VarE2.V1().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strO7, strO7});
                } catch (SQLiteException e2) {
                    ((ni8) ((ko8) ec8VarE2).y).q().k1().d(yg8.o1(strO7), e2, "Failed to remove unused event metadata. appId");
                }
                e0().T1();
                z = true;
            }
            e0().U1();
            return z;
        } catch (Throwable th) {
            e0().U1();
            throw th;
        }
    }

    public final void G(oi8 oi8Var, long j, boolean z) {
        mp8 mp8Var;
        Object obj;
        String str = true != z ? "_lte" : "_se";
        ec8 ec8Var = this.z;
        R(ec8Var);
        mp8 mp8VarA2 = ec8Var.a2(oi8Var.o(), str);
        if (mp8VarA2 == null || (obj = mp8VarA2.e) == null) {
            String strO = oi8Var.o();
            h0().getClass();
            mp8Var = new mp8(strO, "auto", str, System.currentTimeMillis(), Long.valueOf(j));
        } else {
            String strO2 = oi8Var.o();
            h0().getClass();
            mp8Var = new mp8(strO2, "auto", str, System.currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j));
        }
        aj8 aj8VarZ = bj8.z();
        aj8VarZ.b();
        ((bj8) ((xl8) aj8VarZ).y).B(str);
        h0().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        aj8VarZ.b();
        ((bj8) ((xl8) aj8VarZ).y).A(jCurrentTimeMillis);
        Object obj2 = mp8Var.e;
        long jLongValue = ((Long) obj2).longValue();
        aj8VarZ.b();
        ((bj8) ((xl8) aj8VarZ).y).E(jLongValue);
        bj8 bj8Var = (bj8) aj8VarZ.d();
        int iU1 = dh8.U1(str, oi8Var);
        if (iU1 >= 0) {
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).b0(iU1, bj8Var);
        } else {
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).c0(bj8Var);
        }
        if (j > 0) {
            ec8 ec8Var2 = this.z;
            R(ec8Var2);
            ec8Var2.Z1(mp8Var);
            q().L.d(true != z ? "lifetime" : "session-scoped", obj2, "Updated engagement user property. scope, value");
        }
    }

    public final boolean H(yh8 yh8Var, yh8 yh8Var2) {
        lq7.g("_e".equals(yh8Var.n()));
        i0();
        ei8 ei8VarO1 = dh8.o1("_sc", (zh8) yh8Var.d());
        String strR = ei8VarO1 == null ? null : ei8VarO1.r();
        i0();
        ei8 ei8VarO2 = dh8.o1("_pc", (zh8) yh8Var2.d());
        String strR2 = ei8VarO2 != null ? ei8VarO2.r() : null;
        if (strR2 == null || !strR2.equals(strR)) {
            return false;
        }
        lq7.g("_e".equals(yh8Var.n()));
        i0();
        ei8 ei8VarO3 = dh8.o1("_et", (zh8) yh8Var.d());
        if (ei8VarO3 == null || !ei8VarO3.s() || ei8VarO3.t() <= 0) {
            return true;
        }
        long jT = ei8VarO3.t();
        i0();
        ei8 ei8VarO4 = dh8.o1("_et", (zh8) yh8Var2.d());
        if (ei8VarO4 != null && ei8VarO4.t() > 0) {
            jT += ei8VarO4.t();
        }
        i0();
        dh8.m1(yh8Var2, "_et", Long.valueOf(jT));
        i0();
        dh8.m1(yh8Var, "_fr", 1L);
        return true;
    }

    public final boolean I() {
        z().f1();
        k0();
        ec8 ec8Var = this.z;
        R(ec8Var);
        if (ec8Var.Q1("select count(1) > 0 from raw_events", null) != 0) {
            return true;
        }
        ec8 ec8Var2 = this.z;
        R(ec8Var2);
        return !TextUtils.isEmpty(ec8Var2.o1());
    }

    /* JADX WARN: Code duplicated, block: B:109:0x035e */
    /* JADX WARN: Code duplicated, block: B:112:0x037e */
    /* JADX WARN: Code duplicated, block: B:16:0x008f */
    /* JADX WARN: Code duplicated, block: B:58:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:60:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:62:0x01df */
    /* JADX WARN: Code duplicated, block: B:64:0x0205 */
    /* JADX WARN: Code duplicated, block: B:67:0x0223 */
    /* JADX WARN: Code duplicated, block: B:70:0x0270 */
    /* JADX WARN: Code duplicated, block: B:73:0x0280 */
    /* JADX WARN: Code duplicated, block: B:95:0x032a */
    public final void K() {
        boolean z;
        long jMax;
        long jMax2;
        int i;
        dh8 dh8Var;
        ih8 ih8VarF0;
        fp8 fp8Var;
        long jD;
        long jMax3;
        long jCurrentTimeMillis;
        do8 do8Var;
        yg8 yg8Var;
        Context context;
        JobInfo jobInfoBuild;
        JobScheduler jobScheduler;
        Method method;
        int iIntValue;
        dh8 dh8Var2 = this.D;
        z().f1();
        k0();
        if (this.L > 0) {
            h0().getClass();
            long jAbs = 3600000 - Math.abs(SystemClock.elapsedRealtime() - this.L);
            if (jAbs > 0) {
                q().L.c(Long.valueOf(jAbs), "Upload has been suspended. Will update scheduling later in approximately ms");
                f0().a();
                do8 do8Var2 = this.B;
                R(do8Var2);
                do8Var2.k1();
                return;
            }
            this.L = 0L;
        }
        if (!this.I.c() || !I()) {
            q().L.b("Nothing to upload or uploading impossible");
            f0().a();
            do8 do8Var3 = this.B;
            R(do8Var3);
            do8Var3.k1();
            return;
        }
        h0().getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        b0();
        long jMax4 = Math.max(0L, ((Long) xf8.O.a(null)).longValue());
        ec8 ec8Var = this.z;
        R(ec8Var);
        if (ec8Var.Q1("select count(1) > 0 from raw_events where realtime = 1", null) != 0) {
            z = true;
        } else {
            ec8 ec8Var2 = this.z;
            R(ec8Var2);
            if (ec8Var2.Q1("select count(1) > 0 from queue where has_realtime = 1", null) != 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            String strK1 = b0().k1("debug.firebase.analytics.app");
            if (TextUtils.isEmpty(strK1) || ".none.".equals(strK1)) {
                b0();
                jMax = Math.max(0L, ((Long) xf8.I.a(null)).longValue());
            } else {
                b0();
                jMax = Math.max(0L, ((Long) xf8.J.a(null)).longValue());
            }
        } else {
            b0();
            jMax = Math.max(0L, ((Long) xf8.H.a(null)).longValue());
        }
        long jD2 = this.F.F.d();
        long jD3 = this.F.G.d();
        ec8 ec8Var3 = this.z;
        R(ec8Var3);
        long jR1 = ec8Var3.R1(0L, "select max(bundle_end_timestamp) from queue", null);
        ec8 ec8Var4 = this.z;
        R(ec8Var4);
        long jMax5 = Math.max(jR1, ec8Var4.R1(0L, "select max(timestamp) from raw_events", null));
        if (jMax5 != 0) {
            long jAbs2 = jCurrentTimeMillis2 - Math.abs(jMax5 - jCurrentTimeMillis2);
            long jAbs3 = jCurrentTimeMillis2 - Math.abs(jD2 - jCurrentTimeMillis2);
            long jAbs4 = jCurrentTimeMillis2 - Math.abs(jD3 - jCurrentTimeMillis2);
            long jMin = jMax4 + jAbs2;
            long jMax6 = Math.max(jAbs3, jAbs4);
            if (z && jMax6 > 0) {
                jMin = Math.min(jAbs2, jMax6) + jMax;
            }
            R(dh8Var2);
            jMax2 = !dh8Var2.Q1(jMax6, jMax) ? jMax6 + jMax : jMin;
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i2 = 0;
                while (true) {
                    b0();
                    i = 0;
                    if (i2 >= Math.min(20, Math.max(0, ((Integer) xf8.Q.a(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    b0();
                    jMax2 += Math.max(0L, ((Long) xf8.P.a(null)).longValue()) * (1 << i2);
                    if (jMax2 > jAbs4) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            if (jMax2 == 0) {
                q().L.b("Next upload time is 0");
                f0().a();
                do8 do8Var4 = this.B;
                R(do8Var4);
                do8Var4.k1();
                return;
            }
            dh8Var = this.y;
            R(dh8Var);
            if (dh8Var.A1()) {
                q().L.b("No network");
                ih8VarF0 = f0();
                fp8Var = ih8VarF0.a;
                fp8Var.k0();
                fp8Var.z().f1();
                if (!ih8VarF0.b) {
                    fp8Var.I.x.registerReceiver(ih8VarF0, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    dh8 dh8Var3 = fp8Var.y;
                    R(dh8Var3);
                    ih8VarF0.c = dh8Var3.A1();
                    fp8Var.q().L.c(Boolean.valueOf(ih8VarF0.c), "Registering connectivity change receiver. Network connected");
                    ih8VarF0.b = true;
                }
                do8 do8Var5 = this.B;
                R(do8Var5);
                do8Var5.k1();
                return;
            }
            jD = this.F.E.d();
            b0();
            jMax3 = Math.max(0L, ((Long) xf8.G.a(null)).longValue());
            R(dh8Var2);
            if (!dh8Var2.Q1(jD, jMax3)) {
                jMax2 = Math.max(jMax2, jD + jMax3);
            }
            f0().a();
            h0().getClass();
            jCurrentTimeMillis = jMax2 - System.currentTimeMillis();
            if (jCurrentTimeMillis <= 0) {
                b0();
                jCurrentTimeMillis = Math.max(0L, ((Long) xf8.K.a(null)).longValue());
                py6 py6Var = this.F.F;
                h0().getClass();
                py6Var.h(System.currentTimeMillis());
            }
            q().L.c(Long.valueOf(jCurrentTimeMillis), "Upload scheduled in approximately ms");
            do8Var = this.B;
            R(do8Var);
            do8Var.h1();
            ni8 ni8Var = (ni8) ((ko8) do8Var).y;
            ni8Var.getClass();
            yg8Var = ni8Var.C;
            context = ni8Var.x;
            if (!qp8.W1(context)) {
                ni8.g(yg8Var);
                yg8Var.K.b("Receiver not registered/enabled");
            }
            if (!qp8.z1(context)) {
                ni8.g(yg8Var);
                yg8Var.K.b("Service not registered/enabled");
            }
            do8Var.k1();
            ni8.g(yg8Var);
            yg8Var.L.c(Long.valueOf(jCurrentTimeMillis), "Scheduling upload, millis");
            ni8Var.H.getClass();
            SystemClock.elapsedRealtime();
            if (jCurrentTimeMillis < Math.max(0L, ((Long) xf8.L.a(null)).longValue()) && do8Var.l1().c == 0) {
                do8Var.l1().b(jCurrentTimeMillis);
            }
            ComponentName componentName = new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService");
            int iN1 = do8Var.n1();
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
            jobInfoBuild = new JobInfo.Builder(iN1, componentName).setMinimumLatency(jCurrentTimeMillis).setOverrideDeadline(jCurrentTimeMillis + jCurrentTimeMillis).setExtras(persistableBundle).build();
            Method method2 = od8.a;
            jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            jobScheduler.getClass();
            method = od8.a;
            if (method != null || context.checkSelfPermission("android.permission.UPDATE_DEVICE_STATS") != 0) {
                jobScheduler.schedule(jobInfoBuild);
            }
            Method method3 = od8.b;
            if (method3 != null) {
                try {
                    Integer num = (Integer) method3.invoke(UserHandle.class, null);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = i;
                    }
                } catch (IllegalAccessException | InvocationTargetException e) {
                    if (Log.isLoggable("JobSchedulerCompat", 6)) {
                        Log.e("JobSchedulerCompat", "myUserId invocation illegal", e);
                    }
                }
            } else {
                iIntValue = i;
            }
            try {
                return;
            } catch (IllegalAccessException | InvocationTargetException e2) {
                Log.e("UploadAlarm", "error calling scheduleAsPackage", e2);
                jobScheduler.schedule(jobInfoBuild);
                return;
            }
        }
        jMax2 = 0;
        i = 0;
        if (jMax2 == 0) {
            q().L.b("Next upload time is 0");
            f0().a();
            do8 do8Var6 = this.B;
            R(do8Var6);
            do8Var6.k1();
            return;
        }
        dh8Var = this.y;
        R(dh8Var);
        if (dh8Var.A1()) {
            q().L.b("No network");
            ih8VarF0 = f0();
            fp8Var = ih8VarF0.a;
            fp8Var.k0();
            fp8Var.z().f1();
            if (!ih8VarF0.b) {
                fp8Var.I.x.registerReceiver(ih8VarF0, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                dh8 dh8Var4 = fp8Var.y;
                R(dh8Var4);
                ih8VarF0.c = dh8Var4.A1();
                fp8Var.q().L.c(Boolean.valueOf(ih8VarF0.c), "Registering connectivity change receiver. Network connected");
                ih8VarF0.b = true;
            }
            do8 do8Var7 = this.B;
            R(do8Var7);
            do8Var7.k1();
            return;
        }
        jD = this.F.E.d();
        b0();
        jMax3 = Math.max(0L, ((Long) xf8.G.a(null)).longValue());
        R(dh8Var2);
        if (!dh8Var2.Q1(jD, jMax3)) {
            jMax2 = Math.max(jMax2, jD + jMax3);
        }
        f0().a();
        h0().getClass();
        jCurrentTimeMillis = jMax2 - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            b0();
            jCurrentTimeMillis = Math.max(0L, ((Long) xf8.K.a(null)).longValue());
            py6 py6Var2 = this.F.F;
            h0().getClass();
            py6Var2.h(System.currentTimeMillis());
        }
        q().L.c(Long.valueOf(jCurrentTimeMillis), "Upload scheduled in approximately ms");
        do8Var = this.B;
        R(do8Var);
        do8Var.h1();
        ni8 ni8Var2 = (ni8) ((ko8) do8Var).y;
        ni8Var2.getClass();
        yg8Var = ni8Var2.C;
        context = ni8Var2.x;
        if (!qp8.W1(context)) {
            ni8.g(yg8Var);
            yg8Var.K.b("Receiver not registered/enabled");
        }
        if (!qp8.z1(context)) {
            ni8.g(yg8Var);
            yg8Var.K.b("Service not registered/enabled");
        }
        do8Var.k1();
        ni8.g(yg8Var);
        yg8Var.L.c(Long.valueOf(jCurrentTimeMillis), "Scheduling upload, millis");
        ni8Var2.H.getClass();
        SystemClock.elapsedRealtime();
        if (jCurrentTimeMillis < Math.max(0L, ((Long) xf8.L.a(null)).longValue())) {
            do8Var.l1().b(jCurrentTimeMillis);
        }
        ComponentName componentName2 = new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iN2 = do8Var.n1();
        PersistableBundle persistableBundle2 = new PersistableBundle();
        persistableBundle2.putString("action", "com.google.android.gms.measurement.UPLOAD");
        jobInfoBuild = new JobInfo.Builder(iN2, componentName2).setMinimumLatency(jCurrentTimeMillis).setOverrideDeadline(jCurrentTimeMillis + jCurrentTimeMillis).setExtras(persistableBundle2).build();
        Method method4 = od8.a;
        jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        jobScheduler.getClass();
        method = od8.a;
        if (method != null) {
        }
        jobScheduler.schedule(jobInfoBuild);
    }

    public final xe4 L() {
        return this.I.z;
    }

    public final void M() {
        z().f1();
        if (this.Q || this.R || this.S) {
            q().L.e(Boolean.valueOf(this.Q), Boolean.valueOf(this.R), Boolean.valueOf(this.S), "Not stopping services. fetch, network, upload");
            return;
        }
        q().L.b("Stopping uploading service(s)");
        ArrayList arrayList = this.M;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ArrayList arrayList2 = this.M;
        lq7.l(arrayList2);
        arrayList2.clear();
    }

    public final Boolean N(fh8 fh8Var) {
        try {
            long jP = fh8Var.P();
            ni8 ni8Var = this.I;
            if (jP != -2147483648L) {
                if (fh8Var.P() == m68.a(ni8Var.x).c(0, fh8Var.D()).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = m68.a(ni8Var.x).c(0, fh8Var.D()).versionName;
                String strN = fh8Var.N();
                if (strN != null && strN.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final uq8 O(String str) {
        ec8 ec8Var = this.z;
        R(ec8Var);
        fh8 fh8VarI2 = ec8Var.i2(str);
        if (fh8VarI2 != null) {
            ni8 ni8Var = fh8VarI2.a;
            if (!TextUtils.isEmpty(fh8VarI2.N())) {
                Boolean boolN = N(fh8VarI2);
                if (boolN != null && !boolN.booleanValue()) {
                    q().D.c(yg8.o1(str), "App version does not match; dropping. appId");
                    return null;
                }
                String strG = fh8VarI2.G();
                String strN = fh8VarI2.N();
                long jP = fh8VarI2.P();
                ii8 ii8Var = ni8Var.D;
                ni8.g(ii8Var);
                ii8Var.f1();
                String str2 = fh8VarI2.l;
                ii8 ii8Var2 = ni8Var.D;
                ni8.g(ii8Var2);
                ii8Var2.f1();
                long j = fh8VarI2.m;
                ii8 ii8Var3 = ni8Var.D;
                ni8.g(ii8Var3);
                ii8Var3.f1();
                long j2 = fh8VarI2.n;
                ii8 ii8Var4 = ni8Var.D;
                ni8.g(ii8Var4);
                ii8Var4.f1();
                boolean z = fh8VarI2.o;
                String strJ = fh8VarI2.J();
                ii8 ii8Var5 = ni8Var.D;
                ni8.g(ii8Var5);
                ii8Var5.f1();
                boolean z2 = fh8VarI2.p;
                Boolean boolW = fh8VarI2.w();
                long jB = fh8VarI2.b();
                ii8 ii8Var6 = ni8Var.D;
                ni8.g(ii8Var6);
                ii8Var6.f1();
                ArrayList arrayList = fh8VarI2.s;
                String strG2 = a(str).g();
                boolean zY = fh8VarI2.y();
                ii8 ii8Var7 = ni8Var.D;
                ni8.g(ii8Var7);
                ii8Var7.f1();
                long j3 = fh8VarI2.v;
                int i = a(str).b;
                String str3 = n0(str).b;
                ii8 ii8Var8 = ni8Var.D;
                ni8.g(ii8Var8);
                ii8Var8.f1();
                int i2 = fh8VarI2.x;
                ii8 ii8Var9 = ni8Var.D;
                ni8.g(ii8Var9);
                ii8Var9.f1();
                return new uq8(str, strG, strN, jP, str2, j, j2, null, z, false, strJ, 0L, 0, z2, false, boolW, jB, arrayList, strG2, "", null, zY, j3, i, str3, i2, fh8VarI2.B, fh8VarI2.C(), fh8VarI2.s(), 0L, fh8VarI2.t());
            }
        }
        q().K.c(str, "No app data available; dropping");
        return null;
    }

    public final boolean P(String str, String str2) {
        ec8 ec8Var = this.z;
        R(ec8Var);
        rc8 rc8VarE1 = ec8Var.E1("events", str, str2);
        return rc8VarE1 == null || rc8VarE1.c < 1;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00cd */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb */
    /* JADX WARN: Code duplicated, block: B:44:0x0100 */
    public final void T(kp8 kp8Var, uq8 uq8Var) {
        rc8 rc8VarE1;
        long jLongValue;
        z().f1();
        k0();
        boolean zQ = Q(uq8Var);
        String str = uq8Var.x;
        if (zQ) {
            if (!uq8Var.E) {
                Z(uq8Var);
                return;
            }
            qp8 qp8VarJ0 = j0();
            String str2 = kp8Var.y;
            int iL2 = qp8VarJ0.l2(str2);
            d66 d66Var = this.g0;
            if (iL2 != 0) {
                j0();
                b0();
                String strL1 = qp8.l1(str2, 24, true);
                int length = str2 != null ? str2.length() : 0;
                j0();
                qp8.w1(d66Var, uq8Var.x, iL2, "_ev", strL1, length);
                return;
            }
            int iT1 = j0().t1(kp8Var.b(), str2);
            if (iT1 != 0) {
                j0();
                b0();
                String strL2 = qp8.l1(str2, 24, true);
                Object objB = kp8Var.b();
                int length2 = (objB == null || !((objB instanceof String) || (objB instanceof CharSequence))) ? 0 : objB.toString().length();
                j0();
                qp8.w1(d66Var, uq8Var.x, iT1, "_ev", strL2, length2);
                return;
            }
            Object objU1 = j0().u1(kp8Var.b(), str2);
            if (objU1 != null) {
                String str3 = "_sid";
                if ("_sid".equals(str2)) {
                    long j = kp8Var.z;
                    String str4 = kp8Var.C;
                    lq7.l(str);
                    ec8 ec8Var = this.z;
                    R(ec8Var);
                    mp8 mp8VarA2 = ec8Var.a2(str, "_sno");
                    if (mp8VarA2 != null) {
                        Object obj = mp8VarA2.e;
                        if (obj instanceof Long) {
                            jLongValue = ((Long) obj).longValue();
                        } else {
                            if (mp8VarA2 != null) {
                                q().G.c(mp8VarA2.e, "Retrieved last session number from database does not contain a valid (long) value");
                            }
                            ec8 ec8Var2 = this.z;
                            R(ec8Var2);
                            rc8VarE1 = ec8Var2.E1("events", str, "_s");
                            if (rc8VarE1 != null) {
                                a20 a20Var = q().L;
                                long j2 = rc8VarE1.c;
                                a20Var.c(Long.valueOf(j2), "Backfill the session number. Last used session number");
                                jLongValue = j2;
                            } else {
                                jLongValue = 0;
                            }
                        }
                    } else {
                        if (mp8VarA2 != null) {
                            q().G.c(mp8VarA2.e, "Retrieved last session number from database does not contain a valid (long) value");
                        }
                        ec8 ec8Var3 = this.z;
                        R(ec8Var3);
                        rc8VarE1 = ec8Var3.E1("events", str, "_s");
                        if (rc8VarE1 != null) {
                            a20 a20Var2 = q().L;
                            long j3 = rc8VarE1.c;
                            a20Var2.c(Long.valueOf(j3), "Backfill the session number. Last used session number");
                            jLongValue = j3;
                        } else {
                            jLongValue = 0;
                        }
                    }
                    T(new kp8(j, Long.valueOf(jLongValue + 1), "_sno", str4), uq8Var);
                } else {
                    str3 = "_sid";
                }
                lq7.l(str);
                String str5 = kp8Var.C;
                lq7.l(str5);
                mp8 mp8Var = new mp8(str, str5, str2, kp8Var.z, objU1);
                a20 a20Var3 = q().L;
                ni8 ni8Var = this.I;
                qg8 qg8Var = ni8Var.G;
                String str6 = mp8Var.c;
                a20Var3.d(qg8Var.c(str6), objU1, "Setting user property");
                ec8 ec8Var4 = this.z;
                R(ec8Var4);
                ec8Var4.S1();
                try {
                    boolean zEquals = "_id".equals(str6);
                    Object obj2 = mp8Var.e;
                    if (zEquals) {
                        ec8 ec8Var5 = this.z;
                        R(ec8Var5);
                        mp8 mp8VarA3 = ec8Var5.a2(str, "_id");
                        if (mp8VarA3 != null && !obj2.equals(mp8VarA3.e)) {
                            ec8 ec8Var6 = this.z;
                            R(ec8Var6);
                            ec8Var6.Y1(str, "_lair");
                        }
                    }
                    Z(uq8Var);
                    ec8 ec8Var7 = this.z;
                    R(ec8Var7);
                    boolean zZ1 = ec8Var7.Z1(mp8Var);
                    if (str3.equals(str2)) {
                        dh8 dh8Var = this.D;
                        R(dh8Var);
                        String str7 = uq8Var.R;
                        long jR1 = TextUtils.isEmpty(str7) ? 0L : dh8Var.R1(str7.getBytes(Charset.forName("UTF-8")));
                        ec8 ec8Var8 = this.z;
                        R(ec8Var8);
                        fh8 fh8VarI2 = ec8Var8.i2(str);
                        if (fh8VarI2 != null) {
                            fh8VarI2.A(jR1);
                            if (fh8VarI2.o()) {
                                ec8 ec8Var9 = this.z;
                                R(ec8Var9);
                                ec8Var9.j2(fh8VarI2, false);
                            }
                        }
                    }
                    ec8 ec8Var10 = this.z;
                    R(ec8Var10);
                    ec8Var10.T1();
                    if (!zZ1) {
                        q().D.d(ni8Var.G.c(str6), obj2, "Too many unique user properties are set. Ignoring user property");
                        j0();
                        qp8.w1(d66Var, str, 9, null, null, 0);
                    }
                } finally {
                    ec8 ec8Var11 = this.z;
                    R(ec8Var11);
                    ec8Var11.U1();
                }
            }
        }
    }

    public final void U(String str, uq8 uq8Var) {
        z().f1();
        k0();
        boolean zQ = Q(uq8Var);
        String str2 = uq8Var.x;
        if (zQ) {
            if (!uq8Var.E) {
                Z(uq8Var);
                return;
            }
            Boolean boolS = S(uq8Var);
            if ("_npa".equals(str) && boolS != null) {
                q().K.b("Falling back to manifest metadata value for ad personalization");
                h0().getClass();
                T(new kp8(System.currentTimeMillis(), Long.valueOf(true != boolS.booleanValue() ? 0L : 1L), "_npa", "auto"), uq8Var);
                return;
            }
            a20 a20Var = q().K;
            ni8 ni8Var = this.I;
            a20Var.c(ni8Var.G.c(str), "Removing user property");
            ec8 ec8Var = this.z;
            R(ec8Var);
            ec8Var.S1();
            try {
                Z(uq8Var);
                if ("_id".equals(str)) {
                    ec8 ec8Var2 = this.z;
                    R(ec8Var2);
                    lq7.l(str2);
                    ec8Var2.Y1(str2, "_lair");
                }
                ec8 ec8Var3 = this.z;
                R(ec8Var3);
                lq7.l(str2);
                ec8Var3.Y1(str2, str);
                ec8 ec8Var4 = this.z;
                R(ec8Var4);
                ec8Var4.T1();
                q().K.c(ni8Var.G.c(str), "User property removed");
            } finally {
                ec8 ec8Var5 = this.z;
                R(ec8Var5);
                ec8Var5.U1();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x033e */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:37:0x00da */
    /* JADX WARN: Code duplicated, block: B:42:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:43:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, uq8] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v5, types: [fp8] */
    /* JADX WARN: Type inference failed for: r2v9, types: [fp8] */
    public final void V(uq8 uq8Var) throws Throwable {
        Throwable th;
        long j;
        long j2;
        rc8 rc8VarE1;
        boolean z;
        ni8 ni8Var;
        String str;
        String str2;
        PackageInfo packageInfoC;
        uq8 uq8Var2;
        ApplicationInfo applicationInfoB;
        long j3;
        boolean z2;
        kp8 kp8Var;
        long j4;
        fp8 fp8Var = uq8Var;
        ni8 ni8Var2 = this.I;
        z().f1();
        k0();
        lq7.l(fp8Var);
        boolean z3 = ((uq8) fp8Var).L;
        String str3 = ((uq8) fp8Var).x;
        lq7.i(str3);
        if (!Q(fp8Var)) {
            return;
        }
        ec8 ec8Var = this.z;
        R(ec8Var);
        fh8 fh8VarI2 = ec8Var.i2(str3);
        if (fh8VarI2 != null && TextUtils.isEmpty(fh8VarI2.G()) && !TextUtils.isEmpty(((uq8) fp8Var).y)) {
            fh8VarI2.f(0L);
            ec8 ec8Var2 = this.z;
            R(ec8Var2);
            ec8Var2.j2(fh8VarI2, false);
            ai8 ai8Var = this.x;
            R(ai8Var);
            ai8Var.f1();
            ai8Var.F.remove(str3);
        }
        if (!((uq8) fp8Var).E) {
            Z(uq8Var);
            return;
        }
        long jCurrentTimeMillis = ((uq8) fp8Var).I;
        if (jCurrentTimeMillis == 0) {
            h0().getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j5 = jCurrentTimeMillis;
        int i = ((uq8) fp8Var).J;
        if (i != 0 && i != 1) {
            q().G.d(yg8.o1(str3), Integer.valueOf(i), "Incorrect app type, assuming installed app. appId, appType");
            i = 0;
        }
        ec8 ec8Var3 = this.z;
        R(ec8Var3);
        ec8Var3.S1();
        try {
            ec8 ec8Var4 = this.z;
            R(ec8Var4);
            mp8 mp8VarA2 = ec8Var4.a2(str3, "_npa");
            Boolean boolS = S(fp8Var);
            if (mp8VarA2 != null) {
                j = 1;
                if (!"auto".equals(mp8VarA2.b)) {
                    j2 = j5;
                } else if (boolS != null) {
                    if (true != boolS.booleanValue()) {
                        j4 = 0;
                    } else {
                        j4 = j;
                    }
                    kp8Var = new kp8(j5, Long.valueOf(j4), "_npa", "auto");
                    j2 = j5;
                    if (mp8VarA2 != null || !mp8VarA2.e.equals(kp8Var.A)) {
                        T(kp8Var, fp8Var);
                    }
                } else {
                    j2 = j5;
                    if (mp8VarA2 != null) {
                        U("_npa", fp8Var);
                    }
                }
            } else {
                j = 1;
                if (boolS != null) {
                    if (true != boolS.booleanValue()) {
                        j4 = 0;
                    } else {
                        j4 = j;
                    }
                    kp8Var = new kp8(j5, Long.valueOf(j4), "_npa", "auto");
                    j2 = j5;
                    if (mp8VarA2 != null) {
                        T(kp8Var, fp8Var);
                    } else {
                        T(kp8Var, fp8Var);
                    }
                } else {
                    j2 = j5;
                    if (mp8VarA2 != null) {
                        U("_npa", fp8Var);
                    }
                }
            }
            if (b0().q1(null, xf8.b1)) {
                Y(fp8Var, ((uq8) fp8Var).a0);
            } else {
                Y(fp8Var, j2);
            }
            Z(uq8Var);
            ec8 ec8Var5 = this.z;
            if (i == 0) {
                R(ec8Var5);
                rc8VarE1 = ec8Var5.E1("events", str3, "_f");
                z = false;
            } else {
                R(ec8Var5);
                rc8VarE1 = ec8Var5.E1("events", str3, "_v");
                z = true;
            }
            try {
                if (rc8VarE1 == null) {
                    long j6 = ((j2 / 3600000) + j) * 3600000;
                    if (z) {
                        fp8 fp8Var2 = this;
                        Long lValueOf = Long.valueOf(j6);
                        long j7 = j2;
                        fp8Var2.T(new kp8(j7, lValueOf, "_fvt", "auto"), fp8Var);
                        fp8Var2.z().f1();
                        fp8Var2.k0();
                        Bundle bundle = new Bundle();
                        bundle.putLong("_c", 1L);
                        bundle.putLong("_r", 1L);
                        bundle.putLong("_et", 1L);
                        if (z3) {
                            bundle.putLong("_dac", 1L);
                        }
                        if (fp8Var2.b0().q1(null, xf8.j1)) {
                            fp8Var2.h0().getClass();
                            bundle.putLong("_elt", System.currentTimeMillis());
                        }
                        fp8Var2.d(new uc8("_v", new sc8(bundle), "auto", j7), fp8Var);
                        fp8Var = fp8Var2;
                    } else {
                        Long lValueOf2 = Long.valueOf(j6);
                        long j8 = j2;
                        T(new kp8(j8, lValueOf2, "_fot", "auto"), fp8Var);
                        z().f1();
                        jv6 jv6Var = this.H;
                        lq7.l(jv6Var);
                        ni8 ni8Var3 = (ni8) jv6Var.x;
                        try {
                            if (str3 == null || str3.isEmpty()) {
                                ni8Var = ni8Var2;
                                str = "_elt";
                                str2 = str3;
                                yg8 yg8Var = ni8Var3.C;
                                ni8.g(yg8Var);
                                yg8Var.H.b("Install Referrer Reporter was called with invalid app package name");
                            } else {
                                str = "_elt";
                                ii8 ii8Var = ni8Var3.D;
                                Context context = ni8Var3.x;
                                yg8 yg8Var2 = ni8Var3.C;
                                ni8.g(ii8Var);
                                ii8Var.f1();
                                if (jv6Var.i()) {
                                    ni8Var = ni8Var2;
                                    s53 s53Var = new s53(jv6Var, str3);
                                    ii8 ii8Var2 = ni8Var3.D;
                                    ni8.g(ii8Var2);
                                    ii8Var2.f1();
                                    str2 = str3;
                                    Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                    intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                    PackageManager packageManager = context.getPackageManager();
                                    if (packageManager == null) {
                                        ni8.g(yg8Var2);
                                        yg8Var2.H.b("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                    } else {
                                        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                            ni8.g(yg8Var2);
                                            yg8Var2.J.b("Play Service for fetching Install Referrer is unavailable on device");
                                        } else {
                                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                            if (serviceInfo != null) {
                                                String str4 = serviceInfo.packageName;
                                                if (serviceInfo.name != null && "com.android.vending".equals(str4) && jv6Var.i()) {
                                                    try {
                                                        boolean zL = k66.s().l(context, new Intent(intent), s53Var, 1);
                                                        ni8.g(yg8Var2);
                                                        yg8Var2.L.c(zL ? "available" : "not available", "Install Referrer Service is");
                                                    } catch (RuntimeException e) {
                                                        yg8 yg8Var3 = ni8Var3.C;
                                                        ni8.g(yg8Var3);
                                                        yg8Var3.D.c(e.getMessage(), "Exception occurred while binding to Install Referrer Service");
                                                    }
                                                } else {
                                                    ni8.g(yg8Var2);
                                                    yg8Var2.G.b("Play Store version 8.3.73 or higher required for Install Referrer");
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    ni8.g(yg8Var2);
                                    yg8Var2.J.b("Install Referrer Reporter is not available");
                                    ni8Var = ni8Var2;
                                    str2 = str3;
                                }
                            }
                            z().f1();
                            k0();
                            Bundle bundle2 = new Bundle();
                            long j9 = j;
                            bundle2.putLong("_c", j9);
                            bundle2.putLong("_r", j9);
                            bundle2.putLong("_uwa", 0L);
                            bundle2.putLong("_pfo", 0L);
                            bundle2.putLong("_sys", 0L);
                            bundle2.putLong("_sysu", 0L);
                            bundle2.putLong("_et", j9);
                            if (z3) {
                                bundle2.putLong("_dac", j9);
                            }
                            lq7.l(str2);
                            fp8Var = this;
                            ec8 ec8Var6 = fp8Var.z;
                            R(ec8Var6);
                            lq7.i(str2);
                            ec8Var6.f1();
                            ec8Var6.h1();
                            String str5 = str2;
                            long jU1 = ec8Var6.u1(str5);
                            ni8 ni8Var4 = ni8Var;
                            if (ni8Var4.x.getPackageManager() == null) {
                                fp8Var.q().D.c(yg8.o1(str5), "PackageManager is null, first open report might be inaccurate. appId");
                                uq8Var2 = uq8Var;
                            } else {
                                try {
                                    packageInfoC = m68.a(ni8Var4.x).c(0, str5);
                                } catch (PackageManager.NameNotFoundException e2) {
                                    fp8Var.q().D.d(yg8.o1(str5), e2, "Package info is null, first open report might be inaccurate. appId");
                                    packageInfoC = null;
                                }
                                if (packageInfoC != null) {
                                    long j10 = packageInfoC.firstInstallTime;
                                    if (j10 != 0) {
                                        if (j10 == packageInfoC.lastUpdateTime) {
                                            z2 = true;
                                        } else if (!fp8Var.b0().q1(null, xf8.I0)) {
                                            bundle2.putLong("_uwa", 1L);
                                            z2 = false;
                                        } else if (jU1 == 0) {
                                            bundle2.putLong("_uwa", 1L);
                                            z2 = false;
                                            jU1 = 0;
                                        } else {
                                            z2 = false;
                                        }
                                        uq8Var2 = uq8Var;
                                        fp8Var.T(new kp8(j8, Long.valueOf(true != z2 ? 0L : 1L), "_fi", "auto"), uq8Var2);
                                    } else {
                                        uq8Var2 = uq8Var;
                                    }
                                } else {
                                    uq8Var2 = uq8Var;
                                }
                                try {
                                    applicationInfoB = m68.a(ni8Var4.x).b(0, str5);
                                } catch (PackageManager.NameNotFoundException e3) {
                                    fp8Var.q().D.d(yg8.o1(str5), e3, "Application info is null, first open report might be inaccurate. appId");
                                    applicationInfoB = null;
                                }
                                if (applicationInfoB != null) {
                                    if ((applicationInfoB.flags & 1) != 0) {
                                        j3 = 1;
                                        bundle2.putLong("_sys", 1L);
                                    } else {
                                        j3 = 1;
                                    }
                                    if ((applicationInfoB.flags & 128) != 0) {
                                        bundle2.putLong("_sysu", j3);
                                    }
                                }
                            }
                            if (jU1 >= 0) {
                                bundle2.putLong("_pfo", jU1);
                            }
                            if (fp8Var.b0().q1(null, xf8.j1)) {
                                fp8Var.h0().getClass();
                                bundle2.putLong(str, System.currentTimeMillis());
                            }
                            fp8Var.d(new uc8("_f", new sc8(bundle2), "auto", j8), uq8Var2);
                            fp8Var = fp8Var;
                        } catch (Throwable th2) {
                            th = th2;
                            fp8Var = this;
                            ec8 ec8Var7 = fp8Var.z;
                            R(ec8Var7);
                            ec8Var7.U1();
                            throw th;
                        }
                    }
                } else {
                    long j11 = j2;
                    fp8 fp8Var3 = this;
                    boolean z4 = ((uq8) fp8Var).F;
                    fp8Var = fp8Var3;
                    if (z4) {
                        fp8Var3.d(new uc8("_cd", new sc8(new Bundle()), "auto", j11), fp8Var);
                        fp8Var = fp8Var3;
                    }
                }
                ec8 ec8Var8 = fp8Var.z;
                R(ec8Var8);
                ec8Var8.T1();
                ec8 ec8Var9 = fp8Var.z;
                R(ec8Var9);
                ec8Var9.U1();
            } catch (Throwable th3) {
                th = th3;
                ec8 ec8Var10 = fp8Var.z;
                R(ec8Var10);
                ec8Var10.U1();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            fp8Var = this;
        }
    }

    public final void W(hb8 hb8Var, uq8 uq8Var) {
        uc8 uc8Var;
        lq7.i(hb8Var.x);
        lq7.l(hb8Var.y);
        lq7.l(hb8Var.z);
        lq7.i(hb8Var.z.y);
        z().f1();
        k0();
        if (Q(uq8Var)) {
            if (!uq8Var.E) {
                Z(uq8Var);
                return;
            }
            hb8 hb8Var2 = new hb8(hb8Var);
            boolean z = false;
            hb8Var2.B = false;
            ec8 ec8Var = this.z;
            R(ec8Var);
            ec8Var.S1();
            try {
                ec8 ec8Var2 = this.z;
                R(ec8Var2);
                String str = hb8Var2.x;
                lq7.l(str);
                hb8 hb8VarE2 = ec8Var2.e2(str, hb8Var2.z.y);
                ni8 ni8Var = this.I;
                if (hb8VarE2 != null && !hb8VarE2.y.equals(hb8Var2.y)) {
                    q().G.e(ni8Var.G.c(hb8Var2.z.y), hb8Var2.y, hb8VarE2.y, "Updating a conditional user property with different origin. name, origin, origin (from DB)");
                }
                if (hb8VarE2 != null && hb8VarE2.B) {
                    hb8Var2.y = hb8VarE2.y;
                    hb8Var2.A = hb8VarE2.A;
                    hb8Var2.E = hb8VarE2.E;
                    hb8Var2.C = hb8VarE2.C;
                    hb8Var2.F = hb8VarE2.F;
                    hb8Var2.B = true;
                    kp8 kp8Var = hb8Var2.z;
                    hb8Var2.z = new kp8(hb8VarE2.z.z, kp8Var.b(), kp8Var.y, hb8VarE2.z.C);
                } else if (TextUtils.isEmpty(hb8Var2.C)) {
                    kp8 kp8Var2 = hb8Var2.z;
                    hb8Var2.z = new kp8(hb8Var2.A, kp8Var2.b(), kp8Var2.y, hb8Var2.z.C);
                    hb8Var2.B = true;
                    z = true;
                }
                if (hb8Var2.B) {
                    kp8 kp8Var3 = hb8Var2.z;
                    String str2 = hb8Var2.x;
                    lq7.l(str2);
                    String str3 = hb8Var2.y;
                    String str4 = kp8Var3.y;
                    long j = kp8Var3.z;
                    Object objB = kp8Var3.b();
                    lq7.l(objB);
                    mp8 mp8Var = new mp8(str2, str3, str4, j, objB);
                    Object obj = mp8Var.e;
                    String str5 = mp8Var.c;
                    ec8 ec8Var3 = this.z;
                    R(ec8Var3);
                    if (ec8Var3.Z1(mp8Var)) {
                        q().K.e(hb8Var2.x, ni8Var.G.c(str5), obj, "User property updated immediately");
                    } else {
                        q().D.e(yg8.o1(hb8Var2.x), ni8Var.G.c(str5), obj, "(2)Too many active user properties, ignoring");
                    }
                    if (z && (uc8Var = hb8Var2.F) != null) {
                        g(new uc8(uc8Var, hb8Var2.A), uq8Var);
                    }
                }
                ec8 ec8Var4 = this.z;
                R(ec8Var4);
                if (ec8Var4.d2(hb8Var2)) {
                    q().K.e(hb8Var2.x, ni8Var.G.c(hb8Var2.z.y), hb8Var2.z.b(), "Conditional property added");
                } else {
                    q().D.e(yg8.o1(hb8Var2.x), ni8Var.G.c(hb8Var2.z.y), hb8Var2.z.b(), "Too many conditional properties, ignoring");
                }
                ec8 ec8Var5 = this.z;
                R(ec8Var5);
                ec8Var5.T1();
            } finally {
                ec8 ec8Var6 = this.z;
                R(ec8Var6);
                ec8Var6.U1();
            }
        }
    }

    public final void X(hb8 hb8Var, uq8 uq8Var) {
        lq7.i(hb8Var.x);
        lq7.l(hb8Var.z);
        lq7.i(hb8Var.z.y);
        z().f1();
        k0();
        if (Q(uq8Var)) {
            if (!uq8Var.E) {
                Z(uq8Var);
                return;
            }
            ec8 ec8Var = this.z;
            R(ec8Var);
            ec8Var.S1();
            try {
                Z(uq8Var);
                String str = hb8Var.x;
                lq7.l(str);
                ec8 ec8Var2 = this.z;
                R(ec8Var2);
                hb8 hb8VarE2 = ec8Var2.e2(str, hb8Var.z.y);
                ni8 ni8Var = this.I;
                if (hb8VarE2 != null) {
                    q().K.d(hb8Var.x, ni8Var.G.c(hb8Var.z.y), "Removing conditional user property");
                    ec8 ec8Var3 = this.z;
                    R(ec8Var3);
                    ec8Var3.f2(str, hb8Var.z.y);
                    if (hb8VarE2.B) {
                        ec8 ec8Var4 = this.z;
                        R(ec8Var4);
                        ec8Var4.Y1(str, hb8Var.z.y);
                    }
                    uc8 uc8Var = hb8Var.H;
                    if (uc8Var != null) {
                        sc8 sc8Var = uc8Var.y;
                        uc8 uc8VarI1 = j0().I1(uc8Var.x, sc8Var != null ? sc8Var.f() : null, hb8VarE2.y, uc8Var.A, true);
                        lq7.l(uc8VarI1);
                        g(uc8VarI1, uq8Var);
                    }
                } else {
                    q().G.d(yg8.o1(hb8Var.x), ni8Var.G.c(hb8Var.z.y), "Conditional user property doesn't exist");
                }
                ec8 ec8Var5 = this.z;
                R(ec8Var5);
                ec8Var5.T1();
            } finally {
                ec8 ec8Var6 = this.z;
                R(ec8Var6);
                ec8Var6.U1();
            }
        }
    }

    public final void Y(uq8 uq8Var, long j) throws Throwable {
        ec8 ec8Var = this.z;
        R(ec8Var);
        String str = uq8Var.x;
        lq7.l(str);
        fh8 fh8VarI2 = ec8Var.i2(str);
        if (fh8VarI2 != null) {
            j0();
            String str2 = uq8Var.y;
            String strG = fh8VarI2.G();
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean zIsEmpty2 = TextUtils.isEmpty(strG);
            if (!zIsEmpty && !zIsEmpty2) {
                lq7.l(str2);
                if (!str2.equals(strG)) {
                    q().G.c(yg8.o1(fh8VarI2.D()), "New GMP App Id passed in. Removing cached database data. appId");
                    ec8 ec8Var2 = this.z;
                    R(ec8Var2);
                    ni8 ni8Var = (ni8) ((ko8) ec8Var2).y;
                    String strD = fh8VarI2.D();
                    ec8Var2.h1();
                    ec8Var2.f1();
                    lq7.i(strD);
                    try {
                        SQLiteDatabase sQLiteDatabaseV1 = ec8Var2.V1();
                        String[] strArr = {strD};
                        int iDelete = sQLiteDatabaseV1.delete("events", "app_id=?", strArr) + sQLiteDatabaseV1.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseV1.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseV1.delete("apps", "app_id=?", strArr) + sQLiteDatabaseV1.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseV1.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseV1.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseV1.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseV1.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseV1.delete("consent_settings", "app_id=?", strArr) + sQLiteDatabaseV1.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseV1.delete("trigger_uris", "app_id=?", strArr);
                        if (ni8Var.A.q1(null, xf8.h1)) {
                            iDelete += sQLiteDatabaseV1.delete("no_data_mode_events", "app_id=?", strArr);
                        }
                        if (iDelete > 0) {
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.L.d(strD, Integer.valueOf(iDelete), "Deleted application data. app, records");
                        }
                    } catch (SQLiteException e) {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.D.d(yg8.o1(strD), e, "Error deleting application data. appId, error");
                    }
                    fh8VarI2 = null;
                }
            }
        }
        if (fh8VarI2 != null) {
            boolean z = (fh8VarI2.P() == -2147483648L || fh8VarI2.P() == uq8Var.G) ? false : true;
            String strN = fh8VarI2.N();
            if (z || ((fh8VarI2.P() != -2147483648L || strN == null || strN.equals(uq8Var.z)) ? false : true)) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", strN);
                uc8 uc8Var = new uc8("_au", new sc8(bundle), "auto", j);
                if (b0().q1(null, xf8.c1)) {
                    d(uc8Var, uq8Var);
                } else {
                    e(uc8Var, uq8Var);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x029a */
    /* JADX WARN: Code duplicated, block: B:102:0x029d */
    /* JADX WARN: Code duplicated, block: B:103:0x029e */
    /* JADX WARN: Code duplicated, block: B:46:0x012d */
    /* JADX WARN: Code duplicated, block: B:53:0x0155 */
    /* JADX WARN: Code duplicated, block: B:56:0x0160 */
    /* JADX WARN: Code duplicated, block: B:59:0x016b */
    /* JADX WARN: Code duplicated, block: B:62:0x0177 */
    /* JADX WARN: Code duplicated, block: B:65:0x018c */
    /* JADX WARN: Code duplicated, block: B:68:0x019d */
    /* JADX WARN: Code duplicated, block: B:69:0x019f */
    /* JADX WARN: Code duplicated, block: B:72:0x01ef */
    /* JADX WARN: Code duplicated, block: B:73:0x01f5 */
    /* JADX WARN: Code duplicated, block: B:75:0x0207 */
    /* JADX WARN: Code duplicated, block: B:78:0x021a */
    /* JADX WARN: Code duplicated, block: B:79:0x021c */
    /* JADX WARN: Code duplicated, block: B:82:0x0232 */
    /* JADX WARN: Code duplicated, block: B:83:0x0234 */
    /* JADX WARN: Code duplicated, block: B:86:0x0249 */
    /* JADX WARN: Code duplicated, block: B:88:0x0259 */
    /* JADX WARN: Code duplicated, block: B:89:0x025b */
    /* JADX WARN: Code duplicated, block: B:93:0x0276 */
    /* JADX WARN: Code duplicated, block: B:94:0x0278 */
    /* JADX WARN: Code duplicated, block: B:97:0x028e */
    public final fh8 Z(uq8 uq8Var) {
        boolean z;
        ni8 ni8Var;
        String str;
        long j;
        String str2;
        String str3;
        String str4;
        boolean z2;
        sp8 sp8Var;
        boolean z3;
        boolean z4;
        String str5;
        boolean z5;
        String str6;
        boolean z6;
        int i;
        boolean z7;
        z().f1();
        k0();
        lq7.l(uq8Var);
        boolean z8 = uq8Var.K;
        String str7 = uq8Var.x;
        lq7.i(str7);
        String str8 = uq8Var.Q;
        if (!str8.isEmpty()) {
            this.a0.put(str7, new bp8(this, str8));
        }
        ec8 ec8Var = this.z;
        R(ec8Var);
        fh8 fh8VarI2 = ec8Var.i2(str7);
        uj8 uj8VarJ = a(str7).j(uj8.c(100, uq8Var.P));
        sj8 sj8Var = sj8.y;
        String strL1 = uj8VarJ.i(sj8Var) ? this.F.l1(str7, z8) : "";
        boolean z9 = true;
        sj8 sj8Var2 = sj8.z;
        if (fh8VarI2 != null) {
            ni8 ni8Var2 = fh8VarI2.a;
            if (uj8VarJ.i(sj8Var) && strL1 != null) {
                ii8 ii8Var = ni8Var2.D;
                ni8.g(ii8Var);
                ii8Var.f1();
                if (!strL1.equals(fh8VarI2.e)) {
                    ii8 ii8Var2 = ni8Var2.D;
                    ni8.g(ii8Var2);
                    ii8Var2.f1();
                    boolean zIsEmpty = TextUtils.isEmpty(fh8VarI2.e);
                    fh8VarI2.I(strL1);
                    if (z8) {
                        dn8 dn8Var = this.F;
                        dn8Var.getClass();
                        if (!"00000000-0000-0000-0000-000000000000".equals((uj8VarJ.i(sj8Var) ? dn8Var.k1(str7) : new Pair("", Boolean.FALSE)).first) && !zIsEmpty) {
                            if (uj8VarJ.i(sj8Var2)) {
                                fh8VarI2.F(j(uj8VarJ));
                                z = false;
                            } else {
                                z = true;
                            }
                            ec8 ec8Var2 = this.z;
                            R(ec8Var2);
                            if (ec8Var2.a2(str7, "_id") != null) {
                                ec8 ec8Var3 = this.z;
                                R(ec8Var3);
                                if (ec8Var3.a2(str7, "_lair") == null) {
                                    h0().getClass();
                                    mp8 mp8Var = new mp8(str7, "auto", "_lair", System.currentTimeMillis(), 1L);
                                    ec8 ec8Var4 = this.z;
                                    R(ec8Var4);
                                    ec8Var4.Z1(mp8Var);
                                }
                            }
                        }
                    }
                    if (TextUtils.isEmpty(fh8VarI2.E()) && uj8VarJ.i(sj8Var2)) {
                        fh8VarI2.F(j(uj8VarJ));
                    }
                } else if (TextUtils.isEmpty(fh8VarI2.E())) {
                    fh8VarI2.F(j(uj8VarJ));
                }
            } else if (TextUtils.isEmpty(fh8VarI2.E()) && uj8VarJ.i(sj8Var2)) {
                fh8VarI2.F(j(uj8VarJ));
            }
            ni8Var = fh8VarI2.a;
            fh8VarI2.H(uq8Var.y);
            str = uq8Var.H;
            if (!TextUtils.isEmpty(str)) {
                fh8VarI2.K(str);
            }
            j = uq8Var.B;
            if (j != 0) {
                fh8VarI2.S(j);
            }
            str2 = uq8Var.z;
            if (!TextUtils.isEmpty(str2)) {
                fh8VarI2.O(str2);
            }
            fh8VarI2.Q(uq8Var.G);
            str3 = uq8Var.A;
            if (str3 != null) {
                fh8VarI2.R(str3);
            }
            fh8VarI2.a(uq8Var.C);
            fh8VarI2.d(uq8Var.E);
            str4 = uq8Var.D;
            if (!TextUtils.isEmpty(str4)) {
                fh8VarI2.v(str4);
            }
            ii8 ii8Var3 = ni8Var.D;
            ni8.g(ii8Var3);
            ii8Var3.f1();
            boolean z10 = fh8VarI2.Q;
            if (fh8VarI2.p != z8) {
                z2 = true;
            } else {
                z2 = false;
            }
            fh8VarI2.Q = z10 | z2;
            fh8VarI2.p = z8;
            Boolean bool = uq8Var.M;
            ii8 ii8Var4 = ni8Var.D;
            ni8.g(ii8Var4);
            ii8Var4.f1();
            fh8VarI2.Q |= !Objects.equals(fh8VarI2.q, bool);
            fh8VarI2.q = bool;
            fh8VarI2.c(uq8Var.N);
            String str9 = uq8Var.R;
            ii8 ii8Var5 = ni8Var.D;
            ni8.g(ii8Var5);
            ii8Var5.f1();
            fh8VarI2.Q |= !Objects.equals(fh8VarI2.t, str9);
            fh8VarI2.t = str9;
            sp8Var = sp8.y;
            if (b0().q1(null, xf8.L0)) {
                fh8VarI2.x(uq8Var.O);
            } else {
                if (b0().q1(null, xf8.K0)) {
                    fh8VarI2.x(null);
                }
            }
            z3 = uq8Var.S;
            ii8 ii8Var6 = ni8Var.D;
            ni8.g(ii8Var6);
            ii8Var6.f1();
            boolean z11 = fh8VarI2.Q;
            if (fh8VarI2.u != z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            fh8VarI2.Q = z11 | z4;
            fh8VarI2.u = z3;
            str5 = uq8Var.Y;
            ii8 ii8Var7 = ni8Var.D;
            ni8.g(ii8Var7);
            ii8Var7.f1();
            boolean z12 = fh8VarI2.Q;
            if (fh8VarI2.C != str5) {
                z5 = true;
            } else {
                z5 = false;
            }
            fh8VarI2.Q = z12 | z5;
            fh8VarI2.C = str5;
            mq8.a();
            if (b0().q1(null, xf8.P0)) {
                i = uq8Var.W;
                ii8 ii8Var8 = ni8Var.D;
                ni8.g(ii8Var8);
                ii8Var8.f1();
                boolean z13 = fh8VarI2.Q;
                if (fh8VarI2.x != i) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                fh8VarI2.Q = z13 | z7;
                fh8VarI2.x = i;
            }
            fh8VarI2.z(uq8Var.T);
            str6 = uq8Var.Z;
            ii8 ii8Var9 = ni8Var.D;
            ni8.g(ii8Var9);
            ii8Var9.f1();
            boolean z14 = fh8VarI2.Q;
            if (fh8VarI2.G != str6) {
                z6 = true;
            } else {
                z6 = false;
            }
            fh8VarI2.Q = z14 | z6;
            fh8VarI2.G = str6;
            int i2 = uq8Var.b0;
            ii8 ii8Var10 = ni8Var.D;
            ni8.g(ii8Var10);
            ii8Var10.f1();
            fh8VarI2.Q |= fh8VarI2.I != i2;
            fh8VarI2.I = i2;
            if (!fh8VarI2.o()) {
                z9 = z;
            } else if (!z) {
                return fh8VarI2;
            }
            ec8 ec8Var5 = this.z;
            R(ec8Var5);
            ec8Var5.j2(fh8VarI2, z9);
            return fh8VarI2;
        }
        fh8VarI2 = new fh8(this.I, str7);
        if (uj8VarJ.i(sj8Var2)) {
            fh8VarI2.F(j(uj8VarJ));
        }
        if (uj8VarJ.i(sj8Var)) {
            fh8VarI2.I(strL1);
        }
        z = false;
        ni8Var = fh8VarI2.a;
        fh8VarI2.H(uq8Var.y);
        str = uq8Var.H;
        if (!TextUtils.isEmpty(str)) {
            fh8VarI2.K(str);
        }
        j = uq8Var.B;
        if (j != 0) {
            fh8VarI2.S(j);
        }
        str2 = uq8Var.z;
        if (!TextUtils.isEmpty(str2)) {
            fh8VarI2.O(str2);
        }
        fh8VarI2.Q(uq8Var.G);
        str3 = uq8Var.A;
        if (str3 != null) {
            fh8VarI2.R(str3);
        }
        fh8VarI2.a(uq8Var.C);
        fh8VarI2.d(uq8Var.E);
        str4 = uq8Var.D;
        if (!TextUtils.isEmpty(str4)) {
            fh8VarI2.v(str4);
        }
        ii8 ii8Var11 = ni8Var.D;
        ni8.g(ii8Var11);
        ii8Var11.f1();
        boolean z15 = fh8VarI2.Q;
        if (fh8VarI2.p != z8) {
            z2 = true;
        } else {
            z2 = false;
        }
        fh8VarI2.Q = z15 | z2;
        fh8VarI2.p = z8;
        Boolean bool2 = uq8Var.M;
        ii8 ii8Var12 = ni8Var.D;
        ni8.g(ii8Var12);
        ii8Var12.f1();
        fh8VarI2.Q |= !Objects.equals(fh8VarI2.q, bool2);
        fh8VarI2.q = bool2;
        fh8VarI2.c(uq8Var.N);
        String str10 = uq8Var.R;
        ii8 ii8Var13 = ni8Var.D;
        ni8.g(ii8Var13);
        ii8Var13.f1();
        fh8VarI2.Q |= !Objects.equals(fh8VarI2.t, str10);
        fh8VarI2.t = str10;
        sp8Var = sp8.y;
        if (b0().q1(null, xf8.L0)) {
            fh8VarI2.x(uq8Var.O);
        } else {
            if (b0().q1(null, xf8.K0)) {
                fh8VarI2.x(null);
            }
        }
        z3 = uq8Var.S;
        ii8 ii8Var14 = ni8Var.D;
        ni8.g(ii8Var14);
        ii8Var14.f1();
        boolean z16 = fh8VarI2.Q;
        if (fh8VarI2.u != z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        fh8VarI2.Q = z16 | z4;
        fh8VarI2.u = z3;
        str5 = uq8Var.Y;
        ii8 ii8Var15 = ni8Var.D;
        ni8.g(ii8Var15);
        ii8Var15.f1();
        boolean z17 = fh8VarI2.Q;
        if (fh8VarI2.C != str5) {
            z5 = true;
        } else {
            z5 = false;
        }
        fh8VarI2.Q = z17 | z5;
        fh8VarI2.C = str5;
        mq8.a();
        if (b0().q1(null, xf8.P0)) {
            i = uq8Var.W;
            ii8 ii8Var16 = ni8Var.D;
            ni8.g(ii8Var16);
            ii8Var16.f1();
            boolean z18 = fh8VarI2.Q;
            if (fh8VarI2.x != i) {
                z7 = true;
            } else {
                z7 = false;
            }
            fh8VarI2.Q = z18 | z7;
            fh8VarI2.x = i;
        }
        fh8VarI2.z(uq8Var.T);
        str6 = uq8Var.Z;
        ii8 ii8Var17 = ni8Var.D;
        ni8.g(ii8Var17);
        ii8Var17.f1();
        boolean z19 = fh8VarI2.Q;
        if (fh8VarI2.G != str6) {
            z6 = true;
        } else {
            z6 = false;
        }
        fh8VarI2.Q = z19 | z6;
        fh8VarI2.G = str6;
        int i3 = uq8Var.b0;
        ii8 ii8Var18 = ni8Var.D;
        ni8.g(ii8Var18);
        ii8Var18.f1();
        fh8VarI2.Q |= fh8VarI2.I != i3;
        fh8VarI2.I = i3;
        if (!fh8VarI2.o()) {
            z9 = z;
        } else if (!z) {
            return fh8VarI2;
        }
        ec8 ec8Var6 = this.z;
        R(ec8Var6);
        ec8Var6.j2(fh8VarI2, z9);
        return fh8VarI2;
    }

    public final uj8 a(String str) {
        uj8 uj8Var = uj8.c;
        z().f1();
        k0();
        HashMap map = this.Y;
        uj8 uj8VarZ1 = (uj8) map.get(str);
        if (uj8VarZ1 == null) {
            ec8 ec8Var = this.z;
            R(ec8Var);
            uj8VarZ1 = ec8Var.z1(str);
            if (uj8VarZ1 == null) {
                uj8VarZ1 = uj8.c;
            }
            z().f1();
            k0();
            map.put(str, uj8VarZ1);
            ec8 ec8Var2 = this.z;
            R(ec8Var2);
            ec8Var2.B1(str, uj8VarZ1);
        }
        return uj8VarZ1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    public final List a0(Bundle bundle, uq8 uq8Var) {
        SQLiteException e;
        int[] iArr;
        z().f1();
        mq8.a();
        qb8 qb8VarB0 = b0();
        String str = uq8Var.x;
        if (!qb8VarB0.q1(str, xf8.P0) || str == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    q().D.b("Uri sources and timestamps do not match");
                } else {
                    int i = 0;
                    while (i < intArray.length) {
                        ec8 ec8Var = this.z;
                        R(ec8Var);
                        ni8 ni8Var = (ni8) ((ko8) ec8Var).y;
                        int i2 = intArray[i];
                        long j = longArray[i];
                        lq7.i(str);
                        ec8Var.f1();
                        ec8Var.h1();
                        try {
                            iArr = intArray;
                            try {
                                int iDelete = ec8Var.V1().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i2), String.valueOf(j)});
                                yg8 yg8Var = ni8Var.C;
                                ni8.g(yg8Var);
                                a20 a20Var = yg8Var.L;
                                StringBuilder sb = new StringBuilder(String.valueOf(iDelete).length() + 46);
                                sb.append("Pruned ");
                                sb.append(iDelete);
                                sb.append(" trigger URIs. appId, source, timestamp");
                                a20Var.e(str, Integer.valueOf(i2), Long.valueOf(j), sb.toString());
                            } catch (SQLiteException e2) {
                                e = e2;
                                yg8 yg8Var2 = ni8Var.C;
                                ni8.g(yg8Var2);
                                yg8Var2.D.d(yg8.o1(str), e, "Error pruning trigger URIs. appId");
                            }
                        } catch (SQLiteException e3) {
                            e = e3;
                            iArr = intArray;
                        }
                        i++;
                        intArray = iArr;
                    }
                }
            }
        }
        ec8 ec8Var2 = this.z;
        R(ec8Var2);
        String str2 = uq8Var.x;
        lq7.i(str2);
        ec8Var2.f1();
        ec8Var2.h1();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = ec8Var2.V1().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str2}, null, null, "rowid", null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        arrayList.add(new ao8(cursorQuery.getLong(1), string, cursorQuery.getInt(2)));
                    } while (cursorQuery.moveToNext());
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (SQLiteException e4) {
            yg8 yg8Var3 = ((ni8) ((ko8) ec8Var2).y).C;
            ni8.g(yg8Var3);
            yg8Var3.D.d(yg8.o1(str2), e4, "Error querying trigger uris. appId");
            arrayList = Collections.EMPTY_LIST;
        }
        return arrayList;
    }

    public final long b() {
        h0().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        dn8 dn8Var = this.F;
        dn8Var.h1();
        dn8Var.f1();
        py6 py6Var = dn8Var.H;
        long jD = py6Var.d();
        if (jD == 0) {
            qp8 qp8Var = ((ni8) ((ko8) dn8Var).y).F;
            ni8.e(qp8Var);
            jD = ((long) qp8Var.d2().nextInt(86400000)) + 1;
            py6Var.h(jD);
        }
        return ((((jCurrentTimeMillis + jD) / 1000) / 60) / 60) / 24;
    }

    public final qb8 b0() {
        ni8 ni8Var = this.I;
        lq7.l(ni8Var);
        return ni8Var.A;
    }

    public final void c(String str, uc8 uc8Var) throws Throwable {
        ec8 ec8Var = this.z;
        R(ec8Var);
        fh8 fh8VarI2 = ec8Var.i2(str);
        if (fh8VarI2 != null) {
            ni8 ni8Var = fh8VarI2.a;
            if (!TextUtils.isEmpty(fh8VarI2.N())) {
                Boolean boolN = N(fh8VarI2);
                if (boolN == null) {
                    if (!"_ui".equals(uc8Var.x)) {
                        q().G.c(yg8.o1(str), "Could not find package. appId");
                    }
                } else if (!boolN.booleanValue()) {
                    q().D.c(yg8.o1(str), "App version does not match; dropping event. appId");
                    return;
                }
                String strG = fh8VarI2.G();
                String strN = fh8VarI2.N();
                long jP = fh8VarI2.P();
                ii8 ii8Var = ni8Var.D;
                ni8.g(ii8Var);
                ii8Var.f1();
                String str2 = fh8VarI2.l;
                ii8 ii8Var2 = ni8Var.D;
                ni8.g(ii8Var2);
                ii8Var2.f1();
                long j = fh8VarI2.m;
                ii8 ii8Var3 = ni8Var.D;
                ni8.g(ii8Var3);
                ii8Var3.f1();
                long j2 = fh8VarI2.n;
                ii8 ii8Var4 = ni8Var.D;
                ni8.g(ii8Var4);
                ii8Var4.f1();
                boolean z = fh8VarI2.o;
                String strJ = fh8VarI2.J();
                ii8 ii8Var5 = ni8Var.D;
                ni8.g(ii8Var5);
                ii8Var5.f1();
                boolean z2 = fh8VarI2.p;
                Boolean boolW = fh8VarI2.w();
                long jB = fh8VarI2.b();
                ii8 ii8Var6 = ni8Var.D;
                ni8.g(ii8Var6);
                ii8Var6.f1();
                ArrayList arrayList = fh8VarI2.s;
                String strG2 = a(str).g();
                boolean zY = fh8VarI2.y();
                ii8 ii8Var7 = ni8Var.D;
                ni8.g(ii8Var7);
                ii8Var7.f1();
                long j3 = fh8VarI2.v;
                int i = a(str).b;
                String str3 = n0(str).b;
                ii8 ii8Var8 = ni8Var.D;
                ni8.g(ii8Var8);
                ii8Var8.f1();
                int i2 = fh8VarI2.x;
                ii8 ii8Var9 = ni8Var.D;
                ni8.g(ii8Var9);
                ii8Var9.f1();
                d(uc8Var, new uq8(str, strG, strN, jP, str2, j, j2, null, z, false, strJ, 0L, 0, z2, false, boolW, jB, arrayList, strG2, "", null, zY, j3, i, str3, i2, fh8VarI2.B, fh8VarI2.C(), fh8VarI2.s(), 0L, fh8VarI2.t()));
                return;
            }
        }
        q().K.c(str, "No app data available; dropping event");
    }

    public final ai8 c0() {
        ai8 ai8Var = this.x;
        R(ai8Var);
        return ai8Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0097 */
    /* JADX WARN: Code duplicated, block: B:40:0x010d */
    /* JADX WARN: Code duplicated, block: B:47:? */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0080: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:129), block:B:18:0x0080 */
    public final void d(uc8 uc8Var, uq8 uq8Var) throws Throwable {
        Throwable th;
        SQLiteException e;
        Cursor cursorRawQuery;
        Cursor cursor;
        Bundle bundleN1;
        String str = uq8Var.x;
        lq7.i(str);
        qp1 qp1VarC = qp1.c(uc8Var);
        Bundle bundle = (Bundle) qp1VarC.e;
        qp8 qp8VarJ0 = j0();
        ec8 ec8Var = this.z;
        R(ec8Var);
        ni8 ni8Var = (ni8) ((ko8) ec8Var).y;
        ec8Var.f1();
        ec8Var.h1();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = ec8Var.V1().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        try {
                            zh8 zh8Var = (zh8) ((yh8) dh8.T1(zh8.y(), cursorRawQuery.getBlob(0))).d();
                            ((eo8) ec8Var).z.i0();
                            bundleN1 = dh8.n1(zh8Var.o());
                            cursorRawQuery.close();
                        } catch (IOException e2) {
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.D.d(yg8.o1(str), e2, "Failed to retrieve default event parameters. appId");
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            bundleN1 = null;
                        }
                    } else {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.L.b("Default event parameters not found");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        bundleN1 = null;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    yg8 yg8Var3 = ni8Var.C;
                    ni8.g(yg8Var3);
                    yg8Var3.D.c(e, "Error selecting default event parameters");
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                throw th;
            }
            cursor2.close();
            throw th;
        }
        qp8VarJ0.r1(bundle, bundleN1);
        qp8 qp8VarJ1 = j0();
        qb8 qb8VarB0 = b0();
        qb8VarB0.getClass();
        qp8VarJ1.p1(qp1VarC, Math.max(Math.min(qb8VarB0.o1(str, xf8.X), 100), 25));
        uc8 uc8VarE = qp1VarC.e();
        if (!b0().q1(null, xf8.f1) && "_cmp".equals(uc8VarE.x)) {
            sc8 sc8Var = uc8VarE.y;
            if ("referrer API v2".equals(sc8Var.x.getString("_cis"))) {
                String string = sc8Var.x.getString("gclid");
                if (!TextUtils.isEmpty(string)) {
                    T(new kp8(uc8VarE.A, string, "_lgclid", "auto"), uq8Var);
                }
            }
        }
        e(uc8VarE, uq8Var);
    }

    public final Context d0() {
        return this.I.x;
    }

    public final void e(uc8 uc8Var, uq8 uq8Var) {
        uc8 uc8Var2;
        List listH2;
        ni8 ni8Var;
        List listH3;
        List<hb8> listH4;
        String str;
        lq7.l(uq8Var);
        String str2 = uq8Var.x;
        lq7.i(str2);
        z().f1();
        k0();
        long j = uc8Var.A;
        qp1 qp1VarC = qp1.c(uc8Var);
        z().f1();
        qp8.X1((this.c0 == null || (str = this.d0) == null || !str.equals(str2)) ? null : this.c0, (Bundle) qp1VarC.e, false);
        uc8 uc8VarE = qp1VarC.e();
        i0();
        if (TextUtils.isEmpty(uq8Var.y)) {
            return;
        }
        if (!uq8Var.E) {
            Z(uq8Var);
            return;
        }
        List list = uq8Var.O;
        if (list != null) {
            String str3 = uc8VarE.x;
            if (!list.contains(str3)) {
                q().K.e(str2, uc8VarE.x, uc8VarE.z, "Dropping non-safelisted event. appId, event name, origin");
                return;
            } else {
                Bundle bundleF = uc8VarE.y.f();
                bundleF.putLong("ga_safelisted", 1L);
                uc8Var2 = new uc8(str3, new sc8(bundleF), uc8VarE.z, uc8VarE.A);
            }
        } else {
            uc8Var2 = uc8VarE;
        }
        ec8 ec8Var = this.z;
        R(ec8Var);
        ec8Var.S1();
        try {
            String str4 = uc8Var2.x;
            if ("_s".equals(str4)) {
                ec8 ec8Var2 = this.z;
                R(ec8Var2);
                if (!ec8Var2.v1(str2, "_s") && uc8Var2.y.x.getLong("_sid") != 0) {
                    ec8 ec8Var3 = this.z;
                    R(ec8Var3);
                    if (ec8Var3.v1(str2, "_f")) {
                        ec8 ec8Var4 = this.z;
                        R(ec8Var4);
                        ec8Var4.y1(str2, null, "_sid", f(str2, uc8Var2));
                    } else {
                        ec8 ec8Var5 = this.z;
                        R(ec8Var5);
                        if (ec8Var5.v1(str2, "_v")) {
                            ec8 ec8Var6 = this.z;
                            R(ec8Var6);
                            ec8Var6.y1(str2, null, "_sid", f(str2, uc8Var2));
                        } else {
                            ec8 ec8Var7 = this.z;
                            R(ec8Var7);
                            h0().getClass();
                            ec8Var7.y1(str2, Long.valueOf(System.currentTimeMillis() - 15000), "_sid", f(str2, uc8Var2));
                        }
                    }
                }
            }
            ec8 ec8Var8 = this.z;
            R(ec8Var8);
            lq7.i(str2);
            ec8Var8.f1();
            ec8Var8.h1();
            if (j < 0) {
                yg8 yg8Var = ((ni8) ((ko8) ec8Var8).y).C;
                ni8.g(yg8Var);
                yg8Var.G.d(yg8.o1(str2), Long.valueOf(j), "Invalid time querying timed out conditional properties");
                listH2 = Collections.EMPTY_LIST;
            } else {
                listH2 = ec8Var8.h2("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
            }
            Iterator it = listH2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                ni8Var = this.I;
                if (!zHasNext) {
                    break;
                }
                hb8 hb8Var = (hb8) it.next();
                if (hb8Var != null) {
                    q().L.e(hb8Var.x, ni8Var.G.c(hb8Var.z.y), hb8Var.z.b(), "User property timed out");
                    uc8 uc8Var3 = hb8Var.D;
                    if (uc8Var3 != null) {
                        g(new uc8(uc8Var3, j), uq8Var);
                    }
                    ec8 ec8Var9 = this.z;
                    R(ec8Var9);
                    ec8Var9.f2(str2, hb8Var.z.y);
                }
            }
            ec8 ec8Var10 = this.z;
            R(ec8Var10);
            lq7.i(str2);
            ec8Var10.f1();
            ec8Var10.h1();
            if (j < 0) {
                yg8 yg8Var2 = ((ni8) ((ko8) ec8Var10).y).C;
                ni8.g(yg8Var2);
                yg8Var2.G.d(yg8.o1(str2), Long.valueOf(j), "Invalid time querying expired conditional properties");
                listH3 = Collections.EMPTY_LIST;
            } else {
                listH3 = ec8Var10.h2("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
            }
            ArrayList arrayList = new ArrayList(listH3.size());
            Iterator it2 = listH3.iterator();
            while (it2.hasNext()) {
                hb8 hb8Var2 = (hb8) it2.next();
                if (hb8Var2 != null) {
                    Iterator it3 = it2;
                    q().L.e(hb8Var2.x, ni8Var.G.c(hb8Var2.z.y), hb8Var2.z.b(), "User property expired");
                    ec8 ec8Var11 = this.z;
                    R(ec8Var11);
                    ec8Var11.Y1(str2, hb8Var2.z.y);
                    uc8 uc8Var4 = hb8Var2.H;
                    if (uc8Var4 != null) {
                        arrayList.add(uc8Var4);
                    }
                    ec8 ec8Var12 = this.z;
                    R(ec8Var12);
                    ec8Var12.f2(str2, hb8Var2.z.y);
                    it2 = it3;
                }
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                g(new uc8((uc8) it4.next(), j), uq8Var);
            }
            ec8 ec8Var13 = this.z;
            R(ec8Var13);
            lq7.i(str2);
            lq7.i(str4);
            ec8Var13.f1();
            ec8Var13.h1();
            if (j < 0) {
                ni8 ni8Var2 = (ni8) ((ko8) ec8Var13).y;
                yg8 yg8Var3 = ni8Var2.C;
                ni8.g(yg8Var3);
                yg8Var3.G.e(yg8.o1(str2), ni8Var2.G.a(str4), Long.valueOf(j), "Invalid time querying triggered conditional properties");
                listH4 = Collections.EMPTY_LIST;
            } else {
                listH4 = ec8Var13.h2("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j)});
            }
            ArrayList arrayList2 = new ArrayList(listH4.size());
            for (hb8 hb8Var3 : listH4) {
                if (hb8Var3 != null) {
                    kp8 kp8Var = hb8Var3.z;
                    String str5 = hb8Var3.x;
                    lq7.l(str5);
                    String str6 = hb8Var3.y;
                    String str7 = kp8Var.y;
                    Object objB = kp8Var.b();
                    lq7.l(objB);
                    mp8 mp8Var = new mp8(str5, str6, str7, j, objB);
                    Object obj = mp8Var.e;
                    String str8 = mp8Var.c;
                    ec8 ec8Var14 = this.z;
                    R(ec8Var14);
                    if (ec8Var14.Z1(mp8Var)) {
                        q().L.e(hb8Var3.x, ni8Var.G.c(str8), obj, "User property triggered");
                    } else {
                        q().D.e(yg8.o1(hb8Var3.x), ni8Var.G.c(str8), obj, "Too many active user properties, ignoring");
                    }
                    uc8 uc8Var5 = hb8Var3.F;
                    if (uc8Var5 != null) {
                        arrayList2.add(uc8Var5);
                    }
                    hb8Var3.z = new kp8(mp8Var);
                    hb8Var3.B = true;
                    ec8 ec8Var15 = this.z;
                    R(ec8Var15);
                    ec8Var15.d2(hb8Var3);
                }
            }
            g(uc8Var2, uq8Var);
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                g(new uc8((uc8) it5.next(), j), uq8Var);
            }
            ec8 ec8Var16 = this.z;
            R(ec8Var16);
            ec8Var16.T1();
        } finally {
            ec8 ec8Var17 = this.z;
            R(ec8Var17);
            ec8Var17.U1();
        }
    }

    public final ec8 e0() {
        ec8 ec8Var = this.z;
        R(ec8Var);
        return ec8Var;
    }

    public final Bundle f(String str, uc8 uc8Var) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", uc8Var.y.x.getLong("_sid"));
        ec8 ec8Var = this.z;
        R(ec8Var);
        mp8 mp8VarA2 = ec8Var.a2(str, "_sno");
        if (mp8VarA2 != null) {
            Object obj = mp8VarA2.e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    public final ih8 f0() {
        ih8 ih8Var = this.A;
        if (ih8Var != null) {
            return ih8Var;
        }
        a66.m("Network broadcast receiver not created");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x03e5 */
    /* JADX WARN: Code duplicated, block: B:106:0x03ea */
    /* JADX WARN: Code duplicated, block: B:108:0x040a */
    /* JADX WARN: Code duplicated, block: B:109:0x040c */
    /* JADX WARN: Code duplicated, block: B:111:0x0426 */
    /* JADX WARN: Code duplicated, block: B:113:0x042c */
    /* JADX WARN: Code duplicated, block: B:117:0x0462 */
    /* JADX WARN: Code duplicated, block: B:119:0x0480 */
    /* JADX WARN: Code duplicated, block: B:121:0x0484 */
    /* JADX WARN: Code duplicated, block: B:126:0x04c1 */
    /* JADX WARN: Code duplicated, block: B:133:0x04ed */
    /* JADX WARN: Code duplicated, block: B:150:0x057a */
    /* JADX WARN: Code duplicated, block: B:153:0x05be */
    /* JADX WARN: Code duplicated, block: B:162:0x0659 */
    /* JADX WARN: Code duplicated, block: B:165:0x0695 */
    /* JADX WARN: Code duplicated, block: B:168:0x069e */
    /* JADX WARN: Code duplicated, block: B:169:0x06a4 */
    /* JADX WARN: Code duplicated, block: B:172:0x06ac */
    /* JADX WARN: Code duplicated, block: B:173:0x06b2 */
    /* JADX WARN: Code duplicated, block: B:176:0x06ba */
    /* JADX WARN: Code duplicated, block: B:177:0x06c0 */
    /* JADX WARN: Code duplicated, block: B:180:0x06c9 */
    /* JADX WARN: Code duplicated, block: B:182:0x06d5 */
    /* JADX WARN: Code duplicated, block: B:185:0x06e1 */
    /* JADX WARN: Code duplicated, block: B:186:0x06e7 */
    /* JADX WARN: Code duplicated, block: B:190:0x071a */
    /* JADX WARN: Code duplicated, block: B:192:0x0723 */
    /* JADX WARN: Code duplicated, block: B:199:0x0742 */
    /* JADX WARN: Code duplicated, block: B:200:0x0744 */
    /* JADX WARN: Code duplicated, block: B:203:0x074c */
    /* JADX WARN: Code duplicated, block: B:204:0x074e */
    /* JADX WARN: Code duplicated, block: B:206:0x0758 */
    /* JADX WARN: Code duplicated, block: B:207:0x075a */
    /* JADX WARN: Code duplicated, block: B:210:0x0766 */
    /* JADX WARN: Code duplicated, block: B:211:0x0768 */
    /* JADX WARN: Code duplicated, block: B:214:0x0774 */
    /* JADX WARN: Code duplicated, block: B:215:0x0776 */
    /* JADX WARN: Code duplicated, block: B:218:0x0782 */
    /* JADX WARN: Code duplicated, block: B:219:0x0784 */
    /* JADX WARN: Code duplicated, block: B:222:0x0790 */
    /* JADX WARN: Code duplicated, block: B:223:0x0792 */
    /* JADX WARN: Code duplicated, block: B:226:0x079c */
    /* JADX WARN: Code duplicated, block: B:227:0x079e */
    /* JADX WARN: Code duplicated, block: B:230:0x07aa */
    /* JADX WARN: Code duplicated, block: B:231:0x07ac */
    /* JADX WARN: Code duplicated, block: B:233:0x07ba */
    /* JADX WARN: Code duplicated, block: B:236:0x07c0 */
    /* JADX WARN: Code duplicated, block: B:239:0x07ea */
    /* JADX WARN: Code duplicated, block: B:240:0x07ed */
    /* JADX WARN: Code duplicated, block: B:244:0x07f9 */
    /* JADX WARN: Code duplicated, block: B:266:0x0890 */
    /* JADX WARN: Code duplicated, block: B:269:0x08a0 */
    /* JADX WARN: Code duplicated, block: B:272:0x08b7 */
    /* JADX WARN: Code duplicated, block: B:300:0x0971 */
    /* JADX WARN: Code duplicated, block: B:303:0x09b6 */
    /* JADX WARN: Code duplicated, block: B:305:0x09c0 */
    /* JADX WARN: Code duplicated, block: B:306:0x09c1 */
    /* JADX WARN: Code duplicated, block: B:310:0x09d6 */
    /* JADX WARN: Code duplicated, block: B:314:0x09f6 */
    /* JADX WARN: Code duplicated, block: B:319:0x0a3c */
    /* JADX WARN: Code duplicated, block: B:322:0x0a47 */
    /* JADX WARN: Code duplicated, block: B:327:0x0a65 */
    /* JADX WARN: Code duplicated, block: B:331:0x0a7e */
    /* JADX WARN: Code duplicated, block: B:333:0x0ac8 */
    /* JADX WARN: Code duplicated, block: B:335:0x0ada */
    /* JADX WARN: Code duplicated, block: B:337:0x0ae4 */
    /* JADX WARN: Code duplicated, block: B:338:0x0ae9 */
    /* JADX WARN: Code duplicated, block: B:341:0x0b09 */
    /* JADX WARN: Code duplicated, block: B:343:0x0b14 */
    /* JADX WARN: Code duplicated, block: B:350:0x0b84 */
    /* JADX WARN: Code duplicated, block: B:355:0x0bbc */
    /* JADX WARN: Code duplicated, block: B:358:0x0bce */
    /* JADX WARN: Code duplicated, block: B:362:0x0c2c */
    /* JADX WARN: Code duplicated, block: B:366:0x0c44 */
    /* JADX WARN: Code duplicated, block: B:382:0x0519 */
    /* JADX WARN: Code duplicated, block: B:410:0x0b16 */
    /* JADX WARN: Code duplicated, block: B:412:0x0b92 */
    /* JADX WARN: Code duplicated, block: B:413:0x0b90 */
    /* JADX WARN: Code duplicated, block: B:414:? */
    /* JADX WARN: Code duplicated, block: B:416:0x03a6 */
    /* JADX WARN: Code duplicated, block: B:417:0x039e */
    /* JADX WARN: Code duplicated, block: B:78:0x02a2 */
    /* JADX WARN: Code duplicated, block: B:90:0x0368 */
    /* JADX WARN: Code duplicated, block: B:93:0x0379 */
    /* JADX WARN: Code duplicated, block: B:95:0x037e */
    /* JADX WARN: Code duplicated, block: B:98:0x0390 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v22, types: [long] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v25, types: [fp8] */
    /* JADX WARN: Type inference failed for: r5v43 */
    public final void g(uc8 uc8Var, uq8 uq8Var) throws Throwable {
        Throwable th;
        fp8 fp8Var;
        String str;
        String str2;
        String str3;
        long jRound;
        String str4;
        ec8 ec8VarE0;
        int iO1;
        mp8 mp8Var;
        boolean zE2;
        boolean zEquals;
        Iterator<String> it;
        long length;
        Object objB;
        String str5;
        yb8 yb8VarL2;
        long jIntValue;
        String str6;
        Bundle bundleF;
        ec8 ec8VarE1;
        long jDelete;
        ni8 ni8Var;
        x71 x71Var;
        String str7;
        rc8 rc8VarE1;
        rc8 rc8VarA;
        x71 x71Var2;
        oi8 oi8VarT;
        String str8;
        String str9;
        String str10;
        long j;
        String str11;
        String str12;
        String str13;
        uj8 uj8VarJ;
        boolean zQ1;
        sj8 sj8Var;
        long j2;
        dh8 dh8VarI0;
        yj8 yj8VarA;
        Map mapB;
        String str14;
        ArrayList arrayList;
        uj8 uj8VarJ2;
        fp8 fp8Var2;
        fh8 fh8VarI2;
        int i;
        List listB2;
        int i2;
        ec8 ec8VarE2;
        long jR1;
        ContentValues contentValues;
        ec8 ec8VarE3;
        Iterator<String> it2;
        boolean zW1;
        int i3;
        String str15;
        ContentValues contentValues2;
        String str16;
        dh8 dh8VarI1;
        long jR2;
        fp8 fp8Var3;
        fh8 fh8VarI3;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        long jW1;
        qb8 qb8VarB0;
        wf8 wf8Var;
        Object obj;
        mp8 mp8VarA2;
        Object obj2;
        long jMax;
        long jIntValue2;
        String str17 = "events";
        lq7.l(uq8Var);
        boolean z9 = uq8Var.K;
        long j4 = uq8Var.N;
        long j5 = uq8Var.C;
        String str18 = uq8Var.P;
        long j6 = uq8Var.B;
        long j7 = uq8Var.G;
        String str19 = uq8Var.R;
        String str20 = uq8Var.z;
        String str21 = uq8Var.A;
        long j8 = j5;
        boolean z10 = uq8Var.E;
        String str22 = uq8Var.x;
        lq7.i(str22);
        long jNanoTime = System.nanoTime();
        z().f1();
        k0();
        i0();
        String str23 = uq8Var.y;
        if (TextUtils.isEmpty(str23)) {
            return;
        }
        if (!z10) {
            Z(uq8Var);
            return;
        }
        ai8 ai8VarC0 = c0();
        String str24 = uc8Var.x;
        boolean zV1 = ai8VarC0.v1(str22, str24);
        ni8 ni8Var2 = this.I;
        d66 d66Var = this.g0;
        if (zV1) {
            q().l1().d(yg8.o1(str22), ni8Var2.h().a(str24), "Dropping blocked event. appId");
            if (!"1".equals(c0().S(str22, "measurement.upload.blacklist_internal")) && !"1".equals(c0().S(str22, "measurement.upload.blacklist_public"))) {
                if ("_err".equals(str24)) {
                    return;
                }
                j0();
                qp8.w1(d66Var, str22, 11, "_ev", str24, 0);
                return;
            }
            fh8 fh8VarI4 = e0().i2(str22);
            if (fh8VarI4 != null) {
                ni8 ni8Var3 = fh8VarI4.a;
                ii8 ii8Var = ni8Var3.D;
                ni8.g(ii8Var);
                ii8Var.f1();
                long j9 = fh8VarI4.S;
                ii8 ii8Var2 = ni8Var3.D;
                ni8.g(ii8Var2);
                ii8Var2.f1();
                long jMax2 = Math.max(j9, fh8VarI4.R);
                h0().getClass();
                long jAbs = Math.abs(System.currentTimeMillis() - jMax2);
                b0();
                if (jAbs > ((Long) xf8.N.a(null)).longValue()) {
                    q().m1().b("Fetching config for blocked app");
                    v(fh8VarI4);
                    return;
                }
                return;
            }
            return;
        }
        qp1 qp1VarC = qp1.c(uc8Var);
        qp8 qp8VarJ0 = j0();
        qb8 qb8VarB1 = b0();
        qb8VarB1.getClass();
        qp8VarJ0.p1(qp1VarC, Math.max(Math.min(qb8VarB1.o1(str22, xf8.X), 100), 25));
        int iMax = Math.max(Math.min(b0().o1(str22, xf8.g0), 35), 10);
        Bundle bundle = (Bundle) qp1VarC.e;
        for (String str25 : new TreeSet(bundle.keySet())) {
            if ("items".equals(str25)) {
                j0().q1(bundle.getParcelableArray(str25), iMax);
            }
        }
        uc8 uc8VarE = qp1VarC.e();
        sc8 sc8Var = uc8VarE.y;
        String str26 = uc8VarE.x;
        if (Log.isLoggable(q().q1(), 2)) {
            q().n1().c(ni8Var2.h().d(uc8VarE), "Logging event");
        }
        e0().S1();
        try {
            Z(uq8Var);
            boolean z11 = "ecommerce_purchase".equals(str26) || "purchase".equals(str26) || "refund".equals(str26);
            if (!"_iap".equals(str26)) {
                if (z11) {
                    z11 = true;
                } else {
                    str3 = str21;
                    str17 = "events";
                    str = str19;
                    str4 = str22;
                    str2 = str20;
                }
                zE2 = qp8.e2(str26);
                zEquals = "_err".equals(str26);
                j0();
                if (sc8Var == null) {
                    length = 0;
                } else {
                    it = sc8Var.x.keySet().iterator();
                    length = 0;
                    while (it.hasNext()) {
                        objB = sc8Var.b(it.next());
                        if (objB instanceof Parcelable[]) {
                            length += (long) ((Parcelable[]) objB).length;
                        }
                    }
                }
                str5 = str4;
                yb8VarL2 = e0().l2(b(), str5, length + 1, true, zE2, false, zEquals, false, false, false);
                long j10 = yb8VarL2.b;
                b0();
                jIntValue = j10 - ((long) ((Integer) xf8.l.a(null)).intValue());
                if (jIntValue > 0) {
                    if (jIntValue % 1000 == 1) {
                        q().k1().d(yg8.o1(str5), Long.valueOf(yb8VarL2.b), "Data loss. Too many events logged. appId, count");
                    }
                    e0().T1();
                } else {
                    if (zE2) {
                        long j11 = yb8VarL2.a;
                        b0();
                        jIntValue2 = j11 - ((long) ((Integer) xf8.n.a(null)).intValue());
                        if (jIntValue2 > 0) {
                            if (jIntValue2 % 1000 == 1) {
                                q().k1().d(yg8.o1(str5), Long.valueOf(yb8VarL2.a), "Data loss. Too many public events logged. appId, count");
                            }
                            j0();
                            qp8.w1(d66Var, str5, 16, "_ev", uc8VarE.x, 0);
                            e0().T1();
                        }
                    }
                    str6 = str5;
                    if (zEquals) {
                        jMax = yb8VarL2.d - ((long) Math.max(0, Math.min(1000000, b0().o1(str6, xf8.m))));
                        if (jMax > 0) {
                            if (jMax == 1) {
                                q().k1().d(yg8.o1(str6), Long.valueOf(yb8VarL2.d), "Too many error events logged. appId, count");
                            }
                            e0().T1();
                        }
                    }
                    bundleF = sc8Var.f();
                    qp8 qp8VarJ1 = j0();
                    String str27 = uc8VarE.z;
                    qp8VarJ1.v1(bundleF, "_o", str27);
                    if (j0().G1(str6, uq8Var.Y)) {
                        j0().v1(bundleF, "_dbg", 1L);
                        j0().v1(bundleF, "_r", 1L);
                    }
                    if ("_s".equals(str26) && (mp8VarA2 = e0().a2(str6, "_sno")) != null) {
                        obj2 = mp8VarA2.e;
                        if (obj2 instanceof Long) {
                            j0().v1(bundleF, "_sno", obj2);
                        }
                    }
                    if (b0().q1(null, xf8.X0) && Objects.equals(str27, "am") && str26.equals("_ai")) {
                        obj = bundleF.get("value");
                        if (obj instanceof String) {
                            try {
                                double d = Double.parseDouble((String) obj);
                                bundleF.remove("value");
                                bundleF.putDouble("value", d);
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                    ec8VarE1 = e0();
                    lq7.i(str6);
                    ec8VarE1.f1();
                    ec8VarE1.h1();
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        jDelete = ec8VarE1.V1().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str6, String.valueOf(Math.max(0, Math.min(1000000, ((ni8) ((ko8) ec8VarE1).y).A.o1(str6, xf8.q))))});
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                ai8 ai8VarC1 = fp8Var2.c0();
                                                String str28 = (String) x71Var2.d;
                                                zW1 = ai8VarC1.w1(str28, (String) x71Var2.e);
                                                yb8 yb8VarK2 = fp8Var2.e0().k2(fp8Var2.b(), str28, false, false, false, false);
                                                if (zW1) {
                                                    i3 = i;
                                                    break;
                                                } else {
                                                    i3 = i;
                                                    break;
                                                }
                                            }
                                            if ("_r".equals(it2.next())) {
                                            }
                                            i3 = 1;
                                            break;
                                        }
                                    } catch (SQLiteException e) {
                                        ((ni8) ((ko8) ec8VarE1).y).q().k1().d(yg8.o1(str6), e, "Error deleting over the limit events. appId");
                                        jDelete = 0;
                                    }
                                    try {
                                        if (mapB != null || mapB.isEmpty()) {
                                            str14 = str9;
                                        } else {
                                            arrayList = new ArrayList();
                                            int iIntValue = ((Integer) xf8.f0.a(null)).intValue();
                                            Iterator it3 = mapB.entrySet().iterator();
                                            while (true) {
                                                if (!it3.hasNext()) {
                                                    str14 = str9;
                                                    break;
                                                }
                                                Map.Entry entry = (Map.Entry) it3.next();
                                                Iterator it4 = it3;
                                                str14 = str9;
                                                if (((String) entry.getKey()).startsWith("measurement.id.")) {
                                                    try {
                                                        int i4 = Integer.parseInt((String) entry.getValue());
                                                        if (i4 != 0) {
                                                            arrayList.add(Integer.valueOf(i4));
                                                            if (arrayList.size() >= iIntValue) {
                                                                ((ni8) ((ko8) dh8VarI0).y).q().l1().c(Integer.valueOf(arrayList.size()), "Too many experiment IDs. Number of IDs");
                                                                break;
                                                            }
                                                            continue;
                                                        } else {
                                                            continue;
                                                        }
                                                    } catch (NumberFormatException e2) {
                                                        ((ni8) ((ko8) dh8VarI0).y).q().l1().c(e2, "Experiment ID NumberFormatException");
                                                    }
                                                }
                                                it3 = it4;
                                                str9 = str14;
                                            }
                                            if (arrayList.isEmpty()) {
                                            }
                                            if (arrayList != null) {
                                                oi8VarT.O(arrayList);
                                            }
                                            if (b0().q1(null, xf8.a1)) {
                                                oi8VarT.D();
                                            }
                                            uj8VarJ2 = a(str6).j(uj8.c(100, str18));
                                            try {
                                                if (uj8VarJ2.i(sj8Var) || !z9) {
                                                    str12 = str12;
                                                } else {
                                                    dn8 dn8Var = this.F;
                                                    dn8Var.getClass();
                                                    Pair pairK1 = uj8VarJ2.i(sj8Var) ? dn8Var.k1(str6) : new Pair("", Boolean.FALSE);
                                                    if (TextUtils.isEmpty((CharSequence) pairK1.first)) {
                                                        str12 = str12;
                                                    } else {
                                                        oi8VarT.t((String) pairK1.first);
                                                        Object obj3 = pairK1.second;
                                                        if (obj3 != null) {
                                                            oi8VarT.u(((Boolean) obj3).booleanValue());
                                                        }
                                                        if (((String) x71Var2.e).equals("_fx") || ((String) pairK1.first).equals("00000000-0000-0000-0000-000000000000") || (fh8VarI3 = e0().i2(str6)) == null) {
                                                            str12 = str12;
                                                        } else {
                                                            ii8 ii8Var3 = fh8VarI3.a.D;
                                                            ni8.g(ii8Var3);
                                                            ii8Var3.f1();
                                                            if (fh8VarI3.y) {
                                                                p(str6, false, null, null);
                                                                Bundle bundle2 = new Bundle();
                                                                ii8 ii8Var4 = fh8VarI3.a.D;
                                                                ni8.g(ii8Var4);
                                                                ii8Var4.f1();
                                                                Long l = fh8VarI3.z;
                                                                if (l != null) {
                                                                    bundle2.putLong("_pfo", Math.max(0L, l.longValue()));
                                                                }
                                                                ii8 ii8Var5 = fh8VarI3.a.D;
                                                                ni8.g(ii8Var5);
                                                                ii8Var5.f1();
                                                                Long l2 = fh8VarI3.A;
                                                                if (l2 != null) {
                                                                    bundle2.putLong("_uwa", l2.longValue());
                                                                }
                                                                bundle2.putLong("_r", 1L);
                                                                d66Var.b(str6, "_fx", bundle2);
                                                            } else {
                                                                str12 = str12;
                                                            }
                                                        }
                                                    }
                                                }
                                                ni8Var2.k().i1();
                                                String str29 = Build.MODEL;
                                                oi8VarT.k();
                                                ni8Var2.k().i1();
                                                String str30 = Build.VERSION.RELEASE;
                                                oi8VarT.b();
                                                ((qi8) ((xl8) oi8VarT).y).n0(str30);
                                                oi8VarT.m((int) ni8Var2.k().k1());
                                                oi8VarT.l(ni8Var2.k().l1());
                                                fp8Var2 = uq8Var.T;
                                                oi8VarT.T(fp8Var2);
                                                if (ni8Var2.a()) {
                                                    oi8VarT.o();
                                                    if (!TextUtils.isEmpty(null)) {
                                                        oi8VarT.b();
                                                        ((qi8) ((xl8) oi8VarT).y).Q0(null);
                                                        throw null;
                                                    }
                                                }
                                                fh8VarI2 = e0().i2(str6);
                                                try {
                                                    if (fh8VarI2 == null) {
                                                        fh8VarI2 = new fh8(ni8Var2, str6);
                                                        fp8Var3 = this;
                                                        fh8VarI2.F(fp8Var3.j(uj8VarJ2));
                                                        fh8VarI2.K(uq8Var.H);
                                                        fh8VarI2.H(str12);
                                                        if (uj8VarJ2.i(sj8Var)) {
                                                            fh8VarI2.I(fp8Var3.F.l1(str6, z9));
                                                        }
                                                        fh8VarI2.e(0L);
                                                        fh8VarI2.L(0L);
                                                        fh8VarI2.M(0L);
                                                        fh8VarI2.O(str14);
                                                        fh8VarI2.Q(j2);
                                                        fh8VarI2.R(str11);
                                                        fh8VarI2.S(j6);
                                                        fh8VarI2.a(j8);
                                                        fh8VarI2.d(z10);
                                                        fh8VarI2.c(j4);
                                                        i = 0;
                                                        fp8Var3.e0().j2(fh8VarI2, false);
                                                        fp8Var2 = fp8Var3;
                                                    } else {
                                                        i = 0;
                                                        fp8Var2 = this;
                                                    }
                                                    if (uj8VarJ2.i(sj8.z) && !TextUtils.isEmpty(fh8VarI2.E())) {
                                                        String strE = fh8VarI2.E();
                                                        lq7.l(strE);
                                                        oi8VarT.v(strE);
                                                    }
                                                    if (!TextUtils.isEmpty(fh8VarI2.J())) {
                                                        String strJ = fh8VarI2.J();
                                                        lq7.l(strJ);
                                                        oi8VarT.L(strJ);
                                                    }
                                                    listB2 = fp8Var2.e0().b2(str6);
                                                    i2 = i;
                                                    while (i2 < listB2.size()) {
                                                        aj8 aj8VarZ = bj8.z();
                                                        String str31 = ((mp8) listB2.get(i2)).c;
                                                        aj8VarZ.b();
                                                        ((bj8) ((xl8) aj8VarZ).y).B(str31);
                                                        long j12 = ((mp8) listB2.get(i2)).d;
                                                        aj8VarZ.b();
                                                        ((bj8) ((xl8) aj8VarZ).y).A(j12);
                                                        fp8Var2.i0().F1(aj8VarZ, ((mp8) listB2.get(i2)).e);
                                                        oi8VarT.a0(aj8VarZ);
                                                        if ("_sid".equals(((mp8) listB2.get(i2)).c)) {
                                                            ii8 ii8Var6 = fh8VarI2.a.D;
                                                            ni8.g(ii8Var6);
                                                            ii8Var6.f1();
                                                            if (fh8VarI2.w != 0) {
                                                                dh8VarI1 = fp8Var2.i0();
                                                                if (TextUtils.isEmpty(str13)) {
                                                                    str16 = str13;
                                                                    jR2 = 0;
                                                                } else {
                                                                    str16 = str13;
                                                                    jR2 = dh8VarI1.R1(str16.getBytes(Charset.forName("UTF-8")));
                                                                }
                                                                ii8 ii8Var7 = fh8VarI2.a.D;
                                                                ni8.g(ii8Var7);
                                                                ii8Var7.f1();
                                                                if (jR2 != fh8VarI2.w) {
                                                                    oi8VarT.b();
                                                                    ((qi8) ((xl8) oi8VarT).y).Y0();
                                                                }
                                                            } else {
                                                                str16 = str13;
                                                            }
                                                        } else {
                                                            str16 = str13;
                                                        }
                                                        i2++;
                                                        str13 = str16;
                                                    }
                                                    try {
                                                        ec8VarE2 = fp8Var2.e0();
                                                        qi8 qi8Var = (qi8) oi8VarT.d();
                                                        ec8VarE2.f1();
                                                        ec8VarE2.h1();
                                                        lq7.i(qi8Var.o());
                                                        byte[] bArrA = qi8Var.a();
                                                        jR1 = ((eo8) ec8VarE2).z.i0().R1(bArrA);
                                                        contentValues = new ContentValues();
                                                        contentValues.put("app_id", qi8Var.o());
                                                        contentValues.put("metadata_fingerprint", Long.valueOf(jR1));
                                                        contentValues.put("metadata", bArrA);
                                                        try {
                                                            ec8VarE2.V1().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                                                            ec8VarE3 = fp8Var2.e0();
                                                            sc8 sc8Var2 = (sc8) x71Var2.g;
                                                            Objects.requireNonNull(sc8Var2);
                                                            it2 = sc8Var2.x.keySet().iterator();
                                                            while (true) {
                                                                if (!it2.hasNext()) {
                                                                    ai8 ai8VarC2 = fp8Var2.c0();
                                                                    String str210 = (String) x71Var2.d;
                                                                    zW1 = ai8VarC2.w1(str210, (String) x71Var2.e);
                                                                    yb8 yb8VarK3 = fp8Var2.e0().k2(fp8Var2.b(), str210, false, false, false, false);
                                                                    if (zW1 || yb8VarK3.e >= fp8Var2.b0().o1(str210, xf8.p)) {
                                                                        i3 = i;
                                                                        break;
                                                                    }
                                                                } else if ("_r".equals(it2.next())) {
                                                                }
                                                                i3 = 1;
                                                                break;
                                                            }
                                                            ec8VarE3.f1();
                                                            ec8VarE3.h1();
                                                            str15 = (String) x71Var2.d;
                                                            lq7.i(str15);
                                                            byte[] bArrA2 = ((eo8) ec8VarE3).z.i0().I1(x71Var2).a();
                                                            contentValues2 = new ContentValues();
                                                            contentValues2.put("app_id", str15);
                                                            contentValues2.put("name", (String) x71Var2.e);
                                                            contentValues2.put("timestamp", Long.valueOf(x71Var2.b));
                                                            contentValues2.put("metadata_fingerprint", Long.valueOf(jR1));
                                                            contentValues2.put("data", bArrA2);
                                                            contentValues2.put("realtime", Integer.valueOf(i3));
                                                            try {
                                                                if (ec8VarE3.V1().insert("raw_events", null, contentValues2) == -1) {
                                                                    ((ni8) ((ko8) ec8VarE3).y).q().k1().c(yg8.o1(str15), "Failed to insert raw event (got -1). appId");
                                                                } else {
                                                                    fp8Var2.L = 0L;
                                                                }
                                                            } catch (SQLiteException e3) {
                                                                ((ni8) ((ko8) ec8VarE3).y).q().k1().d(yg8.o1((String) x71Var2.d), e3, "Error storing raw event. appId");
                                                            }
                                                            fp8Var2.e0().T1();
                                                            fp8Var2.e0().U1();
                                                            fp8Var2.K();
                                                            fp8Var2.q().n1().c(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                                                            return;
                                                        } catch (SQLiteException e4) {
                                                            ((ni8) ((ko8) ec8VarE2).y).q().k1().d(yg8.o1(qi8Var.o()), e4, "Error storing raw event metadata. appId");
                                                            throw e4;
                                                        }
                                                    } catch (IOException e5) {
                                                        fp8Var2.q().k1().d(yg8.o1(oi8VarT.o()), e5, "Data loss. Failed to insert raw event metadata. appId");
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    fp8Var = fp8Var2;
                                                    fp8Var.e0().U1();
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                fp8Var = this;
                                            }
                                        }
                                        if (ec8VarE3.V1().insert("raw_events", null, contentValues2) == -1) {
                                            ((ni8) ((ko8) ec8VarE3).y).q().k1().c(yg8.o1(str15), "Failed to insert raw event (got -1). appId");
                                        } else {
                                            fp8Var2.L = 0L;
                                        }
                                    } catch (SQLiteException e6) {
                                        ((ni8) ((ko8) ec8VarE3).y).q().k1().d(yg8.o1((String) x71Var2.d), e6, "Error storing raw event. appId");
                                    }
                                    ec8VarE2.V1().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                                    ec8VarE3 = fp8Var2.e0();
                                    sc8 sc8Var3 = (sc8) x71Var2.g;
                                    Objects.requireNonNull(sc8Var3);
                                    it2 = sc8Var3.x.keySet().iterator();
                                    ec8VarE3.f1();
                                    ec8VarE3.h1();
                                    str15 = (String) x71Var2.d;
                                    lq7.i(str15);
                                    byte[] bArrA3 = ((eo8) ec8VarE3).z.i0().I1(x71Var2).a();
                                    contentValues2 = new ContentValues();
                                    contentValues2.put("app_id", str15);
                                    contentValues2.put("name", (String) x71Var2.e);
                                    contentValues2.put("timestamp", Long.valueOf(x71Var2.b));
                                    contentValues2.put("metadata_fingerprint", Long.valueOf(jR1));
                                    contentValues2.put("data", bArrA3);
                                    contentValues2.put("realtime", Integer.valueOf(i3));
                                    fp8Var2.e0().T1();
                                    fp8Var2.e0().U1();
                                    fp8Var2.K();
                                    fp8Var2.q().n1().c(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                                    return;
                                } catch (SQLiteException e7) {
                                    ((ni8) ((ko8) ec8VarE2).y).q().k1().d(yg8.o1(qi8Var.o()), e7, "Error storing raw event metadata. appId");
                                    throw e7;
                                }
                                ec8VarE2 = fp8Var2.e0();
                                qi8 qi8Var2 = (qi8) oi8VarT.d();
                                ec8VarE2.f1();
                                ec8VarE2.h1();
                                lq7.i(qi8Var2.o());
                                byte[] bArrA4 = qi8Var2.a();
                                jR1 = ((eo8) ec8VarE2).z.i0().R1(bArrA4);
                                contentValues = new ContentValues();
                                contentValues.put("app_id", qi8Var2.o());
                                contentValues.put("metadata_fingerprint", Long.valueOf(jR1));
                                contentValues.put("metadata", bArrA4);
                            } catch (IOException e8) {
                                fp8Var2.q().k1().d(yg8.o1(oi8VarT.o()), e8, "Data loss. Failed to insert raw event metadata. appId");
                            }
                            if (fh8VarI2 == null) {
                                fh8VarI2 = new fh8(ni8Var2, str6);
                                fp8Var3 = this;
                                fh8VarI2.F(fp8Var3.j(uj8VarJ2));
                                fh8VarI2.K(uq8Var.H);
                                fh8VarI2.H(str12);
                                if (uj8VarJ2.i(sj8Var)) {
                                    fh8VarI2.I(fp8Var3.F.l1(str6, z9));
                                }
                                fh8VarI2.e(0L);
                                fh8VarI2.L(0L);
                                fh8VarI2.M(0L);
                                fh8VarI2.O(str14);
                                fh8VarI2.Q(j2);
                                fh8VarI2.R(str11);
                                fh8VarI2.S(j6);
                                fh8VarI2.a(j8);
                                fh8VarI2.d(z10);
                                fh8VarI2.c(j4);
                                i = 0;
                                fp8Var3.e0().j2(fh8VarI2, false);
                                fp8Var2 = fp8Var3;
                            } else {
                                i = 0;
                                fp8Var2 = this;
                            }
                            if (uj8VarJ2.i(sj8.z)) {
                                String strE2 = fh8VarI2.E();
                                lq7.l(strE2);
                                oi8VarT.v(strE2);
                            }
                            if (!TextUtils.isEmpty(fh8VarI2.J())) {
                                String strJ2 = fh8VarI2.J();
                                lq7.l(strJ2);
                                oi8VarT.L(strJ2);
                            }
                            listB2 = fp8Var2.e0().b2(str6);
                            i2 = i;
                            while (i2 < listB2.size()) {
                                aj8 aj8VarZ2 = bj8.z();
                                String str32 = ((mp8) listB2.get(i2)).c;
                                aj8VarZ2.b();
                                ((bj8) ((xl8) aj8VarZ2).y).B(str32);
                                long j13 = ((mp8) listB2.get(i2)).d;
                                aj8VarZ2.b();
                                ((bj8) ((xl8) aj8VarZ2).y).A(j13);
                                fp8Var2.i0().F1(aj8VarZ2, ((mp8) listB2.get(i2)).e);
                                oi8VarT.a0(aj8VarZ2);
                                if ("_sid".equals(((mp8) listB2.get(i2)).c)) {
                                    ii8 ii8Var8 = fh8VarI2.a.D;
                                    ni8.g(ii8Var8);
                                    ii8Var8.f1();
                                    if (fh8VarI2.w != 0) {
                                        dh8VarI1 = fp8Var2.i0();
                                        if (TextUtils.isEmpty(str13)) {
                                            str16 = str13;
                                            jR2 = 0;
                                        } else {
                                            str16 = str13;
                                            jR2 = dh8VarI1.R1(str16.getBytes(Charset.forName("UTF-8")));
                                        }
                                        ii8 ii8Var9 = fh8VarI2.a.D;
                                        ni8.g(ii8Var9);
                                        ii8Var9.f1();
                                        if (jR2 != fh8VarI2.w) {
                                            oi8VarT.b();
                                            ((qi8) ((xl8) oi8VarT).y).Y0();
                                        }
                                    } else {
                                        str16 = str13;
                                    }
                                } else {
                                    str16 = str13;
                                }
                                i2++;
                                str13 = str16;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fp8Var = fp8Var2;
                            fp8Var.e0().U1();
                            throw th;
                        }
                        if (uj8VarJ2.i(sj8Var)) {
                            str12 = str12;
                        } else {
                            str12 = str12;
                        }
                        ni8Var2.k().i1();
                        String str211 = Build.MODEL;
                        oi8VarT.k();
                        ni8Var2.k().i1();
                        String str33 = Build.VERSION.RELEASE;
                        oi8VarT.b();
                        ((qi8) ((xl8) oi8VarT).y).n0(str33);
                        oi8VarT.m((int) ni8Var2.k().k1());
                        oi8VarT.l(ni8Var2.k().l1());
                        fp8Var2 = uq8Var.T;
                        oi8VarT.T(fp8Var2);
                        if (ni8Var2.a()) {
                            oi8VarT.o();
                            if (!TextUtils.isEmpty(null)) {
                                oi8VarT.b();
                                ((qi8) ((xl8) oi8VarT).y).Q0(null);
                                throw null;
                            }
                        }
                        fh8VarI2 = e0().i2(str6);
                    } catch (Throwable th5) {
                        th = th5;
                        fp8Var = this;
                    }
                    if (jDelete > 0) {
                        q().l1().d(yg8.o1(str6), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                    }
                    ni8Var = this.I;
                    x71Var = new x71(ni8Var, uc8VarE.z, str6, uc8VarE.x, uc8VarE.A, 0L, bundleF);
                    ec8 ec8VarE4 = e0();
                    str7 = (String) x71Var.e;
                    String str34 = str17;
                    rc8VarE1 = ec8VarE4.E1(str34, str6, str7);
                    if (rc8VarE1 == null) {
                        jW1 = e0().w1(str6);
                        qb8VarB0 = b0();
                        qb8VarB0.getClass();
                        wf8Var = xf8.W;
                        if (jW1 >= Math.max(Math.min(qb8VarB0.o1(str6, wf8Var), 2000), 500) || !zE2) {
                            d66Var = d66Var;
                            rc8VarA = new rc8(str6, str7, 0L, 0L, 0L, x71Var.b, 0L, null, null, null, null);
                            str6 = str6;
                        } else {
                            a20 a20VarK1 = q().k1();
                            wg8 wg8VarO1 = yg8.o1(str6);
                            String strA = ni8Var.h().a(str7);
                            qb8 qb8VarB2 = b0();
                            qb8VarB2.getClass();
                            a20VarK1.e(wg8VarO1, strA, Integer.valueOf(Math.max(Math.min(qb8VarB2.o1(str6, wf8Var), 2000), 500)), "Too many event names used, ignoring event. appId, name, supported count");
                            j0();
                            qp8.w1(d66Var, str6, 8, null, null, 0);
                        }
                    } else {
                        x71Var = x71Var.g(ni8Var, rc8VarE1.f);
                        rc8VarA = rc8VarE1.a(x71Var.b);
                    }
                    x71Var2 = x71Var;
                    e0().F1(str34, rc8VarA);
                    z().f1();
                    k0();
                    String str35 = (String) x71Var2.d;
                    lq7.i(str35);
                    lq7.g(str35.equals(str6));
                    oi8VarT = qi8.T();
                    oi8VarT.y();
                    oi8VarT.j();
                    if (!TextUtils.isEmpty(str6)) {
                        oi8VarT.p(str6);
                    }
                    if (TextUtils.isEmpty(str3)) {
                        str8 = str3;
                    } else {
                        str8 = str3;
                        oi8VarT.n(str8);
                    }
                    if (TextUtils.isEmpty(str2)) {
                        str9 = str2;
                    } else {
                        str9 = str2;
                        oi8VarT.q(str9);
                    }
                    if (TextUtils.isEmpty(str)) {
                        str10 = str;
                    } else {
                        str10 = str;
                        oi8VarT.S(str10);
                    }
                    if (j7 != -2147483648L) {
                        j = j7;
                        oi8VarT.M((int) j);
                    } else {
                        j = j7;
                    }
                    str11 = str8;
                    oi8VarT.r(j6);
                    if (TextUtils.isEmpty(str23)) {
                        str12 = str23;
                    } else {
                        str12 = str23;
                        oi8VarT.I(str12);
                    }
                    lq7.l(str6);
                    str13 = str10;
                    uj8VarJ = a(str6).j(uj8.c(100, str18));
                    oi8VarT.R(uj8VarJ.f());
                    mq8.a();
                    zQ1 = b0().q1(str6, xf8.P0);
                    sj8Var = sj8.y;
                    if (zQ1) {
                        j0();
                        if (qp8.C1(str6)) {
                            oi8VarT.z(uq8Var.W);
                            j2 = j;
                            j3 = uq8Var.X;
                            if (!uj8VarJ.i(sj8Var) && j3 != 0) {
                                j3 = (j3 & (-2)) | 32;
                            }
                            if (j3 == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            oi8VarT.U(z);
                            if (j3 == 0) {
                                lh8 lh8VarV = mh8.v();
                                if ((j3 & 1) != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                lh8VarV.g(z2);
                                if ((j3 & 2) != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                lh8VarV.h(z3);
                                if ((j3 & 4) != 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                lh8VarV.j(z4);
                                if ((j3 & 8) != 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                lh8VarV.k(z5);
                                if ((j3 & 16) != 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                lh8VarV.l(z6);
                                if ((j3 & 32) != 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                lh8VarV.m(z7);
                                if ((j3 & 64) != 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                lh8VarV.n(z8);
                                oi8VarT.A((mh8) lh8VarV.d());
                            }
                        } else {
                            j2 = j;
                        }
                    } else {
                        j2 = j;
                    }
                    if (j8 != 0) {
                        oi8VarT.w(j8);
                        j8 = j8;
                    }
                    oi8VarT.P(j4);
                    dh8VarI0 = i0();
                    yj8VarA = yj8.a(((eo8) dh8VarI0).z.I.d0().getContentResolver(), lk8.a(), zh.z);
                    if (yj8VarA == null) {
                        mapB = Collections.EMPTY_MAP;
                    } else {
                        mapB = yj8VarA.b();
                    }
                    arrayList = null;
                    if (arrayList != null) {
                        oi8VarT.O(arrayList);
                    }
                    if (b0().q1(null, xf8.a1)) {
                        oi8VarT.D();
                    }
                    uj8VarJ2 = a(str6).j(uj8.c(100, str18));
                }
                e0().U1();
            }
            str = str19;
            str2 = str20;
            String strD = sc8Var.d();
            str3 = str21;
            Bundle bundle3 = sc8Var.x;
            if (z11) {
                double dDoubleValue = sc8Var.c().doubleValue() * 1000000.0d;
                if (dDoubleValue == 0.0d) {
                    dDoubleValue = bundle3.getLong("value") * 1000000.0d;
                }
                if (dDoubleValue > 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                    q().l1().d(yg8.o1(str22), Double.valueOf(dDoubleValue), "Data lost. Currency value is too big. appId");
                    e0().T1();
                } else {
                    jRound = Math.round(dDoubleValue);
                    if ("refund".equals(str26)) {
                        jRound = -jRound;
                    }
                }
                e0().U1();
            }
            str17 = "events";
            jRound = bundle3.getLong("value");
            if (TextUtils.isEmpty(strD)) {
                str4 = str22;
            } else {
                String upperCase = strD.toUpperCase(Locale.US);
                if (upperCase.matches("[A-Z]{3}")) {
                    String strConcat = "_ltv_".concat(upperCase);
                    mp8 mp8VarA3 = e0().a2(str22, strConcat);
                    if (mp8VarA3 != null) {
                        Object obj4 = mp8VarA3.e;
                        if (obj4 instanceof Long) {
                            long jLongValue = ((Long) obj4).longValue();
                            String str36 = uc8VarE.z;
                            h0().getClass();
                            mp8Var = new mp8(str22, str36, strConcat, System.currentTimeMillis(), Long.valueOf(jLongValue + jRound));
                            str4 = str22;
                        } else {
                            ec8VarE0 = e0();
                            iO1 = b0().o1(str22, xf8.T) - 1;
                            lq7.i(str22);
                            ec8VarE0.f1();
                            ec8VarE0.h1();
                            try {
                                ec8VarE0.V1().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str22, str22, String.valueOf(iO1)});
                            } catch (SQLiteException e9) {
                                ((ni8) ((ko8) ec8VarE0).y).q().k1().d(yg8.o1(str22), e9, "Error pruning currencies. appId");
                            }
                            String str37 = uc8VarE.z;
                            h0().getClass();
                            str4 = str22;
                            mp8Var = new mp8(str4, str37, strConcat, System.currentTimeMillis(), Long.valueOf(jRound));
                        }
                    } else {
                        ec8VarE0 = e0();
                        iO1 = b0().o1(str22, xf8.T) - 1;
                        lq7.i(str22);
                        ec8VarE0.f1();
                        ec8VarE0.h1();
                        try {
                            ec8VarE0.V1().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str22, str22, String.valueOf(iO1)});
                        } catch (SQLiteException e10) {
                            ((ni8) ((ko8) ec8VarE0).y).q().k1().d(yg8.o1(str22), e10, "Error pruning currencies. appId");
                        }
                        String str38 = uc8VarE.z;
                        h0().getClass();
                        str4 = str22;
                        mp8Var = new mp8(str4, str38, strConcat, System.currentTimeMillis(), Long.valueOf(jRound));
                    }
                    mp8 mp8Var2 = mp8Var;
                    if (!e0().Z1(mp8Var2)) {
                        q().k1().e(yg8.o1(str4), ni8Var2.h().c(mp8Var2.c), mp8Var2.e, "Too many unique user properties are set. Ignoring user property. appId");
                        j0();
                        qp8.w1(d66Var, str4, 9, null, null, 0);
                    }
                } else {
                    str4 = str22;
                }
            }
            zE2 = qp8.e2(str26);
            zEquals = "_err".equals(str26);
            j0();
            if (sc8Var == null) {
                length = 0;
            } else {
                it = sc8Var.x.keySet().iterator();
                length = 0;
                while (it.hasNext()) {
                    objB = sc8Var.b(it.next());
                    if (objB instanceof Parcelable[]) {
                        length += (long) ((Parcelable[]) objB).length;
                    }
                }
            }
            str5 = str4;
            yb8VarL2 = e0().l2(b(), str5, length + 1, true, zE2, false, zEquals, false, false, false);
            long j14 = yb8VarL2.b;
            b0();
            jIntValue = j14 - ((long) ((Integer) xf8.l.a(null)).intValue());
            if (jIntValue > 0) {
                if (jIntValue % 1000 == 1) {
                    q().k1().d(yg8.o1(str5), Long.valueOf(yb8VarL2.b), "Data loss. Too many events logged. appId, count");
                }
                e0().T1();
            } else {
                if (zE2) {
                    long j15 = yb8VarL2.a;
                    b0();
                    jIntValue2 = j15 - ((long) ((Integer) xf8.n.a(null)).intValue());
                    if (jIntValue2 > 0) {
                        if (jIntValue2 % 1000 == 1) {
                            q().k1().d(yg8.o1(str5), Long.valueOf(yb8VarL2.a), "Data loss. Too many public events logged. appId, count");
                        }
                        j0();
                        qp8.w1(d66Var, str5, 16, "_ev", uc8VarE.x, 0);
                        e0().T1();
                    }
                }
                str6 = str5;
                if (zEquals) {
                    jMax = yb8VarL2.d - ((long) Math.max(0, Math.min(1000000, b0().o1(str6, xf8.m))));
                    if (jMax > 0) {
                        if (jMax == 1) {
                            q().k1().d(yg8.o1(str6), Long.valueOf(yb8VarL2.d), "Too many error events logged. appId, count");
                        }
                        e0().T1();
                    }
                }
                bundleF = sc8Var.f();
                qp8 qp8VarJ2 = j0();
                String str212 = uc8VarE.z;
                qp8VarJ2.v1(bundleF, "_o", str212);
                if (j0().G1(str6, uq8Var.Y)) {
                    j0().v1(bundleF, "_dbg", 1L);
                    j0().v1(bundleF, "_r", 1L);
                }
                if ("_s".equals(str26)) {
                    obj2 = mp8VarA2.e;
                    if (obj2 instanceof Long) {
                        j0().v1(bundleF, "_sno", obj2);
                    }
                }
                if (b0().q1(null, xf8.X0)) {
                    obj = bundleF.get("value");
                    if (obj instanceof String) {
                        try {
                            double d2 = Double.parseDouble((String) obj);
                            bundleF.remove("value");
                            bundleF.putDouble("value", d2);
                        } catch (NumberFormatException unused2) {
                        }
                    }
                }
                ec8VarE1 = e0();
                lq7.i(str6);
                ec8VarE1.f1();
                ec8VarE1.h1();
                try {
                    try {
                        try {
                            try {
                                try {
                                    jDelete = ec8VarE1.V1().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str6, String.valueOf(Math.max(0, Math.min(1000000, ((ni8) ((ko8) ec8VarE1).y).A.o1(str6, xf8.q))))});
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            ai8 ai8VarC3 = fp8Var2.c0();
                                            String str213 = (String) x71Var2.d;
                                            zW1 = ai8VarC3.w1(str213, (String) x71Var2.e);
                                            yb8 yb8VarK4 = fp8Var2.e0().k2(fp8Var2.b(), str213, false, false, false, false);
                                            if (zW1) {
                                                i3 = i;
                                                break;
                                            } else {
                                                i3 = i;
                                                break;
                                            }
                                        }
                                        if ("_r".equals(it2.next())) {
                                        }
                                        i3 = 1;
                                        break;
                                    }
                                } catch (SQLiteException e11) {
                                    ((ni8) ((ko8) ec8VarE1).y).q().k1().d(yg8.o1(str6), e11, "Error deleting over the limit events. appId");
                                    jDelete = 0;
                                }
                                ec8VarE2.V1().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                                ec8VarE3 = fp8Var2.e0();
                                sc8 sc8Var4 = (sc8) x71Var2.g;
                                Objects.requireNonNull(sc8Var4);
                                it2 = sc8Var4.x.keySet().iterator();
                                ec8VarE3.f1();
                                ec8VarE3.h1();
                                str15 = (String) x71Var2.d;
                                lq7.i(str15);
                                byte[] bArrA5 = ((eo8) ec8VarE3).z.i0().I1(x71Var2).a();
                                contentValues2 = new ContentValues();
                                contentValues2.put("app_id", str15);
                                contentValues2.put("name", (String) x71Var2.e);
                                contentValues2.put("timestamp", Long.valueOf(x71Var2.b));
                                contentValues2.put("metadata_fingerprint", Long.valueOf(jR1));
                                contentValues2.put("data", bArrA5);
                                contentValues2.put("realtime", Integer.valueOf(i3));
                                try {
                                    if (ec8VarE3.V1().insert("raw_events", null, contentValues2) == -1) {
                                        ((ni8) ((ko8) ec8VarE3).y).q().k1().c(yg8.o1(str15), "Failed to insert raw event (got -1). appId");
                                    } else {
                                        fp8Var2.L = 0L;
                                    }
                                } catch (SQLiteException e12) {
                                    ((ni8) ((ko8) ec8VarE3).y).q().k1().d(yg8.o1((String) x71Var2.d), e12, "Error storing raw event. appId");
                                }
                                fp8Var2.e0().T1();
                                fp8Var2.e0().U1();
                                fp8Var2.K();
                                fp8Var2.q().n1().c(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                                return;
                            } catch (SQLiteException e13) {
                                ((ni8) ((ko8) ec8VarE2).y).q().k1().d(yg8.o1(qi8Var2.o()), e13, "Error storing raw event metadata. appId");
                                throw e13;
                            }
                            ec8VarE2 = fp8Var2.e0();
                            qi8 qi8Var3 = (qi8) oi8VarT.d();
                            ec8VarE2.f1();
                            ec8VarE2.h1();
                            lq7.i(qi8Var3.o());
                            byte[] bArrA6 = qi8Var3.a();
                            jR1 = ((eo8) ec8VarE2).z.i0().R1(bArrA6);
                            contentValues = new ContentValues();
                            contentValues.put("app_id", qi8Var3.o());
                            contentValues.put("metadata_fingerprint", Long.valueOf(jR1));
                            contentValues.put("metadata", bArrA6);
                        } catch (IOException e14) {
                            fp8Var2.q().k1().d(yg8.o1(oi8VarT.o()), e14, "Data loss. Failed to insert raw event metadata. appId");
                        }
                        if (fh8VarI2 == null) {
                            fh8VarI2 = new fh8(ni8Var2, str6);
                            fp8Var3 = this;
                            fh8VarI2.F(fp8Var3.j(uj8VarJ2));
                            fh8VarI2.K(uq8Var.H);
                            fh8VarI2.H(str12);
                            if (uj8VarJ2.i(sj8Var)) {
                                fh8VarI2.I(fp8Var3.F.l1(str6, z9));
                            }
                            fh8VarI2.e(0L);
                            fh8VarI2.L(0L);
                            fh8VarI2.M(0L);
                            fh8VarI2.O(str14);
                            fh8VarI2.Q(j2);
                            fh8VarI2.R(str11);
                            fh8VarI2.S(j6);
                            fh8VarI2.a(j8);
                            fh8VarI2.d(z10);
                            fh8VarI2.c(j4);
                            i = 0;
                            fp8Var3.e0().j2(fh8VarI2, false);
                            fp8Var2 = fp8Var3;
                        } else {
                            i = 0;
                            fp8Var2 = this;
                        }
                        if (uj8VarJ2.i(sj8.z)) {
                            String strE3 = fh8VarI2.E();
                            lq7.l(strE3);
                            oi8VarT.v(strE3);
                        }
                        if (!TextUtils.isEmpty(fh8VarI2.J())) {
                            String strJ3 = fh8VarI2.J();
                            lq7.l(strJ3);
                            oi8VarT.L(strJ3);
                        }
                        listB2 = fp8Var2.e0().b2(str6);
                        i2 = i;
                        while (i2 < listB2.size()) {
                            aj8 aj8VarZ3 = bj8.z();
                            String str39 = ((mp8) listB2.get(i2)).c;
                            aj8VarZ3.b();
                            ((bj8) ((xl8) aj8VarZ3).y).B(str39);
                            long j16 = ((mp8) listB2.get(i2)).d;
                            aj8VarZ3.b();
                            ((bj8) ((xl8) aj8VarZ3).y).A(j16);
                            fp8Var2.i0().F1(aj8VarZ3, ((mp8) listB2.get(i2)).e);
                            oi8VarT.a0(aj8VarZ3);
                            if ("_sid".equals(((mp8) listB2.get(i2)).c)) {
                                ii8 ii8Var10 = fh8VarI2.a.D;
                                ni8.g(ii8Var10);
                                ii8Var10.f1();
                                if (fh8VarI2.w != 0) {
                                    dh8VarI1 = fp8Var2.i0();
                                    if (TextUtils.isEmpty(str13)) {
                                        str16 = str13;
                                        jR2 = 0;
                                    } else {
                                        str16 = str13;
                                        jR2 = dh8VarI1.R1(str16.getBytes(Charset.forName("UTF-8")));
                                    }
                                    ii8 ii8Var11 = fh8VarI2.a.D;
                                    ni8.g(ii8Var11);
                                    ii8Var11.f1();
                                    if (jR2 != fh8VarI2.w) {
                                        oi8VarT.b();
                                        ((qi8) ((xl8) oi8VarT).y).Y0();
                                    }
                                } else {
                                    str16 = str13;
                                }
                            } else {
                                str16 = str13;
                            }
                            i2++;
                            str13 = str16;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        fp8Var = fp8Var2;
                        fp8Var.e0().U1();
                        throw th;
                    }
                    if (uj8VarJ2.i(sj8Var)) {
                        str12 = str12;
                    } else {
                        str12 = str12;
                    }
                    ni8Var2.k().i1();
                    String str214 = Build.MODEL;
                    oi8VarT.k();
                    ni8Var2.k().i1();
                    String str310 = Build.VERSION.RELEASE;
                    oi8VarT.b();
                    ((qi8) ((xl8) oi8VarT).y).n0(str310);
                    oi8VarT.m((int) ni8Var2.k().k1());
                    oi8VarT.l(ni8Var2.k().l1());
                    fp8Var2 = uq8Var.T;
                    oi8VarT.T(fp8Var2);
                    if (ni8Var2.a()) {
                        oi8VarT.o();
                        if (!TextUtils.isEmpty(null)) {
                            oi8VarT.b();
                            ((qi8) ((xl8) oi8VarT).y).Q0(null);
                            throw null;
                        }
                    }
                    fh8VarI2 = e0().i2(str6);
                } catch (Throwable th7) {
                    th = th7;
                    fp8Var = this;
                }
                if (jDelete > 0) {
                    q().l1().d(yg8.o1(str6), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                }
                ni8Var = this.I;
                x71Var = new x71(ni8Var, uc8VarE.z, str6, uc8VarE.x, uc8VarE.A, 0L, bundleF);
                ec8 ec8VarE5 = e0();
                str7 = (String) x71Var.e;
                String str311 = str17;
                rc8VarE1 = ec8VarE5.E1(str311, str6, str7);
                if (rc8VarE1 == null) {
                    jW1 = e0().w1(str6);
                    qb8VarB0 = b0();
                    qb8VarB0.getClass();
                    wf8Var = xf8.W;
                    if (jW1 >= Math.max(Math.min(qb8VarB0.o1(str6, wf8Var), 2000), 500)) {
                    }
                    d66Var = d66Var;
                    rc8VarA = new rc8(str6, str7, 0L, 0L, 0L, x71Var.b, 0L, null, null, null, null);
                    str6 = str6;
                } else {
                    x71Var = x71Var.g(ni8Var, rc8VarE1.f);
                    rc8VarA = rc8VarE1.a(x71Var.b);
                }
                x71Var2 = x71Var;
                e0().F1(str311, rc8VarA);
                z().f1();
                k0();
                String str312 = (String) x71Var2.d;
                lq7.i(str312);
                lq7.g(str312.equals(str6));
                oi8VarT = qi8.T();
                oi8VarT.y();
                oi8VarT.j();
                if (!TextUtils.isEmpty(str6)) {
                    oi8VarT.p(str6);
                }
                if (TextUtils.isEmpty(str3)) {
                    str8 = str3;
                    oi8VarT.n(str8);
                } else {
                    str8 = str3;
                }
                if (TextUtils.isEmpty(str2)) {
                    str9 = str2;
                    oi8VarT.q(str9);
                } else {
                    str9 = str2;
                }
                if (TextUtils.isEmpty(str)) {
                    str10 = str;
                    oi8VarT.S(str10);
                } else {
                    str10 = str;
                }
                if (j7 != -2147483648L) {
                    j = j7;
                    oi8VarT.M((int) j);
                } else {
                    j = j7;
                }
                str11 = str8;
                oi8VarT.r(j6);
                if (TextUtils.isEmpty(str23)) {
                    str12 = str23;
                    oi8VarT.I(str12);
                } else {
                    str12 = str23;
                }
                lq7.l(str6);
                str13 = str10;
                uj8VarJ = a(str6).j(uj8.c(100, str18));
                oi8VarT.R(uj8VarJ.f());
                mq8.a();
                zQ1 = b0().q1(str6, xf8.P0);
                sj8Var = sj8.y;
                if (zQ1) {
                    j0();
                    if (qp8.C1(str6)) {
                        oi8VarT.z(uq8Var.W);
                        j2 = j;
                        j3 = uq8Var.X;
                        if (!uj8VarJ.i(sj8Var)) {
                            j3 = (j3 & (-2)) | 32;
                        }
                        if (j3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        oi8VarT.U(z);
                        if (j3 == 0) {
                            lh8 lh8VarV2 = mh8.v();
                            if ((j3 & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            lh8VarV2.g(z2);
                            if ((j3 & 2) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            lh8VarV2.h(z3);
                            if ((j3 & 4) != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            lh8VarV2.j(z4);
                            if ((j3 & 8) != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            lh8VarV2.k(z5);
                            if ((j3 & 16) != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            lh8VarV2.l(z6);
                            if ((j3 & 32) != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            lh8VarV2.m(z7);
                            if ((j3 & 64) != 0) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            lh8VarV2.n(z8);
                            oi8VarT.A((mh8) lh8VarV2.d());
                        }
                    } else {
                        j2 = j;
                    }
                } else {
                    j2 = j;
                }
                if (j8 != 0) {
                    oi8VarT.w(j8);
                    j8 = j8;
                }
                oi8VarT.P(j4);
                dh8VarI0 = i0();
                yj8VarA = yj8.a(((eo8) dh8VarI0).z.I.d0().getContentResolver(), lk8.a(), zh.z);
                if (yj8VarA == null) {
                    mapB = Collections.EMPTY_MAP;
                } else {
                    mapB = yj8VarA.b();
                }
                if (mapB != null) {
                    str14 = str9;
                    arrayList = null;
                } else {
                    str14 = str9;
                    arrayList = null;
                }
                if (arrayList != null) {
                    oi8VarT.O(arrayList);
                }
                if (b0().q1(null, xf8.a1)) {
                    oi8VarT.D();
                }
                uj8VarJ2 = a(str6).j(uj8.c(100, str18));
            }
            e0().U1();
        } catch (Throwable th8) {
            th = th8;
            fp8Var = this;
        }
    }

    public final ua8 g0() {
        ua8 ua8Var = this.C;
        R(ua8Var);
        return ua8Var;
    }

    public final void h(fh8 fh8Var, oi8 oi8Var) {
        o66 o66Var;
        bj8 bj8Var;
        rb8 rb8Var;
        z().f1();
        k0();
        String strA0 = ((qi8) ((xl8) oi8Var).y).A0();
        EnumMap enumMap = new EnumMap(sj8.class);
        int length = strA0.length();
        int length2 = sj8.values().length;
        rb8 rb8Var2 = rb8.y;
        int i = 0;
        if (length < length2 || strA0.charAt(0) != '1') {
            o66Var = new o66(7);
        } else {
            sj8[] sj8VarArrValues = sj8.values();
            int length3 = sj8VarArrValues.length;
            int i2 = 0;
            int i3 = 1;
            while (i2 < length3) {
                sj8 sj8Var = sj8VarArrValues[i2];
                int i4 = i3 + 1;
                char cCharAt = strA0.charAt(i3);
                rb8[] rb8VarArrValues = rb8.values();
                int length4 = rb8VarArrValues.length;
                int i5 = i;
                while (true) {
                    if (i5 >= length4) {
                        rb8Var = rb8Var2;
                        break;
                    }
                    rb8Var = rb8VarArrValues[i5];
                    if (rb8Var.x == cCharAt) {
                        break;
                    } else {
                        i5++;
                    }
                }
                enumMap.put(sj8Var, rb8Var);
                i2++;
                i3 = i4;
                i = 0;
            }
            o66Var = new o66(enumMap);
        }
        String strD = fh8Var.D();
        z().f1();
        k0();
        uj8 uj8VarA = a(strD);
        EnumMap enumMap2 = uj8VarA.a;
        sj8 sj8Var2 = sj8.y;
        pj8 pj8Var = (pj8) enumMap2.get(sj8Var2);
        pj8 pj8Var2 = pj8.y;
        if (pj8Var == null) {
            pj8Var = pj8Var2;
        }
        int i6 = uj8VarA.b;
        int iOrdinal = pj8Var.ordinal();
        rb8 rb8Var3 = rb8.F;
        rb8 rb8Var4 = rb8.G;
        if (iOrdinal == 1) {
            o66Var.k(sj8Var2, rb8Var3);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            o66Var.j(sj8Var2, i6);
        } else {
            o66Var.k(sj8Var2, rb8Var4);
        }
        sj8 sj8Var3 = sj8.z;
        pj8 pj8Var3 = (pj8) enumMap2.get(sj8Var3);
        if (pj8Var3 != null) {
            pj8Var2 = pj8Var3;
        }
        int iOrdinal2 = pj8Var2.ordinal();
        if (iOrdinal2 == 1) {
            o66Var.k(sj8Var3, rb8Var3);
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            o66Var.j(sj8Var3, i6);
        } else {
            o66Var.k(sj8Var3, rb8Var4);
        }
        String strD2 = fh8Var.D();
        z().f1();
        k0();
        gc8 gc8VarP0 = p0(strD2, n0(strD2), a(strD2), o66Var);
        String str = gc8VarP0.d;
        Boolean bool = gc8VarP0.c;
        lq7.l(bool);
        boolean zBooleanValue = bool.booleanValue();
        oi8Var.b();
        ((qi8) ((xl8) oi8Var).y).e1(zBooleanValue);
        if (!TextUtils.isEmpty(str)) {
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).f1(str);
        }
        z().f1();
        k0();
        Iterator it = Collections.unmodifiableList(((qi8) ((xl8) oi8Var).y).T1()).iterator();
        do {
            if (!it.hasNext()) {
                bj8Var = null;
                break;
            }
            bj8Var = (bj8) it.next();
        } while (!"_npa".equals(bj8Var.q()));
        if (bj8Var != null) {
            EnumMap enumMap3 = (EnumMap) o66Var.y;
            sj8 sj8Var4 = sj8.B;
            rb8 rb8Var5 = (rb8) enumMap3.get(sj8Var4);
            if (rb8Var5 == null) {
                rb8Var5 = rb8Var2;
            }
            if (rb8Var5 == rb8Var2) {
                ec8 ec8Var = this.z;
                R(ec8Var);
                mp8 mp8VarA2 = ec8Var.a2(fh8Var.D(), "_npa");
                rb8 rb8Var6 = rb8.B;
                rb8 rb8Var7 = rb8.D;
                if (mp8VarA2 != null) {
                    String str2 = mp8VarA2.b;
                    if ("tcf".equals(str2)) {
                        o66Var.k(sj8Var4, rb8.E);
                    } else if ("app".equals(str2)) {
                        o66Var.k(sj8Var4, rb8Var7);
                    } else {
                        o66Var.k(sj8Var4, rb8Var6);
                    }
                } else {
                    Boolean boolW = fh8Var.w();
                    if (boolW == null || ((boolW.booleanValue() && bj8Var.u() != 1) || !(boolW.booleanValue() || bj8Var.u() == 0))) {
                        o66Var.k(sj8Var4, rb8Var7);
                    } else {
                        o66Var.k(sj8Var4, rb8Var6);
                    }
                }
            }
        } else {
            int iC = C(fh8Var.D(), o66Var);
            aj8 aj8VarZ = bj8.z();
            aj8VarZ.b();
            ((bj8) ((xl8) aj8VarZ).y).B("_npa");
            h0().getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            aj8VarZ.b();
            ((bj8) ((xl8) aj8VarZ).y).A(jCurrentTimeMillis);
            aj8VarZ.b();
            ((bj8) ((xl8) aj8VarZ).y).E(iC);
            bj8 bj8Var2 = (bj8) aj8VarZ.d();
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).c0(bj8Var2);
            q().L.d("non_personalized_ads(_npa)", Integer.valueOf(iC), "Setting user property");
        }
        String string = o66Var.toString();
        oi8Var.b();
        ((qi8) ((xl8) oi8Var).y).d1(string);
        String strD3 = fh8Var.D();
        ai8 ai8Var = this.x;
        ai8Var.f1();
        ai8Var.m1(strD3);
        gg8 gg8VarB1 = ai8Var.B1(strD3);
        boolean z = gg8VarB1 == null || !gg8VarB1.r() || gg8VarB1.s();
        List listV = oi8Var.V();
        for (int i7 = 0; i7 < listV.size(); i7++) {
            if ("_tcf".equals(((zh8) listV.get(i7)).r())) {
                yh8 yh8Var = (yh8) ((zh8) listV.get(i7)).h();
                List listG = yh8Var.g();
                for (int i8 = 0; i8 < listG.size(); i8++) {
                    if ("_tcfd".equals(((ei8) listG.get(i8)).p())) {
                        String strR = ((ei8) listG.get(i8)).r();
                        if (z && strR.length() > 4) {
                            char[] charArray = strR.toCharArray();
                            int i9 = 1;
                            while (true) {
                                if (i9 >= 64) {
                                    i9 = 0;
                                    break;
                                } else if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9)) {
                                    break;
                                } else {
                                    i9++;
                                }
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9 | 1);
                            strR = String.valueOf(charArray);
                        }
                        ci8 ci8VarA = ei8.A();
                        ci8VarA.g("_tcfd");
                        ci8VarA.h(strR);
                        yh8Var.b();
                        ((zh8) ((xl8) yh8Var).y).z(i8, (ei8) ci8VarA.d());
                        break;
                    }
                }
                oi8Var.X(i7, yh8Var);
                return;
            }
        }
    }

    public final s9 h0() {
        ni8 ni8Var = this.I;
        lq7.l(ni8Var);
        return ni8Var.H;
    }

    public final void i(fh8 fh8Var, oi8 oi8Var) {
        Serializable serializableV1;
        z().f1();
        k0();
        bh8 bh8VarN = hh8.N();
        ni8 ni8Var = fh8Var.a;
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        ii8Var.f1();
        byte[] bArr = fh8Var.H;
        if (bArr != null) {
            try {
                bh8VarN = (bh8) dh8.T1(bh8VarN, bArr);
            } catch (lm8 unused) {
                q().G.c(yg8.o1(fh8Var.D()), "Failed to parse locally stored ad campaign info. appId");
            }
        }
        Iterator it = oi8Var.V().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zh8 zh8Var = (zh8) it.next();
            if (zh8Var.r().equals("_cmp")) {
                ei8 ei8VarO1 = dh8.o1("gclid", zh8Var);
                Serializable serializableV2 = ei8VarO1 == null ? null : dh8.v1(ei8VarO1);
                if (serializableV2 == null) {
                    serializableV2 = "";
                }
                String str = (String) serializableV2;
                ei8 ei8VarO2 = dh8.o1("gbraid", zh8Var);
                Serializable serializableV3 = ei8VarO2 == null ? null : dh8.v1(ei8VarO2);
                if (serializableV3 == null) {
                    serializableV3 = "";
                }
                String str2 = (String) serializableV3;
                ei8 ei8VarO3 = dh8.o1("gad_source", zh8Var);
                Serializable serializableV4 = ei8VarO3 == null ? null : dh8.v1(ei8VarO3);
                String str3 = (String) (serializableV4 != null ? serializableV4 : "");
                String[] strArrSplit = ((String) xf8.g1.a(null)).split(",");
                i0();
                HashMap map = new HashMap();
                for (ei8 ei8Var : zh8Var.o()) {
                    if (Arrays.asList(strArrSplit).contains(ei8Var.p()) && (serializableV1 = dh8.v1(ei8Var)) != null) {
                        map.put(ei8Var.p(), serializableV1);
                    }
                }
                if (!map.isEmpty()) {
                    ei8 ei8VarO4 = dh8.o1("click_timestamp", zh8Var);
                    Serializable serializableV5 = ei8VarO4 == null ? null : dh8.v1(ei8VarO4);
                    long jLongValue = ((Long) (serializableV5 != null ? serializableV5 : 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = zh8Var.t();
                    }
                    ei8 ei8VarO5 = dh8.o1("_cis", zh8Var);
                    if ("referrer API v2".equals(ei8VarO5 != null ? dh8.v1(ei8VarO5) : null)) {
                        if (jLongValue > ((hh8) ((xl8) bh8VarN).y).M()) {
                            if (str.isEmpty()) {
                                bh8VarN.b();
                                ((hh8) ((xl8) bh8VarN).y).p();
                            } else {
                                bh8VarN.b();
                                ((hh8) ((xl8) bh8VarN).y).o(str);
                            }
                            if (str2.isEmpty()) {
                                bh8VarN.b();
                                ((hh8) ((xl8) bh8VarN).y).r();
                            } else {
                                bh8VarN.b();
                                ((hh8) ((xl8) bh8VarN).y).q(str2);
                            }
                            if (str3.isEmpty()) {
                                bh8VarN.b();
                                ((hh8) ((xl8) bh8VarN).y).t();
                            } else {
                                bh8VarN.b();
                                ((hh8) ((xl8) bh8VarN).y).s(str3);
                            }
                            bh8VarN.b();
                            ((hh8) ((xl8) bh8VarN).y).u(jLongValue);
                            bh8VarN.b();
                            ((hh8) ((xl8) bh8VarN).y).w().clear();
                            HashMap mapD = D(zh8Var);
                            bh8VarN.b();
                            ((hh8) ((xl8) bh8VarN).y).w().putAll(mapD);
                        }
                    } else if (jLongValue > ((hh8) ((xl8) bh8VarN).y).E()) {
                        if (str.isEmpty()) {
                            bh8VarN.b();
                            ((hh8) ((xl8) bh8VarN).y).Q();
                        } else {
                            bh8VarN.b();
                            ((hh8) ((xl8) bh8VarN).y).P(str);
                        }
                        if (str2.isEmpty()) {
                            bh8VarN.b();
                            ((hh8) ((xl8) bh8VarN).y).S();
                        } else {
                            bh8VarN.b();
                            ((hh8) ((xl8) bh8VarN).y).R(str2);
                        }
                        if (str3.isEmpty()) {
                            bh8VarN.b();
                            ((hh8) ((xl8) bh8VarN).y).U();
                        } else {
                            bh8VarN.b();
                            ((hh8) ((xl8) bh8VarN).y).T(str3);
                        }
                        bh8VarN.b();
                        ((hh8) ((xl8) bh8VarN).y).V(jLongValue);
                        bh8VarN.b();
                        ((hh8) ((xl8) bh8VarN).y).v().clear();
                        HashMap mapD2 = D(zh8Var);
                        bh8VarN.b();
                        ((hh8) ((xl8) bh8VarN).y).v().putAll(mapD2);
                    }
                }
            }
        }
        if (!((hh8) bh8VarN.d()).equals(hh8.O())) {
            hh8 hh8Var = (hh8) bh8VarN.d();
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).j1(hh8Var);
        }
        byte[] bArrA = ((hh8) bh8VarN.d()).a();
        ii8 ii8Var2 = ni8Var.D;
        ni8.g(ii8Var2);
        ii8Var2.f1();
        fh8Var.Q |= fh8Var.H != bArrA;
        fh8Var.H = bArrA;
        if (fh8Var.o()) {
            ec8 ec8Var = this.z;
            R(ec8Var);
            ec8Var.j2(fh8Var, false);
        }
        if (b0().q1(null, xf8.f1)) {
            ec8 ec8Var2 = this.z;
            R(ec8Var2);
            ec8Var2.Y1(fh8Var.D(), "_lgclid");
        }
    }

    public final dh8 i0() {
        dh8 dh8Var = this.D;
        R(dh8Var);
        return dh8Var;
    }

    public final String j(uj8 uj8Var) {
        if (!uj8Var.i(sj8.z)) {
            return null;
        }
        byte[] bArr = new byte[16];
        j0().d2().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final qp8 j0() {
        ni8 ni8Var = this.I;
        lq7.l(ni8Var);
        qp8 qp8Var = ni8Var.F;
        ni8.e(qp8Var);
        return qp8Var;
    }

    public final void k(ArrayList arrayList) {
        lq7.g(!arrayList.isEmpty());
        if (this.V != null) {
            q().D.b("Set uploading progress before finishing the previous upload");
        } else {
            this.V = new ArrayList(arrayList);
        }
    }

    public final void k0() {
        if (this.J.get()) {
            return;
        }
        a66.m("UploadController is not initialized");
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01ab */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [fp8] */
    /* JADX WARN: Type inference failed for: r1v12, types: [long] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v22, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v25, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    public final void l() {
        Throwable th;
        SQLiteException e;
        fh8 fh8VarI2;
        z().f1();
        k0();
        this.S = true;
        try {
            ni8 ni8Var = this.I;
            ni8Var.getClass();
            Boolean bool = ni8Var.j().C;
            if (bool == null) {
                q().G.b("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                q().D.b("Upload called in the client side when service should be used");
            } else if (this.L > 0) {
                K();
            } else {
                z().f1();
                if (this.V != null) {
                    q().L.b("Uploading requested multiple times");
                } else {
                    dh8 dh8Var = this.y;
                    R(dh8Var);
                    if (dh8Var.A1()) {
                        h0().getClass();
                        ?? CurrentTimeMillis = System.currentTimeMillis();
                        ?? r7 = 0;
                        cursorRawQuery = null;
                        Cursor cursorRawQuery = null;
                        string = null;
                        string = null;
                        String string = null;
                        int iO1 = b0().o1(null, xf8.i0);
                        b0();
                        long jLongValue = CurrentTimeMillis - ((Long) xf8.e.a(null)).longValue();
                        for (int i = 0; i < iO1 && F(jLongValue, null); i++) {
                        }
                        mq8.a();
                        z().f1();
                        E();
                        long jD = this.F.F.d();
                        if (jD != 0) {
                            q().K.c(Long.valueOf(Math.abs(CurrentTimeMillis - jD)), "Uploading events. Elapsed time since last upload attempt (ms)");
                        }
                        ec8 ec8Var = this.z;
                        R(ec8Var);
                        String strO1 = ec8Var.o1();
                        long j = -1;
                        if (TextUtils.isEmpty(strO1)) {
                            try {
                                this.X = -1L;
                                ec8 ec8Var2 = this.z;
                                R(ec8Var2);
                                b0();
                                long jLongValue2 = CurrentTimeMillis - ((Long) xf8.e.a(null)).longValue();
                                ec8Var2.f1();
                                ec8Var2.h1();
                                try {
                                    CurrentTimeMillis = ec8Var2.V1().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jLongValue2)});
                                    try {
                                        if (CurrentTimeMillis.moveToFirst()) {
                                            string = CurrentTimeMillis.getString(0);
                                        } else {
                                            yg8 yg8Var = ((ni8) ((ko8) ec8Var2).y).C;
                                            ni8.g(yg8Var);
                                            yg8Var.L.b("No expired configs for apps with pending events");
                                        }
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        yg8 yg8Var2 = ((ni8) ((ko8) ec8Var2).y).C;
                                        ni8.g(yg8Var2);
                                        yg8Var2.D.c(e, "Error selecting expired configs");
                                        if (CurrentTimeMillis != 0) {
                                        }
                                        if (!TextUtils.isEmpty(string)) {
                                            ec8 ec8Var3 = this.z;
                                            R(ec8Var3);
                                            fh8VarI2 = ec8Var3.i2(string);
                                            if (fh8VarI2 != null) {
                                                v(fh8VarI2);
                                            }
                                        }
                                        this.S = false;
                                        M();
                                    }
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    CurrentTimeMillis = 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (r7 != 0) {
                                        r7.close();
                                    }
                                    throw th;
                                }
                                CurrentTimeMillis.close();
                                if (!TextUtils.isEmpty(string)) {
                                    ec8 ec8Var4 = this.z;
                                    R(ec8Var4);
                                    fh8VarI2 = ec8Var4.i2(string);
                                    if (fh8VarI2 != null) {
                                        v(fh8VarI2);
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r7 = CurrentTimeMillis;
                            }
                        } else {
                            if (this.X == -1) {
                                ec8 ec8Var5 = this.z;
                                R(ec8Var5);
                                try {
                                    try {
                                        cursorRawQuery = ec8Var5.V1().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                        if (cursorRawQuery.moveToFirst()) {
                                            j = cursorRawQuery.getLong(0);
                                        }
                                    } catch (Throwable th4) {
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        throw th4;
                                    }
                                } catch (SQLiteException e4) {
                                    yg8 yg8Var3 = ((ni8) ((ko8) ec8Var5).y).C;
                                    ni8.g(yg8Var3);
                                    yg8Var3.D.c(e4, "Error querying raw events");
                                    if (cursorRawQuery != null) {
                                    }
                                    this.X = j;
                                    m(CurrentTimeMillis, strO1);
                                    this.S = false;
                                    M();
                                }
                                cursorRawQuery.close();
                                this.X = j;
                            }
                            m(CurrentTimeMillis, strO1);
                        }
                    } else {
                        q().L.b("Network not connected, ignoring upload request");
                        K();
                    }
                }
            }
            this.S = false;
            M();
        } catch (Throwable th5) {
            this.S = false;
            M();
            throw th5;
        }
    }

    public final void l0(uq8 uq8Var) {
        z().f1();
        k0();
        String str = uq8Var.x;
        lq7.i(str);
        uj8 uj8VarC = uj8.c(uq8Var.U, uq8Var.P);
        a(str);
        q().L.d(str, uj8VarC, "Setting storage consent for package");
        z().f1();
        k0();
        this.Y.put(str, uj8VarC);
        ec8 ec8Var = this.z;
        R(ec8Var);
        ec8Var.B1(str, uj8VarC);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0231 */
    /* JADX WARN: Code duplicated, block: B:115:0x024a */
    /* JADX WARN: Code duplicated, block: B:117:0x025a */
    /* JADX WARN: Code duplicated, block: B:119:0x0266 */
    /* JADX WARN: Code duplicated, block: B:149:0x038c */
    /* JADX WARN: Code duplicated, block: B:154:0x03e4 */
    /* JADX WARN: Code duplicated, block: B:179:0x0468 */
    /* JADX WARN: Code duplicated, block: B:17:0x006f */
    /* JADX WARN: Code duplicated, block: B:180:0x046e */
    /* JADX WARN: Code duplicated, block: B:191:0x04a0 */
    /* JADX WARN: Code duplicated, block: B:195:0x04ae */
    /* JADX WARN: Code duplicated, block: B:197:0x04c0 */
    /* JADX WARN: Code duplicated, block: B:203:0x0504 */
    /* JADX WARN: Code duplicated, block: B:206:0x0512 */
    /* JADX WARN: Code duplicated, block: B:208:0x052b */
    /* JADX WARN: Code duplicated, block: B:210:0x052e */
    /* JADX WARN: Code duplicated, block: B:212:0x0534 */
    /* JADX WARN: Code duplicated, block: B:213:0x0536 */
    /* JADX WARN: Code duplicated, block: B:214:0x0538 */
    /* JADX WARN: Code duplicated, block: B:215:0x053a */
    /* JADX WARN: Code duplicated, block: B:216:0x053c */
    /* JADX WARN: Code duplicated, block: B:217:0x0541 */
    /* JADX WARN: Code duplicated, block: B:220:0x0551 */
    /* JADX WARN: Code duplicated, block: B:222:0x0554 */
    /* JADX WARN: Code duplicated, block: B:223:0x0556 */
    /* JADX WARN: Code duplicated, block: B:228:0x058f */
    /* JADX WARN: Code duplicated, block: B:230:0x0593 */
    /* JADX WARN: Code duplicated, block: B:234:0x059c */
    /* JADX WARN: Code duplicated, block: B:237:0x05aa */
    /* JADX WARN: Code duplicated, block: B:240:0x05b4 */
    /* JADX WARN: Code duplicated, block: B:245:0x05d0 */
    /* JADX WARN: Code duplicated, block: B:248:0x05d7 */
    /* JADX WARN: Code duplicated, block: B:251:0x05ed */
    /* JADX WARN: Code duplicated, block: B:255:0x0600 */
    /* JADX WARN: Code duplicated, block: B:258:0x061c */
    /* JADX WARN: Code duplicated, block: B:261:0x0628 */
    /* JADX WARN: Code duplicated, block: B:265:0x0657 */
    /* JADX WARN: Code duplicated, block: B:267:0x0698 */
    /* JADX WARN: Code duplicated, block: B:269:0x06a4 */
    /* JADX WARN: Code duplicated, block: B:271:0x06ba */
    /* JADX WARN: Code duplicated, block: B:274:0x06c9 */
    /* JADX WARN: Code duplicated, block: B:276:0x06d5 */
    /* JADX WARN: Code duplicated, block: B:279:0x06ed */
    /* JADX WARN: Code duplicated, block: B:282:0x06f8 */
    /* JADX WARN: Code duplicated, block: B:283:0x0702 */
    /* JADX WARN: Code duplicated, block: B:287:0x0721 */
    /* JADX WARN: Code duplicated, block: B:291:0x0749 */
    /* JADX WARN: Code duplicated, block: B:295:0x075e */
    /* JADX WARN: Code duplicated, block: B:298:0x0771 */
    /* JADX WARN: Code duplicated, block: B:303:0x078f */
    /* JADX WARN: Code duplicated, block: B:305:0x07a5 */
    /* JADX WARN: Code duplicated, block: B:309:0x07b4 */
    /* JADX WARN: Code duplicated, block: B:311:0x07c0 */
    /* JADX WARN: Code duplicated, block: B:314:0x07db */
    /* JADX WARN: Code duplicated, block: B:319:0x0808 */
    /* JADX WARN: Code duplicated, block: B:321:0x0816 */
    /* JADX WARN: Code duplicated, block: B:323:0x0827 */
    /* JADX WARN: Code duplicated, block: B:324:0x0829 */
    /* JADX WARN: Code duplicated, block: B:327:0x082e */
    /* JADX WARN: Code duplicated, block: B:328:0x0830 */
    /* JADX WARN: Code duplicated, block: B:329:0x0832 */
    /* JADX WARN: Code duplicated, block: B:331:0x0836 */
    /* JADX WARN: Code duplicated, block: B:334:0x084a */
    /* JADX WARN: Code duplicated, block: B:340:0x087a */
    /* JADX WARN: Code duplicated, block: B:343:0x0892 */
    /* JADX WARN: Code duplicated, block: B:347:0x08a8 */
    /* JADX WARN: Code duplicated, block: B:350:0x08e8 */
    /* JADX WARN: Code duplicated, block: B:351:0x08eb */
    /* JADX WARN: Code duplicated, block: B:354:0x0900 */
    /* JADX WARN: Code duplicated, block: B:357:0x0939 */
    /* JADX WARN: Code duplicated, block: B:360:0x098a */
    /* JADX WARN: Code duplicated, block: B:362:0x09d8 */
    /* JADX WARN: Code duplicated, block: B:364:0x09e0 */
    /* JADX WARN: Code duplicated, block: B:366:0x09ed */
    /* JADX WARN: Code duplicated, block: B:369:0x09fb */
    /* JADX WARN: Code duplicated, block: B:371:0x09fe */
    /* JADX WARN: Code duplicated, block: B:374:0x0a0b */
    /* JADX WARN: Code duplicated, block: B:377:0x0a53 */
    /* JADX WARN: Code duplicated, block: B:379:0x0a77 */
    /* JADX WARN: Code duplicated, block: B:380:0x0a7b */
    /* JADX WARN: Code duplicated, block: B:381:0x0a8b */
    /* JADX WARN: Code duplicated, block: B:384:0x0a9b */
    /* JADX WARN: Code duplicated, block: B:386:0x0aaa */
    /* JADX WARN: Code duplicated, block: B:387:0x0ab3 */
    /* JADX WARN: Code duplicated, block: B:442:0x05c8 */
    /* JADX WARN: Code duplicated, block: B:443:0x05cd */
    /* JADX WARN: Code duplicated, block: B:444:? */
    /* JADX WARN: Code duplicated, block: B:445:0x0600 */
    /* JADX WARN: Code duplicated, block: B:447:0x07fc */
    /* JADX WARN: Code duplicated, block: B:449:0x07ee */
    /* JADX WARN: Code duplicated, block: B:450:0x0780 */
    /* JADX WARN: Code duplicated, block: B:452:0x073b */
    /* JADX WARN: Code duplicated, block: B:453:0x0753 */
    /* JADX WARN: Code duplicated, block: B:457:0x085f */
    /* JADX WARN: Code duplicated, block: B:458:0x0856 */
    /* JADX WARN: Code duplicated, block: B:459:? */
    /* JADX WARN: Code duplicated, block: B:463:0x0427 */
    /* JADX WARN: Code duplicated, block: B:467:0x0557 */
    /* JADX WARN: Code duplicated, block: B:484:? */
    /* JADX WARN: Code duplicated, block: B:485:? */
    /* JADX WARN: Code duplicated, block: B:488:? */
    /* JADX WARN: Code duplicated, block: B:489:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v20 */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v22 */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v29 */
    /* JADX WARN: Type inference failed for: r22v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v32 */
    /* JADX WARN: Type inference failed for: r22v33 */
    /* JADX WARN: Type inference failed for: r22v34 */
    /* JADX WARN: Type inference failed for: r22v35 */
    /* JADX WARN: Type inference failed for: r22v36 */
    /* JADX WARN: Type inference failed for: r22v37 */
    /* JADX WARN: Type inference failed for: r22v38 */
    /* JADX WARN: Type inference failed for: r22v39 */
    /* JADX WARN: Type inference failed for: r22v40 */
    /* JADX WARN: Type inference failed for: r22v41 */
    /* JADX WARN: Type inference failed for: r22v42 */
    /* JADX WARN: Type inference failed for: r22v43 */
    /* JADX WARN: Type inference failed for: r22v44 */
    /* JADX WARN: Type inference failed for: r22v45 */
    /* JADX WARN: Type inference failed for: r22v46 */
    /* JADX WARN: Type inference failed for: r22v47 */
    /* JADX WARN: Type inference failed for: r22v48 */
    /* JADX WARN: Type inference failed for: r22v49 */
    /* JADX WARN: Type inference failed for: r22v50 */
    /* JADX WARN: Type inference failed for: r22v51 */
    /* JADX WARN: Type inference failed for: r22v52 */
    /* JADX WARN: Type inference failed for: r23v2, types: [ni8] */
    /* JADX WARN: Type inference failed for: r23v20 */
    /* JADX WARN: Type inference failed for: r23v21 */
    /* JADX WARN: Type inference failed for: r23v22 */
    /* JADX WARN: Type inference failed for: r23v23 */
    /* JADX WARN: Type inference failed for: r23v24 */
    /* JADX WARN: Type inference failed for: r23v25, types: [ni8] */
    /* JADX WARN: Type inference failed for: r23v26 */
    /* JADX WARN: Type inference failed for: r23v27 */
    /* JADX WARN: Type inference failed for: r23v28 */
    /* JADX WARN: Type inference failed for: r23v30 */
    /* JADX WARN: Type inference failed for: r23v31 */
    /* JADX WARN: Type inference failed for: r23v32 */
    /* JADX WARN: Type inference failed for: r23v33 */
    /* JADX WARN: Type inference failed for: r33v0, types: [fp8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v68, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Type inference failed for: r8v64, types: [eo8] */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* JADX WARN: Type inference failed for: r8v86 */
    /* JADX WARN: Type inference failed for: r9v1, types: [ni8] */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v53, types: [ni8] */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    public final void m(long j, String str) throws Throwable {
        Throwable th;
        ?? r14;
        SQLiteException e;
        long j2;
        Cursor cursorQuery;
        ?? r22;
        List list;
        ?? r23;
        List<Pair> list2;
        pp8 pp8Var;
        wf8 wf8Var;
        boolean zQ1;
        sj8 sj8Var;
        int i;
        List list3;
        uj8 uj8VarA;
        sj8 sj8Var2;
        int i2;
        List listSubList;
        ji8 ji8VarV;
        int size;
        ArrayList arrayList;
        int i3;
        boolean zI;
        boolean zI2;
        boolean zQ2;
        so8 so8Var;
        qo8 qo8VarH1;
        List list4;
        ni8 ni8Var;
        mi8 mi8Var;
        ArrayList arrayList2;
        ol8 ol8Var;
        boolean z;
        Iterator it;
        String string;
        ji8 ji8VarW;
        String strT1;
        ArrayList arrayList3;
        Iterator it2;
        String strG;
        mi8 mi8Var2;
        String str2;
        ji8 ji8Var;
        int i4;
        Intent intent;
        Context contextD0;
        ji8 ji8VarV2;
        String strT2;
        boolean zIsEmpty;
        ol8 ol8Var2;
        ol8 ol8Var3;
        qo8 qo8Var;
        dh8 dh8Var;
        String strJ1;
        oi8 oi8Var;
        String strU;
        int i5;
        ArrayList arrayList4;
        Iterator it3;
        int i6;
        Long lValueOf;
        Long lValueOf2;
        boolean z2;
        boolean z3;
        boolean z4;
        List list5;
        boolean z5;
        boolean z6;
        zh8 zh8Var;
        List list6;
        boolean z7;
        ei8 ei8VarO1;
        ei8 ei8VarO2;
        zi8 zi8VarB;
        Iterator it4;
        String strU2;
        int i7;
        qi8 qi8Var;
        qi8 qi8Var2;
        List list7;
        boolean zIsEmpty2;
        ArrayList arrayList5;
        ec8 ec8VarE0;
        ni8 ni8Var2;
        ArrayList arrayList6;
        Throwable th2;
        ?? r15;
        SQLiteException e2;
        ni8 ni8Var3;
        ?? Query;
        List list8;
        Iterator it5;
        boolean z8;
        oi8 oi8Var2;
        gg8 gg8VarB1;
        ArrayList arrayList7;
        Iterator it6;
        int iO;
        Iterator it7;
        int i8;
        int i9;
        int iQ;
        SQLiteDatabase sQLiteDatabaseV1;
        long jCurrentTimeMillis;
        ?? r24;
        ?? r25;
        IOException e3;
        ?? r26;
        IOException e4;
        long jU;
        long jU2;
        String str3 = str;
        int iO1 = b0().o1(str3, xf8.h);
        int i10 = 0;
        int iMax = Math.max(0, b0().o1(str3, xf8.i));
        ec8 ec8VarE1 = e0();
        ?? r9 = (ni8) ((ko8) ec8VarE1).y;
        ec8VarE1.f1();
        ec8VarE1.h1();
        int i11 = 1;
        lq7.g(iO1 > 0);
        ?? r11 = iMax > 0 ? 1 : 0;
        lq7.g(r11);
        lq7.i(str3);
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseV2 = ec8VarE1.V1();
                    j2 = -1;
                    try {
                        r22 = "rowid";
                        String strValueOf = String.valueOf(iO1);
                        cursorQuery = sQLiteDatabaseV2.query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str3}, null, null, "rowid", strValueOf);
                        try {
                            if (cursorQuery.moveToFirst()) {
                                ArrayList arrayList8 = new ArrayList();
                                int length = 0;
                                ?? r8 = ec8VarE1;
                                ?? r10 = r9;
                                r22 = "rowid";
                                r9 = strValueOf;
                                while (true) {
                                    try {
                                        long j3 = cursorQuery.getLong(i10);
                                        try {
                                            byte[] blob = cursorQuery.getBlob(i11);
                                            dh8 dh8VarI0 = ((eo8) r8).z.i0();
                                            try {
                                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                byte[] bArr = new byte[1024];
                                                r22 = r8;
                                                r10 = r10;
                                                while (true) {
                                                    try {
                                                        int i12 = gZIPInputStream.read(bArr);
                                                        if (i12 <= 0) {
                                                            break;
                                                        }
                                                        r26 = r10;
                                                        try {
                                                            byteArrayOutputStream.write(bArr, 0, i12);
                                                            r10 = r26;
                                                        } catch (IOException e5) {
                                                            e4 = e5;
                                                        }
                                                    } catch (IOException e6) {
                                                        e4 = e6;
                                                        r26 = r10;
                                                    }
                                                    try {
                                                        ((ni8) ((ko8) dh8VarI0).y).q().k1().c(e4, "Failed to ungzip content");
                                                        throw e4;
                                                    } catch (IOException e7) {
                                                        e3 = e7;
                                                        r26.q().k1().d(yg8.o1(str3), e3, "Failed to unzip queued bundle. appId");
                                                        r22 = r22;
                                                        r9 = r26;
                                                        if (cursorQuery.moveToNext()) {
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                        cursorQuery.close();
                                                        list2 = arrayList8;
                                                        r23 = r22;
                                                        if (list2.isEmpty()) {
                                                            return;
                                                        }
                                                        pp8Var = pp8.y;
                                                        qb8 qb8VarB0 = b0();
                                                        wf8Var = xf8.h1;
                                                        zQ1 = qb8VarB0.q1(null, wf8Var);
                                                        sj8Var = sj8.z;
                                                        if (zQ1) {
                                                            if (!b0().q1(null, wf8Var)) {
                                                                i = 34;
                                                                list7 = list2;
                                                            } else if (a(str3).i(sj8Var)) {
                                                                i = 34;
                                                                arrayList5 = new ArrayList(list2.size());
                                                                ec8VarE0 = e0();
                                                                ni8Var2 = (ni8) ((ko8) ec8VarE0).y;
                                                                lq7.i(str3);
                                                                ec8VarE0.f1();
                                                                ec8VarE0.h1();
                                                                arrayList6 = new ArrayList();
                                                                try {
                                                                    try {
                                                                        try {
                                                                            sQLiteDatabaseV1 = ec8VarE0.V1();
                                                                            ni8Var2.h0().getClass();
                                                                            jCurrentTimeMillis = System.currentTimeMillis();
                                                                            Query = sQLiteDatabaseV1.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                                                            try {
                                                                                try {
                                                                                    if (Query.moveToFirst()) {
                                                                                        ni8Var3 = ni8Var2;
                                                                                        Query = Query;
                                                                                        Query = sQLiteDatabaseV1;
                                                                                        while (true) {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        arrayList6.add((zh8) ((yh8) dh8.T1(zh8.y(), Query.getBlob(0))).d());
                                                                                                    } catch (lm8 e8) {
                                                                                                        ni8Var3.q().I.d(yg8.o1(str3), e8, "Failed to parse stored NO_DATA mode event, appId");
                                                                                                    }
                                                                                                    if (!Query.moveToNext()) {
                                                                                                        break;
                                                                                                        break;
                                                                                                    } else {
                                                                                                        Query = Query;
                                                                                                        arrayList6 = arrayList6;
                                                                                                        Query = Query;
                                                                                                    }
                                                                                                } catch (SQLiteException e9) {
                                                                                                    e2 = e9;
                                                                                                    ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                                                                    list8 = Collections.EMPTY_LIST;
                                                                                                    if (Query != 0) {
                                                                                                        Query.close();
                                                                                                    }
                                                                                                }
                                                                                            } catch (SQLiteException e10) {
                                                                                                e2 = e10;
                                                                                                Query = Query;
                                                                                            }
                                                                                        }
                                                                                        Query.close();
                                                                                        try {
                                                                                            int iDelete = sQLiteDatabaseV1.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                                                                                            a20 a20VarN1 = ni8Var3.q().n1();
                                                                                            StringBuilder sb = new StringBuilder(String.valueOf(iDelete).length() + 34);
                                                                                            sb.append("Pruned ");
                                                                                            sb.append(iDelete);
                                                                                            sb.append(" NO_DATA mode events. appId");
                                                                                            a20VarN1.c(str3, sb.toString());
                                                                                        } catch (SQLiteException e11) {
                                                                                            e2 = e11;
                                                                                            Query = 0;
                                                                                            ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                                                            list8 = Collections.EMPTY_LIST;
                                                                                            if (Query != 0) {
                                                                                                Query.close();
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        arrayList6 = arrayList6;
                                                                                        Query.close();
                                                                                    }
                                                                                    list8 = arrayList6;
                                                                                } catch (Throwable th3) {
                                                                                    th2 = th3;
                                                                                    r23 = Query;
                                                                                    r15 = r23;
                                                                                    if (r15 != 0) {
                                                                                        r15.close();
                                                                                    }
                                                                                    throw th2;
                                                                                }
                                                                            } catch (SQLiteException e12) {
                                                                                e2 = e12;
                                                                                Query = Query;
                                                                                ni8Var3 = ni8Var2;
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th2 = th4;
                                                                            r15 = 0;
                                                                            if (r15 != 0) {
                                                                                r15.close();
                                                                            }
                                                                            throw th2;
                                                                        }
                                                                    } catch (SQLiteException e13) {
                                                                        e2 = e13;
                                                                        ni8Var3 = ni8Var2;
                                                                    }
                                                                    it5 = list2.iterator();
                                                                    z8 = true;
                                                                    while (it5.hasNext()) {
                                                                        Pair pair = (Pair) it5.next();
                                                                        oi8Var2 = (oi8) ((qi8) pair.first).h();
                                                                        if (z8) {
                                                                            List listV = oi8Var2.V();
                                                                            oi8Var2.b();
                                                                            ((qi8) ((xl8) oi8Var2).y).Z();
                                                                            oi8Var2.b();
                                                                            ((qi8) ((xl8) oi8Var2).y).Y(list8);
                                                                            oi8Var2.b();
                                                                            ((qi8) ((xl8) oi8Var2).y).Y(listV);
                                                                            z8 = false;
                                                                        }
                                                                        qh8 qh8VarP = uh8.p();
                                                                        gg8VarB1 = c0().B1(str3);
                                                                        arrayList7 = new ArrayList();
                                                                        if (gg8VarB1 != null) {
                                                                            it6 = gg8VarB1.o().iterator();
                                                                            while (it6.hasNext()) {
                                                                                uf8 uf8Var = (uf8) it6.next();
                                                                                Iterator it8 = it5;
                                                                                rh8 rh8VarO = sh8.o();
                                                                                boolean z9 = z8;
                                                                                iO = uf8Var.o() - 1;
                                                                                List list9 = list8;
                                                                                if (iO == 1) {
                                                                                    it7 = it6;
                                                                                    i8 = 3;
                                                                                    i9 = 2;
                                                                                } else if (iO != 2) {
                                                                                    it7 = it6;
                                                                                    i8 = 3;
                                                                                    if (iO == 3) {
                                                                                        i9 = 4;
                                                                                    } else if (iO != 4) {
                                                                                        i9 = 1;
                                                                                    } else {
                                                                                        i9 = 5;
                                                                                    }
                                                                                } else {
                                                                                    it7 = it6;
                                                                                    i8 = 3;
                                                                                    i9 = 3;
                                                                                }
                                                                                rh8VarO.g(i9);
                                                                                iQ = uf8Var.q() - 1;
                                                                                if (iQ == 1) {
                                                                                    i8 = 2;
                                                                                } else if (iQ != 2) {
                                                                                    i8 = 1;
                                                                                }
                                                                                rh8VarO.h(i8);
                                                                                arrayList7.add((sh8) rh8VarO.d());
                                                                                it5 = it8;
                                                                                list8 = list9;
                                                                                z8 = z9;
                                                                                it6 = it7;
                                                                            }
                                                                        }
                                                                        Iterator it9 = it5;
                                                                        boolean z10 = z8;
                                                                        List list10 = list8;
                                                                        qh8VarP.g(arrayList7);
                                                                        oi8Var2.E(qh8VarP);
                                                                        arrayList5.add(Pair.create((qi8) oi8Var2.d(), (Long) pair.second));
                                                                        it5 = it9;
                                                                        list8 = list10;
                                                                        z8 = z10;
                                                                    }
                                                                    list7 = arrayList5;
                                                                } catch (Throwable th5) {
                                                                    th2 = th5;
                                                                }
                                                            } else {
                                                                i = 34;
                                                                arrayList5 = new ArrayList(list2.size());
                                                                ec8VarE0 = e0();
                                                                ni8Var2 = (ni8) ((ko8) ec8VarE0).y;
                                                                lq7.i(str3);
                                                                ec8VarE0.f1();
                                                                ec8VarE0.h1();
                                                                arrayList6 = new ArrayList();
                                                                try {
                                                                    try {
                                                                        try {
                                                                            sQLiteDatabaseV1 = ec8VarE0.V1();
                                                                            ni8Var2.h0().getClass();
                                                                            jCurrentTimeMillis = System.currentTimeMillis();
                                                                            Query = sQLiteDatabaseV1.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                                                            try {
                                                                                try {
                                                                                    if (Query.moveToFirst()) {
                                                                                        ni8Var3 = ni8Var2;
                                                                                        Query = Query;
                                                                                        Query = sQLiteDatabaseV1;
                                                                                        while (true) {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        arrayList6.add((zh8) ((yh8) dh8.T1(zh8.y(), Query.getBlob(0))).d());
                                                                                                    } catch (lm8 e14) {
                                                                                                        ni8Var3.q().I.d(yg8.o1(str3), e14, "Failed to parse stored NO_DATA mode event, appId");
                                                                                                    }
                                                                                                    if (!Query.moveToNext()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    Query = Query;
                                                                                                    arrayList6 = arrayList6;
                                                                                                    Query = Query;
                                                                                                } catch (SQLiteException e15) {
                                                                                                    e2 = e15;
                                                                                                    ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                                                                    list8 = Collections.EMPTY_LIST;
                                                                                                    if (Query != 0) {
                                                                                                        Query.close();
                                                                                                    }
                                                                                                }
                                                                                            } catch (SQLiteException e16) {
                                                                                                e2 = e16;
                                                                                                Query = Query;
                                                                                            }
                                                                                        }
                                                                                        Query.close();
                                                                                        try {
                                                                                            int iDelete2 = sQLiteDatabaseV1.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                                                                                            a20 a20VarN2 = ni8Var3.q().n1();
                                                                                            StringBuilder sb2 = new StringBuilder(String.valueOf(iDelete2).length() + 34);
                                                                                            sb2.append("Pruned ");
                                                                                            sb2.append(iDelete2);
                                                                                            sb2.append(" NO_DATA mode events. appId");
                                                                                            a20VarN2.c(str3, sb2.toString());
                                                                                        } catch (SQLiteException e17) {
                                                                                            e2 = e17;
                                                                                            Query = 0;
                                                                                            ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                                                            list8 = Collections.EMPTY_LIST;
                                                                                            if (Query != 0) {
                                                                                                Query.close();
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        arrayList6 = arrayList6;
                                                                                        Query.close();
                                                                                    }
                                                                                    list8 = arrayList6;
                                                                                } catch (Throwable th6) {
                                                                                    th2 = th6;
                                                                                    r23 = Query;
                                                                                    r15 = r23;
                                                                                    if (r15 != 0) {
                                                                                        r15.close();
                                                                                    }
                                                                                    throw th2;
                                                                                }
                                                                            } catch (SQLiteException e18) {
                                                                                e2 = e18;
                                                                                Query = Query;
                                                                                ni8Var3 = ni8Var2;
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            th2 = th7;
                                                                            r15 = 0;
                                                                            if (r15 != 0) {
                                                                                r15.close();
                                                                            }
                                                                            throw th2;
                                                                        }
                                                                    } catch (SQLiteException e19) {
                                                                        e2 = e19;
                                                                        ni8Var3 = ni8Var2;
                                                                    }
                                                                    it5 = list2.iterator();
                                                                    z8 = true;
                                                                    while (it5.hasNext()) {
                                                                        Pair pair2 = (Pair) it5.next();
                                                                        oi8Var2 = (oi8) ((qi8) pair2.first).h();
                                                                        if (z8) {
                                                                            List listV2 = oi8Var2.V();
                                                                            oi8Var2.b();
                                                                            ((qi8) ((xl8) oi8Var2).y).Z();
                                                                            oi8Var2.b();
                                                                            ((qi8) ((xl8) oi8Var2).y).Y(list8);
                                                                            oi8Var2.b();
                                                                            ((qi8) ((xl8) oi8Var2).y).Y(listV2);
                                                                            z8 = false;
                                                                        }
                                                                        qh8 qh8VarP2 = uh8.p();
                                                                        gg8VarB1 = c0().B1(str3);
                                                                        arrayList7 = new ArrayList();
                                                                        if (gg8VarB1 != null) {
                                                                            it6 = gg8VarB1.o().iterator();
                                                                            while (it6.hasNext()) {
                                                                                uf8 uf8Var2 = (uf8) it6.next();
                                                                                Iterator it10 = it5;
                                                                                rh8 rh8VarO2 = sh8.o();
                                                                                boolean z11 = z8;
                                                                                iO = uf8Var2.o() - 1;
                                                                                List list11 = list8;
                                                                                if (iO == 1) {
                                                                                    it7 = it6;
                                                                                    i8 = 3;
                                                                                    i9 = 2;
                                                                                } else if (iO != 2) {
                                                                                    it7 = it6;
                                                                                    i8 = 3;
                                                                                    if (iO == 3) {
                                                                                        i9 = 4;
                                                                                    } else if (iO != 4) {
                                                                                        i9 = 1;
                                                                                    } else {
                                                                                        i9 = 5;
                                                                                    }
                                                                                } else {
                                                                                    it7 = it6;
                                                                                    i8 = 3;
                                                                                    i9 = 3;
                                                                                }
                                                                                rh8VarO2.g(i9);
                                                                                iQ = uf8Var2.q() - 1;
                                                                                if (iQ == 1) {
                                                                                    i8 = 2;
                                                                                } else if (iQ != 2) {
                                                                                    i8 = 1;
                                                                                }
                                                                                rh8VarO2.h(i8);
                                                                                arrayList7.add((sh8) rh8VarO2.d());
                                                                                it5 = it10;
                                                                                list8 = list11;
                                                                                z8 = z11;
                                                                                it6 = it7;
                                                                            }
                                                                        }
                                                                        Iterator it11 = it5;
                                                                        boolean z12 = z8;
                                                                        List list12 = list8;
                                                                        qh8VarP2.g(arrayList7);
                                                                        oi8Var2.E(qh8VarP2);
                                                                        arrayList5.add(Pair.create((qi8) oi8Var2.d(), (Long) pair2.second));
                                                                        it5 = it11;
                                                                        list8 = list12;
                                                                        z8 = z12;
                                                                    }
                                                                    list7 = arrayList5;
                                                                } catch (Throwable th8) {
                                                                    th2 = th8;
                                                                }
                                                            }
                                                            zIsEmpty2 = list7.isEmpty();
                                                            list3 = list7;
                                                            if (zIsEmpty2) {
                                                                return;
                                                            }
                                                        } else {
                                                            i = 34;
                                                            list3 = list2;
                                                        }
                                                        uj8VarA = a(str3);
                                                        sj8Var2 = sj8.y;
                                                        if (!uj8VarA.i(sj8Var2)) {
                                                            i2 = 0;
                                                            listSubList = list3;
                                                            break;
                                                        }
                                                        it4 = list3.iterator();
                                                        while (true) {
                                                            if (!it4.hasNext()) {
                                                                strU2 = null;
                                                                break;
                                                            }
                                                            qi8Var2 = (qi8) ((Pair) it4.next()).first;
                                                            if (!qi8Var2.u().isEmpty()) {
                                                                strU2 = qi8Var2.u();
                                                                break;
                                                            }
                                                        }
                                                        if (strU2 == null) {
                                                            i2 = 0;
                                                            listSubList = list3;
                                                            break;
                                                        }
                                                        i7 = 0;
                                                        while (true) {
                                                            if (i7 >= list3.size()) {
                                                                i2 = 0;
                                                                listSubList = list3;
                                                                break;
                                                            }
                                                            qi8Var = (qi8) ((Pair) list3.get(i7)).first;
                                                            if (!qi8Var.u().isEmpty()) {
                                                                i2 = 0;
                                                                listSubList = list3.subList(0, i7);
                                                                break;
                                                            }
                                                            i7++;
                                                        }
                                                        ji8VarV = mi8.v();
                                                        size = listSubList.size();
                                                        arrayList = new ArrayList(listSubList.size());
                                                        if (b0().h1(str3)) {
                                                            i3 = i2;
                                                        } else {
                                                            i3 = i2;
                                                        }
                                                        zI = a(str3).i(sj8Var2);
                                                        zI2 = a(str3).i(sj8Var);
                                                        zQ2 = b0().q1(str3, xf8.M0);
                                                        so8Var = this.G;
                                                        qo8VarH1 = so8Var.h1(str3);
                                                        list4 = listSubList;
                                                        while (true) {
                                                            ni8Var = this.I;
                                                            if (i2 >= size) {
                                                                break;
                                                            }
                                                            oi8Var = (oi8) ((qi8) ((Pair) list4.get(i2)).first).h();
                                                            int i13 = size;
                                                            arrayList.add((Long) ((Pair) list4.get(i2)).second);
                                                            b0().l1();
                                                            oi8Var.s();
                                                            oi8Var.b();
                                                            ((qi8) ((xl8) oi8Var).y).e0(j);
                                                            ni8Var.getClass();
                                                            oi8Var.J();
                                                            if (i3 == 0) {
                                                                oi8Var.b();
                                                                ((qi8) ((xl8) oi8Var).y).R0();
                                                            }
                                                            if (!zI) {
                                                                oi8Var.b();
                                                                ((qi8) ((xl8) oi8Var).y).y1();
                                                                oi8Var.b();
                                                                ((qi8) ((xl8) oi8Var).y).A1();
                                                            }
                                                            if (!zI2) {
                                                                oi8Var.b();
                                                                ((qi8) ((xl8) oi8Var).y).C1();
                                                            }
                                                            r(str3, oi8Var);
                                                            if (!zQ2) {
                                                                oi8Var.b();
                                                                ((qi8) ((xl8) oi8Var).y).Y0();
                                                            }
                                                            if (!zI2) {
                                                                oi8Var.b();
                                                                ((qi8) ((xl8) oi8Var).y).K1();
                                                            }
                                                            strU = ((qi8) ((xl8) oi8Var).y).u();
                                                            if (TextUtils.isEmpty(strU)) {
                                                                i5 = i3;
                                                            } else {
                                                                i5 = i3;
                                                                if (!strU.equals("00000000-0000-0000-0000-000000000000")) {
                                                                    i6 = i2;
                                                                    z4 = zI2;
                                                                    list5 = list4;
                                                                    z5 = zQ2;
                                                                }
                                                                if (oi8Var.W() != 0) {
                                                                    if (b0().q1(str3, xf8.C0)) {
                                                                        oi8Var.Q(i0().R1(((qi8) oi8Var.d()).a()));
                                                                    }
                                                                    zi8VarB = qo8VarH1.b();
                                                                    if (zi8VarB != null) {
                                                                        oi8Var.B(zi8VarB);
                                                                    }
                                                                    ji8VarV.b();
                                                                    ((mi8) ((xl8) ji8VarV).y).y((qi8) oi8Var.d());
                                                                }
                                                                i2 = i6 + 1;
                                                                i3 = i5;
                                                                size = i13;
                                                                list4 = list5;
                                                                zI2 = z4;
                                                                zQ2 = z5;
                                                            }
                                                            arrayList4 = new ArrayList(oi8Var.V());
                                                            it3 = arrayList4.iterator();
                                                            i6 = i2;
                                                            lValueOf = null;
                                                            lValueOf2 = null;
                                                            z2 = false;
                                                            z3 = false;
                                                            while (it3.hasNext()) {
                                                                z6 = zI2;
                                                                zh8Var = (zh8) it3.next();
                                                                list6 = list4;
                                                                z7 = zQ2;
                                                                if ("_fx".equals(zh8Var.r())) {
                                                                    it3.remove();
                                                                    z2 = true;
                                                                    z3 = true;
                                                                } else if ("_f".equals(zh8Var.r())) {
                                                                    i0();
                                                                    ei8VarO1 = dh8.o1("_pfo", zh8Var);
                                                                    if (ei8VarO1 != null) {
                                                                        lValueOf = Long.valueOf(ei8VarO1.t());
                                                                    }
                                                                    i0();
                                                                    ei8VarO2 = dh8.o1("_uwa", zh8Var);
                                                                    if (ei8VarO2 != null) {
                                                                        lValueOf2 = Long.valueOf(ei8VarO2.t());
                                                                    }
                                                                    z3 = true;
                                                                } else {
                                                                    list4 = list6;
                                                                    zI2 = z6;
                                                                    zQ2 = z7;
                                                                }
                                                            }
                                                            z4 = zI2;
                                                            list5 = list4;
                                                            z5 = zQ2;
                                                            if (z2) {
                                                                oi8Var.b();
                                                                ((qi8) ((xl8) oi8Var).y).Z();
                                                                oi8Var.b();
                                                                ((qi8) ((xl8) oi8Var).y).Y(arrayList4);
                                                            }
                                                            if (z3) {
                                                                p(oi8Var.o(), true, lValueOf, lValueOf2);
                                                            }
                                                            if (oi8Var.W() != 0) {
                                                                if (b0().q1(str3, xf8.C0)) {
                                                                    oi8Var.Q(i0().R1(((qi8) oi8Var.d()).a()));
                                                                }
                                                                zi8VarB = qo8VarH1.b();
                                                                if (zi8VarB != null) {
                                                                    oi8Var.B(zi8VarB);
                                                                }
                                                                ji8VarV.b();
                                                                ((mi8) ((xl8) ji8VarV).y).y((qi8) oi8Var.d());
                                                            }
                                                            i2 = i6 + 1;
                                                            i3 = i5;
                                                            size = i13;
                                                            list4 = list5;
                                                            zI2 = z4;
                                                            zQ2 = z5;
                                                        }
                                                        if (((mi8) ((xl8) ji8VarV).y).p() == 0) {
                                                            k(arrayList);
                                                            u(false, 204, null, null, str3, Collections.EMPTY_LIST);
                                                            return;
                                                        }
                                                        mi8Var = (mi8) ji8VarV.d();
                                                        arrayList2 = new ArrayList();
                                                        ol8Var = qo8VarH1.c;
                                                        if (ol8Var == ol8.B) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        if (ol8Var == ol8.A) {
                                                            it = ((mi8) ji8VarV.d()).o().iterator();
                                                            while (true) {
                                                                if (it.hasNext()) {
                                                                    if (((qi8) it.next()).M()) {
                                                                        string = UUID.randomUUID().toString();
                                                                        break;
                                                                    }
                                                                } else {
                                                                    string = null;
                                                                    break;
                                                                }
                                                            }
                                                            mi8 mi8Var3 = (mi8) ji8VarV.d();
                                                            z().f1();
                                                            k0();
                                                            ji8VarW = mi8.w(mi8Var3);
                                                            if (!TextUtils.isEmpty(string)) {
                                                                ji8VarW.b();
                                                                ((mi8) ((xl8) ji8VarW).y).B(string);
                                                            }
                                                            strT1 = c0().t1(str3);
                                                            if (!TextUtils.isEmpty(strT1)) {
                                                                ji8VarW.h(strT1);
                                                            }
                                                            arrayList3 = new ArrayList();
                                                            it2 = mi8Var3.o().iterator();
                                                            while (it2.hasNext()) {
                                                                oi8 oi8VarU = qi8.U((qi8) it2.next());
                                                                oi8VarU.b();
                                                                ((qi8) ((xl8) oi8VarU).y).R0();
                                                                arrayList3.add((qi8) oi8VarU.d());
                                                            }
                                                            ji8VarW.b();
                                                            ((mi8) ((xl8) ji8VarW).y).A();
                                                            ji8VarW.b();
                                                            ((mi8) ((xl8) ji8VarW).y).z(arrayList3);
                                                            a20 a20VarN3 = q().n1();
                                                            if (TextUtils.isEmpty(string)) {
                                                                strG = "null";
                                                            } else {
                                                                strG = ji8VarW.g();
                                                            }
                                                            a20VarN3.c(strG, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                                                            mi8Var2 = (mi8) ji8VarW.d();
                                                            if (TextUtils.isEmpty(string)) {
                                                                str2 = null;
                                                            } else {
                                                                mi8 mi8Var4 = (mi8) ji8VarV.d();
                                                                z().f1();
                                                                k0();
                                                                ji8VarV2 = mi8.v();
                                                                q().n1().c(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                                                ji8VarV2.b();
                                                                ((mi8) ((xl8) ji8VarV2).y).B(string);
                                                                for (qi8 qi8Var3 : mi8Var4.o()) {
                                                                    oi8 oi8VarT = qi8.T();
                                                                    String strN = qi8Var3.N();
                                                                    oi8VarT.b();
                                                                    ((qi8) ((xl8) oi8VarT).y).Q0(strN);
                                                                    int iJ0 = qi8Var3.J0();
                                                                    oi8VarT.b();
                                                                    ((qi8) ((xl8) oi8VarT).y).i1(iJ0);
                                                                    ji8VarV2.b();
                                                                    ((mi8) ((xl8) ji8VarV2).y).y((qi8) oi8VarT.d());
                                                                }
                                                                mi8 mi8Var5 = (mi8) ji8VarV2.d();
                                                                strT2 = ((eo8) so8Var).z.c0().t1(str3);
                                                                zIsEmpty = TextUtils.isEmpty(strT2);
                                                                ol8Var2 = ol8.z;
                                                                ol8Var3 = ol8.C;
                                                                if (zIsEmpty) {
                                                                    str2 = null;
                                                                    String str4 = (String) xf8.s.a(null);
                                                                    if (z) {
                                                                        ol8Var2 = ol8Var3;
                                                                    }
                                                                    qo8Var = new qo8(str4, Collections.EMPTY_MAP, ol8Var2, null);
                                                                } else {
                                                                    Uri uri = Uri.parse((String) xf8.s.a(null));
                                                                    Uri.Builder builderBuildUpon = uri.buildUpon();
                                                                    String authority = uri.getAuthority();
                                                                    StringBuilder sb3 = new StringBuilder(String.valueOf(strT2).length() + 1 + String.valueOf(authority).length());
                                                                    sb3.append(strT2);
                                                                    sb3.append(".");
                                                                    sb3.append(authority);
                                                                    builderBuildUpon.authority(sb3.toString());
                                                                    String string2 = builderBuildUpon.build().toString();
                                                                    if (z) {
                                                                        ol8Var2 = ol8Var3;
                                                                    }
                                                                    str2 = null;
                                                                    qo8Var = new qo8(string2, Collections.EMPTY_MAP, ol8Var2, null);
                                                                }
                                                                arrayList2.add(Pair.create(mi8Var5, qo8Var));
                                                            }
                                                            if (z) {
                                                                ji8Var = (ji8) mi8Var2.h();
                                                                for (i4 = 0; i4 < mi8Var2.p(); i4++) {
                                                                    oi8 oi8Var3 = (oi8) mi8Var2.q(i4).h();
                                                                    oi8Var3.b0();
                                                                    oi8Var3.C(j);
                                                                    ji8Var.b();
                                                                    ((mi8) ((xl8) ji8Var).y).x(i4, (qi8) oi8Var3.d());
                                                                }
                                                                arrayList2.add(Pair.create((mi8) ji8Var.d(), qo8VarH1));
                                                                k(arrayList);
                                                                u(false, 204, null, null, str, arrayList2);
                                                                if (n(str, qo8VarH1.a())) {
                                                                    q().n1().c(str, "[sgtm] Sending sgtm batches available notification to app");
                                                                    intent = new Intent();
                                                                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                                    intent.setPackage(str);
                                                                    contextD0 = ni8Var.d0();
                                                                    if (Build.VERSION.SDK_INT < i) {
                                                                        contextD0.sendBroadcast(intent);
                                                                        return;
                                                                    } else {
                                                                        a44.k(contextD0, intent, a44.d(a44.c(a44.b())));
                                                                        return;
                                                                    }
                                                                }
                                                                return;
                                                            }
                                                            str3 = str;
                                                            mi8Var = mi8Var2;
                                                        } else if (z) {
                                                            z = true;
                                                            it = ((mi8) ji8VarV.d()).o().iterator();
                                                            while (true) {
                                                                if (it.hasNext()) {
                                                                    if (((qi8) it.next()).M()) {
                                                                        string = UUID.randomUUID().toString();
                                                                        break;
                                                                    }
                                                                } else {
                                                                    string = null;
                                                                    break;
                                                                }
                                                            }
                                                            mi8 mi8Var6 = (mi8) ji8VarV.d();
                                                            z().f1();
                                                            k0();
                                                            ji8VarW = mi8.w(mi8Var6);
                                                            if (!TextUtils.isEmpty(string)) {
                                                                ji8VarW.b();
                                                                ((mi8) ((xl8) ji8VarW).y).B(string);
                                                            }
                                                            strT1 = c0().t1(str3);
                                                            if (!TextUtils.isEmpty(strT1)) {
                                                                ji8VarW.h(strT1);
                                                            }
                                                            arrayList3 = new ArrayList();
                                                            it2 = mi8Var6.o().iterator();
                                                            while (it2.hasNext()) {
                                                                oi8 oi8VarU2 = qi8.U((qi8) it2.next());
                                                                oi8VarU2.b();
                                                                ((qi8) ((xl8) oi8VarU2).y).R0();
                                                                arrayList3.add((qi8) oi8VarU2.d());
                                                            }
                                                            ji8VarW.b();
                                                            ((mi8) ((xl8) ji8VarW).y).A();
                                                            ji8VarW.b();
                                                            ((mi8) ((xl8) ji8VarW).y).z(arrayList3);
                                                            a20 a20VarN4 = q().n1();
                                                            if (TextUtils.isEmpty(string)) {
                                                                strG = "null";
                                                            } else {
                                                                strG = ji8VarW.g();
                                                            }
                                                            a20VarN4.c(strG, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                                                            mi8Var2 = (mi8) ji8VarW.d();
                                                            if (TextUtils.isEmpty(string)) {
                                                                mi8 mi8Var7 = (mi8) ji8VarV.d();
                                                                z().f1();
                                                                k0();
                                                                ji8VarV2 = mi8.v();
                                                                q().n1().c(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                                                ji8VarV2.b();
                                                                ((mi8) ((xl8) ji8VarV2).y).B(string);
                                                                while (r0.hasNext()) {
                                                                    oi8 oi8VarT2 = qi8.T();
                                                                    String strN2 = qi8Var3.N();
                                                                    oi8VarT2.b();
                                                                    ((qi8) ((xl8) oi8VarT2).y).Q0(strN2);
                                                                    int iJ1 = qi8Var3.J0();
                                                                    oi8VarT2.b();
                                                                    ((qi8) ((xl8) oi8VarT2).y).i1(iJ1);
                                                                    ji8VarV2.b();
                                                                    ((mi8) ((xl8) ji8VarV2).y).y((qi8) oi8VarT2.d());
                                                                }
                                                                mi8 mi8Var8 = (mi8) ji8VarV2.d();
                                                                strT2 = ((eo8) so8Var).z.c0().t1(str3);
                                                                zIsEmpty = TextUtils.isEmpty(strT2);
                                                                ol8Var2 = ol8.z;
                                                                ol8Var3 = ol8.C;
                                                                if (zIsEmpty) {
                                                                    Uri uri2 = Uri.parse((String) xf8.s.a(null));
                                                                    Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                                                                    String authority2 = uri2.getAuthority();
                                                                    StringBuilder sb4 = new StringBuilder(String.valueOf(strT2).length() + 1 + String.valueOf(authority2).length());
                                                                    sb4.append(strT2);
                                                                    sb4.append(".");
                                                                    sb4.append(authority2);
                                                                    builderBuildUpon2.authority(sb4.toString());
                                                                    String string3 = builderBuildUpon2.build().toString();
                                                                    if (z) {
                                                                        ol8Var2 = ol8Var3;
                                                                    }
                                                                    str2 = null;
                                                                    qo8Var = new qo8(string3, Collections.EMPTY_MAP, ol8Var2, null);
                                                                } else {
                                                                    str2 = null;
                                                                    String str5 = (String) xf8.s.a(null);
                                                                    if (z) {
                                                                        ol8Var2 = ol8Var3;
                                                                    }
                                                                    qo8Var = new qo8(str5, Collections.EMPTY_MAP, ol8Var2, null);
                                                                }
                                                                arrayList2.add(Pair.create(mi8Var8, qo8Var));
                                                            } else {
                                                                str2 = null;
                                                            }
                                                            if (z) {
                                                                ji8Var = (ji8) mi8Var2.h();
                                                                while (i4 < mi8Var2.p()) {
                                                                    oi8 oi8Var4 = (oi8) mi8Var2.q(i4).h();
                                                                    oi8Var4.b0();
                                                                    oi8Var4.C(j);
                                                                    ji8Var.b();
                                                                    ((mi8) ((xl8) ji8Var).y).x(i4, (qi8) oi8Var4.d());
                                                                }
                                                                arrayList2.add(Pair.create((mi8) ji8Var.d(), qo8VarH1));
                                                                k(arrayList);
                                                                u(false, 204, null, null, str, arrayList2);
                                                                if (n(str, qo8VarH1.a())) {
                                                                    q().n1().c(str, "[sgtm] Sending sgtm batches available notification to app");
                                                                    intent = new Intent();
                                                                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                                    intent.setPackage(str);
                                                                    contextD0 = ni8Var.d0();
                                                                    if (Build.VERSION.SDK_INT < i) {
                                                                        contextD0.sendBroadcast(intent);
                                                                        return;
                                                                    } else {
                                                                        a44.k(contextD0, intent, a44.d(a44.c(a44.b())));
                                                                        return;
                                                                    }
                                                                }
                                                                return;
                                                            }
                                                            str3 = str;
                                                            mi8Var = mi8Var2;
                                                        } else {
                                                            str2 = null;
                                                        }
                                                        dh8Var = this.y;
                                                        R(dh8Var);
                                                        if (dh8Var.A1()) {
                                                            if (Log.isLoggable(q().q1(), 2)) {
                                                                strJ1 = i0().J1(mi8Var);
                                                            } else {
                                                                strJ1 = str2;
                                                            }
                                                            i0();
                                                            byte[] bArrA = mi8Var.a();
                                                            k(arrayList);
                                                            this.F.G.h(j);
                                                            q().n1().e(str3, Integer.valueOf(bArrA.length), strJ1, "Uploading data. app, uncompressed size, data");
                                                            this.R = true;
                                                            R(dh8Var);
                                                            dh8Var.E1(str3, qo8VarH1, mi8Var, new aw4(this, str3, arrayList2));
                                                        }
                                                    }
                                                }
                                                gZIPInputStream.close();
                                                byteArrayInputStream.close();
                                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                if (!arrayList8.isEmpty() && byteArray.length + length > iMax) {
                                                    break;
                                                }
                                                try {
                                                    oi8 oi8Var5 = (oi8) dh8.T1(qi8.T(), byteArray);
                                                    if (!arrayList8.isEmpty()) {
                                                        qi8 qi8Var4 = (qi8) ((Pair) arrayList8.get(0)).first;
                                                        qi8 qi8Var5 = (qi8) oi8Var5.d();
                                                        if (!qi8Var4.t0().equals(qi8Var5.t0()) || !qi8Var4.A0().equals(qi8Var5.A0()) || qi8Var4.C0() != qi8Var5.C0() || !qi8Var4.E0().equals(qi8Var5.E0())) {
                                                            break;
                                                        }
                                                        Iterator it12 = qi8Var4.T1().iterator();
                                                        while (true) {
                                                            if (!it12.hasNext()) {
                                                                jU = -1;
                                                                break;
                                                            }
                                                            bj8 bj8Var = (bj8) it12.next();
                                                            Iterator it13 = it12;
                                                            if ("_npa".equals(bj8Var.q())) {
                                                                jU = bj8Var.u();
                                                                break;
                                                            }
                                                            it12 = it13;
                                                        }
                                                        Iterator it14 = qi8Var5.T1().iterator();
                                                        while (true) {
                                                            if (!it14.hasNext()) {
                                                                jU2 = -1;
                                                                break;
                                                            }
                                                            bj8 bj8Var2 = (bj8) it14.next();
                                                            if ("_npa".equals(bj8Var2.q())) {
                                                                jU2 = bj8Var2.u();
                                                                break;
                                                            }
                                                        }
                                                        if (jU != jU2) {
                                                            break;
                                                        }
                                                    }
                                                    if (!cursorQuery.isNull(2)) {
                                                        int i14 = cursorQuery.getInt(2);
                                                        oi8Var5.b();
                                                        ((qi8) ((xl8) oi8Var5).y).S0(i14);
                                                    }
                                                    length += byteArray.length;
                                                    arrayList8.add(Pair.create((qi8) oi8Var5.d(), Long.valueOf(j3)));
                                                } catch (IOException e20) {
                                                    r10.q().k1().d(yg8.o1(str3), e20, "Failed to merge queued bundle. appId");
                                                }
                                                r9 = r10;
                                                r22 = r22;
                                                if (cursorQuery.moveToNext() || length > iMax) {
                                                    break;
                                                    break;
                                                }
                                                r8 = r22;
                                                r10 = r9;
                                                i10 = 0;
                                                i11 = 1;
                                                r22 = r22;
                                                r9 = r9;
                                            } catch (IOException e21) {
                                                e4 = e21;
                                                r22 = r8;
                                            }
                                        } catch (IOException e22) {
                                            e3 = e22;
                                            r22 = r8;
                                            r26 = r10;
                                        }
                                    } catch (SQLiteException e23) {
                                        e = e23;
                                        r9.q().k1().d(yg8.o1(str3), e, "Error querying bundles. appId");
                                        list = Collections.EMPTY_LIST;
                                        r25 = r22;
                                        r24 = r22;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                            r24 = r25;
                                        }
                                        list2 = list;
                                        r23 = r24;
                                    }
                                }
                                cursorQuery.close();
                                list2 = arrayList8;
                                r23 = r22;
                            } else {
                                list = Collections.EMPTY_LIST;
                                r25 = "rowid";
                                cursorQuery.close();
                                r24 = r25;
                                list2 = list;
                                r23 = r24;
                            }
                        } catch (SQLiteException e24) {
                            e = e24;
                            r9 = r9;
                        }
                    } catch (SQLiteException e25) {
                        e = e25;
                        cursorQuery = null;
                        r9.q().k1().d(yg8.o1(str3), e, "Error querying bundles. appId");
                        list = Collections.EMPTY_LIST;
                        r25 = r22;
                        r24 = r22;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            r24 = r25;
                        }
                        list2 = list;
                        r23 = r24;
                        if (list2.isEmpty()) {
                            return;
                        }
                        pp8Var = pp8.y;
                        qb8 qb8VarB1 = b0();
                        wf8Var = xf8.h1;
                        zQ1 = qb8VarB1.q1(null, wf8Var);
                        sj8Var = sj8.z;
                        if (zQ1) {
                            if (!b0().q1(null, wf8Var)) {
                                i = 34;
                                list7 = list2;
                            } else if (a(str3).i(sj8Var)) {
                                i = 34;
                                arrayList5 = new ArrayList(list2.size());
                                ec8VarE0 = e0();
                                ni8Var2 = (ni8) ((ko8) ec8VarE0).y;
                                lq7.i(str3);
                                ec8VarE0.f1();
                                ec8VarE0.h1();
                                arrayList6 = new ArrayList();
                                try {
                                    try {
                                        try {
                                            sQLiteDatabaseV1 = ec8VarE0.V1();
                                            ni8Var2.h0().getClass();
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            Query = sQLiteDatabaseV1.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                            try {
                                                try {
                                                    if (Query.moveToFirst()) {
                                                        ni8Var3 = ni8Var2;
                                                        Query = Query;
                                                        Query = sQLiteDatabaseV1;
                                                        while (true) {
                                                            try {
                                                                try {
                                                                    try {
                                                                        arrayList6.add((zh8) ((yh8) dh8.T1(zh8.y(), Query.getBlob(0))).d());
                                                                    } catch (lm8 e110) {
                                                                        ni8Var3.q().I.d(yg8.o1(str3), e110, "Failed to parse stored NO_DATA mode event, appId");
                                                                    }
                                                                    if (!Query.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        Query = Query;
                                                                        arrayList6 = arrayList6;
                                                                        Query = Query;
                                                                    }
                                                                } catch (SQLiteException e111) {
                                                                    e2 = e111;
                                                                    ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                                    list8 = Collections.EMPTY_LIST;
                                                                    if (Query != 0) {
                                                                        Query.close();
                                                                    }
                                                                }
                                                            } catch (SQLiteException e112) {
                                                                e2 = e112;
                                                                Query = Query;
                                                            }
                                                        }
                                                        Query.close();
                                                        try {
                                                            int iDelete3 = sQLiteDatabaseV1.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                                                            a20 a20VarN5 = ni8Var3.q().n1();
                                                            StringBuilder sb5 = new StringBuilder(String.valueOf(iDelete3).length() + 34);
                                                            sb5.append("Pruned ");
                                                            sb5.append(iDelete3);
                                                            sb5.append(" NO_DATA mode events. appId");
                                                            a20VarN5.c(str3, sb5.toString());
                                                        } catch (SQLiteException e113) {
                                                            e2 = e113;
                                                            Query = 0;
                                                            ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                            list8 = Collections.EMPTY_LIST;
                                                            if (Query != 0) {
                                                                Query.close();
                                                            }
                                                        }
                                                    } else {
                                                        arrayList6 = arrayList6;
                                                        Query.close();
                                                    }
                                                    list8 = arrayList6;
                                                } catch (Throwable th9) {
                                                    th2 = th9;
                                                    r23 = Query;
                                                    r15 = r23;
                                                    if (r15 != 0) {
                                                        r15.close();
                                                    }
                                                    throw th2;
                                                }
                                            } catch (SQLiteException e114) {
                                                e2 = e114;
                                                Query = Query;
                                                ni8Var3 = ni8Var2;
                                            }
                                        } catch (Throwable th10) {
                                            th2 = th10;
                                            r15 = 0;
                                            if (r15 != 0) {
                                                r15.close();
                                            }
                                            throw th2;
                                        }
                                    } catch (SQLiteException e115) {
                                        e2 = e115;
                                        ni8Var3 = ni8Var2;
                                    }
                                    it5 = list2.iterator();
                                    z8 = true;
                                    while (it5.hasNext()) {
                                        Pair pair3 = (Pair) it5.next();
                                        oi8Var2 = (oi8) ((qi8) pair3.first).h();
                                        if (z8) {
                                            List listV3 = oi8Var2.V();
                                            oi8Var2.b();
                                            ((qi8) ((xl8) oi8Var2).y).Z();
                                            oi8Var2.b();
                                            ((qi8) ((xl8) oi8Var2).y).Y(list8);
                                            oi8Var2.b();
                                            ((qi8) ((xl8) oi8Var2).y).Y(listV3);
                                            z8 = false;
                                        }
                                        qh8 qh8VarP3 = uh8.p();
                                        gg8VarB1 = c0().B1(str3);
                                        arrayList7 = new ArrayList();
                                        if (gg8VarB1 != null) {
                                            it6 = gg8VarB1.o().iterator();
                                            while (it6.hasNext()) {
                                                uf8 uf8Var3 = (uf8) it6.next();
                                                Iterator it15 = it5;
                                                rh8 rh8VarO3 = sh8.o();
                                                boolean z13 = z8;
                                                iO = uf8Var3.o() - 1;
                                                List list13 = list8;
                                                if (iO == 1) {
                                                    it7 = it6;
                                                    i8 = 3;
                                                    i9 = 2;
                                                } else if (iO != 2) {
                                                    it7 = it6;
                                                    i8 = 3;
                                                    if (iO == 3) {
                                                        i9 = 4;
                                                    } else if (iO != 4) {
                                                        i9 = 1;
                                                    } else {
                                                        i9 = 5;
                                                    }
                                                } else {
                                                    it7 = it6;
                                                    i8 = 3;
                                                    i9 = 3;
                                                }
                                                rh8VarO3.g(i9);
                                                iQ = uf8Var3.q() - 1;
                                                if (iQ == 1) {
                                                    i8 = 2;
                                                } else if (iQ != 2) {
                                                    i8 = 1;
                                                }
                                                rh8VarO3.h(i8);
                                                arrayList7.add((sh8) rh8VarO3.d());
                                                it5 = it15;
                                                list8 = list13;
                                                z8 = z13;
                                                it6 = it7;
                                            }
                                        }
                                        Iterator it16 = it5;
                                        boolean z14 = z8;
                                        List list14 = list8;
                                        qh8VarP3.g(arrayList7);
                                        oi8Var2.E(qh8VarP3);
                                        arrayList5.add(Pair.create((qi8) oi8Var2.d(), (Long) pair3.second));
                                        it5 = it16;
                                        list8 = list14;
                                        z8 = z14;
                                    }
                                    list7 = arrayList5;
                                } catch (Throwable th11) {
                                    th2 = th11;
                                }
                            } else {
                                i = 34;
                                arrayList5 = new ArrayList(list2.size());
                                ec8VarE0 = e0();
                                ni8Var2 = (ni8) ((ko8) ec8VarE0).y;
                                lq7.i(str3);
                                ec8VarE0.f1();
                                ec8VarE0.h1();
                                arrayList6 = new ArrayList();
                                try {
                                    try {
                                        try {
                                            sQLiteDatabaseV1 = ec8VarE0.V1();
                                            ni8Var2.h0().getClass();
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            Query = sQLiteDatabaseV1.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                            try {
                                                try {
                                                    if (Query.moveToFirst()) {
                                                        ni8Var3 = ni8Var2;
                                                        Query = Query;
                                                        Query = sQLiteDatabaseV1;
                                                        while (true) {
                                                            try {
                                                                try {
                                                                    try {
                                                                        arrayList6.add((zh8) ((yh8) dh8.T1(zh8.y(), Query.getBlob(0))).d());
                                                                    } catch (lm8 e116) {
                                                                        ni8Var3.q().I.d(yg8.o1(str3), e116, "Failed to parse stored NO_DATA mode event, appId");
                                                                    }
                                                                    if (!Query.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        Query = Query;
                                                                        arrayList6 = arrayList6;
                                                                        Query = Query;
                                                                    }
                                                                } catch (SQLiteException e117) {
                                                                    e2 = e117;
                                                                    ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                                    list8 = Collections.EMPTY_LIST;
                                                                    if (Query != 0) {
                                                                        Query.close();
                                                                    }
                                                                }
                                                            } catch (SQLiteException e118) {
                                                                e2 = e118;
                                                                Query = Query;
                                                            }
                                                        }
                                                        Query.close();
                                                        try {
                                                            int iDelete4 = sQLiteDatabaseV1.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                                                            a20 a20VarN6 = ni8Var3.q().n1();
                                                            StringBuilder sb6 = new StringBuilder(String.valueOf(iDelete4).length() + 34);
                                                            sb6.append("Pruned ");
                                                            sb6.append(iDelete4);
                                                            sb6.append(" NO_DATA mode events. appId");
                                                            a20VarN6.c(str3, sb6.toString());
                                                        } catch (SQLiteException e119) {
                                                            e2 = e119;
                                                            Query = 0;
                                                            ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                            list8 = Collections.EMPTY_LIST;
                                                            if (Query != 0) {
                                                                Query.close();
                                                            }
                                                        }
                                                    } else {
                                                        arrayList6 = arrayList6;
                                                        Query.close();
                                                    }
                                                    list8 = arrayList6;
                                                } catch (Throwable th12) {
                                                    th2 = th12;
                                                    r23 = Query;
                                                    r15 = r23;
                                                    if (r15 != 0) {
                                                        r15.close();
                                                    }
                                                    throw th2;
                                                }
                                            } catch (SQLiteException e1110) {
                                                e2 = e1110;
                                                Query = Query;
                                                ni8Var3 = ni8Var2;
                                            }
                                        } catch (Throwable th13) {
                                            th2 = th13;
                                            r15 = 0;
                                            if (r15 != 0) {
                                                r15.close();
                                            }
                                            throw th2;
                                        }
                                    } catch (SQLiteException e1111) {
                                        e2 = e1111;
                                        ni8Var3 = ni8Var2;
                                    }
                                    it5 = list2.iterator();
                                    z8 = true;
                                    while (it5.hasNext()) {
                                        Pair pair4 = (Pair) it5.next();
                                        oi8Var2 = (oi8) ((qi8) pair4.first).h();
                                        if (z8) {
                                            List listV4 = oi8Var2.V();
                                            oi8Var2.b();
                                            ((qi8) ((xl8) oi8Var2).y).Z();
                                            oi8Var2.b();
                                            ((qi8) ((xl8) oi8Var2).y).Y(list8);
                                            oi8Var2.b();
                                            ((qi8) ((xl8) oi8Var2).y).Y(listV4);
                                            z8 = false;
                                        }
                                        qh8 qh8VarP4 = uh8.p();
                                        gg8VarB1 = c0().B1(str3);
                                        arrayList7 = new ArrayList();
                                        if (gg8VarB1 != null) {
                                            it6 = gg8VarB1.o().iterator();
                                            while (it6.hasNext()) {
                                                uf8 uf8Var4 = (uf8) it6.next();
                                                Iterator it17 = it5;
                                                rh8 rh8VarO4 = sh8.o();
                                                boolean z15 = z8;
                                                iO = uf8Var4.o() - 1;
                                                List list15 = list8;
                                                if (iO == 1) {
                                                    it7 = it6;
                                                    i8 = 3;
                                                    i9 = 2;
                                                } else if (iO != 2) {
                                                    it7 = it6;
                                                    i8 = 3;
                                                    if (iO == 3) {
                                                        i9 = 4;
                                                    } else if (iO != 4) {
                                                        i9 = 1;
                                                    } else {
                                                        i9 = 5;
                                                    }
                                                } else {
                                                    it7 = it6;
                                                    i8 = 3;
                                                    i9 = 3;
                                                }
                                                rh8VarO4.g(i9);
                                                iQ = uf8Var4.q() - 1;
                                                if (iQ == 1) {
                                                    i8 = 2;
                                                } else if (iQ != 2) {
                                                    i8 = 1;
                                                }
                                                rh8VarO4.h(i8);
                                                arrayList7.add((sh8) rh8VarO4.d());
                                                it5 = it17;
                                                list8 = list15;
                                                z8 = z15;
                                                it6 = it7;
                                            }
                                        }
                                        Iterator it18 = it5;
                                        boolean z16 = z8;
                                        List list16 = list8;
                                        qh8VarP4.g(arrayList7);
                                        oi8Var2.E(qh8VarP4);
                                        arrayList5.add(Pair.create((qi8) oi8Var2.d(), (Long) pair4.second));
                                        it5 = it18;
                                        list8 = list16;
                                        z8 = z16;
                                    }
                                    list7 = arrayList5;
                                } catch (Throwable th14) {
                                    th2 = th14;
                                }
                            }
                            zIsEmpty2 = list7.isEmpty();
                            list3 = list7;
                            if (zIsEmpty2) {
                                return;
                            }
                        } else {
                            i = 34;
                            list3 = list2;
                        }
                        uj8VarA = a(str3);
                        sj8Var2 = sj8.y;
                        if (!uj8VarA.i(sj8Var2)) {
                            i2 = 0;
                            listSubList = list3;
                            break;
                        }
                        it4 = list3.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                strU2 = null;
                                break;
                            }
                            qi8Var2 = (qi8) ((Pair) it4.next()).first;
                            if (!qi8Var2.u().isEmpty()) {
                                strU2 = qi8Var2.u();
                                break;
                            }
                        }
                        if (strU2 == null) {
                            i2 = 0;
                            listSubList = list3;
                            break;
                        }
                        i7 = 0;
                        while (true) {
                            if (i7 >= list3.size()) {
                                i2 = 0;
                                listSubList = list3;
                                break;
                            }
                            qi8Var = (qi8) ((Pair) list3.get(i7)).first;
                            if (!qi8Var.u().isEmpty()) {
                                i2 = 0;
                                listSubList = list3.subList(0, i7);
                                break;
                            }
                            i7++;
                        }
                        ji8VarV = mi8.v();
                        size = listSubList.size();
                        arrayList = new ArrayList(listSubList.size());
                        if (b0().h1(str3)) {
                            i3 = i2;
                        } else {
                            i3 = i2;
                        }
                        zI = a(str3).i(sj8Var2);
                        zI2 = a(str3).i(sj8Var);
                        zQ2 = b0().q1(str3, xf8.M0);
                        so8Var = this.G;
                        qo8VarH1 = so8Var.h1(str3);
                        list4 = listSubList;
                        while (true) {
                            ni8Var = this.I;
                            if (i2 >= size) {
                                break;
                                break;
                            }
                            oi8Var = (oi8) ((qi8) ((Pair) list4.get(i2)).first).h();
                            int i15 = size;
                            arrayList.add((Long) ((Pair) list4.get(i2)).second);
                            b0().l1();
                            oi8Var.s();
                            oi8Var.b();
                            ((qi8) ((xl8) oi8Var).y).e0(j);
                            ni8Var.getClass();
                            oi8Var.J();
                            if (i3 == 0) {
                                oi8Var.b();
                                ((qi8) ((xl8) oi8Var).y).R0();
                            }
                            if (!zI) {
                                oi8Var.b();
                                ((qi8) ((xl8) oi8Var).y).y1();
                                oi8Var.b();
                                ((qi8) ((xl8) oi8Var).y).A1();
                            }
                            if (!zI2) {
                                oi8Var.b();
                                ((qi8) ((xl8) oi8Var).y).C1();
                            }
                            r(str3, oi8Var);
                            if (!zQ2) {
                                oi8Var.b();
                                ((qi8) ((xl8) oi8Var).y).Y0();
                            }
                            if (!zI2) {
                                oi8Var.b();
                                ((qi8) ((xl8) oi8Var).y).K1();
                            }
                            strU = ((qi8) ((xl8) oi8Var).y).u();
                            if (TextUtils.isEmpty(strU)) {
                                i5 = i3;
                                if (!strU.equals("00000000-0000-0000-0000-000000000000")) {
                                    i6 = i2;
                                    z4 = zI2;
                                    list5 = list4;
                                    z5 = zQ2;
                                }
                                if (oi8Var.W() != 0) {
                                    if (b0().q1(str3, xf8.C0)) {
                                        oi8Var.Q(i0().R1(((qi8) oi8Var.d()).a()));
                                    }
                                    zi8VarB = qo8VarH1.b();
                                    if (zi8VarB != null) {
                                        oi8Var.B(zi8VarB);
                                    }
                                    ji8VarV.b();
                                    ((mi8) ((xl8) ji8VarV).y).y((qi8) oi8Var.d());
                                }
                                i2 = i6 + 1;
                                i3 = i5;
                                size = i15;
                                list4 = list5;
                                zI2 = z4;
                                zQ2 = z5;
                            } else {
                                i5 = i3;
                            }
                            arrayList4 = new ArrayList(oi8Var.V());
                            it3 = arrayList4.iterator();
                            i6 = i2;
                            lValueOf = null;
                            lValueOf2 = null;
                            z2 = false;
                            z3 = false;
                            while (it3.hasNext()) {
                                z6 = zI2;
                                zh8Var = (zh8) it3.next();
                                list6 = list4;
                                z7 = zQ2;
                                if ("_fx".equals(zh8Var.r())) {
                                    it3.remove();
                                    z2 = true;
                                    z3 = true;
                                } else if ("_f".equals(zh8Var.r())) {
                                    i0();
                                    ei8VarO1 = dh8.o1("_pfo", zh8Var);
                                    if (ei8VarO1 != null) {
                                        lValueOf = Long.valueOf(ei8VarO1.t());
                                    }
                                    i0();
                                    ei8VarO2 = dh8.o1("_uwa", zh8Var);
                                    if (ei8VarO2 != null) {
                                        lValueOf2 = Long.valueOf(ei8VarO2.t());
                                    }
                                    z3 = true;
                                } else {
                                    list4 = list6;
                                    zI2 = z6;
                                    zQ2 = z7;
                                }
                            }
                            z4 = zI2;
                            list5 = list4;
                            z5 = zQ2;
                            if (z2) {
                                oi8Var.b();
                                ((qi8) ((xl8) oi8Var).y).Z();
                                oi8Var.b();
                                ((qi8) ((xl8) oi8Var).y).Y(arrayList4);
                            }
                            if (z3) {
                                p(oi8Var.o(), true, lValueOf, lValueOf2);
                            }
                            if (oi8Var.W() != 0) {
                                if (b0().q1(str3, xf8.C0)) {
                                    oi8Var.Q(i0().R1(((qi8) oi8Var.d()).a()));
                                }
                                zi8VarB = qo8VarH1.b();
                                if (zi8VarB != null) {
                                    oi8Var.B(zi8VarB);
                                }
                                ji8VarV.b();
                                ((mi8) ((xl8) ji8VarV).y).y((qi8) oi8Var.d());
                            }
                            i2 = i6 + 1;
                            i3 = i5;
                            size = i15;
                            list4 = list5;
                            zI2 = z4;
                            zQ2 = z5;
                        }
                        if (((mi8) ((xl8) ji8VarV).y).p() == 0) {
                            k(arrayList);
                            u(false, 204, null, null, str3, Collections.EMPTY_LIST);
                            return;
                        }
                        mi8Var = (mi8) ji8VarV.d();
                        arrayList2 = new ArrayList();
                        ol8Var = qo8VarH1.c;
                        if (ol8Var == ol8.B) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ol8Var == ol8.A) {
                            it = ((mi8) ji8VarV.d()).o().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((qi8) it.next()).M()) {
                                        string = UUID.randomUUID().toString();
                                        break;
                                    }
                                } else {
                                    string = null;
                                    break;
                                }
                            }
                            mi8 mi8Var9 = (mi8) ji8VarV.d();
                            z().f1();
                            k0();
                            ji8VarW = mi8.w(mi8Var9);
                            if (!TextUtils.isEmpty(string)) {
                                ji8VarW.b();
                                ((mi8) ((xl8) ji8VarW).y).B(string);
                            }
                            strT1 = c0().t1(str3);
                            if (!TextUtils.isEmpty(strT1)) {
                                ji8VarW.h(strT1);
                            }
                            arrayList3 = new ArrayList();
                            it2 = mi8Var9.o().iterator();
                            while (it2.hasNext()) {
                                oi8 oi8VarU3 = qi8.U((qi8) it2.next());
                                oi8VarU3.b();
                                ((qi8) ((xl8) oi8VarU3).y).R0();
                                arrayList3.add((qi8) oi8VarU3.d());
                            }
                            ji8VarW.b();
                            ((mi8) ((xl8) ji8VarW).y).A();
                            ji8VarW.b();
                            ((mi8) ((xl8) ji8VarW).y).z(arrayList3);
                            a20 a20VarN7 = q().n1();
                            if (TextUtils.isEmpty(string)) {
                                strG = "null";
                            } else {
                                strG = ji8VarW.g();
                            }
                            a20VarN7.c(strG, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                            mi8Var2 = (mi8) ji8VarW.d();
                            if (TextUtils.isEmpty(string)) {
                                mi8 mi8Var10 = (mi8) ji8VarV.d();
                                z().f1();
                                k0();
                                ji8VarV2 = mi8.v();
                                q().n1().c(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                ji8VarV2.b();
                                ((mi8) ((xl8) ji8VarV2).y).B(string);
                                while (r0.hasNext()) {
                                    oi8 oi8VarT3 = qi8.T();
                                    String strN3 = qi8Var3.N();
                                    oi8VarT3.b();
                                    ((qi8) ((xl8) oi8VarT3).y).Q0(strN3);
                                    int iJ2 = qi8Var3.J0();
                                    oi8VarT3.b();
                                    ((qi8) ((xl8) oi8VarT3).y).i1(iJ2);
                                    ji8VarV2.b();
                                    ((mi8) ((xl8) ji8VarV2).y).y((qi8) oi8VarT3.d());
                                }
                                mi8 mi8Var11 = (mi8) ji8VarV2.d();
                                strT2 = ((eo8) so8Var).z.c0().t1(str3);
                                zIsEmpty = TextUtils.isEmpty(strT2);
                                ol8Var2 = ol8.z;
                                ol8Var3 = ol8.C;
                                if (zIsEmpty) {
                                    Uri uri3 = Uri.parse((String) xf8.s.a(null));
                                    Uri.Builder builderBuildUpon3 = uri3.buildUpon();
                                    String authority3 = uri3.getAuthority();
                                    StringBuilder sb7 = new StringBuilder(String.valueOf(strT2).length() + 1 + String.valueOf(authority3).length());
                                    sb7.append(strT2);
                                    sb7.append(".");
                                    sb7.append(authority3);
                                    builderBuildUpon3.authority(sb7.toString());
                                    String string4 = builderBuildUpon3.build().toString();
                                    if (z) {
                                        ol8Var2 = ol8Var3;
                                    }
                                    str2 = null;
                                    qo8Var = new qo8(string4, Collections.EMPTY_MAP, ol8Var2, null);
                                } else {
                                    str2 = null;
                                    String str6 = (String) xf8.s.a(null);
                                    if (z) {
                                        ol8Var2 = ol8Var3;
                                    }
                                    qo8Var = new qo8(str6, Collections.EMPTY_MAP, ol8Var2, null);
                                }
                                arrayList2.add(Pair.create(mi8Var11, qo8Var));
                            } else {
                                str2 = null;
                            }
                            if (z) {
                                ji8Var = (ji8) mi8Var2.h();
                                while (i4 < mi8Var2.p()) {
                                    oi8 oi8Var6 = (oi8) mi8Var2.q(i4).h();
                                    oi8Var6.b0();
                                    oi8Var6.C(j);
                                    ji8Var.b();
                                    ((mi8) ((xl8) ji8Var).y).x(i4, (qi8) oi8Var6.d());
                                }
                                arrayList2.add(Pair.create((mi8) ji8Var.d(), qo8VarH1));
                                k(arrayList);
                                u(false, 204, null, null, str, arrayList2);
                                if (n(str, qo8VarH1.a())) {
                                    q().n1().c(str, "[sgtm] Sending sgtm batches available notification to app");
                                    intent = new Intent();
                                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                    intent.setPackage(str);
                                    contextD0 = ni8Var.d0();
                                    if (Build.VERSION.SDK_INT < i) {
                                        contextD0.sendBroadcast(intent);
                                        return;
                                    } else {
                                        a44.k(contextD0, intent, a44.d(a44.c(a44.b())));
                                        return;
                                    }
                                }
                                return;
                            }
                            str3 = str;
                            mi8Var = mi8Var2;
                        } else if (z) {
                            z = true;
                            it = ((mi8) ji8VarV.d()).o().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((qi8) it.next()).M()) {
                                        string = UUID.randomUUID().toString();
                                        break;
                                    }
                                } else {
                                    string = null;
                                    break;
                                }
                            }
                            mi8 mi8Var12 = (mi8) ji8VarV.d();
                            z().f1();
                            k0();
                            ji8VarW = mi8.w(mi8Var12);
                            if (!TextUtils.isEmpty(string)) {
                                ji8VarW.b();
                                ((mi8) ((xl8) ji8VarW).y).B(string);
                            }
                            strT1 = c0().t1(str3);
                            if (!TextUtils.isEmpty(strT1)) {
                                ji8VarW.h(strT1);
                            }
                            arrayList3 = new ArrayList();
                            it2 = mi8Var12.o().iterator();
                            while (it2.hasNext()) {
                                oi8 oi8VarU4 = qi8.U((qi8) it2.next());
                                oi8VarU4.b();
                                ((qi8) ((xl8) oi8VarU4).y).R0();
                                arrayList3.add((qi8) oi8VarU4.d());
                            }
                            ji8VarW.b();
                            ((mi8) ((xl8) ji8VarW).y).A();
                            ji8VarW.b();
                            ((mi8) ((xl8) ji8VarW).y).z(arrayList3);
                            a20 a20VarN8 = q().n1();
                            if (TextUtils.isEmpty(string)) {
                                strG = "null";
                            } else {
                                strG = ji8VarW.g();
                            }
                            a20VarN8.c(strG, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                            mi8Var2 = (mi8) ji8VarW.d();
                            if (TextUtils.isEmpty(string)) {
                                mi8 mi8Var13 = (mi8) ji8VarV.d();
                                z().f1();
                                k0();
                                ji8VarV2 = mi8.v();
                                q().n1().c(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                ji8VarV2.b();
                                ((mi8) ((xl8) ji8VarV2).y).B(string);
                                while (r0.hasNext()) {
                                    oi8 oi8VarT4 = qi8.T();
                                    String strN4 = qi8Var3.N();
                                    oi8VarT4.b();
                                    ((qi8) ((xl8) oi8VarT4).y).Q0(strN4);
                                    int iJ3 = qi8Var3.J0();
                                    oi8VarT4.b();
                                    ((qi8) ((xl8) oi8VarT4).y).i1(iJ3);
                                    ji8VarV2.b();
                                    ((mi8) ((xl8) ji8VarV2).y).y((qi8) oi8VarT4.d());
                                }
                                mi8 mi8Var14 = (mi8) ji8VarV2.d();
                                strT2 = ((eo8) so8Var).z.c0().t1(str3);
                                zIsEmpty = TextUtils.isEmpty(strT2);
                                ol8Var2 = ol8.z;
                                ol8Var3 = ol8.C;
                                if (zIsEmpty) {
                                    Uri uri4 = Uri.parse((String) xf8.s.a(null));
                                    Uri.Builder builderBuildUpon4 = uri4.buildUpon();
                                    String authority4 = uri4.getAuthority();
                                    StringBuilder sb8 = new StringBuilder(String.valueOf(strT2).length() + 1 + String.valueOf(authority4).length());
                                    sb8.append(strT2);
                                    sb8.append(".");
                                    sb8.append(authority4);
                                    builderBuildUpon4.authority(sb8.toString());
                                    String string5 = builderBuildUpon4.build().toString();
                                    if (z) {
                                        ol8Var2 = ol8Var3;
                                    }
                                    str2 = null;
                                    qo8Var = new qo8(string5, Collections.EMPTY_MAP, ol8Var2, null);
                                } else {
                                    str2 = null;
                                    String str7 = (String) xf8.s.a(null);
                                    if (z) {
                                        ol8Var2 = ol8Var3;
                                    }
                                    qo8Var = new qo8(str7, Collections.EMPTY_MAP, ol8Var2, null);
                                }
                                arrayList2.add(Pair.create(mi8Var14, qo8Var));
                            } else {
                                str2 = null;
                            }
                            if (z) {
                                ji8Var = (ji8) mi8Var2.h();
                                while (i4 < mi8Var2.p()) {
                                    oi8 oi8Var7 = (oi8) mi8Var2.q(i4).h();
                                    oi8Var7.b0();
                                    oi8Var7.C(j);
                                    ji8Var.b();
                                    ((mi8) ((xl8) ji8Var).y).x(i4, (qi8) oi8Var7.d());
                                }
                                arrayList2.add(Pair.create((mi8) ji8Var.d(), qo8VarH1));
                                k(arrayList);
                                u(false, 204, null, null, str, arrayList2);
                                if (n(str, qo8VarH1.a())) {
                                    q().n1().c(str, "[sgtm] Sending sgtm batches available notification to app");
                                    intent = new Intent();
                                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                    intent.setPackage(str);
                                    contextD0 = ni8Var.d0();
                                    if (Build.VERSION.SDK_INT < i) {
                                        contextD0.sendBroadcast(intent);
                                        return;
                                    } else {
                                        a44.k(contextD0, intent, a44.d(a44.c(a44.b())));
                                        return;
                                    }
                                }
                                return;
                            }
                            str3 = str;
                            mi8Var = mi8Var2;
                        } else {
                            str2 = null;
                        }
                        dh8Var = this.y;
                        R(dh8Var);
                        if (dh8Var.A1()) {
                            if (Log.isLoggable(q().q1(), 2)) {
                                strJ1 = i0().J1(mi8Var);
                            } else {
                                strJ1 = str2;
                            }
                            i0();
                            byte[] bArrA2 = mi8Var.a();
                            k(arrayList);
                            this.F.G.h(j);
                            q().n1().e(str3, Integer.valueOf(bArrA2.length), strJ1, "Uploading data. app, uncompressed size, data");
                            this.R = true;
                            R(dh8Var);
                            dh8Var.E1(str3, qo8VarH1, mi8Var, new aw4(this, str3, arrayList2));
                        }
                    }
                } catch (Throwable th15) {
                    th = th15;
                    r14 = 0;
                    if (r14 != 0) {
                        r14.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e26) {
                e = e26;
                j2 = -1;
            }
            if (list2.isEmpty()) {
                return;
            }
            pp8Var = pp8.y;
            qb8 qb8VarB2 = b0();
            wf8Var = xf8.h1;
            zQ1 = qb8VarB2.q1(null, wf8Var);
            sj8Var = sj8.z;
            if (zQ1) {
                if (!b0().q1(null, wf8Var)) {
                    i = 34;
                    list7 = list2;
                } else if (a(str3).i(sj8Var) || !c0().l1(str3)) {
                    i = 34;
                    arrayList5 = new ArrayList(list2.size());
                    ec8VarE0 = e0();
                    ni8Var2 = (ni8) ((ko8) ec8VarE0).y;
                    lq7.i(str3);
                    ec8VarE0.f1();
                    ec8VarE0.h1();
                    arrayList6 = new ArrayList();
                    try {
                        try {
                            try {
                                sQLiteDatabaseV1 = ec8VarE0.V1();
                                ni8Var2.h0().getClass();
                                jCurrentTimeMillis = System.currentTimeMillis();
                                Query = sQLiteDatabaseV1.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                try {
                                    try {
                                        if (Query.moveToFirst()) {
                                            ni8Var3 = ni8Var2;
                                            Query = Query;
                                            Query = sQLiteDatabaseV1;
                                            while (true) {
                                                try {
                                                    try {
                                                        try {
                                                            arrayList6.add((zh8) ((yh8) dh8.T1(zh8.y(), Query.getBlob(0))).d());
                                                        } catch (lm8 e1112) {
                                                            ni8Var3.q().I.d(yg8.o1(str3), e1112, "Failed to parse stored NO_DATA mode event, appId");
                                                        }
                                                        if (!Query.moveToNext()) {
                                                            break;
                                                            break;
                                                        } else {
                                                            Query = Query;
                                                            arrayList6 = arrayList6;
                                                            Query = Query;
                                                        }
                                                    } catch (SQLiteException e1113) {
                                                        e2 = e1113;
                                                        ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                        list8 = Collections.EMPTY_LIST;
                                                        if (Query != 0) {
                                                            Query.close();
                                                        }
                                                    }
                                                } catch (SQLiteException e1114) {
                                                    e2 = e1114;
                                                    Query = Query;
                                                }
                                            }
                                            Query.close();
                                            try {
                                                int iDelete5 = sQLiteDatabaseV1.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                                                a20 a20VarN9 = ni8Var3.q().n1();
                                                StringBuilder sb9 = new StringBuilder(String.valueOf(iDelete5).length() + 34);
                                                sb9.append("Pruned ");
                                                sb9.append(iDelete5);
                                                sb9.append(" NO_DATA mode events. appId");
                                                a20VarN9.c(str3, sb9.toString());
                                            } catch (SQLiteException e1115) {
                                                e2 = e1115;
                                                Query = 0;
                                                ni8Var3.q().k1().d(yg8.o1(str3), e2, "Error flushing NO_DATA mode events. appId");
                                                list8 = Collections.EMPTY_LIST;
                                                if (Query != 0) {
                                                    Query.close();
                                                }
                                            }
                                        } else {
                                            arrayList6 = arrayList6;
                                            Query.close();
                                        }
                                        list8 = arrayList6;
                                    } catch (Throwable th16) {
                                        th2 = th16;
                                        r23 = Query;
                                        r15 = r23;
                                        if (r15 != 0) {
                                            r15.close();
                                        }
                                        throw th2;
                                    }
                                } catch (SQLiteException e1116) {
                                    e2 = e1116;
                                    Query = Query;
                                    ni8Var3 = ni8Var2;
                                }
                            } catch (Throwable th17) {
                                th2 = th17;
                                r15 = 0;
                                if (r15 != 0) {
                                    r15.close();
                                }
                                throw th2;
                            }
                        } catch (SQLiteException e1117) {
                            e2 = e1117;
                            ni8Var3 = ni8Var2;
                        }
                        it5 = list2.iterator();
                        z8 = true;
                        while (it5.hasNext()) {
                            Pair pair5 = (Pair) it5.next();
                            oi8Var2 = (oi8) ((qi8) pair5.first).h();
                            if (z8 && !list8.isEmpty()) {
                                List listV5 = oi8Var2.V();
                                oi8Var2.b();
                                ((qi8) ((xl8) oi8Var2).y).Z();
                                oi8Var2.b();
                                ((qi8) ((xl8) oi8Var2).y).Y(list8);
                                oi8Var2.b();
                                ((qi8) ((xl8) oi8Var2).y).Y(listV5);
                                z8 = false;
                            }
                            qh8 qh8VarP5 = uh8.p();
                            gg8VarB1 = c0().B1(str3);
                            arrayList7 = new ArrayList();
                            if (gg8VarB1 != null) {
                                it6 = gg8VarB1.o().iterator();
                                while (it6.hasNext()) {
                                    uf8 uf8Var5 = (uf8) it6.next();
                                    Iterator it19 = it5;
                                    rh8 rh8VarO5 = sh8.o();
                                    boolean z17 = z8;
                                    iO = uf8Var5.o() - 1;
                                    List list17 = list8;
                                    if (iO == 1) {
                                        it7 = it6;
                                        i8 = 3;
                                        i9 = 2;
                                    } else if (iO != 2) {
                                        it7 = it6;
                                        i8 = 3;
                                        if (iO == 3) {
                                            i9 = 4;
                                        } else if (iO != 4) {
                                            i9 = 1;
                                        } else {
                                            i9 = 5;
                                        }
                                    } else {
                                        it7 = it6;
                                        i8 = 3;
                                        i9 = 3;
                                    }
                                    rh8VarO5.g(i9);
                                    iQ = uf8Var5.q() - 1;
                                    if (iQ == 1) {
                                        i8 = 2;
                                    } else if (iQ != 2) {
                                        i8 = 1;
                                    }
                                    rh8VarO5.h(i8);
                                    arrayList7.add((sh8) rh8VarO5.d());
                                    it5 = it19;
                                    list8 = list17;
                                    z8 = z17;
                                    it6 = it7;
                                }
                            }
                            Iterator it110 = it5;
                            boolean z18 = z8;
                            List list18 = list8;
                            qh8VarP5.g(arrayList7);
                            oi8Var2.E(qh8VarP5);
                            arrayList5.add(Pair.create((qi8) oi8Var2.d(), (Long) pair5.second));
                            it5 = it110;
                            list8 = list18;
                            z8 = z18;
                        }
                        list7 = arrayList5;
                    } catch (Throwable th18) {
                        th2 = th18;
                    }
                } else {
                    List listAsList = Arrays.asList(((String) xf8.i1.a(null)).split(","));
                    for (Pair pair6 : list2) {
                        try {
                            e0().p1(((Long) pair6.second).longValue());
                            for (zh8 zh8Var2 : ((qi8) pair6.first).O1()) {
                                if (listAsList.contains(zh8Var2.r())) {
                                    if (zh8Var2.r().equals("_f") || zh8Var2.r().equals("_v")) {
                                        yh8 yh8Var = (yh8) zh8Var2.h();
                                        i0();
                                        dh8.m1(yh8Var, "_dac", 1L);
                                        zh8Var2 = (zh8) yh8Var.d();
                                    }
                                    ec8 ec8VarE2 = e0();
                                    ec8VarE2.f1();
                                    ec8VarE2.h1();
                                    lq7.i(str3);
                                    ni8 ni8Var4 = (ni8) ((ko8) ec8VarE2).y;
                                    try {
                                        ni8Var4.q().n1().c(zh8Var2, "Caching events in NO_DATA mode");
                                        ContentValues contentValues = new ContentValues();
                                        contentValues.put("app_id", str3);
                                        zh8 zh8Var3 = zh8Var2;
                                        contentValues.put("name", zh8Var3.r());
                                        contentValues.put("data", zh8Var3.a());
                                        contentValues.put("timestamp_millis", Long.valueOf(zh8Var3.t()));
                                        try {
                                            if (ec8VarE2.V1().insert("no_data_mode_events", null, contentValues) == j2) {
                                                ni8Var4.q().k1().c(yg8.o1(str3), "Failed to insert NO_DATA mode event (got -1). appId");
                                            }
                                        } catch (SQLiteException e27) {
                                            ((ni8) ((ko8) ec8VarE2).y).q().k1().d(yg8.o1(str3), e27, "Error storing NO_DATA mode event. appId");
                                        }
                                    } catch (SQLiteException unused) {
                                        q().I.c(str3, "Failed handling NO_DATA mode bundles. appId");
                                    }
                                }
                            }
                        } catch (SQLiteException unused2) {
                        }
                    }
                    i = 34;
                    list7 = Collections.EMPTY_LIST;
                }
                zIsEmpty2 = list7.isEmpty();
                list3 = list7;
                if (zIsEmpty2) {
                    return;
                }
            } else {
                i = 34;
                list3 = list2;
            }
            uj8VarA = a(str3);
            sj8Var2 = sj8.y;
            if (!uj8VarA.i(sj8Var2)) {
                i2 = 0;
                listSubList = list3;
                break;
            }
            it4 = list3.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    strU2 = null;
                    break;
                }
                qi8Var2 = (qi8) ((Pair) it4.next()).first;
                if (!qi8Var2.u().isEmpty()) {
                    strU2 = qi8Var2.u();
                    break;
                }
            }
            if (strU2 == null) {
                i2 = 0;
                listSubList = list3;
                break;
            }
            i7 = 0;
            while (true) {
                if (i7 >= list3.size()) {
                    i2 = 0;
                    listSubList = list3;
                    break;
                }
                qi8Var = (qi8) ((Pair) list3.get(i7)).first;
                if (!qi8Var.u().isEmpty() && !qi8Var.u().equals(strU2)) {
                    i2 = 0;
                    listSubList = list3.subList(0, i7);
                    break;
                }
                i7++;
            }
            ji8VarV = mi8.v();
            size = listSubList.size();
            arrayList = new ArrayList(listSubList.size());
            if (b0().h1(str3) || !a(str3).i(sj8Var2)) {
                i3 = i2;
            } else {
                i3 = 1;
            }
            zI = a(str3).i(sj8Var2);
            zI2 = a(str3).i(sj8Var);
            zQ2 = b0().q1(str3, xf8.M0);
            so8Var = this.G;
            qo8VarH1 = so8Var.h1(str3);
            list4 = listSubList;
            while (true) {
                ni8Var = this.I;
                if (i2 >= size) {
                    break;
                    break;
                }
                oi8Var = (oi8) ((qi8) ((Pair) list4.get(i2)).first).h();
                int i16 = size;
                arrayList.add((Long) ((Pair) list4.get(i2)).second);
                b0().l1();
                oi8Var.s();
                oi8Var.b();
                ((qi8) ((xl8) oi8Var).y).e0(j);
                ni8Var.getClass();
                oi8Var.J();
                if (i3 == 0) {
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).R0();
                }
                if (!zI) {
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).y1();
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).A1();
                }
                if (!zI2) {
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).C1();
                }
                r(str3, oi8Var);
                if (!zQ2) {
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).Y0();
                }
                if (!zI2) {
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).K1();
                }
                strU = ((qi8) ((xl8) oi8Var).y).u();
                if (TextUtils.isEmpty(strU)) {
                    i5 = i3;
                    if (!strU.equals("00000000-0000-0000-0000-000000000000")) {
                        i6 = i2;
                        z4 = zI2;
                        list5 = list4;
                        z5 = zQ2;
                    }
                    if (oi8Var.W() != 0) {
                        if (b0().q1(str3, xf8.C0)) {
                            oi8Var.Q(i0().R1(((qi8) oi8Var.d()).a()));
                        }
                        zi8VarB = qo8VarH1.b();
                        if (zi8VarB != null) {
                            oi8Var.B(zi8VarB);
                        }
                        ji8VarV.b();
                        ((mi8) ((xl8) ji8VarV).y).y((qi8) oi8Var.d());
                    }
                    i2 = i6 + 1;
                    i3 = i5;
                    size = i16;
                    list4 = list5;
                    zI2 = z4;
                    zQ2 = z5;
                } else {
                    i5 = i3;
                }
                arrayList4 = new ArrayList(oi8Var.V());
                it3 = arrayList4.iterator();
                i6 = i2;
                lValueOf = null;
                lValueOf2 = null;
                z2 = false;
                z3 = false;
                while (it3.hasNext()) {
                    z6 = zI2;
                    zh8Var = (zh8) it3.next();
                    list6 = list4;
                    z7 = zQ2;
                    if ("_fx".equals(zh8Var.r())) {
                        it3.remove();
                        z2 = true;
                        z3 = true;
                    } else if ("_f".equals(zh8Var.r())) {
                        i0();
                        ei8VarO1 = dh8.o1("_pfo", zh8Var);
                        if (ei8VarO1 != null) {
                            lValueOf = Long.valueOf(ei8VarO1.t());
                        }
                        i0();
                        ei8VarO2 = dh8.o1("_uwa", zh8Var);
                        if (ei8VarO2 != null) {
                            lValueOf2 = Long.valueOf(ei8VarO2.t());
                        }
                        z3 = true;
                    } else {
                        list4 = list6;
                        zI2 = z6;
                        zQ2 = z7;
                    }
                }
                z4 = zI2;
                list5 = list4;
                z5 = zQ2;
                if (z2) {
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).Z();
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).Y(arrayList4);
                }
                if (z3) {
                    p(oi8Var.o(), true, lValueOf, lValueOf2);
                }
                if (oi8Var.W() != 0) {
                    if (b0().q1(str3, xf8.C0)) {
                        oi8Var.Q(i0().R1(((qi8) oi8Var.d()).a()));
                    }
                    zi8VarB = qo8VarH1.b();
                    if (zi8VarB != null) {
                        oi8Var.B(zi8VarB);
                    }
                    ji8VarV.b();
                    ((mi8) ((xl8) ji8VarV).y).y((qi8) oi8Var.d());
                }
                i2 = i6 + 1;
                i3 = i5;
                size = i16;
                list4 = list5;
                zI2 = z4;
                zQ2 = z5;
            }
            if (((mi8) ((xl8) ji8VarV).y).p() == 0) {
                k(arrayList);
                u(false, 204, null, null, str3, Collections.EMPTY_LIST);
                return;
            }
            mi8Var = (mi8) ji8VarV.d();
            arrayList2 = new ArrayList();
            ol8Var = qo8VarH1.c;
            if (ol8Var == ol8.B) {
                z = true;
            } else {
                z = false;
            }
            if (ol8Var == ol8.A) {
                it = ((mi8) ji8VarV.d()).o().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((qi8) it.next()).M()) {
                            string = UUID.randomUUID().toString();
                            break;
                        }
                    } else {
                        string = null;
                        break;
                    }
                }
                mi8 mi8Var15 = (mi8) ji8VarV.d();
                z().f1();
                k0();
                ji8VarW = mi8.w(mi8Var15);
                if (!TextUtils.isEmpty(string)) {
                    ji8VarW.b();
                    ((mi8) ((xl8) ji8VarW).y).B(string);
                }
                strT1 = c0().t1(str3);
                if (!TextUtils.isEmpty(strT1)) {
                    ji8VarW.h(strT1);
                }
                arrayList3 = new ArrayList();
                it2 = mi8Var15.o().iterator();
                while (it2.hasNext()) {
                    oi8 oi8VarU5 = qi8.U((qi8) it2.next());
                    oi8VarU5.b();
                    ((qi8) ((xl8) oi8VarU5).y).R0();
                    arrayList3.add((qi8) oi8VarU5.d());
                }
                ji8VarW.b();
                ((mi8) ((xl8) ji8VarW).y).A();
                ji8VarW.b();
                ((mi8) ((xl8) ji8VarW).y).z(arrayList3);
                a20 a20VarN10 = q().n1();
                if (TextUtils.isEmpty(string)) {
                    strG = "null";
                } else {
                    strG = ji8VarW.g();
                }
                a20VarN10.c(strG, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                mi8Var2 = (mi8) ji8VarW.d();
                if (TextUtils.isEmpty(string)) {
                    mi8 mi8Var16 = (mi8) ji8VarV.d();
                    z().f1();
                    k0();
                    ji8VarV2 = mi8.v();
                    q().n1().c(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                    ji8VarV2.b();
                    ((mi8) ((xl8) ji8VarV2).y).B(string);
                    while (r0.hasNext()) {
                        oi8 oi8VarT5 = qi8.T();
                        String strN5 = qi8Var3.N();
                        oi8VarT5.b();
                        ((qi8) ((xl8) oi8VarT5).y).Q0(strN5);
                        int iJ4 = qi8Var3.J0();
                        oi8VarT5.b();
                        ((qi8) ((xl8) oi8VarT5).y).i1(iJ4);
                        ji8VarV2.b();
                        ((mi8) ((xl8) ji8VarV2).y).y((qi8) oi8VarT5.d());
                    }
                    mi8 mi8Var17 = (mi8) ji8VarV2.d();
                    strT2 = ((eo8) so8Var).z.c0().t1(str3);
                    zIsEmpty = TextUtils.isEmpty(strT2);
                    ol8Var2 = ol8.z;
                    ol8Var3 = ol8.C;
                    if (zIsEmpty) {
                        Uri uri5 = Uri.parse((String) xf8.s.a(null));
                        Uri.Builder builderBuildUpon5 = uri5.buildUpon();
                        String authority5 = uri5.getAuthority();
                        StringBuilder sb10 = new StringBuilder(String.valueOf(strT2).length() + 1 + String.valueOf(authority5).length());
                        sb10.append(strT2);
                        sb10.append(".");
                        sb10.append(authority5);
                        builderBuildUpon5.authority(sb10.toString());
                        String string6 = builderBuildUpon5.build().toString();
                        if (z) {
                            ol8Var2 = ol8Var3;
                        }
                        str2 = null;
                        qo8Var = new qo8(string6, Collections.EMPTY_MAP, ol8Var2, null);
                    } else {
                        str2 = null;
                        String str8 = (String) xf8.s.a(null);
                        if (z) {
                            ol8Var2 = ol8Var3;
                        }
                        qo8Var = new qo8(str8, Collections.EMPTY_MAP, ol8Var2, null);
                    }
                    arrayList2.add(Pair.create(mi8Var17, qo8Var));
                } else {
                    str2 = null;
                }
                if (z) {
                    ji8Var = (ji8) mi8Var2.h();
                    while (i4 < mi8Var2.p()) {
                        oi8 oi8Var8 = (oi8) mi8Var2.q(i4).h();
                        oi8Var8.b0();
                        oi8Var8.C(j);
                        ji8Var.b();
                        ((mi8) ((xl8) ji8Var).y).x(i4, (qi8) oi8Var8.d());
                    }
                    arrayList2.add(Pair.create((mi8) ji8Var.d(), qo8VarH1));
                    k(arrayList);
                    u(false, 204, null, null, str, arrayList2);
                    if (n(str, qo8VarH1.a())) {
                        q().n1().c(str, "[sgtm] Sending sgtm batches available notification to app");
                        intent = new Intent();
                        intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        intent.setPackage(str);
                        contextD0 = ni8Var.d0();
                        if (Build.VERSION.SDK_INT < i) {
                            contextD0.sendBroadcast(intent);
                            return;
                        } else {
                            a44.k(contextD0, intent, a44.d(a44.c(a44.b())));
                            return;
                        }
                    }
                    return;
                }
                str3 = str;
                mi8Var = mi8Var2;
            } else if (z) {
                z = true;
                it = ((mi8) ji8VarV.d()).o().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((qi8) it.next()).M()) {
                            string = UUID.randomUUID().toString();
                            break;
                        }
                    } else {
                        string = null;
                        break;
                    }
                }
                mi8 mi8Var18 = (mi8) ji8VarV.d();
                z().f1();
                k0();
                ji8VarW = mi8.w(mi8Var18);
                if (!TextUtils.isEmpty(string)) {
                    ji8VarW.b();
                    ((mi8) ((xl8) ji8VarW).y).B(string);
                }
                strT1 = c0().t1(str3);
                if (!TextUtils.isEmpty(strT1)) {
                    ji8VarW.h(strT1);
                }
                arrayList3 = new ArrayList();
                it2 = mi8Var18.o().iterator();
                while (it2.hasNext()) {
                    oi8 oi8VarU6 = qi8.U((qi8) it2.next());
                    oi8VarU6.b();
                    ((qi8) ((xl8) oi8VarU6).y).R0();
                    arrayList3.add((qi8) oi8VarU6.d());
                }
                ji8VarW.b();
                ((mi8) ((xl8) ji8VarW).y).A();
                ji8VarW.b();
                ((mi8) ((xl8) ji8VarW).y).z(arrayList3);
                a20 a20VarN11 = q().n1();
                if (TextUtils.isEmpty(string)) {
                    strG = "null";
                } else {
                    strG = ji8VarW.g();
                }
                a20VarN11.c(strG, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                mi8Var2 = (mi8) ji8VarW.d();
                if (TextUtils.isEmpty(string)) {
                    mi8 mi8Var19 = (mi8) ji8VarV.d();
                    z().f1();
                    k0();
                    ji8VarV2 = mi8.v();
                    q().n1().c(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                    ji8VarV2.b();
                    ((mi8) ((xl8) ji8VarV2).y).B(string);
                    while (r0.hasNext()) {
                        oi8 oi8VarT6 = qi8.T();
                        String strN6 = qi8Var3.N();
                        oi8VarT6.b();
                        ((qi8) ((xl8) oi8VarT6).y).Q0(strN6);
                        int iJ5 = qi8Var3.J0();
                        oi8VarT6.b();
                        ((qi8) ((xl8) oi8VarT6).y).i1(iJ5);
                        ji8VarV2.b();
                        ((mi8) ((xl8) ji8VarV2).y).y((qi8) oi8VarT6.d());
                    }
                    mi8 mi8Var110 = (mi8) ji8VarV2.d();
                    strT2 = ((eo8) so8Var).z.c0().t1(str3);
                    zIsEmpty = TextUtils.isEmpty(strT2);
                    ol8Var2 = ol8.z;
                    ol8Var3 = ol8.C;
                    if (zIsEmpty) {
                        Uri uri6 = Uri.parse((String) xf8.s.a(null));
                        Uri.Builder builderBuildUpon6 = uri6.buildUpon();
                        String authority6 = uri6.getAuthority();
                        StringBuilder sb11 = new StringBuilder(String.valueOf(strT2).length() + 1 + String.valueOf(authority6).length());
                        sb11.append(strT2);
                        sb11.append(".");
                        sb11.append(authority6);
                        builderBuildUpon6.authority(sb11.toString());
                        String string7 = builderBuildUpon6.build().toString();
                        if (z) {
                            ol8Var2 = ol8Var3;
                        }
                        str2 = null;
                        qo8Var = new qo8(string7, Collections.EMPTY_MAP, ol8Var2, null);
                    } else {
                        str2 = null;
                        String str9 = (String) xf8.s.a(null);
                        if (z) {
                            ol8Var2 = ol8Var3;
                        }
                        qo8Var = new qo8(str9, Collections.EMPTY_MAP, ol8Var2, null);
                    }
                    arrayList2.add(Pair.create(mi8Var110, qo8Var));
                } else {
                    str2 = null;
                }
                if (z) {
                    ji8Var = (ji8) mi8Var2.h();
                    while (i4 < mi8Var2.p()) {
                        oi8 oi8Var9 = (oi8) mi8Var2.q(i4).h();
                        oi8Var9.b0();
                        oi8Var9.C(j);
                        ji8Var.b();
                        ((mi8) ((xl8) ji8Var).y).x(i4, (qi8) oi8Var9.d());
                    }
                    arrayList2.add(Pair.create((mi8) ji8Var.d(), qo8VarH1));
                    k(arrayList);
                    u(false, 204, null, null, str, arrayList2);
                    if (n(str, qo8VarH1.a())) {
                        q().n1().c(str, "[sgtm] Sending sgtm batches available notification to app");
                        intent = new Intent();
                        intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        intent.setPackage(str);
                        contextD0 = ni8Var.d0();
                        if (Build.VERSION.SDK_INT < i) {
                            contextD0.sendBroadcast(intent);
                            return;
                        } else {
                            a44.k(contextD0, intent, a44.d(a44.c(a44.b())));
                            return;
                        }
                    }
                    return;
                }
                str3 = str;
                mi8Var = mi8Var2;
            } else {
                str2 = null;
            }
            dh8Var = this.y;
            R(dh8Var);
            if (dh8Var.A1()) {
                if (Log.isLoggable(q().q1(), 2)) {
                    strJ1 = i0().J1(mi8Var);
                } else {
                    strJ1 = str2;
                }
                i0();
                byte[] bArrA3 = mi8Var.a();
                k(arrayList);
                this.F.G.h(j);
                q().n1().e(str3, Integer.valueOf(bArrA3.length), strJ1, "Uploading data. app, uncompressed size, data");
                this.R = true;
                R(dh8Var);
                dh8Var.E1(str3, qo8VarH1, mi8Var, new aw4(this, str3, arrayList2));
            }
        } catch (Throwable th19) {
            th = th19;
            r14 = r11;
        }
    }

    public final void m0(uq8 uq8Var) {
        z().f1();
        k0();
        String str = uq8Var.x;
        lq7.i(str);
        gc8 gc8VarB = gc8.b(uq8Var.V);
        q().L.d(str, gc8VarB, "Setting DMA consent for package");
        z().f1();
        k0();
        pj8 pj8VarA = gc8.c(100, o0(str)).a();
        this.Z.put(str, gc8VarB);
        ec8 ec8Var = this.z;
        R(ec8Var);
        lq7.l(str);
        lq7.l(gc8VarB);
        ec8Var.f1();
        ec8Var.h1();
        uj8 uj8VarZ1 = ec8Var.z1(str);
        uj8 uj8Var = uj8.c;
        if (uj8VarZ1 == uj8Var) {
            ec8Var.B1(str, uj8Var);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", gc8VarB.b);
        ec8Var.D1(contentValues);
        pj8 pj8VarA2 = gc8.c(100, o0(str)).a();
        z().f1();
        k0();
        pj8 pj8Var = pj8.B;
        pj8 pj8Var2 = pj8.A;
        boolean z = pj8VarA == pj8Var2 && pj8VarA2 == pj8Var;
        boolean z2 = pj8VarA == pj8Var && pj8VarA2 == pj8Var2;
        if (z || z2) {
            q().L.c(str, "Generated _dcu event for");
            Bundle bundle = new Bundle();
            ec8 ec8Var2 = this.z;
            R(ec8Var2);
            if (ec8Var2.k2(b(), str, false, false, false, false).f < b0().o1(str, xf8.m0)) {
                bundle.putLong("_r", 1L);
                ec8 ec8Var3 = this.z;
                R(ec8Var3);
                q().L.d(str, Long.valueOf(ec8Var3.k2(b(), str, false, false, true, false).f), "_dcu realtime event count");
            }
            this.g0.b(str, "_dcu", bundle);
        }
    }

    public final boolean n(String str, String str2) {
        ec8 ec8Var = this.z;
        R(ec8Var);
        fh8 fh8VarI2 = ec8Var.i2(str);
        HashMap map = this.b0;
        if (fh8VarI2 != null && j0().G1(str, fh8VarI2.C())) {
            map.remove(str2);
            return true;
        }
        cp8 cp8Var = (cp8) map.get(str2);
        if (cp8Var != null) {
            cp8Var.a.h0().getClass();
            if (System.currentTimeMillis() < cp8Var.c) {
                return false;
            }
        }
        return true;
    }

    public final gc8 n0(String str) {
        z().f1();
        k0();
        HashMap map = this.Z;
        gc8 gc8Var = (gc8) map.get(str);
        if (gc8Var != null) {
            return gc8Var;
        }
        ec8 ec8Var = this.z;
        R(ec8Var);
        lq7.l(str);
        ec8Var.f1();
        ec8Var.h1();
        gc8 gc8VarB = gc8.b(ec8Var.C1("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}));
        map.put(str, gc8VarB);
        return gc8VarB;
    }

    public final void o(String str) throws Throwable {
        Throwable th;
        fp8 fp8Var;
        Throwable th2;
        z().f1();
        k0();
        this.S = true;
        try {
            ni8 ni8Var = this.I;
            ni8Var.getClass();
            Boolean bool = ni8Var.j().C;
            try {
                if (bool == null) {
                    q().G.b("Upload data called on the client side before use of service was decided");
                    fp8Var = this;
                } else if (bool.booleanValue()) {
                    q().D.b("Upload called in the client side when service should be used");
                    fp8Var = this;
                } else if (this.L > 0) {
                    K();
                    fp8Var = this;
                } else {
                    try {
                        dh8 dh8Var = this.y;
                        R(dh8Var);
                        if (dh8Var.A1()) {
                            ec8 ec8Var = this.z;
                            R(ec8Var);
                            if (ec8Var.m1(str)) {
                                ec8 ec8Var2 = this.z;
                                R(ec8Var2);
                                lq7.i(str);
                                ec8Var2.f1();
                                ec8Var2.h1();
                                List listL1 = ec8Var2.l1(str, jo8.b(new ol8[]{ol8.z}), 1);
                                ip8 ip8Var = listL1.isEmpty() ? null : (ip8) listL1.get(0);
                                if (ip8Var != null) {
                                    mi8 mi8Var = ip8Var.b;
                                    q().L.e(str, ip8Var.e, ip8Var.c, "[sgtm] Uploading data from upload queue. appId, type, url");
                                    byte[] bArrA = mi8Var.a();
                                    if (Log.isLoggable(q().q1(), 2)) {
                                        dh8 dh8Var2 = this.D;
                                        R(dh8Var2);
                                        q().L.e(str, Integer.valueOf(bArrA.length), dh8Var2.J1(mi8Var), "[sgtm] Uploading data from upload queue. appId, uncompressed size, data");
                                    }
                                    qo8 qo8Var = new qo8(ip8Var.c, ip8Var.d, ip8Var.e, null);
                                    this.R = true;
                                    dh8 dh8Var3 = this.y;
                                    R(dh8Var3);
                                    fp8Var = this;
                                    try {
                                        dh8Var3.E1(str, qo8Var, mi8Var, new zu4(16, fp8Var, str, ip8Var, false));
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th2 = th;
                                        fp8Var.S = false;
                                        fp8Var.M();
                                        throw th2;
                                    }
                                } else {
                                    fp8Var = this;
                                }
                            } else {
                                q().L.c(str, "[sgtm] Upload queue has no batches for appId");
                                fp8Var = this;
                            }
                        } else {
                            q().L.b("Network not connected, ignoring upload request");
                            K();
                            fp8Var = this;
                        }
                    } catch (Throwable th4) {
                        fp8Var = this;
                        th2 = th4;
                        fp8Var.S = false;
                        fp8Var.M();
                        throw th2;
                    }
                }
                fp8Var.S = false;
                fp8Var.M();
            } catch (Throwable th5) {
                th2 = th5;
                fp8Var = this;
            }
        } catch (Throwable th6) {
            th = th6;
            fp8Var = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    public final Bundle o0(String str) {
        z().f1();
        k0();
        ai8 ai8Var = this.x;
        R(ai8Var);
        if (ai8Var.B1(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        uj8 uj8VarA = a(str);
        Bundle bundle2 = new Bundle();
        Iterator it = uj8VarA.a.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iOrdinal = ((pj8) entry.getValue()).ordinal();
            String str2 = iOrdinal != 2 ? iOrdinal != 3 ? null : "granted" : "denied";
            if (str2 != null) {
                bundle2.putString(((sj8) entry.getKey()).x, str2);
            }
        }
        bundle.putAll(bundle2);
        gc8 gc8VarP0 = p0(str, n0(str), uj8VarA, new o66(7));
        Bundle bundle3 = new Bundle();
        for (Map.Entry entry2 : gc8VarP0.e.entrySet()) {
            int iOrdinal2 = ((pj8) entry2.getValue()).ordinal();
            String str3 = iOrdinal2 != 2 ? iOrdinal2 != 3 ? null : "granted" : "denied";
            if (str3 != null) {
                bundle3.putString(((sj8) entry2.getKey()).x, str3);
            }
        }
        Boolean bool = gc8VarP0.c;
        if (bool != null) {
            bundle3.putString("is_dma_region", bool.toString());
        }
        String str4 = gc8VarP0.d;
        if (str4 != null) {
            bundle3.putString("cps_display_str", str4);
        }
        bundle.putAll(bundle3);
        ec8 ec8Var = this.z;
        R(ec8Var);
        mp8 mp8VarA2 = ec8Var.a2(str, "_npa");
        bundle.putString("ad_personalization", 1 != (mp8VarA2 != null ? mp8VarA2.e.equals(1L) : C(str, new o66(7))) ? "granted" : "denied");
        return bundle;
    }

    public final void p(String str, boolean z, Long l, Long l2) {
        ec8 ec8Var = this.z;
        R(ec8Var);
        fh8 fh8VarI2 = ec8Var.i2(str);
        if (fh8VarI2 != null) {
            ni8 ni8Var = fh8VarI2.a;
            ii8 ii8Var = ni8Var.D;
            ni8.g(ii8Var);
            ii8Var.f1();
            fh8VarI2.Q |= fh8VarI2.y != z;
            fh8VarI2.y = z;
            ii8 ii8Var2 = ni8Var.D;
            ni8.g(ii8Var2);
            ii8Var2.f1();
            fh8VarI2.Q |= !Objects.equals(fh8VarI2.z, l);
            fh8VarI2.z = l;
            ii8 ii8Var3 = ni8Var.D;
            ni8.g(ii8Var3);
            ii8Var3.f1();
            fh8VarI2.Q |= !Objects.equals(fh8VarI2.A, l2);
            fh8VarI2.A = l2;
            if (fh8VarI2.o()) {
                ec8 ec8Var2 = this.z;
                R(ec8Var2);
                ec8Var2.j2(fh8VarI2, false);
            }
        }
    }

    public final gc8 p0(String str, gc8 gc8Var, uj8 uj8Var, o66 o66Var) {
        sj8 sj8VarR1;
        pj8 pj8VarK1;
        ai8 ai8Var = this.x;
        R(ai8Var);
        gg8 gg8VarB1 = ai8Var.B1(str);
        int i = 90;
        pj8 pj8Var = pj8.A;
        sj8 sj8Var = sj8.A;
        if (gg8VarB1 == null) {
            if (gc8Var.a() == pj8Var) {
                i = gc8Var.a;
                o66Var.j(sj8Var, i);
            } else {
                o66Var.k(sj8Var, rb8.G);
            }
            return new gc8(Boolean.FALSE, i, Boolean.TRUE, "-");
        }
        pj8 pj8VarA = gc8Var.a();
        pj8 pj8Var2 = pj8.B;
        if (pj8VarA == pj8Var2 || pj8VarA == pj8Var) {
            i = gc8Var.a;
            o66Var.j(sj8Var, i);
        } else {
            pj8 pj8Var3 = pj8.z;
            pj8 pj8Var4 = pj8.y;
            if (pj8VarA != pj8Var3 || (pj8VarK1 = ai8Var.k1(str, sj8Var)) == pj8Var4) {
                ai8Var.f1();
                ai8Var.m1(str);
                gg8 gg8VarB2 = ai8Var.B1(str);
                if (gg8VarB2 != null) {
                    Iterator it = gg8VarB2.p().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            sj8VarR1 = null;
                            break;
                        }
                        vf8 vf8Var = (vf8) it.next();
                        if (sj8Var == ai8.r1(vf8Var.o())) {
                            sj8VarR1 = ai8.r1(vf8Var.p());
                            break;
                        }
                    }
                } else {
                    sj8VarR1 = null;
                    break;
                }
                EnumMap enumMap = uj8Var.a;
                sj8 sj8Var2 = sj8.y;
                pj8 pj8Var5 = (pj8) enumMap.get(sj8Var2);
                if (pj8Var5 != null) {
                    pj8Var4 = pj8Var5;
                }
                boolean z = pj8Var4 == pj8Var2 || pj8Var4 == pj8Var;
                if (sj8VarR1 == sj8Var2 && z) {
                    o66Var.k(sj8Var, rb8.A);
                    pj8VarA = pj8Var4;
                } else {
                    o66Var.k(sj8Var, rb8.z);
                    pj8VarA = true != ai8Var.A1(str, sj8Var) ? pj8Var : pj8Var2;
                }
            } else {
                o66Var.k(sj8Var, rb8.F);
                pj8VarA = pj8VarK1;
            }
        }
        ai8Var.f1();
        ai8Var.m1(str);
        gg8 gg8VarB3 = ai8Var.B1(str);
        boolean z2 = gg8VarB3 == null || !gg8VarB3.r() || gg8VarB3.s();
        R(ai8Var);
        ai8Var.f1();
        ai8Var.m1(str);
        TreeSet treeSet = new TreeSet();
        gg8 gg8VarB4 = ai8Var.B1(str);
        if (gg8VarB4 != null) {
            Iterator it2 = gg8VarB4.q().iterator();
            while (it2.hasNext()) {
                treeSet.add(((dg8) it2.next()).o());
            }
        }
        if (pj8VarA == pj8Var || treeSet.isEmpty()) {
            return new gc8(Boolean.FALSE, i, Boolean.valueOf(z2), "-");
        }
        return new gc8(Boolean.TRUE, i, Boolean.valueOf(z2), z2 ? TextUtils.join("", treeSet) : "");
    }

    public final yg8 q() {
        ni8 ni8Var = this.I;
        lq7.l(ni8Var);
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        return yg8Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x011f */
    public final void r(String str, oi8 oi8Var) {
        int iU1;
        int iIndexOf;
        ai8 ai8Var = this.x;
        R(ai8Var);
        ai8Var.f1();
        ai8Var.m1(str);
        ok okVar = ai8Var.C;
        Set set = (Set) okVar.get(str);
        if (set != null) {
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).Z0(set);
        }
        R(ai8Var);
        ai8Var.f1();
        ai8Var.m1(str);
        if (okVar.get(str) != null && (((Set) okVar.get(str)).contains("device_model") || ((Set) okVar.get(str)).contains("device_info"))) {
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).p1();
        }
        R(ai8Var);
        if (ai8Var.y1(str)) {
            String strH2 = ((qi8) ((xl8) oi8Var).y).h2();
            if (!TextUtils.isEmpty(strH2) && (iIndexOf = strH2.indexOf(".")) != -1) {
                String strSubstring = strH2.substring(0, iIndexOf);
                oi8Var.b();
                ((qi8) ((xl8) oi8Var).y).n0(strSubstring);
            }
        }
        R(ai8Var);
        ai8Var.f1();
        ai8Var.m1(str);
        if (okVar.get(str) != null && ((Set) okVar.get(str)).contains("user_id") && (iU1 = dh8.U1("_id", oi8Var)) != -1) {
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).d0(iU1);
        }
        R(ai8Var);
        ai8Var.f1();
        ai8Var.m1(str);
        if (okVar.get(str) != null && ((Set) okVar.get(str)).contains("google_signals")) {
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).R0();
        }
        R(ai8Var);
        if (ai8Var.z1(str)) {
            oi8Var.b();
            ((qi8) ((xl8) oi8Var).y).C1();
            if (a(str).i(sj8.z)) {
                HashMap map = this.a0;
                bp8 bp8Var = (bp8) map.get(str);
                if (bp8Var != null) {
                    long jN1 = b0().n1(str, xf8.k0) + bp8Var.b;
                    h0().getClass();
                    if (jN1 < SystemClock.elapsedRealtime()) {
                        bp8Var = new bp8(this, j0().Y1());
                        map.put(str, bp8Var);
                    }
                } else {
                    bp8Var = new bp8(this, j0().Y1());
                    map.put(str, bp8Var);
                }
                String str2 = bp8Var.a;
                oi8Var.b();
                ((qi8) ((xl8) oi8Var).y).a1(str2);
            }
        }
        R(ai8Var);
        ai8Var.f1();
        ai8Var.m1(str);
        if (okVar.get(str) == null || !((Set) okVar.get(str)).contains("enhanced_user_id")) {
            return;
        }
        oi8Var.b();
        ((qi8) ((xl8) oi8Var).y).Y0();
    }

    public final void s(oi8 oi8Var, gj1 gj1Var) {
        String strY1;
        String strY2;
        for (int i = 0; i < oi8Var.W(); i++) {
            yh8 yh8Var = (yh8) ((qi8) ((xl8) oi8Var).y).S1(i).h();
            Iterator it = yh8Var.g().iterator();
            while (it.hasNext()) {
                if ("_c".equals(((ei8) it.next()).p())) {
                    if (((qi8) gj1Var.y).F0() >= b0().o1(((qi8) gj1Var.y).o(), xf8.l0)) {
                        int iO1 = b0().o1(((qi8) gj1Var.y).o(), xf8.y0);
                        LinkedList linkedList = this.N;
                        dh8 dh8Var = this.D;
                        if (iO1 > 0) {
                            ec8 ec8Var = this.z;
                            R(ec8Var);
                            if (ec8Var.k2(b(), ((qi8) gj1Var.y).o(), false, false, false, true).g > iO1) {
                                ci8 ci8VarA = ei8.A();
                                ci8VarA.g("_tnr");
                                ci8VarA.j(1L);
                                yh8Var.k((ei8) ci8VarA.d());
                            } else {
                                if (b0().q1(((qi8) gj1Var.y).o(), xf8.R0)) {
                                    strY2 = j0().Y1();
                                    ci8 ci8VarA2 = ei8.A();
                                    ci8VarA2.g("_tu");
                                    ci8VarA2.h(strY2);
                                    yh8Var.k((ei8) ci8VarA2.d());
                                } else {
                                    strY2 = null;
                                }
                                ci8 ci8VarA3 = ei8.A();
                                ci8VarA3.g("_tr");
                                ci8VarA3.j(1L);
                                yh8Var.k((ei8) ci8VarA3.d());
                                R(dh8Var);
                                ao8 ao8VarH1 = dh8Var.H1(((qi8) gj1Var.y).o(), oi8Var, yh8Var, strY2);
                                if (ao8VarH1 != null) {
                                    q().L.d(((qi8) gj1Var.y).o(), ao8VarH1.x, "Generated trigger URI. appId, uri");
                                    ec8 ec8Var2 = this.z;
                                    R(ec8Var2);
                                    ec8Var2.A1(((qi8) gj1Var.y).o(), ao8VarH1);
                                    if (!linkedList.contains(((qi8) gj1Var.y).o())) {
                                        linkedList.add(((qi8) gj1Var.y).o());
                                    }
                                }
                            }
                        } else {
                            if (b0().q1(((qi8) gj1Var.y).o(), xf8.R0)) {
                                strY1 = j0().Y1();
                                ci8 ci8VarA4 = ei8.A();
                                ci8VarA4.g("_tu");
                                ci8VarA4.h(strY1);
                                yh8Var.k((ei8) ci8VarA4.d());
                            } else {
                                strY1 = null;
                            }
                            ci8 ci8VarA5 = ei8.A();
                            ci8VarA5.g("_tr");
                            ci8VarA5.j(1L);
                            yh8Var.k((ei8) ci8VarA5.d());
                            R(dh8Var);
                            ao8 ao8VarH2 = dh8Var.H1(((qi8) gj1Var.y).o(), oi8Var, yh8Var, strY1);
                            if (ao8VarH2 != null) {
                                q().L.d(((qi8) gj1Var.y).o(), ao8VarH2.x, "Generated trigger URI. appId, uri");
                                ec8 ec8Var3 = this.z;
                                R(ec8Var3);
                                ec8Var3.A1(((qi8) gj1Var.y).o(), ao8VarH2);
                                if (!linkedList.contains(((qi8) gj1Var.y).o())) {
                                    linkedList.add(((qi8) gj1Var.y).o());
                                }
                            }
                        }
                    }
                    zh8 zh8Var = (zh8) yh8Var.d();
                    oi8Var.b();
                    ((qi8) ((xl8) oi8Var).y).W(i, zh8Var);
                    break;
                }
            }
        }
    }

    public final void t(String str, ci8 ci8Var, Bundle bundle, String str2) {
        int iMax;
        List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si"));
        if (qp8.E1(((ei8) ((xl8) ci8Var).y).p()) || qp8.E1(str)) {
            qb8 qb8VarB0 = b0();
            qb8VarB0.getClass();
            iMax = Math.max(Math.max(Math.min(qb8VarB0.o1(str2, xf8.h0), 500), 100), 256);
        } else {
            qb8 qb8VarB1 = b0();
            qb8VarB1.getClass();
            iMax = Math.max(Math.min(qb8VarB1.o1(str2, xf8.h0), 500), 100);
        }
        long j = iMax;
        long jCodePointCount = ((ei8) ((xl8) ci8Var).y).r().codePointCount(0, ((ei8) ((xl8) ci8Var).y).r().length());
        j0();
        String strP = ((ei8) ((xl8) ci8Var).y).p();
        b0();
        String strL1 = qp8.l1(strP, 40, true);
        if (jCodePointCount <= j || listUnmodifiableList.contains(((ei8) ((xl8) ci8Var).y).p())) {
            return;
        }
        if ("_ev".equals(((ei8) ((xl8) ci8Var).y).p())) {
            j0();
            String strR = ((ei8) ((xl8) ci8Var).y).r();
            qb8 qb8VarB2 = b0();
            qb8VarB2.getClass();
            bundle.putString("_ev", qp8.l1(strR, Math.max(Math.max(Math.min(qb8VarB2.o1(str2, xf8.h0), 500), 100), 256), true));
            return;
        }
        q().I.d(strL1, Long.valueOf(jCodePointCount), "Param value is too long; discarded. Name, value length");
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strL1);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(((ei8) ((xl8) ci8Var).y).p());
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0153 */
    /* JADX WARN: Code duplicated, block: B:107:0x0113 */
    /* JADX WARN: Code duplicated, block: B:109:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:112:0x0199 */
    /* JADX WARN: Code duplicated, block: B:113:0x0171 */
    /* JADX WARN: Code duplicated, block: B:22:0x008f */
    /* JADX WARN: Code duplicated, block: B:24:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:29:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:36:0x00ff */
    /* JADX WARN: Code duplicated, block: B:41:0x011f */
    /* JADX WARN: Code duplicated, block: B:44:0x0134 */
    /* JADX WARN: Code duplicated, block: B:55:0x015e */
    /* JADX WARN: Code duplicated, block: B:59:0x0188 */
    /* JADX WARN: Code duplicated, block: B:64:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:66:0x01dc */
    /* JADX WARN: Code duplicated, block: B:70:0x01f5 */
    /* JADX WARN: Code duplicated, block: B:83:0x0231 */
    /* JADX WARN: Code duplicated, block: B:85:0x023c */
    /* JADX WARN: Code duplicated, block: B:87:0x0242 */
    /* JADX WARN: Code duplicated, block: B:89:0x024b */
    /* JADX WARN: Code duplicated, block: B:92:0x0255 */
    public final void u(boolean z, int i, Throwable th, byte[] bArr, String str, List list) {
        Integer numValueOf;
        HashMap map;
        Iterator it;
        boolean zHasNext;
        ol8 ol8Var;
        Iterator it2;
        List listL1;
        ec8 ec8Var;
        long j;
        mi8 mi8Var;
        qo8 qo8Var;
        Map map2;
        mi8 mi8Var2;
        qo8 qo8Var2;
        ol8 ol8Var2;
        ol8 ol8Var3;
        Map map3;
        long jK1;
        int i2 = i;
        dh8 dh8Var = this.y;
        z().f1();
        k0();
        try {
            byte[] bArr2 = bArr == null ? new byte[0] : bArr;
            ArrayList<Long> arrayList = this.V;
            lq7.l(arrayList);
            this.V = null;
            if (z) {
                if (i2 == 200) {
                    if (th != null) {
                        a20 a20Var = q().L;
                        numValueOf = Integer.valueOf(i2);
                        a20Var.d(numValueOf, Boolean.valueOf(z), "Network upload successful with code, uploadAttempted");
                        try {
                            if (z) {
                                py6 py6Var = this.F.F;
                                h0().getClass();
                                py6Var.h(System.currentTimeMillis());
                            }
                            this.F.G.h(0L);
                            K();
                            if (z) {
                                q().L.d(numValueOf, Integer.valueOf(bArr2.length), "Successful upload. Got network response. code, size");
                            } else {
                                q().L.b("Purged empty bundles");
                            }
                            ec8 ec8Var2 = this.z;
                            R(ec8Var2);
                            ec8Var2.S1();
                            try {
                                map = new HashMap();
                                it = list.iterator();
                                while (true) {
                                    zHasNext = it.hasNext();
                                    ol8Var = ol8.B;
                                    if (!zHasNext) {
                                        break;
                                        break;
                                    }
                                    Pair pair = (Pair) it.next();
                                    mi8Var2 = (mi8) pair.first;
                                    qo8Var2 = (qo8) pair.second;
                                    ol8Var2 = qo8Var2.c;
                                    ol8Var3 = qo8Var2.c;
                                    if (ol8Var2 != ol8Var) {
                                        ec8 ec8Var3 = this.z;
                                        R(ec8Var3);
                                        String str2 = qo8Var2.a;
                                        map3 = qo8Var2.b;
                                        if (map3 == null) {
                                            map3 = Collections.EMPTY_MAP;
                                        }
                                        jK1 = ec8Var3.k1(str, mi8Var2, str2, map3, ol8Var3, null);
                                        if (ol8Var3 == ol8.C) {
                                            map.put(mi8Var2.s(), Long.valueOf(jK1));
                                        }
                                    }
                                }
                                it2 = list.iterator();
                                while (it2.hasNext()) {
                                    Pair pair2 = (Pair) it2.next();
                                    mi8Var = (mi8) pair2.first;
                                    qo8Var = (qo8) pair2.second;
                                    if (qo8Var.c == ol8Var) {
                                        Long l = (Long) map.get(mi8Var.s());
                                        ec8 ec8Var4 = this.z;
                                        R(ec8Var4);
                                        ol8 ol8Var4 = ol8Var;
                                        String str3 = qo8Var.a;
                                        map2 = qo8Var.b;
                                        if (map2 == null) {
                                            map2 = Collections.EMPTY_MAP;
                                        }
                                        ec8Var4.k1(str, mi8Var, str3, map2, qo8Var.c, l);
                                        ol8Var = ol8Var4;
                                    }
                                }
                                ec8 ec8Var5 = this.z;
                                R(ec8Var5);
                                listL1 = ec8Var5.l1(str, jo8.b(new ol8[]{ol8Var}), 1);
                                if (!listL1.isEmpty()) {
                                    j = ((ip8) listL1.get(0)).f;
                                    h0().getClass();
                                    if (System.currentTimeMillis() > ((Long) xf8.F.a(null)).longValue() + j) {
                                        q().G.d(str, Long.valueOf(j), "[sgtm] client batches are queued too long. appId, creationTime");
                                    }
                                }
                                for (Long l2 : arrayList) {
                                    try {
                                        ec8 ec8Var6 = this.z;
                                        R(ec8Var6);
                                        ec8Var6.p1(l2.longValue());
                                    } catch (SQLiteException e) {
                                        ArrayList arrayList2 = this.W;
                                        if (arrayList2 == null || !arrayList2.contains(l2)) {
                                            throw e;
                                        }
                                    }
                                }
                                ec8 ec8Var7 = this.z;
                                R(ec8Var7);
                                ec8Var7.T1();
                                ec8 ec8Var8 = this.z;
                                R(ec8Var8);
                                ec8Var8.U1();
                                this.W = null;
                                R(dh8Var);
                                if (dh8Var.A1()) {
                                    ec8Var = this.z;
                                    R(ec8Var);
                                    if (ec8Var.m1(str)) {
                                        o(str);
                                    } else {
                                        R(dh8Var);
                                        if (dh8Var.A1()) {
                                            this.X = -1L;
                                            K();
                                        } else {
                                            this.X = -1L;
                                            K();
                                        }
                                    }
                                } else {
                                    R(dh8Var);
                                    if (dh8Var.A1()) {
                                        this.X = -1L;
                                        K();
                                    } else {
                                        this.X = -1L;
                                        K();
                                    }
                                }
                                this.L = 0L;
                            } catch (Throwable th2) {
                                ec8 ec8Var9 = this.z;
                                R(ec8Var9);
                                ec8Var9.U1();
                                throw th2;
                            }
                        } catch (SQLiteException e2) {
                            q().D.c(e2, "Database error while trying to delete uploaded bundles");
                            h0().getClass();
                            this.L = SystemClock.elapsedRealtime();
                            q().L.c(Long.valueOf(this.L), "Disable upload, time");
                        }
                    }
                } else if (i2 == 204) {
                    i2 = 204;
                    if (th != null) {
                        a20 a20Var2 = q().L;
                        numValueOf = Integer.valueOf(i2);
                        a20Var2.d(numValueOf, Boolean.valueOf(z), "Network upload successful with code, uploadAttempted");
                        try {
                            if (z) {
                                py6 py6Var2 = this.F.F;
                                h0().getClass();
                                py6Var2.h(System.currentTimeMillis());
                            }
                            this.F.G.h(0L);
                            K();
                            if (z) {
                                q().L.d(numValueOf, Integer.valueOf(bArr2.length), "Successful upload. Got network response. code, size");
                            } else {
                                q().L.b("Purged empty bundles");
                            }
                            ec8 ec8Var10 = this.z;
                            R(ec8Var10);
                            ec8Var10.S1();
                            try {
                                map = new HashMap();
                                it = list.iterator();
                                while (true) {
                                    zHasNext = it.hasNext();
                                    ol8Var = ol8.B;
                                    if (!zHasNext) {
                                        break;
                                        break;
                                    }
                                    Pair pair3 = (Pair) it.next();
                                    mi8Var2 = (mi8) pair3.first;
                                    qo8Var2 = (qo8) pair3.second;
                                    ol8Var2 = qo8Var2.c;
                                    ol8Var3 = qo8Var2.c;
                                    if (ol8Var2 != ol8Var) {
                                        ec8 ec8Var11 = this.z;
                                        R(ec8Var11);
                                        String str4 = qo8Var2.a;
                                        map3 = qo8Var2.b;
                                        if (map3 == null) {
                                            map3 = Collections.EMPTY_MAP;
                                        }
                                        jK1 = ec8Var11.k1(str, mi8Var2, str4, map3, ol8Var3, null);
                                        if (ol8Var3 == ol8.C) {
                                            map.put(mi8Var2.s(), Long.valueOf(jK1));
                                        }
                                    }
                                }
                                it2 = list.iterator();
                                while (it2.hasNext()) {
                                    Pair pair4 = (Pair) it2.next();
                                    mi8Var = (mi8) pair4.first;
                                    qo8Var = (qo8) pair4.second;
                                    if (qo8Var.c == ol8Var) {
                                        Long l3 = (Long) map.get(mi8Var.s());
                                        ec8 ec8Var12 = this.z;
                                        R(ec8Var12);
                                        ol8 ol8Var5 = ol8Var;
                                        String str5 = qo8Var.a;
                                        map2 = qo8Var.b;
                                        if (map2 == null) {
                                            map2 = Collections.EMPTY_MAP;
                                        }
                                        ec8Var12.k1(str, mi8Var, str5, map2, qo8Var.c, l3);
                                        ol8Var = ol8Var5;
                                    }
                                }
                                ec8 ec8Var13 = this.z;
                                R(ec8Var13);
                                listL1 = ec8Var13.l1(str, jo8.b(new ol8[]{ol8Var}), 1);
                                if (!listL1.isEmpty()) {
                                    j = ((ip8) listL1.get(0)).f;
                                    h0().getClass();
                                    if (System.currentTimeMillis() > ((Long) xf8.F.a(null)).longValue() + j) {
                                        q().G.d(str, Long.valueOf(j), "[sgtm] client batches are queued too long. appId, creationTime");
                                    }
                                }
                                while (r2.hasNext()) {
                                    try {
                                        ec8 ec8Var14 = this.z;
                                        R(ec8Var14);
                                        ec8Var14.p1(l2.longValue());
                                    } catch (SQLiteException e3) {
                                        ArrayList arrayList3 = this.W;
                                        if (arrayList3 == null || !arrayList3.contains(l2)) {
                                            throw e3;
                                        }
                                    }
                                }
                                ec8 ec8Var15 = this.z;
                                R(ec8Var15);
                                ec8Var15.T1();
                                ec8 ec8Var16 = this.z;
                                R(ec8Var16);
                                ec8Var16.U1();
                                this.W = null;
                                R(dh8Var);
                                if (dh8Var.A1()) {
                                    ec8Var = this.z;
                                    R(ec8Var);
                                    if (ec8Var.m1(str)) {
                                        o(str);
                                    } else {
                                        R(dh8Var);
                                        if (dh8Var.A1()) {
                                            this.X = -1L;
                                            K();
                                        } else {
                                            this.X = -1L;
                                            K();
                                        }
                                    }
                                } else {
                                    R(dh8Var);
                                    if (dh8Var.A1()) {
                                        this.X = -1L;
                                        K();
                                    } else {
                                        this.X = -1L;
                                        K();
                                    }
                                }
                                this.L = 0L;
                            } catch (Throwable th3) {
                                ec8 ec8Var17 = this.z;
                                R(ec8Var17);
                                ec8Var17.U1();
                                throw th3;
                            }
                        } catch (SQLiteException e4) {
                            q().D.c(e4, "Database error while trying to delete uploaded bundles");
                            h0().getClass();
                            this.L = SystemClock.elapsedRealtime();
                            q().L.c(Long.valueOf(this.L), "Disable upload, time");
                        }
                    }
                }
                String str6 = new String(bArr2, StandardCharsets.UTF_8);
                q().I.e(Integer.valueOf(i2), th, str6.substring(0, Math.min(32, str6.length())), "Network upload failed. Will retry later. code, error");
                py6 py6Var3 = this.F.G;
                h0().getClass();
                py6Var3.h(System.currentTimeMillis());
                if (i2 == 503 || i2 == 429) {
                    py6 py6Var4 = this.F.E;
                    h0().getClass();
                    py6Var4.h(System.currentTimeMillis());
                }
                ec8 ec8Var18 = this.z;
                R(ec8Var18);
                ec8Var18.r1(arrayList);
                K();
            } else {
                a20 a20Var3 = q().L;
                numValueOf = Integer.valueOf(i2);
                a20Var3.d(numValueOf, Boolean.valueOf(z), "Network upload successful with code, uploadAttempted");
                try {
                    if (z) {
                        py6 py6Var5 = this.F.F;
                        h0().getClass();
                        py6Var5.h(System.currentTimeMillis());
                    }
                    this.F.G.h(0L);
                    K();
                    if (z) {
                        q().L.d(numValueOf, Integer.valueOf(bArr2.length), "Successful upload. Got network response. code, size");
                    } else {
                        q().L.b("Purged empty bundles");
                    }
                    ec8 ec8Var19 = this.z;
                    R(ec8Var19);
                    ec8Var19.S1();
                    try {
                        map = new HashMap();
                        it = list.iterator();
                        while (true) {
                            zHasNext = it.hasNext();
                            ol8Var = ol8.B;
                            if (!zHasNext) {
                                break;
                            }
                            Pair pair5 = (Pair) it.next();
                            mi8Var2 = (mi8) pair5.first;
                            qo8Var2 = (qo8) pair5.second;
                            ol8Var2 = qo8Var2.c;
                            ol8Var3 = qo8Var2.c;
                            if (ol8Var2 != ol8Var) {
                                ec8 ec8Var110 = this.z;
                                R(ec8Var110);
                                String str7 = qo8Var2.a;
                                map3 = qo8Var2.b;
                                if (map3 == null) {
                                    map3 = Collections.EMPTY_MAP;
                                }
                                jK1 = ec8Var110.k1(str, mi8Var2, str7, map3, ol8Var3, null);
                                if (ol8Var3 == ol8.C && jK1 != -1 && !mi8Var2.s().isEmpty()) {
                                    map.put(mi8Var2.s(), Long.valueOf(jK1));
                                }
                            }
                        }
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            Pair pair6 = (Pair) it2.next();
                            mi8Var = (mi8) pair6.first;
                            qo8Var = (qo8) pair6.second;
                            if (qo8Var.c == ol8Var) {
                                Long l4 = (Long) map.get(mi8Var.s());
                                ec8 ec8Var111 = this.z;
                                R(ec8Var111);
                                ol8 ol8Var6 = ol8Var;
                                String str8 = qo8Var.a;
                                map2 = qo8Var.b;
                                if (map2 == null) {
                                    map2 = Collections.EMPTY_MAP;
                                }
                                ec8Var111.k1(str, mi8Var, str8, map2, qo8Var.c, l4);
                                ol8Var = ol8Var6;
                            }
                        }
                        ec8 ec8Var112 = this.z;
                        R(ec8Var112);
                        listL1 = ec8Var112.l1(str, jo8.b(new ol8[]{ol8Var}), 1);
                        if (!listL1.isEmpty()) {
                            j = ((ip8) listL1.get(0)).f;
                            h0().getClass();
                            if (System.currentTimeMillis() > ((Long) xf8.F.a(null)).longValue() + j) {
                                q().G.d(str, Long.valueOf(j), "[sgtm] client batches are queued too long. appId, creationTime");
                            }
                        }
                        while (r2.hasNext()) {
                            try {
                                ec8 ec8Var113 = this.z;
                                R(ec8Var113);
                                ec8Var113.p1(l2.longValue());
                            } catch (SQLiteException e5) {
                                ArrayList arrayList4 = this.W;
                                if (arrayList4 == null || !arrayList4.contains(l2)) {
                                    throw e5;
                                }
                            }
                        }
                        ec8 ec8Var114 = this.z;
                        R(ec8Var114);
                        ec8Var114.T1();
                        ec8 ec8Var115 = this.z;
                        R(ec8Var115);
                        ec8Var115.U1();
                        this.W = null;
                        R(dh8Var);
                        if (dh8Var.A1()) {
                            ec8Var = this.z;
                            R(ec8Var);
                            if (ec8Var.m1(str)) {
                                o(str);
                            } else {
                                R(dh8Var);
                                if (dh8Var.A1() || !I()) {
                                    this.X = -1L;
                                    K();
                                } else {
                                    l();
                                }
                            }
                        } else {
                            R(dh8Var);
                            if (dh8Var.A1()) {
                                this.X = -1L;
                                K();
                            } else {
                                this.X = -1L;
                                K();
                            }
                        }
                        this.L = 0L;
                    } catch (Throwable th4) {
                        ec8 ec8Var116 = this.z;
                        R(ec8Var116);
                        ec8Var116.U1();
                        throw th4;
                    }
                } catch (SQLiteException e6) {
                    q().D.c(e6, "Database error while trying to delete uploaded bundles");
                    h0().getClass();
                    this.L = SystemClock.elapsedRealtime();
                    q().L.c(Long.valueOf(this.L), "Disable upload, time");
                }
            }
            this.R = false;
            M();
        } catch (Throwable th5) {
            this.R = false;
            M();
            throw th5;
        }
    }

    public final void v(fh8 fh8Var) {
        ok okVar;
        ok okVar2;
        z().f1();
        if (TextUtils.isEmpty(fh8Var.G())) {
            String strD = fh8Var.D();
            lq7.l(strD);
            w(strD, 204, null, null, null);
            return;
        }
        String strD2 = fh8Var.D();
        lq7.l(strD2);
        q().L.c(strD2, "Fetching remote configuration");
        ai8 ai8Var = this.x;
        R(ai8Var);
        pg8 pg8VarS1 = ai8Var.s1(strD2);
        R(ai8Var);
        ai8Var.f1();
        String str = (String) ai8Var.K.get(strD2);
        if (pg8VarS1 != null) {
            if (TextUtils.isEmpty(str)) {
                okVar2 = null;
            } else {
                okVar2 = new ok(0);
                okVar2.put("If-Modified-Since", str);
            }
            R(ai8Var);
            ai8Var.f1();
            String str2 = (String) ai8Var.L.get(strD2);
            if (!TextUtils.isEmpty(str2)) {
                if (okVar2 == null) {
                    okVar2 = new ok(0);
                }
                okVar2.put("If-None-Match", str2);
            }
            okVar = okVar2;
        } else {
            okVar = null;
        }
        this.Q = true;
        dh8 dh8Var = this.y;
        R(dh8Var);
        o66 o66Var = new o66(9, this);
        ni8 ni8Var = (ni8) ((ko8) dh8Var).y;
        dh8Var.f1();
        dh8Var.h1();
        so8 so8Var = ((eo8) dh8Var).z.G;
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) xf8.f.a(null)).encodedAuthority((String) xf8.g.a(null)).path("config/app/".concat(String.valueOf(fh8Var.G()))).appendQueryParameter("platform", "android");
        ((ni8) ((ko8) so8Var).y).A.l1();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(133005L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            URL url = new URI(string).toURL();
            ii8 ii8Var = ni8Var.D;
            ni8.g(ii8Var);
            ii8Var.s1(new gy7(dh8Var, fh8Var.D(), url, null, okVar, o66Var));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.d(yg8.o1(fh8Var.D()), string, "Failed to parse config URL. Not fetching. appId");
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047 */
    /* JADX WARN: Code duplicated, block: B:16:0x004b */
    /* JADX WARN: Code duplicated, block: B:54:0x015a */
    public final void w(String str, int i, Throwable th, byte[] bArr, Map map) {
        boolean z;
        dh8 dh8Var = this.y;
        z().f1();
        k0();
        lq7.i(str);
        try {
            if (bArr == null) {
                bArr = new byte[0];
            }
            a20 a20Var = q().L;
            Integer numValueOf = Integer.valueOf(bArr.length);
            a20Var.c(numValueOf, "onConfigFetched. Response size");
            ec8 ec8Var = this.z;
            R(ec8Var);
            ec8Var.S1();
            try {
                ec8 ec8Var2 = this.z;
                R(ec8Var2);
                fh8 fh8VarI2 = ec8Var2.i2(str);
                if (i == 200 || i == 204) {
                    if (th == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (i == 304) {
                    i = 304;
                    if (th == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (fh8VarI2 == null) {
                    q().G.c(yg8.o1(str), "App does not exist in onConfigFetched. appId");
                } else {
                    ai8 ai8Var = this.x;
                    if (z || i == 404) {
                        String strJ = J("Last-Modified", map);
                        String strJ2 = J("ETag", map);
                        if (i == 404 || i == 304) {
                            R(ai8Var);
                            if (ai8Var.s1(str) == null) {
                                R(ai8Var);
                                ai8Var.u1(str, null, null, null);
                            }
                        } else {
                            R(ai8Var);
                            ai8Var.u1(str, strJ, strJ2, bArr);
                        }
                        h0().getClass();
                        fh8VarI2.f(System.currentTimeMillis());
                        ec8 ec8Var3 = this.z;
                        R(ec8Var3);
                        ec8Var3.j2(fh8VarI2, false);
                        if (i == 404) {
                            q().I.c(str, "Config not found. Using empty config. appId");
                        } else {
                            q().L.d(Integer.valueOf(i), numValueOf, "Successfully fetched config. Got network response. code, size");
                        }
                        R(dh8Var);
                        if (dh8Var.A1() && I()) {
                            l();
                        } else {
                            R(dh8Var);
                            if (dh8Var.A1()) {
                                ec8 ec8Var4 = this.z;
                                R(ec8Var4);
                                if (ec8Var4.m1(fh8VarI2.D())) {
                                    o(fh8VarI2.D());
                                } else {
                                    K();
                                }
                            } else {
                                K();
                            }
                        }
                    } else {
                        h0().getClass();
                        fh8VarI2.g(System.currentTimeMillis());
                        ec8 ec8Var5 = this.z;
                        R(ec8Var5);
                        ec8Var5.j2(fh8VarI2, false);
                        q().L.d(Integer.valueOf(i), th, "Fetching config failed. code, error");
                        R(ai8Var);
                        ai8Var.f1();
                        ai8Var.K.put(str, null);
                        py6 py6Var = this.F.G;
                        h0().getClass();
                        py6Var.h(System.currentTimeMillis());
                        if (i == 503 || i == 429) {
                            py6 py6Var2 = this.F.E;
                            h0().getClass();
                            py6Var2.h(System.currentTimeMillis());
                        }
                        K();
                    }
                }
                ec8 ec8Var6 = this.z;
                R(ec8Var6);
                ec8Var6.T1();
                ec8 ec8Var7 = this.z;
                R(ec8Var7);
                ec8Var7.U1();
                this.Q = false;
                M();
            } catch (Throwable th2) {
                ec8 ec8Var8 = this.z;
                R(ec8Var8);
                ec8Var8.U1();
                throw th2;
            }
        } catch (Throwable th3) {
            this.Q = false;
            M();
            throw th3;
        }
    }

    public final void x() {
        z().f1();
        k0();
        if (this.K) {
            return;
        }
        this.K = true;
        z().f1();
        FileLock fileLock = this.T;
        ni8 ni8Var = this.I;
        if (fileLock == null || !fileLock.isValid()) {
            ((ni8) ((ko8) this.z).y).getClass();
            try {
                FileChannel channel = new RandomAccessFile(new File(new File(ni8Var.x.getFilesDir(), "google_app_measurement.db").getPath()), "rw").getChannel();
                this.U = channel;
                FileLock fileLockTryLock = channel.tryLock();
                this.T = fileLockTryLock;
                if (fileLockTryLock == null) {
                    q().D.b("Storage concurrent data access panic");
                    return;
                }
                q().L.b("Storage concurrent access okay");
            } catch (FileNotFoundException e) {
                q().D.c(e, "Failed to acquire storage lock");
                return;
            } catch (IOException e2) {
                q().D.c(e2, "Failed to access storage lock file");
                return;
            } catch (OverlappingFileLockException e3) {
                q().G.c(e3, "Storage lock already acquired");
                return;
            }
        } else {
            q().L.b("Storage concurrent access okay");
        }
        FileChannel fileChannel = this.U;
        z().f1();
        int i = 0;
        if (fileChannel == null || !fileChannel.isOpen()) {
            q().D.b("Bad channel to read from");
        } else {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            try {
                fileChannel.position(0L);
                int i2 = fileChannel.read(byteBufferAllocate);
                if (i2 == 4) {
                    byteBufferAllocate.flip();
                    i = byteBufferAllocate.getInt();
                } else if (i2 != -1) {
                    q().G.c(Integer.valueOf(i2), "Unexpected data length. Bytes read");
                }
            } catch (IOException e4) {
                q().D.c(e4, "Failed to read from channel");
            }
        }
        jg8 jg8VarL = ni8Var.l();
        jg8VarL.h1();
        int i3 = jg8VarL.C;
        z().f1();
        if (i > i3) {
            q().D.d(Integer.valueOf(i), Integer.valueOf(i3), "Panic: can't downgrade version. Previous, current version");
            return;
        }
        if (i < i3) {
            FileChannel fileChannel2 = this.U;
            z().f1();
            if (fileChannel2 == null || !fileChannel2.isOpen()) {
                q().D.b("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                byteBufferAllocate2.putInt(i3);
                byteBufferAllocate2.flip();
                try {
                    fileChannel2.truncate(0L);
                    fileChannel2.write(byteBufferAllocate2);
                    fileChannel2.force(true);
                    if (fileChannel2.size() != 4) {
                        q().D.c(Long.valueOf(fileChannel2.size()), "Error writing to channel. Bytes written");
                    }
                    q().L.d(Integer.valueOf(i), Integer.valueOf(i3), "Storage version upgraded. Previous, current version");
                    return;
                } catch (IOException e5) {
                    q().D.c(e5, "Failed to write to channel");
                }
            }
            q().D.d(Integer.valueOf(i), Integer.valueOf(i3), "Storage version upgrade failed. Previous, current version");
        }
    }

    public final ii8 z() {
        ni8 ni8Var = this.I;
        lq7.l(ni8Var);
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        return ii8Var;
    }
}
