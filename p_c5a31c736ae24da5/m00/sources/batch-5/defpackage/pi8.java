package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pi8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public pi8(fp8 fp8Var, uq8 uq8Var) {
        this.a = 2;
        this.c = uq8Var;
        Objects.requireNonNull(fp8Var);
        this.b = fp8Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                jj8 jj8Var = (jj8) obj;
                jj8Var.g.x();
                ec8 ec8Var = jj8Var.g.z;
                fp8.R(ec8Var);
                return ec8Var.b2((String) obj2);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                jj8 jj8Var2 = (jj8) obj;
                jj8Var2.g.x();
                return new ub8(jj8Var2.g.o0(((uq8) obj2).x));
            default:
                uq8 uq8Var = (uq8) obj2;
                String str = uq8Var.x;
                lq7.l(str);
                fp8 fp8Var = (fp8) obj;
                uj8 uj8VarA = fp8Var.a(str);
                sj8 sj8Var = sj8.ANALYTICS_STORAGE;
                if (uj8VarA.i(sj8Var) && uj8.c(100, uq8Var.P).i(sj8Var)) {
                    return fp8Var.Z(uq8Var).E();
                }
                fp8Var.q().L.b("Analytics storage consent denied. Returning null app instance id");
                return null;
        }
    }

    public /* synthetic */ pi8(jj8 jj8Var, Object obj, int i) {
        this.a = i;
        this.c = obj;
        this.b = jj8Var;
    }
}
