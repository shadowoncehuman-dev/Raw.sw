package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e07 implements pj2 {
    public final /* synthetic */ int x;
    public final f07 y;

    public /* synthetic */ e07(f07 f07Var, int i) {
        this.x = i;
        this.y = f07Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        f07 f07Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                nf1 nf1Var = f07Var.b;
                return hl0.T(new wp6[]{hl0.x(nf1Var), hl0.y(nf1Var)});
            default:
                return f07Var.c ? hl0.U(hl0.w(f07Var.b)) : dr1.x;
        }
    }
}
