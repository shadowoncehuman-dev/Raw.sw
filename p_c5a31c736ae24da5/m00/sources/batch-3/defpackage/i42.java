package defpackage;

import kotlin.Function;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class i42 implements lk2 {
    public final /* synthetic */ z32 a;

    public i42(z32 z32Var) {
        this.a = z32Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i42) {
            return this.a == ((lk2) obj).getFunctionDelegate();
        }
        return false;
    }

    public final Function getFunctionDelegate() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
