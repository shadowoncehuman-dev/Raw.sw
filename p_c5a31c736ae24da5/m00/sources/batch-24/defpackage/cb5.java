package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cb5 implements pj2 {
    public final /* synthetic */ int x;
    public final db5 y;

    public /* synthetic */ cb5(db5 db5Var, int i) {
        this.x = i;
        this.y = db5Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        db5 db5Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return vy6.l.a(db5Var.x);
            default:
                return vy6.l.a(db5Var.y);
        }
    }
}
