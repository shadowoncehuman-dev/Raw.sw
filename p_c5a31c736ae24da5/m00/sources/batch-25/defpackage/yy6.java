package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yy6 extends gh7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yy6(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    public boolean a() {
        switch (this.c) {
            case 1:
                return false;
            default:
                return super.a();
        }
    }

    public boolean e() {
        switch (this.c) {
            case 1:
                return ((Map) this.d).isEmpty();
            default:
                return super.e();
        }
    }

    public final ei7 g(eh7 eh7Var) {
        int i = this.c;
        Object obj = this.d;
        eh7Var.getClass();
        switch (i) {
            case 0:
                if (!((ArrayList) obj).contains(eh7Var)) {
                    return null;
                }
                li0 li0VarA = eh7Var.a();
                li0VarA.getClass();
                return oi7.k((ai7) li0VarA);
            default:
                return (ei7) ((Map) obj).get(eh7Var);
        }
    }
}
