package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class lj8 extends ko8 {
    public boolean z;

    public lj8(ni8 ni8Var) {
        super(ni8Var);
        ((ni8) ((ko8) this).y).X++;
    }

    public abstract boolean h1();

    public final void i1() {
        if (this.z) {
            return;
        }
        a66.m("Not initialized");
    }

    public final void j1() {
        if (this.z) {
            a66.m("Can't initialize twice");
        } else {
            if (h1()) {
                return;
            }
            ((ni8) ((ko8) this).y).Z.incrementAndGet();
            this.z = true;
        }
    }
}
