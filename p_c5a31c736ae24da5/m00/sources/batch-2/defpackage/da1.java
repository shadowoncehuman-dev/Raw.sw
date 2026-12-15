package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class da1 implements j37 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ da1(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final Object get() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                try {
                    return (y84) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            case 1:
                return (yt3) obj;
            case 2:
                return (ga1) obj;
            default:
                return (pa1) obj;
        }
    }
}
