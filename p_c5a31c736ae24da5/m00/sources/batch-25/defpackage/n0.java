package defpackage;

import io.sentry.a2;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class n0 extends l0 implements Iterable {
    public y[] x;

    static {
        new u(5, n0.class);
    }

    public n0(y yVar) {
        if (yVar != null) {
            this.x = new y[]{yVar};
        } else {
            of7.p("'element' cannot be null");
            throw null;
        }
    }

    public final boolean g(l0 l0Var) {
        if (l0Var instanceof n0) {
            n0 n0Var = (n0) l0Var;
            int size = size();
            if (n0Var.size() == size) {
                for (int i = 0; i < size; i++) {
                    l0 l0VarB = this.x[i].b();
                    l0 l0VarB2 = n0Var.x[i].b();
                    if (l0VarB == l0VarB2 || l0VarB.g(l0VarB2)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int length = this.x.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 257) ^ this.x[length].b().hashCode();
        }
    }

    public final boolean i() {
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new yk(this.x);
    }

    public l0 m() {
        w01 w01Var = new w01(this.x, 0);
        w01Var.z = -1;
        return w01Var;
    }

    public l0 n() {
        w01 w01Var = new w01(this.x, 1);
        w01Var.z = -1;
        return w01Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0046 */
    public final v[] o() {
        v vVar;
        int size = size();
        v[] vVarArr = new v[size];
        for (int i = 0; i < size; i++) {
            Object obj = this.x[i];
            if (obj == null || (obj instanceof v)) {
                vVar = (v) obj;
            } else {
                vVar = null;
                if (obj instanceof y) {
                    l0 l0VarB = ((y) obj).b();
                    if (l0VarB instanceof v) {
                        vVar = (v) l0VarB;
                    } else {
                        p70.s("illegal object in getInstance: ".concat(obj.getClass().getName()));
                    }
                } else if (obj instanceof byte[]) {
                    try {
                        u uVar = v.y;
                        l0 l0VarK = l0.k((byte[]) obj);
                        uVar.z0(l0VarK);
                        vVar = (v) l0VarK;
                    } catch (IOException e) {
                        a2.i(e.getMessage(), "failed to construct BIT STRING from byte[]: ");
                    }
                } else {
                    p70.s("illegal object in getInstance: ".concat(obj.getClass().getName()));
                }
            }
            vVarArr[i] = vVar;
        }
        return vVarArr;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0046 */
    public final i0[] r() {
        i0 i0Var;
        int size = size();
        i0[] i0VarArr = new i0[size];
        for (int i = 0; i < size; i++) {
            Object obj = this.x[i];
            if (obj == null || (obj instanceof i0)) {
                i0Var = (i0) obj;
            } else {
                i0Var = null;
                if (obj instanceof y) {
                    l0 l0VarB = ((y) obj).b();
                    if (l0VarB instanceof i0) {
                        i0Var = (i0) l0VarB;
                    } else {
                        p70.s("illegal object in getInstance: ".concat(obj.getClass().getName()));
                    }
                } else if (obj instanceof byte[]) {
                    try {
                        u uVar = i0.y;
                        l0 l0VarK = l0.k((byte[]) obj);
                        uVar.z0(l0VarK);
                        i0Var = (i0) l0VarK;
                    } catch (IOException e) {
                        a2.i(e.getMessage(), "failed to construct OCTET STRING from byte[]: ");
                    }
                } else {
                    p70.s("illegal object in getInstance: ".concat(obj.getClass().getName()));
                }
            }
            i0VarArr[i] = i0Var;
        }
        return i0VarArr;
    }

    public y s(int i) {
        return this.x[i];
    }

    public int size() {
        return this.x.length;
    }

    public abstract v t();

    public final String toString() {
        int size = size();
        if (size == 0) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer("[");
        int i = 0;
        while (true) {
            stringBuffer.append(this.x[i]);
            i++;
            if (i >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public abstract i0 u();

    public abstract o0 v();

    public n0() {
        this.x = z.d;
    }

    public n0(z zVar) {
        if (zVar != null) {
            this.x = zVar.f();
        } else {
            of7.p("'elementVector' cannot be null");
            throw null;
        }
    }
}
