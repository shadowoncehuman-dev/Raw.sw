package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f73 extends g73 {
    @Override // defpackage.sb0
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        Object obj = objArr[0];
        Object[] objArrY = objArr.length <= 1 ? new Object[0] : zk.Y(objArr, 1, objArr.length);
        return this.a.invoke(obj, Arrays.copyOf(objArrY, objArrY.length));
    }
}
