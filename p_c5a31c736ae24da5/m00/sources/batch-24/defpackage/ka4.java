package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ka4 implements ja4 {
    @Override // defpackage.ja4
    public Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        return dr1.x;
    }

    @Override // defpackage.ja4
    public Set b() {
        Collection collectionC = c(pe1.p, qc.V);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionC) {
            if (obj instanceof wp6) {
                vi4 name = ((wp6) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // defpackage.ja4
    public Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        return dr1.x;
    }

    @Override // defpackage.ja4
    public Set d() {
        return null;
    }

    @Override // defpackage.ja4
    public li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        return null;
    }

    @Override // defpackage.ja4
    public Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        return dr1.x;
    }

    @Override // defpackage.ja4
    public Set g() {
        Collection collectionC = c(pe1.q, qc.V);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionC) {
            if (obj instanceof wp6) {
                vi4 name = ((wp6) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }
}
