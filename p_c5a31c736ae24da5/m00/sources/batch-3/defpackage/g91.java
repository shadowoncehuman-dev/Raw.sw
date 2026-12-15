package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g91 implements iz2 {
    public final iz2 a;
    public final l45 b;
    public final f91 c = new f91(this);
    public final HashMap d;

    public g91(c78 c78Var, l45 l45Var, HashMap map) {
        this.a = c78Var;
        this.b = l45Var;
        this.d = map;
    }

    public final bk0 a(or1 or1Var, int i, q33 q33Var, hz2 hz2Var) {
        InputStream inputStreamW;
        hz2Var.getClass();
        or1Var.m0();
        sz2 sz2VarK = or1Var.y;
        if ((sz2VarK == null || sz2VarK == sz2.c) && (inputStreamW = or1Var.w()) != null) {
            Lazy lazy = tz2.d;
            try {
                sz2VarK = q58.K(inputStreamW);
                or1Var.y = sz2VarK;
            } catch (IOException e) {
                v05.X(e);
                throw null;
            }
        }
        iz2 iz2Var = (iz2) this.d.get(sz2VarK);
        return iz2Var != null ? iz2Var.a(or1Var, i, q33Var, hz2Var) : this.c.a(or1Var, i, q33Var, hz2Var);
    }

    public final t71 b(or1 or1Var, hz2 hz2Var) {
        s71 s71VarB = this.b.b(or1Var, hz2Var.a);
        try {
            s71VarB.getClass();
            q33 q33Var = q33.d;
            or1Var.m0();
            int i = or1Var.z;
            or1Var.m0();
            int i2 = or1Var.A;
            int i3 = t71.F;
            t71 t71Var = new t71(s71VarB, q33Var, i, i2);
            Boolean bool = Boolean.FALSE;
            if (zw.z.contains("is_rounded")) {
                ((zw) t71Var).x.put("is_rounded", bool);
            }
            s71VarB.close();
            return t71Var;
        } catch (Throwable th) {
            s71.w(s71VarB);
            throw th;
        }
    }
}
