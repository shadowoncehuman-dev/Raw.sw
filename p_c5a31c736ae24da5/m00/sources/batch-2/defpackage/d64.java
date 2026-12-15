package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d64 {
    public static final d64 K = new d64(new c64());
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public final CharSequence A;
    public final CharSequence B;
    public final Integer C;
    public final Integer D;
    public final CharSequence E;
    public final CharSequence F;
    public final CharSequence G;
    public final Integer H;
    public final Bundle I;
    public final e33 J;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;
    public final Long h;
    public final sl5 i;
    public final sl5 j;
    public final byte[] k;
    public final Integer l;
    public final Uri m;
    public final Integer n;
    public final Integer o;
    public final Integer p;
    public final Boolean q;
    public final Boolean r;
    public final Integer s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final Integer x;
    public final Integer y;
    public final CharSequence z;

    static {
        String str = sq7.a;
        L = Integer.toString(0, 36);
        M = Integer.toString(1, 36);
        N = Integer.toString(2, 36);
        O = Integer.toString(3, 36);
        P = Integer.toString(4, 36);
        Q = Integer.toString(5, 36);
        R = Integer.toString(6, 36);
        S = Integer.toString(8, 36);
        T = Integer.toString(9, 36);
        U = Integer.toString(10, 36);
        V = Integer.toString(11, 36);
        W = Integer.toString(12, 36);
        X = Integer.toString(13, 36);
        Y = Integer.toString(14, 36);
        Z = Integer.toString(15, 36);
        a0 = Integer.toString(16, 36);
        b0 = Integer.toString(17, 36);
        c0 = Integer.toString(18, 36);
        d0 = Integer.toString(19, 36);
        e0 = Integer.toString(20, 36);
        f0 = Integer.toString(21, 36);
        g0 = Integer.toString(22, 36);
        h0 = Integer.toString(23, 36);
        i0 = Integer.toString(24, 36);
        j0 = Integer.toString(25, 36);
        k0 = Integer.toString(26, 36);
        l0 = Integer.toString(27, 36);
        m0 = Integer.toString(28, 36);
        n0 = Integer.toString(29, 36);
        o0 = Integer.toString(30, 36);
        p0 = Integer.toString(31, 36);
        q0 = Integer.toString(32, 36);
        r0 = Integer.toString(33, 36);
        s0 = Integer.toString(34, 36);
        t0 = Integer.toString(1000, 36);
    }

    public d64(c64 c64Var) {
        Boolean boolValueOf = c64Var.q;
        Integer numValueOf = c64Var.p;
        Integer numValueOf2 = c64Var.G;
        int i = 1;
        int i2 = 0;
        int i3 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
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
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                        case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                            i = 2;
                            break;
                        case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                            i = 3;
                            break;
                        case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                            i = 4;
                            break;
                        case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                            i = 5;
                            break;
                        case 25:
                            i = 6;
                            break;
                    }
                    i3 = i;
                }
                numValueOf = Integer.valueOf(i3);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        }
        this.a = c64Var.a;
        this.b = c64Var.b;
        this.c = c64Var.c;
        this.d = c64Var.d;
        this.e = c64Var.e;
        this.f = c64Var.f;
        this.g = c64Var.g;
        this.h = c64Var.h;
        this.i = c64Var.i;
        this.j = c64Var.j;
        this.k = c64Var.k;
        this.l = c64Var.l;
        this.m = c64Var.m;
        this.n = c64Var.n;
        this.o = c64Var.o;
        this.p = numValueOf;
        this.q = boolValueOf;
        this.r = c64Var.r;
        Integer num = c64Var.s;
        this.s = num;
        this.t = num;
        this.u = c64Var.t;
        this.v = c64Var.u;
        this.w = c64Var.v;
        this.x = c64Var.w;
        this.y = c64Var.x;
        this.z = c64Var.y;
        this.A = c64Var.z;
        this.B = c64Var.A;
        this.C = c64Var.B;
        this.D = c64Var.C;
        this.E = c64Var.D;
        this.F = c64Var.E;
        this.G = c64Var.F;
        this.H = numValueOf2;
        this.J = c64Var.I;
        this.I = c64Var.H;
    }

    public static d64 b(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        c64 c64Var = new c64();
        c64Var.a = bundle.getCharSequence(L);
        c64Var.b = bundle.getCharSequence(M);
        c64Var.c = bundle.getCharSequence(N);
        c64Var.d = bundle.getCharSequence(O);
        c64Var.e = bundle.getCharSequence(P);
        c64Var.f = bundle.getCharSequence(Q);
        c64Var.g = bundle.getCharSequence(R);
        byte[] byteArray = bundle.getByteArray(U);
        String str = n0;
        Integer numValueOf = bundle.containsKey(str) ? Integer.valueOf(bundle.getInt(str)) : null;
        c64Var.k = byteArray != null ? (byte[]) byteArray.clone() : null;
        c64Var.l = numValueOf;
        c64Var.m = (Uri) bundle.getParcelable(V);
        c64Var.y = bundle.getCharSequence(g0);
        c64Var.z = bundle.getCharSequence(h0);
        c64Var.A = bundle.getCharSequence(i0);
        c64Var.D = bundle.getCharSequence(l0);
        c64Var.E = bundle.getCharSequence(m0);
        c64Var.F = bundle.getCharSequence(o0);
        c64Var.H = sq7.n(bundle.getBundle(t0));
        String str2 = S;
        if (bundle.containsKey(str2) && (bundle3 = bundle.getBundle(str2)) != null) {
            c64Var.i = sl5.a(bundle3);
        }
        String str3 = T;
        if (bundle.containsKey(str3) && (bundle2 = bundle.getBundle(str3)) != null) {
            c64Var.j = sl5.a(bundle2);
        }
        String str4 = r0;
        if (bundle.containsKey(str4)) {
            long j = bundle.getLong(str4);
            Long lValueOf = Long.valueOf(j);
            t78.g(j >= 0);
            c64Var.h = lValueOf;
        }
        String str5 = W;
        if (bundle.containsKey(str5)) {
            c64Var.n = Integer.valueOf(bundle.getInt(str5));
        }
        String str6 = X;
        if (bundle.containsKey(str6)) {
            c64Var.o = Integer.valueOf(bundle.getInt(str6));
        }
        String str7 = Y;
        if (bundle.containsKey(str7)) {
            c64Var.p = Integer.valueOf(bundle.getInt(str7));
        }
        String str8 = q0;
        if (bundle.containsKey(str8)) {
            c64Var.q = Boolean.valueOf(bundle.getBoolean(str8));
        }
        String str9 = Z;
        if (bundle.containsKey(str9)) {
            c64Var.r = Boolean.valueOf(bundle.getBoolean(str9));
        }
        String str10 = a0;
        if (bundle.containsKey(str10)) {
            c64Var.s = Integer.valueOf(bundle.getInt(str10));
        }
        String str11 = b0;
        if (bundle.containsKey(str11)) {
            c64Var.t = Integer.valueOf(bundle.getInt(str11));
        }
        String str12 = c0;
        if (bundle.containsKey(str12)) {
            c64Var.u = Integer.valueOf(bundle.getInt(str12));
        }
        String str13 = d0;
        if (bundle.containsKey(str13)) {
            c64Var.v = Integer.valueOf(bundle.getInt(str13));
        }
        String str14 = e0;
        if (bundle.containsKey(str14)) {
            c64Var.w = Integer.valueOf(bundle.getInt(str14));
        }
        String str15 = f0;
        if (bundle.containsKey(str15)) {
            c64Var.x = Integer.valueOf(bundle.getInt(str15));
        }
        String str16 = j0;
        if (bundle.containsKey(str16)) {
            c64Var.B = Integer.valueOf(bundle.getInt(str16));
        }
        String str17 = k0;
        if (bundle.containsKey(str17)) {
            c64Var.C = Integer.valueOf(bundle.getInt(str17));
        }
        String str18 = p0;
        if (bundle.containsKey(str18)) {
            c64Var.G = Integer.valueOf(bundle.getInt(str18));
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(s0);
        if (stringArrayList != null) {
            c64Var.I = e33.k(stringArrayList);
        }
        return new d64(c64Var);
    }

    public final c64 a() {
        c64 c64Var = new c64();
        c64Var.a = this.a;
        c64Var.b = this.b;
        c64Var.c = this.c;
        c64Var.d = this.d;
        c64Var.e = this.e;
        c64Var.f = this.f;
        c64Var.g = this.g;
        c64Var.h = this.h;
        c64Var.i = this.i;
        c64Var.j = this.j;
        c64Var.k = this.k;
        c64Var.l = this.l;
        c64Var.m = this.m;
        c64Var.n = this.n;
        c64Var.o = this.o;
        c64Var.p = this.p;
        c64Var.q = this.q;
        c64Var.r = this.r;
        c64Var.s = this.t;
        c64Var.t = this.u;
        c64Var.u = this.v;
        c64Var.v = this.w;
        c64Var.w = this.x;
        c64Var.x = this.y;
        c64Var.y = this.z;
        c64Var.z = this.A;
        c64Var.A = this.B;
        c64Var.B = this.C;
        c64Var.C = this.D;
        c64Var.D = this.E;
        c64Var.E = this.F;
        c64Var.F = this.G;
        c64Var.G = this.H;
        c64Var.I = this.J;
        c64Var.H = this.I;
        return c64Var;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(L, charSequence);
        }
        CharSequence charSequence2 = this.b;
        if (charSequence2 != null) {
            bundle.putCharSequence(M, charSequence2);
        }
        CharSequence charSequence3 = this.c;
        if (charSequence3 != null) {
            bundle.putCharSequence(N, charSequence3);
        }
        CharSequence charSequence4 = this.d;
        if (charSequence4 != null) {
            bundle.putCharSequence(O, charSequence4);
        }
        CharSequence charSequence5 = this.e;
        if (charSequence5 != null) {
            bundle.putCharSequence(P, charSequence5);
        }
        CharSequence charSequence6 = this.f;
        if (charSequence6 != null) {
            bundle.putCharSequence(Q, charSequence6);
        }
        CharSequence charSequence7 = this.g;
        if (charSequence7 != null) {
            bundle.putCharSequence(R, charSequence7);
        }
        Long l = this.h;
        if (l != null) {
            bundle.putLong(r0, l.longValue());
        }
        byte[] bArr = this.k;
        if (bArr != null) {
            bundle.putByteArray(U, bArr);
        }
        Uri uri = this.m;
        if (uri != null) {
            bundle.putParcelable(V, uri);
        }
        CharSequence charSequence8 = this.z;
        if (charSequence8 != null) {
            bundle.putCharSequence(g0, charSequence8);
        }
        CharSequence charSequence9 = this.A;
        if (charSequence9 != null) {
            bundle.putCharSequence(h0, charSequence9);
        }
        CharSequence charSequence10 = this.B;
        if (charSequence10 != null) {
            bundle.putCharSequence(i0, charSequence10);
        }
        CharSequence charSequence11 = this.E;
        if (charSequence11 != null) {
            bundle.putCharSequence(l0, charSequence11);
        }
        CharSequence charSequence12 = this.F;
        if (charSequence12 != null) {
            bundle.putCharSequence(m0, charSequence12);
        }
        CharSequence charSequence13 = this.G;
        if (charSequence13 != null) {
            bundle.putCharSequence(o0, charSequence13);
        }
        sl5 sl5Var = this.i;
        if (sl5Var != null) {
            bundle.putBundle(S, sl5Var.c());
        }
        sl5 sl5Var2 = this.j;
        if (sl5Var2 != null) {
            bundle.putBundle(T, sl5Var2.c());
        }
        Integer num = this.n;
        if (num != null) {
            bundle.putInt(W, num.intValue());
        }
        Integer num2 = this.o;
        if (num2 != null) {
            bundle.putInt(X, num2.intValue());
        }
        Integer num3 = this.p;
        if (num3 != null) {
            bundle.putInt(Y, num3.intValue());
        }
        Boolean bool = this.q;
        if (bool != null) {
            bundle.putBoolean(q0, bool.booleanValue());
        }
        Boolean bool2 = this.r;
        if (bool2 != null) {
            bundle.putBoolean(Z, bool2.booleanValue());
        }
        Integer num4 = this.t;
        if (num4 != null) {
            bundle.putInt(a0, num4.intValue());
        }
        Integer num5 = this.u;
        if (num5 != null) {
            bundle.putInt(b0, num5.intValue());
        }
        Integer num6 = this.v;
        if (num6 != null) {
            bundle.putInt(c0, num6.intValue());
        }
        Integer num7 = this.w;
        if (num7 != null) {
            bundle.putInt(d0, num7.intValue());
        }
        Integer num8 = this.x;
        if (num8 != null) {
            bundle.putInt(e0, num8.intValue());
        }
        Integer num9 = this.y;
        if (num9 != null) {
            bundle.putInt(f0, num9.intValue());
        }
        Integer num10 = this.C;
        if (num10 != null) {
            bundle.putInt(j0, num10.intValue());
        }
        Integer num11 = this.D;
        if (num11 != null) {
            bundle.putInt(k0, num11.intValue());
        }
        Integer num12 = this.l;
        if (num12 != null) {
            bundle.putInt(n0, num12.intValue());
        }
        Integer num13 = this.H;
        if (num13 != null) {
            bundle.putInt(p0, num13.intValue());
        }
        e33 e33Var = this.J;
        if (!e33Var.isEmpty()) {
            bundle.putStringArrayList(s0, new ArrayList<>(e33Var));
        }
        Bundle bundle2 = this.I;
        if (bundle2 != null) {
            bundle.putBundle(t0, bundle2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d64.class == obj.getClass()) {
            d64 d64Var = (d64) obj;
            if (Objects.equals(this.a, d64Var.a) && Objects.equals(this.b, d64Var.b) && Objects.equals(this.c, d64Var.c) && Objects.equals(this.d, d64Var.d) && Objects.equals(this.e, d64Var.e) && Objects.equals(this.f, d64Var.f) && Objects.equals(this.g, d64Var.g) && Objects.equals(this.h, d64Var.h) && Objects.equals(this.i, d64Var.i) && Objects.equals(this.j, d64Var.j) && Arrays.equals(this.k, d64Var.k) && Objects.equals(this.l, d64Var.l) && Objects.equals(this.m, d64Var.m) && Objects.equals(this.n, d64Var.n) && Objects.equals(this.o, d64Var.o) && Objects.equals(this.p, d64Var.p) && Objects.equals(this.q, d64Var.q) && Objects.equals(this.r, d64Var.r) && Objects.equals(this.t, d64Var.t) && Objects.equals(this.u, d64Var.u) && Objects.equals(this.v, d64Var.v) && Objects.equals(this.w, d64Var.w) && Objects.equals(this.x, d64Var.x) && Objects.equals(this.y, d64Var.y) && Objects.equals(this.z, d64Var.z) && Objects.equals(this.A, d64Var.A) && Objects.equals(this.B, d64Var.B) && Objects.equals(this.C, d64Var.C) && Objects.equals(this.D, d64Var.D) && Objects.equals(this.E, d64Var.E) && Objects.equals(this.F, d64Var.F) && Objects.equals(this.G, d64Var.G) && Objects.equals(this.H, d64Var.H) && Objects.equals(this.J, d64Var.J)) {
                if ((this.I == null) == (d64Var.I == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, Integer.valueOf(Arrays.hashCode(this.k)), this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, Boolean.valueOf(this.I == null), this.J);
    }
}
