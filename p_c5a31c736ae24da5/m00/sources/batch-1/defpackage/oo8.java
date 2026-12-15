package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class oo8 extends eo8 {
    public boolean A;

    public oo8(fp8 fp8Var) {
        super(fp8Var);
        this.z.O++;
    }

    public final void h1() {
        if (this.A) {
            return;
        }
        a66.m("Not initialized");
    }

    public final void i1() {
        if (this.A) {
            a66.m("Can't initialize twice");
            return;
        }
        j1();
        this.z.P++;
        this.A = true;
    }

    public abstract void j1();
}
