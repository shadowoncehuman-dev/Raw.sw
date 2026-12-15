package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c77 extends ku1 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c77(int i, int i2, int i3) {
        super(i, i2);
        this.a = i3;
    }

    @Override // defpackage.ku1
    public boolean canCoalesce() {
        switch (this.a) {
            case 1:
                return false;
            default:
                return super.canCoalesce();
        }
    }

    @Override // defpackage.ku1
    public short getCoalescingKey() {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return (short) 0;
            default:
                return super.getCoalescingKey();
        }
    }

    @Override // defpackage.ku1
    public final WritableMap getEventData() {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                break;
        }
        return Arguments.createMap();
    }

    @Override // defpackage.ku1
    public final String getEventName() {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return "topWillDisappear";
            default:
                return "topClick";
        }
    }
}
