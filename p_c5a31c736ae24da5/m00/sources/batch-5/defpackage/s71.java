package defpackage;

import android.graphics.Bitmap;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s71 implements Cloneable, Closeable {
    public static final lp1 B = new lp1(17);
    public static final pr2 C = new pr2(17);
    public final Throwable A;
    public boolean x = false;
    public final bo6 y;
    public final dk0 z;

    public s71(bo6 bo6Var, dk0 dk0Var, Throwable th) {
        int i;
        boolean z;
        bo6Var.getClass();
        this.y = bo6Var;
        synchronized (bo6Var) {
            synchronized (bo6Var) {
                i = bo6Var.b;
                z = i > 0;
            }
            this.z = dk0Var;
            this.A = th;
        }
        if (!z) {
            throw new ao6("Null shared reference");
        }
        bo6Var.b = i + 1;
        this.z = dk0Var;
        this.A = th;
    }

    public static void B(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                w((s71) it.next());
            }
        }
    }

    public static boolean Z(s71 s71Var) {
        return s71Var != null && s71Var.K();
    }

    public static s71 m0(Closeable closeable) {
        return o0(closeable, B, C);
    }

    public static s71 o0(Object obj, e46 e46Var, dk0 dk0Var) {
        if (obj == null) {
            return null;
        }
        dk0Var.y();
        if (!(obj instanceof Bitmap)) {
            boolean z = obj instanceof bk0;
        }
        return new s71(obj, e46Var, dk0Var, null, true);
    }

    public static s71 q(s71 s71Var) {
        if (s71Var != null) {
            return s71Var.p();
        }
        return null;
    }

    public static void w(s71 s71Var) {
        if (s71Var != null) {
            s71Var.close();
        }
    }

    public final synchronized Object J() {
        Object objA;
        q58.w(!this.x);
        objA = this.y.a();
        objA.getClass();
        return objA;
    }

    public synchronized boolean K() {
        return !this.x;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x002f */
    /* JADX WARN: Code duplicated, block: B:30:0x0038 */
    /* JADX WARN: Code duplicated, block: B:32:0x003c */
    /* JADX WARN: Code duplicated, block: B:37:0x004a */
    /* JADX WARN: Code duplicated, block: B:40:0x005c */
    /* JADX WARN: Code duplicated, block: B:42:0x0062 */
    /* JADX WARN: Code duplicated, block: B:43:0x0066 */
    /* JADX WARN: Code duplicated, block: B:51:0x0079 */
    /* JADX WARN: Code duplicated, block: B:65:0x0030 */
    /* JADX WARN: Code duplicated, block: B:68:0x0042 */
    /* JADX WARN: Code duplicated, block: B:71:? */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i;
        boolean z;
        int i2;
        Object obj;
        e46 e46Var;
        IdentityHashMap identityHashMap;
        Integer num;
        synchronized (this) {
            try {
                if (this.x) {
                    return;
                }
                this.x = true;
                bo6 bo6Var = this.y;
                synchronized (bo6Var) {
                    synchronized (bo6Var) {
                        i = bo6Var.b;
                        z = i > 0;
                    }
                    if (i2 == 0) {
                        synchronized (bo6Var) {
                            obj = bo6Var.a;
                            bo6Var.a = null;
                        }
                        if (obj != null) {
                            e46Var = bo6Var.c;
                            if (e46Var != null) {
                                e46Var.c(obj);
                            }
                            identityHashMap = bo6.d;
                            synchronized (identityHashMap) {
                                try {
                                    num = (Integer) identityHashMap.get(obj);
                                    if (num == null) {
                                        g12.w("SharedReference", "No entry in sLiveObjects for value of type %s", new Object[]{obj.getClass()});
                                    } else if (num.intValue() == 1) {
                                        identityHashMap.remove(obj);
                                    } else {
                                        identityHashMap.put(obj, Integer.valueOf(num.intValue() - 1));
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                }
                if (!z) {
                    throw new ao6("Null shared reference");
                }
                q58.s(Boolean.valueOf(i > 0));
                i2 = bo6Var.b - 1;
                bo6Var.b = i2;
                if (i2 == 0) {
                    synchronized (bo6Var) {
                        obj = bo6Var.a;
                        bo6Var.a = null;
                        if (obj != null) {
                            e46Var = bo6Var.c;
                            if (e46Var != null) {
                                e46Var.c(obj);
                            }
                            identityHashMap = bo6.d;
                            synchronized (identityHashMap) {
                                try {
                                    num = (Integer) identityHashMap.get(obj);
                                    if (num == null) {
                                        g12.w("SharedReference", "No entry in sLiveObjects for value of type %s", new Object[]{obj.getClass()});
                                    } else if (num.intValue() == 1) {
                                        identityHashMap.remove(obj);
                                    } else {
                                        identityHashMap.put(obj, Integer.valueOf(num.intValue() - 1));
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public final s71 clone() {
        q58.w(K());
        return new s71(this.y, this.z, this.A != null ? new Throwable() : null);
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.x) {
                    super.finalize();
                    return;
                }
                Object objA = this.y.a();
                g12.u("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", new Object[]{Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.y)), objA == null ? null : objA.getClass().getName()});
                dk0 dk0Var = this.z;
                if (dk0Var != null) {
                    dk0Var.I(this.y, this.A);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    public synchronized s71 p() {
        if (!K()) {
            return null;
        }
        return clone();
    }

    public s71(Object obj, e46 e46Var, dk0 dk0Var, Throwable th, boolean z) {
        this.y = new bo6(obj, e46Var, z);
        this.z = dk0Var;
        this.A = th;
    }
}
