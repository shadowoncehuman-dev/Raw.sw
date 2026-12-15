package defpackage;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class to7 extends i47 implements Function2 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ c7 B;
    public int x;
    public final /* synthetic */ uo7 y;
    public final /* synthetic */ Context z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to7(uo7 uo7Var, Context context, boolean z, c7 c7Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.y = uo7Var;
        this.z = context;
        this.A = z;
        this.B = c7Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new to7(this.y, this.z, this.A, this.B, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((to7) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r7 == r4) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            int r0 = r7.x
            r1 = 0
            r2 = 2
            r3 = 1
            ov0 r4 = ov0.x
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 != r2) goto L11
            tn2.C(r8)
            goto L58
        L11:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r7)
            return r1
        L17:
            tn2.C(r8)
            goto L3d
        L1b:
            tn2.C(r8)
            android.content.Context r8 = r7.z
            r8.getClass()
            r7.x = r3
            ra1 r0 = xj1.a
            m91 r0 = m91.x
            ju7 r3 = new ju7
            r5 = 3
            boolean r6 = r7.A
            r3.<init>(r8, r6, r1, r5)
            java.lang.Object r8 = defpackage.qj8.F(r0, r3, r7)
            if (r8 != r4) goto L38
            goto L3a
        L38:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L3a:
            if (r8 != r4) goto L3d
            goto L57
        L3d:
            r7.x = r2
            ra1 r8 = xj1.a
            pq2 r8 = n04.a
            aq r0 = new aq
            r2 = 10
            c7 r3 = r7.B
            r0.<init>(r2, r1, r3)
            java.lang.Object r7 = defpackage.qj8.F(r8, r0, r7)
            if (r7 != r4) goto L53
            goto L55
        L53:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
        L55:
            if (r7 != r4) goto L58
        L57:
            return r4
        L58:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.to7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
