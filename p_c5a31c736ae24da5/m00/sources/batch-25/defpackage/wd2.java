package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wd2 extends k26 {
    public static final t94 c;
    public final List a;
    public final List b;

    static {
        Pattern pattern = t94.d;
        c = ej2.m("application/x-www-form-urlencoded");
    }

    public wd2(ArrayList arrayList, ArrayList arrayList2) {
        arrayList.getClass();
        arrayList2.getClass();
        this.a = rq7.w(arrayList);
        this.b = rq7.w(arrayList2);
    }

    public final long a(p60 p60Var, boolean z) {
        v50 v50VarF;
        if (z) {
            v50VarF = new v50();
        } else {
            p60Var.getClass();
            v50VarF = p60Var.f();
        }
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                v50VarF.F0(38);
            }
            v50VarF.L0((String) list.get(i));
            v50VarF.F0(61);
            v50VarF.L0((String) this.b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = v50VarF.y;
        v50VarF.e();
        return j;
    }

    public final long contentLength() {
        return a(null, true);
    }

    public final t94 contentType() {
        return c;
    }

    public final void writeTo(p60 p60Var) {
        a(p60Var, false);
    }
}
