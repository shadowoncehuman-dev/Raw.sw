package defpackage;

import android.app.Activity;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pk3 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ qk3 y;

    public /* synthetic */ pk3(qk3 qk3Var, int i) {
        this.x = i;
        this.y = qk3Var;
    }

    public final Object invoke(Object obj) throws qv1 {
        int i = this.x;
        qk3 qk3Var = this.y;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                String str = (String) objArr[0];
                qz1 qz1Var = (qz1) qk3Var.a.getValue();
                LinkedHashSet linkedHashSet = qz1Var.b;
                str.getClass();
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
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                ((qz1) qk3Var.a.getValue()).a((String) objArr2[0]);
                return Unit.INSTANCE;
            default:
                ((Object[]) obj).getClass();
                return Boolean.valueOf(!((qz1) qk3Var.a.getValue()).b.isEmpty());
        }
    }
}
