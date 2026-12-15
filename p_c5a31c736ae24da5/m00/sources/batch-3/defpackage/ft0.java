package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ft0 extends ku1 {
    public final /* synthetic */ int a = 0;
    public final int b;
    public final int c;

    public ft0(int i, int i2, int i3) {
        super(-1, i);
        this.b = i2;
        this.c = i3;
    }

    public final WritableMap getEventData() {
        int i = this.a;
        int i2 = this.c;
        int i3 = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putDouble("width", ak4.A(i3));
                writableMapCreateMap.putDouble("height", ak4.A(i2));
                return writableMapCreateMap;
            default:
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap2);
                readableMapBuilder.put("start", i3);
                readableMapBuilder.put("end", i2);
                WritableMap writableMapCreateMap3 = Arguments.createMap();
                writableMapCreateMap3.putMap("selection", writableMapCreateMap2);
                return writableMapCreateMap3;
        }
    }

    public final String getEventName() {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return "topContentSizeChange";
            default:
                return "topSelectionChange";
        }
    }

    public ft0(int i, int i2, int i3, int i4) {
        super(i, i2);
        this.b = i3;
        this.c = i4;
    }
}
