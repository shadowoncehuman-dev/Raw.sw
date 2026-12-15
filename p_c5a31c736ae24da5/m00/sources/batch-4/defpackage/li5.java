package defpackage;

import android.view.ActionMode;
import android.view.MenuItem;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.WritableMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class li5 implements ValueCallback {
    public final /* synthetic */ MenuItem a;
    public final /* synthetic */ WritableMap b;
    public final /* synthetic */ ActionMode c;
    public final /* synthetic */ mi5 d;

    public li5(mi5 mi5Var, MenuItem menuItem, WritableMap writableMap, ActionMode actionMode) {
        this.d = mi5Var;
        this.a = menuItem;
        this.b = writableMap;
        this.c = actionMode;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String string;
        String str = (String) obj;
        oi5 oi5Var = this.d.b;
        Map map = (Map) oi5Var.K.get(this.a.getItemId());
        String str2 = (String) map.get("label");
        WritableMap writableMap = this.b;
        writableMap.putString("label", str2);
        writableMap.putString("key", (String) map.get("key"));
        try {
            string = new JSONObject(str).getString("selection");
        } catch (JSONException unused) {
            string = "";
        }
        writableMap.putString("selectedText", string);
        oi5Var.a(oi5Var, new km5(zi5.a(oi5Var), writableMap, 2));
        this.c.finish();
    }
}
