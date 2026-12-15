package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dv2 implements df4 {
    public static final dy4 b = dy4.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");
    public final pm4 a;

    public dv2(pm4 pm4Var) {
        this.a = pm4Var;
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        go2 go2Var = (go2) obj;
        pm4 pm4Var = this.a;
        if (pm4Var != null) {
            af4 af4Var = (af4) pm4Var.y;
            bf4 bf4VarA = bf4.a(go2Var);
            Object objA = af4Var.a(bf4VarA);
            ArrayDeque arrayDeque = bf4.b;
            synchronized (arrayDeque) {
                arrayDeque.offer(bf4VarA);
            }
            go2 go2Var2 = (go2) objA;
            if (go2Var2 == null) {
                af4Var.d(bf4.a(go2Var), go2Var);
            } else {
                go2Var = go2Var2;
            }
        }
        return new cf4(go2Var, new nv2(go2Var, ((Integer) hy4Var.c(b)).intValue()));
    }
}
