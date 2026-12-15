package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kw5 extends t78 {
    public final Context A;
    public final WeakReference B;
    public final z98 C;
    public final nv0 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw5(Context context, WeakReference weakReference, z98 z98Var, nt0 nt0Var) {
        super(16);
        context.getClass();
        nt0Var.getClass();
        this.A = context;
        this.B = weakReference;
        this.C = z98Var;
        this.D = nt0Var;
    }

    public final Object O(cj2 cj2Var, rt0 rt0Var) {
        so5 so5VarZ = sn2.z(this.A);
        z98 z98Var = this.C;
        if (so5VarZ == null) {
            z98Var.a(new Exception("Could not reload application. Ensure you have passed the correct instance of ReactApplication into UpdatesController.initialize()."));
            return Unit.INSTANCE;
        }
        cj2Var.t(new np7());
        z98Var.onSuccess();
        qj8.q(this.D, null, null, new ii(so5VarZ, this, null, 28), 3);
        cj2Var.y();
        cj2Var.s();
        return Unit.INSTANCE;
    }

    public final String y() {
        return "timer-recreate-react-context";
    }
}
