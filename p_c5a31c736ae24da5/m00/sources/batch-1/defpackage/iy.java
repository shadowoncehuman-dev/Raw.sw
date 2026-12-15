package defpackage;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class iy implements h85 {
    public final SparseArray A;
    public final Set B;
    public final boolean C;
    public final jl D;
    public final jl E;
    public final n85 F;
    public final String x;
    public final cb4 y;
    public final m85 z;

    public iy(cb4 cb4Var, m85 m85Var, n85 n85Var) {
        cb4Var.getClass();
        m85Var.getClass();
        n85Var.getClass();
        this.x = getClass().getSimpleName().toString();
        this.y = cb4Var;
        this.z = m85Var;
        SparseArray sparseArray = new SparseArray();
        this.A = sparseArray;
        this.F = n85Var;
        SparseIntArray sparseIntArray = new SparseIntArray(0);
        synchronized (this) {
            try {
                sparseArray.clear();
                SparseIntArray sparseIntArray2 = m85Var.a;
                if (sparseIntArray2 != null) {
                    int size = sparseIntArray2.size();
                    for (int i = 0; i < size; i++) {
                        int iKeyAt = sparseIntArray2.keyAt(i);
                        int iValueAt = sparseIntArray2.valueAt(i);
                        int i2 = sparseIntArray.get(iKeyAt, 0);
                        SparseArray sparseArray2 = this.A;
                        int iG = g(iKeyAt);
                        this.z.getClass();
                        sparseArray2.put(iKeyAt, new p50(iG, iValueAt, i2));
                    }
                    this.C = false;
                } else {
                    this.C = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.getClass();
        this.B = setNewSetFromMap;
        this.E = new jl();
        this.D = new jl();
    }

    public abstract Object a(int i);

    public abstract void b(Object obj);

    /* JADX WARN: Code duplicated, block: B:28:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae */
    /* JADX WARN: Code duplicated, block: B:35:0x00be */
    @Override // defpackage.e46
    public final void c(Object obj) {
        p50 p50Var;
        boolean z;
        boolean zL = vo4.l(2);
        obj.getClass();
        int iF = f(obj);
        int iG = g(iF);
        synchronized (this) {
            try {
                synchronized (this) {
                    p50Var = (p50) this.A.get(iF);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!this.B.remove(obj)) {
            g12.i(this.x, "release (free, value unrecognized) (object, size) = (%x, %s)", new Object[]{Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iF)});
            b(obj);
            this.F.getClass();
        } else if (p50Var != null) {
            if (p50Var.b.size() + p50Var.c <= p50Var.a && i(obj)) {
                int i = p50Var.c;
                if (i > 0) {
                    p50Var.c = i - 1;
                    p50Var.a(obj);
                } else {
                    g12.i("BUCKET", "Tried to release value %s from an empty bucket!", new Object[]{obj});
                }
                jl jlVar = this.E;
                jlVar.a++;
                jlVar.b += iG;
                this.D.a(iG);
                this.F.getClass();
                g12.a.getClass();
                if (zL) {
                    g12.o(this.x, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iF));
                }
            } else {
                if (p50Var != null) {
                    if (p50Var.c > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q58.w(z);
                    p50Var.c--;
                }
                g12.a.getClass();
                if (zL) {
                    g12.o(this.x, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iF));
                }
                b(obj);
                this.D.a(iG);
                this.F.getClass();
            }
        } else {
            if (p50Var != null) {
                if (p50Var.c > 0) {
                    z = true;
                } else {
                    z = false;
                }
                q58.w(z);
                p50Var.c--;
            }
            g12.a.getClass();
            if (zL) {
                g12.o(this.x, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iF));
            }
            b(obj);
            this.D.a(iG);
            this.F.getClass();
        }
        j();
    }

    public final synchronized p50 d(int i) {
        boolean zL = vo4.l(2);
        synchronized (this) {
            try {
                p50 p50Var = (p50) this.A.get(i);
                if (p50Var == null && this.C) {
                    g12.a.getClass();
                    if (zL) {
                        String str = this.x;
                        Integer numValueOf = Integer.valueOf(i);
                        if (zL) {
                            str.getClass();
                            vo4.o(str, 2, g12.k("creating new bucket %s", new Object[]{numValueOf}));
                        }
                    }
                    p50 p50VarK = k(i);
                    this.A.put(i, p50VarK);
                    return p50VarK;
                }
                return p50Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract int e(int i);

    public abstract int f(Object obj);

    public abstract int g(int i);

    @Override // defpackage.h85
    public final Object get(int i) throws Throwable {
        Object objA;
        Object objH;
        boolean zL = vo4.l(2);
        int iE = e(i);
        synchronized (this) {
            p50 p50VarD = d(iE);
            if (p50VarD != null && (objH = h(p50VarD)) != null) {
                if (!this.B.add(objH)) {
                    throw new IllegalStateException("Check failed.");
                }
                int iF = f(objH);
                int iG = g(iF);
                jl jlVar = this.D;
                jlVar.a++;
                jlVar.b += iG;
                this.E.a(iG);
                this.F.getClass();
                j();
                g12.a.getClass();
                if (zL) {
                    g12.o(this.x, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objH)), Integer.valueOf(iF));
                }
                return objH;
            }
            int iG2 = g(iE);
            jl jlVar2 = this.D;
            jlVar2.a++;
            jlVar2.b += iG2;
            if (p50VarD != null) {
                p50VarD.c++;
            }
            try {
                objA = a(iE);
            } catch (Throwable th) {
                synchronized (this) {
                    this.D.a(iG2);
                    p50 p50VarD2 = d(iE);
                    if (p50VarD2 != null) {
                        q58.w(p50VarD2.c > 0);
                        p50VarD2.c--;
                    }
                    if (Error.class.isInstance(th)) {
                        throw ((Throwable) Error.class.cast(th));
                    }
                    if (RuntimeException.class.isInstance(th)) {
                        throw ((Throwable) RuntimeException.class.cast(th));
                    }
                    objA = null;
                }
            }
            synchronized (this) {
                if (!this.B.add(objA)) {
                    throw new IllegalStateException("Check failed.");
                }
                this.F.getClass();
                j();
                g12.a.getClass();
                if (zL) {
                    g12.o(this.x, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objA)), Integer.valueOf(iE));
                }
            }
            objA.getClass();
            return objA;
        }
    }

    public synchronized Object h(p50 p50Var) {
        Object objB;
        objB = p50Var.b();
        if (objB != null) {
            p50Var.c++;
        }
        return objB;
    }

    public boolean i(Object obj) {
        obj.getClass();
        return true;
    }

    public final void j() {
        boolean zL = vo4.l(2);
        g12.a.getClass();
        if (zL) {
            jl jlVar = this.D;
            Integer numValueOf = Integer.valueOf(jlVar.a);
            Integer numValueOf2 = Integer.valueOf(jlVar.b);
            jl jlVar2 = this.E;
            Integer numValueOf3 = Integer.valueOf(jlVar2.a);
            Integer numValueOf4 = Integer.valueOf(jlVar2.b);
            if (zL) {
                String str = this.x;
                str.getClass();
                vo4.o(str, 2, g12.k("Used = (%d, %d); Free = (%d, %d)", new Object[]{numValueOf, numValueOf2, numValueOf3, numValueOf4}));
            }
        }
    }

    public p50 k(int i) {
        int iG = g(i);
        this.z.getClass();
        return new p50(iG, Integer.MAX_VALUE, 0);
    }
}
