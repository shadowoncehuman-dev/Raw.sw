package defpackage;

import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class gs4 {
    public static final fs4 Companion = new fs4();
    public static final Lazy[] b = {ej2.A(fq3.y, new uk3(11))};
    public final List a;

    public /* synthetic */ gs4(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            f66.C(i, 1, es4.a.d());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gs4) && t73.d(this.a, ((gs4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OTGauge(dataPoints=" + this.a + ")";
    }

    public gs4(List list) {
        this.a = list;
    }
}
