package defpackage;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mf3 implements pj2 {
    public final /* synthetic */ int x;
    public final of3 y;

    public /* synthetic */ mf3(of3 of3Var, int i) {
        this.x = i;
        this.y = of3Var;
    }

    public final Object invoke() {
        int i = this.x;
        of3 of3Var = this.y;
        switch (i) {
            case 0:
                List listS = hl0.S(zc.a(of3Var.x.B, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
                return listS.isEmpty() ? pr2.y : new ed(0, listS);
            default:
                return of3Var.x.B.e();
        }
    }
}
