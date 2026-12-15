package defpackage;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gz5 implements pj2 {
    public static final yk4 z = new yk4(4);
    public final pj2 x;
    public volatile SoftReference y;

    public gz5(Object obj, pj2 pj2Var) {
        if (pj2Var == null) {
            p70.s("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            throw null;
        }
        this.y = null;
        this.x = pj2Var;
        if (obj != null) {
            this.y = new SoftReference(obj);
        }
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        Object obj;
        Object obj2 = z;
        SoftReference softReference = this.y;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object objInvoke = this.x.invoke();
        if (objInvoke != null) {
            obj2 = objInvoke;
        }
        this.y = new SoftReference(obj2);
        return objInvoke;
    }
}
