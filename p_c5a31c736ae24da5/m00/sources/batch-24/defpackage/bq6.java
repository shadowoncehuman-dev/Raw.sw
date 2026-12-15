package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class bq6 extends ln7 implements dq6, yg7 {
    @Override // defpackage.ln7
    /* JADX INFO: renamed from: o0, reason: from bridge method before code generation */
    public abstract bq6 h0(boolean z);

    @Override // defpackage.ln7
    /* JADX INFO: renamed from: q0, reason: from bridge method before code generation */
    public abstract bq6 k0(zg7 zg7Var);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", se1.e.x((rc) it.next(), null), "] "};
            for (int i = 0; i < 3; i++) {
                sb.append(strArr[i]);
            }
        }
        sb.append(L());
        if (!z().isEmpty()) {
            gl0.G0(z(), sb, ", ", "<", ">", null, 112);
        }
        if (N()) {
            sb.append("?");
        }
        return sb.toString();
    }
}
