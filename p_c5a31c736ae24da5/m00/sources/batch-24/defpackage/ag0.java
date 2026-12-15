package defpackage;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ag0 {
    public final vi4 a;
    public final wz5 b;
    public final Collection c;
    public final Function1 d;
    public final rf0[] e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ag0(vi4 vi4Var, rf0[] rf0VarArr, Function1 function1) {
        this(vi4Var, null, null, function1, (rf0[]) Arrays.copyOf(rf0VarArr, rf0VarArr.length));
        vi4Var.getClass();
    }

    public /* synthetic */ ag0(vi4 vi4Var, rf0[] rf0VarArr) {
        this(vi4Var, rf0VarArr, qc.I);
    }

    public ag0(vi4 vi4Var, wz5 wz5Var, Collection collection, Function1 function1, rf0... rf0VarArr) {
        this.a = vi4Var;
        this.b = wz5Var;
        this.c = collection;
        this.d = function1;
        this.e = rf0VarArr;
    }

    public /* synthetic */ ag0(Collection collection, rf0[] rf0VarArr) {
        this(collection, rf0VarArr, qc.K);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ag0(Collection collection, rf0[] rf0VarArr, Function1 function1) {
        this(null, null, collection, function1, (rf0[]) Arrays.copyOf(rf0VarArr, rf0VarArr.length));
        collection.getClass();
    }
}
