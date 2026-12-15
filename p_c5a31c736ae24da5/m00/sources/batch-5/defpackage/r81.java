package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r81 implements d12 {
    public static final int[] C = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final ba5 D = new ba5(new x61(7));
    public static final ba5 E = new ba5(new x61(8));
    public int A;
    public int B;
    public g06 x;
    public v60 z = new v60(21);
    public boolean y = true;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new w4());
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                arrayList.add(new y4());
                break;
            case 2:
                arrayList.add(new w8(0));
                break;
            case 3:
                arrayList.add(new v9());
                break;
            case 4:
                a12 a12VarE0 = D.E0(new Object[]{0});
                if (a12VarE0 == null) {
                    arrayList.add(new ja2());
                } else {
                    arrayList.add(a12VarE0);
                }
                break;
            case 5:
                arrayList.add(new jc2());
                break;
            case 6:
                arrayList.add(new v34(this.z, this.y ? 0 : 2));
                break;
            case 7:
                arrayList.add(new qg4(0));
                break;
            case 8:
                v60 v60Var = this.z;
                int i2 = this.y ? 0 : 32;
                c33 c33Var = e33.y;
                arrayList.add(new nh2(v60Var, i2, null, null, g06.B, null));
                arrayList.add(new yg4(this.z, this.y ? 0 : 16));
                break;
            case 9:
                arrayList.add(new pv4());
                break;
            case 10:
                arrayList.add(new ah5());
                break;
            case 11:
                if (this.x == null) {
                    c33 c33Var2 = e33.y;
                    this.x = g06.B;
                }
                arrayList.add(new hg7(1, !this.y ? 1 : 0, this.z, new qb7(0L), new dc1(0, this.x)));
                break;
            case 12:
                arrayList.add(new x08());
                break;
            case 14:
                arrayList.add(new fa1(this.A));
                break;
            case 15:
                a12 a12VarE1 = E.E0(new Object[0]);
                if (a12VarE1 != null) {
                    arrayList.add(a12VarE1);
                }
                break;
            case 16:
                arrayList.add(new uu(1 ^ (this.y ? 1 : 0), this.z));
                break;
            case 17:
                arrayList.add(new d30(1));
                break;
            case 18:
                arrayList.add(new yu(1));
                break;
            case 19:
                arrayList.add(new d30(0));
                break;
            case 20:
                arrayList.add(new xr2(this.B));
                break;
            case 21:
                arrayList.add(new yu(0));
                break;
        }
    }

    public final synchronized a12[] e() {
        return j(Uri.EMPTY, new HashMap());
    }

    public final synchronized a12[] j(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            int[] iArr = C;
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            int iU = j93.u((list == null || list.isEmpty()) ? null : (String) list.get(0));
            if (iU != -1) {
                a(iU, arrayList);
            }
            int iV = j93.v(uri);
            if (iV != -1 && iV != iU) {
                a(iV, arrayList);
            }
            for (int i = 0; i < 21; i++) {
                int i2 = iArr[i];
                if (i2 != iU && i2 != iV) {
                    a(i2, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (a12[]) arrayList.toArray(new a12[0]);
    }
}
