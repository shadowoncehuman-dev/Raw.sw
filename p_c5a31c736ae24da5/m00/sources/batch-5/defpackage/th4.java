package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class th4 implements j37, Serializable {
    public final int x;

    public th4() {
        ek8.f(2, "expectedValuesPerKey");
        this.x = 2;
    }

    public final Object get() {
        return new ArrayList(this.x);
    }
}
