package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ip3 implements rz4 {
    public final fk6 a;
    public final dw3 b;

    public ip3(ua3 ua3Var) {
        this.a = new fk6(ua3Var, pr2.I, new gb0(1));
        iw3 iw3Var = ua3Var.a;
        iw3Var.getClass();
        this.b = new dw3(iw3Var, new ConcurrentHashMap(3, 1.0f, 2), new c72(13), 0);
    }

    @Override // defpackage.rz4
    public final boolean a(nf2 nf2Var) {
        nf2Var.getClass();
        ((ua3) this.a.x).b.getClass();
        return false;
    }

    @Override // defpackage.rz4
    public final void b(nf2 nf2Var, ArrayList arrayList) {
        nf2Var.getClass();
        arrayList.add(c(nf2Var));
    }

    public final hp3 c(nf2 nf2Var) {
        ((ua3) this.a.x).b.getClass();
        nf2Var.getClass();
        t4 t4Var = new t4(this, new wy5(nf2Var), 17, false);
        dw3 dw3Var = this.b;
        dw3Var.getClass();
        Object objInvoke = dw3Var.invoke(new ew3(nf2Var, t4Var));
        if (objInvoke != null) {
            return (hp3) objInvoke;
        }
        dw3.d(3);
        throw null;
    }

    @Override // defpackage.rz4
    public final Collection f(nf2 nf2Var, Function1 function1) {
        nf2Var.getClass();
        List list = (List) c(nf2Var).I.invoke();
        return list == null ? dr1.x : list;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + ((ua3) this.a.x).o;
    }
}
