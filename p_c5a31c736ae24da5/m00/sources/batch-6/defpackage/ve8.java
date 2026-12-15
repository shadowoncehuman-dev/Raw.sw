package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ve8 extends wc8 implements wd8 {
    public final /* synthetic */ e98 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve8(re8 re8Var, e98 e98Var) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.g = e98Var;
    }

    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        b();
        return true;
    }

    @Override // defpackage.wd8
    public final void b() {
        this.g.run();
    }
}
