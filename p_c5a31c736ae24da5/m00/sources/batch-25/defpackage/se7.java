package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class se7 implements dj6 {
    public final dj6 a;
    public final Function1 b;

    public se7(dj6 dj6Var, Function1 function1) {
        function1.getClass();
        this.a = dj6Var;
        this.b = function1;
    }

    public final Iterator iterator() {
        return new yo0(this);
    }
}
