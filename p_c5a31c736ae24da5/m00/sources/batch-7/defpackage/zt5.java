package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zt5 extends ku1 {
    public final /* synthetic */ int a;
    public final Serializable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt5(String str, int i, int i2, int i3) {
        super(i, i2);
        this.a = i3;
        str.getClass();
        switch (i3) {
            case 5:
                super(i, i2);
                this.b = str;
                break;
            default:
                this.b = str;
                break;
        }
    }

    public boolean canCoalesce() {
        switch (this.a) {
            case 0:
                return false;
            case 1:
                return false;
            case 2:
                return false;
            case 3:
            case 4:
            default:
                return super.canCoalesce();
            case 5:
                return false;
        }
    }

    public short getCoalescingKey() {
        switch (this.a) {
            case 3:
                return (short) 0;
            case 4:
                return (short) 0;
            case 5:
            default:
                return super.getCoalescingKey();
            case 6:
                return (short) 0;
        }
    }

    public final WritableMap getEventData() {
        int i = this.a;
        Serializable serializable = this.b;
        switch (i) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("target", getViewTag());
                writableMapCreateMap.putString("text", (String) serializable);
                return writableMapCreateMap;
            case 1:
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putString("key", (String) serializable);
                return writableMapCreateMap2;
            case 2:
                WritableMap writableMapCreateMap3 = Arguments.createMap();
                writableMapCreateMap3.putInt("target", getViewTag());
                writableMapCreateMap3.putString("text", (String) serializable);
                return writableMapCreateMap3;
            case 3:
                WritableMap writableMapCreateMap4 = Arguments.createMap();
                writableMapCreateMap4.putString("text", (String) serializable);
                return writableMapCreateMap4;
            case 4:
                WritableMap writableMapCreateMap5 = Arguments.createMap();
                writableMapCreateMap5.putString("text", (String) serializable);
                return writableMapCreateMap5;
            case 5:
                WritableMap writableMapCreateMap6 = Arguments.createMap();
                writableMapCreateMap6.putString("id", (String) serializable);
                return writableMapCreateMap6;
            default:
                WritableMap writableMapCreateMap7 = Arguments.createMap();
                writableMapCreateMap7.putString("error", ((Throwable) serializable).getMessage());
                return writableMapCreateMap7;
        }
    }

    public final String getEventName() {
        switch (this.a) {
            case 0:
                return "topEndEditing";
            case 1:
                return "topKeyPress";
            case 2:
                return "topSubmitEditing";
            case 3:
                return "topChangeText";
            case 4:
                return "topSearchButtonPress";
            case 5:
                return "topToolbarMenuItemPress";
            default:
                return "topAnimationFailure";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zt5(int i, int i2, Serializable serializable, int i3) {
        super(i, i2);
        this.a = i3;
        this.b = serializable;
    }
}
