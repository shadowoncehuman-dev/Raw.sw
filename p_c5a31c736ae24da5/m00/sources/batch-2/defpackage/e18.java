package defpackage;

import android.os.Bundle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e18 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ g18 y;

    public /* synthetic */ e18(g18 g18Var, int i) {
        this.x = i;
        this.y = g18Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        g18 g18Var = this.y;
        switch (i) {
            case 0:
                Object obj3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                String strA = g18.a(g18Var, (String) obj3);
                mz0 mz0VarB = g18Var.b();
                mz0VarB.A.p(new kz0());
                mz0VarB.b(strA);
                vv.d(new Pair[]{new Pair("servicePackage", strA)});
                break;
            default:
                Object obj4 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj4.getClass();
                String strA2 = g18.a(g18Var, (String) obj4);
                mz0 mz0VarB2 = g18Var.b();
                if (strA2.equals(mz0VarB2.z)) {
                    mz0VarB2.a();
                    vv.d(new Pair[]{new Pair("servicePackage", strA2)});
                } else {
                    new Bundle();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
