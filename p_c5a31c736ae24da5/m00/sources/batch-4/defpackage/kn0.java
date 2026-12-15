package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kn0 {
    public final String a;
    public final Set b;
    public final Set c;
    public final int d;
    public final int e;
    public final yn0 f;
    public final Set g;

    public kn0(String str, Set set, Set set2, int i, int i2, yn0 yn0Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = yn0Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static jn0 a(nh5 nh5Var) {
        nh5[] nh5VarArr = new nh5[0];
        jn0 jn0Var = new jn0();
        jn0Var.a = null;
        HashSet hashSet = new HashSet();
        jn0Var.d = hashSet;
        jn0Var.e = new HashSet();
        jn0Var.b = 0;
        jn0Var.c = 0;
        jn0Var.f = new HashSet();
        hashSet.add(nh5Var);
        for (nh5 nh5Var2 : nh5VarArr) {
            oc8.f(nh5Var2, "Null interface");
        }
        Collections.addAll((HashSet) jn0Var.d, nh5VarArr);
        return jn0Var;
    }

    public static jn0 b(Class cls) {
        return new jn0(cls, new Class[0]);
    }

    public static kn0 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(nh5.a(cls));
        for (Class cls2 : clsArr) {
            oc8.f(cls2, "Null interface");
            hashSet.add(nh5.a(cls2));
        }
        return new kn0(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new in0(1, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
