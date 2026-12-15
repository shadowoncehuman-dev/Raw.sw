package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import com.facebook.imageutils.JfifUtil;
import defpackage.jt3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Ljt3;", "Lyw4;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class ConstraintTrackingWorker extends jt3 implements yw4 {
    public final WorkerParameters B;
    public final Object C;
    public volatile boolean D;
    public final ol6 E;
    public jt3 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.B = workerParameters;
        this.C = new Object();
        this.E = new ol6();
    }

    public final void a(y58 y58Var, wr0 wr0Var) {
        wr0Var.getClass();
        fa2.m().a(nr0.a, "Constraints changed for " + y58Var);
        if (wr0Var instanceof vr0) {
            synchronized (this.C) {
                this.D = true;
            }
        }
    }

    @Override // defpackage.jt3
    public final void c() {
        jt3 jt3Var = this.F;
        if (jt3Var == null || jt3Var.z != -256) {
            return;
        }
        jt3Var.e(Build.VERSION.SDK_INT >= 31 ? this.z : 0);
    }

    @Override // defpackage.jt3
    public final ol6 d() {
        this.y.c.execute(new ta(11, this));
        ol6 ol6Var = this.E;
        ol6Var.getClass();
        return ol6Var;
    }
}
