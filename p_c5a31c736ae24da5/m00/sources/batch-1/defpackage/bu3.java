package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bu3 {
    public final c95 a;
    public final List b;
    public final String c;

    public bu3(Class cls, Class cls2, Class cls3, List list, c95 c95Var) {
        this.a = c95Var;
        if (list.isEmpty()) {
            p70.s("Must not be empty.");
            throw null;
        }
        this.b = list;
        this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final p36 a(int i, int i2, q21 q21Var, hy4 hy4Var, d68 d68Var) {
        c95 c95Var = this.a;
        List list = (List) c95Var.f();
        xq7.j(list, "Argument must not be null");
        try {
            List list2 = this.b;
            int size = list2.size();
            p36 p36VarA = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    p36VarA = ((t51) list2.get(i3)).a(i, i2, q21Var, hy4Var, d68Var);
                } catch (yn2 e) {
                    list.add(e);
                }
                if (p36VarA != null) {
                    break;
                }
            }
            if (p36VarA == null) {
                throw new yn2(this.c, new ArrayList(list));
            }
            c95Var.c(list);
            return p36VarA;
        } catch (Throwable th) {
            c95Var.c(list);
            throw th;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + '}';
    }
}
