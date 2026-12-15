package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jw1 implements sg7, Cloneable {
    public static final jw1 z;
    public List x;
    public List y;

    static {
        jw1 jw1Var = new jw1();
        List list = Collections.EMPTY_LIST;
        jw1Var.x = list;
        jw1Var.y = list;
        z = jw1Var;
    }

    public static boolean c(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public final rg7 a(vp2 vp2Var, li7 li7Var) {
        boolean z2;
        boolean z3;
        boolean zC = c(li7Var.a);
        if (zC) {
            z2 = true;
        } else {
            b(true);
            z2 = false;
        }
        if (zC) {
            z3 = true;
        } else {
            b(false);
            z3 = false;
        }
        if (z2 || z3) {
            return new iw1(this, z3, z2, vp2Var, li7Var);
        }
        return null;
    }

    public final void b(boolean z2) {
        Iterator it = (z2 ? this.x : this.y).iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
    }

    public final Object clone() {
        try {
            return (jw1) super.clone();
        } catch (CloneNotSupportedException e) {
            p70.g(e);
            return null;
        }
    }
}
