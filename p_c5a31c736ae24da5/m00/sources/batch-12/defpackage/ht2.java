package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ht2 implements c15 {
    public final et2 x;
    public final at2 y;
    public static final Pattern z = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern A = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");
    public static final Pattern B = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");
    public static final Pattern C = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");
    public static final Pattern D = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");
    public static final Pattern E = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern F = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");
    public static final Pattern G = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    public static final Pattern H = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern I = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern J = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern K = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern L = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern M = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern N = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");
    public static final Pattern O = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern P = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern Q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern R = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern S = a("CAN-SKIP-DATERANGES");
    public static final Pattern T = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern U = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern V = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern W = a("CAN-BLOCK-RELOAD");
    public static final Pattern X = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern Y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern Z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern a0 = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern b0 = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern c0 = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern d0 = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern e0 = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern f0 = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern g0 = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern h0 = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern i0 = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");
    public static final Pattern j0 = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");
    public static final Pattern k0 = Pattern.compile("URI=\"((?:.|\f)+?)\"");
    public static final Pattern l0 = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern m0 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern n0 = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern o0 = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");
    public static final Pattern p0 = Pattern.compile("NAME=\"((?:.|\f)+?)\"");
    public static final Pattern q0 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");
    public static final Pattern r0 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");
    public static final Pattern s0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern t0 = a("AUTOSELECT");
    public static final Pattern u0 = a("DEFAULT");
    public static final Pattern v0 = a("FORCED");
    public static final Pattern w0 = a("INDEPENDENT");
    public static final Pattern x0 = a("GAP");
    public static final Pattern y0 = a("PRECISE");
    public static final Pattern z0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");
    public static final Pattern A0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");
    public static final Pattern B0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");
    public static final Pattern C0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");
    public static final Pattern D0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern E0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");
    public static final Pattern F0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern G0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");
    public static final Pattern H0 = a("END-ON-NEXT");
    public static final Pattern I0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");
    public static final Pattern J0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");
    public static final Pattern K0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern L0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");
    public static final Pattern M0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");
    public static final Pattern N0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");
    public static final Pattern O0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");
    public static final Pattern P0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");
    public static final Pattern Q0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");
    public static final Pattern R0 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");
    public static final Pattern S0 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");
    public static final Pattern T0 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");
    public static final Pattern U0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    public static final Pattern V0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public ht2(et2 et2Var, at2 at2Var) {
        this.x = et2Var;
        this.y = at2Var;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static rm1 b(String str, qm1[] qm1VarArr) {
        qm1[] qm1VarArr2 = new qm1[qm1VarArr.length];
        for (int i = 0; i < qm1VarArr.length; i++) {
            qm1 qm1Var = qm1VarArr[i];
            qm1VarArr2[i] = new qm1(qm1Var.y, qm1Var.z, qm1Var.A, null);
        }
        return new rm1(str, true, qm1VarArr2);
    }

    public static qm1 c(String str, String str2, HashMap map) throws b15 {
        String strI = i(str, j0, "1", map);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = k0;
        if (zEquals) {
            String strJ = j(str, pattern, map);
            return new qm1(a90.d, null, "video/mp4", Base64.decode(strJ.substring(strJ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = a90.d;
            String str3 = sq7.a;
            return new qm1(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strI)) {
            return null;
        }
        String strJ2 = j(str, pattern, map);
        byte[] bArrDecode = Base64.decode(strJ2.substring(strJ2.indexOf(44)), 0);
        UUID uuid2 = a90.e;
        return new qm1(uuid2, null, "video/mp4", bj2.c(uuid2, null, bArrDecode));
    }

    /* JADX WARN: Code duplicated, block: B:274:0x07a4 */
    /* JADX WARN: Code duplicated, block: B:344:0x08f3 */
    /* JADX WARN: Code duplicated, block: B:353:0x090f */
    /* JADX WARN: Code duplicated, block: B:368:0x096a */
    /* JADX WARN: Code duplicated, block: B:662:0x0ef3 */
    /* JADX WARN: Code duplicated, block: B:664:0x0f0c */
    /* JADX WARN: Code duplicated, block: B:667:0x0f26 */
    /* JADX WARN: Code duplicated, block: B:668:0x0f29 */
    /* JADX WARN: Code duplicated, block: B:720:0x108a */
    /* JADX WARN: Multi-variable type inference failed */
    public static at2 d(et2 et2Var, at2 at2Var, n21 n21Var, String str) throws gt2, b15 {
        us2 us2Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        TreeMap treeMap;
        String str2;
        String str3;
        xs2 xs2Var;
        int i;
        LinkedHashMap linkedHashMap;
        int i2;
        int i3;
        rm1 rm1Var;
        int i4;
        ArrayList arrayList3;
        String str4;
        xs2 xs2Var2;
        String str5;
        int i5;
        rm1 rm1VarB;
        xs2 xs2Var3;
        long j;
        String str6;
        String str7;
        Matcher matcher;
        byte b;
        int i6;
        byte b2;
        long j2;
        rm1 rm1Var2;
        et2Var = et2Var;
        at2Var = at2Var;
        boolean z2 = ((ft2) et2Var).c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        zs2 zs2Var = new zs2(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap2 = new TreeMap();
        String str8 = "";
        boolean z3 = z2;
        String strI = "";
        long j3 = -9223372036854775807L;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long jO = 0;
        long j7 = 0;
        long jLongValue = 0;
        long j8 = 0;
        long j9 = -1;
        vs2 vs2Var = null;
        String str9 = null;
        rm1 rm1VarB2 = null;
        String str10 = null;
        rm1 rm1Var3 = null;
        int i7 = 0;
        int i8 = 1;
        boolean z4 = false;
        boolean z5 = false;
        int i9 = 0;
        xs2 xs2Var4 = null;
        int i10 = 0;
        String strJ = null;
        int i11 = 0;
        boolean z6 = false;
        int i12 = 0;
        long j10 = -9223372036854775807L;
        long j11 = -9223372036854775807L;
        long j12 = 0;
        boolean zF = false;
        while (true) {
            zs2 zs2Var2 = zs2Var;
            if (!n21Var.w()) {
                vs2 vs2Var2 = vs2Var;
                ArrayList arrayList8 = arrayList4;
                ArrayList arrayList9 = arrayList6;
                ArrayList arrayList10 = arrayList7;
                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                HashMap map3 = new HashMap();
                int i13 = i11;
                while (i13 < arrayList9.size()) {
                    ArrayList arrayList11 = arrayList9;
                    ws2 ws2Var = (ws2) arrayList11.get(i13);
                    long size = ws2Var.b;
                    if (size == -1) {
                        size = (j12 + ((long) arrayList8.size())) - (arrayList5.isEmpty() ? 1L : 0L);
                    }
                    int size2 = ws2Var.c;
                    if (size2 == -1 && j11 != -9223372036854775807L) {
                        size2 = (arrayList5.isEmpty() ? ((xs2) sn2.m(arrayList8)).J : arrayList5).size() - 1;
                    }
                    Uri uri = ws2Var.a;
                    map3.put(uri, new ws2(uri, size, size2));
                    i13++;
                    arrayList9 = arrayList11;
                }
                if (vs2Var2 != null) {
                    arrayList5.add(vs2Var2);
                }
                ArrayList arrayList12 = new ArrayList();
                Iterator it = linkedHashMap3.values().iterator();
                while (it.hasNext()) {
                    ts2 ts2Var = (ts2) it.next();
                    Uri uri2 = ts2Var.d;
                    if ((uri2 != null || ts2Var.c == null) && (uri2 == null || ts2Var.c != null)) {
                        us2Var = null;
                    } else {
                        long j13 = ts2Var.e;
                        if (j13 != -9223372036854775807L) {
                            String str11 = ts2Var.a;
                            Uri uri3 = ts2Var.c;
                            long j14 = ts2Var.f;
                            long j15 = ts2Var.g;
                            long j16 = ts2Var.h;
                            ArrayList arrayList13 = ts2Var.i;
                            boolean z7 = ts2Var.j;
                            long j17 = ts2Var.k;
                            long j18 = ts2Var.l;
                            ArrayList arrayList14 = ts2Var.m;
                            ArrayList arrayList15 = ts2Var.n;
                            ArrayList arrayList16 = new ArrayList(ts2Var.b.values());
                            Boolean bool = ts2Var.o;
                            boolean z8 = bool == null || bool.booleanValue();
                            String str12 = ts2Var.p;
                            String str13 = str12 != null ? str12 : "POINT";
                            String str14 = ts2Var.q;
                            us2Var = new us2(str11, uri3, uri2, j13, j14, j15, j16, arrayList13, z7, j17, j18, arrayList14, arrayList15, arrayList16, z8, str13, str14 != null ? str14 : "HIGHLIGHT", ts2Var.r, ts2Var.s, ts2Var.t);
                        } else {
                            us2Var = null;
                        }
                    }
                    if (us2Var != null) {
                        arrayList12.add(us2Var);
                    }
                    it = it;
                    map3 = map3;
                    arrayList8 = arrayList8;
                }
                HashMap map4 = map3;
                ArrayList arrayList17 = arrayList8;
                long j19 = (jO == 0 && at2Var != null && at2Var.p) ? at2Var.h : jO;
                return new at2(i7, str, arrayList10, j3, zF, j19, z5, i9, j12, i8, j10, j11, z3, z4, j19 != 0, rm1VarB2, arrayList17, arrayList5, zs2Var2, map4, arrayList12);
            }
            String strA = n21Var.A();
            vs2 vs2Var3 = vs2Var;
            if (strA.startsWith("#EXT")) {
                arrayList7.add(strA);
            }
            if (strA.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strJ2 = j(strA, Q, map);
                if ("VOD".equals(strJ2)) {
                    i7 = 1;
                } else if ("EVENT".equals(strJ2)) {
                    i7 = 2;
                }
            } else if (strA.equals("#EXT-X-I-FRAMES-ONLY")) {
                zs2Var = zs2Var2;
                vs2Var = vs2Var3;
                z6 = true;
            } else if (strA.startsWith("#EXT-X-START")) {
                long j20 = (long) (Double.parseDouble(j(strA, c0, Collections.EMPTY_MAP)) * 1000000.0d);
                zF = f(strA, y0);
                j3 = j20;
            } else if (strA.startsWith("#EXT-X-SERVER-CONTROL")) {
                double dG = g(strA, R, -9.223372036854776E18d);
                long j21 = dG == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG * 1000000.0d);
                boolean zF2 = f(strA, S);
                double dG2 = g(strA, U, -9.223372036854776E18d);
                long j22 = dG2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG2 * 1000000.0d);
                double dG3 = g(strA, V, -9.223372036854776E18d);
                vs2Var = vs2Var3;
                zs2Var = new zs2(j21, zF2, j22, dG3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG3 * 1000000.0d), f(strA, W));
            } else if (strA.startsWith("#EXT-X-PART-INF")) {
                j11 = (long) (Double.parseDouble(j(strA, O, Collections.EMPTY_MAP)) * 1000000.0d);
            } else {
                boolean zStartsWith = strA.startsWith("#EXT-X-MAP");
                Pattern pattern = e0;
                ArrayList arrayList18 = arrayList7;
                HashMap map5 = map2;
                Pattern pattern2 = k0;
                if (zStartsWith) {
                    String strJ3 = j(strA, pattern2, map);
                    String strI2 = i(strA, pattern, null, map);
                    if (strI2 != null) {
                        String str15 = sq7.a;
                        String[] strArrSplit = strI2.split("@", -1);
                        j9 = Long.parseLong(strArrSplit[i11]);
                        if (strArrSplit.length > 1) {
                            j4 = Long.parseLong(strArrSplit[1]);
                        }
                    }
                    long j23 = j9;
                    long j24 = j23 == -1 ? 0L : j4;
                    if (strJ != null && str10 == null) {
                        throw b15.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                    }
                    xs2 xs2Var5 = new xs2(j24, j23, strJ3, strJ, str10);
                    String str16 = str10;
                    if (j23 != -1) {
                        j24 += j23;
                    }
                    j4 = j24;
                    xs2Var4 = xs2Var5;
                    j9 = -1;
                    zs2Var = zs2Var2;
                    vs2Var = vs2Var3;
                    arrayList7 = arrayList18;
                    map2 = map5;
                    str10 = str16;
                } else {
                    LinkedHashMap linkedHashMap4 = linkedHashMap2;
                    String str17 = str10;
                    if (strA.startsWith("#EXT-X-TARGETDURATION")) {
                        j10 = ((long) Integer.parseInt(j(strA, L, Collections.EMPTY_MAP))) * 1000000;
                    } else if (strA.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        j6 = Long.parseLong(j(strA, X, Collections.EMPTY_MAP));
                        j12 = j6;
                    } else if (strA.startsWith("#EXT-X-VERSION")) {
                        i8 = Integer.parseInt(j(strA, P, Collections.EMPTY_MAP));
                    } else {
                        if (strA.startsWith("#EXT-X-DEFINE")) {
                            String strI3 = i(strA, A0, null, map);
                            if (strI3 != null) {
                                String str18 = (String) et2Var.l.get(strI3);
                                if (str18 != null) {
                                    map.put(strI3, str18);
                                }
                            } else {
                                map.put(j(strA, p0, map), j(strA, z0, map));
                            }
                        } else if (strA.startsWith("#EXTINF")) {
                            jLongValue = new BigDecimal(j(strA, Y, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
                            strI = i(strA, Z, str8, map);
                        } else {
                            if (strA.startsWith("#EXT-X-SKIP")) {
                                int i14 = Integer.parseInt(j(strA, T, Collections.EMPTY_MAP));
                                t78.s((at2Var == null || !arrayList4.isEmpty()) ? i11 : 1);
                                String str19 = sq7.a;
                                long j25 = at2Var.k;
                                e33 e33Var = at2Var.r;
                                int i15 = (int) (j12 - j25);
                                int i16 = i14 + i15;
                                if (i15 < 0 || i16 > e33Var.size()) {
                                    throw new gt2();
                                }
                                long j26 = j7;
                                str10 = str17;
                                long j27 = j5;
                                while (i15 < i16) {
                                    xs2 xs2Var6 = (xs2) e33Var.get(i15);
                                    if (j12 != at2Var.k) {
                                        int i17 = (at2Var.j - i9) + ((ys2) xs2Var6).A;
                                        e33 e33Var2 = xs2Var6.J;
                                        ArrayList arrayList19 = new ArrayList();
                                        long j28 = j27;
                                        int i18 = i11;
                                        while (i18 < e33Var2.size()) {
                                            vs2 vs2Var4 = (vs2) e33Var2.get(i18);
                                            arrayList19.add(new vs2(((ys2) vs2Var4).x, ((ys2) vs2Var4).y, ((ys2) vs2Var4).z, i17, j28, ((ys2) vs2Var4).C, ((ys2) vs2Var4).D, ((ys2) vs2Var4).E, ((ys2) vs2Var4).F, ((ys2) vs2Var4).G, ((ys2) vs2Var4).H, vs2Var4.I, vs2Var4.J));
                                            j28 += ((ys2) vs2Var4).z;
                                            i18++;
                                            i16 = i16;
                                        }
                                        i2 = i16;
                                        xs2Var6 = new xs2(((ys2) xs2Var6).x, ((ys2) xs2Var6).y, xs2Var6.I, ((ys2) xs2Var6).z, i17, j27, ((ys2) xs2Var6).C, ((ys2) xs2Var6).D, ((ys2) xs2Var6).E, ((ys2) xs2Var6).F, ((ys2) xs2Var6).G, ((ys2) xs2Var6).H, arrayList19);
                                    } else {
                                        i2 = i16;
                                    }
                                    arrayList4.add(xs2Var6);
                                    long j29 = ((ys2) xs2Var6).z;
                                    String str20 = ((ys2) xs2Var6).E;
                                    long j30 = j27 + j29;
                                    long j31 = ((ys2) xs2Var6).G;
                                    if (j31 != -1) {
                                        j4 = ((ys2) xs2Var6).F + j31;
                                    }
                                    int i19 = ((ys2) xs2Var6).A;
                                    xs2 xs2Var7 = ((ys2) xs2Var6).y;
                                    rm1 rm1Var4 = ((ys2) xs2Var6).C;
                                    String str21 = ((ys2) xs2Var6).D;
                                    if (str20 == null || !str20.equals(Long.toHexString(j6))) {
                                        str10 = str20;
                                    }
                                    j6++;
                                    i15++;
                                    i10 = i19;
                                    xs2Var4 = xs2Var7;
                                    strJ = str21;
                                    rm1Var3 = rm1Var4;
                                    i16 = i2;
                                    j26 = j30;
                                    j27 = j26;
                                    at2Var = at2Var;
                                }
                                et2Var = et2Var;
                                at2Var = at2Var;
                                j5 = j27;
                                j7 = j26;
                            } else if (strA.startsWith("#EXT-X-KEY")) {
                                String strJ4 = j(strA, h0, map);
                                String strI4 = i(strA, i0, "identity", map);
                                if ("NONE".equals(strJ4)) {
                                    treeMap2.clear();
                                    str10 = null;
                                } else {
                                    String strI5 = i(strA, l0, null, map);
                                    if ("identity".equals(strI4)) {
                                        if ("AES-128".equals(strJ4)) {
                                            strJ = j(strA, pattern2, map);
                                            str10 = strI5;
                                        }
                                        et2Var = et2Var;
                                        at2Var = at2Var;
                                    } else {
                                        if (str9 == null) {
                                            str9 = ("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs";
                                        }
                                        qm1 qm1VarC = c(strA, strI4, map);
                                        if (qm1VarC != null) {
                                            treeMap2.put(strI4, qm1VarC);
                                            str10 = strI5;
                                        }
                                        strJ = null;
                                        et2Var = et2Var;
                                        at2Var = at2Var;
                                    }
                                    str10 = strI5;
                                    strJ = null;
                                    et2Var = et2Var;
                                    at2Var = at2Var;
                                }
                                rm1Var3 = null;
                                strJ = null;
                                et2Var = et2Var;
                                at2Var = at2Var;
                            } else {
                                if (strA.startsWith("#EXT-X-BYTERANGE")) {
                                    String strJ5 = j(strA, d0, map);
                                    String str22 = sq7.a;
                                    String[] strArrSplit2 = strJ5.split("@", -1);
                                    j9 = Long.parseLong(strArrSplit2[i11]);
                                    if (strArrSplit2.length > 1) {
                                        j4 = Long.parseLong(strArrSplit2[1]);
                                    }
                                } else if (strA.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                    i9 = Integer.parseInt(strA.substring(strA.indexOf(58) + 1));
                                    et2Var = et2Var;
                                    at2Var = at2Var;
                                    zs2Var = zs2Var2;
                                    vs2Var = vs2Var3;
                                    arrayList7 = arrayList18;
                                    map2 = map5;
                                    str10 = str17;
                                    linkedHashMap2 = linkedHashMap4;
                                    z5 = true;
                                } else if (strA.equals("#EXT-X-DISCONTINUITY")) {
                                    i10++;
                                } else if (strA.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                    if (jO == 0) {
                                        jO = sq7.O(sq7.R(strA.substring(strA.indexOf(58) + 1))) - j5;
                                    }
                                } else if (strA.equals("#EXT-X-GAP")) {
                                    et2Var = et2Var;
                                    at2Var = at2Var;
                                    zs2Var = zs2Var2;
                                    vs2Var = vs2Var3;
                                    arrayList7 = arrayList18;
                                    map2 = map5;
                                    str10 = str17;
                                    linkedHashMap2 = linkedHashMap4;
                                    i12 = 1;
                                } else if (strA.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                    et2Var = et2Var;
                                    at2Var = at2Var;
                                    zs2Var = zs2Var2;
                                    vs2Var = vs2Var3;
                                    arrayList7 = arrayList18;
                                    map2 = map5;
                                    str10 = str17;
                                    linkedHashMap2 = linkedHashMap4;
                                    z3 = true;
                                } else if (strA.equals("#EXT-X-ENDLIST")) {
                                    et2Var = et2Var;
                                    at2Var = at2Var;
                                    zs2Var = zs2Var2;
                                    vs2Var = vs2Var3;
                                    arrayList7 = arrayList18;
                                    map2 = map5;
                                    str10 = str17;
                                    linkedHashMap2 = linkedHashMap4;
                                    z4 = true;
                                } else if (strA.startsWith("#EXT-X-RENDITION-REPORT")) {
                                    long jH = h(strA, a0);
                                    Matcher matcher2 = b0.matcher(strA);
                                    if (matcher2.find()) {
                                        String strGroup = matcher2.group(1);
                                        strGroup.getClass();
                                        i3 = Integer.parseInt(strGroup);
                                    } else {
                                        i3 = -1;
                                    }
                                    arrayList6.add(new ws2(Uri.parse(eo7.N(str, j(strA, pattern2, map))), jH, i3));
                                } else if (strA.startsWith("#EXT-X-PRELOAD-HINT")) {
                                    if (vs2Var3 == null && "PART".equals(j(strA, n0, map))) {
                                        String strJ6 = j(strA, pattern2, map);
                                        long jH2 = h(strA, f0);
                                        long jH3 = h(strA, g0);
                                        String hexString = strJ == null ? null : str17 != null ? str17 : Long.toHexString(j6);
                                        if (rm1Var3 != null || treeMap2.isEmpty()) {
                                            rm1Var = rm1Var3;
                                        } else {
                                            qm1[] qm1VarArr = (qm1[]) treeMap2.values().toArray(new qm1[i11]);
                                            rm1 rm1Var5 = new rm1(str9, true, qm1VarArr);
                                            if (rm1VarB2 == null) {
                                                rm1VarB2 = b(str9, qm1VarArr);
                                            }
                                            rm1Var = rm1Var5;
                                        }
                                        vs2Var = (jH2 == -1 || jH3 != -1) ? new vs2(strJ6, xs2Var4, 0L, i10, j7, rm1Var, strJ, hexString, jH2 != -1 ? jH2 : 0L, jH3, false, false, true) : vs2Var3;
                                        et2Var = et2Var;
                                        at2Var = at2Var;
                                        rm1Var3 = rm1Var;
                                        zs2Var = zs2Var2;
                                        arrayList7 = arrayList18;
                                        map2 = map5;
                                        str10 = str17;
                                        linkedHashMap2 = linkedHashMap4;
                                        i11 = 0;
                                    }
                                } else if (strA.startsWith("#EXT-X-PART")) {
                                    String hexString2 = strJ == null ? null : str17 != null ? str17 : Long.toHexString(j6);
                                    String strJ7 = j(strA, pattern2, map);
                                    long j32 = (long) (Double.parseDouble(j(strA, M, Collections.EMPTY_MAP)) * 1000000.0d);
                                    boolean zF3 = f(strA, w0) | (z3 && arrayList5.isEmpty());
                                    boolean zF4 = f(strA, x0);
                                    String strI6 = i(strA, pattern, null, map);
                                    if (strI6 != null) {
                                        String str23 = sq7.a;
                                        String[] strArrSplit3 = strI6.split("@", -1);
                                        long j33 = Long.parseLong(strArrSplit3[0]);
                                        if (strArrSplit3.length > 1) {
                                            j8 = Long.parseLong(strArrSplit3[1]);
                                        }
                                        j2 = j33;
                                    } else {
                                        j2 = -1;
                                    }
                                    long j34 = j2 == -1 ? 0L : j8;
                                    if (rm1Var3 != null || treeMap2.isEmpty()) {
                                        rm1Var2 = rm1Var3;
                                    } else {
                                        qm1[] qm1VarArr2 = (qm1[]) treeMap2.values().toArray(new qm1[0]);
                                        rm1 rm1Var6 = new rm1(str9, true, qm1VarArr2);
                                        if (rm1VarB2 == null) {
                                            rm1VarB2 = b(str9, qm1VarArr2);
                                        }
                                        rm1Var2 = rm1Var6;
                                    }
                                    vs2 vs2Var5 = new vs2(strJ7, xs2Var4, j32, i10, j7, rm1Var2, strJ, hexString2, j34, j2, zF4, zF3, false);
                                    xs2 xs2Var8 = xs2Var4;
                                    int i20 = i10;
                                    arrayList5.add(vs2Var5);
                                    j7 += j32;
                                    if (j2 != -1) {
                                        j34 += j2;
                                    }
                                    j8 = j34;
                                    at2Var = at2Var;
                                    i10 = i20;
                                    xs2Var4 = xs2Var8;
                                    rm1Var3 = rm1Var2;
                                    zs2Var = zs2Var2;
                                    vs2Var = vs2Var3;
                                    arrayList7 = arrayList18;
                                    map2 = map5;
                                    str10 = str17;
                                    linkedHashMap2 = linkedHashMap4;
                                    i11 = 0;
                                    et2Var = et2Var;
                                } else {
                                    xs2 xs2Var9 = xs2Var4;
                                    int i21 = i10;
                                    if (strA.startsWith("#EXT-X-DATERANGE") && i(strA, C0, str8, map).equals("com.apple.hls.interstitial")) {
                                        String strJ8 = j(strA, B0, map);
                                        String strI7 = i(strA, I0, null, map);
                                        Uri uri4 = strI7 != null ? Uri.parse(strI7) : null;
                                        String strI8 = i(strA, J0, null, map);
                                        Uri uri5 = strI8 != null ? Uri.parse(strI8) : null;
                                        String strI9 = i(strA, D0, null, map);
                                        long jO2 = strI9 != null ? sq7.O(sq7.R(strI9)) : -9223372036854775807L;
                                        String strI10 = i(strA, F0, null, map);
                                        long jO3 = strI10 != null ? sq7.O(sq7.R(strI10)) : -9223372036854775807L;
                                        ArrayList arrayList20 = new ArrayList();
                                        i4 = i21;
                                        String strI11 = i(strA, E0, null, map);
                                        if (strI11 != null) {
                                            String str24 = sq7.a;
                                            String[] strArrSplit4 = strI11.split(",", -1);
                                            int length = strArrSplit4.length;
                                            int i22 = 0;
                                            while (i22 < length) {
                                                int i23 = i22;
                                                String strTrim = strArrSplit4[i22].trim();
                                                strTrim.getClass();
                                                switch (strTrim.hashCode()) {
                                                    case 79491:
                                                        i6 = length;
                                                        if (strTrim.equals("PRE")) {
                                                            b2 = 0;
                                                        } else {
                                                            b2 = -1;
                                                        }
                                                        break;
                                                    case 2430593:
                                                        i6 = length;
                                                        if (strTrim.equals("ONCE")) {
                                                            b2 = 1;
                                                        } else {
                                                            b2 = -1;
                                                        }
                                                        break;
                                                    case 2461856:
                                                        i6 = length;
                                                        if (strTrim.equals("POST")) {
                                                            b2 = 2;
                                                        } else {
                                                            b2 = -1;
                                                        }
                                                        break;
                                                    default:
                                                        i6 = length;
                                                        b2 = -1;
                                                        break;
                                                }
                                                switch (b2) {
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                        arrayList20.add(strTrim);
                                                        break;
                                                }
                                                i22 = i23 + 1;
                                                length = i6;
                                            }
                                        }
                                        xs2Var = xs2Var9;
                                        String str25 = str8;
                                        double dG4 = g(strA, N, -1.0d);
                                        long j35 = dG4 >= 0.0d ? (long) (dG4 * 1000000.0d) : -9223372036854775807L;
                                        double dG5 = g(strA, G0, -1.0d);
                                        long j36 = dG5 >= 0.0d ? (long) (dG5 * 1000000.0d) : -9223372036854775807L;
                                        boolean zF5 = f(strA, H0);
                                        str3 = str25;
                                        ArrayList arrayList21 = arrayList6;
                                        double dG6 = g(strA, K0, Double.MIN_VALUE);
                                        long j37 = dG6 != Double.MIN_VALUE ? (long) (dG6 * 1000000.0d) : -9223372036854775807L;
                                        ArrayList arrayList22 = arrayList21;
                                        double dG7 = g(strA, L0, -1.0d);
                                        long j38 = dG7 >= 0.0d ? (long) (dG7 * 1000000.0d) : -9223372036854775807L;
                                        ArrayList arrayList23 = new ArrayList();
                                        String strI12 = i(strA, M0, null, map);
                                        if (strI12 != null) {
                                            String str26 = sq7.a;
                                            String[] strArrSplit5 = strI12.split(",", -1);
                                            int length2 = strArrSplit5.length;
                                            int i24 = 0;
                                            while (i24 < length2) {
                                                int i25 = i24;
                                                String strTrim2 = strArrSplit5[i24].trim();
                                                strTrim2.getClass();
                                                ArrayList arrayList24 = arrayList22;
                                                if (strTrim2.equals("IN") || strTrim2.equals("OUT")) {
                                                    arrayList23.add(strTrim2);
                                                }
                                                i24 = i25 + 1;
                                                arrayList22 = arrayList24;
                                            }
                                        }
                                        arrayList2 = arrayList22;
                                        ArrayList arrayList25 = new ArrayList();
                                        String strI13 = i(strA, N0, null, map);
                                        if (strI13 != null) {
                                            String str27 = sq7.a;
                                            String[] strArrSplit6 = strI13.split(",", -1);
                                            int length3 = strArrSplit6.length;
                                            int i26 = 0;
                                            while (i26 < length3) {
                                                String strTrim3 = strArrSplit6[i26].trim();
                                                strTrim3.getClass();
                                                String[] strArr = strArrSplit6;
                                                if (strTrim3.equals("JUMP") || strTrim3.equals("SKIP")) {
                                                    arrayList25.add(strTrim3);
                                                }
                                                i26++;
                                                strArrSplit6 = strArr;
                                            }
                                        }
                                        String strI14 = i(strA, O0, null, map);
                                        Boolean boolValueOf = strI14 != null ? Boolean.valueOf(!strI14.equals("NO")) : null;
                                        String strI15 = i(strA, P0, null, map);
                                        if (strI15 != null) {
                                            str6 = "RANGE";
                                            if (!strI15.equals("RANGE")) {
                                                str6 = "POINT";
                                                if (!strI15.equals(str6)) {
                                                    str6 = null;
                                                }
                                            }
                                        } else {
                                            str6 = null;
                                        }
                                        String strI16 = i(strA, Q0, null, map);
                                        if (strI16 != null) {
                                            str7 = "PRIMARY";
                                            if (!strI16.equals("PRIMARY")) {
                                                str7 = "HIGHLIGHT";
                                                if (!strI16.equals(str7)) {
                                                    str7 = null;
                                                }
                                            }
                                        } else {
                                            str7 = null;
                                        }
                                        treeMap = treeMap2;
                                        str4 = str9;
                                        double dG8 = g(strA, R0, -1.0d);
                                        long j39 = dG8 >= 0.0d ? (long) (dG8 * 1000000.0d) : -9223372036854775807L;
                                        double dG9 = g(strA, S0, -1.0d);
                                        long j40 = dG9 >= 0.0d ? (long) (dG9 * 1000000.0d) : -9223372036854775807L;
                                        String strI17 = i(strA, T0, null, map);
                                        ArrayList arrayList26 = new ArrayList();
                                        String strSubstring = strA.substring(17);
                                        Matcher matcher3 = V0.matcher(strSubstring);
                                        while (matcher3.find()) {
                                            String strGroup2 = matcher3.group();
                                            strGroup2.getClass();
                                            switch (strGroup2.hashCode()) {
                                                case -2136701954:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-SNAP=")) {
                                                        b = 0;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case -1843050726:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-CONTENT-MAY-VARY=")) {
                                                        b = 1;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case -148960310:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-PLAYOUT-LIMIT=")) {
                                                        b = 2;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case -36345757:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-TIMELINE-STYLE=")) {
                                                        b = 3;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case 397239341:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-ASSET-LIST=")) {
                                                        b = 4;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case 850193465:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-TIMELINE-OCCUPIES=")) {
                                                        b = 5;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case 1065650400:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-SKIP-CONTROL-DURATION=")) {
                                                        b = 6;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case 1274498945:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-SKIP-CONTROL-OFFSET=")) {
                                                        b = 7;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case 1472528844:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-RESTRICT=")) {
                                                        b = 8;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case 1748487807:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-RESUME-OFFSET=")) {
                                                        b = 9;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case 1814205923:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-ASSET-URI=")) {
                                                        b = 10;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                case 2080546752:
                                                    matcher = matcher3;
                                                    if (strGroup2.equals("X-SKIP-CONTROL-LABEL-ID=")) {
                                                        b = 11;
                                                    } else {
                                                        b = -1;
                                                    }
                                                    break;
                                                default:
                                                    matcher = matcher3;
                                                    b = -1;
                                                    break;
                                            }
                                            switch (b) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case 8:
                                                case 9:
                                                case 10:
                                                case 11:
                                                    str6 = str6;
                                                    str7 = str7;
                                                    break;
                                                default:
                                                    String strSubstring2 = strGroup2.substring(0, strGroup2.length() - 1);
                                                    String strConcat = strSubstring2.concat("=");
                                                    int length4 = strConcat.length() + strSubstring.indexOf(strConcat);
                                                    String strSubstring3 = strSubstring.substring(length4, (strSubstring.length() == length4 + 1 ? 1 : 2) + length4);
                                                    arrayList26.add(strSubstring3.startsWith("\"") ? new ss2(strSubstring2, 0, j(strSubstring, Pattern.compile(strSubstring2.concat("=\"((?:.|\f)+?)\"")), map)) : (strSubstring3.equals("0x") || strSubstring3.equals("0X")) ? new ss2(strSubstring2, 1, j(strSubstring, Pattern.compile(strSubstring2.concat("=(0[xX][A-F0-9]+)")), map)) : new ss2(strSubstring2, Double.parseDouble(j(strSubstring, Pattern.compile(strSubstring2.concat("=([\\d\\.]+)\\b")), Collections.EMPTY_MAP))));
                                                    break;
                                            }
                                            str6 = str6;
                                            matcher3 = matcher;
                                            strI17 = strI17;
                                            str7 = str7;
                                            arrayList4 = arrayList4;
                                        }
                                        arrayList3 = arrayList4;
                                        String str28 = strI17;
                                        String str29 = str6;
                                        String str30 = str7;
                                        linkedHashMap = linkedHashMap4;
                                        ts2 ts2Var2 = linkedHashMap.containsKey(strJ8) ? (ts2) linkedHashMap.get(strJ8) : new ts2(strJ8);
                                        if (uri4 == null) {
                                            ts2Var2.getClass();
                                        } else {
                                            Uri uri6 = ts2Var2.c;
                                            if (uri6 != null) {
                                                t78.k(uri6.equals(uri4), "Can't change assetUri from %s to %s", ts2Var2.c, uri4);
                                            }
                                            ts2Var2.c = uri4;
                                        }
                                        if (uri5 != null) {
                                            Uri uri7 = ts2Var2.d;
                                            if (uri7 != null) {
                                                t78.k(uri7.equals(uri5), "Can't change assetListUri from %s to %s", ts2Var2.d, uri5);
                                            }
                                            ts2Var2.d = uri5;
                                        }
                                        if (jO2 != -9223372036854775807L) {
                                            long j41 = ts2Var2.e;
                                            if (j41 != -9223372036854775807L) {
                                                t78.i(j41 == jO2, "Can't change startDateUnixUs from %s to %s", j41, jO2);
                                            }
                                            ts2Var2.e = jO2;
                                        }
                                        if (jO3 != -9223372036854775807L) {
                                            long j42 = ts2Var2.f;
                                            if (j42 != -9223372036854775807L) {
                                                t78.i(j42 == jO3, "Can't change endDateUnixUs from %s to %s", j42, jO3);
                                            }
                                            ts2Var2.f = jO3;
                                        }
                                        if (j35 != -9223372036854775807L) {
                                            long j43 = ts2Var2.g;
                                            if (j43 != -9223372036854775807L) {
                                                t78.i(j43 == j35, "Can't change durationUs from %s to %s", j43, j35);
                                            }
                                            ts2Var2.g = j35;
                                        }
                                        if (j36 != -9223372036854775807L) {
                                            long j44 = ts2Var2.h;
                                            if (j44 != -9223372036854775807L) {
                                                t78.i(j44 == j36, "Can't change plannedDurationUs from %s to %s", j44, j36);
                                            }
                                            ts2Var2.h = j36;
                                        }
                                        if (arrayList20.isEmpty()) {
                                            str6 = str29;
                                        } else {
                                            if (ts2Var2.i.isEmpty()) {
                                                str6 = str29;
                                            } else {
                                                boolean zEquals = ts2Var2.i.equals(arrayList20);
                                                StringBuilder sb = new StringBuilder("Can't change cue from ");
                                                ArrayList arrayList27 = ts2Var2.i;
                                                StringBuilder sb2 = new StringBuilder();
                                                Iterator it2 = arrayList27.iterator();
                                                if (it2.hasNext()) {
                                                    Object next = it2.next();
                                                    while (true) {
                                                        sb2.append((CharSequence) next);
                                                        if (it2.hasNext()) {
                                                            sb2.append((CharSequence) ", ");
                                                            next = it2.next();
                                                        }
                                                    }
                                                }
                                                sb.append(sb2.toString());
                                                sb.append(" to ");
                                                StringBuilder sb3 = new StringBuilder();
                                                Iterator it3 = arrayList20.iterator();
                                                if (it3.hasNext()) {
                                                    while (true) {
                                                        sb3.append((CharSequence) it3.next());
                                                        if (it3.hasNext()) {
                                                            sb3.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb.append(sb3.toString());
                                                t78.f(sb.toString(), zEquals);
                                            }
                                            ts2Var2.i = arrayList20;
                                        }
                                        if (zF5) {
                                            ts2Var2.j = true;
                                        }
                                        if (j37 != -9223372036854775807L) {
                                            long j45 = ts2Var2.k;
                                            if (j45 != -9223372036854775807L) {
                                                t78.i(j45 == j37, "Can't change resumeOffsetUs from %s to %s", j45, j37);
                                            }
                                            ts2Var2.k = j37;
                                        }
                                        if (j38 != -9223372036854775807L) {
                                            long j46 = ts2Var2.l;
                                            if (j46 != -9223372036854775807L) {
                                                t78.i(j46 == j38, "Can't change playoutLimitUs from %s to %s", j46, j38);
                                            }
                                            ts2Var2.l = j38;
                                        }
                                        if (!arrayList23.isEmpty()) {
                                            if (!ts2Var2.m.isEmpty()) {
                                                boolean zEquals2 = ts2Var2.m.equals(arrayList23);
                                                StringBuilder sb4 = new StringBuilder("Can't change snapTypes from ");
                                                ArrayList arrayList28 = ts2Var2.m;
                                                StringBuilder sb5 = new StringBuilder();
                                                Iterator it4 = arrayList28.iterator();
                                                if (it4.hasNext()) {
                                                    while (true) {
                                                        sb5.append((CharSequence) it4.next());
                                                        if (it4.hasNext()) {
                                                            sb5.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb4.append(sb5.toString());
                                                sb4.append(" to ");
                                                StringBuilder sb6 = new StringBuilder();
                                                Iterator it5 = arrayList23.iterator();
                                                if (it5.hasNext()) {
                                                    while (true) {
                                                        sb6.append((CharSequence) it5.next());
                                                        if (it5.hasNext()) {
                                                            sb6.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb4.append(sb6.toString());
                                                t78.f(sb4.toString(), zEquals2);
                                            }
                                            ts2Var2.m = arrayList23;
                                        }
                                        if (!arrayList25.isEmpty()) {
                                            if (!ts2Var2.n.isEmpty()) {
                                                boolean zEquals3 = ts2Var2.n.equals(arrayList25);
                                                StringBuilder sb7 = new StringBuilder("Can't change restrictions from ");
                                                ArrayList arrayList29 = ts2Var2.n;
                                                StringBuilder sb8 = new StringBuilder();
                                                Iterator it6 = arrayList29.iterator();
                                                if (it6.hasNext()) {
                                                    while (true) {
                                                        sb8.append((CharSequence) it6.next());
                                                        if (it6.hasNext()) {
                                                            sb8.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb7.append(sb8.toString());
                                                sb7.append(" to ");
                                                StringBuilder sb9 = new StringBuilder();
                                                Iterator it7 = arrayList25.iterator();
                                                if (it7.hasNext()) {
                                                    while (true) {
                                                        sb9.append((CharSequence) it7.next());
                                                        if (it7.hasNext()) {
                                                            sb9.append((CharSequence) ", ");
                                                        }
                                                    }
                                                }
                                                sb7.append(sb9.toString());
                                                t78.f(sb7.toString(), zEquals3);
                                            }
                                            ts2Var2.n = arrayList25;
                                        }
                                        HashMap map6 = ts2Var2.b;
                                        if (!arrayList26.isEmpty()) {
                                            for (int i27 = 0; i27 < arrayList26.size(); i27++) {
                                                ss2 ss2Var = (ss2) arrayList26.get(i27);
                                                String str31 = ss2Var.a;
                                                ss2 ss2Var2 = (ss2) map6.get(str31);
                                                if (ss2Var2 != null) {
                                                    boolean zEquals4 = ss2Var2.equals(ss2Var);
                                                    Object[] objArr = {str31, ss2Var2.d, Double.valueOf(ss2Var2.c), ss2Var.d, Double.valueOf(ss2Var.c)};
                                                    if (!zEquals4) {
                                                        p70.s(to.y("Can't change %s from %s %s to %s %s", objArr));
                                                        return null;
                                                    }
                                                }
                                                map6.put(str31, ss2Var);
                                            }
                                        }
                                        if (boolValueOf != null) {
                                            Boolean bool2 = ts2Var2.o;
                                            if (bool2 != null) {
                                                t78.k(bool2.equals(boolValueOf), "Can't change contentMayVary from %s to %s", ts2Var2.o, boolValueOf);
                                            }
                                            ts2Var2.o = boolValueOf;
                                        }
                                        if (str6 != null) {
                                            String str32 = ts2Var2.p;
                                            String str33 = str6;
                                            if (str32 != null) {
                                                t78.k(str32.equals(str33), "Can't change timelineOccupies from %s to %s", ts2Var2.p, str33);
                                            }
                                            ts2Var2.p = str33;
                                        }
                                        if (str30 != null) {
                                            String str34 = ts2Var2.q;
                                            if (str34 != null) {
                                                t78.k(str34.equals(str30), "Can't change timelineStyle from %s to %s", ts2Var2.q, str30);
                                            }
                                            ts2Var2.q = str30;
                                        }
                                        if (j39 != -9223372036854775807L) {
                                            long j47 = ts2Var2.r;
                                            if (j47 != -9223372036854775807L) {
                                                t78.i(j47 == j39, "Can't change skipControlOffsetUs from %s to %s", j47, j39);
                                            }
                                            ts2Var2.r = j39;
                                        }
                                        if (j40 != -9223372036854775807L) {
                                            long j48 = ts2Var2.s;
                                            if (j48 != -9223372036854775807L) {
                                                t78.i(j48 == j40, "Can't change skipControlDurationUs from %s to %s", j48, j40);
                                            }
                                            ts2Var2.s = j40;
                                        }
                                        if (str28 != null) {
                                            String str35 = ts2Var2.t;
                                            if (str35 != null) {
                                                t78.k(str35.equals(str28), "Can't change skipControlLabelId from %s to %s", ts2Var2.t, str28);
                                            }
                                            ts2Var2.t = str28;
                                        }
                                        linkedHashMap.put(strJ8, ts2Var2);
                                    } else {
                                        i4 = i21;
                                        arrayList3 = arrayList4;
                                        arrayList5 = arrayList5;
                                        arrayList2 = arrayList6;
                                        treeMap = treeMap2;
                                        str4 = str9;
                                        xs2Var = xs2Var9;
                                        str3 = str8;
                                        linkedHashMap = linkedHashMap4;
                                        if (!strA.startsWith("#")) {
                                            String hexString3 = strJ == null ? null : str17 != null ? str17 : Long.toHexString(j6);
                                            long j49 = j6 + 1;
                                            String strK = k(strA, map);
                                            map2 = map5;
                                            xs2 xs2Var10 = (xs2) map2.get(strK);
                                            if (j9 == -1) {
                                                xs2Var2 = xs2Var10;
                                                j4 = 0;
                                            } else if (z6 && xs2Var == null && xs2Var10 == null) {
                                                xs2 xs2Var11 = new xs2(0L, j4, strK, null, null);
                                                map2.put(strK, xs2Var11);
                                                xs2Var2 = xs2Var11;
                                            } else {
                                                xs2Var2 = xs2Var10;
                                                j4 = j4;
                                            }
                                            if (rm1Var3 != null || treeMap.isEmpty()) {
                                                str5 = str4;
                                                i5 = 0;
                                            } else {
                                                i5 = 0;
                                                qm1[] qm1VarArr3 = (qm1[]) treeMap.values().toArray(new qm1[0]);
                                                str5 = str4;
                                                rm1 rm1Var7 = new rm1(str5, true, qm1VarArr3);
                                                if (rm1VarB2 == null) {
                                                    rm1VarB = b(str5, qm1VarArr3);
                                                    rm1Var3 = rm1Var7;
                                                } else {
                                                    rm1Var3 = rm1Var7;
                                                }
                                                if (xs2Var != null) {
                                                    xs2Var3 = xs2Var;
                                                } else {
                                                    xs2Var3 = xs2Var2;
                                                }
                                                long j50 = j5;
                                                rm1 rm1Var8 = rm1Var3;
                                                j = j4;
                                                long j51 = jLongValue;
                                                String str36 = hexString3;
                                                String str37 = strJ;
                                                xs2 xs2Var12 = new xs2(strK, xs2Var3, strI, j51, i4, j50, rm1Var8, str37, str36, j, j9, i12, arrayList5);
                                                i10 = i4;
                                                strJ = str37;
                                                arrayList = arrayList3;
                                                arrayList.add(xs2Var12);
                                                j7 = j50 + j51;
                                                ArrayList arrayList30 = new ArrayList();
                                                if (j9 != -1) {
                                                    j4 = j + j9;
                                                } else {
                                                    j4 = j;
                                                }
                                                j6 = j49;
                                                linkedHashMap2 = linkedHashMap;
                                                rm1VarB2 = rm1VarB;
                                                arrayList5 = arrayList30;
                                                i11 = i5;
                                                i12 = i11;
                                                str9 = str5;
                                                rm1Var3 = rm1Var8;
                                                j5 = j7;
                                                xs2Var4 = xs2Var;
                                                str8 = str3;
                                                strI = str8;
                                                jLongValue = 0;
                                                j9 = -1;
                                                arrayList6 = arrayList2;
                                                treeMap2 = treeMap;
                                            }
                                            rm1VarB = rm1VarB2;
                                            if (xs2Var != null) {
                                                xs2Var3 = xs2Var;
                                            } else {
                                                xs2Var3 = xs2Var2;
                                            }
                                            long j52 = j5;
                                            rm1 rm1Var9 = rm1Var3;
                                            j = j4;
                                            long j53 = jLongValue;
                                            String str38 = hexString3;
                                            String str39 = strJ;
                                            xs2 xs2Var13 = new xs2(strK, xs2Var3, strI, j53, i4, j52, rm1Var9, str39, str38, j, j9, i12, arrayList5);
                                            i10 = i4;
                                            strJ = str39;
                                            arrayList = arrayList3;
                                            arrayList.add(xs2Var13);
                                            j7 = j52 + j53;
                                            ArrayList arrayList31 = new ArrayList();
                                            if (j9 != -1) {
                                                j4 = j + j9;
                                            } else {
                                                j4 = j;
                                            }
                                            j6 = j49;
                                            linkedHashMap2 = linkedHashMap;
                                            rm1VarB2 = rm1VarB;
                                            arrayList5 = arrayList31;
                                            i11 = i5;
                                            i12 = i11;
                                            str9 = str5;
                                            rm1Var3 = rm1Var9;
                                            j5 = j7;
                                            xs2Var4 = xs2Var;
                                            str8 = str3;
                                            strI = str8;
                                            jLongValue = 0;
                                            j9 = -1;
                                            arrayList6 = arrayList2;
                                            treeMap2 = treeMap;
                                        }
                                        arrayList4 = arrayList;
                                        vs2Var = vs2Var3;
                                    }
                                    i10 = i4;
                                    arrayList5 = arrayList5;
                                    str2 = str4;
                                    arrayList = arrayList3;
                                    i = 0;
                                    linkedHashMap2 = linkedHashMap;
                                    i11 = i;
                                    str9 = str2;
                                    strI = strI;
                                    jLongValue = jLongValue;
                                    j5 = j5;
                                    j4 = j4;
                                    xs2Var4 = xs2Var;
                                    str8 = str3;
                                    arrayList6 = arrayList2;
                                    treeMap2 = treeMap;
                                    arrayList4 = arrayList;
                                    vs2Var = vs2Var3;
                                }
                                et2Var = et2Var;
                                at2Var = at2Var;
                            }
                            linkedHashMap2 = linkedHashMap4;
                        }
                        arrayList = arrayList4;
                        arrayList2 = arrayList6;
                        treeMap = treeMap2;
                        str2 = str9;
                        str3 = str8;
                        xs2Var = xs2Var4;
                        i = i11;
                        linkedHashMap = linkedHashMap4;
                        linkedHashMap2 = linkedHashMap;
                        i11 = i;
                        str9 = str2;
                        strI = strI;
                        jLongValue = jLongValue;
                        j5 = j5;
                        j4 = j4;
                        xs2Var4 = xs2Var;
                        str8 = str3;
                        arrayList6 = arrayList2;
                        treeMap2 = treeMap;
                        arrayList4 = arrayList;
                        vs2Var = vs2Var3;
                    }
                    str10 = str17;
                    linkedHashMap2 = linkedHashMap4;
                }
            }
            zs2Var = zs2Var2;
            vs2Var = vs2Var3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x023e */
    /* JADX WARN: Code duplicated, block: B:103:0x0243 */
    /* JADX WARN: Code duplicated, block: B:106:0x025f */
    /* JADX WARN: Code duplicated, block: B:108:0x026a */
    /* JADX WARN: Code duplicated, block: B:110:0x0270 */
    /* JADX WARN: Code duplicated, block: B:113:0x02c3 */
    /* JADX WARN: Code duplicated, block: B:163:0x0456 */
    /* JADX WARN: Code duplicated, block: B:252:0x02eb */
    /* JADX WARN: Code duplicated, block: B:257:0x01f7 */
    /* JADX WARN: Code duplicated, block: B:75:0x01c6 */
    /* JADX WARN: Code duplicated, block: B:78:0x01ce */
    /* JADX WARN: Code duplicated, block: B:79:0x01d0 */
    /* JADX WARN: Code duplicated, block: B:81:0x01da */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb */
    /* JADX WARN: Code duplicated, block: B:85:0x01f1 */
    /* JADX WARN: Code duplicated, block: B:90:0x0204 */
    /* JADX WARN: Code duplicated, block: B:92:0x020a */
    /* JADX WARN: Code duplicated, block: B:93:0x0210 */
    /* JADX WARN: Code duplicated, block: B:96:0x021a */
    /* JADX WARN: Code duplicated, block: B:99:0x0233 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r43v5 */
    /* JADX WARN: Type inference failed for: r43v7 */
    public static et2 e(n21 n21Var, String str) throws b15 {
        int i;
        ArrayList arrayList;
        dt2 dt2Var;
        String strE;
        ArrayList arrayList2;
        int i2;
        String str2;
        dt2 dt2Var2;
        String strE2;
        dt2 dt2Var3;
        int i3;
        int i4;
        String str3;
        String str4;
        String strV;
        String strI;
        int i5;
        int i6;
        String strI2;
        float f;
        Uri uriO;
        Uri uri;
        ArrayList arrayList3;
        String[] strArrZ;
        StringBuilder sb;
        int length;
        int i7;
        String string;
        String str5;
        String str6 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            boolean zW = n21Var.w();
            Pattern pattern = k0;
            ArrayList arrayList12 = arrayList8;
            boolean z4 = z2;
            Pattern pattern2 = p0;
            boolean z5 = z3;
            if (!zW) {
                ArrayList arrayList13 = arrayList9;
                ArrayList arrayList14 = arrayList5;
                ArrayList arrayList15 = arrayList6;
                ArrayList arrayList16 = arrayList7;
                ArrayList arrayList17 = arrayList11;
                ArrayList arrayList18 = arrayList10;
                ArrayList arrayList19 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i8 = 0;
                HashMap map3 = map;
                while (i8 < arrayList4.size()) {
                    dt2 dt2Var4 = (dt2) arrayList4.get(i8);
                    Uri uri2 = dt2Var4.a;
                    ue2 ue2Var = dt2Var4.b;
                    if (hashSet.add(uri2)) {
                        t78.s(ue2Var.l == null);
                        ArrayList arrayList20 = (ArrayList) map3.get(dt2Var4.a);
                        arrayList20.getClass();
                        jd4 jd4Var = new jd4(new fd4[]{new st2(null, null, arrayList20)});
                        te2 te2VarA = ue2Var.a();
                        te2VarA.k = jd4Var;
                        arrayList19.add(new dt2(dt2Var4.a, new ue2(te2VarA), dt2Var4.c, dt2Var4.d, dt2Var4.e, dt2Var4.f));
                    }
                    i8++;
                    map3 = map3;
                }
                int i9 = 0;
                List arrayList21 = null;
                ue2 ue2Var2 = null;
                while (i9 < arrayList13.size()) {
                    ArrayList arrayList22 = arrayList13;
                    String str7 = (String) arrayList22.get(i9);
                    String strJ = j(str7, q0, map2);
                    String strJ2 = j(str7, pattern2, map2);
                    te2 te2Var = new te2();
                    int i10 = i9;
                    te2Var.a = bv0.i(strJ, ":", strJ2);
                    te2Var.b = strJ2;
                    te2Var.l = je4.p("application/x-mpegURL");
                    boolean zF = f(str7, u0);
                    ?? r43 = zF;
                    if (f(str7, v0)) {
                        r43 = (zF ? 1 : 0) | 2;
                    }
                    te2Var.e = f(str7, t0) ? r43 | 4 : r43;
                    ArrayList arrayList23 = arrayList19;
                    String strI3 = i(str7, r0, null, map2);
                    if (TextUtils.isEmpty(strI3)) {
                        arrayList13 = arrayList22;
                        i = 0;
                    } else {
                        String str8 = sq7.a;
                        String[] strArrSplit = strI3.split(",", -1);
                        i = sq7.m("public.accessibility.describes-video", strArrSplit) ? 512 : 0;
                        arrayList13 = arrayList22;
                        if (sq7.m("public.accessibility.transcribes-spoken-dialog", strArrSplit)) {
                            i |= 4096;
                        }
                        if (sq7.m("public.accessibility.describes-music-and-sound", strArrSplit)) {
                            i |= 1024;
                        }
                        if (sq7.m("public.easy-to-read", strArrSplit)) {
                            i |= 8192;
                        }
                    }
                    te2Var.f = i;
                    te2Var.d = i(str7, o0, null, map2);
                    String strI4 = i(str7, pattern, null, map2);
                    Uri uriO2 = strI4 == null ? null : eo7.O(str6, strI4);
                    jd4 jd4Var2 = new jd4(new fd4[]{new st2(strJ, strJ2, Collections.EMPTY_LIST)});
                    switch (j(str7, m0, map2)) {
                        case "SUBTITLES":
                            int i11 = 0;
                            while (true) {
                                if (i11 < arrayList4.size()) {
                                    dt2Var = (dt2) arrayList4.get(i11);
                                    if (!strJ.equals(dt2Var.e)) {
                                        i11++;
                                    }
                                } else {
                                    dt2Var = null;
                                }
                            }
                            if (dt2Var != null) {
                                String strV2 = sq7.v(3, dt2Var.b.k);
                                te2Var.j = strV2;
                                strE = je4.e(strV2);
                            } else {
                                strE = null;
                            }
                            if (strE == null) {
                                strE = "text/vtt";
                            }
                            te2Var.m = je4.p(strE);
                            te2Var.k = jd4Var2;
                            if (uriO2 == null) {
                                arrayList = arrayList16;
                                q40.I("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            } else {
                                ct2 ct2Var = new ct2(uriO2, new ue2(te2Var), strJ2);
                                arrayList = arrayList16;
                                arrayList.add(ct2Var);
                                break;
                            }
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList2 = arrayList15;
                            String strJ3 = j(str7, s0, map2);
                            if (strJ3.startsWith("CC")) {
                                i2 = Integer.parseInt(strJ3.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                i2 = Integer.parseInt(strJ3.substring(7));
                                str2 = "application/cea-708";
                            }
                            if (arrayList21 == null) {
                                arrayList21 = new ArrayList();
                            }
                            te2Var.m = je4.p(str2);
                            te2Var.J = i2;
                            arrayList21.add(new ue2(te2Var));
                            arrayList15 = arrayList2;
                            arrayList = arrayList16;
                            break;
                        case "AUDIO":
                            int i12 = 0;
                            while (true) {
                                if (i12 < arrayList4.size()) {
                                    dt2Var2 = (dt2) arrayList4.get(i12);
                                    int i13 = i12;
                                    if (!strJ.equals(dt2Var2.d)) {
                                        i12 = i13 + 1;
                                    }
                                } else {
                                    dt2Var2 = null;
                                }
                            }
                            if (dt2Var2 != null) {
                                String strV3 = sq7.v(1, dt2Var2.b.k);
                                te2Var.j = strV3;
                                strE2 = je4.e(strV3);
                            } else {
                                strE2 = null;
                            }
                            dt2 dt2Var5 = dt2Var2;
                            String strI5 = i(str7, F, null, map2);
                            if (strI5 != null) {
                                String str9 = sq7.a;
                                te2Var.E = Integer.parseInt(strI5.split("/", 2)[0]);
                                if ("audio/eac3".equals(strE2) && strI5.endsWith("/JOC")) {
                                    te2Var.j = "ec+3";
                                    strE2 = "audio/eac3-joc";
                                }
                            }
                            te2Var.m = je4.p(strE2);
                            if (uriO2 != null) {
                                te2Var.k = jd4Var2;
                                arrayList15.add(new ct2(uriO2, new ue2(te2Var), strJ2));
                            } else {
                                arrayList2 = arrayList15;
                                if (dt2Var5 != null) {
                                    arrayList15 = arrayList2;
                                    ue2Var2 = new ue2(te2Var);
                                } else {
                                    arrayList15 = arrayList2;
                                }
                            }
                            arrayList = arrayList16;
                            break;
                        case "VIDEO":
                            int i14 = 0;
                            while (true) {
                                if (i14 < arrayList4.size()) {
                                    dt2Var3 = (dt2) arrayList4.get(i14);
                                    if (!strJ.equals(dt2Var3.c)) {
                                        i14++;
                                    }
                                } else {
                                    dt2Var3 = null;
                                }
                            }
                            if (dt2Var3 != null) {
                                ue2 ue2Var3 = dt2Var3.b;
                                String strV4 = sq7.v(2, ue2Var3.k);
                                te2Var.j = strV4;
                                te2Var.m = je4.p(je4.e(strV4));
                                te2Var.t = ue2Var3.u;
                                te2Var.u = ue2Var3.v;
                                te2Var.x = ue2Var3.y;
                            }
                            if (uriO2 != null) {
                                te2Var.k = jd4Var2;
                                arrayList14.add(new ct2(uriO2, new ue2(te2Var), strJ2));
                            }
                            arrayList = arrayList16;
                            break;
                        default:
                            arrayList = arrayList16;
                            break;
                    }
                    arrayList19 = arrayList23;
                    arrayList16 = arrayList;
                    i9 = i10 + 1;
                    str6 = str;
                }
                ArrayList arrayList24 = arrayList19;
                ArrayList arrayList25 = arrayList16;
                if (z4) {
                    arrayList21 = Collections.EMPTY_LIST;
                }
                return new et2(str, arrayList17, arrayList24, arrayList14, arrayList15, arrayList25, arrayList12, ue2Var2, arrayList21, z5, map2, arrayList18);
            }
            String strA = n21Var.A();
            if (strA.startsWith("#EXT")) {
                arrayList11.add(strA);
            }
            boolean zStartsWith = strA.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList26 = arrayList11;
            if (strA.startsWith("#EXT-X-DEFINE")) {
                map2.put(j(strA, pattern2, map2), j(strA, z0, map2));
            } else {
                if (strA.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList9 = arrayList9;
                    arrayList5 = arrayList5;
                    arrayList6 = arrayList6;
                    arrayList7 = arrayList7;
                    arrayList10 = arrayList10;
                    z2 = z4;
                    z3 = true;
                } else if (strA.startsWith("#EXT-X-MEDIA")) {
                    arrayList9.add(strA);
                } else if (strA.startsWith("#EXT-X-SESSION-KEY")) {
                    qm1 qm1VarC = c(strA, i(strA, i0, "identity", map2), map2);
                    if (qm1VarC != null) {
                        String strJ4 = j(strA, h0, map2);
                        arrayList10.add(new rm1(("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs", true, new qm1[]{qm1VarC}));
                    }
                } else {
                    if (strA.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                        boolean zContains = z4 | strA.contains("CLOSED-CAPTIONS=NONE");
                        int i15 = zStartsWith ? 16384 : 0;
                        z4 = zContains;
                        int i16 = Integer.parseInt(j(strA, E, Collections.EMPTY_MAP));
                        Matcher matcher = z.matcher(strA);
                        if (matcher.find()) {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            i3 = Integer.parseInt(strGroup);
                        } else {
                            i3 = -1;
                        }
                        String strI6 = i(strA, G, null, map2);
                        String strI7 = i(strA, H, null, map2);
                        String strI8 = i(strA, I, null, map2);
                        if (strI8 != null) {
                            String str10 = sq7.a;
                            String[] strArrSplit2 = strI8.split(",", 2)[0].split("/", -1);
                            str3 = strArrSplit2[0];
                            if (strArrSplit2.length > 1) {
                                str4 = strArrSplit2[1];
                                arrayList9 = arrayList9;
                                i4 = 2;
                            } else {
                                i4 = 2;
                            }
                            strV = sq7.v(i4, strI7);
                            if (je4.l(strV, str3) && (str3 == null || (strI6 != null && str4 != null && ((!strI6.equals("PQ") || str4.equals("db1p")) && ((!strI6.equals("SDR") || str4.equals("db2g")) && (!strI6.equals("HLG") || str4.startsWith("db4"))))))) {
                                if (str3 == null) {
                                    str3 = strV;
                                }
                                strArrZ = sq7.Z(strI7);
                                if (strArrZ.length == 0) {
                                    string = null;
                                } else {
                                    sb = new StringBuilder();
                                    length = strArrZ.length;
                                    i7 = 0;
                                    while (i7 < length) {
                                        str5 = strArrZ[i7];
                                        String[] strArr = strArrZ;
                                        int i17 = length;
                                        if (2 == je4.i(je4.e(str5))) {
                                            if (sb.length() > 0) {
                                                sb.append(",");
                                            }
                                            sb.append(str5);
                                        }
                                        i7++;
                                        length = i17;
                                        strArrZ = strArr;
                                    }
                                    if (sb.length() > 0) {
                                        string = sb.toString();
                                    } else {
                                        string = null;
                                    }
                                }
                                if (string != null) {
                                    strI7 = bv0.i(str3, ",", string);
                                } else {
                                    strI7 = str3;
                                }
                            }
                            strI = i(strA, J, null, map2);
                            if (strI != null) {
                                String[] strArrSplit3 = strI.split("x", -1);
                                i6 = Integer.parseInt(strArrSplit3[0]);
                                i5 = Integer.parseInt(strArrSplit3[1]);
                                if (i6 > 0 || i5 <= 0) {
                                    i5 = -1;
                                    i6 = -1;
                                }
                            } else {
                                i5 = -1;
                                i6 = -1;
                            }
                            strI2 = i(strA, K, null, map2);
                            if (strI2 != null) {
                                f = Float.parseFloat(strI2);
                            } else {
                                f = -1.0f;
                            }
                            String strI9 = i(strA, A, null, map2);
                            String strI10 = i(strA, B, null, map2);
                            String strI11 = i(strA, C, null, map2);
                            String strI12 = i(strA, D, null, map2);
                            if (zStartsWith) {
                                uriO = eo7.O(str6, j(strA, pattern, map2));
                            } else {
                                if (n21Var.w()) {
                                    throw b15.b("#EXT-X-STREAM-INF must be followed by another line", null);
                                }
                                uriO = eo7.O(str6, k(n21Var.A(), map2));
                            }
                            uri = uriO;
                            te2 te2Var2 = new te2();
                            te2Var2.a = Integer.toString(arrayList4.size());
                            te2Var2.l = je4.p("application/x-mpegURL");
                            te2Var2.j = strI7;
                            te2Var2.h = i3;
                            te2Var2.i = i16;
                            te2Var2.t = i6;
                            te2Var2.u = i5;
                            te2Var2.x = f;
                            te2Var2.f = i15;
                            arrayList4.add(new dt2(uri, new ue2(te2Var2), strI9, strI10, strI11, strI12));
                            arrayList3 = (ArrayList) map.get(uri);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                                map.put(uri, arrayList3);
                            }
                            arrayList3.add(new rt2(i3, i16, strI9, strI10, strI11, strI12));
                        } else {
                            i4 = 2;
                            str3 = null;
                        }
                        str4 = null;
                        strV = sq7.v(i4, strI7);
                        if (je4.l(strV, str3)) {
                            if (str3 == null) {
                                str3 = strV;
                            }
                            strArrZ = sq7.Z(strI7);
                            if (strArrZ.length == 0) {
                                string = null;
                            } else {
                                sb = new StringBuilder();
                                length = strArrZ.length;
                                i7 = 0;
                                while (i7 < length) {
                                    str5 = strArrZ[i7];
                                    String[] strArr2 = strArrZ;
                                    int i18 = length;
                                    if (2 == je4.i(je4.e(str5))) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        sb.append(str5);
                                    }
                                    i7++;
                                    length = i18;
                                    strArrZ = strArr2;
                                }
                                if (sb.length() > 0) {
                                    string = sb.toString();
                                } else {
                                    string = null;
                                }
                            }
                            if (string != null) {
                                strI7 = bv0.i(str3, ",", string);
                            } else {
                                strI7 = str3;
                            }
                        }
                        strI = i(strA, J, null, map2);
                        if (strI != null) {
                            String[] strArrSplit4 = strI.split("x", -1);
                            i6 = Integer.parseInt(strArrSplit4[0]);
                            i5 = Integer.parseInt(strArrSplit4[1]);
                            if (i6 > 0) {
                                i5 = -1;
                                i6 = -1;
                            } else {
                                i5 = -1;
                                i6 = -1;
                            }
                        } else {
                            i5 = -1;
                            i6 = -1;
                        }
                        strI2 = i(strA, K, null, map2);
                        if (strI2 != null) {
                            f = Float.parseFloat(strI2);
                        } else {
                            f = -1.0f;
                        }
                        String strI13 = i(strA, A, null, map2);
                        String strI14 = i(strA, B, null, map2);
                        String strI15 = i(strA, C, null, map2);
                        String strI16 = i(strA, D, null, map2);
                        if (zStartsWith) {
                            uriO = eo7.O(str6, j(strA, pattern, map2));
                        } else {
                            if (n21Var.w()) {
                                throw b15.b("#EXT-X-STREAM-INF must be followed by another line", null);
                            }
                            uriO = eo7.O(str6, k(n21Var.A(), map2));
                        }
                        uri = uriO;
                        te2 te2Var3 = new te2();
                        te2Var3.a = Integer.toString(arrayList4.size());
                        te2Var3.l = je4.p("application/x-mpegURL");
                        te2Var3.j = strI7;
                        te2Var3.h = i3;
                        te2Var3.i = i16;
                        te2Var3.t = i6;
                        te2Var3.u = i5;
                        te2Var3.x = f;
                        te2Var3.f = i15;
                        arrayList4.add(new dt2(uri, new ue2(te2Var3), strI13, strI14, strI15, strI16));
                        arrayList3 = (ArrayList) map.get(uri);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            map.put(uri, arrayList3);
                        }
                        arrayList3.add(new rt2(i3, i16, strI13, strI14, strI15, strI16));
                    }
                    z2 = z4;
                    z3 = z5;
                }
                arrayList8 = arrayList12;
                arrayList11 = arrayList26;
                arrayList10 = arrayList10;
                arrayList7 = arrayList7;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                arrayList9 = arrayList9;
            }
            arrayList9 = arrayList9;
            z2 = z4;
            z3 = z5;
            arrayList8 = arrayList12;
            arrayList11 = arrayList26;
            arrayList10 = arrayList10;
            arrayList7 = arrayList7;
            arrayList6 = arrayList6;
            arrayList5 = arrayList5;
            arrayList9 = arrayList9;
        }
    }

    public static boolean f(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern, double d) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static long h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String i(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : k(str2, map);
    }

    public static String j(String str, Pattern pattern, Map map) throws b15 {
        String strI = i(str, pattern, null, map);
        if (strI != null) {
            return strI;
        }
        throw b15.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String k(String str, Map map) {
        Matcher matcher = U0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f */
    /* JADX WARN: Code duplicated, block: B:22:0x0048 */
    /* JADX WARN: Code duplicated, block: B:90:0x004f */
    /* JADX WARN: Code duplicated, block: B:91:0x0047 */
    public final Object r(Uri uri, a31 a31Var) throws b15 {
        int i;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a31Var));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            int i2 = bufferedReader.read();
            boolean zL = false;
            if (i2 == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    i2 = bufferedReader.read();
                    while (i2 != -1) {
                        i2 = bufferedReader.read();
                    }
                    i = 0;
                    while (true) {
                        if (i < 7) {
                            while (i2 != -1) {
                                i2 = bufferedReader.read();
                            }
                            zL = sq7.L(i2);
                            break;
                        }
                        if (i2 != "#EXTM3U".charAt(i)) {
                            break;
                            break;
                        }
                        i2 = bufferedReader.read();
                        i++;
                    }
                }
            } else {
                while (i2 != -1 && Character.isWhitespace(i2)) {
                    i2 = bufferedReader.read();
                }
                i = 0;
                while (true) {
                    if (i < 7) {
                        while (i2 != -1 && Character.isWhitespace(i2) && !sq7.L(i2)) {
                            i2 = bufferedReader.read();
                        }
                        zL = sq7.L(i2);
                        break;
                    }
                    if (i2 != "#EXTM3U".charAt(i)) {
                        break;
                    }
                    i2 = bufferedReader.read();
                    i++;
                }
            }
            if (!zL) {
                throw b15.b("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    sq7.h(bufferedReader);
                    throw b15.b("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        et2 et2VarE = e(new n21(arrayDeque, bufferedReader), uri.toString());
                        sq7.h(bufferedReader);
                        return et2VarE;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    at2 at2VarD = d(this.x, this.y, new n21(arrayDeque, bufferedReader), uri.toString());
                    sq7.h(bufferedReader);
                    return at2VarD;
                }
            }
        } catch (Throwable th) {
            sq7.h(bufferedReader);
            throw th;
        }
    }
}
