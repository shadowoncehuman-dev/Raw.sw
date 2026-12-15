package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ig1 extends l70 {
    public final u76 e;
    public final boolean f;

    public ig1(jg1 jg1Var, u76 u76Var, boolean z) {
        this.e = u76Var;
        this.f = z;
    }

    public final Object v(ol7 ol7Var, tt0 tt0Var) throws tv1 {
        boolean zIsDirectory = ol7Var.isDirectory();
        u76 u76Var = this.e;
        boolean z = this.f;
        u76 u76Var2 = u76Var;
        u76 u76Var3 = u76Var;
        if (zIsDirectory) {
            if (z) {
                String fileName = ol7Var.getFileName();
                if (fileName == null) {
                    throw new tv1("Source has no directory name", null);
                }
                ol7 ol7VarC = u76Var.c(fileName);
                u76Var2 = ol7VarC;
                if (ol7VarC == null) {
                    throw new tv1("Failed to create directory: ".concat(fileName), null);
                }
            }
            xq7.l(ol7Var, u76Var2);
            return u76Var2.y;
        }
        if (z) {
            String fileName2 = ol7Var.getFileName();
            if (fileName2 == null) {
                throw new tv1("Source has no file name", null);
            }
            String type = ol7Var.getType();
            if (type == null) {
                type = "*/*";
            }
            ol7 ol7VarI = u76Var.i(type, fileName2);
            u76Var3 = ol7VarI;
            if (ol7VarI == null) {
                throw new tv1("Failed to create file: ".concat(fileName2), null);
            }
        }
        xq7.n(ol7Var, u76Var3);
        return u76Var3.y;
    }
}
