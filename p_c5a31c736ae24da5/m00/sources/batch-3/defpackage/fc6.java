package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fc6 extends ic6 implements Iterator {
    public gc6 x;
    public gc6 y;
    public final /* synthetic */ int z;

    public fc6(gc6 gc6Var, gc6 gc6Var2, int i) {
        this.z = i;
        this.x = gc6Var2;
        this.y = gc6Var;
    }

    @Override // defpackage.ic6
    public final void a(gc6 gc6Var) {
        gc6 gc6Var2;
        gc6 gc6VarB = null;
        if (this.x == gc6Var && gc6Var == this.y) {
            this.y = null;
            this.x = null;
        }
        gc6 gc6Var3 = this.x;
        if (gc6Var3 == gc6Var) {
            switch (this.z) {
                case NotificationsService.SUCCESS_CODE /* 0 */:
                    gc6Var2 = gc6Var3.A;
                    break;
                default:
                    gc6Var2 = gc6Var3.z;
                    break;
            }
            this.x = gc6Var2;
        }
        gc6 gc6Var4 = this.y;
        if (gc6Var4 == gc6Var) {
            gc6 gc6Var5 = this.x;
            if (gc6Var4 != gc6Var5 && gc6Var5 != null) {
                gc6VarB = b(gc6Var4);
            }
            this.y = gc6VarB;
        }
    }

    public final gc6 b(gc6 gc6Var) {
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return gc6Var.z;
            default:
                return gc6Var.A;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.y != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        gc6 gc6Var = this.y;
        gc6 gc6Var2 = this.x;
        this.y = (gc6Var == gc6Var2 || gc6Var2 == null) ? null : b(gc6Var);
        return gc6Var;
    }
}
