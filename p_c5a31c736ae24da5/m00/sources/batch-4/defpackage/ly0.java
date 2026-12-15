package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ly0 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public final CharSequence a;
    public final Layout.Alignment b;
    public final Layout.Alignment c;
    public final Bitmap d;
    public final float e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;
    public final int r;

    static {
        new ly0("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        String str = sq7.a;
        s = Integer.toString(0, 36);
        t = Integer.toString(17, 36);
        u = Integer.toString(1, 36);
        v = Integer.toString(2, 36);
        w = Integer.toString(3, 36);
        x = Integer.toString(18, 36);
        y = Integer.toString(4, 36);
        z = Integer.toString(5, 36);
        A = Integer.toString(6, 36);
        B = Integer.toString(7, 36);
        C = Integer.toString(8, 36);
        D = Integer.toString(9, 36);
        E = Integer.toString(10, 36);
        F = Integer.toString(11, 36);
        G = Integer.toString(12, 36);
        H = Integer.toString(13, 36);
        I = Integer.toString(14, 36);
        J = Integer.toString(15, 36);
        K = Integer.toString(16, 36);
        L = Integer.toString(19, 36);
    }

    public ly0(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z2, int i5, int i6, float f6, int i7) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            t78.g(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.a = charSequence.toString();
        } else {
            this.a = null;
        }
        this.b = alignment;
        this.c = alignment2;
        this.d = bitmap;
        this.e = f;
        this.f = i;
        this.g = i2;
        this.h = f2;
        this.i = i3;
        this.j = f4;
        this.k = f5;
        this.l = z2;
        this.m = i5;
        this.n = i4;
        this.o = f3;
        this.p = i6;
        this.q = f6;
        this.r = i7;
    }

    public final ky0 a() {
        ky0 ky0Var = new ky0();
        ky0Var.a = this.a;
        ky0Var.b = this.d;
        ky0Var.c = this.b;
        ky0Var.d = this.c;
        ky0Var.e = this.e;
        ky0Var.f = this.f;
        ky0Var.g = this.g;
        ky0Var.h = this.h;
        ky0Var.i = this.i;
        ky0Var.j = this.n;
        ky0Var.k = this.o;
        ky0Var.l = this.j;
        ky0Var.m = this.k;
        ky0Var.n = this.l;
        ky0Var.o = this.m;
        ky0Var.p = this.p;
        ky0Var.q = this.q;
        ky0Var.r = this.r;
        return ky0Var;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(s, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = hz0.a;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (m76 m76Var : (m76[]) spanned.getSpans(0, spanned.length(), m76.class)) {
                    m76Var.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(m76.c, m76Var.a);
                    bundle2.putInt(m76.d, m76Var.b);
                    arrayList.add(hz0.a(spanned, m76Var, 1, bundle2));
                }
                for (z87 z87Var : (z87[]) spanned.getSpans(0, spanned.length(), z87.class)) {
                    z87Var.getClass();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(z87.d, z87Var.a);
                    bundle3.putInt(z87.e, z87Var.b);
                    bundle3.putInt(z87.f, z87Var.c);
                    arrayList.add(hz0.a(spanned, z87Var, 2, bundle3));
                }
                for (tt2 tt2Var : (tt2[]) spanned.getSpans(0, spanned.length(), tt2.class)) {
                    arrayList.add(hz0.a(spanned, tt2Var, 3, null));
                }
                for (d08 d08Var : (d08[]) spanned.getSpans(0, spanned.length(), d08.class)) {
                    d08Var.getClass();
                    Bundle bundle4 = new Bundle();
                    bundle4.putString(d08.b, d08Var.a);
                    arrayList.add(hz0.a(spanned, d08Var, 4, bundle4));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(t, arrayList);
                }
            }
        }
        bundle.putSerializable(u, this.b);
        bundle.putSerializable(v, this.c);
        bundle.putFloat(y, this.e);
        bundle.putInt(z, this.f);
        bundle.putInt(A, this.g);
        bundle.putFloat(B, this.h);
        bundle.putInt(C, this.i);
        bundle.putInt(D, this.n);
        bundle.putFloat(E, this.o);
        bundle.putFloat(F, this.j);
        bundle.putFloat(G, this.k);
        bundle.putBoolean(I, this.l);
        bundle.putInt(H, this.m);
        bundle.putInt(J, this.p);
        bundle.putFloat(K, this.q);
        bundle.putInt(L, this.r);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ly0.class == obj.getClass()) {
            ly0 ly0Var = (ly0) obj;
            if (TextUtils.equals(this.a, ly0Var.a) && this.b == ly0Var.b && this.c == ly0Var.c) {
                Bitmap bitmap = ly0Var.d;
                Bitmap bitmap2 = this.d;
                if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                    if (this.e == ly0Var.e && this.f == ly0Var.f && this.g == ly0Var.g && this.h == ly0Var.h && this.i == ly0Var.i && this.j == ly0Var.j && this.k == ly0Var.k && this.l == ly0Var.l && this.m == ly0Var.m && this.n == ly0Var.n && this.o == ly0Var.o && this.p == ly0Var.p && this.q == ly0Var.q && this.r == ly0Var.r) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, Float.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Float.valueOf(this.h), Integer.valueOf(this.i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.n), Float.valueOf(this.o), Integer.valueOf(this.p), Float.valueOf(this.q), Integer.valueOf(this.r));
    }
}
