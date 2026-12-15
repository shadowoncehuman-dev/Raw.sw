package defpackage;

import expo.modules.updates.db.UpdatesDatabase;
import java.util.Date;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class t60 {
    public static final Map a = y14.R(new Pair("hasEmbeddedUpdate", Boolean.TRUE));

    public static JSONObject a(bo7 bo7Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : bo7Var.i.entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("updateUrl", bo7Var.b.toString());
        jSONObject2.put("requestHeaders", jSONObject);
        jSONObject2.put("hasEmbeddedUpdate", bo7Var.g);
        return jSONObject2;
    }

    public static void b(UpdatesDatabase updatesDatabase, bo7 bo7Var) throws JSONException {
        JSONObject jSONObjectA = a(bo7Var);
        o93 o93VarX = updatesDatabase.x();
        if (o93VarX != null) {
            String string = jSONObjectA.toString();
            string.getClass();
            String str = bo7Var.a;
            str.getClass();
            e66 e66Var = o93VarX.a;
            e66Var.c();
            try {
                o93VarX.a("staticBuildData", str);
                o93VarX.c(new p93("staticBuildData", string, new Date(), str));
                e66Var.u();
            } finally {
                e66Var.h();
            }
        }
    }
}
