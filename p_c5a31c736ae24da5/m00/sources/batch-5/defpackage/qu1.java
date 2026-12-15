package defpackage;

import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.nativeProxy.EventHandler;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class qu1 implements pj2 {
    public final /* synthetic */ int A;
    public final /* synthetic */ WritableMap B;
    public final /* synthetic */ int x;
    public final /* synthetic */ EventHandler y;
    public final /* synthetic */ String z;

    public /* synthetic */ qu1(EventHandler eventHandler, String str, int i, WritableMap writableMap, int i2) {
        this.x = i2;
        this.y = eventHandler;
        this.z = str;
        this.A = i;
        this.B = writableMap;
    }

    public final Object invoke() {
        int i = this.x;
        WritableMap writableMap = this.B;
        int i2 = this.A;
        String str = this.z;
        EventHandler eventHandler = this.y;
        switch (i) {
            case 0:
                return EventHandler.b(eventHandler, str, i2, writableMap);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return EventHandler.a(eventHandler, str, i2, writableMap);
            default:
                return EventHandler.d(eventHandler, str, i2, writableMap);
        }
    }
}
