package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dc0 extends cc0 implements o40 {
    public final Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc0(Method method, Object obj) {
        super(method, false, 4);
        method.getClass();
        this.g = obj;
    }

    @Override // defpackage.cc0, defpackage.sb0
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return f(this.g, objArr);
    }
}
