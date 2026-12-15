package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mq6 {
    public final ni4 a = new ni4();
    public final k66 b = new k66(4);
    public final q31 c = new q31(1, new lq6(2, null));

    public mq6(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.x).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [mq6] */
    /* JADX WARN: Type inference failed for: r6v1, types: [li4] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [li4] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.jvm.functions.Function1 r7, tt0 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.jq6
            if (r0 == 0) goto L13
            r0 = r8
            jq6 r0 = (defpackage.jq6) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            jq6 r0 = new jq6
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.z
            int r1 = r0.B
            r2 = 2
            r3 = 1
            r4 = 0
            ov0 r5 = ov0.x
            if (r1 == 0) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.x
            li4 r6 = (li4) r6
            defpackage.tn2.C(r8)     // Catch: java.lang.Throwable -> L2f
            goto L60
        L2f:
            r7 = move-exception
            goto L64
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r6)
            return r4
        L37:
            ni4 r6 = r0.y
            java.lang.Object r7 = r0.x
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            defpackage.tn2.C(r8)
            goto L53
        L41:
            defpackage.tn2.C(r8)
            r0.x = r7
            ni4 r6 = r6.a
            r0.y = r6
            r0.B = r3
            java.lang.Object r8 = r6.e(r0)
            if (r8 != r5) goto L53
            goto L5f
        L53:
            r0.x = r6     // Catch: java.lang.Throwable -> L2f
            r0.y = r4     // Catch: java.lang.Throwable -> L2f
            r0.B = r2     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r5) goto L60
        L5f:
            return r5
        L60:
            r6.i(r4)
            return r8
        L64:
            r6.i(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq6.b(kotlin.jvm.functions.Function1, tt0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 */
    /* JADX WARN: Code duplicated, block: B:30:0x005f */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object c(Function2 function2, tt0 tt0Var) throws Throwable {
        kq6 kq6Var;
        ni4 ni4Var;
        boolean z;
        Throwable th;
        if (tt0Var instanceof kq6) {
            kq6Var = (kq6) tt0Var;
            int i = kq6Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                kq6Var.B = i - Integer.MIN_VALUE;
            } else {
                kq6Var = new kq6(this, tt0Var);
            }
        } else {
            kq6Var = new kq6(this, tt0Var);
        }
        Object obj = kq6Var.z;
        int i2 = kq6Var.B;
        if (i2 != 0) {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = kq6Var.y;
            ni4Var = kq6Var.x;
            try {
                tn2.C(obj);
                if (z) {
                    ni4Var.i(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    ni4Var.i(null);
                }
                throw th;
            }
        }
        tn2.C(obj);
        ni4 ni4Var2 = this.a;
        boolean zF = ni4Var2.f();
        try {
            Object objValueOf = Boolean.valueOf(zF);
            kq6Var.x = ni4Var2;
            kq6Var.y = zF;
            kq6Var.B = 1;
            Object objInvoke = function2.invoke(objValueOf, kq6Var);
            Object obj2 = ov0.x;
            if (objInvoke == obj2) {
                return obj2;
            }
            ni4Var = ni4Var2;
            z = zF;
            obj = objInvoke;
            if (z) {
                ni4Var.i(null);
            }
            return obj;
        } catch (Throwable th3) {
            ni4Var = ni4Var2;
            z = zF;
            th = th3;
            if (z) {
                ni4Var.i(null);
            }
            throw th;
        }
    }
}
