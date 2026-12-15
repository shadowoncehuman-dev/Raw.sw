package defpackage;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o88 extends v88 {
    public final /* synthetic */ Intent x;
    public final /* synthetic */ Activity y;
    public final /* synthetic */ int z;

    public o88(Activity activity, int i, Intent intent) {
        this.x = intent;
        this.y = activity;
        this.z = i;
    }

    @Override // defpackage.v88
    public final void a() {
        Intent intent = this.x;
        if (intent != null) {
            this.y.startActivityForResult(intent, this.z);
        }
    }
}
