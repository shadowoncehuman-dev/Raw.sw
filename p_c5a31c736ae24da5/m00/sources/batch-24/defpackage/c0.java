package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c0 extends l0 {
    public final byte[] x;

    public c0(byte[] bArr) {
        if (bArr.length < 4) {
            p70.s("GeneralizedTime string too short");
            throw null;
        }
        this.x = bArr;
        if (o(0) && o(1) && o(2) && o(3)) {
            return;
        }
        p70.s("illegal characters in GeneralizedTime string");
        throw null;
    }

    @Override // defpackage.l0
    public final boolean g(l0 l0Var) {
        if (!(l0Var instanceof c0)) {
            return false;
        }
        return Arrays.equals(this.x, ((c0) l0Var).x);
    }

    @Override // defpackage.l0
    public void h(no2 no2Var, boolean z) throws IOException {
        no2Var.j0(24, z, this.x);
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
    public int j(boolean z) {
        return no2.X(this.x.length, z);
    }

    @Override // defpackage.l0
    public l0 m() {
        return new o01(this.x);
    }

    public final boolean o(int i) {
        byte b;
        byte[] bArr = this.x;
        return bArr.length > i && (b = bArr[i]) >= 48 && b <= 57;
    }
}
