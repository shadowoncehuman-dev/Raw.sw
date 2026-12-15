package defpackage;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yd8 implements gl8 {
    public final /* synthetic */ hf8 a;

    public yd8(hf8 hf8Var) {
        this.a = hf8Var;
    }

    public final void b(String str, String str2, Bundle bundle) {
        hf8 hf8Var = this.a;
        hf8Var.a(new ne8(hf8Var, str, str2, bundle, true));
    }

    public final String c() {
        pd8 pd8Var = new pd8();
        hf8 hf8Var = this.a;
        hf8Var.a(new we8(hf8Var, pd8Var, 3, false));
        return pd8Var.e(500L);
    }

    public final String d() {
        pd8 pd8Var = new pd8();
        hf8 hf8Var = this.a;
        hf8Var.a(new we8(hf8Var, pd8Var, 4, false));
        return pd8Var.e(500L);
    }

    public final void e(Bundle bundle) {
        hf8 hf8Var = this.a;
        hf8Var.a(new oe8(hf8Var, bundle, 0));
    }

    public final void f(String str) {
        hf8 hf8Var = this.a;
        hf8Var.a(new qe8(hf8Var, str, 2));
    }

    public final void g(String str) {
        hf8 hf8Var = this.a;
        hf8Var.a(new qe8(hf8Var, str, 1));
    }

    public final long h() {
        pd8 pd8Var = new pd8();
        hf8 hf8Var = this.a;
        hf8Var.a(new we8(hf8Var, pd8Var, 2, false));
        Long l = (Long) pd8.I(pd8Var.f(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ System.currentTimeMillis()).nextLong();
        int i = hf8Var.c + 1;
        hf8Var.c = i;
        return jNextLong + ((long) i);
    }

    public final void i(String str, String str2, Bundle bundle) {
        hf8 hf8Var = this.a;
        hf8Var.a(new pe8(hf8Var, str, str2, bundle, 0));
    }

    public final List j(String str, String str2) {
        pd8 pd8Var = new pd8();
        hf8 hf8Var = this.a;
        hf8Var.a(new pe8(hf8Var, str, str2, pd8Var, 1));
        List list = (List) pd8.I(pd8Var.f(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final int k(String str) {
        pd8 pd8Var = new pd8();
        hf8 hf8Var = this.a;
        hf8Var.a(new ue8(hf8Var, str, pd8Var, 2));
        Integer num = (Integer) pd8.I(pd8Var.f(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final String l() {
        pd8 pd8Var = new pd8();
        hf8 hf8Var = this.a;
        hf8Var.a(new we8(hf8Var, pd8Var, 1, false));
        return pd8Var.e(50L);
    }

    public final String m() {
        pd8 pd8Var = new pd8();
        hf8 hf8Var = this.a;
        hf8Var.a(new we8(hf8Var, pd8Var, 0, false));
        return pd8Var.e(500L);
    }

    public final Map n(String str, String str2, boolean z) {
        pd8 pd8Var = new pd8();
        hf8 hf8Var = this.a;
        hf8Var.a(new ne8(hf8Var, str, str2, z, pd8Var));
        Bundle bundleF = pd8Var.f(5000L);
        if (bundleF == null || bundleF.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleF.size());
        for (String str3 : bundleF.keySet()) {
            Object obj = bundleF.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }
}
