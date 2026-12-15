package defpackage;

import android.app.Activity;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ok3 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ qk3 y;

    public /* synthetic */ ok3(qk3 qk3Var, int i) {
        this.x = i;
        this.y = qk3Var;
    }

    public final Object invoke(Object obj, Object obj2) throws qv1 {
        int i = this.x;
        qk3 qk3Var = this.y;
        switch (i) {
            case 0:
                Object obj3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                String str = (String) obj3;
                qz1 qz1Var = (qz1) qk3Var.a.getValue();
                LinkedHashSet linkedHashSet = qz1Var.b;
                mh mhVar = qz1Var.a;
                if (mhVar == null) {
                    throw new qv1();
                }
                Activity activityI = mhVar.i();
                if (linkedHashSet.isEmpty()) {
                    activityI.runOnUiThread(new e7(activityI, 5));
                }
                linkedHashSet.add(str);
                return Unit.INSTANCE;
            default:
                Object obj4 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj4.getClass();
                ((qz1) qk3Var.a.getValue()).a((String) obj4);
                return Unit.INSTANCE;
        }
    }
}
