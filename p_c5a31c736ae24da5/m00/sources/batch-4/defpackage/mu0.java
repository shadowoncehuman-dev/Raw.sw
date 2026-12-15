package defpackage;

import android.net.Uri;
import android.os.Build;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mu0 extends tn2 {
    public final /* synthetic */ int h;
    public final ol7 i;

    public /* synthetic */ mu0(ol7 ol7Var, int i) {
        this.h = i;
        this.i = ol7Var;
    }

    @Override // defpackage.tn2
    public Uri H(l70 l70Var) {
        Object z46Var;
        switch (this.h) {
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ma3 ma3Var = (ma3) this.i;
                l70Var.getClass();
                if (!(l70Var instanceof hg1)) {
                    return null;
                }
                ma3 ma3Var2 = ((hg1) l70Var).e;
                if (ma3Var.renameTo(ma3Var2)) {
                    return ma3Var2.x;
                }
                if (Build.VERSION.SDK_INT < 26) {
                    return null;
                }
                try {
                    Path pathP = yx.p(ma3Var);
                    pathP.getClass();
                    Path pathP2 = yx.p(((hg1) l70Var).e);
                    pathP2.getClass();
                    Files.move(pathP, pathP2, b02.m());
                    z46Var = ((hg1) l70Var).e.x;
                    break;
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                return (Uri) (z46Var instanceof z46 ? null : z46Var);
            default:
                return super.H(l70Var);
        }
    }

    @Override // defpackage.tn2
    public final ol7 n() {
        int i = this.h;
        ol7 ol7Var = this.i;
        switch (i) {
            case 0:
                return (sl) ol7Var;
            case 1:
                return (et0) ol7Var;
            default:
                return (ma3) ol7Var;
        }
    }

    @Override // defpackage.tn2
    public Object s(jg1 jg1Var, f72 f72Var) throws fl7 {
        switch (this.h) {
            case 0:
                throw new fl7("Assets cannot be moved (provider-dependent)");
            case 1:
                throw new fl7("Content provider file cannot be moved (provider-dependent)");
            default:
                return super.s(jg1Var, f72Var);
        }
    }

    @Override // defpackage.tn2
    public final l70 w(ol7 ol7Var, jg1 jg1Var) throws qu0, eg1, dg1 {
        ma3 ma3Var;
        int i = this.h;
        ol7 ol7Var2 = this.i;
        switch (i) {
            case 0:
                ol7Var.getClass();
                if (!((sl) ol7Var2).exists() || jg1Var.b) {
                    return new fg1(0);
                }
                throw new dg1();
            case 1:
                ol7Var.getClass();
                if (!((et0) ol7Var2).exists() || jg1Var.b) {
                    return new fg1(1);
                }
                throw new dg1();
            default:
                ma3 ma3Var2 = (ma3) ol7Var2;
                ol7Var.getClass();
                boolean z = jg1Var.c;
                boolean zIsDirectory = ol7Var.isDirectory();
                String fileName = ol7Var.getFileName();
                if (fileName == null) {
                    p70.s("Source has no file name");
                    return null;
                }
                if (zIsDirectory && !z) {
                    throw new qu0("Unable to copy or move a folder to a file", null);
                }
                if (zIsDirectory && z) {
                    if (ma3Var2.exists()) {
                        ma3Var = new ma3(Uri.fromFile(new File(ma3Var2, fileName)));
                        ma3Var2 = ma3Var;
                    } else {
                        Object objM = ma3Var2.m();
                        if (objM == null || !((File) objM).exists()) {
                            throw new eg1();
                        }
                    }
                } else if (zIsDirectory || !z) {
                    Object objM2 = ma3Var2.m();
                    if (objM2 == null || !((File) objM2).exists()) {
                        throw new eg1();
                    }
                } else {
                    if (!ma3Var2.exists()) {
                        throw new eg1();
                    }
                    ma3Var = new ma3(Uri.fromFile(new File(ma3Var2, fileName)));
                    ma3Var2 = ma3Var;
                }
                ma3 ma3Var3 = ma3Var2.exists() ? ma3Var2 : null;
                if (ma3Var3 != null) {
                    if (!jg1Var.b) {
                        throw new dg1();
                    }
                    ma3Var3.j();
                }
                return new hg1(jg1Var, ma3Var2);
        }
    }
}
