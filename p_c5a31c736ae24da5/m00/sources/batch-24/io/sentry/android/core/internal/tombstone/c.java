package io.sentry.android.core.internal.tombstone;

import defpackage.bc7;
import defpackage.fw;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.d;
import io.sentry.h5;
import io.sentry.i2;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.a0;
import io.sentry.protocol.b0;
import io.sentry.protocol.c0;
import io.sentry.protocol.e0;
import io.sentry.protocol.f;
import io.sentry.protocol.o;
import io.sentry.protocol.p;
import io.sentry.protocol.v;
import io.sentry.r5;
import io.sentry.v4;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements Closeable {
    public final String A;
    public final HashMap B;
    public final InputStream x;
    public final List y;
    public final List z;

    public c(InputStream inputStream, List list, List list2, String str) {
        HashMap map = new HashMap();
        this.B = map;
        this.x = inputStream;
        this.y = list;
        this.z = list2;
        this.A = str;
        map.put("SIGILL", "IllegalInstruction");
        map.put("SIGTRAP", "Trap");
        map.put("SIGABRT", "Abort");
        map.put("SIGBUS", "BusError");
        map.put("SIGFPE", "FloatingPointException");
        map.put("SIGSEGV", "Segfault");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        InputStream inputStream = this.x;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final h5 e() throws IOException {
        c cVar;
        DebugImage debugImageA;
        Map map;
        int i;
        DebugImage debugImageA2;
        gs7 gs7Var;
        HashMap map2;
        gs7 gs7Var2;
        gs7 gs7Var3;
        gs7 gs7Var4;
        gs7 gs7Var5;
        HashMap map3;
        HashMap map4;
        gs7 gs7Var6;
        InputStream inputStream = this.x;
        if (inputStream == null) {
            c82.l("No InputStream provided; use parse(Tombstone) instead.");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
        gs7 gs7Var7 = new gs7(byteArrayOutputStream.toByteArray());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        String str = "";
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        String strF = "";
        z40 z40Var = null;
        while (true) {
            int iG = gs7Var7.g();
            if (iG == 0) {
                String str2 = str;
                int i6 = i5;
                List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                Collections.unmodifiableList(arrayList2);
                Collections.unmodifiableList(arrayList3);
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map5);
                Collections.unmodifiableMap(map6);
                List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
                Collections.unmodifiableList(arrayList5);
                Collections.unmodifiableList(arrayList6);
                h5 h5Var = new h5();
                h5Var.R = r5.FATAL;
                ((v4) h5Var).E = "native";
                p pVar = new p();
                StringBuilder sb = new StringBuilder();
                Iterator it = listUnmodifiableList.iterator();
                if (it.hasNext()) {
                    while (true) {
                        sb.append((CharSequence) it.next());
                        if (it.hasNext()) {
                            sb.append((CharSequence) " ");
                        }
                    }
                }
                String string = sb.toString();
                if (z40Var != null) {
                    Locale locale = Locale.ROOT;
                    String strConcat = !strF.isEmpty() ? strF.concat(": ") : str2;
                    pVar.x = strConcat + "Fatal signal " + ((String) z40Var.c) + " (" + z40Var.a + "), " + ((String) z40Var.d) + " (" + z40Var.b + "), pid = " + i4 + " (" + string + ")";
                } else {
                    Locale locale2 = Locale.ROOT;
                    pVar.x = "Fatal exit pid = " + i4 + " (" + string + ")";
                }
                h5Var.N = pVar;
                ArrayList arrayList7 = new ArrayList();
                Iterator it2 = listUnmodifiableList2.iterator();
                b bVar = null;
                while (it2.hasNext()) {
                    sa4 sa4Var = (sa4) it2.next();
                    boolean z = sa4Var.d;
                    long j = sa4Var.b;
                    long j2 = sa4Var.a;
                    Map map7 = mapUnmodifiableMap;
                    Iterator it3 = it2;
                    long j3 = sa4Var.c;
                    String str3 = sa4Var.f;
                    String str4 = sa4Var.e;
                    if (z && !str4.isEmpty()) {
                        map = map7;
                        if (!str4.startsWith("/dev/")) {
                            if (str3.isEmpty()) {
                                if (bVar != null) {
                                    int i7 = i4;
                                    long j4 = i3;
                                    i3 = i3;
                                    if (bVar.a.equals(str4)) {
                                        i = i7;
                                        long j5 = bVar.f;
                                        if (j2 >= j5) {
                                            long j6 = bVar.g;
                                            if (j3 >= j6) {
                                                long j7 = (j2 - j5) - (j3 - (j6 + (j5 - bVar.e)));
                                                if (j4 <= 0) {
                                                    j4 = 4096;
                                                }
                                                long jMax = Math.max(j4, 16384L);
                                                if (j7 >= (-jMax) && j7 <= jMax) {
                                                    bVar.d = Math.max(bVar.d, j);
                                                    bVar.e = j2;
                                                    bVar.f = j;
                                                    bVar.g = j3;
                                                }
                                            }
                                        }
                                    } else {
                                        i = i7;
                                    }
                                }
                            } else if (bVar != null && bVar.a.equals(str4) && bVar.b.equals(str3)) {
                                bVar.d = Math.max(bVar.d, j);
                                bVar.e = j2;
                                bVar.f = j;
                                bVar.g = j3;
                            } else {
                                if (bVar != null && (debugImageA2 = bVar.a()) != null) {
                                    arrayList7.add(debugImageA2);
                                }
                                bVar = new b();
                                bVar.a = str4;
                                bVar.b = str3;
                                bVar.c = j2;
                                bVar.d = j;
                                bVar.e = j2;
                                bVar.f = j;
                                bVar.g = j3;
                            }
                        }
                        i4 = i;
                        it2 = it3;
                        mapUnmodifiableMap = map;
                        i3 = i3;
                    } else {
                        map = map7;
                    }
                    i = i4;
                    i4 = i;
                    it2 = it3;
                    mapUnmodifiableMap = map;
                    i3 = i3;
                }
                Map map8 = mapUnmodifiableMap;
                int i8 = i4;
                if (bVar != null && (debugImageA = bVar.a()) != null) {
                    arrayList7.add(debugImageA);
                }
                f fVar = new f();
                fVar.b(arrayList7);
                ((v4) h5Var).K = fVar;
                v vVar = new v();
                if (z40Var != null) {
                    String str5 = (String) z40Var.c;
                    vVar.x = str5;
                    cVar = this;
                    vVar.y = (String) cVar.B.get(str5);
                    o oVar = new o();
                    oVar.x = a.TOMBSTONE.getValue();
                    oVar.A = Boolean.FALSE;
                    oVar.D = Boolean.TRUE;
                    HashMap map9 = new HashMap();
                    map9.put("number", Integer.valueOf(z40Var.a));
                    map9.put("name", (String) z40Var.c);
                    map9.put("code", Integer.valueOf(z40Var.b));
                    map9.put("code_name", (String) z40Var.d);
                    oVar.B = new HashMap(map9);
                    vVar.C = oVar;
                } else {
                    cVar = this;
                }
                vVar.A = Long.valueOf(i6);
                ArrayList arrayList8 = new ArrayList(1);
                arrayList8.add(vVar);
                h5Var.h(arrayList8);
                ArrayList arrayListD = h5Var.d();
                Objects.requireNonNull(arrayListD);
                v vVar2 = (v) arrayListD.get(0);
                ArrayList arrayList9 = new ArrayList();
                Iterator it4 = map8.entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry = (Map.Entry) it4.next();
                    bc7 bc7Var = (bc7) entry.getValue();
                    e0 e0Var = new e0();
                    e0Var.x = Long.valueOf(((Integer) entry.getKey()).intValue());
                    e0Var.z = bc7Var.b;
                    ArrayList arrayList10 = new ArrayList();
                    Iterator it5 = bc7Var.f.iterator();
                    while (it5.hasNext()) {
                        fw fwVar = (fw) it5.next();
                        String str6 = fwVar.d;
                        long j8 = fwVar.b;
                        String str7 = fwVar.c;
                        if (!str6.endsWith("libart.so") && (!str6.startsWith("<anonymous") || !str7.isEmpty())) {
                            a0 a0Var = new a0();
                            a0Var.I = str6;
                            a0Var.B = str7;
                            Iterator it6 = it5;
                            a0Var.N = String.format("0x%x", Long.valueOf(j8));
                            if (!fwVar.e.isEmpty()) {
                                long j9 = fwVar.a;
                                if (j8 >= j9) {
                                    a0Var.L = String.format("0x%x", Long.valueOf(j8 - j9));
                                }
                            }
                            Boolean boolB = str7.isEmpty() ? Boolean.FALSE : d.B(str7, cVar.y, cVar.z);
                            String str8 = cVar.A;
                            a0Var.H = Boolean.valueOf((boolB != null && boolB.booleanValue()) || (str8 != null && str6.startsWith(str8)));
                            arrayList10.add(0, a0Var);
                            it5 = it6;
                        }
                    }
                    int i9 = i8;
                    Iterator it7 = it4;
                    c0 c0Var = new c0();
                    c0Var.x = arrayList10;
                    c0Var.A = b0.NONE;
                    HashMap map10 = new HashMap();
                    for (yz5 yz5Var : bc7Var.c) {
                        map10.put(yz5Var.a, String.format("0x%x", Long.valueOf(yz5Var.b)));
                    }
                    c0Var.y = map10;
                    e0Var.F = c0Var;
                    int i10 = bc7Var.a;
                    if (i6 == i10) {
                        e0Var.B = Boolean.TRUE;
                        vVar2.B = c0Var;
                    }
                    i8 = i9;
                    if (i8 == i10) {
                        e0Var.z = "main";
                        e0Var.E = Boolean.TRUE;
                    }
                    arrayList9.add(e0Var);
                    it4 = it7;
                }
                h5Var.P = new i2(arrayList9);
                return h5Var;
            }
            int i11 = iG >>> 3;
            String str9 = str;
            int i12 = iG & 7;
            int i13 = i5;
            switch (i11) {
                case 1:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 0, i12);
                    int i14 = (int) gs7Var.i();
                    int[] iArrA = bv0.A(6);
                    int length = iArrA.length;
                    for (int i15 = 0; i15 < length && bv0.y(iArrA[i15]) != i14; i15++) {
                    }
                    i5 = i13;
                    break;
                case BinaryTag.INT /* 2 */:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 2, i12);
                    gs7Var.f();
                    i5 = i13;
                    break;
                case BinaryTag.LONG /* 3 */:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 2, i12);
                    gs7Var.f();
                    i5 = i13;
                    break;
                case BinaryTag.FLOAT /* 4 */:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 2, i12);
                    gs7Var.f();
                    i5 = i13;
                    break;
                case BinaryTag.DOUBLE /* 5 */:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 0, i12);
                    i4 = (int) gs7Var.i();
                    i5 = i13;
                    break;
                case BinaryTag.LIST /* 6 */:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 0, i12);
                    i5 = (int) gs7Var.i();
                    break;
                case BinaryTag.MAP /* 7 */:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 0, i12);
                    gs7Var.i();
                    i5 = i13;
                    break;
                case 8:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 2, i12);
                    gs7Var.f();
                    i5 = i13;
                    break;
                case BinaryTag.BYTE_ARRAY /* 9 */:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 2, i12);
                    arrayList.add(gs7Var.f());
                    i5 = i13;
                    break;
                case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 2, i12);
                    gs7 gs7VarE = gs7Var.e();
                    String strF2 = str9;
                    String strF3 = strF2;
                    int i16 = 0;
                    int i17 = 0;
                    while (true) {
                        int iG2 = gs7VarE.g();
                        if (iG2 == 0) {
                            z40Var = new z40();
                            z40Var.a = i16;
                            z40Var.c = strF2;
                            z40Var.b = i17;
                            z40Var.d = strF3;
                            i5 = i13;
                        } else {
                            int i18 = iG2 >>> 3;
                            int i19 = iG2 & 7;
                            switch (i18) {
                                case 1:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 0, i19);
                                    i16 = (int) gs7Var2.i();
                                    break;
                                case BinaryTag.INT /* 2 */:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 2, i19);
                                    strF2 = gs7Var2.f();
                                    break;
                                case BinaryTag.LONG /* 3 */:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 0, i19);
                                    i17 = (int) gs7Var2.i();
                                    break;
                                case BinaryTag.FLOAT /* 4 */:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 2, i19);
                                    strF3 = gs7Var2.f();
                                    break;
                                case BinaryTag.DOUBLE /* 5 */:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 0, i19);
                                    gs7Var2.c();
                                    break;
                                case BinaryTag.LIST /* 6 */:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 0, i19);
                                    gs7Var2.i();
                                    break;
                                case BinaryTag.MAP /* 7 */:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 0, i19);
                                    gs7Var2.i();
                                    break;
                                case 8:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 0, i19);
                                    gs7Var2.c();
                                    break;
                                case BinaryTag.BYTE_ARRAY /* 9 */:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 0, i19);
                                    gs7Var2.i();
                                    break;
                                case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                                    gs7Var2 = gs7VarE;
                                    gs7.b(i18, 2, i19);
                                    g07.i(gs7Var2.e());
                                    break;
                                default:
                                    gs7VarE.j(i19);
                                    gs7Var2 = gs7VarE;
                                    break;
                            }
                            gs7VarE = gs7Var2;
                        }
                        break;
                    }
                    break;
                case 11:
                case 12:
                case 13:
                default:
                    gs7Var7.j(i12);
                    gs7Var = gs7Var7;
                    map2 = map6;
                    i5 = i13;
                    break;
                case 14:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 2, i12);
                    strF = gs7Var.f();
                    i5 = i13;
                    break;
                case 15:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    int i20 = 2;
                    gs7.b(i11, 2, i12);
                    gs7 gs7VarE2 = gs7Var.e();
                    while (true) {
                        int iG3 = gs7VarE2.g();
                        if (iG3 == 0) {
                            arrayList3.add(new s9(17));
                            i5 = i13;
                        } else {
                            int i21 = iG3 >>> 3;
                            int i22 = iG3 & 7;
                            if (i21 != 1) {
                                if (i21 != i20) {
                                    gs7VarE2.j(i22);
                                } else {
                                    gs7.b(i21, i20, i22);
                                    gs7 gs7VarE3 = gs7VarE2.e();
                                    while (true) {
                                        int iG4 = gs7VarE3.g();
                                        if (iG4 != 0) {
                                            int i23 = iG4 >>> 3;
                                            int i24 = iG4 & 7;
                                            if (i23 == 1) {
                                                gs7Var4 = gs7VarE2;
                                                gs7Var5 = gs7VarE3;
                                                gs7.b(i23, 0, i24);
                                                int i25 = (int) gs7Var5.i();
                                                int[] iArrA2 = bv0.A(2);
                                                int length2 = iArrA2.length;
                                                for (int i26 = 0; i26 < length2 && bv0.y(iArrA2[i26]) != i25; i26++) {
                                                }
                                            } else if (i23 == i20) {
                                                gs7Var4 = gs7VarE2;
                                                gs7Var5 = gs7VarE3;
                                                gs7.b(i23, 0, i24);
                                                int i27 = (int) gs7Var5.i();
                                                int[] iArrA3 = bv0.A(6);
                                                int length3 = iArrA3.length;
                                                for (int i28 = 0; i28 < length3 && bv0.y(iArrA3[i28]) != i27; i28++) {
                                                }
                                            } else if (i23 != 3) {
                                                gs7VarE3.j(i24);
                                                gs7Var4 = gs7VarE2;
                                                gs7Var5 = gs7VarE3;
                                            } else {
                                                gs7.b(i23, i20, i24);
                                                gs7 gs7VarE4 = gs7VarE3.e();
                                                ArrayList arrayList11 = new ArrayList();
                                                ArrayList arrayList12 = new ArrayList();
                                                while (true) {
                                                    int iG5 = gs7VarE4.g();
                                                    if (iG5 != 0) {
                                                        int i29 = iG5 >>> 3;
                                                        gs7 gs7Var8 = gs7VarE2;
                                                        int i30 = iG5 & 7;
                                                        switch (i29) {
                                                            case 1:
                                                                gs7VarE3 = gs7VarE3;
                                                                gs7.b(i29, 0, i30);
                                                                gs7VarE4.i();
                                                                break;
                                                            case BinaryTag.INT /* 2 */:
                                                                gs7VarE3 = gs7VarE3;
                                                                gs7.b(i29, 0, i30);
                                                                gs7VarE4.i();
                                                                break;
                                                            case BinaryTag.LONG /* 3 */:
                                                                gs7VarE3 = gs7VarE3;
                                                                gs7.b(i29, 0, i30);
                                                                gs7VarE4.i();
                                                                break;
                                                            case BinaryTag.FLOAT /* 4 */:
                                                                gs7.b(i29, 2, i30);
                                                                arrayList11.add(g07.h(gs7VarE4.e()));
                                                                break;
                                                            case BinaryTag.DOUBLE /* 5 */:
                                                                gs7VarE3 = gs7VarE3;
                                                                gs7.b(i29, 0, i30);
                                                                gs7VarE4.i();
                                                                break;
                                                            case BinaryTag.LIST /* 6 */:
                                                                gs7.b(i29, 2, i30);
                                                                arrayList12.add(g07.h(gs7VarE4.e()));
                                                                break;
                                                            default:
                                                                gs7VarE4.j(i30);
                                                                break;
                                                        }
                                                        gs7VarE3 = gs7VarE3;
                                                        gs7VarE2 = gs7Var8;
                                                    } else {
                                                        gs7Var4 = gs7VarE2;
                                                        gs7Var5 = gs7VarE3;
                                                        Collections.unmodifiableList(arrayList11);
                                                        Collections.unmodifiableList(arrayList12);
                                                    }
                                                }
                                            }
                                            gs7VarE3 = gs7Var5;
                                            gs7VarE2 = gs7Var4;
                                            i20 = 2;
                                        }
                                    }
                                }
                                gs7Var3 = gs7VarE2;
                            } else {
                                gs7Var3 = gs7VarE2;
                                gs7.b(i21, i20, i22);
                                gs7Var3.f();
                            }
                            gs7VarE2 = gs7Var3;
                        }
                        break;
                    }
                    break;
                case 16:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 2, i12);
                    g07.j(gs7Var.e(), map5);
                    i5 = i13;
                    break;
                case 17:
                    gs7Var = gs7Var7;
                    map2 = map6;
                    gs7.b(i11, 2, i12);
                    gs7 gs7VarE5 = gs7Var.e();
                    long jI = 0;
                    long jI2 = 0;
                    long jI3 = 0;
                    String strF4 = str9;
                    String strF5 = strF4;
                    boolean zC = false;
                    while (true) {
                        int iG6 = gs7VarE5.g();
                        if (iG6 == 0) {
                            arrayList4.add(new sa4(jI, jI2, jI3, zC, strF4, strF5));
                            i5 = i13;
                            break;
                        } else {
                            int i31 = iG6 >>> 3;
                            int i32 = iG6 & 7;
                            switch (i31) {
                                case 1:
                                    gs7.b(i31, 0, i32);
                                    jI = gs7VarE5.i();
                                    break;
                                case BinaryTag.INT /* 2 */:
                                    gs7.b(i31, 0, i32);
                                    jI2 = gs7VarE5.i();
                                    break;
                                case BinaryTag.LONG /* 3 */:
                                    gs7.b(i31, 0, i32);
                                    jI3 = gs7VarE5.i();
                                    break;
                                case BinaryTag.FLOAT /* 4 */:
                                    gs7.b(i31, 0, i32);
                                    zC = gs7VarE5.c();
                                    break;
                                case BinaryTag.DOUBLE /* 5 */:
                                    gs7.b(i31, 0, i32);
                                    gs7VarE5.c();
                                    break;
                                case BinaryTag.LIST /* 6 */:
                                    gs7.b(i31, 0, i32);
                                    gs7VarE5.c();
                                    break;
                                case BinaryTag.MAP /* 7 */:
                                    gs7.b(i31, 2, i32);
                                    strF4 = gs7VarE5.f();
                                    break;
                                case 8:
                                    gs7.b(i31, 2, i32);
                                    strF5 = gs7VarE5.f();
                                    break;
                                case BinaryTag.BYTE_ARRAY /* 9 */:
                                    gs7.b(i31, 0, i32);
                                    gs7VarE5.i();
                                    break;
                                default:
                                    gs7VarE5.j(i32);
                                    break;
                            }
                        }
                    }
                    break;
                case 18:
                    gs7Var = gs7Var7;
                    HashMap map11 = map6;
                    gs7.b(i11, 2, i12);
                    gs7 gs7VarE6 = gs7Var.e();
                    ArrayList arrayList13 = new ArrayList();
                    while (true) {
                        int iG7 = gs7VarE6.g();
                        if (iG7 == 0) {
                            map2 = map11;
                            k66 k66Var = new k66();
                            k66Var.x = Collections.unmodifiableList(arrayList13);
                            arrayList5.add(k66Var);
                            i5 = i13;
                        } else {
                            int i33 = iG7 >>> 3;
                            int i34 = iG7 & 7;
                            if (i33 == 1) {
                                map3 = map11;
                                gs7.b(i33, 2, i34);
                                gs7VarE6.f();
                            } else if (i33 != 2) {
                                gs7VarE6.j(i34);
                                map3 = map11;
                            } else {
                                gs7.b(i33, 2, i34);
                                gs7 gs7VarE7 = gs7VarE6.e();
                                while (true) {
                                    int iG8 = gs7VarE7.g();
                                    if (iG8 != 0) {
                                        int i35 = iG8 >>> 3;
                                        int i36 = iG8 & 7;
                                        switch (i35) {
                                            case 1:
                                                map11 = map11;
                                                gs7.b(i35, 2, i36);
                                                gs7VarE7.f();
                                                break;
                                            case BinaryTag.INT /* 2 */:
                                                gs7.b(i35, 0, i36);
                                                gs7VarE7.i();
                                                break;
                                            case BinaryTag.LONG /* 3 */:
                                                gs7.b(i35, 0, i36);
                                                gs7VarE7.i();
                                                break;
                                            case BinaryTag.FLOAT /* 4 */:
                                                gs7.b(i35, 0, i36);
                                                gs7VarE7.i();
                                                break;
                                            case BinaryTag.DOUBLE /* 5 */:
                                                gs7.b(i35, 2, i36);
                                                gs7VarE7.f();
                                                break;
                                            case BinaryTag.LIST /* 6 */:
                                                map11 = map11;
                                                gs7.b(i35, 2, i36);
                                                gs7VarE7.f();
                                                break;
                                            default:
                                                gs7VarE7.j(i36);
                                                break;
                                        }
                                        map11 = map11;
                                    } else {
                                        map3 = map11;
                                        arrayList13.add(new v60(29));
                                    }
                                }
                            }
                            map11 = map3;
                        }
                        break;
                    }
                    break;
                case 19:
                    gs7Var = gs7Var7;
                    map4 = map6;
                    int i37 = 2;
                    gs7.b(i11, 2, i12);
                    gs7 gs7VarE8 = gs7Var.e();
                    while (true) {
                        int iG9 = gs7VarE8.g();
                        if (iG9 == 0) {
                            arrayList6.add(new so4(24));
                            map2 = map4;
                            i5 = i13;
                        } else {
                            int i38 = iG9 >>> 3;
                            int i39 = iG9 & 7;
                            if (i38 == 1) {
                                gs7.b(i38, 0, i39);
                                gs7VarE8.i();
                            } else if (i38 == i37) {
                                gs7.b(i38, i37, i39);
                                gs7VarE8.f();
                            } else if (i38 == 3) {
                                gs7.b(i38, i37, i39);
                                gs7VarE8.f();
                            } else if (i38 != 4) {
                                gs7VarE8.j(i39);
                            } else {
                                gs7.b(i38, 0, i39);
                                gs7VarE8.i();
                            }
                            i37 = 2;
                        }
                        break;
                    }
                    break;
                case 20:
                    gs7Var = gs7Var7;
                    map4 = map6;
                    gs7.b(i11, 0, i12);
                    gs7Var.i();
                    map2 = map4;
                    i5 = i13;
                    break;
                case 21:
                    gs7Var = gs7Var7;
                    map4 = map6;
                    int i40 = 2;
                    gs7.b(i11, 2, i12);
                    gs7 gs7VarE9 = gs7Var.e();
                    while (true) {
                        int iG10 = gs7VarE9.g();
                        if (iG10 == 0) {
                            arrayList2.add(new pr2(19));
                            map2 = map4;
                            i5 = i13;
                        } else {
                            int i41 = iG10 >>> 3;
                            int i42 = iG10 & 7;
                            if (i41 == 1) {
                                gs7.b(i41, i40, i42);
                                gs7VarE9.d();
                            } else if (i41 != i40) {
                                gs7VarE9.j(i42);
                            } else {
                                gs7.b(i41, i40, i42);
                                gs7VarE9.d();
                            }
                            i40 = 2;
                        }
                        break;
                    }
                    break;
                case 22:
                    gs7Var = gs7Var7;
                    map4 = map6;
                    gs7.b(i11, 0, i12);
                    i3 = (int) gs7Var.i();
                    map2 = map4;
                    i5 = i13;
                    break;
                case 23:
                    gs7Var = gs7Var7;
                    map4 = map6;
                    gs7.b(i11, 0, i12);
                    gs7Var.c();
                    map2 = map4;
                    i5 = i13;
                    break;
                case 24:
                    gs7Var = gs7Var7;
                    gs7.b(i11, 0, i12);
                    map4 = map6;
                    int i43 = (int) gs7Var.i();
                    int[] iArrA4 = bv0.A(6);
                    int length4 = iArrA4.length;
                    for (int i44 = 0; i44 < length4 && bv0.y(iArrA4[i44]) != i43; i44++) {
                    }
                    map2 = map4;
                    i5 = i13;
                    break;
                case 25:
                    gs7Var = gs7Var7;
                    gs7.b(i11, 2, i12);
                    g07.j(gs7Var.e(), map6);
                    map2 = map6;
                    i5 = i13;
                    break;
                case 26:
                    gs7.b(i11, 2, i12);
                    gs7 gs7VarE10 = gs7Var7.e();
                    ArrayList arrayList14 = new ArrayList();
                    while (true) {
                        int iG11 = gs7VarE10.g();
                        if (iG11 == 0) {
                            gs7Var = gs7Var7;
                            Collections.unmodifiableList(arrayList14);
                            map2 = map6;
                            i5 = i13;
                        } else {
                            gs7 gs7Var9 = gs7Var7;
                            int i45 = iG11 >>> 3;
                            int i46 = iG11 & 7;
                            if (i45 == 1) {
                                gs7Var6 = gs7VarE10;
                                gs7.b(i45, 0, i46);
                                gs7Var6.i();
                            } else if (i45 != 2) {
                                gs7VarE10.j(i46);
                                gs7Var6 = gs7VarE10;
                            } else {
                                gs7.b(i45, 2, i46);
                                gs7 gs7VarE11 = gs7VarE10.e();
                                while (true) {
                                    int iG12 = gs7VarE11.g();
                                    if (iG12 != 0) {
                                        int i47 = iG12 >>> 3;
                                        int i48 = iG12 & 7;
                                        gs7 gs7Var10 = gs7VarE10;
                                        if (i47 == 1) {
                                            gs7.b(i47, 2, i48);
                                            g07.h(gs7VarE11.e());
                                        } else if (i47 == 2) {
                                            gs7.b(i47, 0, i48);
                                            gs7VarE11.i();
                                        } else if (i47 != 3) {
                                            gs7VarE11.j(i48);
                                        } else {
                                            gs7.b(i47, 0, i48);
                                            gs7VarE11.i();
                                        }
                                        gs7VarE10 = gs7Var10;
                                    } else {
                                        gs7Var6 = gs7VarE10;
                                        arrayList14.add(new ra4(8));
                                    }
                                }
                            }
                            gs7VarE10 = gs7Var6;
                            gs7Var7 = gs7Var9;
                        }
                        break;
                    }
                    break;
            }
            str = str9;
            gs7Var7 = gs7Var;
            map6 = map2;
        }
    }
}
