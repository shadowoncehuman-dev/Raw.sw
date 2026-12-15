package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bz5 extends qy5 implements aa3 {
    public final zy5 a;
    public final Annotation[] b;
    public final String c;
    public final boolean d;

    public bz5(zy5 zy5Var, Annotation[] annotationArr, String str, boolean z) {
        annotationArr.getClass();
        this.a = zy5Var;
        this.b = annotationArr;
        this.c = str;
        this.d = z;
    }

    @Override // defpackage.aa3
    public final cy5 a(nf2 nf2Var) {
        nf2Var.getClass();
        return t78.w(this.b, nf2Var);
    }

    @Override // defpackage.aa3
    public final Collection getAnnotations() {
        return t78.x(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(bz5.class.getName());
        sb.append(": ");
        sb.append(this.d ? "vararg " : "");
        String str = this.c;
        sb.append(str != null ? vi4.d(str) : null);
        sb.append(": ");
        sb.append(this.a);
        return sb.toString();
    }
}
