package defpackage;

import android.net.Uri;
import android.provider.DocumentsContract;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nu0 extends tn2 {
    public final u76 h;
    public final ReactApplicationContext i;

    public nu0(u76 u76Var, ReactApplicationContext reactApplicationContext) {
        this.h = u76Var;
        this.i = reactApplicationContext;
    }

    public final Uri H(l70 l70Var) {
        Uri uriO0;
        ko8 ko8Var;
        Uri uriO1;
        Object z46Var;
        l70Var.getClass();
        if (!(l70Var instanceof ig1)) {
            return null;
        }
        u76 u76Var = ((ig1) l70Var).e;
        u76 u76Var2 = this.h;
        ko8 ko8Var2 = (ko8) u76Var2.o().y;
        if (ko8Var2 == null || (uriO0 = ko8Var2.O0()) == null || (ko8Var = (ko8) u76Var.o().y) == null || (uriO1 = ko8Var.O0()) == null) {
            return null;
        }
        try {
            z46Var = DocumentsContract.moveDocument(this.i.getContentResolver(), u76Var2.y, uriO0, uriO1);
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        return (Uri) (z46Var instanceof z46 ? null : z46Var);
    }

    public final ol7 n() {
        return this.h;
    }

    public final l70 w(ol7 ol7Var, jg1 jg1Var) throws eg1, dg1, sv1 {
        Uri uriO0;
        ol7Var.getClass();
        boolean z = jg1Var.b;
        String fileName = ol7Var.getFileName();
        u76 u76Var = null;
        if (fileName == null) {
            throw new sv1(pa3.j("Source ", " has no file name", ol7Var.b()), null);
        }
        boolean z2 = jg1Var.c;
        u76 u76Var2 = this.h;
        if (!z2) {
            if (u76Var2.exists()) {
                if (!z) {
                    throw new dg1();
                }
                u76Var2.j();
            }
            return new ig1(jg1Var, u76Var2, false);
        }
        if (u76Var2.exists()) {
            u76 u76VarM = u76Var2.m(fileName);
            if (u76VarM != null) {
                if (!z) {
                    throw new dg1();
                }
                u76VarM.j();
            }
            return new ig1(jg1Var, u76Var2, true);
        }
        if (!ol7Var.isDirectory()) {
            throw new eg1();
        }
        ko8 ko8Var = (ko8) u76Var2.o().y;
        if (ko8Var != null && (uriO0 = ko8Var.O0()) != null) {
            u76Var = new u76(u76Var2.x, uriO0);
        }
        if (u76Var == null || !u76Var.exists()) {
            throw new eg1();
        }
        return new ig1(jg1Var, u76Var2, false);
    }
}
