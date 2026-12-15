package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r20 extends ku1 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r20(int i, int i2, int i3) {
        super(i, i2);
        this.a = i3;
    }

    public boolean canCoalesce() {
        switch (this.a) {
            case 0:
                return false;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
            case 2:
            default:
                return super.canCoalesce();
            case 3:
                return false;
            case 4:
                return false;
            case 5:
                return false;
            case 6:
                return false;
            case 7:
                return false;
            case 8:
                return false;
            case 9:
                return false;
        }
    }

    public boolean experimental_isSynchronous() {
        switch (this.a) {
            case 7:
                return true;
            default:
                return super.experimental_isSynchronous();
        }
    }

    public short getCoalescingKey() {
        switch (this.a) {
            case 10:
                return (short) 0;
            case 11:
                return (short) 0;
            case 12:
                return (short) 0;
            case 13:
            case 14:
            case 15:
            case 25:
            default:
                return super.getCoalescingKey();
            case 16:
                return (short) 0;
            case 17:
                return (short) 0;
            case 18:
                return (short) 0;
            case 19:
                return (short) 0;
            case 20:
                return (short) 0;
            case 21:
                return (short) 0;
            case 22:
                return (short) 0;
            case 23:
                return (short) 0;
            case 24:
                return (short) 0;
            case 26:
                return (short) 0;
            case 27:
                return (short) 0;
            case 28:
                return (short) 0;
            case 29:
                return (short) 0;
        }
    }

    public final WritableMap getEventData() {
        switch (this.a) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("target", getViewTag());
                return writableMapCreateMap;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return Arguments.createMap();
            case 2:
                return Arguments.createMap();
            case 3:
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putInt("target", getViewTag());
                return writableMapCreateMap2;
            case 4:
                return Arguments.createMap();
            case 5:
                return Arguments.createMap();
            case 6:
                return Arguments.createMap();
            case 7:
                return Arguments.createMap();
            case 8:
                return Arguments.createMap();
            case 9:
                return Arguments.createMap();
            case 10:
                return Arguments.createMap();
            case 11:
                return Arguments.createMap();
            case 12:
                return Arguments.createMap();
            case 13:
                return Arguments.createMap();
            case 14:
                return Arguments.createMap();
            case 15:
                return Arguments.createMap();
            case 16:
                return Arguments.createMap();
            case 17:
                return Arguments.createMap();
            case 18:
                WritableMap writableMapCreateMap3 = Arguments.createMap();
                writableMapCreateMap3.putInt("dismissCount", 1);
                return writableMapCreateMap3;
            case 19:
                return Arguments.createMap();
            case 20:
                return Arguments.createMap();
            case 21:
                return Arguments.createMap();
            case 22:
                return Arguments.createMap();
            case 23:
                return Arguments.createMap();
            case 24:
                return Arguments.createMap();
            case 25:
                return Arguments.createMap();
            case 26:
                return Arguments.createMap();
            case 27:
                return Arguments.createMap();
            case 28:
                return Arguments.createMap();
            default:
                return Arguments.createMap();
        }
    }

    public final String getEventName() {
        switch (this.a) {
            case 0:
                return "topBlur";
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return "topDrawerClose";
            case 2:
                return "topDrawerOpen";
            case 3:
                return "topFocus";
            case 4:
                return "topDidAppear";
            case 5:
                return "topDidDisappear";
            case 6:
                return "topNativeDismiss";
            case 7:
                return "topSyncFlush";
            case 8:
                return "topWillAppear";
            case 9:
                return "topWillDisappear";
            case 10:
                return "topAttached";
            case 11:
                return "topHeaderBackButtonClicked";
            case 12:
                return "topDetached";
            case 13:
                return "topAnimationLoaded";
            case 14:
                return "topRefresh";
            case 15:
                return "topRequestClose";
            case 16:
                return "topAppear";
            case 17:
                return "topDisappear";
            case 18:
                return "topDismissed";
            case 19:
                return "topWillAppear";
            case 20:
                return "topWillDisappear";
            case 21:
                return "topSearchBlur";
            case 22:
                return "topClose";
            case 23:
                return "topSearchFocus";
            case 24:
                return "topOpen";
            case 25:
                return "topShow";
            case 26:
                return "topFinishTransitioning";
            case 27:
                return "topDidAppear";
            case 28:
                return "topDidDisappear";
            default:
                return "topWillAppear";
        }
    }
}
