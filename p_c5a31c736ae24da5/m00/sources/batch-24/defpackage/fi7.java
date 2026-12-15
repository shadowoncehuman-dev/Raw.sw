package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fi7 implements fk3 {
    public final zh3 x;
    public final List y;
    public final int z;

    public fi7(zh3 zh3Var, List list, boolean z) {
        zh3Var.getClass();
        list.getClass();
        this.x = zh3Var;
        this.y = list;
        this.z = z ? 1 : 0;
    }

    public final String a(boolean z) {
        String name;
        zh3 zh3Var = this.x;
        nh3 nh3Var = zh3Var instanceof nh3 ? (nh3) zh3Var : null;
        Class clsQ = nh3Var != null ? yh7.q(nh3Var) : null;
        if (clsQ == null) {
            name = zh3Var.toString();
        } else if (clsQ.isArray()) {
            if (clsQ.equals(boolean[].class)) {
                name = "kotlin.BooleanArray";
            } else if (clsQ.equals(char[].class)) {
                name = "kotlin.CharArray";
            } else if (clsQ.equals(byte[].class)) {
                name = "kotlin.ByteArray";
            } else if (clsQ.equals(short[].class)) {
                name = "kotlin.ShortArray";
            } else if (clsQ.equals(int[].class)) {
                name = "kotlin.IntArray";
            } else if (clsQ.equals(float[].class)) {
                name = "kotlin.FloatArray";
            } else if (clsQ.equals(long[].class)) {
                name = "kotlin.LongArray";
            } else {
                name = clsQ.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
            }
        } else if (z && clsQ.isPrimitive()) {
            zh3Var.getClass();
            name = yh7.r((nh3) zh3Var).getName();
        } else {
            name = clsQ.getName();
        }
        return bv0.i(name, this.y.isEmpty() ? "" : gl0.H0(this.y, ", ", "<", ">", new kj6(this), 24), h() ? "?" : "");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fi7)) {
            return false;
        }
        fi7 fi7Var = (fi7) obj;
        return t73.d(this.x, fi7Var.x) && t73.d(this.y, fi7Var.y) && this.z == fi7Var.z;
    }

    @Override // defpackage.ih3
    public final List getAnnotations() {
        throw null;
    }

    public final boolean h() {
        return (this.z & 1) != 0;
    }

    public final int hashCode() {
        return Integer.hashCode(this.z) + d37.g(this.x.hashCode() * 31, 31, this.y);
    }

    public final List k() {
        return this.y;
    }

    public final zh3 l() {
        return this.x;
    }

    public final String toString() {
        return a(false).concat(" (Kotlin reflection is not available)");
    }
}
