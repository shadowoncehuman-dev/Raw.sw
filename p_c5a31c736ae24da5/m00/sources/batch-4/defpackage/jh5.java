package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jh5 implements i21 {
    public static final String[] H = {"_data"};
    public final Uri A;
    public final int B;
    public final int C;
    public final hy4 D;
    public final Class E;
    public volatile boolean F;
    public volatile i21 G;
    public final Context x;
    public final df4 y;
    public final df4 z;

    public jh5(Context context, df4 df4Var, df4 df4Var2, Uri uri, int i, int i2, hy4 hy4Var, Class cls) {
        this.x = context.getApplicationContext();
        this.y = df4Var;
        this.z = df4Var2;
        this.A = uri;
        this.B = i;
        this.C = i2;
        this.D = hy4Var;
        this.E = cls;
    }

    public final i21 a() throws Throwable {
        cf4 cf4VarB;
        Throwable th;
        boolean zS = hh4.s();
        Cursor cursor = null;
        Context context = this.x;
        hy4 hy4Var = this.D;
        int i = this.C;
        int i2 = this.B;
        if (zS) {
            Uri uri = this.A;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, H, null, null, null);
                try {
                    if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                        throw new FileNotFoundException("Failed to media store entry for: " + uri);
                    }
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                    if (TextUtils.isEmpty(string)) {
                        throw new FileNotFoundException("File path was empty in media store for: " + uri);
                    }
                    File file = new File(string);
                    cursorQuery.close();
                    cf4VarB = this.y.b(file, i2, i, hy4Var);
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            Uri uriG = this.A;
            boolean zL = bj2.l(uriG);
            df4 df4Var = this.z;
            if (zL && uriG.getPathSegments().contains("picker")) {
                cf4VarB = df4Var.b(uriG, i2, i, hy4Var);
            } else {
                if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    uriG = hh4.g(uriG);
                }
                cf4VarB = df4Var.b(uriG, i2, i, hy4Var);
            }
        }
        if (cf4VarB != null) {
            return cf4VarB.c;
        }
        return null;
    }

    public final Class b() {
        return this.E;
    }

    public final void c() {
        i21 i21Var = this.G;
        if (i21Var != null) {
            i21Var.c();
        }
    }

    public final void cancel() {
        this.F = true;
        i21 i21Var = this.G;
        if (i21Var != null) {
            i21Var.cancel();
        }
    }

    public final void d(ib5 ib5Var, h21 h21Var) throws Throwable {
        try {
            i21 i21VarA = a();
            if (i21VarA == null) {
                h21Var.e(new IllegalArgumentException("Failed to build fetcher for: " + this.A));
            } else {
                this.G = i21VarA;
                if (this.F) {
                    cancel();
                } else {
                    i21VarA.d(ib5Var, h21Var);
                }
            }
        } catch (FileNotFoundException e) {
            h21Var.e(e);
        }
    }

    public final u21 f() {
        return u21.x;
    }
}
