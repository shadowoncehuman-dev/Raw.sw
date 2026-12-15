package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tg7 implements sg7 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Class y;
    public final /* synthetic */ rg7 z;

    public /* synthetic */ tg7(Class cls, rg7 rg7Var, int i) {
        this.x = i;
        this.y = cls;
        this.z = rg7Var;
    }

    public final rg7 a(vp2 vp2Var, li7 li7Var) {
        int i = this.x;
        Class cls = this.y;
        switch (i) {
            case 0:
                if (li7Var.a == cls) {
                    return this.z;
                }
                return null;
            default:
                Class<?> cls2 = li7Var.a;
                if (cls.isAssignableFrom(cls2)) {
                    return new vk(this, cls2);
                }
                return null;
        }
    }

    public final String toString() {
        int i = this.x;
        rg7 rg7Var = this.z;
        Class cls = this.y;
        switch (i) {
            case 0:
                return "Factory[type=" + cls.getName() + ",adapter=" + rg7Var + "]";
            default:
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + rg7Var + "]";
        }
    }
}
