package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pn1 implements dj6 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Function1 c;

    public pn1(dj6 dj6Var, Function1 function1) {
        this.a = 1;
        dj6Var.getClass();
        this.b = dj6Var;
        this.c = function1;
    }

    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new on1(this);
            case 1:
                return new on1(this, (byte) 0);
            default:
                return new am2(this);
        }
    }

    public /* synthetic */ pn1(Object obj, Function1 function1, int i) {
        this.a = i;
        this.b = obj;
        this.c = function1;
    }
}
