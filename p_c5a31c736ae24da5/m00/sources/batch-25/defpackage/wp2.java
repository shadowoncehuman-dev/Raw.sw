package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wp2 extends yt0 {
    public final vp2 a;

    public wp2(vp2 vp2Var) {
        this.a = vp2Var;
    }

    public final zt0 a(Type type) {
        li7 li7Var = new li7(type);
        vp2 vp2Var = this.a;
        return new xp2(vp2Var, vp2Var.c(li7Var));
    }

    public final zt0 b(Type type, Annotation[] annotationArr, sa6 sa6Var) {
        li7 li7Var = new li7(type);
        vp2 vp2Var = this.a;
        return new pm4(vp2Var, vp2Var.c(li7Var));
    }
}
