package defpackage;

import android.view.View;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g40 extends d40 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g40(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void b(View view, float f) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
            case NotificationsService.ERROR_CODE /* 1 */:
                break;
            case 2:
                wq6 wq6Var = (wq6) obj;
                if (!wq6Var.x) {
                    ((uh1) wq6Var.z).setAlpha((f < 0.0f ? 1.0f + f : 1.0f) * 0.3f);
                    break;
                }
                break;
            case 3:
                break;
            default:
                we6 we6Var = (we6) obj;
                we6Var.A = Math.max(f, 0.0f);
                if (!we6Var.z) {
                    we6Var.k(we6Var.y, we6.i(we6Var), we6Var.o(we6Var.A), we6Var.B);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x004b */
    /* JADX WARN: Code duplicated, block: B:32:0x004d */
    public final void c(View view, int i) throws Exception {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                if (i == 5) {
                    ((ie2) obj).cancel();
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((j40) obj).d(i);
                break;
            case 2:
                break;
            case 3:
                c71 c71Var = (c71) obj;
                int i3 = c71Var.a;
                int i4 = 1;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            i4 = -1;
                        } else if (i == 3) {
                            i4 = 2;
                        } else if (i == 4) {
                            i4 = 0;
                        } else if (i != 6) {
                            i4 = -1;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            i4 = -1;
                        } else {
                            i4 = 0;
                        }
                    }
                } else if (i == 3) {
                    i4 = 0;
                } else {
                    i4 = -1;
                }
                if (i4 != -1 && i4 != c71Var.b) {
                    c71Var.b = i4;
                    ((i1) c71Var.d).invoke(Integer.valueOf(i4));
                    break;
                }
                break;
            default:
                we6 we6Var = (we6) obj;
                if (i == 3 || i == 4 || i == 5 || i == 6) {
                    if (i == 3 || i == 4 || i == 6) {
                        we6Var.k(we6Var.y, we6.i(we6Var), we6Var.n(i), we6Var.B);
                    }
                }
                break;
        }
    }

    private final void d(View view, float f) {
    }

    private final void e(View view, float f) {
    }

    private final void f(View view, float f) {
    }

    private final void g(View view, int i) {
    }
}
