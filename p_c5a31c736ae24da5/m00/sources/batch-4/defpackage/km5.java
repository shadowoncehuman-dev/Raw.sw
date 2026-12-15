package defpackage;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class km5 extends ku1 {
    public final /* synthetic */ int a;
    public final WritableMap b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km5(int i, WritableMap writableMap, int i2) {
        super(i);
        this.a = i2;
        switch (i2) {
            case 11:
                super(i);
                this.b = writableMap;
                writableMap.putString("navigationType", "other");
                writableMap.putBoolean("isTopFrame", true);
                break;
            default:
                writableMap.getClass();
                this.b = writableMap;
                break;
        }
    }

    public boolean canCoalesce() {
        switch (this.a) {
            case 1:
                return false;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return false;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return false;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return false;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return false;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return false;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return false;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return false;
            case 9:
                return false;
            case 10:
                return false;
            case 11:
                return false;
            default:
                return super.canCoalesce();
        }
    }

    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        int i = this.a;
        WritableMap writableMap = this.b;
        switch (i) {
            case 1:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), writableMap);
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), writableMap);
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), writableMap);
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), writableMap);
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), writableMap);
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), writableMap);
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), writableMap);
                break;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), "topMessage", writableMap);
                break;
            case 9:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), writableMap);
                break;
            case 10:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), internal_getEventNameCompat(), writableMap);
                break;
            case 11:
                rCTEventEmitter.getClass();
                rCTEventEmitter.receiveEvent(getViewTag(), "topShouldStartLoadWithRequest", writableMap);
                break;
            default:
                super.dispatch(rCTEventEmitter);
                break;
        }
    }

    public short getCoalescingKey() {
        switch (this.a) {
            case 1:
                return (short) 0;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return (short) 0;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return (short) 0;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return (short) 0;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return (short) 0;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return (short) 0;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return (short) 0;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return (short) 0;
            case 9:
                return (short) 0;
            case 10:
                return (short) 0;
            case 11:
                return (short) 0;
            default:
                return super.getCoalescingKey();
        }
    }

    public WritableMap getEventData() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return super.getEventData();
        }
    }

    public final String getEventName() {
        switch (this.a) {
            case 0:
                return "topAccessibilityAction";
            case 1:
                return "topLoadingSubResourceError";
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return "topCustomMenuSelection";
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return "topHttpError";
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return "topLoadingError";
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return "topLoadingFinish";
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return "topLoadingProgress";
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return "topLoadingStart";
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return "topMessage";
            case 9:
                return "topOpenWindow";
            case 10:
                return "topRenderProcessGone";
            default:
                return "topShouldStartLoadWithRequest";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ km5(int i, WritableMap writableMap, int i2, boolean z) {
        super(i);
        this.a = i2;
        this.b = writableMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km5(WritableMap writableMap, int i, int i2) {
        super(i, i2);
        this.a = 0;
        this.b = writableMap;
    }
}
