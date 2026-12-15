package defpackage;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ds5 implements gs5 {
    public final /* synthetic */ oy a;
    public final /* synthetic */ ReactApplicationContext b;

    public /* synthetic */ ds5(oy oyVar, ReactApplicationContext reactApplicationContext) {
        this.a = oyVar;
        this.b = reactApplicationContext;
    }

    @Override // defpackage.gs5
    public final NativeModule getModule(String str) {
        return this.a.getModule(str, this.b);
    }
}
