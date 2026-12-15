package defpackage;

import android.net.Uri;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rn7 {
    public final UUID a;
    public Date b;
    public final String c;
    public String d;
    public final JSONObject e;
    public final Uri f;
    public final Map g;
    public Long h;
    public vn7 i;
    public boolean j;
    public Date k;
    public int l;
    public int m;

    public rn7(UUID uuid, Date date, String str, String str2, JSONObject jSONObject, Uri uri, Map map) {
        str.getClass();
        str2.getClass();
        this.a = uuid;
        this.b = date;
        this.c = str;
        this.d = str2;
        this.e = jSONObject;
        this.f = uri;
        this.g = map;
        this.i = vn7.y;
        this.k = new Date();
    }

    public final String a() {
        String string = new JSONObject(x14.U(new Pair[]{new Pair("id", this.a.toString()), new Pair("status", this.i.name())})).toString();
        string.getClass();
        return string;
    }
}
