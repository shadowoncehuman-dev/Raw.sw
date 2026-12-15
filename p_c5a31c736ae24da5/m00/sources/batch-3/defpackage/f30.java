package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f30 extends jf2 {
    public final /* synthetic */ int y;
    public final /* synthetic */ o46 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f30(int i, q60 q60Var, o46 o46Var) {
        super(q60Var);
        this.y = i;
        this.z = o46Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i = this.y;
        o46 o46Var = this.z;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                g30 g30Var = (g30) o46Var;
                if (g30Var.A.compareAndSet(false, true)) {
                    g30Var.z.invoke();
                }
                super.close();
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((u90) o46Var).y.close();
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    public long read(v50 v50Var, long j) throws IOException {
        int i = this.y;
        at6 at6Var = ((jf2) this).x;
        o46 o46Var = this.z;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                v50Var.getClass();
                long j2 = at6Var.read(v50Var, j);
                if (j2 == -1) {
                    g30 g30Var = (g30) o46Var;
                    if (g30Var.A.compareAndSet(false, true)) {
                        g30Var.z.invoke();
                    }
                }
                return j2;
            case NotificationsService.ERROR_CODE /* 1 */:
            default:
                return super.read(v50Var, j);
            case 2:
                try {
                    return super.read(v50Var, j);
                } catch (IOException e) {
                    ((x32) o46Var).B = e;
                    throw e;
                }
            case 3:
                v50Var.getClass();
                long j3 = at6Var.read(v50Var, j);
                jc5 jc5Var = (jc5) o46Var;
                if (j3 != -1) {
                    jc5Var.B += j3;
                }
                jc5Var.z.d(jc5Var.B, jc5Var.y.q(), j3 == -1);
                return j3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f30(at6 at6Var, o46 o46Var, int i) {
        super(at6Var);
        this.y = i;
        this.z = o46Var;
    }
}
