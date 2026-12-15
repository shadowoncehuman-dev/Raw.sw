package defpackage;

import com.truecaller.android.sdk.common.TrueException;
import com.truecaller.android.sdk.common.VerificationCallback;
import com.truecaller.android.sdk.common.models.TrueProfile;
import com.truecaller.android.sdk.common.models.VerifyInstallationModel;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ct7 extends rw {
    public TrueProfile A;
    public at7 B;
    public String C;
    public VerifyInstallationModel D;

    @Override // defpackage.rw
    public final void a() {
        at7 at7Var = this.B;
        String str = this.C;
        VerifyInstallationModel verifyInstallationModel = this.D;
        boolean z = at7Var.m;
        bt7 bt7Var = at7Var.b;
        String str2 = at7Var.i;
        if (z) {
            bt7Var.b(str, str2, verifyInstallationModel).i(this);
        } else {
            bt7Var.c(str, str2, verifyInstallationModel).i(this);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$o00OO0OoO0O00o
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    @Override // defpackage.rw
    public final void b(Object obj) {
        Map map = (Map) obj;
        boolean zContainsKey = map.containsKey("accessToken");
        int i = this.y;
        VerificationCallback verificationCallback = this.x;
        if (!zContainsKey) {
            verificationCallback.onRequestFailure(i, new TrueException(1, TrueException.TYPE_UNKNOWN_MESSAGE));
            return;
        }
        String str = (String) map.get("accessToken");
        ys7 ys7Var = new ys7();
        ys7Var.a(str, "accessToken");
        ys7Var.a((String) map.get("requestNonce"), "requestNonce");
        verificationCallback.onRequestSuccess(i, ys7Var);
        at7 at7Var = this.B;
        TrueProfile trueProfile = this.A;
        at7Var.getClass();
        at7Var.a.a("Bearer " + str, trueProfile).i(new cj2(str, trueProfile, at7Var));
    }
}
