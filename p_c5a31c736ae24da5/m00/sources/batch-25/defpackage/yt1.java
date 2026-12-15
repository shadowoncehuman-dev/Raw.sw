package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yt1 implements eh7 {
    public final zt1 a;
    public final String[] b;
    public final String c;

    public yt1(zt1 zt1Var, String... strArr) {
        zt1Var.getClass();
        this.a = zt1Var;
        this.b = strArr;
        String str = zt1Var.x;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.c = String.format("[Error type: %s]", Arrays.copyOf(new Object[]{String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length))}, 1));
    }

    public final li0 a() {
        au1.a.getClass();
        return au1.c;
    }

    public final Collection b() {
        return dr1.x;
    }

    public final boolean c() {
        return false;
    }

    public final gn3 g() {
        return (n71) n71.f.getValue();
    }

    public final List getParameters() {
        return dr1.x;
    }

    public final String toString() {
        return this.c;
    }
}
