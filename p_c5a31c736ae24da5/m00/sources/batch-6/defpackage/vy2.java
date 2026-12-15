package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vy2 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vy2(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                WorkDatabase workDatabase = (WorkDatabase) ((no2) obj).x;
                Long lG0 = workDatabase.x().G0("next_job_scheduler_id");
                int i3 = 0;
                int iLongValue = lG0 != null ? (int) lG0.longValue() : 0;
                workDatabase.x().K0(new aa5("next_job_scheduler_id", Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1)));
                if (iLongValue < 0 || iLongValue > i2) {
                    workDatabase.x().K0(new aa5("next_job_scheduler_id", 1L));
                } else {
                    i3 = iLongValue;
                }
                return Integer.valueOf(i3);
            default:
                ry3 ry3Var = (ry3) obj;
                if (!ry3Var.J) {
                    return ez3.f(i2, ry3Var.getContext(), null);
                }
                Context context = ry3Var.getContext();
                return ez3.f(i2, context, ez3.k(context, i2));
        }
    }
}
