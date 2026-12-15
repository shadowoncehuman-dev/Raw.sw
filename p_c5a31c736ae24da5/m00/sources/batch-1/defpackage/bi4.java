package defpackage;

import android.util.Pair;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bi4 {
    public final Object a;
    public final CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public Closeable c;
    public float d;
    public int e;
    public ky f;
    public z3 g;
    public final /* synthetic */ s10 h;

    public bi4(s10 s10Var, Object obj) {
        this.h = s10Var;
        this.a = obj;
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                c82.o(e);
            }
        }
    }

    public final boolean a(ax axVar, ky kyVar) {
        bi4 bi4Var;
        Pair pairCreate = Pair.create(axVar, kyVar);
        synchronized (this) {
            try {
                s10 s10Var = this.h;
                Object obj = this.a;
                synchronized (s10Var) {
                    bi4Var = (bi4) s10Var.a.get(obj);
                }
                if (bi4Var != this) {
                    return false;
                }
                this.b.add(pairCreate);
                ArrayList arrayListK = k();
                ArrayList arrayListL = l();
                ArrayList arrayListJ = j();
                Closeable closeableC = this.c;
                float f = this.d;
                int i = this.e;
                ky.c(arrayListK);
                ky.d(arrayListL);
                ky.b(arrayListJ);
                synchronized (pairCreate) {
                    try {
                        synchronized (this) {
                            try {
                                if (closeableC != this.c) {
                                    closeableC = null;
                                } else if (closeableC != null) {
                                    closeableC = this.h.c(closeableC);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (closeableC != null) {
                            if (f > 0.0f) {
                                axVar.g(f);
                            }
                            axVar.e(i, closeableC);
                            b(closeableC);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                kyVar.a(new kv2(this, pairCreate, 1, false));
                return true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final synchronized boolean c() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((ky) ((Pair) it.next()).second).f()) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean d() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (!((ky) ((Pair) it.next()).second).g()) {
                return false;
            }
        }
        return true;
    }

    public final synchronized gb5 e() {
        gb5 gb5Var;
        gb5 gb5Var2;
        gb5Var = gb5.y;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ky kyVar = (ky) ((Pair) it.next()).second;
            synchronized (kyVar) {
                gb5Var2 = kyVar.h;
            }
            gb5.x.getClass();
            gb5Var2.getClass();
            if (gb5Var.ordinal() <= gb5Var2.ordinal()) {
                gb5Var = gb5Var2;
            }
        }
        return gb5Var;
    }

    public final void f(z3 z3Var, Throwable th) {
        synchronized (this) {
            try {
                if (this.g != z3Var) {
                    return;
                }
                this.b.clear();
                this.h.e(this.a, this);
                b(this.c);
                this.c = null;
                for (Pair pair : this.b) {
                    synchronized (pair) {
                        try {
                            Object obj = pair.second;
                            ((ky) obj).c.e((ky) obj, this.h.c, th, null);
                            ky kyVar = this.f;
                            if (kyVar != null) {
                                ((ky) pair.second).i(kyVar.f);
                            }
                            ((ax) pair.first).c(th);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void g(z3 z3Var, Closeable closeable, int i) {
        synchronized (this) {
            try {
                if (this.g != z3Var) {
                    return;
                }
                b(this.c);
                this.c = null;
                int size = this.b.size();
                int i2 = i & 1;
                if (i2 == 1) {
                    this.b.clear();
                    this.h.e(this.a, this);
                } else {
                    this.c = this.h.c(closeable);
                    this.e = i;
                }
                for (Pair pair : this.b) {
                    synchronized (pair) {
                        try {
                            if (i2 == 1) {
                                Object obj = pair.second;
                                ((ky) obj).c.g((ky) obj, this.h.c, null);
                                ky kyVar = this.f;
                                if (kyVar != null) {
                                    ((ky) pair.second).i(kyVar.f);
                                }
                                ((ky) pair.second).h(Integer.valueOf(size), this.h.d);
                            }
                            ((ax) pair.first).e(i, closeable);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(z3 z3Var, float f) {
        this.h.e.t.getClass();
        this.h.e.t.getClass();
        synchronized (this) {
            try {
                if (this.g != z3Var) {
                    return;
                }
                this.d = f;
                for (Pair pair : this.b) {
                    synchronized (pair) {
                        ((ax) pair.first).g(f);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(int i) {
        String str;
        synchronized (this) {
            try {
                boolean z = false;
                q58.s(Boolean.valueOf(this.f == null));
                q58.s(Boolean.valueOf(this.g == null));
                if (this.b.isEmpty()) {
                    this.h.e(this.a, this);
                    return;
                }
                ky kyVar = (ky) ((Pair) this.b.iterator().next()).second;
                ky kyVar2 = new ky(kyVar.a, kyVar.b, kyVar.c, kyVar.d, kyVar.e, d(), c(), e(), kyVar.l);
                this.f = kyVar2;
                kyVar2.i(kyVar.f);
                if (i == 0) {
                    throw null;
                }
                if (i != 3) {
                    ky kyVar3 = this.f;
                    int iY = bv0.y(i);
                    if (iY == 0) {
                        z = true;
                    } else if (iY != 1) {
                        if (iY == 2) {
                            throw new IllegalStateException("No boolean equivalent for UNSET");
                        }
                        if (i == 1) {
                            str = "YES";
                        } else if (i != 2) {
                            str = i != 3 ? "null" : "UNSET";
                        } else {
                            str = "NO";
                        }
                        throw new IllegalStateException("Unrecognized TriState value: ".concat(str));
                    }
                    kyVar3.h(Boolean.valueOf(z), "started_as_prefetch");
                }
                z3 z3Var = new z3(1, this);
                this.g = z3Var;
                this.h.b.b(z3Var, this.f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized ArrayList j() {
        ky kyVar = this.f;
        ArrayList arrayList = null;
        if (kyVar == null) {
            return null;
        }
        boolean zC = c();
        synchronized (kyVar) {
            if (zC != kyVar.i) {
                kyVar.i = zC;
                arrayList = new ArrayList(kyVar.k);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList k() {
        ky kyVar = this.f;
        ArrayList arrayList = null;
        if (kyVar == null) {
            return null;
        }
        boolean zD = d();
        synchronized (kyVar) {
            if (zD != kyVar.g) {
                kyVar.g = zD;
                arrayList = new ArrayList(kyVar.k);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList l() {
        ky kyVar = this.f;
        ArrayList arrayList = null;
        if (kyVar == null) {
            return null;
        }
        gb5 gb5VarE = e();
        synchronized (kyVar) {
            if (gb5VarE != kyVar.h) {
                kyVar.h = gb5VarE;
                arrayList = new ArrayList(kyVar.k);
            }
        }
        return arrayList;
    }
}
