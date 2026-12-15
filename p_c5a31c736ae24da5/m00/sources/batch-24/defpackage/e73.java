package defpackage;

import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e73 extends g73 implements o40 {
    public final Object d;

    public e73(Method method, Object obj) {
        super(method, dr1.x);
        this.d = obj;
    }

    @Override // defpackage.sb0
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return this.a.invoke(this.d, Arrays.copyOf(objArr, objArr.length));
    }
}
