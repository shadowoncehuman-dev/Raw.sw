package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jo7 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;
    public final String f;
    public final String g;
    public final List h;

    public jo7(long j, String str, String str2, String str3, Long l, String str4, String str5, ArrayList arrayList) {
        str2.getClass();
        str3.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = l;
        this.f = str4;
        this.g = str5;
        this.h = arrayList;
    }

    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject(x14.U(new Pair[]{new Pair("timestamp", Long.valueOf(this.a)), new Pair("message", this.b), new Pair("code", this.c), new Pair("level", this.d)}));
        Long l = this.e;
        if (l != null) {
            jSONObject.put("duration", l.longValue());
        }
        String str = this.f;
        if (str != null) {
            jSONObject.put("updateId", str);
        }
        String str2 = this.g;
        if (str2 != null) {
            jSONObject.put("assetId", str2);
        }
        List list = this.h;
        if (list != null && !list.isEmpty()) {
            jSONObject.put("stacktrace", new JSONArray((Collection) list));
        }
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jo7)) {
            return false;
        }
        jo7 jo7Var = (jo7) obj;
        return this.a == jo7Var.a && this.b.equals(jo7Var.b) && t73.d(this.c, jo7Var.c) && t73.d(this.d, jo7Var.d) && t73.d(this.e, jo7Var.e) && t73.d(this.f, jo7Var.f) && t73.d(this.g, jo7Var.g) && t73.d(this.h, jo7Var.h);
    }

    public final int hashCode() {
        int iC = dr0.c(dr0.c(dr0.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        Long l = this.e;
        int iHashCode = (iC + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.h;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdatesLogEntry(timestamp=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        dr0.s(sb, ", code=", this.c, ", level=", this.d);
        sb.append(", duration=");
        sb.append(this.e);
        sb.append(", updateId=");
        sb.append(this.f);
        sb.append(", assetId=");
        sb.append(this.g);
        sb.append(", stacktrace=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
