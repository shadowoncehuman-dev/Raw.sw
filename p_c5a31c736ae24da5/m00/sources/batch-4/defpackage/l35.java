package defpackage;

import android.graphics.Rect;
import android.util.Rational;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l35 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Rational e;
    public final Rect f;

    public l35(boolean z, boolean z2, boolean z3, boolean z4, Rational rational, Rect rect) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = rational;
        this.f = rect;
    }

    public static l35 a(l35 l35Var, boolean z, boolean z2, boolean z3, boolean z4, Rational rational, Rect rect, int i) {
        if ((i & 1) != 0) {
            z = l35Var.a;
        }
        boolean z5 = z;
        if ((i & 2) != 0) {
            z2 = l35Var.b;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = l35Var.c;
        }
        boolean z7 = z3;
        if ((i & 8) != 0) {
            z4 = l35Var.d;
        }
        boolean z8 = z4;
        if ((i & 16) != 0) {
            rational = l35Var.e;
        }
        Rational rational2 = rational;
        if ((i & 32) != 0) {
            rect = l35Var.f;
        }
        l35Var.getClass();
        return new l35(z5, z6, z7, z8, rational2, rect);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof l35)) {
            return false;
        }
        l35 l35Var = (l35) obj;
        return this.b == l35Var.b && this.c == l35Var.c && this.a == l35Var.a && this.d == l35Var.d && t73.d(this.e, l35Var.e) && this.f.equals(l35Var.f);
    }

    public final int hashCode() {
        int iC = bv0.c(bv0.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.d);
        Rational rational = this.e;
        return iC + (rational != null ? rational.hashCode() : 0);
    }

    public final String toString() {
        return "PiPParams(autoEnter=" + this.a + ", canEnter=" + this.b + ", willEnter=" + this.c + ", blocksAppFromEntering=" + this.d + ", aspectRatio=" + this.e + ", rectHint=" + this.f + ")";
    }
}
