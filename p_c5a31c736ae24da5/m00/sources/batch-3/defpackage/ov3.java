package defpackage;

import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ov3 implements ub5 {
    public final Executor a;
    public final be1 b;

    public ov3(Executor executor, be1 be1Var) {
        this.a = executor;
        this.b = be1Var;
    }

    public final void b(ax axVar, ky kyVar) {
        xb5 xb5Var = kyVar.c;
        d23 d23Var = kyVar.a;
        kyVar.j("local", "fetch");
        nv3 nv3Var = new nv3(this, axVar, xb5Var, kyVar, e(), d23Var, xb5Var, kyVar);
        kyVar.a(new x51(3, nv3Var));
        this.a.execute(nv3Var);
    }

    public final or1 c(InputStream inputStream, int i) {
        s71 s71VarM0;
        be1 be1Var = this.b;
        try {
            if (i <= 0) {
                be1Var.getClass();
                inputStream.getClass();
                qa4 qa4Var = (qa4) be1Var.y;
                ya4 ya4Var = new ya4(qa4Var, qa4Var.G[0]);
                try {
                    ((s85) be1Var.z).a(inputStream, ya4Var);
                    wa4 wa4VarI = ya4Var.i();
                    ya4Var.close();
                    s71VarM0 = s71.m0(wa4VarI);
                } catch (Throwable th) {
                    ya4Var.close();
                    throw th;
                }
            } else {
                be1Var.getClass();
                inputStream.getClass();
                ya4 ya4Var2 = new ya4((qa4) be1Var.y, i);
                try {
                    ((s85) be1Var.z).a(inputStream, ya4Var2);
                    wa4 wa4VarI2 = ya4Var2.i();
                    ya4Var2.close();
                    s71VarM0 = s71.m0(wa4VarI2);
                } catch (Throwable th2) {
                    ya4Var2.close();
                    throw th2;
                }
            }
            s71 s71Var = s71VarM0;
            or1 or1Var = new or1(s71Var);
            ek0.a(inputStream);
            s71Var.close();
            return or1Var;
        } catch (Throwable th3) {
            ek0.a(inputStream);
            s71.w(null);
            throw th3;
        }
    }

    public abstract or1 d(d23 d23Var);

    public abstract String e();
}
