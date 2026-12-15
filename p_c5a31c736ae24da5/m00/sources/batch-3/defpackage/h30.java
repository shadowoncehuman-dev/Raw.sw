package defpackage;

import android.os.Handler;
import android.os.Looper;
import expo.modules.notifications.service.NotificationsService;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h30 implements Executor {
    public final /* synthetic */ int x;
    public Object y;

    public h30(int i) {
        this.x = i;
        switch (i) {
            case 4:
                nm5 nm5Var = new nm5(Looper.getMainLooper(), 2, false);
                Looper.getMainLooper();
                this.y = nm5Var;
                break;
        }
    }

    public void a() {
        ThreadLocal threadLocal = (ThreadLocal) this.y;
        Integer num = (Integer) threadLocal.get();
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() - 1;
        if (iIntValue == 0) {
            threadLocal.remove();
        } else {
            threadLocal.set(Integer.valueOf(iIntValue));
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ThreadLocal threadLocal = (ThreadLocal) this.y;
                Integer num = (Integer) threadLocal.get();
                if (num == null) {
                    num = 0;
                }
                int iIntValue = num.intValue() + 1;
                threadLocal.set(Integer.valueOf(iIntValue));
                try {
                    if (iIntValue <= 15) {
                        runnable.run();
                    } else {
                        i30.c.a.execute(runnable);
                    }
                    a();
                    return;
                } catch (Throwable th) {
                    a();
                    throw th;
                }
            case NotificationsService.ERROR_CODE /* 1 */:
                ((Executor) this.y).execute(new a7(1, runnable));
                return;
            case 2:
                ((Handler) ((fk6) this.y).z).post(runnable);
                return;
            case 3:
                ii8 ii8Var = ((ni8) ((ko8) ((fl8) this.y)).y).D;
                ni8.g(ii8Var);
                ii8Var.p1(runnable);
                return;
            default:
                ((nm5) this.y).post(runnable);
                return;
        }
    }

    public /* synthetic */ h30(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
