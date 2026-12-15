package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p53 extends ku1 {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p53(int i, int i2, dp1 dp1Var, mw5 mw5Var) {
        super(i, i2);
        dp1Var.getClass();
        mw5Var.getClass();
        this.b = dp1Var;
        this.c = mw5Var;
    }

    public boolean canCoalesce() {
        switch (this.a) {
            case 2:
                return false;
            case 3:
                return false;
            default:
                return super.canCoalesce();
        }
    }

    public final WritableMap getEventData() {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putMap("insets", ua1.i((dp1) obj));
                mw5 mw5Var = (mw5) obj2;
                mw5Var.getClass();
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putDouble("x", ak4.A(mw5Var.a));
                writableMapCreateMap2.putDouble("y", ak4.A(mw5Var.b));
                writableMapCreateMap2.putDouble("width", ak4.A(mw5Var.c));
                writableMapCreateMap2.putDouble("height", ak4.A(mw5Var.d));
                writableMapCreateMap.putMap("frame", writableMapCreateMap2);
                return writableMapCreateMap;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return (WritableMap) obj2;
            case 2:
                WritableMap writableMapCreateMap3 = Arguments.createMap();
                writableMapCreateMap3.putString("groupId", (String) obj);
                WritableArray writableArrayCreateArray = Arguments.createArray();
                Iterator it = ((ArrayList) obj2).iterator();
                while (it.hasNext()) {
                    writableArrayCreateArray.pushString((String) it.next());
                }
                writableMapCreateMap3.putArray("selectedIds", writableArrayCreateArray);
                return writableMapCreateMap3;
            default:
                WritableMap writableMapCreateMap4 = Arguments.createMap();
                q67 q67Var = (q67) obj;
                writableMapCreateMap4.putString("selectedScreenKey", q67Var.a);
                writableMapCreateMap4.putInt("provenance", q67Var.b);
                writableMapCreateMap4.putString("preventedScreenKey", (String) obj2);
                return writableMapCreateMap4;
        }
    }

    public final String getEventName() {
        switch (this.a) {
            case 0:
                return "topInsetsChange";
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return (String) this.b;
            case 2:
                return "topToolbarMenuGroupSelectionChange";
            default:
                return "topTabSelectionPrevented";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p53(int i, int i2, String str, ArrayList arrayList) {
        super(i, i2);
        str.getClass();
        this.b = str;
        this.c = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p53(int i, int i2, q67 q67Var, String str) {
        super(i, i2);
        q67Var.getClass();
        this.b = q67Var;
        this.c = str;
    }

    public p53(int i, int i2, String str, WritableMap writableMap) {
        super(i, i2);
        this.b = str;
        this.c = writableMap;
    }
}
