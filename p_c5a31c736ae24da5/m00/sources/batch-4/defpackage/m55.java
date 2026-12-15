package defpackage;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m55 {
    public static final m55 b;
    public static final String c;
    public final ua2 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        t78.s(!false);
        b = new m55(new ua2(sparseBooleanArray));
        String str = sq7.a;
        c = Integer.toString(0, 36);
    }

    public m55(ua2 ua2Var) {
        this.a = ua2Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ua2 ua2Var = this.a;
            if (i >= ua2Var.a.size()) {
                bundle.putIntegerArrayList(c, arrayList);
                return bundle;
            }
            arrayList.add(Integer.valueOf(ua2Var.b(i)));
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m55) {
            return this.a.equals(((m55) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }
}
