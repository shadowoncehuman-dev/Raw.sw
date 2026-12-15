package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wm7 extends ym7 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wm7(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // defpackage.ym7
    public final boolean c(long j, Object obj) {
        switch (this.b) {
            case 0:
                return zm7.g ? zm7.b(j, obj) : zm7.c(j, obj);
            default:
                return zm7.g ? zm7.b(j, obj) : zm7.c(j, obj);
        }
    }

    @Override // defpackage.ym7
    public final double d(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(g(j, obj));
    }

    @Override // defpackage.ym7
    public final float e(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(f(j, obj));
    }

    @Override // defpackage.ym7
    public final void j(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!zm7.g) {
                    zm7.l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    zm7.k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!zm7.g) {
                    zm7.l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    zm7.k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.ym7
    public final void k(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!zm7.g) {
                    zm7.l(obj, j, b);
                } else {
                    zm7.k(obj, j, b);
                }
                break;
            default:
                if (!zm7.g) {
                    zm7.l(obj, j, b);
                } else {
                    zm7.k(obj, j, b);
                }
                break;
        }
    }

    @Override // defpackage.ym7
    public final void l(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                o(j, Double.doubleToLongBits(d), obj);
                break;
            default:
                o(j, Double.doubleToLongBits(d), obj);
                break;
        }
    }

    @Override // defpackage.ym7
    public final void m(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                n(j, obj, Float.floatToIntBits(f));
                break;
            default:
                n(j, obj, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.ym7
    public final boolean r() {
        switch (this.b) {
        }
        return false;
    }
}
