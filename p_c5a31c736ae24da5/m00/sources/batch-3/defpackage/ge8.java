package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ge8 implements bq8, ix4, bx4, vw4 {
    public final or8 A;
    public final /* synthetic */ int x;
    public final Executor y;
    public final qt0 z;

    public /* synthetic */ ge8(Executor executor, qt0 qt0Var, or8 or8Var, int i) {
        this.x = i;
        this.y = executor;
        this.z = qt0Var;
        this.A = or8Var;
    }

    public void a(Exception exc) {
        this.A.m(exc);
    }

    public final void b(p77 p77Var) {
        int i = this.x;
        Executor executor = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                executor.execute(new e98(this, 2, p77Var));
                break;
            default:
                executor.execute(new e98(this, 3, p77Var));
                break;
        }
    }

    public void d() {
        this.A.n();
    }

    public void onSuccess(Object obj) {
        this.A.l(obj);
    }
}
