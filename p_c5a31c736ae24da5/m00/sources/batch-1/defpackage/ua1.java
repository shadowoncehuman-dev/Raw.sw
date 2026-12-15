package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.soloader.SoLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ua1 {
    public static n21 c;
    public static ReactHostImpl e;
    public static volatile pm4 f;
    public static volatile jm4 g;
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};
    public static final n21 b = new n21(null, null, null);
    public static final byte[] d = new byte[0];

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object B(String str, tt0 tt0Var) {
        q36 q36Var;
        if (tt0Var instanceof q36) {
            q36Var = (q36) tt0Var;
            int i = q36Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                q36Var.y = i - Integer.MIN_VALUE;
            } else {
                q36Var = new q36(tt0Var);
            }
        } else {
            q36Var = new q36(tt0Var);
        }
        Object objS = q36Var.x;
        int i2 = q36Var.y;
        if (i2 == 0) {
            tn2.C(objS);
            nc1 nc1Var = new nc1(5);
            nc1Var.r(str);
            sa6 sa6VarC = nc1Var.c();
            yv4 yv4VarA = zv4.b;
            if (yv4VarA == null) {
                yv4VarA = zv4.a();
                zv4.b = yv4VarA;
            }
            q36Var.y = 1;
            xc0 xc0Var = new xc0(1, ej2.u(q36Var));
            xc0Var.u();
            new qv5(yv4VarA, sa6VarC, false).d(new qh(xc0Var));
            objS = xc0Var.s();
            ov0 ov0Var = ov0.x;
            if (objS == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objS);
        }
        m46 m46Var = (m46) objS;
        o46 o46Var = m46Var.D;
        if (m46Var.i() && o46Var != null) {
            return o46Var.e();
        }
        m46Var.close();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083 */
    /* JADX WARN: Code duplicated, block: B:44:0x008b */
    /* JADX WARN: Code duplicated, block: B:47:0x0090 */
    public static a5 C(be0 be0Var) {
        int i;
        int i2;
        int i3 = be0Var.i(16);
        int i4 = be0Var.i(16);
        if (i4 == 65535) {
            i4 = be0Var.i(24);
            i = 7;
        } else {
            i = 4;
        }
        int i5 = i4 + i;
        if (i3 == 44097) {
            i5 += 2;
        }
        if (be0Var.i(2) == 3) {
            do {
                be0Var.i(2);
            } while (be0Var.h());
        }
        int i6 = be0Var.i(10);
        if (be0Var.h() && be0Var.i(3) > 0) {
            be0Var.t(2);
        }
        int i7 = be0Var.h() ? 48000 : 44100;
        int i8 = be0Var.i(4);
        int[] iArr = a;
        if (i7 == 44100 && i8 == 13) {
            i2 = iArr[i8];
        } else if (i7 != 48000 || i8 >= 14) {
            i2 = 0;
        } else {
            int i9 = iArr[i8];
            int i10 = i6 % 5;
            if (i10 == 1) {
                if (i8 != 3 || i8 == 8) {
                    i2 = i9 + 1;
                } else {
                    i2 = i9;
                }
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (i8 != 3) {
                    }
                    i2 = i9 + 1;
                } else if (i10 == 4 && (i8 == 3 || i8 == 8 || i8 == 11)) {
                    i2 = i9 + 1;
                } else {
                    i2 = i9;
                }
            } else if (i8 == 8 || i8 == 11) {
                i2 = i9 + 1;
            } else {
                i2 = i9;
            }
        }
        return new a5(i7, i5, i2);
    }

    public static void D(be0 be0Var, z4 z4Var) throws b15 {
        int i = be0Var.i(5);
        be0Var.t(2);
        if (be0Var.h()) {
            be0Var.t(5);
        }
        if (i >= 7 && i <= 10) {
            be0Var.s();
        }
        if (be0Var.h()) {
            int i2 = be0Var.i(3);
            if (z4Var.b == -1 && i >= 0 && i <= 15 && (i2 == 0 || i2 == 1)) {
                z4Var.b = i;
            }
            if (be0Var.h()) {
                G(be0Var);
            }
        }
    }

    public static void E(be0 be0Var, z4 z4Var) throws b15 {
        be0Var.t(2);
        boolean zH = be0Var.h();
        int i = be0Var.i(8);
        for (int i2 = 0; i2 < i; i2++) {
            be0Var.t(2);
            if (be0Var.h()) {
                be0Var.t(5);
            }
            if (zH) {
                be0Var.t(24);
            } else {
                if (be0Var.h()) {
                    if (!be0Var.h()) {
                        be0Var.t(4);
                    }
                    z4Var.c = be0Var.i(6) + 1;
                }
                be0Var.t(4);
            }
        }
        if (be0Var.h()) {
            be0Var.t(3);
            if (be0Var.h()) {
                G(be0Var);
            }
        }
    }

    public static void F(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(pa3.g(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }

    public static void G(be0 be0Var) throws b15 {
        int i = be0Var.i(6);
        if (i < 2 || i > 42) {
            throw b15.c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(i)));
        }
        be0Var.t(i * 8);
    }

    public static zm0 a() {
        zm0 zm0Var = new zm0(true);
        zm0Var.J(null);
        return zm0Var;
    }

    public static final void b(aq1 aq1Var) {
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        Object z46Var5;
        Object z46Var6;
        LinkedHashMap linkedHashMap = (LinkedHashMap) aq1Var.e;
        Pair[] pairArr = {new Pair("borderColor", 8), new Pair("borderLeftColor", 0), new Pair("borderRightColor", 2), new Pair("borderTopColor", 1), new Pair("borderBottomColor", 3), new Pair("borderStartColor", 4), new Pair("borderEndColor", 5), new Pair("borderBlockColor", 9), new Pair("borderBlockEndColor", 10), new Pair("borderBlockStartColor", 11)};
        gl2 gl2Var = new gl2(1);
        for (int i = 0; i < 10; i++) {
            Pair pair = pairArr[i];
            String str = (String) pair.x;
            r90 r90Var = new r90(gl2Var, 0, pair.y);
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(Integer.class), Boolean.TRUE));
            if (kdVar == null) {
                try {
                    z46Var6 = new lh7(q40.H(kz4.b), xp.L);
                } catch (Throwable th) {
                    z46Var6 = new z46(th);
                }
                if (z46Var6 instanceof z46) {
                    z46Var6 = null;
                }
                lh7 lh7VarG = (lh7) z46Var6;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.b(Integer.class));
                }
                kdVar = new kd(lh7VarG, null);
            }
            linkedHashMap.put(str, new zo0(str, kdVar, r90Var));
        }
        String[] strArr = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"};
        gl2 gl2Var2 = new gl2(3);
        int i2 = 0;
        int i3 = 0;
        while (i3 < 7) {
            String str2 = strArr[i3];
            int i4 = i2 + 1;
            s90 s90Var = new s90(gl2Var2, i2, 1);
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(Float.class), Boolean.TRUE));
            if (kdVar2 == null) {
                try {
                    z46Var5 = new lh7(q40.H(kz4.f), xp.O);
                } catch (Throwable th2) {
                    z46Var5 = new z46(th2);
                }
                if (z46Var5 instanceof z46) {
                    z46Var5 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var5;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.b(Float.class));
                }
                kdVar2 = new kd(lh7VarG2, null);
            }
            linkedHashMap.put(str2, new zo0(str2, kdVar2, s90Var));
            i3++;
            i2 = i4;
        }
        String[] strArr2 = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius", "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"};
        gl2 gl2Var3 = new gl2(2);
        int i5 = 0;
        int i6 = 0;
        while (i6 < 13) {
            String str3 = strArr2[i6];
            int i7 = i5 + 1;
            s90 s90Var2 = new s90(gl2Var3, i5, 0);
            Map map3 = od.a;
            kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(Float.class), Boolean.TRUE));
            if (kdVar3 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.f), xp.M);
                } catch (Throwable th3) {
                    z46Var4 = new z46(th3);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG3 = (lh7) z46Var4;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.b(Float.class));
                }
                kdVar3 = new kd(lh7VarG3, null);
            }
            linkedHashMap.put(str3, new zo0(str3, kdVar3, s90Var2));
            i6++;
            i5 = i7;
        }
        ru7 ru7Var = new ru7(6);
        Map map4 = od.a;
        kd kdVar4 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
        if (kdVar4 == null) {
            try {
                z46Var = new lh7(q40.H(kz4.j), xp.N);
            } catch (Throwable th4) {
                z46Var = new z46(th4);
            }
            if (z46Var instanceof z46) {
                z46Var = null;
            }
            lh7 lh7VarG4 = (lh7) z46Var;
            if (lh7VarG4 == null) {
                lh7VarG4 = x78.G(iz5.b(String.class));
            }
            kdVar4 = new kd(lh7VarG4, null);
        }
        linkedHashMap.put("borderStyle", new zo0("borderStyle", kdVar4, ru7Var));
        ru7 ru7Var2 = new ru7(5);
        Map map5 = od.a;
        kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(Integer.class), Boolean.TRUE));
        if (kdVar5 == null) {
            try {
                z46Var2 = new lh7(q40.H(kz4.b), xp.K);
            } catch (Throwable th5) {
                z46Var2 = new z46(th5);
            }
            if (z46Var2 instanceof z46) {
                z46Var2 = null;
            }
            lh7 lh7VarG5 = (lh7) z46Var2;
            if (lh7VarG5 == null) {
                lh7VarG5 = x78.G(iz5.b(Integer.class));
            }
            kdVar5 = new kd(lh7VarG5, null);
        }
        linkedHashMap.put("backgroundColor", new zo0("backgroundColor", kdVar5, ru7Var2));
        ru7 ru7Var3 = new ru7(7);
        Map map6 = od.a;
        kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(ReadableArray.class), Boolean.TRUE));
        if (kdVar6 == null) {
            try {
                z46Var3 = new lh7(q40.H(kz4.a(ReadableArray.class, true, null)), xp.P);
            } catch (Throwable th6) {
                z46Var3 = new z46(th6);
            }
            if (z46Var3 instanceof z46) {
                z46Var3 = null;
            }
            lh7 lh7VarG6 = (lh7) z46Var3;
            if (lh7VarG6 == null) {
                lh7VarG6 = x78.G(iz5.b(ReadableArray.class));
            }
            kdVar6 = new kd(lh7VarG6, null);
        }
        linkedHashMap.put("boxShadow", new zo0("boxShadow", kdVar6, ru7Var3));
    }

    public static final aw4 c(bq6 bq6Var, mi0 mi0Var, int i) {
        if (mi0Var == null || au1.f(mi0Var)) {
            return null;
        }
        int size = mi0Var.p0().size() + i;
        if (mi0Var.B()) {
            List listSubList = bq6Var.z().subList(i, size);
            f51 f51VarH = mi0Var.h();
            return new aw4(mi0Var, listSubList, c(bq6Var, f51VarH instanceof mi0 ? (mi0) f51VarH : null, size));
        }
        if (size != bq6Var.z().size()) {
            ye1.n(mi0Var);
        }
        return new aw4(mi0Var, bq6Var.z().subList(i, bq6Var.z().size()), (aw4) null);
    }

    public static int d(int i, int i2) {
        long j = ((long) i) + ((long) i2);
        int i3 = (int) j;
        if (j == ((long) i3)) {
            return i3;
        }
        throw new ArithmeticException(dr0.f(i, "overflow: checkedAdd(", i2, ", ", ")"));
    }

    public static final List g(mi0 mi0Var) {
        List parameters;
        Object next;
        eh7 eh7VarO;
        List listP0 = mi0Var.p0();
        listP0.getClass();
        if (!mi0Var.B() && !(mi0Var.h() instanceof db0)) {
            return listP0;
        }
        int i = af1.a;
        qc qcVar = qc.R;
        List listW = ij6.W(new b82(new a92(new pn1(ij6.P(ij6.T(mi0Var, qcVar), 1), st6.D), true, st6.E), st6.F, nj6.x));
        Iterator it = ij6.P(ij6.T(mi0Var, qcVar), 1).iterator();
        do {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof if4));
        if4 if4Var = (if4) next;
        if (if4Var != null && (eh7VarO = if4Var.o()) != null) {
            parameters = eh7VarO.getParameters();
        }
        if (parameters == null) {
            parameters = dr1.x;
        }
        if (listW.isEmpty() && parameters.isEmpty()) {
            List listP1 = mi0Var.p0();
            listP1.getClass();
            return listP1;
        }
        ArrayList<ai7> arrayListN0 = gl0.N0(listW, parameters);
        ArrayList arrayList = new ArrayList(il0.j0(arrayListN0, 10));
        for (ai7 ai7Var : arrayListN0) {
            ai7Var.getClass();
            arrayList.add(new ld0(ai7Var, mi0Var, listP0.size()));
        }
        return gl0.N0(listP0, arrayList);
    }

    public static int h(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (i63.a[roundingMode.ordinal()]) {
            case 1:
                hl0.m(i4 == 0);
                return i3;
            case 2:
                return i3;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                if (i5 >= 0) {
                    return i3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i5 <= 0) {
                    return i3;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i3;
                }
                if (iAbs2 <= 0) {
                    return i3;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i3 + i5;
    }

    public static final WritableMap i(dp1 dp1Var) {
        dp1Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("top", ak4.A(dp1Var.a));
        writableMapCreateMap.putDouble("right", ak4.A(dp1Var.b));
        writableMapCreateMap.putDouble("bottom", ak4.A(dp1Var.c));
        writableMapCreateMap.putDouble("left", ak4.A(dp1Var.d));
        return writableMapCreateMap;
    }

    public static void j(int i, y05 y05Var) {
        y05Var.K(7);
        byte[] bArr = y05Var.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & JfifUtil.MARKER_FIRST_BYTE);
        bArr[5] = (byte) ((i >> 8) & JfifUtil.MARKER_FIRST_BYTE);
        bArr[6] = (byte) (i & JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae */
    /* JADX WARN: Code duplicated, block: B:34:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final Uri k(Context context, File file) throws Throwable {
        File externalCacheDir;
        Throwable th;
        Exception e2;
        Exception e3;
        String str;
        File file2;
        String strT = dr0.t(context.getPackageName(), ".cropper.fileprovider");
        try {
            Log.i("AIC", "Try get URI for scope storage - content://");
            Uri uriD = b52.d(context, file, strT);
            uriD.getClass();
            return uriD;
        } catch (Exception e4) {
            try {
                Log.e("AIC", String.valueOf(e4.getMessage()));
                Log.w("AIC", "ANR Risk -- Copying the file the location cache to avoid 'external-files-path' bug for N+ devices");
                File file3 = new File(context.getCacheDir(), "CROP_LIB_CACHE");
                ?? name = file.getName();
                File file4 = new File(file3, (String) name);
                ?? r3 = 0;
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        name = new FileInputStream(file);
                        try {
                            fileOutputStream = new FileOutputStream(file4);
                            try {
                                a51.d(name, fileOutputStream, 8192);
                                Log.i("AIC", "Completed Android N+ file copy. Attempting to return the cached file");
                                Uri uriD2 = b52.d(context, file4, strT);
                                uriD2.getClass();
                                name.close();
                                fileOutputStream.close();
                                return uriD2;
                            } catch (Exception e5) {
                                e3 = e5;
                                Log.e("AIC", String.valueOf(e3.getMessage()));
                                Log.i("AIC", "Trying to provide URI manually");
                                str = "content://" + strT + "/files/my_images/";
                                if (Build.VERSION.SDK_INT >= 26) {
                                    Files.createDirectories(Paths.get(str, new String[0]), new FileAttribute[0]);
                                } else {
                                    file2 = new File(str);
                                    if (!file2.exists()) {
                                        file2.mkdirs();
                                    }
                                }
                                Uri uri = Uri.parse(str + file.getName());
                                uri.getClass();
                                if (name != 0) {
                                    name.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                return uri;
                            }
                        } catch (Exception e6) {
                            e2 = e6;
                            name = name;
                            e3 = e2;
                            Log.e("AIC", String.valueOf(e3.getMessage()));
                            Log.i("AIC", "Trying to provide URI manually");
                            str = "content://" + strT + "/files/my_images/";
                            if (Build.VERSION.SDK_INT >= 26) {
                                Files.createDirectories(Paths.get(str, new String[0]), new FileAttribute[0]);
                            } else {
                                file2 = new File(str);
                                if (!file2.exists()) {
                                    file2.mkdirs();
                                }
                            }
                            Uri uri2 = Uri.parse(str + file.getName());
                            uri2.getClass();
                            if (name != 0) {
                                name.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return uri2;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = null;
                            r3 = name;
                            if (r3 != 0) {
                                r3.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e7) {
                    e2 = e7;
                    name = 0;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                    if (r3 != 0) {
                        r3.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e8) {
                Log.e("AIC", String.valueOf(e8.getMessage()));
                if (Build.VERSION.SDK_INT < 29 && (externalCacheDir = context.getExternalCacheDir()) != null) {
                    try {
                        Log.i("AIC", "Use External storage, do not work for OS 29 and above");
                        Uri uriFromFile = Uri.fromFile(new File(externalCacheDir.getPath(), file.getAbsolutePath()));
                        uriFromFile.getClass();
                        return uriFromFile;
                    } catch (Exception e9) {
                        Log.e("AIC", String.valueOf(e9.getMessage()));
                        Log.i("AIC", "Try get URI using file://");
                        Uri uriFromFile2 = Uri.fromFile(file);
                        uriFromFile2.getClass();
                        return uriFromFile2;
                    }
                }
                Log.i("AIC", "Try get URI using file://");
                Uri uriFromFile3 = Uri.fromFile(file);
                uriFromFile3.getClass();
                return uriFromFile3;
            }
        }
    }

    public static void n(Context context) {
        boolean z;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (ve2.m(context).getBoolean("proxy_notification_initialized", false)) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) {
                z = true;
            } else {
                z = applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (Build.VERSION.SDK_INT >= 29) {
            new xg5(context, z, new t77()).run();
        } else {
            q23.r(null);
        }
    }

    public static boolean o(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (Binder.getCallingUid() != context.getApplicationInfo().uid) {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
                return false;
            }
            if ("com.google.android.gms".equals(hh4.i((NotificationManager) context.getSystemService(NotificationManager.class)))) {
                if (!Log.isLoggable("FirebaseMessaging", 3)) {
                    return true;
                }
                Log.d("FirebaseMessaging", "GMS core is set for proxying");
                return true;
            }
        } else if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
        }
        return false;
    }

    public static final a3 p(Object[] objArr) {
        objArr.getClass();
        return new a3(objArr);
    }

    public static int q(int i) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i <= 0) {
            p70.s(bv0.g("x (", i, ") must be > 0"));
            return 0;
        }
        switch (i63.a[roundingMode.ordinal()]) {
            case 1:
                hl0.m((i > 0) & (((i + (-1)) & i) == 0));
                break;
            case 2:
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final synchronized void r() {
        SoLoader.m("react_newarchdefaults");
        try {
            SoLoader.m("appmodules");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static void s(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static byte[] t(InputStream inputStream) throws IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];
            int i = inputStream.read(bArr, 0, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            while (i > -1) {
                messageDigest.update(bArr, 0, i);
                i = inputStream.read(bArr, 0, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            }
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static j37 u(j37 j37Var) {
        if ((j37Var instanceof l37) || (j37Var instanceof k37)) {
            return j37Var;
        }
        return j37Var instanceof Serializable ? new k37(j37Var) : new l37(j37Var);
    }

    public abstract void A(View view, float f2, float f3);

    public abstract boolean H(View view, int i);

    public abstract int e(View view, int i);

    public abstract int f(View view, int i);

    public int l(View view) {
        return 0;
    }

    public int m() {
        return 0;
    }

    public abstract void y(int i);

    public abstract void z(View view, int i, int i2);

    public void w() {
    }

    public void v(int i, int i2) {
    }

    public void x(View view, int i) {
    }
}
