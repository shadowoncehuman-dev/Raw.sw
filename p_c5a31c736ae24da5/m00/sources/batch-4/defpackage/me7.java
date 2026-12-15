package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class me7 implements qx {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ me7(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ne7) obj).k = true;
                break;
            case 1:
                ((ne7) obj).k = true;
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ((ne7) obj).k = true;
                break;
            default:
                ux uxVar = (ux) obj;
                boolean z = uxVar.r.l() == 1.0f;
                if (z != uxVar.x) {
                    uxVar.x = z;
                    uxVar.o.invalidateSelf();
                }
                break;
        }
    }
}
