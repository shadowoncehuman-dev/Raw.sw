package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.truecaller.android.sdk.oAuth.SdkOptionsDataBundle;
import io.sentry.ILogger;
import io.sentry.config.a;
import io.sentry.internal.debugmeta.c;
import io.sentry.l2;
import io.sentry.r5;
import io.sentry.util.e;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sw implements f46, f6, jw5, pz2, g44, j10, n10, fs6 {
    public final /* synthetic */ int x;
    public int y;
    public Object z;

    public sw(int i, byte b) {
        this.x = i;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                this.z = Bitmap.CompressFormat.JPEG;
                this.y = 100;
                break;
            case 15:
                this.y = 255;
                this.z = null;
                break;
            case 16:
                this.z = new Object[256];
                break;
            case 21:
                this.z = new y05(8);
                break;
            default:
                this.z = new String[5];
                this.y = 0;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:34:0x00ad */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public static final Object a(sw swVar, q61 q61Var, bx bxVar) {
        ze3 ze3Var;
        LinkedHashMap linkedHashMap;
        q61 q61Var2;
        byte bI;
        sw swVar2;
        wd7 wd7Var;
        wd7 wd7Var2 = (wd7) swVar.z;
        if (bxVar instanceof ze3) {
            ze3Var = (ze3) bxVar;
            int i = ze3Var.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                ze3Var.E = i - Integer.MIN_VALUE;
            } else {
                ze3Var = new ze3(swVar, bxVar);
            }
        } else {
            ze3Var = new ze3(swVar, bxVar);
        }
        Object obj = ze3Var.C;
        int i2 = ze3Var.E;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = ze3Var.B;
            String str = ze3Var.A;
            linkedHashMap = ze3Var.z;
            swVar2 = ze3Var.y;
            q61Var2 = ze3Var.x;
            tn2.C(obj);
            linkedHashMap.put(str, (md3) obj);
            bI = ((wd7) swVar2.z).i();
            if (bI == 4) {
                i3 = i4;
                swVar = swVar2;
            } else if (bI != 7) {
                wd7.q((wd7) swVar2.z, "Expected end of the object or comma", 0, 6);
                throw null;
            }
            wd7Var = (wd7) swVar2.z;
            if (bI == 6) {
                wd7Var.j((byte) 7);
            } else if (bI == 4) {
                pb6.D(wd7Var, "object");
                throw null;
            }
            return new ge3(linkedHashMap);
        }
        tn2.C(obj);
        byte bJ = wd7Var2.j((byte) 6);
        if (wd7Var2.v() == 4) {
            wd7.q(wd7Var2, "Unexpected leading comma", 0, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        q61Var2 = q61Var;
        bI = bJ;
        wd7 wd7Var3 = (wd7) swVar.z;
        if (!wd7Var3.f()) {
            swVar2 = swVar;
            wd7Var = (wd7) swVar2.z;
            if (bI == 6) {
                wd7Var.j((byte) 7);
            } else if (bI == 4) {
                pb6.D(wd7Var, "object");
                throw null;
            }
            return new ge3(linkedHashMap);
        }
        String strN = wd7Var3.n();
        wd7Var3.j((byte) 5);
        Unit unit = Unit.INSTANCE;
        ze3Var.x = q61Var2;
        ze3Var.y = swVar;
        ze3Var.z = linkedHashMap;
        ze3Var.A = strN;
        ze3Var.B = i3;
        ze3Var.E = 1;
        q61Var2.getClass();
        q61Var2.z = ze3Var;
        q61Var2.y = unit;
        return ov0.x;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object A(Uri uri, tt0 tt0Var) {
        vo0 vo0Var;
        if (tt0Var instanceof vo0) {
            vo0Var = (vo0) tt0Var;
            int i = vo0Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                vo0Var.z = i - Integer.MIN_VALUE;
            } else {
                vo0Var = new vo0(this, tt0Var);
            }
        } else {
            vo0Var = new vo0(this, tt0Var);
        }
        Object objA = vo0Var.x;
        int i2 = vo0Var.z;
        if (i2 == 0) {
            tn2.C(objA);
            kh khVar = new kh(this, 4, uri);
            vo0Var.z = 1;
            objA = ve2.A(khVar, vo0Var);
            ov0 ov0Var = ov0.x;
            if (objA == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objA);
        }
        objA.getClass();
        return objA;
    }

    public long B(q81 q81Var) {
        y05 y05Var = (y05) this.z;
        int i = 0;
        q81Var.h(y05Var.a, 0, 1, false);
        int i2 = y05Var.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        q81Var.h(y05Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (y05Var.a[i] & 255) + (i5 << 8);
        }
        this.y = i4 + 1 + this.y;
        return i5;
    }

    public me3 C(boolean z) {
        wd7 wd7Var = (wd7) this.z;
        String strO = !z ? wd7Var.o() : wd7Var.n();
        return (z || !t73.d(strO, "null")) ? new zd3(strO, z, null) : ce3.INSTANCE;
    }

    public synchronized boolean D(String str) {
        for (String str2 : (String[]) this.z) {
            if (str.equals(str2)) {
                return false;
            }
        }
        StringBuilder sb = new StringBuilder("Recording new base apk path: ");
        sb.append(str);
        sb.append("\n");
        H(sb);
        Log.w("SoLoader", sb.toString());
        String[] strArr = (String[]) this.z;
        int i = this.y;
        strArr[i % strArr.length] = str;
        this.y = i + 1;
        return true;
    }

    public void E() {
        cf0 cf0Var = cf0.c;
        char[] cArr = (char[]) this.z;
        cf0Var.getClass();
        cArr.getClass();
        synchronized (cf0Var) {
            int i = cf0Var.b;
            if (cArr.length + i < rk.a) {
                cf0Var.b = i + cArr.length;
                cf0Var.a.addLast(cArr);
            }
        }
    }

    public void F(sk skVar) {
        int i = this.y;
        Object[] objArr = (Object[]) this.z;
        if (i < objArr.length) {
            objArr[i] = skVar;
            this.y = i + 1;
        }
    }

    public void G(wm wmVar) {
        wm wmVar2;
        int i = wmVar.f;
        if (i == -1) {
            p70.s("Failed requirement.");
            return;
        }
        int i2 = this.y;
        wm wmVar3 = ((wm[]) this.z)[i2];
        wmVar3.getClass();
        wmVar.f = -1;
        ((wm[]) this.z)[i2] = null;
        this.y = i2 - 1;
        if (wmVar == wmVar3) {
            return;
        }
        int iH = t73.h(0L, ((nb7) wmVar3).c - ((nb7) wmVar).c);
        if (iH == 0) {
            ((wm[]) this.z)[i] = wmVar3;
            wmVar3.f = i;
            return;
        }
        if (iH >= 0) {
            v(i, wmVar3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.y;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                wmVar2 = ((wm[]) this.z)[i3];
                wmVar2.getClass();
            } else {
                wmVar2 = ((wm[]) this.z)[i3];
                wmVar2.getClass();
                wm wmVar4 = ((wm[]) this.z)[i4];
                wmVar4.getClass();
                if (t73.h(0L, ((nb7) wmVar4).c - ((nb7) wmVar2).c) >= 0) {
                    wmVar2 = wmVar4;
                }
            }
            if (t73.h(0L, ((nb7) wmVar2).c - ((nb7) wmVar3).c) <= 0) {
                break;
            }
            int i6 = wmVar2.f;
            wmVar2.f = i;
            ((wm[]) this.z)[i] = wmVar2;
            i = i6;
        }
        ((wm[]) this.z)[i] = wmVar3;
        wmVar3.f = i;
    }

    public synchronized void H(StringBuilder sb) {
        try {
            sb.append("Previously recorded ");
            sb.append(this.y);
            sb.append(" base apk paths.");
            if (this.y > 0) {
                sb.append(" Most recent ones:");
            }
            int i = 0;
            while (true) {
                String[] strArr = (String[]) this.z;
                if (i < strArr.length) {
                    int i2 = (this.y - i) - 1;
                    if (i2 >= 0) {
                        String str = strArr[i2 % strArr.length];
                        sb.append("\n");
                        sb.append(str);
                        sb.append(" (");
                        sb.append(new File(str).exists() ? "exists" : "does not exist");
                        sb.append(")");
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    public Object I(ILogger iLogger, Object obj) {
        Object objM;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return obj.toString();
        }
        if ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String)) {
            return obj;
        }
        if (obj instanceof Locale) {
            return obj.toString();
        }
        if (obj instanceof AtomicIntegerArray) {
            return e.a((AtomicIntegerArray) obj);
        }
        if (obj instanceof AtomicBoolean) {
            return Boolean.valueOf(((AtomicBoolean) obj).get());
        }
        if (obj instanceof URI) {
            return obj.toString();
        }
        if (obj instanceof InetAddress) {
            return obj.toString();
        }
        if (obj instanceof UUID) {
            return obj.toString();
        }
        if (obj instanceof Currency) {
            return obj.toString();
        }
        if (obj instanceof Calendar) {
            return e.c((Calendar) obj);
        }
        if (obj.getClass().isEnum()) {
            return obj.toString();
        }
        if (((HashSet) this.z) == null) {
            this.z = new HashSet();
        }
        HashSet hashSet = (HashSet) this.z;
        if (hashSet.contains(obj)) {
            iLogger.t(r5.INFO, "Cyclic reference detected. Calling toString() on object.", new Object[0]);
            return obj.toString();
        }
        hashSet.add(obj);
        try {
            if (hashSet.size() > this.y) {
                hashSet.remove(obj);
                iLogger.t(r5.INFO, "Max depth exceeded. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            try {
                if (obj.getClass().isArray()) {
                    objM = new ArrayList();
                    for (Object obj2 : (Object[]) obj) {
                        objM.add(I(iLogger, obj2));
                    }
                } else if (obj instanceof Collection) {
                    objM = new ArrayList();
                    Iterator it = ((Collection) obj).iterator();
                    while (it.hasNext()) {
                        objM.add(I(iLogger, it.next()));
                    }
                } else if (obj instanceof Map) {
                    objM = w(iLogger, (Map) obj);
                } else {
                    objM = M(iLogger, obj);
                    if (objM.isEmpty()) {
                        objM = obj.toString();
                    }
                }
                return objM;
            } catch (Exception e) {
                iLogger.m(r5.INFO, "Not serializing object due to throwing sub-path.", e);
                return null;
            }
        } finally {
            hashSet.remove(obj);
        }
    }

    public void J(c cVar, ILogger iLogger, Object obj) throws IOException {
        if (obj == null) {
            cVar.D();
            return;
        }
        if (obj instanceof Character) {
            cVar.d(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            cVar.d((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            cVar.i(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Number) {
            cVar.q((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            try {
                cVar.d(a.v(((Date) obj).getTime()));
                return;
            } catch (Exception e) {
                iLogger.m(r5.ERROR, "Error when serializing Date", e);
                cVar.D();
                return;
            }
        }
        if (obj instanceof TimeZone) {
            try {
                cVar.d(((TimeZone) obj).getID());
                return;
            } catch (Exception e2) {
                iLogger.m(r5.ERROR, "Error when serializing TimeZone", e2);
                cVar.D();
                return;
            }
        }
        if (obj instanceof l2) {
            ((l2) obj).serialize(cVar, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            K(cVar, iLogger, (Collection) obj);
            return;
        }
        int i = 0;
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            ArrayList arrayList = new ArrayList(zArr.length);
            int length = zArr.length;
            while (i < length) {
                arrayList.add(Boolean.valueOf(zArr[i]));
                i++;
            }
            K(cVar, iLogger, arrayList);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            ArrayList arrayList2 = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i < length2) {
                arrayList2.add(Byte.valueOf(bArr[i]));
                i++;
            }
            K(cVar, iLogger, arrayList2);
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            ArrayList arrayList3 = new ArrayList(sArr.length);
            int length3 = sArr.length;
            while (i < length3) {
                arrayList3.add(Short.valueOf(sArr[i]));
                i++;
            }
            K(cVar, iLogger, arrayList3);
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            ArrayList arrayList4 = new ArrayList(cArr.length);
            int length4 = cArr.length;
            while (i < length4) {
                arrayList4.add(Character.valueOf(cArr[i]));
                i++;
            }
            K(cVar, iLogger, arrayList4);
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            ArrayList arrayList5 = new ArrayList(iArr.length);
            int length5 = iArr.length;
            while (i < length5) {
                arrayList5.add(Integer.valueOf(iArr[i]));
                i++;
            }
            K(cVar, iLogger, arrayList5);
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            ArrayList arrayList6 = new ArrayList(jArr.length);
            int length6 = jArr.length;
            while (i < length6) {
                arrayList6.add(Long.valueOf(jArr[i]));
                i++;
            }
            K(cVar, iLogger, arrayList6);
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            ArrayList arrayList7 = new ArrayList(fArr.length);
            int length7 = fArr.length;
            while (i < length7) {
                arrayList7.add(Float.valueOf(fArr[i]));
                i++;
            }
            K(cVar, iLogger, arrayList7);
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            ArrayList arrayList8 = new ArrayList(dArr.length);
            int length8 = dArr.length;
            while (i < length8) {
                arrayList8.add(Double.valueOf(dArr[i]));
                i++;
            }
            K(cVar, iLogger, arrayList8);
            return;
        }
        if (obj.getClass().isArray()) {
            K(cVar, iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            L(cVar, iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            cVar.d(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            K(cVar, iLogger, e.a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            cVar.i(((AtomicBoolean) obj).get());
            return;
        }
        if (obj instanceof URI) {
            cVar.d(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            cVar.d(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            cVar.d(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            cVar.d(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            L(cVar, iLogger, e.c((Calendar) obj));
            return;
        }
        if (obj.getClass().isEnum()) {
            cVar.d(obj.toString());
            return;
        }
        try {
            if (((sw) this.z) == null) {
                this.z = new sw(this.y, 24);
            }
            J(cVar, iLogger, ((sw) this.z).I(iLogger, obj));
        } catch (Exception e3) {
            iLogger.m(r5.ERROR, "Failed serializing unknown object.", e3);
            cVar.d("[OBJECT]");
        }
    }

    public void K(c cVar, ILogger iLogger, Collection collection) throws IOException {
        io.sentry.vendor.gson.stream.c cVar2 = (io.sentry.vendor.gson.stream.c) cVar.y;
        cVar2.G();
        cVar2.e();
        int i = cVar2.z;
        int[] iArr = cVar2.y;
        if (i == iArr.length) {
            cVar2.y = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = cVar2.y;
        int i2 = cVar2.z;
        cVar2.z = i2 + 1;
        iArr2[i2] = 1;
        cVar2.x.write(91);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            J(cVar, iLogger, it.next());
        }
        cVar2.i(1, 2, ']');
    }

    public void L(c cVar, ILogger iLogger, Map map) throws IOException {
        cVar.l();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                cVar.y((String) obj);
                J(cVar, iLogger, map.get(obj));
            }
        }
        cVar.j();
    }

    public HashMap M(ILogger iLogger, Object obj) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        HashMap map = new HashMap();
        for (Field field : declaredFields) {
            if (!Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                String name = field.getName();
                try {
                    field.setAccessible(true);
                    map.put(name, I(iLogger, field.get(obj)));
                    field.setAccessible(false);
                } catch (Exception unused) {
                    iLogger.t(r5.INFO, dr0.j("Cannot access field ", name, "."), new Object[0]);
                }
            }
        }
        return map;
    }

    public void N(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        r(this.y, length);
        str.getChars(0, str.length(), (char[]) this.z, this.y);
        this.y += length;
    }

    public et3 b(Uri uri) {
        return vv.J(((n10) this.z).b(uri), new k84(11, this));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b8, code lost:
    
        if (ve2.A(new defpackage.q13(r2, r5, r12, r8), r6) == r10) goto L34;
     */
    @Override // defpackage.pz2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(android.net.Uri r14, java.io.File r15, android.content.ContentResolver r16, tt0 r17) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw.c(android.net.Uri, java.io.File, android.content.ContentResolver, tt0):java.lang.Object");
    }

    public synchronized void clear() {
        q();
    }

    public void d(long j) {
        int i = this.y;
        long[] jArr = (long[]) this.z;
        if (i == jArr.length) {
            this.z = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = (long[]) this.z;
        int i2 = this.y;
        this.y = i2 + 1;
        jArr2[i2] = j;
    }

    public synchronized boolean e(int i) {
        return i == this.y && s71.Z((s71) this.z);
    }

    public boolean f(View view) {
        ((BottomSheetBehavior) this.z).S(this.y);
        return true;
    }

    public void g(int i, s71 s71Var) {
        s71Var.getClass();
    }

    public synchronized void h(int i, s71 s71Var) {
        try {
            s71Var.getClass();
            if (((s71) this.z) != null) {
                Object objJ = s71Var.J();
                s71 s71Var2 = (s71) this.z;
                if (objJ.equals(s71Var2 != null ? (Bitmap) s71Var2.J() : null)) {
                    return;
                }
            }
            s71.w((s71) this.z);
            this.z = s71Var.p();
            this.y = i;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized s71 i() {
        return s71.q((s71) this.z);
    }

    public boolean j(UnsatisfiedLinkError unsatisfiedLinkError, ks6[] ks6VarArr) {
        int i;
        jw5[] jw5VarArr;
        do {
            i = this.y;
            jw5VarArr = (jw5[]) this.z;
            if (i >= 8) {
                return false;
            }
            this.y = i + 1;
        } while (!jw5VarArr[i].j(unsatisfiedLinkError, ks6VarArr));
        return true;
    }

    public et3 k(d64 d64Var) {
        et3 et3VarK = ((n10) this.z).k(d64Var);
        if (et3VarK == null) {
            return null;
        }
        return vv.J(et3VarK, new k84(11, this));
    }

    public h44 l(sa6 sa6Var) {
        int i;
        Context context;
        int i2 = this.y;
        if (i2 != 1 && (i2 != 0 || ((i = Build.VERSION.SDK_INT) < 31 && ((context = (Context) this.z) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))))) {
            return new bj4(8).l(sa6Var);
        }
        int i3 = je4.i(((ue2) sa6Var.A).n);
        q40.u("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(sq7.F(i3)));
        dk8 dk8Var = new dk8(new an(i3, 0), new an(i3, 1));
        dk8Var.y = true;
        return dk8Var.b(sa6Var);
    }

    public synchronized s71 m() {
        s71 s71VarQ;
        try {
            s71VarQ = s71.q((s71) this.z);
            q();
        } catch (Throwable th) {
            q();
            throw th;
        }
        return s71VarQ;
    }

    public synchronized s71 n(int i) {
        return this.y == i ? s71.q((s71) this.z) : null;
    }

    public et3 o(byte[] bArr) {
        return vv.J(((n10) this.z).o(bArr), new k84(11, this));
    }

    public void p(long[] jArr) {
        int length = this.y + jArr.length;
        long[] jArr2 = (long[]) this.z;
        if (length > jArr2.length) {
            this.z = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, (long[]) this.z, this.y, jArr.length);
        this.y = length;
    }

    public synchronized void q() {
        s71.w((s71) this.z);
        this.z = null;
        this.y = -1;
    }

    public void r(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.z;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.z = Arrays.copyOf(cArr, i3);
        }
    }

    public long s(int i) {
        if (i >= 0 && i < this.y) {
            return ((long[]) this.z)[i];
        }
        du3.c(this.y, d37.l("Invalid index ", i, ", size is "));
        return 0L;
    }

    public boolean t() {
        return this.y < ((ArrayList) this.z).size();
    }

    public String toString() {
        switch (this.x) {
            case 7:
                return String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.y)}, 1));
            case 9:
                return new String((char[]) this.z, 0, this.y);
            case 22:
                a33 a33Var = (a33) this.z;
                ArrayList arrayList = new ArrayList(a33Var.y);
                for (int i = 0; i < a33Var.y; i++) {
                    arrayList.add(sq7.a0(a33Var.a(i)));
                }
                return "UnsupportedBrands{major=" + sq7.a0(this.y) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    public boolean u() {
        return ((jn1) this.z) != null;
    }

    public void v(int i, wm wmVar) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            wm wmVar2 = ((wm[]) this.z)[i2];
            wmVar2.getClass();
            if (t73.h(0L, ((nb7) wmVar).c - ((nb7) wmVar2).c) <= 0) {
                break;
            }
            wmVar2.f = i;
            ((wm[]) this.z)[i] = wmVar2;
            i = i2;
        }
        ((wm[]) this.z)[i] = wmVar;
        wmVar.f = i;
    }

    public HashMap w(ILogger iLogger, Map map) {
        HashMap map2 = new HashMap();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                map2.put(obj.toString(), I(iLogger, obj2));
            } else {
                map2.put(obj.toString(), null);
            }
        }
        return map2;
    }

    public md3 x() {
        md3 ge3Var;
        Object obj;
        wd7 wd7Var = (wd7) this.z;
        byte bV = wd7Var.v();
        if (bV == 1) {
            return C(true);
        }
        if (bV == 0) {
            return C(false);
        }
        if (bV != 6) {
            if (bV == 8) {
                return y();
            }
            wd7.q(wd7Var, "Cannot read Json element because of unexpected ".concat(pb6.U(bV)), 0, 6);
            throw null;
        }
        int i = this.y + 1;
        this.y = i;
        if (i == 200) {
            ye3 ye3Var = new ye3(this, null);
            Unit unit = Unit.INSTANCE;
            q61 q61Var = new q61();
            q61Var.x = ye3Var;
            q61Var.y = unit;
            q61Var.z = q61Var;
            ov0 ov0Var = e74.a;
            q61Var.A = ov0Var;
            while (true) {
                obj = q61Var.A;
                rt0 rt0Var = q61Var.z;
                if (rt0Var == null) {
                    break;
                }
                if (t73.d(ov0Var, obj)) {
                    try {
                        ye3 ye3Var2 = q61Var.x;
                        Unit unit2 = q61Var.y;
                        yh7.h(3, ye3Var2);
                        Object objG = ye3Var2.g(q61Var, unit2, rt0Var);
                        if (objG != ov0.x) {
                            rt0Var.resumeWith(objG);
                        }
                    } catch (Throwable th) {
                        rt0Var.resumeWith(new z46(th));
                    }
                } else {
                    q61Var.A = ov0Var;
                    rt0Var.resumeWith(obj);
                }
            }
            tn2.C(obj);
            ge3Var = (md3) obj;
        } else {
            byte bJ = wd7Var.j((byte) 6);
            if (wd7Var.v() == 4) {
                wd7.q(wd7Var, "Unexpected leading comma", 0, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (wd7Var.f()) {
                String strN = wd7Var.n();
                wd7Var.j((byte) 5);
                linkedHashMap.put(strN, x());
                bJ = wd7Var.i();
                if (bJ != 4) {
                    if (bJ == 7) {
                        break;
                    }
                    wd7.q(wd7Var, "Expected end of the object or comma", 0, 6);
                    throw null;
                }
            }
            if (bJ == 6) {
                wd7Var.j((byte) 7);
            } else if (bJ == 4) {
                pb6.D(wd7Var, "object");
                throw null;
            }
            ge3Var = new ge3(linkedHashMap);
        }
        this.y--;
        return ge3Var;
    }

    public vc3 y() {
        wd7 wd7Var = (wd7) this.z;
        byte bI = wd7Var.i();
        if (wd7Var.v() == 4) {
            wd7.q(wd7Var, "Unexpected leading comma", 0, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (wd7Var.f()) {
            arrayList.add(x());
            bI = wd7Var.i();
            if (bI != 4) {
                boolean z = bI == 9;
                int i = wd7Var.y;
                if (!z) {
                    wd7.q(wd7Var, "Expected end of the array or comma", i, 4);
                    throw null;
                }
            }
        }
        if (bI == 8) {
            wd7Var.j((byte) 9);
        } else if (bI == 4) {
            pb6.D(wd7Var, "array");
            throw null;
        }
        return new vc3(arrayList);
    }

    public p36 z(p36 p36Var, hy4 hy4Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) p36Var.get()).compress((Bitmap.CompressFormat) this.z, this.y, byteArrayOutputStream);
        p36Var.recycle();
        return new ob(byteArrayOutputStream.toByteArray());
    }

    public /* synthetic */ sw(int i, int i2) {
        this.x = i2;
        this.y = i;
    }

    public /* synthetic */ sw(int i, int i2, Object obj) {
        this.x = i2;
        this.z = obj;
        this.y = i;
    }

    public /* synthetic */ sw(int i, Object obj) {
        this.x = i;
        this.z = obj;
        this.y = 0;
    }

    public sw(bd3 bd3Var, wd7 wd7Var) {
        this.x = 10;
        this.z = wd7Var;
    }

    public sw(int i, sz2 sz2Var) {
        this.x = 7;
        sz2Var.getClass();
        this.y = i;
        this.z = sz2Var;
    }

    public sw(n13 n13Var, double d) {
        this.x = 5;
        this.z = n13Var;
        this.y = (int) (d * 100.0d);
    }

    public /* synthetic */ sw(char c, int i) {
        this.x = i;
    }

    public sw(int i) {
        this.x = 13;
        this.z = new long[i];
    }

    public sw(int i, int[] iArr) {
        a33 a33Var;
        this.x = 22;
        this.y = i;
        if (iArr != null) {
            a33 a33Var2 = a33.z;
            a33Var = iArr.length == 0 ? a33.z : new a33(Arrays.copyOf(iArr, iArr.length));
        } else {
            a33Var = a33.z;
        }
        this.z = a33Var;
    }

    public sw(int i, SdkOptionsDataBundle sdkOptionsDataBundle) {
        this.x = 19;
        this.y = i;
        this.z = sdkOptionsDataBundle;
    }

    public sw(ArrayList arrayList) {
        this.x = 18;
        this.z = arrayList;
    }

    public sw(boolean z, boolean z2, boolean z3) {
        this.x = 14;
        this.y = (z || z2 || z3) ? 1 : 0;
    }
}
