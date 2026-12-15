package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pl2 implements qc4 {
    public static final pl2 b = new pl2(0);
    public final /* synthetic */ int a;

    public /* synthetic */ pl2(int i) {
        this.a = i;
    }

    @Override // defpackage.qc4
    public final wl5 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!yl2.class.isAssignableFrom(cls)) {
                    p70.s("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (wl5) yl2.d(cls.asSubclass(yl2.class)).c(3);
                } catch (Exception e) {
                    a66.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.qc4
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return yl2.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
