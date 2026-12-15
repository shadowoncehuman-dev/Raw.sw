package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gg extends cf2 {
    public final /* synthetic */ ng G;
    public final /* synthetic */ qg H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg(qg qgVar, qg qgVar2, ng ngVar) {
        super(qgVar2);
        this.H = qgVar;
        this.G = ngVar;
    }

    public final bp6 b() {
        return this.G;
    }

    public final boolean c() {
        qg qgVar = this.H;
        if (qgVar.getInternalPopup().a()) {
            return true;
        }
        qgVar.C.m(qgVar.getTextDirection(), qgVar.getTextAlignment());
        return true;
    }
}
