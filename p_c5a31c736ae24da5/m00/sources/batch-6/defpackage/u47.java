package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u47 extends hd {
    public final h56 g;
    public final Function1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u47(String str, kd[] kdVarArr, h56 h56Var, Function1 function1) {
        super(str, kdVarArr);
        str.getClass();
        this.g = h56Var;
        this.h = function1;
    }

    public final void a(mh mhVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        mhVar.getClass();
        str.getClass();
        jSDecoratorsBridgingObject.registerSyncFunction(((hd) this).a, d(), ((hd) this).e, (ExpectedType[]) c().toArray(new ExpectedType[0]), this.g.a.getReturnType().x, new fm(14, this, mhVar, str));
    }

    public final Object g(Object[] objArr, mh mhVar) {
        mhVar.getClass();
        return this.h.invoke(hd.b(this, objArr, mhVar));
    }
}
