package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q90 {
    public final int a;
    public final String b;
    public ArrayList c = null;
    public ArrayList d = null;

    public q90(int i, String str) {
        this.a = 0;
        this.b = null;
        this.a = i == 0 ? 1 : i;
        this.b = str;
    }

    public final void a(String str, int i, String str2) {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(new d90(str, i, str2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.a;
        if (i == 2) {
            sb.append("> ");
        } else if (i == 3) {
            sb.append("+ ");
        }
        String str = this.b;
        if (str == null) {
            str = "*";
        }
        sb.append(str);
        ArrayList<d90> arrayList = this.c;
        if (arrayList != null) {
            for (d90 d90Var : arrayList) {
                sb.append('[');
                String str2 = d90Var.a;
                String str3 = d90Var.c;
                sb.append(str2);
                int iY = bv0.y(d90Var.b);
                if (iY == 1) {
                    sb.append('=');
                    sb.append(str3);
                } else if (iY == 2) {
                    sb.append("~=");
                    sb.append(str3);
                } else if (iY == 3) {
                    sb.append("|=");
                    sb.append(str3);
                }
                sb.append(']');
            }
        }
        ArrayList<g90> arrayList2 = this.d;
        if (arrayList2 != null) {
            for (g90 g90Var : arrayList2) {
                sb.append(':');
                sb.append(g90Var);
            }
        }
        return sb.toString();
    }
}
