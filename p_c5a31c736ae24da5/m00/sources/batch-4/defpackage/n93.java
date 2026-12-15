package defpackage;

import android.net.Uri;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n93 extends rs1 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n93(e66 e66Var, Object obj, int i) {
        super(e66Var);
        this.e = i;
        this.f = obj;
    }

    public final String b() {
        switch (this.e) {
            case 0:
                return "INSERT OR ABORT INTO `json_data` (`key`,`value`,`last_updated`,`scope_key`,`id`) VALUES (?,?,?,?,nullif(?, 0))";
            default:
                return "INSERT OR ABORT INTO `updates` (`id`,`commit_time`,`runtime_version`,`scope_key`,`manifest`,`url`,`headers`,`launch_asset_id`,`status`,`keep`,`last_accessed`,`successful_launch_count`,`failed_launch_count`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public final void e(aj2 aj2Var, Object obj) throws JSONException {
        int i = this.e;
        Object obj2 = this.f;
        switch (i) {
            case 0:
                p93 p93Var = (p93) obj;
                aj2Var.getClass();
                p93Var.getClass();
                aj2Var.u(1, p93Var.a);
                aj2Var.u(2, p93Var.b);
                bu0 bu0Var = ((o93) obj2).c;
                Date date = p93Var.c;
                bu0Var.getClass();
                Long lB = bu0.b(date);
                if (lB == null) {
                    aj2Var.k(3);
                } else {
                    aj2Var.h(3, lB.longValue());
                }
                aj2Var.u(4, p93Var.d);
                aj2Var.h(5, p93Var.e);
                break;
            default:
                rn7 rn7Var = (rn7) obj;
                aj2Var.getClass();
                rn7Var.getClass();
                bu0 bu0Var2 = ((on7) obj2).c;
                UUID uuid = rn7Var.a;
                bu0Var2.getClass();
                aj2Var.X(bu0.j(uuid), 1);
                Date date2 = rn7Var.b;
                bu0Var2.getClass();
                Long lB2 = bu0.b(date2);
                if (lB2 == null) {
                    aj2Var.k(2);
                } else {
                    aj2Var.h(2, lB2.longValue());
                }
                aj2Var.u(3, rn7Var.c);
                aj2Var.u(4, rn7Var.d);
                String string = rn7Var.e.toString();
                if (string == null) {
                    aj2Var.k(5);
                } else {
                    aj2Var.u(5, string);
                }
                Uri uri = rn7Var.f;
                String string2 = null;
                String string3 = uri != null ? uri.toString() : null;
                if (string3 == null) {
                    aj2Var.k(6);
                } else {
                    aj2Var.u(6, string3);
                }
                Map map = rn7Var.g;
                if (map != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                    }
                    string2 = jSONObject.toString();
                }
                if (string2 == null) {
                    aj2Var.k(7);
                } else {
                    aj2Var.u(7, string2);
                }
                Long l = rn7Var.h;
                if (l == null) {
                    aj2Var.k(8);
                } else {
                    aj2Var.h(8, l.longValue());
                }
                aj2Var.h(9, bu0.f(rn7Var.i));
                aj2Var.h(10, rn7Var.j ? 1L : 0L);
                Long lB3 = bu0.b(rn7Var.k);
                if (lB3 == null) {
                    aj2Var.k(11);
                } else {
                    aj2Var.h(11, lB3.longValue());
                }
                aj2Var.h(12, rn7Var.l);
                aj2Var.h(13, rn7Var.m);
                break;
        }
    }
}
