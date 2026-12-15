package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fa1 implements a12 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public fa1(int i) {
        if ((i & 1) != 0) {
            this.b = new oq6(65496, 2, "image/jpeg");
        } else {
            this.b = new jc3();
        }
    }

    public final void a() {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            default:
                ((a12) this.b).a();
                break;
        }
    }

    public final int b(b12 b12Var, ka2 ka2Var) {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return b12Var.n(Integer.MAX_VALUE) == -1 ? -1 : 0;
            default:
                return ((a12) this.b).b(b12Var, ka2Var);
        }
    }

    public final boolean c(b12 b12Var) {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return true;
            default:
                return ((a12) this.b).c(b12Var);
        }
    }

    public final void d(long j, long j2) {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            default:
                ((a12) this.b).d(j, j2);
                break;
        }
    }

    public final void f(c12 c12Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                pd7 pd7VarU = c12Var.u(0, 3);
                c12Var.v(new tu(-9223372036854775807L));
                c12Var.o();
                ue2 ue2Var = (ue2) obj;
                te2 te2VarA = ue2Var.a();
                te2VarA.m = je4.p("text/x-unknown");
                te2VarA.j = ue2Var.n;
                d37.m(te2VarA, pd7VarU);
                break;
            default:
                ((a12) obj).f(c12Var);
                break;
        }
    }

    private final void g() {
    }

    public fa1(ue2 ue2Var) {
        this.b = ue2Var;
    }

    private final void h(long j, long j2) {
    }
}
