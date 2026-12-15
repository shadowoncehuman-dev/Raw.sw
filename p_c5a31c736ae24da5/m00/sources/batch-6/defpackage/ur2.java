package defpackage;

import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ur2 {
    public static final da5 b = new da5("fire-global");
    public static final da5 c = new da5("fire-count");
    public static final da5 d = new da5("last-used-date");
    public final ga3 a;

    public ur2(Context context, String str) {
        this.a = new ga3(context, "FirebaseHeartBeat".concat(str));
    }

    public final synchronized ArrayList a() {
        try {
            ArrayList arrayList = new ArrayList();
            String strB = b(System.currentTimeMillis());
            ga3 ga3Var = this.a;
            ga3Var.getClass();
            for (Map.Entry entry : ((Map) qj8.y(ar1.x, new z7(10, (rt0) null, ga3Var))).entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strB);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new zt(((da5) entry.getKey()).a, new ArrayList(hashSet)));
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.a.a(new tr2(jCurrentTimeMillis, 0));
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized String b(long j) {
        if (Build.VERSION.SDK_INT < 26) {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
        }
        Instant instantN = b02.n(new Date(j));
        b02.q();
        LocalDateTime localDateTimeO = b02.o(b02.p(instantN));
        b02.r();
        return b02.j(localDateTimeO);
    }

    public final synchronized da5 c(ii4 ii4Var, String str) {
        for (Map.Entry entry : ii4Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((da5) entry.getKey()).a;
                        str2.getClass();
                        return new da5(str2);
                    }
                }
            }
        }
        return null;
    }

    public final synchronized void d(ii4 ii4Var, String str) {
        da5 da5VarC = c(ii4Var, str);
        if (da5VarC == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) t73.p(ii4Var, da5VarC, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            ii4Var.b();
            ii4Var.a.remove(da5VarC);
        } else {
            ii4Var.d(da5VarC, hashSet);
        }
    }

    public final synchronized boolean e(da5 da5Var, long j) {
        rt0 rt0Var;
        ar1 ar1Var;
        long jLongValue;
        ga3 ga3Var = this.a;
        ga3Var.getClass();
        da5Var.getClass();
        rt0Var = null;
        ii iiVar = new ii(ga3Var, da5Var, null, 19);
        ar1Var = ar1.x;
        jLongValue = ((Long) qj8.y(ar1Var, iiVar)).longValue();
        synchronized (this) {
        }
        if (b(jLongValue).equals(b(j))) {
            return false;
        }
        ga3 ga3Var2 = this.a;
        Long lValueOf = Long.valueOf(j);
        ga3Var2.getClass();
        return true;
    }
}
