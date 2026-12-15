package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dp3 implements pj2 {
    public final /* synthetic */ int x;
    public final fp3 y;

    public /* synthetic */ dp3(fp3 fp3Var, int i) {
        this.x = i;
        this.y = fp3Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        fp3 fp3Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                Class<?>[] declaredClasses = fp3Var.o.a.getDeclaredClasses();
                declaredClasses.getClass();
                return gl0.f1(ij6.W(ij6.V(new a92(zk.Q(declaredClasses), false, di3.O), di3.P)));
            case 1:
                List listB = fp3Var.o.b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB) {
                    if (((sy5) obj).a.isEnumConstant()) {
                        arrayList.add(obj);
                    }
                }
                int iQ = y14.Q(il0.j0(arrayList, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((sy5) obj2).c(), obj2);
                }
                return linkedHashMap;
            default:
                return ml6.G(fp3Var.b(), fp3Var.g());
        }
    }
}
