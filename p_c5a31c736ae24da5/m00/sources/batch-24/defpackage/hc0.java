package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hc0 extends cc0 {
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc0(Method method) {
        super(method, false, 6);
        this.g = 0;
        method.getClass();
    }

    @Override // defpackage.cc0, defpackage.sb0
    public final Object call(Object[] objArr) {
        int i = this.g;
        objArr.getClass();
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                d(objArr);
                return f(objArr[0], objArr.length <= 1 ? new Object[0] : zk.Y(objArr, 1, objArr.length));
            case 1:
                d(objArr);
                e(zk.e0(objArr));
                return f(null, objArr.length <= 1 ? new Object[0] : zk.Y(objArr, 1, objArr.length));
            default:
                d(objArr);
                return f(null, objArr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hc0(int i, int i2, Method method, boolean z) {
        super(method, z, i);
        this.g = i2;
    }
}
