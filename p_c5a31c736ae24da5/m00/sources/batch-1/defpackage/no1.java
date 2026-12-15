package defpackage;

import com.facebook.react.bridge.Dynamic;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class no1 extends jp4 {
    @Override // defpackage.jp4
    public final Object d(Object obj, mh mhVar, boolean z) {
        return obj instanceof Dynamic ? f((Dynamic) obj, mhVar, z) : e(obj, mhVar, z);
    }

    public abstract Object e(Object obj, mh mhVar, boolean z);

    public abstract Object f(Dynamic dynamic, mh mhVar, boolean z);
}
