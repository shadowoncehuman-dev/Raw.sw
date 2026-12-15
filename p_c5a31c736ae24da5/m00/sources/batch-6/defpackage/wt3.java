package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class wt3 {
    public final /* synthetic */ gi4 A;
    public final jv4 x;
    public boolean y;
    public int z = -1;

    public wt3(gi4 gi4Var, jv4 jv4Var) {
        this.A = gi4Var;
        this.x = jv4Var;
    }

    public final void a(boolean z) {
        if (z == this.y) {
            return;
        }
        this.y = z;
        int i = z ? 1 : -1;
        gi4 gi4Var = this.A;
        int i2 = gi4Var.c;
        gi4Var.c = i + i2;
        if (!gi4Var.d) {
            gi4Var.d = true;
            while (true) {
                try {
                    int i3 = gi4Var.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        gi4Var.e();
                    } else if (z3) {
                        gi4Var.f();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    gi4Var.d = false;
                    throw th;
                }
            }
            gi4Var.d = false;
        }
        if (this.y) {
            gi4Var.c(this);
        }
    }

    public boolean c(gr3 gr3Var) {
        return false;
    }

    public abstract boolean d();

    public void b() {
    }
}
