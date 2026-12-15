package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class se8 extends cf8 {
    public final /* synthetic */ hf8 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se8(hf8 hf8Var) {
        super(hf8Var, true);
        Objects.requireNonNull(hf8Var);
        this.B = hf8Var;
    }

    public final void a() {
        sd8 sd8Var = this.B.e;
        lq7.l(sd8Var);
        sd8Var.resetAnalyticsData(((cf8) this).x);
    }
}
