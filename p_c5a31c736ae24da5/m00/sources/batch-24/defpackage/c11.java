package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c11 extends l0 {
    public final byte[] x;

    public c11(byte[] bArr) {
        this.x = bArr;
    }

    @Override // defpackage.l0
    public final boolean g(l0 l0Var) {
        if (l0Var instanceof c11) {
            return Arrays.equals(this.x, ((c11) l0Var).x);
        }
        return false;
    }

    @Override // defpackage.l0
    public final void h(no2 no2Var, boolean z) throws IOException {
        no2Var.j0(26, z, this.x);
    }

    @Override // defpackage.l0
    public final int hashCode() {
        return bj2.j(this.x);
    }

    @Override // defpackage.l0
    public final boolean i() {
        return false;
    }

    @Override // defpackage.l0
    public final int j(boolean z) {
        return no2.X(this.x.length, z);
    }

    public final String toString() {
        return k17.a(this.x);
    }
}
