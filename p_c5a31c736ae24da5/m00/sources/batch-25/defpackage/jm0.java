package defpackage;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jm0 implements fv0, Serializable {
    public final fv0 x;
    public final dv0 y;

    public jm0(dv0 dv0Var, fv0 fv0Var) {
        fv0Var.getClass();
        dv0Var.getClass();
        this.x = fv0Var;
        this.y = dv0Var;
    }

    public final boolean equals(Object obj) {
        boolean zD;
        if (this == obj) {
            return true;
        }
        if (obj instanceof jm0) {
            jm0 jm0Var = (jm0) obj;
            int i = 2;
            jm0 jm0Var2 = jm0Var;
            int i2 = 2;
            while (true) {
                fv0 fv0Var = jm0Var2.x;
                jm0Var2 = fv0Var instanceof jm0 ? (jm0) fv0Var : null;
                if (jm0Var2 == null) {
                    break;
                }
                i2++;
            }
            jm0 jm0Var3 = this;
            while (true) {
                fv0 fv0Var2 = jm0Var3.x;
                jm0Var3 = fv0Var2 instanceof jm0 ? (jm0) fv0Var2 : null;
                if (jm0Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    dv0 dv0Var = this.y;
                    if (!t73.d(jm0Var.get(dv0Var.getKey()), dv0Var)) {
                        zD = false;
                        break;
                    }
                    fv0 fv0Var3 = this.x;
                    if (!(fv0Var3 instanceof jm0)) {
                        fv0Var3.getClass();
                        dv0 dv0Var2 = (dv0) fv0Var3;
                        zD = t73.d(jm0Var.get(dv0Var2.getKey()), dv0Var2);
                        break;
                    }
                    this = (jm0) fv0Var3;
                }
                if (zD) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(this.x.fold(obj, function2), this.y);
    }

    public final dv0 get(ev0 ev0Var) {
        ev0Var.getClass();
        while (true) {
            dv0 dv0Var = this.y.get(ev0Var);
            if (dv0Var != null) {
                return dv0Var;
            }
            fv0 fv0Var = this.x;
            if (!(fv0Var instanceof jm0)) {
                return fv0Var.get(ev0Var);
            }
            this = (jm0) fv0Var;
        }
    }

    public final int hashCode() {
        return this.y.hashCode() + this.x.hashCode();
    }

    public final fv0 minusKey(ev0 ev0Var) {
        ev0Var.getClass();
        dv0 dv0Var = this.y;
        dv0 dv0Var2 = dv0Var.get(ev0Var);
        fv0 fv0Var = this.x;
        if (dv0Var2 != null) {
            return fv0Var;
        }
        fv0 fv0VarMinusKey = fv0Var.minusKey(ev0Var);
        if (fv0VarMinusKey == fv0Var) {
            return this;
        }
        return fv0VarMinusKey == ar1.x ? dv0Var : new jm0(dv0Var, fv0VarMinusKey);
    }

    public final fv0 plus(fv0 fv0Var) {
        fv0Var.getClass();
        return fv0Var == ar1.x ? this : (fv0) fv0Var.fold(this, new im0(1));
    }

    public final String toString() {
        return d37.k(new StringBuilder("["), (String) fold("", new im0(0)), ']');
    }
}
