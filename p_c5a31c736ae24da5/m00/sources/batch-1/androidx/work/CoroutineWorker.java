package androidx.work;

import android.content.Context;
import com.facebook.imageutils.JfifUtil;
import defpackage.jt3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/CoroutineWorker;", "Ljt3;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public abstract class CoroutineWorker extends jt3 {
    public final yb3 B;
    public final ol6 C;
    public final ra1 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.B = qx4.a();
        ol6 ol6Var = new ol6();
        this.C = ol6Var;
        ol6Var.h(new ta(13, this), (tj6) workerParameters.d.x);
        this.D = xj1.a;
    }

    @Override // defpackage.jt3
    public final et3 b() {
        yb3 yb3VarA = qx4.a();
        nt0 nt0VarC = zj4.c(this.D.plus(yb3VarA));
        zb3 zb3Var = new zb3(yb3VarA);
        qj8.q(nt0VarC, null, null, new xl(zb3Var, this, null, 3), 3);
        return zb3Var;
    }

    @Override // defpackage.jt3
    public final void c() {
        this.C.cancel(false);
    }

    @Override // defpackage.jt3
    public final ol6 d() {
        qj8.q(zj4.c(this.D.plus(this.B)), null, null, new z7(3, null, this), 3);
        return this.C;
    }

    public abstract Object f(tt0 tt0Var);

    public Object g() {
        throw new IllegalStateException("Not implemented");
    }
}
