package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n43 extends hi7 {
    public final ai7[] b;
    public final ei7[] c;
    public final boolean d;

    public n43(ai7[] ai7VarArr, ei7[] ei7VarArr, boolean z) {
        ai7VarArr.getClass();
        ei7VarArr.getClass();
        this.b = ai7VarArr;
        this.c = ei7VarArr;
        this.d = z;
    }

    public final boolean b() {
        return this.d;
    }

    public final ei7 d(vn3 vn3Var) {
        li0 li0VarA = vn3Var.L().a();
        ai7 ai7Var = li0VarA instanceof ai7 ? (ai7) li0VarA : null;
        if (ai7Var != null) {
            int index = ai7Var.getIndex();
            ai7[] ai7VarArr = this.b;
            if (index < ai7VarArr.length && t73.d(ai7VarArr[index].o(), ai7Var.o())) {
                return this.c[index];
            }
        }
        return null;
    }

    public final boolean e() {
        return this.c.length == 0;
    }
}
