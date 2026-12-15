package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fo4 implements hd0 {
    public final ei7 a;
    public pj2 b;
    public final fo4 c;
    public final ai7 d;
    public final Lazy e;

    public fo4(ei7 ei7Var, pj2 pj2Var, fo4 fo4Var, ai7 ai7Var) {
        ei7Var.getClass();
        this.a = ei7Var;
        this.b = pj2Var;
        this.c = fo4Var;
        this.d = ai7Var;
        this.e = ej2.A(fq3.y, new o4(27, this));
    }

    @Override // defpackage.eh7
    public final li0 a() {
        return null;
    }

    @Override // defpackage.eh7
    public final Collection b() {
        List list = (List) this.e.getValue();
        return list == null ? dr1.x : list;
    }

    @Override // defpackage.eh7
    public final boolean c() {
        return false;
    }

    @Override // defpackage.hd0
    public final ei7 d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!fo4.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        fo4 fo4Var = (fo4) obj;
        fo4 fo4Var2 = this.c;
        if (fo4Var2 != null) {
            this = fo4Var2;
        }
        fo4 fo4Var3 = fo4Var.c;
        if (fo4Var3 != null) {
            obj = fo4Var3;
        }
        return this == obj;
    }

    @Override // defpackage.eh7
    public final gn3 g() {
        vn3 vn3VarB = this.a.b();
        vn3VarB.getClass();
        return ml6.r(vn3VarB);
    }

    @Override // defpackage.eh7
    public final List getParameters() {
        return dr1.x;
    }

    public final int hashCode() {
        fo4 fo4Var = this.c;
        return fo4Var != null ? fo4Var.hashCode() : super.hashCode();
    }

    public final String toString() {
        return "CapturedType(" + this.a + ')';
    }

    public /* synthetic */ fo4(ei7 ei7Var, if1 if1Var, ai7 ai7Var, int i) {
        this(ei7Var, (i & 2) != 0 ? null : if1Var, (fo4) null, (i & 8) != 0 ? null : ai7Var);
    }
}
