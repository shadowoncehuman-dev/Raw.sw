package defpackage;

import com.facebook.imageutils.JfifUtil;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ba7 implements ub5 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public ba7(ub5 ub5Var, ca7 ca7Var) {
        this.a = 0;
        ub5Var.getClass();
        ca7Var.getClass();
        this.b = ub5Var;
        this.c = ca7Var;
    }

    @Override // defpackage.ub5
    public final void b(ax axVar, ky kyVar) {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                axVar.getClass();
                kyVar.getClass();
                ej2.z();
                xb5 xb5Var = kyVar.c;
                Object obj = kyVar.l.t.A;
                nv3 nv3Var = new nv3(axVar, xb5Var, kyVar, this);
                kyVar.a(new kv2(nv3Var, 4, this));
                ca7 ca7Var = (ca7) this.c;
                synchronized (ca7Var) {
                    ((Executor) ca7Var.x).execute(nv3Var);
                }
                return;
            case 1:
                ((i36) this.b).b(new e50(this, axVar, kyVar), kyVar);
                return;
            default:
                xb5 xb5Var2 = kyVar.c;
                d23 d23Var = kyVar.a;
                kyVar.j("local", "video");
                nv3 nv3Var2 = new nv3(this, axVar, xb5Var2, kyVar, xb5Var2, kyVar, d23Var);
                kyVar.a(new x51(5, nv3Var2));
                ((Executor) this.b).execute(nv3Var2);
                return;
        }
    }

    public /* synthetic */ ba7(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
