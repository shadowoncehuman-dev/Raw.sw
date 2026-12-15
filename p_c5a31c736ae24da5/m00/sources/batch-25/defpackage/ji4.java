package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ji4 extends xd5 implements si3, xi3 {
    public ji4(Class cls, String str, String str2, int i) {
        super(hb0.NO_RECEIVER, cls, str, str2, i);
    }

    public final qj3 b() {
        return ((si3) d()).b();
    }

    @Override // defpackage.si3
    public final ti3 c() {
        return ((si3) d()).c();
    }

    public final jh3 computeReflected() {
        return iz5.a.d(this);
    }

    public Object get(Object obj) {
        return b().call(new Object[]{obj});
    }

    public final Object invoke(Object obj) {
        return get(obj);
    }
}
