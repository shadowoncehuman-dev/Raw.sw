package defpackage;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ca1 implements j37 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ t21 z;

    public /* synthetic */ ca1(Object obj, t21 t21Var, int i) {
        this.x = i;
        this.y = obj;
        this.z = t21Var;
    }

    @Override // defpackage.j37
    public final Object get() {
        int i = this.x;
        t21 t21Var = this.z;
        Object obj = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return ga1.f((Class) obj, t21Var);
            case 1:
                return ga1.f((Class) obj, t21Var);
            case 2:
                return ga1.f((Class) obj, t21Var);
            default:
                return new uc5(t21Var, ((ea1) obj).a);
        }
    }
}
