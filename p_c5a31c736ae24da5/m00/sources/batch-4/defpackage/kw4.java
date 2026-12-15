package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kw4 extends ku1 {
    public final /* synthetic */ int a;
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kw4(int i, int i2, int i3, boolean z) {
        super(i, i2);
        this.a = i3;
        this.b = z;
    }

    public short getCoalescingKey() {
        switch (this.a) {
            case 0:
                return (short) 0;
            default:
                return super.getCoalescingKey();
        }
    }

    public final WritableMap getEventData() {
        int i = this.a;
        boolean z = this.b;
        switch (i) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putBoolean("isCancelled", z);
                return writableMapCreateMap;
            default:
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putInt("target", getViewTag());
                writableMapCreateMap2.putBoolean("value", z);
                return writableMapCreateMap2;
        }
    }

    public final String getEventName() {
        switch (this.a) {
            case 0:
                return "topAnimationFinish";
            default:
                return "topChange";
        }
    }
}
