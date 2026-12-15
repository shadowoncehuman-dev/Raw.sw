package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fm8 extends fc8 {
    public final /* synthetic */ int e;
    public final /* synthetic */ bn8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fm8(bn8 bn8Var, ni8 ni8Var, int i) {
        super(ni8Var);
        this.e = i;
        this.f = bn8Var;
    }

    public final void a() {
        int i = this.e;
        bn8 bn8Var = this.f;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                bn8Var.f1();
                if (bn8Var.x1()) {
                    yg8 yg8Var = ((ni8) ((ko8) bn8Var).y).C;
                    ni8.g(yg8Var);
                    yg8Var.L.b("Inactivity, disconnecting from the service");
                    bn8Var.o1();
                    break;
                }
                break;
            default:
                yg8 yg8Var2 = ((ni8) ((ko8) bn8Var).y).C;
                ni8.g(yg8Var2);
                yg8Var2.G.b("Tasks have been queued for a long time");
                break;
        }
    }
}
