package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x extends l0 {
    public static final x y = new x((byte) 0);
    public static final x z = new x((byte) -1);
    public final byte x;

    public x(byte b) {
        this.x = b;
    }

    public static x o(byte[] bArr) {
        if (bArr.length != 1) {
            p70.s("BOOLEAN value should have 1 byte in it");
            return null;
        }
        byte b = bArr[0];
        if (b != -1) {
            return b != 0 ? new x(b) : y;
        }
        return z;
    }

    public final boolean g(l0 l0Var) {
        if (l0Var instanceof x) {
            if ((this.x != 0) == (((x) l0Var).x != 0)) {
                return true;
            }
        }
        return false;
    }

    public final void h(no2 no2Var, boolean z2) {
        no2Var.m0(1, z2);
        no2Var.h0(1);
        no2Var.f0(this.x);
    }

    public final int hashCode() {
        return this.x != 0 ? 1 : 0;
    }

    public final boolean i() {
        return false;
    }

    public final int j(boolean z2) {
        return no2.X(1, z2);
    }

    public final l0 m() {
        return this.x != 0 ? z : y;
    }

    public final String toString() {
        return this.x != 0 ? "TRUE" : "FALSE";
    }
}
