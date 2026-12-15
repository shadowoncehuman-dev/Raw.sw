package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dq0 implements w76, li4 {
    public Throwable A;
    public final w76 x;
    public final li4 y;
    public fv0 z;

    public dq0(w76 w76Var) {
        ni4 ni4Var = new ni4();
        w76Var.getClass();
        this.x = w76Var;
        this.y = ni4Var;
    }

    @Override // defpackage.w76
    public final j86 B0(String str) {
        str.getClass();
        return this.x.B0(str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        this.x.close();
    }

    @Override // defpackage.li4
    public final Object e(tt0 tt0Var) {
        return this.y.e(tt0Var);
    }

    @Override // defpackage.li4
    public final void i(Object obj) {
        this.y.i(null);
    }

    @Override // defpackage.w76
    public final boolean j0() {
        return this.x.j0();
    }

    public final void p(StringBuilder sb) {
        if (this.z == null && this.A == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
            return;
        }
        sb.append("\t\tStatus: Acquired connection");
        sb.append('\n');
        fv0 fv0Var = this.z;
        if (fv0Var != null) {
            sb.append("\t\tCoroutine: " + fv0Var);
            sb.append('\n');
        }
        Throwable th = this.A;
        if (th != null) {
            sb.append("\t\tAcquired:");
            sb.append('\n');
            Iterator it = gl0.x0(1, m17.w0(hl0.b0(th))).iterator();
            while (it.hasNext()) {
                sb.append("\t\t" + ((String) it.next()));
                sb.append('\n');
            }
        }
    }

    public final String toString() {
        return this.x.toString();
    }
}
