package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class dy6 extends ku1 {
    public final String a;

    public dy6(String str, int i, int i2, String str2) {
        super(i, i2);
        this.a = str;
    }

    @Override // defpackage.ku1
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // defpackage.ku1
    public WritableMap getEventData() {
        return Arguments.createMap();
    }

    @Override // defpackage.ku1
    public final String getEventName() {
        return this.a;
    }
}
