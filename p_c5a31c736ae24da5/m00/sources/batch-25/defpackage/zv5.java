package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zv5 extends r77 {
    public final /* synthetic */ int e = 0;
    public final /* synthetic */ bw5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv5(bw5 bw5Var) {
        super(bv0.j(new StringBuilder(), bw5Var.l, " writer"), true);
        this.f = bw5Var;
    }

    public final long a() {
        int i = this.e;
        bw5 bw5Var = this.f;
        switch (i) {
            case 0:
                try {
                    return bw5Var.i() ? 0L : -1L;
                } catch (IOException e) {
                    bw5Var.c(e, null);
                    return -1L;
                }
            default:
                qv5 qv5Var = bw5Var.g;
                qv5Var.getClass();
                qv5Var.cancel();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv5(bw5 bw5Var, String str) {
        super(str, true);
        this.f = bw5Var;
    }
}
