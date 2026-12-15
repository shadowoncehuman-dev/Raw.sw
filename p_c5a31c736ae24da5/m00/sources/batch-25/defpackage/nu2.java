package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nu2 extends r77 {
    public final /* synthetic */ ou2 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu2(String str, ou2 ou2Var, int i, long j) {
        super(str, true);
        this.e = ou2Var;
        this.f = i;
        this.g = j;
    }

    public final long a() {
        ou2 ou2Var = this.e;
        try {
            ou2Var.T.J(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            ou2Var.e(2, 2, e);
            return -1L;
        }
    }
}
