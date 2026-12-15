package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i22 extends jc6 {
    public final HashMap B = new HashMap();

    @Override // defpackage.jc6
    public final gc6 a(Object obj) {
        return (gc6) this.B.get(obj);
    }

    @Override // defpackage.jc6
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.B.remove(obj);
        return objB;
    }
}
