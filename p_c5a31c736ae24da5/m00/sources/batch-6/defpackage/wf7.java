package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wf7 extends i47 implements Function2 {
    public int A;
    public int B;
    public int C;
    public int D;
    public final /* synthetic */ gv4[] E;
    public final /* synthetic */ xf7 F;
    public final /* synthetic */ ce7 G;
    public gv4[] x;
    public xf7 y;
    public ce7 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf7(gv4[] gv4VarArr, xf7 xf7Var, ce7 ce7Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.E = gv4VarArr;
        this.F = xf7Var;
        this.G = ce7Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new wf7(this.E, this.F, this.G, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((wf7) create((g15) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031 */
    /* JADX WARN: Code duplicated, block: B:13:0x003b */
    /* JADX WARN: Code duplicated, block: B:15:0x003f */
    /* JADX WARN: Code duplicated, block: B:16:0x0041 */
    /* JADX WARN: Code duplicated, block: B:19:0x0056 */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 */
    /* JADX WARN: Code duplicated, block: B:23:0x005d */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:27:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            int r0 = r11.D
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto Lb
            if (r0 != r2) goto L1b
        Lb:
            int r0 = r11.C
            int r4 = r11.B
            int r5 = r11.A
            ce7 r6 = r11.z
            xf7 r7 = r11.y
            gv4[] r8 = r11.x
            tn2.C(r12)
            goto L57
        L1b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r11)
            return r1
        L21:
            tn2.C(r12)
            gv4[] r12 = r11.E
            int r0 = r12.length
            r4 = 0
            xf7 r5 = r11.F
            ce7 r6 = r11.G
            r8 = r12
            r12 = r4
            r7 = r5
        L2f:
            if (r4 >= r0) goto L75
            r5 = r8[r4]
            int r9 = r12 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L72
            ov0 r10 = ov0.x
            if (r5 == r3) goto L5d
            if (r5 != r2) goto L59
            r11.x = r8
            r11.y = r7
            r11.z = r6
            r11.A = r9
            r11.B = r4
            r11.C = r0
            r11.D = r2
            java.lang.Object r12 = defpackage.xf7.d(r7, r6, r12, r11)
            if (r12 != r10) goto L56
            goto L71
        L56:
            r5 = r9
        L57:
            r12 = r5
            goto L73
        L59:
            c82.b()
            return r1
        L5d:
            r11.x = r8
            r11.y = r7
            r11.z = r6
            r11.A = r9
            r11.B = r4
            r11.C = r0
            r11.D = r3
            java.lang.Object r12 = defpackage.xf7.c(r7, r6, r12, r11)
            if (r12 != r10) goto L56
        L71:
            return r10
        L72:
            r12 = r9
        L73:
            int r4 = r4 + r3
            goto L2f
        L75:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
