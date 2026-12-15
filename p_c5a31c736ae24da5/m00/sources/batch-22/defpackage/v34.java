package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v34 implements a12 {
    public static final byte[] k0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] l0;
    public static final byte[] m0;
    public static final byte[] n0;
    public static final UUID o0;
    public static final Map p0;
    public int A;
    public long B;
    public final SparseArray C;
    public boolean D;
    public long E;
    public int F;
    public long G;
    public long H;
    public int I;
    public boolean J;
    public long K;
    public long L;
    public long M;
    public boolean N;
    public int O;
    public long P;
    public long Q;
    public int R;
    public int S;
    public int[] T;
    public int U;
    public int V;
    public int W;
    public int X;
    public boolean Y;
    public long Z;
    public final m81 a;
    public int a0;
    public final gs7 b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final boolean d;
    public boolean d0;
    public final boolean e;
    public boolean e0;
    public final t27 f;
    public boolean f0;
    public final y05 g;
    public int g0;
    public final y05 h;
    public byte h0;
    public final y05 i;
    public boolean i0;
    public final y05 j;
    public c12 j0;
    public final y05 k;
    public final y05 l;
    public final y05 m;
    public final y05 n;
    public final y05 o;
    public final y05 p;
    public ByteBuffer q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public boolean x;
    public u34 y;
    public boolean z;

    static {
        String str = sq7.a;
        l0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        m0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        n0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        o0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        bv0.s(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        bv0.s(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        p0 = Collections.unmodifiableMap(map);
    }

    public v34(t27 t27Var, int i) {
        m81 m81Var = new m81();
        this.s = -1L;
        this.t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.E = -9223372036854775807L;
        this.F = -1;
        this.G = -1L;
        this.H = -1L;
        this.I = -1;
        this.K = -1L;
        this.L = -1L;
        this.M = -9223372036854775807L;
        this.a = m81Var;
        m81Var.d = new jm4(22, this);
        this.f = t27Var;
        this.C = new SparseArray();
        this.d = (i & 1) == 0;
        this.e = (i & 2) == 0;
        this.b = new gs7();
        this.c = new SparseArray();
        this.i = new y05(4);
        this.j = new y05(ByteBuffer.allocate(4).putInt(-1).array());
        this.k = new y05(4);
        this.g = new y05(ej2.c);
        this.h = new y05(4);
        this.l = new y05();
        this.m = new y05();
        this.n = new y05(8);
        this.o = new y05();
        this.p = new y05();
        this.T = new int[1];
        this.x = true;
    }

    public static byte[] j(long j, String str, long j2) {
        t78.g(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2)));
        String str3 = sq7.a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:184:0x035d */
    /* JADX WARN: Code duplicated, block: B:325:0x0522 */
    /* JADX WARN: Code duplicated, block: B:487:0x07ae */
    /* JADX WARN: Code duplicated, block: B:611:0x0a1d */
    /* JADX WARN: Code duplicated, block: B:612:0x0a35 */
    /* JADX WARN: Code duplicated, block: B:622:0x0a56 */
    /* JADX WARN: Code duplicated, block: B:627:0x0a6f */
    /* JADX WARN: Code duplicated, block: B:628:0x0a72 */
    /* JADX WARN: Code duplicated, block: B:631:0x0a85 */
    /* JADX WARN: Code duplicated, block: B:632:0x0a91 */
    /* JADX WARN: Code duplicated, block: B:634:0x0a97 */
    /* JADX WARN: Code duplicated, block: B:636:0x0a9b */
    /* JADX WARN: Code duplicated, block: B:638:0x0aa0 */
    /* JADX WARN: Code duplicated, block: B:641:0x0aa8 */
    /* JADX WARN: Code duplicated, block: B:643:0x0aad */
    /* JADX WARN: Code duplicated, block: B:646:0x0ab4 */
    /* JADX WARN: Code duplicated, block: B:649:0x0ac2 */
    /* JADX WARN: Code duplicated, block: B:652:0x0ac7 */
    /* JADX WARN: Code duplicated, block: B:654:0x0acd */
    /* JADX WARN: Code duplicated, block: B:674:0x0b83 */
    /* JADX WARN: Code duplicated, block: B:676:0x0b9f */
    /* JADX WARN: Code duplicated, block: B:679:0x0ba4 */
    /* JADX WARN: Code duplicated, block: B:682:0x0bb7 */
    /* JADX WARN: Code duplicated, block: B:685:0x0bbc */
    /* JADX WARN: Code duplicated, block: B:691:0x0bd5 */
    /* JADX WARN: Code duplicated, block: B:692:0x0bd7 */
    /* JADX WARN: Code duplicated, block: B:694:0x0be1 */
    /* JADX WARN: Code duplicated, block: B:695:0x0be4 */
    /* JADX WARN: Code duplicated, block: B:697:0x0bee */
    /* JADX WARN: Code duplicated, block: B:703:0x0c06 */
    /* JADX WARN: Code duplicated, block: B:705:0x0c1f */
    /* JADX WARN: Code duplicated, block: B:707:0x0c25 */
    /* JADX WARN: Code duplicated, block: B:722:0x0c50 */
    /* JADX WARN: Code duplicated, block: B:727:0x0c64 */
    /* JADX WARN: Code duplicated, block: B:728:0x0c67 */
    /* JADX WARN: Code duplicated, block: B:76:0x0191 */
    /* JADX WARN: Code duplicated, block: B:79:0x019d */
    /* JADX WARN: Code duplicated, block: B:81:0x01ab */
    /* JADX WARN: Code duplicated, block: B:82:0x01b7 */
    /* JADX WARN: Instruction removed from duplicated block: B:611:0x0a1d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v175, types: [c12] */
    /* JADX WARN: Type inference failed for: r0v4, types: [jm4] */
    /* JADX WARN: Type inference failed for: r1v107 */
    /* JADX WARN: Type inference failed for: r1v108 */
    /* JADX WARN: Type inference failed for: r1v109 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v16, types: [b12] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v4, types: [b12] */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v110 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v114 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v33, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v34, types: [int] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v92, types: [int] */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r35v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v114 */
    /* JADX WARN: Type inference failed for: r4v120 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [int] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v1, types: [m81] */
    /* JADX WARN: Type inference failed for: r8v0, types: [gs7] */
    public final int b(b12 b12Var, ka2 ka2Var) throws b15 {
        boolean z;
        int i;
        int i2;
        int i3;
        String str;
        float f;
        ?? r4;
        int i4;
        int iA;
        ?? r2;
        ?? r1;
        boolean z2;
        long j;
        ?? r3;
        ?? r5;
        int i5;
        ?? r6;
        byte b;
        List listSingletonList;
        int iB;
        ?? r7;
        int i6;
        ArrayList arrayList;
        ?? r8;
        Pair pair;
        String str2;
        String str3;
        List list;
        List listO;
        String str4;
        List list2;
        List list3;
        int i7;
        te2 te2Var;
        boolean zK;
        int i8;
        int i9;
        float f2;
        sl0 sl0Var;
        String str5;
        int iIntValue;
        byte[] bArr;
        int i10;
        int i11;
        int i12;
        String str6;
        String str7;
        no2 no2VarB0;
        List list4;
        int i13;
        List list5;
        int i14;
        long j2;
        long j3;
        long j4;
        jd4 jd4Var;
        ua7 ua7Var;
        jd4 jd4VarA;
        v34 v34Var = this;
        boolean z3 = false;
        v34Var.N = false;
        boolean z4 = true;
        boolean z5 = true;
        while (z5 && !v34Var.N) {
            ?? r9 = v34Var.a;
            ?? r10 = ((m81) r9).c;
            ArrayDeque arrayDeque = ((m81) r9).b;
            ((m81) r9).d.getClass();
            ?? r11 = r2;
            while (true) {
                l81 l81Var = (l81) arrayDeque.peek();
                if (l81Var == null || b12Var.getPosition() < l81Var.b) {
                    boolean z6 = z3 ? 1 : 0;
                    ?? r12 = b12Var;
                    if (((m81) r9).e == 0) {
                        int i15 = 4;
                        long jH = r10.h(r12, true, z6, 4);
                        int i16 = (jH > (-2L) ? 1 : (jH == (-2L) ? 0 : -1));
                        ?? r13 = i16;
                        if (i16 == 0) {
                            byte[] bArr2 = ((m81) r9).a;
                            r12.r();
                            ?? r14 = z6;
                            while (true) {
                                r12.x(bArr2, r14, i15);
                                byte b2 = bArr2[r14];
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= 8) {
                                        i4 = -1;
                                    } else if ((gs7.d[i17] & ((long) b2)) != 0) {
                                        i4 = i17 + 1;
                                    } else {
                                        i17++;
                                    }
                                }
                                if (i4 != -1 && i4 <= 4) {
                                    iA = (int) gs7.a(i4, false, bArr2);
                                    Object obj = ((m81) r9).d.y;
                                    if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                    }
                                }
                                r12.t(1);
                                i15 = 4;
                                r14 = 0;
                            }
                            r12.t(i4);
                            jH = iA;
                            r13 = bArr2;
                        }
                        z = true;
                        if (jH == -1) {
                            r4 = 0;
                            z5 = false;
                            r1 = r12;
                            r2 = r13;
                        } else {
                            ((m81) r9).f = (int) jH;
                            ((m81) r9).e = 1;
                        }
                    } else {
                        z = true;
                    }
                    if (((m81) r9).e == (z ? 1 : 0)) {
                        ((m81) r9).g = r10.h(r12, false, z, 8);
                        ((m81) r9).e = 2;
                    }
                    ?? r0 = ((m81) r9).d;
                    int i18 = ((m81) r9).f;
                    Object obj2 = ((jm4) r0).y;
                    switch (i18) {
                        case 131:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 240:
                        case 241:
                        case 247:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            i = 2;
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            i = 3;
                            break;
                        case 160:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            i = 1;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i = 4;
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            i = 5;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    if (i == 0) {
                        int i19 = (int) ((m81) r9).g;
                        r12.t(i19);
                        ((m81) r9).e = 0;
                        z3 = false;
                        z4 = true;
                        r11 = i19;
                    } else if (i == 1) {
                        long position = r12.getPosition();
                        arrayDeque.push(new l81(((m81) r9).f, ((m81) r9).g + position));
                        ((m81) r9).d.q(position, ((m81) r9).g, ((m81) r9).f);
                        i2 = 0;
                        ((m81) r9).e = 0;
                        r5 = r12;
                        r3 = position;
                    } else if (i == 2) {
                        long j5 = ((m81) r9).g;
                        if (j5 > 8) {
                            throw b15.a(null, "Invalid integer size: " + ((m81) r9).g);
                        }
                        r0.n(i18, r9.a(r12, (int) j5));
                        i2 = 0;
                        ((m81) r9).e = 0;
                        r5 = r12;
                        r3 = i18;
                    } else if (i == 3) {
                        long j6 = ((m81) r9).g;
                        if (j6 > 2147483647L) {
                            throw b15.a(null, "String element size: " + ((m81) r9).g);
                        }
                        int i20 = (int) j6;
                        if (i20 == 0) {
                            str = "";
                            i3 = 0;
                        } else {
                            byte[] bArr3 = new byte[i20];
                            r12.readFully(bArr3, 0, i20);
                            while (i20 > 0 && bArr3[i20 - 1] == 0) {
                                i20--;
                            }
                            i3 = 0;
                            str = new String(bArr3, 0, i20);
                        }
                        r0.r(i18, str);
                        ((m81) r9).e = i3;
                        i2 = i3;
                        r5 = r12;
                        r3 = i18;
                    } else if (i == 4) {
                        r0.e(i18, (int) ((m81) r9).g, r12);
                        i2 = 0;
                        ((m81) r9).e = 0;
                        r5 = r12;
                        r3 = i18;
                    } else {
                        if (i != 5) {
                            throw b15.a(null, "Invalid element type " + i);
                        }
                        long j7 = ((m81) r9).g;
                        if (j7 != 4 && j7 != 8) {
                            throw b15.a(null, "Invalid float size: " + ((m81) r9).g);
                        }
                        int i21 = (int) j7;
                        long jA = r9.a(r12, i21);
                        double dIntBitsToFloat = i21 == 4 ? Float.intBitsToFloat((int) jA) : Double.longBitsToDouble(jA);
                        v34 v34Var2 = (v34) ((jm4) r0).y;
                        if (i18 == 181) {
                            v34Var2.h(i18);
                            int i22 = (int) dIntBitsToFloat;
                            v34Var2.y.S = i22;
                            f = i22;
                        } else if (i18 != 17545) {
                            switch (i18) {
                                case 21969:
                                    v34Var2.h(i18);
                                    float f3 = (float) dIntBitsToFloat;
                                    v34Var2.y.F = f3;
                                    f = f3;
                                    break;
                                case 21970:
                                    v34Var2.h(i18);
                                    float f4 = (float) dIntBitsToFloat;
                                    v34Var2.y.G = f4;
                                    f = f4;
                                    break;
                                case 21971:
                                    v34Var2.h(i18);
                                    float f5 = (float) dIntBitsToFloat;
                                    v34Var2.y.H = f5;
                                    f = f5;
                                    break;
                                case 21972:
                                    v34Var2.h(i18);
                                    float f6 = (float) dIntBitsToFloat;
                                    v34Var2.y.I = f6;
                                    f = f6;
                                    break;
                                case 21973:
                                    v34Var2.h(i18);
                                    float f7 = (float) dIntBitsToFloat;
                                    v34Var2.y.J = f7;
                                    f = f7;
                                    break;
                                case 21974:
                                    v34Var2.h(i18);
                                    float f8 = (float) dIntBitsToFloat;
                                    v34Var2.y.K = f8;
                                    f = f8;
                                    break;
                                case 21975:
                                    v34Var2.h(i18);
                                    float f9 = (float) dIntBitsToFloat;
                                    v34Var2.y.L = f9;
                                    f = f9;
                                    break;
                                case 21976:
                                    v34Var2.h(i18);
                                    float f10 = (float) dIntBitsToFloat;
                                    v34Var2.y.M = f10;
                                    f = f10;
                                    break;
                                case 21977:
                                    v34Var2.h(i18);
                                    float f11 = (float) dIntBitsToFloat;
                                    v34Var2.y.N = f11;
                                    f = f11;
                                    break;
                                case 21978:
                                    v34Var2.h(i18);
                                    float f12 = (float) dIntBitsToFloat;
                                    v34Var2.y.O = f12;
                                    f = f12;
                                    break;
                                default:
                                    switch (i18) {
                                        case 30323:
                                            v34Var2.h(i18);
                                            float f13 = (float) dIntBitsToFloat;
                                            v34Var2.y.u = f13;
                                            f = f13;
                                            break;
                                        case 30324:
                                            v34Var2.h(i18);
                                            float f14 = (float) dIntBitsToFloat;
                                            v34Var2.y.v = f14;
                                            f = f14;
                                            break;
                                        case 30325:
                                            v34Var2.h(i18);
                                            float f15 = (float) dIntBitsToFloat;
                                            v34Var2.y.w = f15;
                                            f = f15;
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            long j8 = (long) dIntBitsToFloat;
                            v34Var2.u = j8;
                            f = j8;
                        }
                        i2 = 0;
                        ((m81) r9).e = 0;
                        r5 = r12;
                        r3 = f;
                    }
                } else {
                    jm4 jm4Var = ((m81) r9).d;
                    int i23 = ((l81) arrayDeque.pop()).a;
                    v34 v34Var3 = (v34) jm4Var.y;
                    SparseArray sparseArray = v34Var3.C;
                    SparseArray sparseArray2 = v34Var3.c;
                    v34Var3.j0.getClass();
                    if (i23 != 160) {
                        if (i23 == 174) {
                            u34 u34Var = v34Var3.y;
                            u34Var.getClass();
                            String str8 = u34Var.c;
                            if (str8 == null) {
                                throw b15.a(null, "CodecId is missing in TrackEntry element");
                            }
                            switch (str8) {
                                case "V_MPEG4/ISO/AP":
                                case "V_MPEG4/ISO/SP":
                                case "A_MS/ACM":
                                case "A_TRUEHD":
                                case "A_VORBIS":
                                case "A_MPEG/L2":
                                case "A_MPEG/L3":
                                case "V_MS/VFW/FOURCC":
                                case "S_DVBSUB":
                                case "V_MPEG4/ISO/ASP":
                                case "V_MPEG4/ISO/AVC":
                                case "S_VOBSUB":
                                case "A_DTS/LOSSLESS":
                                case "A_AAC":
                                case "A_AC3":
                                case "A_DTS":
                                case "V_AV1":
                                case "V_VP8":
                                case "V_VP9":
                                case "S_HDMV/PGS":
                                case "V_THEORA":
                                case "A_DTS/EXPRESS":
                                case "A_PCM/FLOAT/IEEE":
                                case "A_PCM/INT/BIG":
                                case "A_PCM/INT/LIT":
                                case "S_TEXT/ASS":
                                case "S_TEXT/SSA":
                                case "V_MPEGH/ISO/HEVC":
                                case "S_TEXT/WEBVTT":
                                case "S_TEXT/UTF8":
                                case "V_MPEG2":
                                case "A_EAC3":
                                case "A_FLAC":
                                case "A_OPUS":
                                    int i24 = u34Var.d;
                                    switch (str8) {
                                        case "V_MPEG4/ISO/AP":
                                            b = 0;
                                            break;
                                        case "V_MPEG4/ISO/SP":
                                            b = 1;
                                            break;
                                        case "A_MS/ACM":
                                            b = 2;
                                            break;
                                        case "A_TRUEHD":
                                            b = 3;
                                            break;
                                        case "A_VORBIS":
                                            b = 4;
                                            break;
                                        case "A_MPEG/L2":
                                            b = 5;
                                            break;
                                        case "A_MPEG/L3":
                                            b = 6;
                                            break;
                                        case "V_MS/VFW/FOURCC":
                                            b = 7;
                                            break;
                                        case "S_DVBSUB":
                                            b = 8;
                                            break;
                                        case "V_MPEG4/ISO/ASP":
                                            b = 9;
                                            break;
                                        case "V_MPEG4/ISO/AVC":
                                            b = 10;
                                            break;
                                        case "S_VOBSUB":
                                            b = 11;
                                            break;
                                        case "A_DTS/LOSSLESS":
                                            b = 12;
                                            break;
                                        case "A_AAC":
                                            b = 13;
                                            break;
                                        case "A_AC3":
                                            b = 14;
                                            break;
                                        case "A_DTS":
                                            b = 15;
                                            break;
                                        case "V_AV1":
                                            b = 16;
                                            break;
                                        case "V_VP8":
                                            b = 17;
                                            break;
                                        case "V_VP9":
                                            b = 18;
                                            break;
                                        case "S_HDMV/PGS":
                                            b = 19;
                                            break;
                                        case "V_THEORA":
                                            b = 20;
                                            break;
                                        case "A_DTS/EXPRESS":
                                            b = 21;
                                            break;
                                        case "A_PCM/FLOAT/IEEE":
                                            b = 22;
                                            break;
                                        case "A_PCM/INT/BIG":
                                            b = 23;
                                            break;
                                        case "A_PCM/INT/LIT":
                                            b = 24;
                                            break;
                                        case "S_TEXT/ASS":
                                            b = 25;
                                            break;
                                        case "S_TEXT/SSA":
                                            b = 26;
                                            break;
                                        case "V_MPEGH/ISO/HEVC":
                                            b = 27;
                                            break;
                                        case "S_TEXT/WEBVTT":
                                            b = 28;
                                            break;
                                        case "S_TEXT/UTF8":
                                            b = 29;
                                            break;
                                        case "V_MPEG2":
                                            b = 30;
                                            break;
                                        case "A_EAC3":
                                            b = 31;
                                            break;
                                        case "A_FLAC":
                                            b = 32;
                                            break;
                                        case "A_OPUS":
                                            b = 33;
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    String str9 = "video/x-unknown";
                                    switch (b) {
                                        case 0:
                                        case 1:
                                        case 9:
                                            byte[] bArr4 = u34Var.l;
                                            listSingletonList = bArr4 == null ? null : Collections.singletonList(bArr4);
                                            str9 = "video/mp4v-es";
                                            listO = listSingletonList;
                                            iB = -1;
                                            i6 = -1;
                                            list4 = listO;
                                            str3 = null;
                                            list3 = list4;
                                            if (u34Var.P != null && (no2VarB0 = no2.b0(new y05(u34Var.P))) != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z7 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i25 = (z7 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8 || (i10 = u34Var.r) == i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = (u34Var.o * i9) / (u34Var.n * i10);
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f || u34Var.G == -1.0f || u34Var.H == -1.0f || u34Var.I == -1.0f || u34Var.J == -1.0f || u34Var.K == -1.0f || u34Var.L == -1.0f || u34Var.M == -1.0f || u34Var.N == -1.0f || u34Var.O == -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        byte[] bArr5 = new byte[25];
                                                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr5).order(ByteOrder.LITTLE_ENDIAN);
                                                        byteBufferOrder.put((byte) 0);
                                                        byteBufferOrder.putShort((short) ((u34Var.F * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((u34Var.G * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((u34Var.H * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((u34Var.I * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((u34Var.J * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((u34Var.K * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((u34Var.L * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((u34Var.M * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) (u34Var.N + 0.5f));
                                                        byteBufferOrder.putShort((short) (u34Var.O + 0.5f));
                                                        byteBufferOrder.putShort((short) u34Var.D);
                                                        byteBufferOrder.putShort((short) u34Var.E);
                                                        bArr = bArr5;
                                                    }
                                                    int i26 = u34Var.A;
                                                    int i27 = u34Var.C;
                                                    int i28 = u34Var.B;
                                                    int i29 = u34Var.p;
                                                    sl0Var = new sl0(i26, i27, i28, bArr, i29, i29);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null && map.containsKey(str5)) {
                                                    iIntValue = ((Integer) map.get(u34Var.b)).intValue();
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0 && Float.compare(u34Var.u, 0.0f) == 0 && Float.compare(u34Var.v, 0.0f) == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0 || Float.compare(u34Var.w, 180.0f) == 0) {
                                                        iIntValue = 180;
                                                    } else if (Float.compare(u34Var.w, -90.0f) == 0) {
                                                        iIntValue = 270;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9) && !"text/x-ssa".equals(str9) && !"text/vtt".equals(str9) && !"application/vobsub".equals(str9) && !"application/pgs".equals(str9) && !"application/dvbsubs".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null && !map.containsKey(str6)) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i25;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r15 = v34Var3.j0;
                                            int i30 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r15.u(i30, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 2:
                                            y05 y05Var = new y05(u34Var.a(u34Var.c));
                                            try {
                                                int iT = y05Var.t();
                                                if (iT == 1) {
                                                    int i31 = u34Var.R;
                                                    String str10 = sq7.a;
                                                    iB = sq7.B(i31, ByteOrder.LITTLE_ENDIAN);
                                                    if (iB == 0) {
                                                        q40.I("MatroskaExtractor", "Unsupported PCM bit depth: " + u34Var.R + ". Setting mimeType to audio/x-unknown");
                                                        str9 = "audio/x-unknown";
                                                        iB = -1;
                                                    } else {
                                                        str9 = "audio/raw";
                                                    }
                                                } else if (iT == 65534) {
                                                    y05Var.N(24);
                                                    long jU = y05Var.u();
                                                    UUID uuid = o0;
                                                    if (jU == uuid.getMostSignificantBits() && y05Var.u() == uuid.getLeastSignificantBits()) {
                                                        int i32 = u34Var.R;
                                                        String str11 = sq7.a;
                                                        iB = sq7.B(i32, ByteOrder.LITTLE_ENDIAN);
                                                        if (iB == 0) {
                                                            q40.I("MatroskaExtractor", "Unsupported PCM bit depth: " + u34Var.R + ". Setting mimeType to audio/x-unknown");
                                                            str9 = "audio/x-unknown";
                                                            iB = -1;
                                                        } else {
                                                            str9 = "audio/raw";
                                                        }
                                                    } else {
                                                        q40.I("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                        str9 = "audio/x-unknown";
                                                        iB = -1;
                                                    }
                                                } else {
                                                    q40.I("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                    str9 = "audio/x-unknown";
                                                    iB = -1;
                                                }
                                                i6 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (u34Var.P != null) {
                                                    str3 = (String) no2VarB0.x;
                                                    str9 = "video/dolby-vision";
                                                }
                                                boolean z8 = u34Var.Y;
                                                if (u34Var.X) {
                                                    i7 = 2;
                                                } else {
                                                    i7 = 0;
                                                }
                                                int i210 = (z8 ? 1 : 0) | i7;
                                                te2Var = new te2();
                                                zK = je4.k(str9);
                                                Map map2 = p0;
                                                if (zK) {
                                                    te2Var.E = u34Var.Q;
                                                    te2Var.F = u34Var.S;
                                                    te2Var.G = iB;
                                                } else if (je4.o(str9)) {
                                                    if (u34Var.s == 0) {
                                                        i11 = u34Var.q;
                                                        i8 = -1;
                                                        if (i11 == -1) {
                                                            i11 = u34Var.n;
                                                        }
                                                        u34Var.q = i11;
                                                        i12 = u34Var.r;
                                                        if (i12 == -1) {
                                                            i12 = u34Var.o;
                                                        }
                                                        u34Var.r = i12;
                                                    } else {
                                                        i8 = -1;
                                                    }
                                                    i9 = u34Var.q;
                                                    if (i9 != i8) {
                                                        f2 = -1.0f;
                                                    } else {
                                                        f2 = -1.0f;
                                                    }
                                                    if (u34Var.z) {
                                                        if (u34Var.F != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i211 = u34Var.A;
                                                        int i212 = u34Var.C;
                                                        int i213 = u34Var.B;
                                                        int i214 = u34Var.p;
                                                        sl0Var = new sl0(i211, i212, i213, bArr, i214, i214);
                                                    } else {
                                                        sl0Var = null;
                                                    }
                                                    str5 = u34Var.b;
                                                    if (str5 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (u34Var.t == 0) {
                                                        if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                            iIntValue = 180;
                                                        } else {
                                                            iIntValue = 180;
                                                        }
                                                    }
                                                    te2Var.t = u34Var.n;
                                                    te2Var.u = u34Var.o;
                                                    te2Var.z = f2;
                                                    te2Var.y = iIntValue;
                                                    te2Var.A = u34Var.x;
                                                    te2Var.B = u34Var.y;
                                                    te2Var.C = sl0Var;
                                                } else if (!"application/x-subrip".equals(str9)) {
                                                    throw b15.a(null, "Unexpected MIME type.");
                                                }
                                                str6 = u34Var.b;
                                                if (str6 != null) {
                                                    te2Var.b = u34Var.b;
                                                }
                                                te2Var.a = Integer.toString(i24);
                                                if (u34Var.a) {
                                                    str7 = "video/webm";
                                                } else {
                                                    str7 = "video/x-matroska";
                                                }
                                                te2Var.l = je4.p(str7);
                                                te2Var.m = je4.p(str9);
                                                te2Var.n = i6;
                                                te2Var.d = u34Var.Z;
                                                te2Var.e = i210;
                                                te2Var.p = list3;
                                                te2Var.j = str3;
                                                te2Var.q = u34Var.m;
                                                u34Var.b0 = te2Var.a();
                                                ?? r16 = v34Var3.j0;
                                                int i33 = u34Var.d;
                                                r11 = u34Var.e;
                                                u34Var.a0 = r16.u(i33, r11);
                                                sparseArray2.put(u34Var.d, u34Var);
                                            } catch (ArrayIndexOutOfBoundsException unused) {
                                                throw b15.a(null, "Error parsing MS/ACM codec private");
                                            }
                                            break;
                                        case 3:
                                            u34Var.V = new cg7();
                                            str9 = "audio/true-hd";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z9 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i215 = (z9 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map3 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i216 = u34Var.A;
                                                    int i217 = u34Var.C;
                                                    int i218 = u34Var.B;
                                                    int i219 = u34Var.p;
                                                    sl0Var = new sl0(i216, i217, i218, bArr, i219, i219);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i215;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r17 = v34Var3.j0;
                                            int i34 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r17.u(i34, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 4:
                                            byte[] bArrA = u34Var.a(str8);
                                            try {
                                                r7 = bArrA[0];
                                                try {
                                                    if (r7 != 2) {
                                                        throw b15.a(null, "Error parsing vorbis codec private");
                                                    }
                                                    int i35 = 0;
                                                    int i36 = 1;
                                                    while (true) {
                                                        int i37 = bArrA[i36] & 255;
                                                        if (i37 != 255) {
                                                            int i38 = i36 + 1;
                                                            int i39 = i35 + i37;
                                                            int i40 = 0;
                                                            while (true) {
                                                                int i41 = bArrA[i38] & 255;
                                                                if (i41 != 255) {
                                                                    int i42 = i38 + 1;
                                                                    int i43 = i40 + i41;
                                                                    if (bArrA[i42] != 1) {
                                                                        throw b15.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr6 = new byte[i39];
                                                                    System.arraycopy(bArrA, i42, bArr6, 0, i39);
                                                                    int i44 = i42 + i39;
                                                                    if (bArrA[i44] != 3) {
                                                                        throw b15.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    int i45 = i44 + i43;
                                                                    if (bArrA[i45] != 5) {
                                                                        throw b15.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr7 = new byte[bArrA.length - i45];
                                                                    System.arraycopy(bArrA, i45, bArr7, 0, bArrA.length - i45);
                                                                    ArrayList arrayList2 = new ArrayList(2);
                                                                    arrayList2.add(bArr6);
                                                                    arrayList2.add(bArr7);
                                                                    str9 = "audio/vorbis";
                                                                    i6 = 8192;
                                                                    arrayList = arrayList2;
                                                                    iB = -1;
                                                                    list4 = arrayList;
                                                                    str3 = null;
                                                                    list3 = list4;
                                                                    if (u34Var.P != null) {
                                                                        str3 = (String) no2VarB0.x;
                                                                        str9 = "video/dolby-vision";
                                                                    }
                                                                    boolean z10 = u34Var.Y;
                                                                    if (u34Var.X) {
                                                                        i7 = 2;
                                                                    } else {
                                                                        i7 = 0;
                                                                    }
                                                                    int i2110 = (z10 ? 1 : 0) | i7;
                                                                    te2Var = new te2();
                                                                    zK = je4.k(str9);
                                                                    Map map4 = p0;
                                                                    if (zK) {
                                                                        te2Var.E = u34Var.Q;
                                                                        te2Var.F = u34Var.S;
                                                                        te2Var.G = iB;
                                                                    } else if (je4.o(str9)) {
                                                                        if (u34Var.s == 0) {
                                                                            i11 = u34Var.q;
                                                                            i8 = -1;
                                                                            if (i11 == -1) {
                                                                                i11 = u34Var.n;
                                                                            }
                                                                            u34Var.q = i11;
                                                                            i12 = u34Var.r;
                                                                            if (i12 == -1) {
                                                                                i12 = u34Var.o;
                                                                            }
                                                                            u34Var.r = i12;
                                                                        } else {
                                                                            i8 = -1;
                                                                        }
                                                                        i9 = u34Var.q;
                                                                        if (i9 != i8) {
                                                                            f2 = -1.0f;
                                                                        } else {
                                                                            f2 = -1.0f;
                                                                        }
                                                                        if (u34Var.z) {
                                                                            if (u34Var.F != -1.0f) {
                                                                                bArr = null;
                                                                            } else {
                                                                                bArr = null;
                                                                            }
                                                                            int i2111 = u34Var.A;
                                                                            int i2112 = u34Var.C;
                                                                            int i2113 = u34Var.B;
                                                                            int i2114 = u34Var.p;
                                                                            sl0Var = new sl0(i2111, i2112, i2113, bArr, i2114, i2114);
                                                                        } else {
                                                                            sl0Var = null;
                                                                        }
                                                                        str5 = u34Var.b;
                                                                        if (str5 == null) {
                                                                            iIntValue = -1;
                                                                        } else {
                                                                            iIntValue = -1;
                                                                        }
                                                                        if (u34Var.t == 0) {
                                                                            if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                                                iIntValue = 0;
                                                                            } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                                                iIntValue = 90;
                                                                            } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                                                iIntValue = 180;
                                                                            } else {
                                                                                iIntValue = 180;
                                                                            }
                                                                        }
                                                                        te2Var.t = u34Var.n;
                                                                        te2Var.u = u34Var.o;
                                                                        te2Var.z = f2;
                                                                        te2Var.y = iIntValue;
                                                                        te2Var.A = u34Var.x;
                                                                        te2Var.B = u34Var.y;
                                                                        te2Var.C = sl0Var;
                                                                    } else if (!"application/x-subrip".equals(str9)) {
                                                                        throw b15.a(null, "Unexpected MIME type.");
                                                                    }
                                                                    str6 = u34Var.b;
                                                                    if (str6 != null) {
                                                                        te2Var.b = u34Var.b;
                                                                    }
                                                                    te2Var.a = Integer.toString(i24);
                                                                    if (u34Var.a) {
                                                                        str7 = "video/webm";
                                                                    } else {
                                                                        str7 = "video/x-matroska";
                                                                    }
                                                                    te2Var.l = je4.p(str7);
                                                                    te2Var.m = je4.p(str9);
                                                                    te2Var.n = i6;
                                                                    te2Var.d = u34Var.Z;
                                                                    te2Var.e = i2110;
                                                                    te2Var.p = list3;
                                                                    te2Var.j = str3;
                                                                    te2Var.q = u34Var.m;
                                                                    u34Var.b0 = te2Var.a();
                                                                    ?? r18 = v34Var3.j0;
                                                                    int i310 = u34Var.d;
                                                                    r11 = u34Var.e;
                                                                    u34Var.a0 = r18.u(i310, r11);
                                                                    sparseArray2.put(u34Var.d, u34Var);
                                                                } else {
                                                                    i40 += 255;
                                                                    i38++;
                                                                }
                                                            }
                                                        } else {
                                                            i35 += 255;
                                                            i36++;
                                                        }
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                    throw b15.a(r7, "Error parsing vorbis codec private");
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                                r7 = 0;
                                            }
                                            break;
                                        case 5:
                                            str9 = "audio/mpeg-L2";
                                            iB = -1;
                                            i6 = 4096;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z11 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i2115 = (z11 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map5 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2116 = u34Var.A;
                                                    int i2117 = u34Var.C;
                                                    int i2118 = u34Var.B;
                                                    int i2119 = u34Var.p;
                                                    sl0Var = new sl0(i2116, i2117, i2118, bArr, i2119, i2119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i2115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r19 = v34Var3.j0;
                                            int i311 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r19.u(i311, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 6:
                                            str9 = "audio/mpeg";
                                            iB = -1;
                                            i6 = 4096;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z12 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i21110 = (z12 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map6 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111 = u34Var.A;
                                                    int i21112 = u34Var.C;
                                                    int i21113 = u34Var.B;
                                                    int i21114 = u34Var.p;
                                                    sl0Var = new sl0(i21111, i21112, i21113, bArr, i21114, i21114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i21110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r110 = v34Var3.j0;
                                            int i312 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r110.u(i312, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 7:
                                            y05 y05Var2 = new y05(u34Var.a(u34Var.c));
                                            try {
                                                y05Var2.O(16);
                                                long jR = y05Var2.r();
                                                try {
                                                    if (jR == 1482049860) {
                                                        r11 = 0;
                                                        pair = new Pair("video/divx", null);
                                                    } else if (jR != 859189832) {
                                                        if (jR == 826496599) {
                                                            int i46 = y05Var2.b + 20;
                                                            byte[] bArr8 = y05Var2.a;
                                                            while (true) {
                                                                if (i46 < bArr8.length - 4) {
                                                                    if (bArr8[i46] == 0 && bArr8[i46 + 1] == 0 && bArr8[i46 + 2] == 1) {
                                                                        if (bArr8[i46 + 3] == 15) {
                                                                            pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr8, i46, bArr8.length)));
                                                                        }
                                                                    }
                                                                    i46++;
                                                                } else {
                                                                    r8 = 0;
                                                                    try {
                                                                        throw b15.a(null, "Failed to find FourCC VC1 initialization data");
                                                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                                                    }
                                                                }
                                                                throw b15.a(r8, "Error parsing FourCC private data");
                                                            }
                                                        }
                                                        q40.I("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str2 = null;
                                                        pair = new Pair("video/x-unknown", null);
                                                        str9 = (String) pair.first;
                                                        str3 = str2;
                                                        list = (List) pair.second;
                                                        iB = -1;
                                                        i6 = -1;
                                                        list3 = list;
                                                        if (u34Var.P != null) {
                                                            str3 = (String) no2VarB0.x;
                                                            str9 = "video/dolby-vision";
                                                        }
                                                        boolean z13 = u34Var.Y;
                                                        if (u34Var.X) {
                                                            i7 = 2;
                                                        } else {
                                                            i7 = 0;
                                                        }
                                                        int i21115 = (z13 ? 1 : 0) | i7;
                                                        te2Var = new te2();
                                                        zK = je4.k(str9);
                                                        Map map7 = p0;
                                                        if (zK) {
                                                            te2Var.E = u34Var.Q;
                                                            te2Var.F = u34Var.S;
                                                            te2Var.G = iB;
                                                        } else if (je4.o(str9)) {
                                                            if (u34Var.s == 0) {
                                                                i11 = u34Var.q;
                                                                i8 = -1;
                                                                if (i11 == -1) {
                                                                    i11 = u34Var.n;
                                                                }
                                                                u34Var.q = i11;
                                                                i12 = u34Var.r;
                                                                if (i12 == -1) {
                                                                    i12 = u34Var.o;
                                                                }
                                                                u34Var.r = i12;
                                                            } else {
                                                                i8 = -1;
                                                            }
                                                            i9 = u34Var.q;
                                                            if (i9 != i8) {
                                                                f2 = -1.0f;
                                                            } else {
                                                                f2 = -1.0f;
                                                            }
                                                            if (u34Var.z) {
                                                                if (u34Var.F != -1.0f) {
                                                                    bArr = null;
                                                                } else {
                                                                    bArr = null;
                                                                }
                                                                int i21116 = u34Var.A;
                                                                int i21117 = u34Var.C;
                                                                int i21118 = u34Var.B;
                                                                int i21119 = u34Var.p;
                                                                sl0Var = new sl0(i21116, i21117, i21118, bArr, i21119, i21119);
                                                            } else {
                                                                sl0Var = null;
                                                            }
                                                            str5 = u34Var.b;
                                                            if (str5 == null) {
                                                                iIntValue = -1;
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            if (u34Var.t == 0) {
                                                                if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                                    iIntValue = 0;
                                                                } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                                    iIntValue = 90;
                                                                } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                                    iIntValue = 180;
                                                                } else {
                                                                    iIntValue = 180;
                                                                }
                                                            }
                                                            te2Var.t = u34Var.n;
                                                            te2Var.u = u34Var.o;
                                                            te2Var.z = f2;
                                                            te2Var.y = iIntValue;
                                                            te2Var.A = u34Var.x;
                                                            te2Var.B = u34Var.y;
                                                            te2Var.C = sl0Var;
                                                        } else if (!"application/x-subrip".equals(str9)) {
                                                            throw b15.a(null, "Unexpected MIME type.");
                                                        }
                                                        str6 = u34Var.b;
                                                        if (str6 != null) {
                                                            te2Var.b = u34Var.b;
                                                        }
                                                        te2Var.a = Integer.toString(i24);
                                                        if (u34Var.a) {
                                                            str7 = "video/webm";
                                                        } else {
                                                            str7 = "video/x-matroska";
                                                        }
                                                        te2Var.l = je4.p(str7);
                                                        te2Var.m = je4.p(str9);
                                                        te2Var.n = i6;
                                                        te2Var.d = u34Var.Z;
                                                        te2Var.e = i21115;
                                                        te2Var.p = list3;
                                                        te2Var.j = str3;
                                                        te2Var.q = u34Var.m;
                                                        u34Var.b0 = te2Var.a();
                                                        ?? r111 = v34Var3.j0;
                                                        int i313 = u34Var.d;
                                                        r11 = u34Var.e;
                                                        u34Var.a0 = r111.u(i313, r11);
                                                        sparseArray2.put(u34Var.d, u34Var);
                                                    } else {
                                                        pair = new Pair("video/3gpp", null);
                                                    }
                                                    str2 = null;
                                                    str9 = (String) pair.first;
                                                    str3 = str2;
                                                    list = (List) pair.second;
                                                    iB = -1;
                                                    i6 = -1;
                                                    list3 = list;
                                                    if (u34Var.P != null) {
                                                        str3 = (String) no2VarB0.x;
                                                        str9 = "video/dolby-vision";
                                                    }
                                                    boolean z14 = u34Var.Y;
                                                    if (u34Var.X) {
                                                        i7 = 2;
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int i211110 = (z14 ? 1 : 0) | i7;
                                                    te2Var = new te2();
                                                    zK = je4.k(str9);
                                                    Map map8 = p0;
                                                    if (zK) {
                                                        te2Var.E = u34Var.Q;
                                                        te2Var.F = u34Var.S;
                                                        te2Var.G = iB;
                                                    } else if (je4.o(str9)) {
                                                        if (u34Var.s == 0) {
                                                            i11 = u34Var.q;
                                                            i8 = -1;
                                                            if (i11 == -1) {
                                                                i11 = u34Var.n;
                                                            }
                                                            u34Var.q = i11;
                                                            i12 = u34Var.r;
                                                            if (i12 == -1) {
                                                                i12 = u34Var.o;
                                                            }
                                                            u34Var.r = i12;
                                                        } else {
                                                            i8 = -1;
                                                        }
                                                        i9 = u34Var.q;
                                                        if (i9 != i8) {
                                                            f2 = -1.0f;
                                                        } else {
                                                            f2 = -1.0f;
                                                        }
                                                        if (u34Var.z) {
                                                            if (u34Var.F != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            int i211111 = u34Var.A;
                                                            int i211112 = u34Var.C;
                                                            int i211113 = u34Var.B;
                                                            int i211114 = u34Var.p;
                                                            sl0Var = new sl0(i211111, i211112, i211113, bArr, i211114, i211114);
                                                        } else {
                                                            sl0Var = null;
                                                        }
                                                        str5 = u34Var.b;
                                                        if (str5 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (u34Var.t == 0) {
                                                            if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                                iIntValue = 0;
                                                            } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                                iIntValue = 90;
                                                            } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                                iIntValue = 180;
                                                            } else {
                                                                iIntValue = 180;
                                                            }
                                                        }
                                                        te2Var.t = u34Var.n;
                                                        te2Var.u = u34Var.o;
                                                        te2Var.z = f2;
                                                        te2Var.y = iIntValue;
                                                        te2Var.A = u34Var.x;
                                                        te2Var.B = u34Var.y;
                                                        te2Var.C = sl0Var;
                                                    } else if (!"application/x-subrip".equals(str9)) {
                                                        throw b15.a(null, "Unexpected MIME type.");
                                                    }
                                                    str6 = u34Var.b;
                                                    if (str6 != null) {
                                                        te2Var.b = u34Var.b;
                                                    }
                                                    te2Var.a = Integer.toString(i24);
                                                    if (u34Var.a) {
                                                        str7 = "video/webm";
                                                    } else {
                                                        str7 = "video/x-matroska";
                                                    }
                                                    te2Var.l = je4.p(str7);
                                                    te2Var.m = je4.p(str9);
                                                    te2Var.n = i6;
                                                    te2Var.d = u34Var.Z;
                                                    te2Var.e = i211110;
                                                    te2Var.p = list3;
                                                    te2Var.j = str3;
                                                    te2Var.q = u34Var.m;
                                                    u34Var.b0 = te2Var.a();
                                                    ?? r112 = v34Var3.j0;
                                                    int i314 = u34Var.d;
                                                    r11 = u34Var.e;
                                                    u34Var.a0 = r112.u(i314, r11);
                                                    sparseArray2.put(u34Var.d, u34Var);
                                                } catch (ArrayIndexOutOfBoundsException unused5) {
                                                    r8 = r11;
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused6) {
                                                r8 = 0;
                                            }
                                            break;
                                        case 8:
                                            byte[] bArr9 = new byte[4];
                                            System.arraycopy(u34Var.a(str8), 0, bArr9, 0, 4);
                                            listO = e33.o(bArr9);
                                            str9 = "application/dvbsubs";
                                            iB = -1;
                                            i6 = -1;
                                            list4 = listO;
                                            str3 = null;
                                            list3 = list4;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z15 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i211115 = (z15 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map9 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211116 = u34Var.A;
                                                    int i211117 = u34Var.C;
                                                    int i211118 = u34Var.B;
                                                    int i211119 = u34Var.p;
                                                    sl0Var = new sl0(i211116, i211117, i211118, bArr, i211119, i211119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i211115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r113 = v34Var3.j0;
                                            int i315 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r113.u(i315, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 10:
                                            ru ruVarA = ru.a(new y05(u34Var.a(u34Var.c)));
                                            ArrayList arrayList3 = ruVarA.a;
                                            u34Var.c0 = ruVarA.b;
                                            str4 = ruVarA.l;
                                            str9 = "video/avc";
                                            list2 = arrayList3;
                                            str3 = str4;
                                            list = list2;
                                            iB = -1;
                                            i6 = -1;
                                            list3 = list;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z16 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i2111110 = (z16 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map10 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111 = u34Var.A;
                                                    int i2111112 = u34Var.C;
                                                    int i2111113 = u34Var.B;
                                                    int i2111114 = u34Var.p;
                                                    sl0Var = new sl0(i2111111, i2111112, i2111113, bArr, i2111114, i2111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i2111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r114 = v34Var3.j0;
                                            int i316 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r114.u(i316, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 11:
                                            listO = e33.o(u34Var.a(str8));
                                            str9 = "application/vobsub";
                                            iB = -1;
                                            i6 = -1;
                                            list4 = listO;
                                            str3 = null;
                                            list3 = list4;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z17 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i2111115 = (z17 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map11 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111116 = u34Var.A;
                                                    int i2111117 = u34Var.C;
                                                    int i2111118 = u34Var.B;
                                                    int i2111119 = u34Var.p;
                                                    sl0Var = new sl0(i2111116, i2111117, i2111118, bArr, i2111119, i2111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i2111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r115 = v34Var3.j0;
                                            int i317 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r115.u(i317, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 12:
                                            str9 = "audio/vnd.dts.hd";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z18 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i21111110 = (z18 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map12 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111 = u34Var.A;
                                                    int i21111112 = u34Var.C;
                                                    int i21111113 = u34Var.B;
                                                    int i21111114 = u34Var.p;
                                                    sl0Var = new sl0(i21111111, i21111112, i21111113, bArr, i21111114, i21111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i21111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r116 = v34Var3.j0;
                                            int i318 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r116.u(i318, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 13:
                                            List listSingletonList2 = Collections.singletonList(u34Var.a(str8));
                                            byte[] bArr10 = u34Var.l;
                                            u0 u0VarZ = q40.z(new be0(bArr10, bArr10.length), false);
                                            u34Var.S = u0VarZ.b;
                                            u34Var.Q = u0VarZ.c;
                                            str9 = "audio/mp4a-latm";
                                            list = listSingletonList2;
                                            str3 = u0VarZ.a;
                                            iB = -1;
                                            i6 = -1;
                                            list3 = list;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z19 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i21111115 = (z19 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map13 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111116 = u34Var.A;
                                                    int i21111117 = u34Var.C;
                                                    int i21111118 = u34Var.B;
                                                    int i21111119 = u34Var.p;
                                                    sl0Var = new sl0(i21111116, i21111117, i21111118, bArr, i21111119, i21111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i21111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r117 = v34Var3.j0;
                                            int i319 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r117.u(i319, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 14:
                                            str9 = "audio/ac3";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z110 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i211111110 = (z110 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map14 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111 = u34Var.A;
                                                    int i211111112 = u34Var.C;
                                                    int i211111113 = u34Var.B;
                                                    int i211111114 = u34Var.p;
                                                    sl0Var = new sl0(i211111111, i211111112, i211111113, bArr, i211111114, i211111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i211111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r118 = v34Var3.j0;
                                            int i3110 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r118.u(i3110, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 15:
                                        case 21:
                                            u34Var.W = true;
                                            str9 = "audio/vnd.dts";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z111 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i211111115 = (z111 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map15 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111116 = u34Var.A;
                                                    int i211111117 = u34Var.C;
                                                    int i211111118 = u34Var.B;
                                                    int i211111119 = u34Var.p;
                                                    sl0Var = new sl0(i211111116, i211111117, i211111118, bArr, i211111119, i211111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i211111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r119 = v34Var3.j0;
                                            int i3111 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r119.u(i3111, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 16:
                                            byte[] bArr11 = u34Var.l;
                                            listSingletonList = bArr11 == null ? null : e33.o(bArr11);
                                            str9 = "video/av01";
                                            listO = listSingletonList;
                                            iB = -1;
                                            i6 = -1;
                                            list4 = listO;
                                            str3 = null;
                                            list3 = list4;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z112 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i2111111110 = (z112 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map16 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111 = u34Var.A;
                                                    int i2111111112 = u34Var.C;
                                                    int i2111111113 = u34Var.B;
                                                    int i2111111114 = u34Var.p;
                                                    sl0Var = new sl0(i2111111111, i2111111112, i2111111113, bArr, i2111111114, i2111111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i2111111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1110 = v34Var3.j0;
                                            int i3112 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1110.u(i3112, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 17:
                                            str9 = "video/x-vnd.on2.vp8";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z113 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i2111111115 = (z113 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map17 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111116 = u34Var.A;
                                                    int i2111111117 = u34Var.C;
                                                    int i2111111118 = u34Var.B;
                                                    int i2111111119 = u34Var.p;
                                                    sl0Var = new sl0(i2111111116, i2111111117, i2111111118, bArr, i2111111119, i2111111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i2111111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1111 = v34Var3.j0;
                                            int i3113 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1111.u(i3113, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 18:
                                            byte[] bArr12 = u34Var.l;
                                            listSingletonList = bArr12 == null ? null : e33.o(bArr12);
                                            str9 = "video/x-vnd.on2.vp9";
                                            listO = listSingletonList;
                                            iB = -1;
                                            i6 = -1;
                                            list4 = listO;
                                            str3 = null;
                                            list3 = list4;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z114 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i21111111110 = (z114 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map18 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111 = u34Var.A;
                                                    int i21111111112 = u34Var.C;
                                                    int i21111111113 = u34Var.B;
                                                    int i21111111114 = u34Var.p;
                                                    sl0Var = new sl0(i21111111111, i21111111112, i21111111113, bArr, i21111111114, i21111111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i21111111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1112 = v34Var3.j0;
                                            int i3114 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1112.u(i3114, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 19:
                                            str9 = "application/pgs";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z115 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i21111111115 = (z115 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map19 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111116 = u34Var.A;
                                                    int i21111111117 = u34Var.C;
                                                    int i21111111118 = u34Var.B;
                                                    int i21111111119 = u34Var.p;
                                                    sl0Var = new sl0(i21111111116, i21111111117, i21111111118, bArr, i21111111119, i21111111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i21111111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1113 = v34Var3.j0;
                                            int i3115 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1113.u(i3115, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 20:
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z116 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i211111111110 = (z116 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map110 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111111 = u34Var.A;
                                                    int i211111111112 = u34Var.C;
                                                    int i211111111113 = u34Var.B;
                                                    int i211111111114 = u34Var.p;
                                                    sl0Var = new sl0(i211111111111, i211111111112, i211111111113, bArr, i211111111114, i211111111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i211111111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1114 = v34Var3.j0;
                                            int i3116 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1114.u(i3116, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 22:
                                            if (u34Var.R == 32) {
                                                str9 = "audio/raw";
                                                iB = 4;
                                            } else {
                                                q40.I("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + u34Var.R + ". Setting mimeType to audio/x-unknown");
                                                str9 = "audio/x-unknown";
                                                iB = -1;
                                            }
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z117 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i211111111115 = (z117 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map111 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111116 = u34Var.A;
                                                    int i211111111117 = u34Var.C;
                                                    int i211111111118 = u34Var.B;
                                                    int i211111111119 = u34Var.p;
                                                    sl0Var = new sl0(i211111111116, i211111111117, i211111111118, bArr, i211111111119, i211111111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i211111111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1115 = v34Var3.j0;
                                            int i3117 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1115.u(i3117, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 23:
                                            int i47 = u34Var.R;
                                            if (i47 == 8) {
                                                str9 = "audio/raw";
                                                iB = 3;
                                            } else if (i47 == 16) {
                                                iB = 268435456;
                                                str9 = "audio/raw";
                                            } else if (i47 == 24) {
                                                iB = 1342177280;
                                                str9 = "audio/raw";
                                            } else if (i47 == 32) {
                                                iB = 1610612736;
                                                str9 = "audio/raw";
                                            } else {
                                                q40.I("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + u34Var.R + ". Setting mimeType to audio/x-unknown");
                                                str9 = "audio/x-unknown";
                                                iB = -1;
                                            }
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z118 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i2111111111110 = (z118 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map112 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111111 = u34Var.A;
                                                    int i2111111111112 = u34Var.C;
                                                    int i2111111111113 = u34Var.B;
                                                    int i2111111111114 = u34Var.p;
                                                    sl0Var = new sl0(i2111111111111, i2111111111112, i2111111111113, bArr, i2111111111114, i2111111111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i2111111111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1116 = v34Var3.j0;
                                            int i3118 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1116.u(i3118, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 24:
                                            int i48 = u34Var.R;
                                            String str12 = sq7.a;
                                            iB = sq7.B(i48, ByteOrder.LITTLE_ENDIAN);
                                            if (iB == 0) {
                                                q40.I("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + u34Var.R + ". Setting mimeType to audio/x-unknown");
                                                str9 = "audio/x-unknown";
                                                iB = -1;
                                            } else {
                                                str9 = "audio/raw";
                                            }
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z119 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i2111111111115 = (z119 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map113 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111116 = u34Var.A;
                                                    int i2111111111117 = u34Var.C;
                                                    int i2111111111118 = u34Var.B;
                                                    int i2111111111119 = u34Var.p;
                                                    sl0Var = new sl0(i2111111111116, i2111111111117, i2111111111118, bArr, i2111111111119, i2111111111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i2111111111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1117 = v34Var3.j0;
                                            int i3119 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1117.u(i3119, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 25:
                                        case 26:
                                            listO = e33.r(l0, u34Var.a(str8));
                                            str9 = "text/x-ssa";
                                            iB = -1;
                                            i6 = -1;
                                            list4 = listO;
                                            str3 = null;
                                            list3 = list4;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z1110 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i21111111111110 = (z1110 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map114 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111111 = u34Var.A;
                                                    int i21111111111112 = u34Var.C;
                                                    int i21111111111113 = u34Var.B;
                                                    int i21111111111114 = u34Var.p;
                                                    sl0Var = new sl0(i21111111111111, i21111111111112, i21111111111113, bArr, i21111111111114, i21111111111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i21111111111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1118 = v34Var3.j0;
                                            int i31110 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1118.u(i31110, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 27:
                                            bs2 bs2VarA = bs2.a(new y05(u34Var.a(u34Var.c)), false, null);
                                            List list6 = bs2VarA.a;
                                            u34Var.c0 = bs2VarA.b;
                                            str4 = bs2VarA.n;
                                            str9 = "video/hevc";
                                            list2 = list6;
                                            str3 = str4;
                                            list = list2;
                                            iB = -1;
                                            i6 = -1;
                                            list3 = list;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z1111 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i21111111111115 = (z1111 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map115 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111116 = u34Var.A;
                                                    int i21111111111117 = u34Var.C;
                                                    int i21111111111118 = u34Var.B;
                                                    int i21111111111119 = u34Var.p;
                                                    sl0Var = new sl0(i21111111111116, i21111111111117, i21111111111118, bArr, i21111111111119, i21111111111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i21111111111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r1119 = v34Var3.j0;
                                            int i31111 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r1119.u(i31111, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 28:
                                            str9 = "text/vtt";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z1112 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i211111111111110 = (z1112 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map116 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111111111 = u34Var.A;
                                                    int i211111111111112 = u34Var.C;
                                                    int i211111111111113 = u34Var.B;
                                                    int i211111111111114 = u34Var.p;
                                                    sl0Var = new sl0(i211111111111111, i211111111111112, i211111111111113, bArr, i211111111111114, i211111111111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i211111111111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r11110 = v34Var3.j0;
                                            int i31112 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r11110.u(i31112, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 29:
                                            str9 = "application/x-subrip";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z1113 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i211111111111115 = (z1113 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map117 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111111116 = u34Var.A;
                                                    int i211111111111117 = u34Var.C;
                                                    int i211111111111118 = u34Var.B;
                                                    int i211111111111119 = u34Var.p;
                                                    sl0Var = new sl0(i211111111111116, i211111111111117, i211111111111118, bArr, i211111111111119, i211111111111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i211111111111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r11111 = v34Var3.j0;
                                            int i31113 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r11111.u(i31113, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 30:
                                            str9 = "video/mpeg2";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z1114 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i2111111111111110 = (z1114 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map118 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111111111 = u34Var.A;
                                                    int i2111111111111112 = u34Var.C;
                                                    int i2111111111111113 = u34Var.B;
                                                    int i2111111111111114 = u34Var.p;
                                                    sl0Var = new sl0(i2111111111111111, i2111111111111112, i2111111111111113, bArr, i2111111111111114, i2111111111111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i2111111111111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r11112 = v34Var3.j0;
                                            int i31114 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r11112.u(i31114, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 31:
                                            str9 = "audio/eac3";
                                            iB = -1;
                                            i6 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z1115 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i2111111111111115 = (z1115 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map119 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111111116 = u34Var.A;
                                                    int i2111111111111117 = u34Var.C;
                                                    int i2111111111111118 = u34Var.B;
                                                    int i2111111111111119 = u34Var.p;
                                                    sl0Var = new sl0(i2111111111111116, i2111111111111117, i2111111111111118, bArr, i2111111111111119, i2111111111111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i2111111111111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r11113 = v34Var3.j0;
                                            int i31115 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r11113.u(i31115, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 32:
                                            listSingletonList = Collections.singletonList(u34Var.a(str8));
                                            str9 = "audio/flac";
                                            listO = listSingletonList;
                                            iB = -1;
                                            i6 = -1;
                                            list4 = listO;
                                            str3 = null;
                                            list3 = list4;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z1116 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i21111111111111110 = (z1116 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map1110 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111111111 = u34Var.A;
                                                    int i21111111111111112 = u34Var.C;
                                                    int i21111111111111113 = u34Var.B;
                                                    int i21111111111111114 = u34Var.p;
                                                    sl0Var = new sl0(i21111111111111111, i21111111111111112, i21111111111111113, bArr, i21111111111111114, i21111111111111114);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i21111111111111110;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r11114 = v34Var3.j0;
                                            int i31116 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r11114.u(i31116, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        case 33:
                                            ArrayList arrayList4 = new ArrayList(3);
                                            arrayList4.add(u34Var.a(u34Var.c));
                                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                            arrayList4.add(byteBufferAllocate.order(byteOrder).putLong(u34Var.T).array());
                                            arrayList4.add(ByteBuffer.allocate(8).order(byteOrder).putLong(u34Var.U).array());
                                            str9 = "audio/opus";
                                            i6 = 5760;
                                            arrayList = arrayList4;
                                            iB = -1;
                                            list4 = arrayList;
                                            str3 = null;
                                            list3 = list4;
                                            if (u34Var.P != null) {
                                                str3 = (String) no2VarB0.x;
                                                str9 = "video/dolby-vision";
                                            }
                                            boolean z1117 = u34Var.Y;
                                            if (u34Var.X) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i21111111111111115 = (z1117 ? 1 : 0) | i7;
                                            te2Var = new te2();
                                            zK = je4.k(str9);
                                            Map map1111 = p0;
                                            if (zK) {
                                                te2Var.E = u34Var.Q;
                                                te2Var.F = u34Var.S;
                                                te2Var.G = iB;
                                            } else if (je4.o(str9)) {
                                                if (u34Var.s == 0) {
                                                    i11 = u34Var.q;
                                                    i8 = -1;
                                                    if (i11 == -1) {
                                                        i11 = u34Var.n;
                                                    }
                                                    u34Var.q = i11;
                                                    i12 = u34Var.r;
                                                    if (i12 == -1) {
                                                        i12 = u34Var.o;
                                                    }
                                                    u34Var.r = i12;
                                                } else {
                                                    i8 = -1;
                                                }
                                                i9 = u34Var.q;
                                                if (i9 != i8) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (u34Var.z) {
                                                    if (u34Var.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111111116 = u34Var.A;
                                                    int i21111111111111117 = u34Var.C;
                                                    int i21111111111111118 = u34Var.B;
                                                    int i21111111111111119 = u34Var.p;
                                                    sl0Var = new sl0(i21111111111111116, i21111111111111117, i21111111111111118, bArr, i21111111111111119, i21111111111111119);
                                                } else {
                                                    sl0Var = null;
                                                }
                                                str5 = u34Var.b;
                                                if (str5 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (u34Var.t == 0) {
                                                    if (Float.compare(u34Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(u34Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(u34Var.w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                te2Var.t = u34Var.n;
                                                te2Var.u = u34Var.o;
                                                te2Var.z = f2;
                                                te2Var.y = iIntValue;
                                                te2Var.A = u34Var.x;
                                                te2Var.B = u34Var.y;
                                                te2Var.C = sl0Var;
                                            } else if (!"application/x-subrip".equals(str9)) {
                                                throw b15.a(null, "Unexpected MIME type.");
                                            }
                                            str6 = u34Var.b;
                                            if (str6 != null) {
                                                te2Var.b = u34Var.b;
                                            }
                                            te2Var.a = Integer.toString(i24);
                                            if (u34Var.a) {
                                                str7 = "video/webm";
                                            } else {
                                                str7 = "video/x-matroska";
                                            }
                                            te2Var.l = je4.p(str7);
                                            te2Var.m = je4.p(str9);
                                            te2Var.n = i6;
                                            te2Var.d = u34Var.Z;
                                            te2Var.e = i21111111111111115;
                                            te2Var.p = list3;
                                            te2Var.j = str3;
                                            te2Var.q = u34Var.m;
                                            u34Var.b0 = te2Var.a();
                                            ?? r11115 = v34Var3.j0;
                                            int i31117 = u34Var.d;
                                            r11 = u34Var.e;
                                            u34Var.a0 = r11115.u(i31117, r11);
                                            sparseArray2.put(u34Var.d, u34Var);
                                            break;
                                        default:
                                            throw b15.a(null, "Unrecognized codec identifier.");
                                    }
                                default:
                                    v34Var3.y = null;
                                    break;
                            }
                        } else if (i23 != 183) {
                            if (i23 == 19899) {
                                int i49 = v34Var3.A;
                                if (i49 != -1) {
                                    long j9 = v34Var3.B;
                                    if (j9 != -1) {
                                        if (i49 == 475249515) {
                                            v34Var3.K = j9;
                                        }
                                    }
                                }
                                throw b15.a(null, "Mandatory element SeekID or SeekPosition not found");
                            }
                            if (i23 == 25152) {
                                v34Var3.h(i23);
                                u34 u34Var2 = v34Var3.y;
                                if (u34Var2.i) {
                                    od7 od7Var = u34Var2.k;
                                    if (od7Var == null) {
                                        throw b15.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    u34Var2.m = new rm1(new qm1[]{new qm1(a90.a, null, "video/webm", od7Var.b)});
                                }
                            } else if (i23 == 28032) {
                                v34Var3.h(i23);
                                u34 u34Var3 = v34Var3.y;
                                if (u34Var3.i && u34Var3.j != null) {
                                    throw b15.a(null, "Combining encryption and compression is not supported");
                                }
                            } else if (i23 == 357149030) {
                                if (v34Var3.t == -9223372036854775807L) {
                                    v34Var3.t = 1000000L;
                                }
                                long j10 = v34Var3.u;
                                if (j10 != -9223372036854775807L) {
                                    v34Var3.v = v34Var3.n(j10);
                                }
                            } else if (i23 == 374648427) {
                                boolean z20 = z3 ? 1 : 0;
                                if (sparseArray2.size() == 0) {
                                    throw b15.a(null, "No valid tracks were found");
                                }
                                boolean z21 = (!v34Var3.d || v34Var3.K == -1) ? true : z20 ? 1 : 0;
                                int i50 = -1;
                                int i51 = -1;
                                int i52 = -1;
                                int i53 = -1;
                                for (int i54 = z20 ? 1 : 0; i54 < sparseArray2.size(); i54++) {
                                    u34 u34Var4 = (u34) sparseArray2.valueAt(i54);
                                    int i55 = u34Var4.e;
                                    if (i55 == 2) {
                                        if (u34Var4.Y) {
                                            i50 = u34Var4.d;
                                        }
                                        if (i51 == -1) {
                                            i51 = u34Var4.d;
                                        }
                                    } else if (i55 == 1) {
                                        if (u34Var4.Y) {
                                            i52 = u34Var4.d;
                                        }
                                        if (i53 == -1) {
                                            i53 = u34Var4.d;
                                        }
                                    }
                                    if (z21) {
                                        u34Var4.a0.getClass();
                                        if (!u34Var4.W) {
                                            pd7 pd7Var = u34Var4.a0;
                                            ue2 ue2Var = u34Var4.b0;
                                            ue2Var.getClass();
                                            pd7Var.g(ue2Var);
                                        }
                                    }
                                }
                                if (i50 != -1) {
                                    v34Var3.I = i50;
                                } else if (i51 != -1) {
                                    v34Var3.I = i51;
                                } else if (i52 != -1) {
                                    v34Var3.I = i52;
                                } else if (i53 != -1) {
                                    v34Var3.I = i53;
                                } else {
                                    v34Var3.I = sparseArray2.size() > 0 ? ((u34) sparseArray2.valueAt(z20 ? 1 : 0)).d : -1;
                                }
                                if (z21) {
                                    v34Var3.k();
                                }
                            } else if (i23 == 475249515 && !v34Var3.z) {
                                int i56 = z3 ? 1 : 0;
                                while (true) {
                                    if (i56 < sparseArray.size()) {
                                        if (((List) sparseArray.valueAt(i56)).isEmpty()) {
                                            i56++;
                                        } else if (v34Var3.v != -9223372036854775807L) {
                                            for (int i57 = z3 ? 1 : 0; i57 < sparseArray.size(); i57++) {
                                                Collections.sort((List) sparseArray.valueAt(i57));
                                            }
                                            v34Var3.j0.v(new t34(sparseArray, v34Var3.v, v34Var3.I, v34Var3.s, v34Var3.r));
                                        }
                                    }
                                    v34Var3.j0.v(new tu(v34Var3.v));
                                }
                                v34Var3.z = z4;
                                v34Var3.D = z3;
                                int i58 = z3 ? 1 : 0;
                                while (i58 < sparseArray2.size()) {
                                    u34 u34Var5 = (u34) sparseArray2.valueAt(i58);
                                    long j11 = v34Var3.v;
                                    long j12 = v34Var3.s;
                                    long j13 = v34Var3.r;
                                    boolean z22 = z3;
                                    int i59 = z4;
                                    if (u34Var5.e != 2 || (list5 = (List) sparseArray.get(u34Var5.d)) == null || list5.isEmpty()) {
                                        i14 = i58;
                                    } else {
                                        if (list5.isEmpty()) {
                                            i14 = i58;
                                        } else {
                                            i14 = i58;
                                            int iMin = Math.min(list5.size(), 20);
                                            double d = 0.0d;
                                            int i60 = z22 ? 1 : 0;
                                            int i61 = -1;
                                            while (i60 < iMin) {
                                                s34 s34Var = (s34) list5.get(i60);
                                                long j14 = j12;
                                                long j15 = s34Var.x;
                                                long j16 = s34Var.z;
                                                long j17 = s34Var.y;
                                                if (j15 > 10000000) {
                                                    if (i61 == -1) {
                                                        j2 = ((s34) list5.get(i61 == (true ? 1 : 0) ? 1 : 0)).x;
                                                    }
                                                    if (j2 != -9223372036854775807L) {
                                                        ue2 ue2Var2 = u34Var5.b0;
                                                        ue2Var2.getClass();
                                                        jd4Var = ue2Var2.l;
                                                        ua7Var = new ua7(j2);
                                                        if (jd4Var == null) {
                                                            fd4[] fd4VarArr = new fd4[i59];
                                                            fd4VarArr[z22 ? 1 : 0] = ua7Var;
                                                            jd4VarA = new jd4(fd4VarArr);
                                                        } else {
                                                            fd4[] fd4VarArr2 = new fd4[i59];
                                                            fd4VarArr2[z22 ? 1 : 0] = ua7Var;
                                                            jd4VarA = jd4Var.a(fd4VarArr2);
                                                        }
                                                        te2 te2VarA = u34Var5.b0.a();
                                                        te2VarA.k = jd4VarA;
                                                        u34Var5.b0 = new ue2(te2VarA);
                                                    }
                                                } else {
                                                    if (i60 < list5.size() - 1) {
                                                        s34 s34Var2 = (s34) list5.get(i60 + 1);
                                                        j3 = (s34Var2.y + s34Var2.z) - (j17 + j16);
                                                        j4 = s34Var2.x - j15;
                                                    } else {
                                                        j3 = (j14 + j13) - (j17 + j16);
                                                        j4 = j11 - j15;
                                                    }
                                                    if (j4 > 0) {
                                                        double d2 = j3 / j4;
                                                        if (d2 > d) {
                                                            d = d2;
                                                            i61 = i60;
                                                        }
                                                    }
                                                    i60++;
                                                    j12 = j14;
                                                }
                                            }
                                            if (i61 == -1) {
                                                j2 = ((s34) list5.get(i61 == (true ? 1 : 0) ? 1 : 0)).x;
                                            }
                                            if (j2 != -9223372036854775807L) {
                                                ue2 ue2Var3 = u34Var5.b0;
                                                ue2Var3.getClass();
                                                jd4Var = ue2Var3.l;
                                                ua7Var = new ua7(j2);
                                                if (jd4Var == null) {
                                                    fd4[] fd4VarArr3 = new fd4[i59];
                                                    fd4VarArr3[z22 ? 1 : 0] = ua7Var;
                                                    jd4VarA = new jd4(fd4VarArr3);
                                                } else {
                                                    fd4[] fd4VarArr4 = new fd4[i59];
                                                    fd4VarArr4[z22 ? 1 : 0] = ua7Var;
                                                    jd4VarA = jd4Var.a(fd4VarArr4);
                                                }
                                                te2 te2VarA2 = u34Var5.b0.a();
                                                te2VarA2.k = jd4VarA;
                                                u34Var5.b0 = new ue2(te2VarA2);
                                            }
                                        }
                                        j2 = -9223372036854775807L;
                                        if (j2 != -9223372036854775807L) {
                                            ue2 ue2Var4 = u34Var5.b0;
                                            ue2Var4.getClass();
                                            jd4Var = ue2Var4.l;
                                            ua7Var = new ua7(j2);
                                            if (jd4Var == null) {
                                                fd4[] fd4VarArr5 = new fd4[i59];
                                                fd4VarArr5[z22 ? 1 : 0] = ua7Var;
                                                jd4VarA = new jd4(fd4VarArr5);
                                            } else {
                                                fd4[] fd4VarArr6 = new fd4[i59];
                                                fd4VarArr6[z22 ? 1 : 0] = ua7Var;
                                                jd4VarA = jd4Var.a(fd4VarArr6);
                                            }
                                            te2 te2VarA3 = u34Var5.b0.a();
                                            te2VarA3.k = jd4VarA;
                                            u34Var5.b0 = new ue2(te2VarA3);
                                        }
                                    }
                                    if (!u34Var5.W) {
                                        u34Var5.a0.getClass();
                                        pd7 pd7Var2 = u34Var5.a0;
                                        ue2 ue2Var5 = u34Var5.b0;
                                        ue2Var5.getClass();
                                        pd7Var2.g(ue2Var5);
                                    }
                                    i58 = i14 + 1;
                                    z3 = z22 ? 1 : 0;
                                    z4 = true;
                                }
                                v34Var3.k();
                                i5 = z3 ? 1 : 0;
                                r6 = r11;
                            }
                        } else if (!v34Var3.z) {
                            v34Var3.g(i23);
                            if (v34Var3.E != -9223372036854775807L && (i13 = v34Var3.F) != -1 && v34Var3.G != -1) {
                                List arrayList5 = (List) sparseArray.get(i13);
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                    sparseArray.put(v34Var3.F, arrayList5);
                                }
                                arrayList5.add(new s34(v34Var3.E, v34Var3.s + v34Var3.G, v34Var3.H));
                            }
                        }
                        i5 = 0;
                        r6 = r11;
                    } else if (v34Var3.O != 2) {
                        i5 = 0;
                        r6 = r11;
                    } else {
                        u34 u34Var6 = (u34) sparseArray2.get(v34Var3.U);
                        u34Var6.a0.getClass();
                        if (v34Var3.Z > 0 && "A_OPUS".equals(u34Var6.c)) {
                            y05 y05Var3 = v34Var3.p;
                            byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(v34Var3.Z).array();
                            y05Var3.getClass();
                            y05Var3.L(bArrArray, bArrArray.length);
                        }
                        int i62 = 0;
                        int i63 = 0;
                        while (i62 < v34Var3.S) {
                            int i64 = v34Var3.T[i62];
                            i62++;
                            i63 = (i63 == (true ? 1 : 0) ? 1 : 0) + i64;
                        }
                        int i65 = 0;
                        int i66 = i63;
                        while (i65 < v34Var3.S) {
                            long j18 = v34Var3.P + ((long) ((u34Var6.f * i65) / 1000));
                            int i67 = v34Var3.W;
                            if (i65 == 0 && !v34Var3.Y) {
                                i67 |= 1;
                            }
                            int i68 = v34Var3.T[i65];
                            int i69 = i66 - i68;
                            v34Var3.i(u34Var6, j18, i67, i68, i69);
                            i65++;
                            i66 = i69;
                        }
                        i5 = 0;
                        v34Var3.O = 0;
                        r6 = i66;
                    }
                    r5 = b12Var;
                    r3 = r6;
                    i2 = i5;
                }
                z5 = true;
                r1 = r5;
                r2 = r3;
                r4 = i2;
            }
            if (z5) {
                long position2 = r1.getPosition();
                v34Var = this;
                if (v34Var.J) {
                    v34Var.L = position2;
                    ka2Var.b = v34Var.K;
                    v34Var.J = r4;
                    return 1;
                }
                z2 = true;
                r2 = v34Var.z;
                if (r2 != 0 && (j = v34Var.L) != -1) {
                    ka2Var.b = j;
                    v34Var.L = -1L;
                    return 1;
                }
            } else {
                z2 = true;
                v34Var = this;
            }
            z4 = z2;
            z3 = false;
        }
        if (z5) {
            return 0;
        }
        int i70 = 0;
        while (true) {
            SparseArray sparseArray3 = v34Var.c;
            if (i70 >= sparseArray3.size()) {
                return -1;
            }
            u34 u34Var7 = (u34) sparseArray3.valueAt(i70);
            u34Var7.a0.getClass();
            cg7 cg7Var = u34Var7.V;
            if (cg7Var != null) {
                cg7Var.a(u34Var7.a0, u34Var7.k);
            }
            i70++;
        }
    }

    public final boolean c(b12 b12Var) {
        sw swVar = new sw(21, (byte) 0);
        y05 y05Var = (y05) swVar.z;
        q81 q81Var = (q81) b12Var;
        long j = q81Var.z;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        q81Var.h(y05Var.a, 0, 4, false);
        swVar.y = 4;
        for (long jC = y05Var.C(); jC != 440786851; jC = ((long) (y05Var.a[0] & 255)) | ((jC << 8) & (-256))) {
            int i2 = swVar.y + 1;
            swVar.y = i2;
            if (i2 == i) {
                return false;
            }
            q81Var.h(y05Var.a, 0, 1, false);
        }
        long jB = swVar.B(q81Var);
        long j3 = swVar.y;
        if (jB != Long.MIN_VALUE && (j == -1 || j3 + jB < j)) {
            while (true) {
                long j4 = swVar.y;
                long j5 = j3 + jB;
                if (j4 < j5) {
                    if (swVar.B(q81Var) == Long.MIN_VALUE) {
                        break;
                    }
                    long jB2 = swVar.B(q81Var);
                    if (jB2 < 0 || jB2 > 2147483647L) {
                        break;
                    }
                    if (jB2 != 0) {
                        int i3 = (int) jB2;
                        q81Var.a(i3, false);
                        swVar.y += i3;
                    }
                } else if (j4 == j5) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d(long j, long j2) {
        this.M = -9223372036854775807L;
        this.O = 0;
        m81 m81Var = this.a;
        m81Var.e = 0;
        m81Var.b.clear();
        gs7 gs7Var = m81Var.c;
        gs7Var.a = 0;
        gs7Var.b = 0;
        gs7 gs7Var2 = this.b;
        gs7Var2.a = 0;
        gs7Var2.b = 0;
        m();
        this.D = false;
        this.E = -9223372036854775807L;
        this.F = -1;
        this.G = -1L;
        this.H = -1L;
        if (!this.z) {
            this.C.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return;
            }
            cg7 cg7Var = ((u34) sparseArray.valueAt(i)).V;
            if (cg7Var != null) {
                cg7Var.b = false;
                cg7Var.c = 0;
            }
            i++;
        }
    }

    public final void f(c12 c12Var) {
        if (this.e) {
            c12Var = new cj2(c12Var, this.f);
        }
        this.j0 = c12Var;
    }

    public final void g(int i) throws b15 {
        if (this.D) {
            return;
        }
        throw b15.a(null, "Element " + i + " must be in a Cues");
    }

    public final void h(int i) throws b15 {
        if (this.y != null) {
            return;
        }
        throw b15.a(null, "Element " + i + " must be in a TrackEntry");
    }

    public final void i(u34 u34Var, long j, int i, int i2, int i3) {
        byte[] bArrJ;
        int i4;
        int i5;
        cg7 cg7Var = u34Var.V;
        if (cg7Var != null) {
            cg7Var.b(u34Var.a0, j, i, i2, i3, u34Var.k);
        } else {
            if ("S_TEXT/UTF8".equals(u34Var.c) || "S_TEXT/ASS".equals(u34Var.c) || "S_TEXT/SSA".equals(u34Var.c) || "S_TEXT/WEBVTT".equals(u34Var.c)) {
                if (this.S > 1) {
                    q40.I("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.Q;
                    if (j2 == -9223372036854775807L) {
                        q40.I("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = u34Var.c;
                        y05 y05Var = this.m;
                        byte[] bArr = y05Var.a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                bArrJ = j(j2, "%01d:%02d:%02d:%02d", 10000L);
                                i4 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrJ = j(j2, "%02d:%02d:%02d.%03d", 1000L);
                                i4 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrJ = j(j2, "%02d:%02d:%02d,%03d", 1000L);
                                i4 = 19;
                                break;
                            default:
                                a66.i();
                                return;
                        }
                        System.arraycopy(bArrJ, 0, bArr, i4, bArrJ.length);
                        for (int i6 = y05Var.b; i6 < y05Var.c; i6++) {
                            if (y05Var.a[i6] == 0) {
                                y05Var.M(i6);
                                u34Var.a0.e(y05Var.c, y05Var);
                                i5 = i2 + y05Var.c;
                            }
                        }
                        u34Var.a0.e(y05Var.c, y05Var);
                        i5 = i2 + y05Var.c;
                    }
                }
                i5 = i2;
            } else {
                i5 = i2;
            }
            if ((i & 268435456) != 0) {
                int i7 = this.S;
                y05 y05Var2 = this.p;
                if (i7 > 1) {
                    y05Var2.K(0);
                } else {
                    int i8 = y05Var2.c;
                    u34Var.a0.b(y05Var2, i8, 2);
                    i5 += i8;
                }
            }
            u34Var.a0.a(j, i, i5, i3, u34Var.k);
        }
        this.N = true;
    }

    public final void k() {
        if (!this.x) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                c12 c12Var = this.j0;
                c12Var.getClass();
                c12Var.o();
                this.x = false;
                return;
            }
            if (((u34) sparseArray.valueAt(i)).W) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void l(b12 b12Var, int i) {
        y05 y05Var = this.i;
        if (y05Var.c >= i) {
            return;
        }
        byte[] bArr = y05Var.a;
        if (bArr.length < i) {
            y05Var.c(Math.max(bArr.length * 2, i));
        }
        byte[] bArr2 = y05Var.a;
        int i2 = y05Var.c;
        b12Var.readFully(bArr2, i2, i - i2);
        y05Var.M(i);
    }

    public final void m() {
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = false;
        this.e0 = false;
        this.f0 = false;
        this.g0 = 0;
        this.h0 = (byte) 0;
        this.i0 = false;
        this.l.K(0);
    }

    public final long n(long j) throws b15 {
        long j2 = this.t;
        if (j2 == -9223372036854775807L) {
            throw b15.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        String str = sq7.a;
        return sq7.W(j, j2, 1000L, RoundingMode.DOWN);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01df */
    public final int o(b12 b12Var, u34 u34Var, int i, boolean z) throws b15 {
        int iF;
        int iF2;
        int i2;
        boolean z2;
        int i3;
        if ("S_TEXT/UTF8".equals(u34Var.c)) {
            p(b12Var, k0, i);
            int i4 = this.b0;
            m();
            return i4;
        }
        if ("S_TEXT/ASS".equals(u34Var.c) || "S_TEXT/SSA".equals(u34Var.c)) {
            p(b12Var, m0, i);
            int i5 = this.b0;
            m();
            return i5;
        }
        if ("S_TEXT/WEBVTT".equals(u34Var.c)) {
            p(b12Var, n0, i);
            int i6 = this.b0;
            m();
            return i6;
        }
        int i7 = 2;
        if (u34Var.W) {
            u34Var.b0.getClass();
            y05 y05Var = new y05(i);
            if (b12Var.h(y05Var.a, 0, i, true)) {
                b12Var.r();
                if (pb6.v(y05Var.i()) == 1 && y05Var.a() >= 10) {
                    byte[] bArr = new byte[10];
                    y05Var.k(bArr, 0, 10);
                    y05Var.N(0);
                    int iT = pb6.t(bArr);
                    if (iT > 0 && y05Var.a() >= iT + 4) {
                        y05Var.O(iT);
                        if (pb6.v(y05Var.m()) == 2) {
                            te2 te2VarA = u34Var.b0.a();
                            te2VarA.m = je4.p("audio/vnd.dts.hd");
                            u34Var.b0 = new ue2(te2VarA);
                        }
                    }
                }
            }
            u34Var.a0.g(u34Var.b0);
            u34Var.W = false;
            k();
        }
        pd7 pd7Var = u34Var.a0;
        boolean z3 = this.d0;
        y05 y05Var2 = this.l;
        if (!z3) {
            boolean z4 = u34Var.i;
            y05 y05Var3 = this.i;
            if (z4) {
                this.W &= -1073741825;
                if (!this.e0) {
                    b12Var.readFully(y05Var3.a, 0, 1);
                    this.a0++;
                    byte b = y05Var3.a[0];
                    if ((b & 128) == 128) {
                        throw b15.a(null, "Extension bit is set in signal byte");
                    }
                    this.h0 = b;
                    this.e0 = true;
                }
                byte b2 = this.h0;
                if ((b2 & 1) != 1) {
                    i2 = 2;
                } else {
                    boolean z5 = (b2 & 2) == 2;
                    this.W |= 1073741824;
                    if (!this.i0) {
                        y05 y05Var4 = this.n;
                        b12Var.readFully(y05Var4.a, 0, 8);
                        this.a0 += 8;
                        this.i0 = true;
                        y05Var3.a[0] = (byte) ((z5 ? 128 : 0) | 8);
                        y05Var3.N(0);
                        pd7Var.b(y05Var3, 1, 1);
                        this.b0++;
                        y05Var4.N(0);
                        pd7Var.b(y05Var4, 8, 1);
                        this.b0 += 8;
                    }
                    if (z5) {
                        if (!this.f0) {
                            b12Var.readFully(y05Var3.a, 0, 1);
                            this.a0++;
                            y05Var3.N(0);
                            this.g0 = y05Var3.A();
                            this.f0 = true;
                        }
                        int i8 = this.g0 * 4;
                        y05Var3.K(i8);
                        b12Var.readFully(y05Var3.a, 0, i8);
                        this.a0 += i8;
                        short s = (short) ((this.g0 / 2) + 1);
                        int i9 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.q;
                        if (byteBuffer == null || byteBuffer.capacity() < i9) {
                            this.q = ByteBuffer.allocate(i9);
                        }
                        this.q.position(0);
                        this.q.putShort(s);
                        int i10 = 0;
                        int i11 = 0;
                        while (true) {
                            i3 = this.g0;
                            if (i10 >= i3) {
                                break;
                            }
                            int iE = y05Var3.E();
                            int i12 = i10 % 2;
                            int i13 = i7;
                            ByteBuffer byteBuffer2 = this.q;
                            if (i12 == 0) {
                                byteBuffer2.putShort((short) (iE - i11));
                            } else {
                                byteBuffer2.putInt(iE - i11);
                            }
                            i10++;
                            i11 = iE;
                            i7 = i13;
                        }
                        i2 = i7;
                        int i14 = (i - this.a0) - i11;
                        int i15 = i3 % 2;
                        ByteBuffer byteBuffer3 = this.q;
                        if (i15 == 1) {
                            byteBuffer3.putInt(i14);
                        } else {
                            byteBuffer3.putShort((short) i14);
                            this.q.putInt(0);
                        }
                        byte[] bArrArray = this.q.array();
                        y05 y05Var5 = this.o;
                        y05Var5.L(bArrArray, i9);
                        pd7Var.b(y05Var5, i9, 1);
                        this.b0 += i9;
                    } else {
                        i2 = 2;
                    }
                }
            } else {
                i2 = 2;
                byte[] bArr2 = u34Var.j;
                if (bArr2 != null) {
                    y05Var2.L(bArr2, bArr2.length);
                }
            }
            if ("A_OPUS".equals(u34Var.c)) {
                z2 = z;
            } else {
                z2 = u34Var.g > 0;
            }
            if (z2) {
                this.W |= 268435456;
                this.p.K(0);
                int i16 = (y05Var2.c + i) - this.a0;
                y05Var3.K(4);
                byte[] bArr3 = y05Var3.a;
                bArr3[0] = (byte) ((i16 >> 24) & 255);
                bArr3[1] = (byte) ((i16 >> 16) & 255);
                bArr3[i2] = (byte) ((i16 >> 8) & 255);
                bArr3[3] = (byte) (i16 & 255);
                pd7Var.b(y05Var3, 4, i2);
                this.b0 += 4;
            }
            this.d0 = true;
        }
        int i17 = i + y05Var2.c;
        if (!"V_MPEG4/ISO/AVC".equals(u34Var.c) && !"V_MPEGH/ISO/HEVC".equals(u34Var.c)) {
            if (u34Var.V != null) {
                t78.s(y05Var2.c == 0);
                u34Var.V.c(b12Var);
            }
            while (true) {
                int i18 = this.a0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int iA = y05Var2.a();
                if (iA > 0) {
                    iF2 = Math.min(i19, iA);
                    pd7Var.e(iF2, y05Var2);
                } else {
                    iF2 = pd7Var.f(b12Var, i19, false);
                }
                this.a0 += iF2;
                this.b0 += iF2;
            }
        } else {
            y05 y05Var6 = this.h;
            byte[] bArr4 = y05Var6.a;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i20 = u34Var.c0;
            int i21 = 4 - i20;
            while (this.a0 < i17) {
                int i22 = this.c0;
                if (i22 == 0) {
                    int iMin = Math.min(i20, y05Var2.a());
                    b12Var.readFully(bArr4, i21 + iMin, i20 - iMin);
                    if (iMin > 0) {
                        y05Var2.k(bArr4, i21, iMin);
                    }
                    this.a0 += i20;
                    y05Var6.N(0);
                    this.c0 = y05Var6.E();
                    y05 y05Var7 = this.g;
                    y05Var7.N(0);
                    pd7Var.e(4, y05Var7);
                    this.b0 += 4;
                } else {
                    int iA2 = y05Var2.a();
                    if (iA2 > 0) {
                        iF = Math.min(i22, iA2);
                        pd7Var.e(iF, y05Var2);
                    } else {
                        iF = pd7Var.f(b12Var, i22, false);
                    }
                    this.a0 += iF;
                    this.b0 += iF;
                    this.c0 -= iF;
                }
            }
        }
        if ("A_VORBIS".equals(u34Var.c)) {
            y05 y05Var8 = this.j;
            y05Var8.N(0);
            pd7Var.e(4, y05Var8);
            this.b0 += 4;
        }
        int i23 = this.b0;
        m();
        return i23;
    }

    public final void p(b12 b12Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        y05 y05Var = this.m;
        byte[] bArr2 = y05Var.a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i);
            y05Var.getClass();
            y05Var.L(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        b12Var.readFully(y05Var.a, bArr.length, i);
        y05Var.N(0);
        y05Var.M(length);
    }

    public final void a() {
    }
}
