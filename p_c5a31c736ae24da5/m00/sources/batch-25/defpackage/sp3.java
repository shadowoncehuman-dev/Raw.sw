package defpackage;

import java.util.Collection;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sp3 extends yh7 {
    public final /* synthetic */ if4 e;
    public final /* synthetic */ Set f;
    public final /* synthetic */ Function1 g;

    public sp3(if4 if4Var, Set set, Function1 function1) {
        this.e = if4Var;
        this.f = set;
        this.g = function1;
    }

    public final /* bridge */ /* synthetic */ Object F() {
        return Unit.INSTANCE;
    }

    public final boolean i(Object obj) {
        if4 if4Var = (if4) obj;
        if4Var.getClass();
        if (if4Var == this.e) {
            return true;
        }
        ja4 ja4VarL = if4Var.L();
        ja4VarL.getClass();
        if (!(ja4VarL instanceof up3)) {
            return true;
        }
        this.f.addAll((Collection) this.g.invoke(ja4VarL));
        return false;
    }
}
