package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class bv4 {
    public Object a;

    public bv4(Object obj) {
        this.a = obj;
    }

    public void a(wj3 wj3Var, Object obj, Object obj2) {
        wj3Var.getClass();
    }

    public void b(wj3 wj3Var) {
        wj3Var.getClass();
    }

    public final void c(wj3 wj3Var, Object obj) {
        wj3Var.getClass();
        Object obj2 = this.a;
        b(wj3Var);
        this.a = obj;
        a(wj3Var, obj2, obj);
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.a + ')';
    }
}
