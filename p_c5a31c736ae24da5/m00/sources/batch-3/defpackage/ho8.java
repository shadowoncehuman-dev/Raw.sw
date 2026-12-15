package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ho8 extends ko8 {
    public final void Z0(Object obj, long j, byte b) {
        if (lo8.g) {
            lo8.c(obj, j, b);
        } else {
            lo8.d(obj, j, b);
        }
    }

    public final boolean a1(long j, Object obj) {
        return lo8.g ? lo8.n(j, obj) : lo8.o(j, obj);
    }

    public final void b1(Object obj, long j, boolean z) {
        if (lo8.g) {
            lo8.c(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            lo8.d(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    public final float c1(long j, Object obj) {
        return Float.intBitsToFloat(((Unsafe) ((ko8) this).y).getInt(obj, j));
    }

    public final void d1(Object obj, long j, float f) {
        ((Unsafe) ((ko8) this).y).putInt(obj, j, Float.floatToIntBits(f));
    }

    public final double e1(long j, Object obj) {
        return Double.longBitsToDouble(((Unsafe) ((ko8) this).y).getLong(obj, j));
    }

    public final void g1(Object obj, long j, double d) {
        ((Unsafe) ((ko8) this).y).putLong(obj, j, Double.doubleToLongBits(d));
    }
}
