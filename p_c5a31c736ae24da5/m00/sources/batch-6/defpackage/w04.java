package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class w04 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    public /* synthetic */ w04(String str, int i, String str2) {
        this.x = i;
        this.y = str;
        this.z = str2;
    }

    public final Object invoke(Object obj) throws Exception {
        int i = this.x;
        String str = this.z;
        String str2 = this.y;
        switch (i) {
            case 0:
                String str3 = (String) obj;
                JSONObject jSONObject = str3 != null ? new JSONObject(str3) : null;
                LinkedHashMap linkedHashMap = jSONObject != null ? new LinkedHashMap(hj7.d(jSONObject)) : new LinkedHashMap();
                if (str2 != null) {
                    linkedHashMap.put(str, str2);
                } else {
                    linkedHashMap.remove(str);
                }
                Map mapB0 = x14.b0(linkedHashMap);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(y14.Q(mapB0.size()));
                for (Map.Entry entry : mapB0.entrySet()) {
                    linkedHashMap2.put(entry.getKey(), c17.b((String) entry.getValue()));
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    vj8.c((String) it.next());
                }
                Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap2);
                StringBuilder sb = new StringBuilder();
                String str4 = "";
                for (Map.Entry entry2 : mapUnmodifiableMap.entrySet()) {
                    sb.append(str4);
                    String str5 = (String) entry2.getKey();
                    ps3 ps3Var = (ps3) entry2.getValue();
                    sb.append(str5);
                    if (Boolean.TRUE.equals(ps3Var.get())) {
                        ps3Var.a().a(sb);
                    } else {
                        sb.append("=");
                        ps3Var.l(sb);
                    }
                    str4 = ", ";
                }
                String string = new JSONObject(mapB0).toString();
                string.getClass();
                return string;
            default:
                w76 w76Var = (w76) obj;
                w76Var.getClass();
                j86 j86VarB0 = w76Var.B0("UPDATE sessions SET isActive = 0, endTimestamp = ? WHERE id = ?");
                try {
                    j86VarB0.N(1, str2);
                    j86VarB0.N(2, str);
                    j86VarB0.v0();
                    return Unit.INSTANCE;
                } finally {
                    j86VarB0.close();
                }
        }
    }
}
