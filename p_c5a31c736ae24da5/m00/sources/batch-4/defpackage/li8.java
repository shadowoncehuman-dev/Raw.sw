package defpackage;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class li8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ud8 y;
    public final /* synthetic */ AppMeasurementDynamiteService z;

    public /* synthetic */ li8(AppMeasurementDynamiteService appMeasurementDynamiteService, ud8 ud8Var, int i) {
        this.x = i;
        this.y = ud8Var;
        this.z = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.x) {
            case 0:
                bn8 bn8VarJ = this.z.g.j();
                ud8 ud8Var = this.y;
                bn8VarJ.f1();
                bn8VarJ.h1();
                bn8VarJ.u1(new cr0(19, bn8VarJ, bn8VarJ.w1(false), ud8Var, false));
                break;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.z;
                qp8 qp8Var = appMeasurementDynamiteService.g.F;
                ni8.e(qp8Var);
                ni8 ni8Var = appMeasurementDynamiteService.g;
                if (ni8Var.V != null && ni8Var.V.booleanValue()) {
                    z = true;
                }
                qp8Var.S1(this.y, z);
                break;
        }
    }
}
