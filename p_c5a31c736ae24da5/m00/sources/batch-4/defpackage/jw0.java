package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class jw0 {
    public static final iw0 Companion = new iw0();
    public static final Lazy[] c = {null, ej2.A(fq3.y, new u7(8))};
    public final Boolean a;
    public final List b;

    public /* synthetic */ jw0(int i, Boolean bool, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jw0)) {
            return false;
        }
        jw0 jw0Var = (jw0) obj;
        return t73.d(this.a, jw0Var.a) && t73.d(this.b, jw0Var.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "CallStack(threadAttributed=" + this.a + ", callStackRootFrames=" + this.b + ")";
    }

    public jw0(ArrayList arrayList) {
        this.a = Boolean.TRUE;
        this.b = arrayList;
    }
}
