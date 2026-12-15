package defpackage;

import android.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class n1 implements v21 {
    public Map a;
    public Object d = null;
    public Throwable e = null;
    public float f = 0.0f;
    public boolean c = false;
    public int b = 1;
    public final ConcurrentLinkedQueue g = new ConcurrentLinkedQueue();

    @Override // defpackage.v21
    public synchronized Object a() {
        return this.d;
    }

    @Override // defpackage.v21
    public synchronized boolean b() {
        return this.d != null;
    }

    @Override // defpackage.v21
    public boolean close() {
        synchronized (this) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                Object obj = this.d;
                this.d = null;
                if (obj != null) {
                    c(obj);
                }
                if (!g()) {
                    h();
                }
                synchronized (this) {
                    this.g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Throwable d() {
        return this.e;
    }

    public final synchronized float e() {
        return this.f;
    }

    public final synchronized boolean f() {
        return this.c;
    }

    public final synchronized boolean g() {
        return this.b != 1;
    }

    public final void h() {
        boolean z;
        synchronized (this) {
            z = this.b == 3;
        }
        boolean zM = m();
        for (Pair pair : this.g) {
            ((Executor) pair.second).execute(new m1(this, z, (e41) pair.first, zM));
        }
    }

    public final boolean i(Throwable th, Map map) {
        boolean z;
        synchronized (this) {
            if (this.c) {
                z = false;
            } else {
                z = true;
                if (this.b != 1) {
                    z = false;
                } else {
                    this.b = 3;
                    this.e = th;
                    this.a = map;
                }
            }
        }
        if (z) {
            h();
        }
        return z;
    }

    public final boolean j(float f) {
        boolean z;
        synchronized (this) {
            if (this.c || this.b != 1 || f < this.f) {
                z = false;
            } else {
                this.f = f;
                z = true;
            }
        }
        if (z) {
            for (Pair pair : this.g) {
                ((Executor) pair.second).execute(new jl2(this, (e41) pair.first, 1, false));
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0029 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0019 -> B:32:0x003c). Please report as a decompilation issue!!! */
    public final boolean k(Object obj, boolean z, Map map) {
        Throwable th;
        boolean z2;
        this.a = map;
        Object obj2 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (this.c) {
                            z2 = false;
                            if (obj != null) {
                                c(obj);
                            }
                        } else {
                            z2 = true;
                            if (this.b != 1) {
                                z2 = false;
                                if (obj != null) {
                                    c(obj);
                                }
                            } else {
                                if (z) {
                                    this.b = 2;
                                    this.f = 1.0f;
                                }
                                Object obj3 = this.d;
                                if (obj3 != obj) {
                                    try {
                                        this.d = obj;
                                        obj = obj3;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj2 = obj3;
                                        throw th;
                                    }
                                } else {
                                    obj = null;
                                }
                                if (obj != null) {
                                    c(obj);
                                }
                            }
                        }
                        if (z2) {
                            h();
                        }
                        return z2;
                    } catch (Throwable th3) {
                        obj2 = obj;
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            if (obj2 != null) {
                c(obj2);
            }
            throw th5;
        }
    }

    public final void l(e41 e41Var, Executor executor) {
        boolean z;
        e41Var.getClass();
        executor.getClass();
        synchronized (this) {
            try {
                if (this.c) {
                    return;
                }
                if (this.b == 1) {
                    this.g.add(Pair.create(e41Var, executor));
                }
                boolean z2 = b() || g() || m();
                if (z2) {
                    synchronized (this) {
                        z = this.b == 3;
                    }
                    executor.execute(new m1(this, z, e41Var, m()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean m() {
        return f() && !g();
    }

    public void c(Object obj) {
    }
}
