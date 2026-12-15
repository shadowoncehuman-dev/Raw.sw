package defpackage;

import java.io.Serializable;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jn0 {
    public String a = null;
    public int b;
    public int c;
    public Object d;
    public Serializable e;
    public Serializable f;
    public Object g;

    public jn0(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.d = hashSet;
        this.e = new HashSet();
        this.b = 0;
        this.c = 0;
        this.f = new HashSet();
        hashSet.add(nh5.a(cls));
        for (Class cls2 : clsArr) {
            oc8.f(cls2, "Null interface");
            ((HashSet) this.d).add(nh5.a(cls2));
        }
    }

    public void a(xd1 xd1Var) {
        if (((HashSet) this.d).contains(xd1Var.a)) {
            p70.s("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            ((HashSet) this.e).add(xd1Var);
        }
    }

    public kn0 b() {
        if (((yn0) this.g) != null) {
            return new kn0(this.a, new HashSet((HashSet) this.d), new HashSet((HashSet) this.e), this.b, this.c, (yn0) this.g, (HashSet) this.f);
        }
        a66.m("Missing required property: factory.");
        return null;
    }
}
