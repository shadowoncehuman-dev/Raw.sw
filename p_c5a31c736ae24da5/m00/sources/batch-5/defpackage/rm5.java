package defpackage;

import com.facebook.react.bridge.Callback;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class rm5 implements Callback {
    public final /* synthetic */ int[] A;
    public final /* synthetic */ tm5 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ String[] z;

    public /* synthetic */ rm5(tm5 tm5Var, int i, String[] strArr, int[] iArr) {
        this.x = tm5Var;
        this.y = i;
        this.z = strArr;
        this.A = iArr;
    }

    public final void invoke(Object[] objArr) {
        tm5 tm5Var = this.x;
        o25 o25Var = tm5Var.c;
        if (o25Var == null || !o25Var.onRequestPermissionsResult(this.y, this.z, this.A)) {
            return;
        }
        tm5Var.c = null;
    }
}
