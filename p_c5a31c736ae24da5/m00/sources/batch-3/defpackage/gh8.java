package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gh8 implements bq8, ix4, bx4, vw4 {
    public final Object A;
    public final /* synthetic */ int x;
    public final Executor y;
    public final Object z;

    public gh8(Executor executor, vw4 vw4Var) {
        this.x = 0;
        this.z = new Object();
        this.y = executor;
        this.A = vw4Var;
    }

    public void a(Exception exc) {
        ((or8) this.A).m(exc);
    }

    public final void b(p77 p77Var) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                if (((or8) p77Var).d) {
                    synchronized (this.z) {
                        try {
                            if (((vw4) this.A) != null) {
                                this.y.execute(new d97(11, this));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            case NotificationsService.ERROR_CODE /* 1 */:
                synchronized (this.z) {
                    break;
                }
                this.y.execute(new e98(this, 5, p77Var));
                return;
            case 2:
                if (p77Var.g() || ((or8) p77Var).d) {
                    return;
                }
                synchronized (this.z) {
                    try {
                        if (((bx4) this.A) != null) {
                            this.y.execute(new e98(this, 9, p77Var));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 3:
                if (p77Var.g()) {
                    synchronized (this.z) {
                        try {
                            if (((ix4) this.A) != null) {
                                this.y.execute(new e98(this, 16, p77Var));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return;
                }
                return;
            default:
                this.y.execute(new e98(this, 23, p77Var));
                return;
        }
    }

    public void d() {
        ((or8) this.A).n();
    }

    public void onSuccess(Object obj) {
        ((or8) this.A).l(obj);
    }

    public gh8(Executor executor, xw4 xw4Var) {
        this.x = 1;
        this.z = new Object();
        this.y = executor;
        this.A = xw4Var;
    }

    public gh8(Executor executor, bx4 bx4Var) {
        this.x = 2;
        this.z = new Object();
        this.y = executor;
        this.A = bx4Var;
    }

    public gh8(Executor executor, ix4 ix4Var) {
        this.x = 3;
        this.z = new Object();
        this.y = executor;
        this.A = ix4Var;
    }

    public gh8(Executor executor, c37 c37Var, or8 or8Var) {
        this.x = 4;
        this.y = executor;
        this.z = c37Var;
        this.A = or8Var;
    }
}
