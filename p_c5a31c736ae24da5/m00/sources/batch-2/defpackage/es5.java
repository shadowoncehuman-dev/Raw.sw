package defpackage;

import com.facebook.react.bridge.NativeModule;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class es5 implements gs5 {
    public final /* synthetic */ LinkedHashMap a;

    public /* synthetic */ es5(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    @Override // defpackage.gs5
    public final NativeModule getModule(String str) {
        return (NativeModule) this.a.get(str);
    }
}
