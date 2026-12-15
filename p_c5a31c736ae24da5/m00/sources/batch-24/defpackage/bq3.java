package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bq3 extends ny6 {
    public final rt0 C;

    /* JADX WARN: Multi-variable type inference failed */
    public bq3(fv0 fv0Var, Function2 function2) {
        super(fv0Var, false);
        this.C = ((bx) function2).create(this, this);
    }

    @Override // defpackage.hc3
    public final void T() throws Throwable {
        try {
            qs5.J(ej2.u(this.C), Unit.INSTANCE);
        } catch (Throwable th) {
            Throwable th2 = th;
            if (th2 instanceof kj1) {
                th2 = ((kj1) th2).x;
            }
            resumeWith(tn2.f(th2));
            throw th2;
        }
    }
}
