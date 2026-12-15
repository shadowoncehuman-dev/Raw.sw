package defpackage;

import android.media.Spatializer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xb1 implements Spatializer.OnSpatializerStateChangedListener {
    public final /* synthetic */ cc1 a;

    public xb1(cc1 cc1Var) {
        this.a = cc1Var;
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        jy4 jy4Var = cc1.k;
        this.a.e();
    }

    @Override // android.media.Spatializer.OnSpatializerStateChangedListener
    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        jy4 jy4Var = cc1.k;
        this.a.e();
    }
}
