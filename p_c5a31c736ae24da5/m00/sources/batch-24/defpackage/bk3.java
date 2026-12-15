package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bk3 implements pj2 {
    public final /* synthetic */ int x;
    public final ck3 y;

    public /* synthetic */ bk3(ck3 ck3Var, int i) {
        this.x = i;
        this.y = ck3Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        ck3 ck3Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                yd5 yd5VarC = ck3Var.w().r().c();
                return yd5VarC == null ? hl0.v(ck3Var.w().r(), pr2.y) : yd5VarC;
            default:
                return vj8.a(ck3Var, false);
        }
    }
}
