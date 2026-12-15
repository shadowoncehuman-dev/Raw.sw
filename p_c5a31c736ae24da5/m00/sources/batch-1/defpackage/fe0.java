package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class fe0 implements m27 {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public de0 d;
    public long e;
    public long f;
    public long g;

    public fe0() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new de0(1));
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            js jsVar = new js(4, this);
            ee0 ee0Var = new ee0();
            ee0Var.E = jsVar;
            arrayDeque.add(ee0Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // defpackage.e61
    public final void b(long j) {
        this.g = j;
    }

    @Override // defpackage.m27
    public final void c(long j) {
        this.e = j;
    }

    @Override // defpackage.e61
    public final Object e() {
        t78.s(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        de0 de0Var = (de0) arrayDeque.pollFirst();
        this.d = de0Var;
        return de0Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033 */
    @Override // defpackage.e61
    public final void f(r27 r27Var) {
        t78.g(r27Var == this.d);
        de0 de0Var = (de0) r27Var;
        if (de0Var.i(4)) {
            long j = this.f;
            this.f = 1 + j;
            de0Var.H = j;
            this.c.add(de0Var);
        } else {
            long j2 = ((i61) de0Var).D;
            if (j2 != Long.MIN_VALUE) {
                long j3 = this.g;
                if (j3 == -9223372036854775807L || j2 >= j3) {
                    long j4 = this.f;
                    this.f = 1 + j4;
                    de0Var.H = j4;
                    this.c.add(de0Var);
                } else {
                    de0Var.x();
                    this.a.add(de0Var);
                }
            } else {
                long j5 = this.f;
                this.f = 1 + j5;
                de0Var.H = j5;
                this.c.add(de0Var);
            }
        }
        this.d = null;
    }

    @Override // defpackage.e61
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            boolean zIsEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.a;
            if (zIsEmpty) {
                break;
            }
            de0 de0Var = (de0) arrayDeque2.poll();
            String str = sq7.a;
            de0Var.x();
            arrayDeque.add(de0Var);
        }
        de0 de0Var2 = this.d;
        if (de0Var2 != null) {
            de0Var2.x();
            arrayDeque.add(de0Var2);
            this.d = null;
        }
    }

    public abstract j18 g();

    public abstract void h(de0 de0Var);

    @Override // defpackage.e61
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public ee0 d() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            de0 de0Var = (de0) arrayDeque2.peek();
            String str = sq7.a;
            if (((i61) de0Var).D > this.e) {
                return null;
            }
            de0 de0Var2 = (de0) arrayDeque2.poll();
            boolean zI = de0Var2.i(4);
            ArrayDeque arrayDeque3 = this.a;
            if (zI) {
                ee0 ee0Var = (ee0) arrayDeque.pollFirst();
                ee0Var.a(4);
                de0Var2.x();
                arrayDeque3.add(de0Var2);
                return ee0Var;
            }
            h(de0Var2);
            if (j()) {
                j18 j18VarG = g();
                ee0 ee0Var2 = (ee0) arrayDeque.pollFirst();
                long j = ((i61) de0Var2).D;
                ((j61) ee0Var2).z = j;
                ee0Var2.B = j18VarG;
                ee0Var2.C = j;
                de0Var2.x();
                arrayDeque3.add(de0Var2);
                return ee0Var2;
            }
            de0Var2.x();
            arrayDeque3.add(de0Var2);
        }
    }

    public abstract boolean j();

    @Override // defpackage.e61
    public void a() {
    }
}
