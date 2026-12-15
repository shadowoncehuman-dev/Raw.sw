package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ld1 extends up6 implements m27 {
    public final v27 n;

    public ld1(v27 v27Var) {
        super(new r27[2], new ee0[2]);
        int i = ((up6) this).g;
        i61[] i61VarArr = ((up6) this).e;
        t78.s(i == i61VarArr.length);
        for (i61 i61Var : i61VarArr) {
            i61Var.z(1024);
        }
        this.n = v27Var;
    }

    public final i61 g() {
        return new r27(1);
    }

    public final j61 h() {
        return new ee0(this);
    }

    public final g61 i(Throwable th) {
        return new n27("Unexpected decode error", th);
    }

    public final g61 j(i61 i61Var, j61 j61Var, boolean z) {
        r27 r27Var = (r27) i61Var;
        ee0 ee0Var = (ee0) j61Var;
        try {
            ByteBuffer byteBuffer = ((i61) r27Var).B;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            int iLimit = byteBuffer.limit();
            v27 v27Var = this.n;
            if (z) {
                v27Var.reset();
            }
            l27 l27VarC = v27Var.c(bArrArray, 0, iLimit);
            long j = ((i61) r27Var).D;
            long j2 = r27Var.G;
            ((j61) ee0Var).z = j;
            ee0Var.B = l27VarC;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            ee0Var.C = j;
            ((j61) ee0Var).A = false;
            return null;
        } catch (n27 e) {
            return e;
        }
    }

    public final void c(long j) {
    }
}
