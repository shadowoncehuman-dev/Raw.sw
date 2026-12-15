package defpackage;

import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rz1 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ sz1 y;

    public /* synthetic */ rz1(sz1 sz1Var, int i) {
        this.x = i;
        this.y = sz1Var;
    }

    public final Object invoke() {
        int i = this.x;
        sz1 sz1Var = this.y;
        switch (i) {
            case 0:
                c1 c1Var = new c1(14, new WeakReference(sz1Var));
                sz1.c.add(c1Var);
                sz1Var.a = c1Var;
                break;
            default:
                LinkedHashSet linkedHashSet = sz1.c;
                c1 c1Var2 = sz1Var.a;
                yh7.e(linkedHashSet);
                linkedHashSet.remove(c1Var2);
                break;
        }
        return Unit.INSTANCE;
    }
}
