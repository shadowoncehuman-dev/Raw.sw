package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j31 {
    public final /* synthetic */ li4 a;
    public final /* synthetic */ vx5 b;
    public final /* synthetic */ yx5 c;
    public final /* synthetic */ c41 d;

    public j31(li4 li4Var, vx5 vx5Var, yx5 yx5Var, c41 c41Var) {
        this.a = li4Var;
        this.b = vx5Var;
        this.c = yx5Var;
        this.d = c41Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [i31, java.lang.Object, tt0] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [li4] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [li4] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, li4] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v8, types: [c41] */
    /* JADX WARN: Type inference failed for: r9v1, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final Object a(ki kiVar, tt0 tt0Var) throws Throwable {
        ?? i31Var;
        Throwable th;
        vx5 vx5Var;
        yx5 yx5Var;
        ?? r10;
        ?? r9;
        c41 c41Var;
        yx5 yx5Var2;
        ?? r8;
        Object obj;
        ?? r0;
        if (tt0Var instanceof i31) {
            i31 i31Var2 = (i31) tt0Var;
            int i = i31Var2.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                i31Var2.E = i - Integer.MIN_VALUE;
                i31Var = i31Var2;
            } else {
                i31Var = new i31(this, tt0Var);
            }
        } else {
            i31Var = new i31(this, tt0Var);
        }
        Object obj2 = ((i31) i31Var).C;
        ?? r1 = ((i31) i31Var).E;
        ov0 ov0Var = ov0.x;
        try {
            try {
                try {
                    if (r1 == 0) {
                        tn2.C(obj2);
                        ((i31) i31Var).x = kiVar;
                        ?? r11 = this.a;
                        ((i31) i31Var).y = r11;
                        vx5Var = this.b;
                        ((i31) i31Var).z = vx5Var;
                        yx5Var = this.c;
                        ((i31) i31Var).A = yx5Var;
                        c41 c41Var2 = this.d;
                        ((i31) i31Var).B = c41Var2;
                        ((i31) i31Var).E = 1;
                        Object objE = r11.e(i31Var);
                        c41Var = c41Var2;
                        r9 = kiVar;
                        r10 = r11;
                        if (objE != ov0Var) {
                        }
                        return ov0Var;
                    }
                    if (r1 == 1) {
                        c41 c41Var3 = ((i31) i31Var).B;
                        yx5 yx5Var3 = ((i31) i31Var).A;
                        vx5Var = (vx5) ((i31) i31Var).z;
                        li4 li4Var = (li4) ((i31) i31Var).y;
                        Function2 function2 = (Function2) ((i31) i31Var).x;
                        tn2.C(obj2);
                        yx5Var = yx5Var3;
                        r9 = function2;
                        r10 = li4Var;
                        c41Var = c41Var3;
                    } else {
                        if (r1 == 2) {
                            c41 c41Var4 = (c41) ((i31) i31Var).z;
                            yx5Var2 = (yx5) ((i31) i31Var).y;
                            li4 li4Var2 = (li4) ((i31) i31Var).x;
                            tn2.C(obj2);
                            r1 = li4Var2;
                            r8 = c41Var4;
                            if (!t73.d(obj2, yx5Var2.x)) {
                                ((i31) i31Var).x = r1;
                                ((i31) i31Var).y = yx5Var2;
                                ((i31) i31Var).z = obj2;
                                ((i31) i31Var).E = 3;
                                if (r8.i(obj2, false, i31Var) != ov0Var) {
                                    obj = obj2;
                                    r0 = r1;
                                }
                                return ov0Var;
                            }
                            i31Var = r1;
                            Object obj3 = yx5Var2.x;
                            i31Var.i(null);
                            return obj3;
                        }
                        if (r1 != 3) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = ((i31) i31Var).z;
                        yx5Var2 = (yx5) ((i31) i31Var).y;
                        li4 li4Var3 = (li4) ((i31) i31Var).x;
                        tn2.C(obj2);
                        r0 = li4Var3;
                    }
                    yx5Var2.x = obj;
                    i31Var = r0;
                    Object obj4 = yx5Var2.x;
                    i31Var.i(null);
                    return obj4;
                    if (vx5Var.x) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj5 = yx5Var.x;
                    ((i31) i31Var).x = r10;
                    ((i31) i31Var).y = yx5Var;
                    ((i31) i31Var).z = c41Var;
                    ((i31) i31Var).A = null;
                    ((i31) i31Var).B = null;
                    ((i31) i31Var).E = 2;
                    Object objInvoke = r9.invoke(obj5, i31Var);
                    if (objInvoke != ov0Var) {
                        r1 = r10;
                        obj2 = objInvoke;
                        yx5Var2 = yx5Var;
                        r8 = c41Var;
                        if (!t73.d(obj2, yx5Var2.x)) {
                            ((i31) i31Var).x = r1;
                            ((i31) i31Var).y = yx5Var2;
                            ((i31) i31Var).z = obj2;
                            ((i31) i31Var).E = 3;
                            if (r8.i(obj2, false, i31Var) != ov0Var) {
                                obj = obj2;
                                r0 = r1;
                                yx5Var2.x = obj;
                                i31Var = r0;
                            }
                        } else {
                            i31Var = r1;
                        }
                        Object obj6 = yx5Var2.x;
                        i31Var.i(null);
                        return obj6;
                    }
                    return ov0Var;
                } catch (Throwable th2) {
                    th = th2;
                    i31Var = r10;
                    i31Var.i(null);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                i31Var = r1;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
