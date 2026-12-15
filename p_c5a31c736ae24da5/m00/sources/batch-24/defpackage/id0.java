package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class id0 implements hd0 {
    public final ei7 a;
    public fo4 b;

    public id0(ei7 ei7Var) {
        ei7Var.getClass();
        this.a = ei7Var;
        ei7Var.a();
    }

    @Override // defpackage.eh7
    public final /* bridge */ /* synthetic */ li0 a() {
        return null;
    }

    @Override // defpackage.eh7
    public final Collection b() {
        ei7 ei7Var = this.a;
        vn3 vn3VarB = ei7Var.a() == fs7.B ? ei7Var.b() : g().p();
        vn3VarB.getClass();
        return hl0.S(vn3VarB);
    }

    @Override // defpackage.eh7
    public final boolean c() {
        return false;
    }

    @Override // defpackage.hd0
    public final ei7 d() {
        return this.a;
    }

    @Override // defpackage.eh7
    public final gn3 g() {
        gn3 gn3VarG = this.a.b().L().g();
        gn3VarG.getClass();
        return gn3VarG;
    }

    @Override // defpackage.eh7
    public final List getParameters() {
        return dr1.x;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.a + ')';
    }
}
