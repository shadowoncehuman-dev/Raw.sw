package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xx6 extends bv4 {
    public final /* synthetic */ int b;
    public final /* synthetic */ yx6 c;

    /* JADX WARN: Illegal instructions before constructor call */
    public xx6(yx6 yx6Var, int i) {
        this.b = i;
        switch (i) {
            case 1:
                this.c = yx6Var;
                super(wx6.x);
                break;
            default:
                Boolean bool = Boolean.FALSE;
                this.c = yx6Var;
                super(bool);
                break;
        }
    }

    public final void a(wj3 wj3Var, Object obj, Object obj2) {
        wa5 preventNativeDismissChangeObserver$react_native_screens_release;
        ux6 ux6Var;
        int i = this.b;
        yx6 yx6Var = this.c;
        wj3Var.getClass();
        switch (i) {
            case 0:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue() && (preventNativeDismissChangeObserver$react_native_screens_release = yx6Var.getPreventNativeDismissChangeObserver$react_native_screens_release()) != null) {
                    ((va5) preventNativeDismissChangeObserver$react_native_screens_release).h();
                    break;
                }
                break;
            default:
                if (((wx6) obj) != ((wx6) obj2) && (ux6Var = yx6Var.getStackHost$react_native_screens_release().get()) != null) {
                    vd2 vd2Var = ux6Var.A;
                    int iOrdinal = yx6Var.getActivityMode().ordinal();
                    if (iOrdinal == 0) {
                        vd2Var.getClass();
                        vd2Var.b.add(new e95(yx6Var));
                    } else if (iOrdinal != 1) {
                        c82.b();
                    } else {
                        vd2Var.getClass();
                        vd2Var.a.add(new hh5(yx6Var));
                    }
                    break;
                }
                break;
        }
    }
}
