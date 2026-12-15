package defpackage;

import com.facebook.react.bridge.WritableMap;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gb2 extends nm2 {
    public final /* synthetic */ int e = 0;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public gb2(fb2 fb2Var) {
        super(fb2Var);
        this.f = ((mm2) fb2Var).y;
        this.g = ((mm2) fb2Var).z;
        this.h = fb2Var.o();
        this.i = fb2Var.p();
    }

    public final void a(WritableMap writableMap) {
        int i = this.e;
        float f = this.i;
        float f2 = this.h;
        float f3 = this.g;
        float f4 = this.f;
        writableMap.getClass();
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                super.a(writableMap);
                writableMap.putDouble("x", ak4.A(f4));
                writableMap.putDouble("y", ak4.A(f3));
                writableMap.putDouble("absoluteX", ak4.A(f2));
                writableMap.putDouble("absoluteY", ak4.A(f));
                break;
            default:
                super.a(writableMap);
                writableMap.putDouble("x", ak4.A(f4));
                writableMap.putDouble("y", ak4.A(f3));
                writableMap.putDouble("absoluteX", ak4.A(f2));
                writableMap.putDouble("absoluteY", ak4.A(f));
                break;
        }
    }

    public gb2(g77 g77Var) {
        super(g77Var);
        this.f = ((mm2) g77Var).y;
        this.g = ((mm2) g77Var).z;
        this.h = g77Var.o();
        this.i = g77Var.p();
    }
}
