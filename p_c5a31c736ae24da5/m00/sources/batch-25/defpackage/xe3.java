package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xe3 extends pe3 {
    public String i;
    public boolean j;

    @Override // defpackage.pe3
    public final md3 I() {
        return new ge3((LinkedHashMap) this.h);
    }

    @Override // defpackage.pe3
    public final void L(md3 md3Var, String str) {
        str.getClass();
        md3Var.getClass();
        if (!this.j) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
            String str2 = this.i;
            if (str2 == null) {
                t73.J("tag");
                throw null;
            }
            linkedHashMap.put(str2, md3Var);
            this.j = true;
            return;
        }
        if (md3Var instanceof me3) {
            this.i = ((me3) md3Var).a();
            this.j = false;
        } else {
            if (md3Var instanceof ge3) {
                throw pb6.b(je3.b);
            }
            if (md3Var instanceof vc3) {
                throw pb6.b(yc3.b);
            }
            c82.b();
        }
    }
}
