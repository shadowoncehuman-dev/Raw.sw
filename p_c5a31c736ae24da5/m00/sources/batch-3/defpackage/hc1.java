package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hc1 {
    public final String a;
    public final no2 b;

    public hc1(Set set, no2 no2Var) {
        this.a = b(set);
        this.b = no2Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cu cuVar = (cu) it.next();
            sb.append(cuVar.a);
            sb.append('/');
            sb.append(cuVar.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        no2 no2Var = this.b;
        synchronized (((HashSet) no2Var.x)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) no2Var.x);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (((HashSet) no2Var.x)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) no2Var.x);
        }
        sb.append(b(setUnmodifiableSet2));
        return sb.toString();
    }
}
