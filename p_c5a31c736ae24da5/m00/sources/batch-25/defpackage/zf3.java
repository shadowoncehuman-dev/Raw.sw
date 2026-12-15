package defpackage;

import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zf3 extends hj7 {
    public final Constructor h;

    public zf3(Constructor constructor) {
        constructor.getClass();
        this.h = constructor;
    }

    public final String c() {
        Class<?>[] parameterTypes = this.h.getParameterTypes();
        parameterTypes.getClass();
        return zk.k0(parameterTypes, "", "<init>(", ")V", qc.b0, 24);
    }
}
