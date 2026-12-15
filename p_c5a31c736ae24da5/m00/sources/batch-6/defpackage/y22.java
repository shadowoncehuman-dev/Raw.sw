package defpackage;

import com.truecaller.android.sdk.common.models.TrueProfile;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y22 extends rw {
    public String A;
    public at7 B;
    public String C;

    public final void a() {
        at7 at7Var = this.B;
        String str = this.A;
        at7Var.a.b("Bearer " + str).i(this);
    }

    public final void b(Object obj) {
        TrueProfile trueProfile = (TrueProfile) obj;
        trueProfile.accessToken = this.A;
        trueProfile.requestNonce = this.C;
        ys7 ys7Var = new ys7();
        ys7Var.a(trueProfile, "profile");
        ((rw) this).x.onRequestSuccess(((rw) this).y, ys7Var);
    }
}
