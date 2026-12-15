package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o73 implements eh7, fh7 {
    public vn3 a;
    public final LinkedHashSet b;
    public final int c;

    public o73(AbstractCollection abstractCollection) {
        abstractCollection.getClass();
        abstractCollection.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(abstractCollection);
        this.b = linkedHashSet;
        this.c = linkedHashSet.hashCode();
    }

    public final li0 a() {
        return null;
    }

    public final Collection b() {
        return this.b;
    }

    public final boolean c() {
        return false;
    }

    public final bq6 e() {
        zg7.y.getClass();
        return l70.I(zg7.z, this, dr1.x, false, a51.e("member scope for intersection type", this.b), new c1(19, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o73)) {
            return false;
        }
        return t73.d(this.b, ((o73) obj).b);
    }

    public final String f(Function1 function1) {
        function1.getClass();
        return gl0.H0(gl0.W0(this.b, new n73(0, function1)), " & ", "{", "}", new c1(18, function1), 24);
    }

    public final gn3 g() {
        gn3 gn3VarG = ((vn3) this.b.iterator().next()).L().g();
        gn3VarG.getClass();
        return gn3VarG;
    }

    public final List getParameters() {
        return dr1.x;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return f(qc.X);
    }
}
