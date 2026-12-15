package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sm5 extends tn5 {
    public final /* synthetic */ tm5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm5(tm5 tm5Var, Activity activity, sr5 sr5Var, Bundle bundle) {
        super(activity, sr5Var, bundle);
        this.h = tm5Var;
    }

    @Override // defpackage.tn5
    public final ps5 a() {
        ps5 ps5VarCreateRootView = this.h.createRootView();
        return ps5VarCreateRootView == null ? super.a() : ps5VarCreateRootView;
    }
}
