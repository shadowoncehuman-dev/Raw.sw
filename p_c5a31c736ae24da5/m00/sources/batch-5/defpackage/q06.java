package defpackage;

import android.content.Context;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q06 extends t78 {
    public final Context A;
    public final WeakReference B;
    public final bo7 C;
    public final ax5 D;
    public final UpdatesDatabase E;
    public final File F;
    public final bo0 G;
    public final zu4 H;
    public final jd I;
    public final i1 J;
    public final boolean K;
    public final w06 L;
    public final ko3 M;
    public final nv0 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q06(Context context, WeakReference weakReference, bo7 bo7Var, ax5 ax5Var, UpdatesDatabase updatesDatabase, File file, bo0 bo0Var, zu4 zu4Var, jd jdVar, i1 i1Var, boolean z, w06 w06Var, ko3 ko3Var, nt0 nt0Var) {
        super(16);
        context.getClass();
        ax5Var.getClass();
        updatesDatabase.getClass();
        nt0Var.getClass();
        this.A = context;
        this.B = weakReference;
        this.C = bo7Var;
        this.D = ax5Var;
        this.E = updatesDatabase;
        this.F = file;
        this.G = bo0Var;
        this.H = zu4Var;
        this.I = jdVar;
        this.J = i1Var;
        this.K = z;
        this.L = w06Var;
        this.M = ko3Var;
        this.N = nt0Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object O(cj2 cj2Var, rt0 rt0Var) {
        p06 p06Var;
        so5 so5VarZ;
        cj2 cj2Var2;
        Exception exc;
        n41 n41Var;
        nv0 nv0Var;
        if (rt0Var instanceof p06) {
            p06Var = (p06) rt0Var;
            int i = p06Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                p06Var.C = i - Integer.MIN_VALUE;
            } else {
                p06Var = new p06(this, (tt0) rt0Var);
            }
        } else {
            p06Var = new p06(this, (tt0) rt0Var);
        }
        Object obj = p06Var.A;
        int i2 = p06Var.C;
        ko3 ko3Var = this.M;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n41Var = p06Var.z;
                so5VarZ = p06Var.y;
                cj2Var2 = p06Var.x;
                try {
                    tn2.C(obj);
                    this.J.invoke(n41Var);
                    ko3Var.onSuccess();
                    ii iiVar = new ii(this, so5VarZ, null, 29);
                    nv0Var = this.N;
                    qj8.q(nv0Var, null, null, iiVar, 3);
                    if (this.K) {
                        qj8.q(nv0Var, null, null, new aq(6, null, this), 3);
                    }
                    cj2Var2.y();
                    cj2Var2.s();
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    exc = e;
                    ax5 ax5Var = this.D;
                    ax5Var.getClass();
                    ax5Var.b("Error launching new launcher", exc, ho7.F, null);
                    ko3Var.a(exc);
                    cj2Var2.s();
                    return Unit.INSTANCE;
                }
            }
            tn2.C(obj);
            so5VarZ = sn2.z(this.A);
            if (so5VarZ == null) {
                ko3Var.a(new Exception("Could not reload application. Ensure you have passed the correct instance of ReactApplication into UpdatesController.initialize()."));
                return Unit.INSTANCE;
            }
            cj2Var.t(new np7());
            n41 n41Var2 = new n41(this.A, this.C, this.F, this.G, this.H, this.D, this.N);
            try {
                p06Var.x = cj2Var;
                p06Var.y = so5VarZ;
                p06Var.z = n41Var2;
                p06Var.C = 1;
                Object objH = n41Var2.h(this.E, p06Var);
                ov0 ov0Var = ov0.x;
                if (objH != ov0Var) {
                    objH = Unit.INSTANCE;
                }
                if (objH == ov0Var) {
                    return ov0Var;
                }
                cj2Var2 = cj2Var;
                n41Var = n41Var2;
                this.J.invoke(n41Var);
                ko3Var.onSuccess();
                ii iiVar2 = new ii(this, so5VarZ, null, 29);
                nv0Var = this.N;
                qj8.q(nv0Var, null, null, iiVar2, 3);
                if (this.K) {
                    qj8.q(nv0Var, null, null, new aq(6, null, this), 3);
                }
                cj2Var2.y();
                cj2Var2.s();
                return Unit.INSTANCE;
            } catch (Exception e2) {
                cj2Var2 = cj2Var;
                exc = e2;
                ax5 ax5Var2 = this.D;
                ax5Var2.getClass();
                ax5Var2.b("Error launching new launcher", exc, ho7.F, null);
                ko3Var.a(exc);
                cj2Var2.s();
                return Unit.INSTANCE;
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    public final String y() {
        return "timer-relaunch";
    }
}
