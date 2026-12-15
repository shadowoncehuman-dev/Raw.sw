package defpackage;

import android.net.Uri;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kl extends rs1 {
    public final /* synthetic */ int e;
    public final /* synthetic */ nl f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl(e66 e66Var, nl nlVar, int i) {
        super(e66Var);
        this.e = i;
        this.f = nlVar;
    }

    public final String b() {
        switch (this.e) {
            case 0:
                return "INSERT OR ABORT INTO `assets` (`key`,`type`,`id`,`url`,`headers`,`extra_request_headers`,`metadata`,`download_time`,`relative_path`,`hash`,`hash_type`,`expected_hash`,`marked_for_deletion`) VALUES (?,?,nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `updates_assets` (`update_id`,`asset_id`) VALUES (?,?)";
        }
    }

    public final void e(aj2 aj2Var, Object obj) {
        int i = this.e;
        nl nlVar = this.f;
        switch (i) {
            case 0:
                ql qlVar = (ql) obj;
                aj2Var.getClass();
                qlVar.getClass();
                String str = qlVar.a;
                if (str == null) {
                    aj2Var.k(1);
                } else {
                    aj2Var.u(1, str);
                }
                String str2 = qlVar.b;
                if (str2 == null) {
                    aj2Var.k(2);
                } else {
                    aj2Var.u(2, str2);
                }
                aj2Var.h(3, qlVar.c);
                Uri uri = qlVar.d;
                bu0 bu0Var = nlVar.c;
                bu0Var.getClass();
                String string = uri != null ? uri.toString() : null;
                if (string == null) {
                    aj2Var.k(4);
                } else {
                    aj2Var.u(4, string);
                }
                JSONObject jSONObject = qlVar.e;
                bu0Var.getClass();
                String strD = bu0.d(jSONObject);
                if (strD == null) {
                    aj2Var.k(5);
                } else {
                    aj2Var.u(5, strD);
                }
                String strD2 = bu0.d(qlVar.f);
                if (strD2 == null) {
                    aj2Var.k(6);
                } else {
                    aj2Var.u(6, strD2);
                }
                String strD3 = bu0.d(qlVar.g);
                if (strD3 == null) {
                    aj2Var.k(7);
                } else {
                    aj2Var.u(7, strD3);
                }
                Long lB = bu0.b(qlVar.h);
                if (lB == null) {
                    aj2Var.k(8);
                } else {
                    aj2Var.h(8, lB.longValue());
                }
                String str3 = qlVar.i;
                if (str3 == null) {
                    aj2Var.k(9);
                } else {
                    aj2Var.u(9, str3);
                }
                byte[] bArr = qlVar.j;
                if (bArr == null) {
                    aj2Var.k(10);
                } else {
                    aj2Var.X(bArr, 10);
                }
                aj2Var.h(11, 0L);
                String str4 = qlVar.k;
                if (str4 == null) {
                    aj2Var.k(12);
                } else {
                    aj2Var.u(12, str4);
                }
                aj2Var.h(13, qlVar.l ? 1L : 0L);
                break;
            default:
                nn7 nn7Var = (nn7) obj;
                aj2Var.getClass();
                nn7Var.getClass();
                bu0 bu0Var2 = nlVar.c;
                UUID uuid = nn7Var.a;
                bu0Var2.getClass();
                aj2Var.X(bu0.j(uuid), 1);
                aj2Var.h(2, nn7Var.b);
                break;
        }
    }
}
