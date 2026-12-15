package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dv4 extends i47 implements dk2 {
    public int x;
    public final /* synthetic */ fv4 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv4(rt0 rt0Var, fv4 fv4Var) {
        super(3, rt0Var);
        this.y = fv4Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        return new dv4((rt0) obj3, this.y).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0062 */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 */
    /* JADX WARN: Code duplicated, block: B:38:0x0079 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        if (r8 == r7) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.x
            r1 = 0
            r2 = 3
            r3 = 2
            r4 = 1
            java.lang.String r5 = "observabilityManager"
            fv4 r6 = r8.y
            ov0 r7 = ov0.x
            if (r0 == 0) goto L2a
            if (r0 == r4) goto L24
            if (r0 == r3) goto L1e
            if (r0 != r2) goto L18
            tn2.C(r9)
            goto L76
        L18:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r8)
            return r1
        L1e:
            int r0 = r8.z
            tn2.C(r9)
            goto L5e
        L24:
            int r0 = r8.z
            tn2.C(r9)
            goto L46
        L2a:
            tn2.C(r9)
            zu4 r9 = r6.a
            if (r9 == 0) goto L81
            r0 = 0
            r8.z = r0
            r8.x = r4
            java.lang.Object r9 = r9.A
            fy r9 = (fy) r9
            java.lang.Object r9 = r9.c(r8)
            if (r9 != r7) goto L41
            goto L43
        L41:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L43:
            if (r9 != r7) goto L46
            goto L75
        L46:
            zu4 r9 = r6.a
            if (r9 == 0) goto L7d
            r8.z = r0
            r8.x = r3
            java.lang.Object r9 = r9.A
            fy r9 = (fy) r9
            java.lang.Object r9 = r9.b(r8)
            if (r9 != r7) goto L59
            goto L5b
        L59:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L5b:
            if (r9 != r7) goto L5e
            goto L75
        L5e:
            zu4 r9 = r6.a
            if (r9 == 0) goto L79
            r8.z = r0
            r8.x = r2
            java.lang.Object r9 = r9.A
            fy r9 = (fy) r9
            java.lang.Object r8 = r9.d(r8)
            if (r8 != r7) goto L71
            goto L73
        L71:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L73:
            if (r8 != r7) goto L76
        L75:
            return r7
        L76:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L79:
            t73.J(r5)
            throw r1
        L7d:
            t73.J(r5)
            throw r1
        L81:
            t73.J(r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dv4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
