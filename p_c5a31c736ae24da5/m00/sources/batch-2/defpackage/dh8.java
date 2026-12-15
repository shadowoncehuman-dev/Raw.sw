package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.razorpay.rn.RazorpayModuleImpl;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dh8 extends oo8 {
    public final /* synthetic */ int B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dh8(fp8 fp8Var, int i) {
        super(fp8Var);
        this.B = i;
    }

    public static boolean M1(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean N1(hm8 hm8Var, int i) {
        if (i < ((tm8) hm8Var).z * 64) {
            return ((1 << (i % 64)) & ((Long) ((tm8) hm8Var).get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    public static ArrayList O1(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static xl8 T1(xl8 xl8Var, byte[] bArr) {
        nl8 nl8VarU;
        nl8 nl8Var = nl8.a;
        if (nl8Var == null) {
            synchronized (nl8.class) {
                try {
                    nl8VarU = nl8.a;
                    if (nl8VarU == null) {
                        ln8 ln8Var = ln8.c;
                        nl8VarU = vl8.U();
                        nl8.a = nl8VarU;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            nl8Var = nl8VarU;
        }
        if (nl8Var != null) {
            xl8Var.getClass();
            xl8Var.f(bArr, bArr.length, nl8Var);
            return xl8Var;
        }
        xl8Var.getClass();
        int length = bArr.length;
        nl8 nl8Var2 = nl8.a;
        ln8 ln8Var2 = ln8.c;
        xl8Var.f(bArr, length, nl8.b);
        return xl8Var;
    }

    public static int U1(String str, oi8 oi8Var) {
        for (int i = 0; i < ((qi8) ((xl8) oi8Var).y).U1(); i++) {
            if (str.equals(((qi8) ((xl8) oi8Var).y).V1(i).q())) {
                return i;
            }
        }
        return -1;
    }

    public static Bundle[] V1(im8 im8Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = im8Var.iterator();
        while (it.hasNext()) {
            ei8 ei8Var = (ei8) it.next();
            if (ei8Var != null) {
                Bundle bundle = new Bundle();
                for (ei8 ei8Var2 : ei8Var.y()) {
                    if (ei8Var2.q()) {
                        bundle.putString(ei8Var2.p(), ei8Var2.r());
                    } else if (ei8Var2.s()) {
                        bundle.putLong(ei8Var2.p(), ei8Var2.t());
                    } else if (ei8Var2.w()) {
                        bundle.putDouble(ei8Var2.p(), ei8Var2.x());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static HashMap W1(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(W1((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(W1((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(W1((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static uc8 k1(na8 na8Var) {
        Object obj;
        Bundle bundleL1 = l1(na8Var.c, true);
        String string = (!bundleL1.containsKey("_o") || (obj = bundleL1.get("_o")) == null) ? "app" : obj.toString();
        String strI = to.I(na8Var.a, sn2.d, sn2.f);
        if (strI == null) {
            strI = na8Var.a;
        }
        return new uc8(strI, new sc8(bundleL1), string, na8Var.b);
    }

    public static Bundle l1(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(l1((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void m1(yh8 yh8Var, String str, Long l) {
        List listG = yh8Var.g();
        int i = 0;
        while (true) {
            if (i >= listG.size()) {
                i = -1;
                break;
            } else if (str.equals(((ei8) listG.get(i)).p())) {
                break;
            } else {
                i++;
            }
        }
        ci8 ci8VarA = ei8.A();
        ci8VarA.g(str);
        ci8VarA.j(l.longValue());
        if (i < 0) {
            yh8Var.l(ci8VarA);
        } else {
            yh8Var.b();
            ((zh8) ((xl8) yh8Var).y).z(i, (ei8) ci8VarA.d());
        }
    }

    public static final Bundle n1(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ei8 ei8Var = (ei8) it.next();
            String strP = ei8Var.p();
            if (ei8Var.w()) {
                bundle.putDouble(strP, ei8Var.x());
            } else if (ei8Var.u()) {
                bundle.putFloat(strP, ei8Var.v());
            } else if (ei8Var.q()) {
                bundle.putString(strP, ei8Var.r());
            } else if (ei8Var.s()) {
                bundle.putLong(strP, ei8Var.t());
            }
        }
        return bundle;
    }

    public static final ei8 o1(String str, zh8 zh8Var) {
        for (ei8 ei8Var : zh8Var.o()) {
            if (ei8Var.p().equals(str)) {
                return ei8Var;
            }
        }
        return null;
    }

    public static final Serializable p1(String str, zh8 zh8Var) {
        ei8 ei8VarO1 = o1(str, zh8Var);
        if (ei8VarO1 == null) {
            return null;
        }
        return v1(ei8VarO1);
    }

    public static final void s1(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static final void t1(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static final String u1(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable v1(ei8 ei8Var) {
        if (ei8Var.q()) {
            return ei8Var.r();
        }
        if (ei8Var.s()) {
            return Long.valueOf(ei8Var.t());
        }
        if (ei8Var.w()) {
            return Double.valueOf(ei8Var.x());
        }
        if (ei8Var.z() > 0) {
            return V1((im8) ei8Var.y());
        }
        return null;
    }

    public static final void w1(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                t1(builder, str3, string, set);
            }
        }
    }

    public static final void x1(StringBuilder sb, String str, ui8 ui8Var) {
        if (ui8Var == null) {
            return;
        }
        s1(3, sb);
        sb.append(str);
        sb.append(" {\n");
        if (ui8Var.r() != 0) {
            s1(4, sb);
            sb.append("results: ");
            int i = 0;
            for (Long l : ui8Var.q()) {
                int i2 = i + 1;
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i = i2;
            }
            sb.append('\n');
        }
        if (ui8Var.p() != 0) {
            s1(4, sb);
            sb.append("status: ");
            int i3 = 0;
            for (Long l2 : ui8Var.o()) {
                int i4 = i3 + 1;
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i3 = i4;
            }
            sb.append('\n');
        }
        if (ui8Var.t() != 0) {
            s1(4, sb);
            sb.append("dynamic_filter_timestamps: {");
            int i5 = 0;
            for (xh8 xh8Var : ui8Var.s()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(xh8Var.o() ? Integer.valueOf(xh8Var.p()) : null);
                sb.append(":");
                sb.append(xh8Var.q() ? Long.valueOf(xh8Var.r()) : null);
                i5 = i6;
            }
            sb.append("}\n");
        }
        if (ui8Var.v() != 0) {
            s1(4, sb);
            sb.append("sequence_filter_timestamps: {");
            int i7 = 0;
            for (xi8 xi8Var : ui8Var.u()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(xi8Var.o() ? Integer.valueOf(xi8Var.p()) : null);
                sb.append(": [");
                Iterator it = xi8Var.q().iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i10 = i9 + 1;
                    if (i9 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i9 = i10;
                }
                sb.append("]");
                i7 = i8;
            }
            sb.append("}\n");
        }
        s1(3, sb);
        sb.append("}\n");
    }

    public static final void y1(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        s1(i + 1, sb);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static final void z1(StringBuilder sb, int i, String str, qf8 qf8Var) {
        String str2;
        if (qf8Var == null) {
            return;
        }
        s1(i, sb);
        sb.append(str);
        sb.append(" {\n");
        if (qf8Var.o()) {
            int iY = qf8Var.y();
            if (iY == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iY == 2) {
                str2 = "LESS_THAN";
            } else if (iY != 3) {
                str2 = iY != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            y1(sb, i, "comparison_type", str2);
        }
        if (qf8Var.p()) {
            y1(sb, i, "match_as_float", Boolean.valueOf(qf8Var.q()));
        }
        if (qf8Var.r()) {
            y1(sb, i, "comparison_value", qf8Var.s());
        }
        if (qf8Var.t()) {
            y1(sb, i, "min_comparison_value", qf8Var.u());
        }
        if (qf8Var.v()) {
            y1(sb, i, "max_comparison_value", qf8Var.w());
        }
        s1(i, sb);
        sb.append("}\n");
    }

    public boolean A1() {
        h1();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((ni8) ((ko8) this).y).x.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public void E1(String str, qo8 qo8Var, mi8 mi8Var, ah8 ah8Var) {
        String str2;
        String str3 = qo8Var.a;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        h1();
        try {
            URL url = new URI(str3).toURL();
            ((eo8) this).z.i0();
            byte[] bArrA = mi8Var.a();
            ii8 ii8Var = ni8Var.D;
            ni8.g(ii8Var);
            Map map = qo8Var.b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            str2 = str;
            try {
                ii8Var.s1(new gy7(this, str2, url, bArrA, map, ah8Var));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.D.d(yg8.o1(str2), str3, "Failed to parse URL. Not uploading MeasurementBatch. appId");
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            str2 = str;
        }
    }

    public void F1(aj8 aj8Var, Object obj) {
        lq7.l(obj);
        aj8Var.b();
        ((bj8) ((xl8) aj8Var).y).D();
        aj8Var.b();
        ((bj8) ((xl8) aj8Var).y).F();
        aj8Var.b();
        ((bj8) ((xl8) aj8Var).y).H();
        if (obj instanceof String) {
            aj8Var.b();
            ((bj8) ((xl8) aj8Var).y).C((String) obj);
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            aj8Var.b();
            ((bj8) ((xl8) aj8Var).y).E(jLongValue);
        } else if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            aj8Var.b();
            ((bj8) ((xl8) aj8Var).y).G(dDoubleValue);
        } else {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.D.c(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    public void G1(ci8 ci8Var, Object obj) {
        ci8Var.b();
        ((ei8) ((xl8) ci8Var).y).D();
        ci8Var.b();
        ((ei8) ((xl8) ci8Var).y).F();
        ci8Var.b();
        ((ei8) ((xl8) ci8Var).y).H();
        ci8Var.b();
        ((ei8) ((xl8) ci8Var).y).K();
        if (obj instanceof String) {
            ci8Var.h((String) obj);
            return;
        }
        if (obj instanceof Long) {
            ci8Var.j(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            ci8Var.b();
            ((ei8) ((xl8) ci8Var).y).G(dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.D.c(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                ci8 ci8VarA = ei8.A();
                for (String str : bundle.keySet()) {
                    ci8 ci8VarA2 = ei8.A();
                    ci8VarA2.g(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        ci8VarA2.j(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        ci8VarA2.h((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        ci8VarA2.b();
                        ((ei8) ((xl8) ci8VarA2).y).G(dDoubleValue2);
                    }
                    ci8VarA.b();
                    ((ei8) ((xl8) ci8VarA).y).I((ei8) ci8VarA2.d());
                }
                if (((ei8) ((xl8) ci8VarA).y).z() > 0) {
                    arrayList.add((ei8) ci8VarA.d());
                }
            }
        }
        ci8Var.b();
        ((ei8) ((xl8) ci8Var).y).J(arrayList);
    }

    public ao8 H1(String str, oi8 oi8Var, yh8 yh8Var, String str2) {
        int iIndexOf;
        mq8.a();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        qb8 qb8Var = ni8Var.A;
        if (!qb8Var.q1(str, xf8.P0)) {
            return null;
        }
        ni8Var.H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String[] strArrSplit = qb8Var.m1(str, xf8.u0).split(",");
        HashSet hashSet = new HashSet(strArrSplit.length);
        for (String str3 : strArrSplit) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                c82.k(str3, "duplicate element: ");
                return null;
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        fp8 fp8Var = ((eo8) this).z;
        so8 so8Var = fp8Var.G;
        ai8 ai8Var = fp8Var.x;
        ai8 ai8Var2 = ((eo8) so8Var).z.x;
        fp8.R(ai8Var2);
        String strT1 = ai8Var2.t1(str);
        Uri.Builder builder = new Uri.Builder();
        qb8 qb8Var2 = ((ni8) ((ko8) so8Var).y).A;
        builder.scheme(qb8Var2.m1(str, xf8.n0));
        if (TextUtils.isEmpty(strT1)) {
            builder.authority(qb8Var2.m1(str, xf8.o0));
        } else {
            String strM1 = qb8Var2.m1(str, xf8.o0);
            StringBuilder sb = new StringBuilder(String.valueOf(strT1).length() + 1 + String.valueOf(strM1).length());
            sb.append(strT1);
            sb.append(".");
            sb.append(strM1);
            builder.authority(sb.toString());
        }
        builder.path(qb8Var2.m1(str, xf8.p0));
        t1(builder, "gmp_app_id", ((qi8) ((xl8) oi8Var).y).D(), setUnmodifiableSet);
        qb8Var.l1();
        t1(builder, "gmp_version", String.valueOf(133005L), setUnmodifiableSet);
        String strX = ((qi8) ((xl8) oi8Var).y).x();
        wf8 wf8Var = xf8.S0;
        if (qb8Var.q1(str, wf8Var)) {
            fp8.R(ai8Var);
            if (ai8Var.z1(str)) {
                strX = "";
            }
        }
        t1(builder, "app_instance_id", strX, setUnmodifiableSet);
        t1(builder, "rdid", ((qi8) ((xl8) oi8Var).y).u(), setUnmodifiableSet);
        t1(builder, "bundle_id", oi8Var.o(), setUnmodifiableSet);
        String strN = yh8Var.n();
        String strI = to.I(strN, sn2.f, sn2.d);
        if (true != TextUtils.isEmpty(strI)) {
            strN = strI;
        }
        t1(builder, "app_event_name", strN, setUnmodifiableSet);
        t1(builder, "app_version", String.valueOf(((qi8) ((xl8) oi8Var).y).J()), setUnmodifiableSet);
        String strH2 = ((qi8) ((xl8) oi8Var).y).h2();
        if (qb8Var.q1(str, wf8Var)) {
            fp8.R(ai8Var);
            if (ai8Var.y1(str) && !TextUtils.isEmpty(strH2) && (iIndexOf = strH2.indexOf(".")) != -1) {
                strH2 = strH2.substring(0, iIndexOf);
            }
        }
        t1(builder, "os_version", strH2, setUnmodifiableSet);
        t1(builder, "timestamp", String.valueOf(yh8Var.o()), setUnmodifiableSet);
        if (((qi8) ((xl8) oi8Var).y).w()) {
            t1(builder, "lat", "1", setUnmodifiableSet);
        }
        t1(builder, "privacy_sandbox_version", String.valueOf(((qi8) ((xl8) oi8Var).y).F0()), setUnmodifiableSet);
        t1(builder, "trigger_uri_source", "1", setUnmodifiableSet);
        t1(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
        t1(builder, "request_uuid", str2, setUnmodifiableSet);
        List<ei8> listG = yh8Var.g();
        Bundle bundle = new Bundle();
        for (ei8 ei8Var : listG) {
            String strP = ei8Var.p();
            if (ei8Var.w()) {
                bundle.putString(strP, String.valueOf(ei8Var.x()));
            } else if (ei8Var.u()) {
                bundle.putString(strP, String.valueOf(ei8Var.v()));
            } else if (ei8Var.q()) {
                bundle.putString(strP, ei8Var.r());
            } else if (ei8Var.s()) {
                bundle.putString(strP, String.valueOf(ei8Var.t()));
            }
        }
        w1(builder, qb8Var.m1(str, xf8.t0).split("\\|"), bundle, setUnmodifiableSet);
        List<bj8> listUnmodifiableList = Collections.unmodifiableList(((qi8) ((xl8) oi8Var).y).T1());
        Bundle bundle2 = new Bundle();
        for (bj8 bj8Var : listUnmodifiableList) {
            String strQ = bj8Var.q();
            if (bj8Var.x()) {
                bundle2.putString(strQ, String.valueOf(bj8Var.y()));
            } else if (bj8Var.v()) {
                bundle2.putString(strQ, String.valueOf(bj8Var.w()));
            } else if (bj8Var.r()) {
                bundle2.putString(strQ, bj8Var.s());
            } else if (bj8Var.t()) {
                bundle2.putString(strQ, String.valueOf(bj8Var.u()));
            }
        }
        w1(builder, qb8Var.m1(str, xf8.s0).split("\\|"), bundle2, setUnmodifiableSet);
        t1(builder, "dma", true != ((qi8) ((xl8) oi8Var).y).C0() ? "0" : "1", setUnmodifiableSet);
        if (!((qi8) ((xl8) oi8Var).y).E0().isEmpty()) {
            t1(builder, "dma_cps", ((qi8) ((xl8) oi8Var).y).E0(), setUnmodifiableSet);
        }
        if (((qi8) ((xl8) oi8Var).y).K0()) {
            hh8 hh8VarL0 = ((qi8) ((xl8) oi8Var).y).L0();
            if (!hh8VarL0.y().isEmpty()) {
                t1(builder, "dl_gclid", hh8VarL0.y(), setUnmodifiableSet);
            }
            if (!hh8VarL0.A().isEmpty()) {
                t1(builder, "dl_gbraid", hh8VarL0.A(), setUnmodifiableSet);
            }
            if (!hh8VarL0.C().isEmpty()) {
                t1(builder, "dl_gs", hh8VarL0.C(), setUnmodifiableSet);
            }
            if (hh8VarL0.E() > 0) {
                t1(builder, "dl_ss_ts", String.valueOf(hh8VarL0.E()), setUnmodifiableSet);
            }
            if (!hh8VarL0.G().isEmpty()) {
                t1(builder, "mr_gclid", hh8VarL0.G(), setUnmodifiableSet);
            }
            if (!hh8VarL0.I().isEmpty()) {
                t1(builder, "mr_gbraid", hh8VarL0.I(), setUnmodifiableSet);
            }
            if (!hh8VarL0.K().isEmpty()) {
                t1(builder, "mr_gs", hh8VarL0.K(), setUnmodifiableSet);
            }
            if (hh8VarL0.M() > 0) {
                t1(builder, "mr_click_ts", String.valueOf(hh8VarL0.M()), setUnmodifiableSet);
            }
        }
        return new ao8(jCurrentTimeMillis, builder.build().toString(), 1);
    }

    public zh8 I1(x71 x71Var) {
        yh8 yh8VarY = zh8.y();
        long j = x71Var.c;
        yh8VarY.b();
        ((zh8) ((xl8) yh8VarY).y).G(j);
        sc8 sc8Var = (sc8) x71Var.g;
        Objects.requireNonNull(sc8Var);
        Bundle bundle = sc8Var.x;
        for (String str : bundle.keySet()) {
            ci8 ci8VarA = ei8.A();
            ci8VarA.g(str);
            Object obj = bundle.get(str);
            lq7.l(obj);
            G1(ci8VarA, obj);
            yh8VarY.l(ci8VarA);
        }
        String str2 = (String) x71Var.f;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            ci8 ci8VarA2 = ei8.A();
            ci8VarA2.g("_o");
            ci8VarA2.h(str2);
            yh8VarY.k((ei8) ci8VarA2.d());
        }
        return (zh8) yh8VarY.d();
    }

    public String J1(mi8 mi8Var) {
        String str;
        String str2;
        String str3;
        mh8 mh8VarH0;
        StringBuilder sbM = bv0.m("\nbatch {\n");
        if (mi8Var.t()) {
            y1(sbM, 0, "upload_subdomain", mi8Var.u());
        }
        if (mi8Var.r()) {
            y1(sbM, 0, "sgtm_join_id", mi8Var.s());
        }
        for (qi8 qi8Var : mi8Var.o()) {
            if (qi8Var != null) {
                s1(1, sbM);
                sbM.append("bundle {\n");
                if (qi8Var.O()) {
                    y1(sbM, 1, "protocol_version", Integer.valueOf(qi8Var.O0()));
                }
                ni8 ni8Var = (ni8) ((ko8) this).y;
                qb8 qb8Var = ni8Var.A;
                qg8 qg8Var = ni8Var.G;
                if (qb8Var.q1(qi8Var.o(), xf8.M0) && qi8Var.u0()) {
                    y1(sbM, 1, "session_stitching_token", qi8Var.v0());
                }
                y1(sbM, 1, "platform", qi8Var.g2());
                if (qi8Var.q()) {
                    y1(sbM, 1, "gmp_version", Long.valueOf(qi8Var.r()));
                }
                if (qi8Var.s()) {
                    y1(sbM, 1, "uploading_gmp_version", Long.valueOf(qi8Var.t()));
                }
                if (qi8Var.q0()) {
                    y1(sbM, 1, "dynamite_version", Long.valueOf(qi8Var.r0()));
                }
                if (qi8Var.K()) {
                    y1(sbM, 1, "config_version", Long.valueOf(qi8Var.L()));
                }
                y1(sbM, 1, "gmp_app_id", qi8Var.D());
                y1(sbM, 1, "app_id", qi8Var.o());
                y1(sbM, 1, "app_version", qi8Var.p());
                if (qi8Var.I()) {
                    y1(sbM, 1, "app_version_major", Integer.valueOf(qi8Var.J()));
                }
                y1(sbM, 1, "firebase_instance_id", qi8Var.H());
                if (qi8Var.y()) {
                    y1(sbM, 1, "dev_cert_hash", Long.valueOf(qi8Var.z()));
                }
                y1(sbM, 1, "app_store", qi8Var.m2());
                if (qi8Var.W1()) {
                    y1(sbM, 1, "upload_timestamp_millis", Long.valueOf(qi8Var.X1()));
                }
                if (qi8Var.Y1()) {
                    y1(sbM, 1, "start_timestamp_millis", Long.valueOf(qi8Var.Z1()));
                }
                if (qi8Var.a2()) {
                    y1(sbM, 1, "end_timestamp_millis", Long.valueOf(qi8Var.b2()));
                }
                if (qi8Var.c2()) {
                    y1(sbM, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(qi8Var.d2()));
                }
                if (qi8Var.e2()) {
                    y1(sbM, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(qi8Var.f2()));
                }
                y1(sbM, 1, "app_instance_id", qi8Var.x());
                y1(sbM, 1, "resettable_device_id", qi8Var.u());
                y1(sbM, 1, "ds_id", qi8Var.N());
                if (qi8Var.v()) {
                    y1(sbM, 1, "limited_ad_tracking", Boolean.valueOf(qi8Var.w()));
                }
                y1(sbM, 1, "os_version", qi8Var.h2());
                y1(sbM, 1, "device_model", qi8Var.i2());
                y1(sbM, 1, "user_default_language", qi8Var.j2());
                if (qi8Var.k2()) {
                    y1(sbM, 1, "time_zone_offset_minutes", Integer.valueOf(qi8Var.l2()));
                }
                if (qi8Var.A()) {
                    y1(sbM, 1, "bundle_sequential_index", Integer.valueOf(qi8Var.B()));
                }
                if (qi8Var.I0()) {
                    y1(sbM, 1, "delivery_index", Integer.valueOf(qi8Var.J0()));
                }
                if (qi8Var.E()) {
                    y1(sbM, 1, "service_upload", Boolean.valueOf(qi8Var.F()));
                }
                y1(sbM, 1, "health_monitor", qi8Var.C());
                if (qi8Var.o0()) {
                    y1(sbM, 1, "retry_counter", Integer.valueOf(qi8Var.p0()));
                }
                if (qi8Var.s0()) {
                    y1(sbM, 1, "consent_signals", qi8Var.t0());
                }
                if (qi8Var.B0()) {
                    y1(sbM, 1, "is_dma_region", Boolean.valueOf(qi8Var.C0()));
                }
                if (qi8Var.D0()) {
                    y1(sbM, 1, "core_platform_services", qi8Var.E0());
                }
                if (qi8Var.z0()) {
                    y1(sbM, 1, "consent_diagnostics", qi8Var.A0());
                }
                if (qi8Var.w0()) {
                    y1(sbM, 1, "target_os_version", Long.valueOf(qi8Var.x0()));
                }
                mq8.a();
                if (ni8Var.A.q1(qi8Var.o(), xf8.P0)) {
                    y1(sbM, 1, "ad_services_version", Integer.valueOf(qi8Var.F0()));
                    if (qi8Var.G0() && (mh8VarH0 = qi8Var.H0()) != null) {
                        s1(2, sbM);
                        sbM.append("attribution_eligibility_status {\n");
                        y1(sbM, 2, "eligible", Boolean.valueOf(mh8VarH0.o()));
                        y1(sbM, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(mh8VarH0.p()));
                        y1(sbM, 2, "pre_r", Boolean.valueOf(mh8VarH0.q()));
                        y1(sbM, 2, "r_extensions_too_old", Boolean.valueOf(mh8VarH0.r()));
                        y1(sbM, 2, "adservices_extension_too_old", Boolean.valueOf(mh8VarH0.s()));
                        y1(sbM, 2, "ad_storage_not_allowed", Boolean.valueOf(mh8VarH0.t()));
                        y1(sbM, 2, "measurement_manager_disabled", Boolean.valueOf(mh8VarH0.u()));
                        s1(2, sbM);
                        sbM.append("}\n");
                    }
                }
                if (qi8Var.K0()) {
                    hh8 hh8VarL0 = qi8Var.L0();
                    s1(2, sbM);
                    sbM.append("ad_campaign_info {\n");
                    if (hh8VarL0.x()) {
                        y1(sbM, 2, "deep_link_gclid", hh8VarL0.y());
                    }
                    if (hh8VarL0.z()) {
                        y1(sbM, 2, "deep_link_gbraid", hh8VarL0.A());
                    }
                    if (hh8VarL0.B()) {
                        y1(sbM, 2, "deep_link_gad_source", hh8VarL0.C());
                    }
                    if (hh8VarL0.D()) {
                        y1(sbM, 2, "deep_link_session_millis", Long.valueOf(hh8VarL0.E()));
                    }
                    if (hh8VarL0.F()) {
                        y1(sbM, 2, "market_referrer_gclid", hh8VarL0.G());
                    }
                    if (hh8VarL0.H()) {
                        y1(sbM, 2, "market_referrer_gbraid", hh8VarL0.I());
                    }
                    if (hh8VarL0.J()) {
                        y1(sbM, 2, "market_referrer_gad_source", hh8VarL0.K());
                    }
                    if (hh8VarL0.L()) {
                        y1(sbM, 2, "market_referrer_click_millis", Long.valueOf(hh8VarL0.M()));
                    }
                    s1(2, sbM);
                    sbM.append("}\n");
                }
                if (qi8Var.P()) {
                    y1(sbM, 1, "batching_timestamp_millis", Long.valueOf(qi8Var.Q()));
                }
                if (qi8Var.M0()) {
                    zi8 zi8VarN0 = qi8Var.N0();
                    s1(2, sbM);
                    sbM.append("sgtm_diagnostics {\n");
                    int iS = zi8VarN0.s();
                    if (iS == 1) {
                        str2 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (iS == 2) {
                        str2 = "GA_UPLOAD";
                    } else if (iS != 3) {
                        str2 = iS != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD";
                    } else {
                        str2 = "SDK_CLIENT_UPLOAD";
                    }
                    y1(sbM, 2, "upload_type", str2);
                    y1(sbM, 2, "client_upload_eligibility", d37.p(zi8VarN0.o()));
                    int iT = zi8VarN0.t();
                    if (iT == 1) {
                        str3 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (iT == 2) {
                        str3 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (iT == 3) {
                        str3 = "NOT_IN_ROLLOUT";
                    } else if (iT != 4) {
                        str3 = iT != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO";
                    } else {
                        str3 = "MISSING_SGTM_SETTINGS";
                    }
                    y1(sbM, 2, "service_upload_eligibility", str3);
                    s1(2, sbM);
                    sbM.append("}\n");
                }
                if (qi8Var.R()) {
                    uh8 uh8VarS = qi8Var.S();
                    s1(2, sbM);
                    sbM.append("consent_info_extra {\n");
                    for (sh8 sh8Var : uh8VarS.o()) {
                        s1(3, sbM);
                        sbM.append("limited_data_modes {\n");
                        int iP = sh8Var.p();
                        if (iP == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (iP == 2) {
                            str = "AD_STORAGE";
                        } else if (iP != 3) {
                            str = iP != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA";
                        } else {
                            str = "ANALYTICS_STORAGE";
                        }
                        y1(sbM, 3, "type", str);
                        int iQ = sh8Var.q();
                        y1(sbM, 3, "mode", iQ != 1 ? iQ != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        s1(3, sbM);
                        sbM.append("}\n");
                    }
                    s1(2, sbM);
                    sbM.append("}\n");
                }
                im8<bj8> im8VarT1 = qi8Var.T1();
                if (im8VarT1 != null) {
                    for (bj8 bj8Var : im8VarT1) {
                        if (bj8Var != null) {
                            s1(2, sbM);
                            sbM.append("user_property {\n");
                            y1(sbM, 2, "set_timestamp_millis", bj8Var.o() ? Long.valueOf(bj8Var.p()) : null);
                            y1(sbM, 2, RazorpayModuleImpl.MAP_KEY_WALLET_NAME, qg8Var.c(bj8Var.q()));
                            y1(sbM, 2, "string_value", bj8Var.s());
                            y1(sbM, 2, "int_value", bj8Var.t() ? Long.valueOf(bj8Var.u()) : null);
                            y1(sbM, 2, "double_value", bj8Var.x() ? Double.valueOf(bj8Var.y()) : null);
                            s1(2, sbM);
                            sbM.append("}\n");
                        }
                    }
                }
                im8<oh8> im8VarG = qi8Var.G();
                if (im8VarG != null) {
                    for (oh8 oh8Var : im8VarG) {
                        if (oh8Var != null) {
                            s1(2, sbM);
                            sbM.append("audience_membership {\n");
                            if (oh8Var.o()) {
                                y1(sbM, 2, "audience_id", Integer.valueOf(oh8Var.p()));
                            }
                            if (oh8Var.t()) {
                                y1(sbM, 2, "new_audience", Boolean.valueOf(oh8Var.u()));
                            }
                            x1(sbM, "current_data", oh8Var.q());
                            if (oh8Var.r()) {
                                x1(sbM, "previous_data", oh8Var.s());
                            }
                            s1(2, sbM);
                            sbM.append("}\n");
                        }
                    }
                }
                List<zh8> listO1 = qi8Var.O1();
                if (listO1 != null) {
                    for (zh8 zh8Var : listO1) {
                        if (zh8Var != null) {
                            s1(2, sbM);
                            sbM.append("event {\n");
                            y1(sbM, 2, RazorpayModuleImpl.MAP_KEY_WALLET_NAME, qg8Var.a(zh8Var.r()));
                            if (zh8Var.s()) {
                                y1(sbM, 2, "timestamp_millis", Long.valueOf(zh8Var.t()));
                            }
                            if (zh8Var.u()) {
                                y1(sbM, 2, "previous_timestamp_millis", Long.valueOf(zh8Var.v()));
                            }
                            if (zh8Var.w()) {
                                y1(sbM, 2, "count", Integer.valueOf(zh8Var.x()));
                            }
                            if (zh8Var.p() != 0) {
                                q1(sbM, 2, (im8) zh8Var.o());
                            }
                            s1(2, sbM);
                            sbM.append("}\n");
                        }
                    }
                }
                s1(1, sbM);
                sbM.append("}\n");
            }
        }
        sbM.append("} // End-of-batch\n");
        return sbM.toString();
    }

    public String K1(sf8 sf8Var) {
        StringBuilder sbM = bv0.m("\nproperty_filter {\n");
        if (sf8Var.o()) {
            y1(sbM, 0, "filter_id", Integer.valueOf(sf8Var.p()));
        }
        y1(sbM, 0, "property_name", ((ni8) ((ko8) this).y).G.c(sf8Var.q()));
        String strU1 = u1(sf8Var.s(), sf8Var.t(), sf8Var.v());
        if (!strU1.isEmpty()) {
            y1(sbM, 0, "filter_type", strU1);
        }
        r1(sbM, 1, sf8Var.r());
        sbM.append("}\n");
        return sbM.toString();
    }

    public Parcelable L1(Parcelable.Creator creator, byte[] bArr) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (lc6 unused) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.D.b("Failed to load parcelable from buffer");
        } finally {
            parcelObtain.recycle();
        }
        return parcelable;
    }

    public List P1(hm8 hm8Var, List list) {
        int i;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        ArrayList arrayList = new ArrayList(hm8Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                yg8 yg8Var = ni8Var.C;
                ni8.g(yg8Var);
                yg8Var.G.c(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.G.d(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    public boolean Q1(long j, long j2) {
        if (j == 0 || j2 <= 0) {
            return true;
        }
        ((ni8) ((ko8) this).y).H.getClass();
        return Math.abs(System.currentTimeMillis() - j) > j2;
    }

    public long R1(byte[] bArr) {
        lq7.l(bArr);
        ni8 ni8Var = (ni8) ((ko8) this).y;
        qp8 qp8Var = ni8Var.F;
        ni8.e(qp8Var);
        qp8Var.f1();
        MessageDigest messageDigestX1 = qp8.x1();
        if (messageDigestX1 != null) {
            return qp8.y1(messageDigestX1.digest(bArr));
        }
        yg8 yg8Var = ni8Var.C;
        ni8.g(yg8Var);
        yg8Var.D.b("Failed to get MD5");
        return 0L;
    }

    public byte[] S1(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            yg8 yg8Var = ((ni8) ((ko8) this).y).C;
            ni8.g(yg8Var);
            yg8Var.D.c(e, "Failed to gzip content");
            throw e;
        }
    }

    public final void j1() {
        int i = this.B;
    }

    public void q1(StringBuilder sb, int i, im8 im8Var) {
        if (im8Var == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = im8Var.iterator();
        while (it.hasNext()) {
            ei8 ei8Var = (ei8) it.next();
            if (ei8Var != null) {
                s1(i2, sb);
                sb.append("param {\n");
                y1(sb, i2, RazorpayModuleImpl.MAP_KEY_WALLET_NAME, ei8Var.o() ? ((ni8) ((ko8) this).y).G.b(ei8Var.p()) : null);
                y1(sb, i2, "string_value", ei8Var.q() ? ei8Var.r() : null);
                y1(sb, i2, "int_value", ei8Var.s() ? Long.valueOf(ei8Var.t()) : null);
                y1(sb, i2, "double_value", ei8Var.w() ? Double.valueOf(ei8Var.x()) : null);
                if (ei8Var.z() > 0) {
                    q1(sb, i2, (im8) ei8Var.y());
                }
                s1(i2, sb);
                sb.append("}\n");
            }
        }
    }

    public void r1(StringBuilder sb, int i, nf8 nf8Var) {
        String str;
        if (nf8Var == null) {
            return;
        }
        s1(i, sb);
        sb.append("filter {\n");
        if (nf8Var.s()) {
            y1(sb, i, "complement", Boolean.valueOf(nf8Var.t()));
        }
        if (nf8Var.u()) {
            y1(sb, i, "param_name", ((ni8) ((ko8) this).y).G.b(nf8Var.v()));
        }
        if (nf8Var.o()) {
            int i2 = i + 1;
            tf8 tf8VarP = nf8Var.p();
            if (tf8VarP != null) {
                s1(i2, sb);
                sb.append("string_filter {\n");
                if (tf8VarP.o()) {
                    switch (tf8VarP.w()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    y1(sb, i2, "match_type", str);
                }
                if (tf8VarP.p()) {
                    y1(sb, i2, "expression", tf8VarP.q());
                }
                if (tf8VarP.r()) {
                    y1(sb, i2, "case_sensitive", Boolean.valueOf(tf8VarP.s()));
                }
                if (tf8VarP.u() > 0) {
                    s1(i + 2, sb);
                    sb.append("expression_list {\n");
                    for (String str2 : tf8VarP.t()) {
                        s1(i + 3, sb);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                s1(i2, sb);
                sb.append("}\n");
            }
        }
        if (nf8Var.q()) {
            z1(sb, i + 1, "number_filter", nf8Var.r());
        }
        s1(i, sb);
        sb.append("}\n");
    }

    private final void B1() {
    }

    private final void C1() {
    }

    private final void D1() {
    }
}
