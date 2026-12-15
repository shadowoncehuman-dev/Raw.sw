package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class t75 implements pj6, ta0 {
    public final String a;
    public final zl2 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    public t75(String str, zl2 zl2Var, int i) {
        this.a = str;
        this.b = zl2Var;
        this.c = i;
        String[] strArr = new String[i];
        final int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            strArr[i3] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i4 = this.c;
        this.f = new List[i4];
        this.g = new boolean[i4];
        this.h = er1.x;
        pj2 pj2Var = new pj2(this) { // from class: s75
            public final /* synthetic */ t75 y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i5 = i2;
                t75 t75Var = this.y;
                switch (i5) {
                    case 0:
                        return t75Var.b.b();
                    default:
                        return Integer.valueOf(pb6.C(t75Var, (pj6[]) t75Var.j.getValue()));
                }
            }
        };
        fq3 fq3Var = fq3.y;
        this.i = ej2.A(fq3Var, pj2Var);
        this.j = ej2.A(fq3Var, new uk3(28, this));
        final int i5 = 1;
        this.k = ej2.A(fq3Var, new pj2(this) { // from class: s75
            public final /* synthetic */ t75 y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i6 = i5;
                t75 t75Var = this.y;
                switch (i6) {
                    case 0:
                        return t75Var.b.b();
                    default:
                        return Integer.valueOf(pb6.C(t75Var, (pj6[]) t75Var.j.getValue()));
                }
            }
        });
    }

    public final String a() {
        return this.a;
    }

    public final Set b() {
        return this.h.keySet();
    }

    public final int c(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public final int d() {
        return this.c;
    }

    public final String e(int i) {
        return this.e[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t75) {
            pj6 pj6Var = (pj6) obj;
            if (this.a.equals(pj6Var.a()) && Arrays.equals((pj6[]) this.j.getValue(), (pj6[]) ((t75) obj).j.getValue())) {
                int iD = pj6Var.d();
                int i = this.c;
                if (i == iD) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (t73.d(g(i2).a(), pj6Var.g(i2).a()) && t73.d(g(i2).k(), pj6Var.g(i2).k())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final List f(int i) {
        List list = this.f[i];
        return list == null ? dr1.x : list;
    }

    public final pj6 g(int i) {
        return ((ek3[]) this.i.getValue())[i].d();
    }

    public final List getAnnotations() {
        return dr1.x;
    }

    public final boolean h(int i) {
        return this.g[i];
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    public final void i(String str, boolean z) {
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public boolean isInline() {
        return false;
    }

    public final boolean isNullable() {
        return false;
    }

    public final a51 k() {
        return w17.r;
    }

    public final String toString() {
        return pb6.T(this);
    }
}
