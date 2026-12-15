package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class vd5 extends xd5 implements oj3 {
    public vd5(Class cls, String str, String str2, int i) {
        super(hb0.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // defpackage.oj3
    public final qj3 b() {
        return ((oj3) getReflected()).b();
    }

    @Override // defpackage.hb0
    public final jh3 computeReflected() {
        return iz5.a.f(this);
    }

    public Object get(Object obj) {
        return b().call(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }
}
