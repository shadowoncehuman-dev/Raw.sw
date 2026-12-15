package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ig2 implements hg2 {
    public final String a;
    public final int b;
    public final /* synthetic */ kg2 c;

    public ig2(kg2 kg2Var, String str, int i) {
        this.c = kg2Var;
        this.a = str;
        this.b = i;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        kg2 kg2Var = this.c;
        uf2 uf2Var = kg2Var.z;
        if (uf2Var != null && this.b < 0 && this.a == null && uf2Var.p().U(-1, 0)) {
            return false;
        }
        return kg2Var.V(arrayList, arrayList2, this.a, this.b, 1);
    }
}
