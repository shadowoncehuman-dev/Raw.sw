package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d87 {
    public final e87 a;
    public final String b;
    public boolean c;
    public r77 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public d87(e87 e87Var, String str) {
        this.a = e87Var;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = rq7.a;
        synchronized (this.a) {
            if (b()) {
                this.a.d(this);
            }
        }
    }

    public final boolean b() {
        r77 r77Var = this.d;
        if (r77Var != null && r77Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((r77) arrayList.get(size)).b) {
                r77 r77Var2 = (r77) arrayList.get(size);
                e87 e87Var = e87.h;
                if (e87.i.isLoggable(Level.FINE)) {
                    tn2.a(r77Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(r77 r77Var, long j) {
        r77Var.getClass();
        synchronized (this.a) {
            if (!this.c) {
                if (e(r77Var, j, false)) {
                    this.a.d(this);
                }
            } else if (r77Var.b) {
                e87 e87Var = e87.h;
                if (e87.i.isLoggable(Level.FINE)) {
                    tn2.a(r77Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                e87 e87Var2 = e87.h;
                if (e87.i.isLoggable(Level.FINE)) {
                    tn2.a(r77Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045 */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 */
    /* JADX WARN: Code duplicated, block: B:20:0x0053 */
    /* JADX WARN: Code duplicated, block: B:25:0x006c */
    /* JADX WARN: Code duplicated, block: B:28:0x007a */
    /* JADX WARN: Code duplicated, block: B:31:0x0080 */
    /* JADX WARN: Code duplicated, block: B:34:0x0089 */
    /* JADX WARN: Code duplicated, block: B:39:0x007d */
    /* JADX WARN: Code duplicated, block: B:40:0x007e */
    public final boolean e(r77 r77Var, long j, boolean z) {
        Iterator it;
        int size;
        String strConcat;
        r77Var.getClass();
        d87 d87Var = r77Var.c;
        if (d87Var != this) {
            if (d87Var != null) {
                a66.m("task is in multiple queues");
                return false;
            }
            r77Var.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(r77Var);
        if (iIndexOf == -1) {
            r77Var.d = j2;
            e87 e87Var = e87.h;
            if (e87.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(tn2.l(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(tn2.l(j2 - jNanoTime));
                }
                tn2.a(r77Var, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((r77) it.next()).d - jNanoTime > j) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, r77Var);
            if (size == 0) {
                return true;
            }
        } else if (r77Var.d <= j2) {
            e87 e87Var2 = e87.h;
            if (e87.i.isLoggable(Level.FINE)) {
                tn2.a(r77Var, this, "already scheduled");
                return false;
            }
        } else {
            arrayList.remove(iIndexOf);
            r77Var.d = j2;
            e87 e87Var3 = e87.h;
            if (e87.i.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(tn2.l(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(tn2.l(j2 - jNanoTime));
                }
                tn2.a(r77Var, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((r77) it.next()).d - jNanoTime > j) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, r77Var);
            if (size == 0) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        byte[] bArr = rq7.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.d(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
