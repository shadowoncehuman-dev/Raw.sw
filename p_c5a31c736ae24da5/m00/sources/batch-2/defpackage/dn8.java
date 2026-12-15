package defpackage;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dn8 extends oo8 {
    public final HashMap B;
    public final py6 C;
    public final py6 D;
    public final py6 E;
    public final py6 F;
    public final py6 G;
    public final py6 H;

    public dn8(fp8 fp8Var) {
        super(fp8Var);
        this.B = new HashMap();
        ph8 ph8Var = ((ni8) ((ko8) this).y).B;
        ni8.e(ph8Var);
        this.C = new py6(ph8Var, "last_delete_stale", 0L);
        ph8 ph8Var2 = ((ni8) ((ko8) this).y).B;
        ni8.e(ph8Var2);
        this.D = new py6(ph8Var2, "last_delete_stale_batch", 0L);
        ph8 ph8Var3 = ((ni8) ((ko8) this).y).B;
        ni8.e(ph8Var3);
        this.E = new py6(ph8Var3, "backoff", 0L);
        ph8 ph8Var4 = ((ni8) ((ko8) this).y).B;
        ni8.e(ph8Var4);
        this.F = new py6(ph8Var4, "last_upload", 0L);
        ph8 ph8Var5 = ((ni8) ((ko8) this).y).B;
        ni8.e(ph8Var5);
        this.G = new py6(ph8Var5, "last_upload_attempt", 0L);
        ph8 ph8Var6 = ((ni8) ((ko8) this).y).B;
        ni8.e(ph8Var6);
        this.H = new py6(ph8Var6, "midnight_offset", 0L);
    }

    public final Pair k1(String str) {
        cn8 cn8Var;
        y8 y8VarA;
        f1();
        ni8 ni8Var = (ni8) ((ko8) this).y;
        s9 s9Var = ni8Var.H;
        qb8 qb8Var = ni8Var.A;
        s9Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.B;
        cn8 cn8Var2 = (cn8) map.get(str);
        if (cn8Var2 != null && jElapsedRealtime < cn8Var2.c) {
            return new Pair(cn8Var2.a, Boolean.valueOf(cn8Var2.b));
        }
        long jN1 = qb8Var.n1(str, xf8.b) + jElapsedRealtime;
        try {
            try {
                y8VarA = z8.a(ni8Var.x);
            } catch (PackageManager.NameNotFoundException unused) {
                if (cn8Var2 != null && jElapsedRealtime < cn8Var2.c + qb8Var.n1(str, xf8.c)) {
                    return new Pair(cn8Var2.a, Boolean.valueOf(cn8Var2.b));
                }
                y8VarA = null;
            }
            if (y8VarA == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = y8VarA.c;
            cn8Var = str2 != null ? new cn8(jN1, str2, y8VarA.b) : new cn8(jN1, "", y8VarA.b);
            map.put(str, cn8Var);
            return new Pair(cn8Var.a, Boolean.valueOf(cn8Var.b));
        } catch (Exception e) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.K.c(e, "Unable to get advertising id");
            cn8Var = new cn8(jN1, "", false);
        }
    }

    public final String l1(String str, boolean z) {
        f1();
        String str2 = z ? (String) k1(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestX1 = qp8.x1();
        if (messageDigestX1 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestX1.digest(str2.getBytes())));
    }

    public final void j1() {
    }
}
