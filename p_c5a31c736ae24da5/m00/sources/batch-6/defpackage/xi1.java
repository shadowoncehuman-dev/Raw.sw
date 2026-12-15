package defpackage;

import android.os.Binder;
import android.os.Process;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xi1 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public xi1(jj8 jj8Var, uc8 uc8Var, String str) {
        this.a = 3;
        this.b = jj8Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                synchronized (((fj1) this.b)) {
                    try {
                        fj1 fj1Var = (fj1) this.b;
                        if (fj1Var.F != null) {
                            fj1Var.x0();
                            if (((fj1) this.b).G()) {
                                ((fj1) this.b).o0();
                                ((fj1) this.b).H = 0;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            case 1:
                sm smVar = (sm) this.b;
                smVar.A.set(true);
                try {
                    Process.setThreadPriority(10);
                    smVar.B.d();
                    Binder.flushPendingCommands();
                    smVar.a(null);
                    return null;
                } catch (Throwable th2) {
                    try {
                        smVar.z.set(true);
                        throw th2;
                    } catch (Throwable th3) {
                        smVar.a(null);
                        throw th3;
                    }
                }
            case 2:
                return new hk8(((ai8) this.b).I);
            default:
                jj8 jj8Var = (jj8) this.b;
                jj8Var.g.x();
                dh8 dh8Var = jj8Var.g.E;
                fp8.R(dh8Var);
                dh8Var.f1();
                throw new IllegalStateException("Unexpected call on client side");
        }
    }

    public /* synthetic */ xi1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
