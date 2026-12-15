package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g05 extends un2 {
    public final /* synthetic */ int f;
    public final /* synthetic */ un2 g;

    public /* synthetic */ g05(un2 un2Var, int i) {
        this.f = i;
        this.g = un2Var;
    }

    public final void c(m26 m26Var, Object obj) {
        int i = this.f;
        un2 un2Var = this.g;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        un2Var.c(m26Var, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i2 = 0; i2 < length; i2++) {
                        un2Var.c(m26Var, Array.get(obj, i2));
                    }
                    break;
                }
                break;
        }
    }
}
