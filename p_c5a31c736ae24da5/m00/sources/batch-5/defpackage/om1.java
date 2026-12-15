package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class om1 extends ku1 {
    public final /* synthetic */ int a;
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ om1(int i, int i2, int i3, int i4) {
        super(i, i2);
        this.a = i4;
        this.b = i3;
    }

    public boolean canCoalesce() {
        switch (this.a) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return false;
            default:
                return super.canCoalesce();
        }
    }

    public final WritableMap getEventData() {
        int i = this.a;
        int i2 = this.b;
        switch (i) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("drawerState", i2);
                return writableMapCreateMap;
            default:
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putInt("index", i2);
                return writableMapCreateMap2;
        }
    }

    public final String getEventName() {
        switch (this.a) {
            case 0:
                return "topDrawerStateChanged";
            default:
                return "topDetentChanged";
        }
    }
}
