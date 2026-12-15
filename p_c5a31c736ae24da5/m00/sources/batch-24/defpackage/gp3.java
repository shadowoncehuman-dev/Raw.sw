package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gp3 implements pj2 {
    public final /* synthetic */ int x;
    public final hp3 y;

    public /* synthetic */ gp3(hp3 hp3Var, int i) {
        this.x = i;
        this.y = hp3Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        hp3 hp3Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                v60 v60Var = ((ua3) hp3Var.F.x).l;
                String str = hp3Var.C.a.a;
                v60Var.getClass();
                str.getClass();
                return x14.a0(new ArrayList());
            case 1:
                hp3Var.E.getClass();
                return new ArrayList(il0.j0(dr1.x, 10));
            default:
                HashMap map = new HashMap();
                for (Map.Entry entry : ((Map) qj8.n(hp3Var.G, hp3.K[0])).entrySet()) {
                    String str2 = (String) entry.getKey();
                    dz5 dz5Var = (dz5) entry.getValue();
                    tf3 tf3VarC = tf3.c(str2);
                    fu2 fu2Var = dz5Var.b;
                    hn3 hn3Var = (hn3) fu2Var.c;
                    int iOrdinal = hn3Var.ordinal();
                    if (iOrdinal == 2) {
                        map.put(tf3VarC, tf3VarC);
                    } else if (iOrdinal == 5) {
                        String str3 = (String) fu2Var.h;
                        if (hn3Var != hn3.MULTIFILE_CLASS_PART) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            map.put(tf3VarC, tf3.c(str3));
                        }
                    }
                }
                return map;
        }
    }
}
