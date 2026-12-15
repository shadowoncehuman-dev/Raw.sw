package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b41 extends i47 implements Function2 {
    public final /* synthetic */ wx5 A;
    public final /* synthetic */ c41 B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ boolean D;
    public wx5 x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b41(wx5 wx5Var, c41 c41Var, Object obj, boolean z, rt0 rt0Var) {
        super(2, rt0Var);
        this.A = wx5Var;
        this.B = c41Var;
        this.C = obj;
        this.D = z;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        b41 b41Var = new b41(this.A, this.B, this.C, this.D, rt0Var);
        b41Var.z = obj;
        return b41Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((b41) create((j82) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0060, code lost:
    
        if (r6.b(r2, r8) == r7) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.y
            r1 = 0
            java.lang.Object r2 = r8.C
            c41 r3 = r8.B
            wx5 r4 = r8.A
            r5 = 2
            r6 = 1
            ov0 r7 = ov0.x
            if (r0 == 0) goto L27
            if (r0 == r6) goto L1d
            if (r0 != r5) goto L17
            tn2.C(r9)
            goto L63
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.a66.m(r8)
            return r1
        L1d:
            wx5 r0 = r8.x
            java.lang.Object r6 = r8.z
            j82 r6 = (j82) r6
            tn2.C(r9)
            goto L4e
        L27:
            tn2.C(r9)
            java.lang.Object r9 = r8.z
            j82 r9 = (j82) r9
            mq6 r0 = r3.f()
            r8.z = r9
            r8.x = r4
            r8.y = r6
            k66 r0 = r0.b
            java.lang.Object r0 = r0.x
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
            int r0 = r0.incrementAndGet()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r0)
            if (r6 != r7) goto L4a
            goto L62
        L4a:
            r0 = r6
            r6 = r9
            r9 = r0
            r0 = r4
        L4e:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0.x = r9
            r8.z = r1
            r8.x = r1
            r8.y = r5
            java.lang.Object r9 = r6.b(r2, r8)
            if (r9 != r7) goto L63
        L62:
            return r7
        L63:
            boolean r8 = r8.D
            if (r8 == 0) goto L7b
            k66 r8 = r3.E
            b21 r9 = new b21
            if (r2 == 0) goto L72
            int r0 = r2.hashCode()
            goto L73
        L72:
            r0 = 0
        L73:
            int r1 = r4.x
            r9.<init>(r0, r1, r2)
            r8.v(r9)
        L7b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b41.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
