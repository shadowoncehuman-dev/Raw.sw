package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wy2 {
    public Object a;
    public final Function1 b;
    public final Function2 c;

    public /* synthetic */ wy2(Object obj, Function2 function2) {
        this(obj, new ul(27), function2);
    }

    public final void a(wj3 wj3Var, Object obj) {
        wj3Var.getClass();
        Object obj2 = this.a;
        Function1 function1 = this.b;
        if (obj2 != null ? obj2.equals(function1.invoke(obj)) : false) {
            return;
        }
        Object obj3 = this.a;
        Object objInvoke = function1.invoke(obj);
        this.a = objInvoke;
        Function2 function2 = this.c;
        if (function2 != null) {
            function2.invoke(objInvoke, obj3);
        }
    }

    public wy2(Object obj, Function1 function1, Function2 function2) {
        this.a = obj;
        this.b = function1;
        this.c = function2;
    }
}
