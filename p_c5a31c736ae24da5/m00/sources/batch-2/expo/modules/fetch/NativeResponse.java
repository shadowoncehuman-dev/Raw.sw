package expo.modules.fetch;

import android.util.Log;
import defpackage.qs5;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lexpo/modules/fetch/NativeResponse;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Ljb0;", "expo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeResponse extends SharedObject implements jb0 {
    public final t46 A;
    public u46 B;
    public final ArrayList C;
    public jk4 D;
    public Exception E;
    public NativeRequestRedirect F;
    public final nv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeResponse(mh mhVar, nv0 nv0Var) {
        super(mhVar.b);
        mhVar.getClass();
        nv0Var.getClass();
        this.z = nv0Var;
        this.A = new t46(0);
        this.B = u46.y;
        this.C = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b */
    /* JADX WARN: Code duplicated, block: B:25:0x0050 */
    /* JADX WARN: Code duplicated, block: B:26:0x0051 */
    /* JADX WARN: Code duplicated, block: B:29:0x0060 */
    /* JADX WARN: Code duplicated, block: B:31:0x0066 */
    /* JADX WARN: Code duplicated, block: B:32:0x0073 */
    /* JADX WARN: Code duplicated, block: B:34:0x0079 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0049 -> B:23:0x004c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public static final java.lang.Object D0(expo.modules.fetch.NativeResponse r6, q60 r7, tt0 r8) {
        /*
            boolean r0 = r8 instanceof ik4
            if (r0 == 0) goto L13
            r0 = r8
            ik4 r0 = (ik4) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            ik4 r0 = new ik4
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.y
            int r1 = r0.A
            r2 = 0
            u46 r3 = u46.C
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 != r4) goto L2c
            q60 r7 = r0.x
            tn2.C(r8)     // Catch: java.io.IOException -> L2a
            goto L4c
        L2a:
            r7 = move-exception
            goto L7f
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r6)
            return r2
        L32:
            tn2.C(r8)
        L35:
            ra1 r8 = xj1.a     // Catch: java.io.IOException -> L2a
            m91 r8 = m91.x     // Catch: java.io.IOException -> L2a
            aq r1 = new aq     // Catch: java.io.IOException -> L2a
            r5 = 4
            r1.<init>(r5, r2, r7)     // Catch: java.io.IOException -> L2a
            r0.x = r7     // Catch: java.io.IOException -> L2a
            r0.A = r4     // Catch: java.io.IOException -> L2a
            java.lang.Object r8 = qj8.F(r8, r1, r0)     // Catch: java.io.IOException -> L2a
            ov0 r1 = ov0.x
            if (r8 != r1) goto L4c
            return r1
        L4c:
            byte[] r8 = (byte[]) r8     // Catch: java.io.IOException -> L2a
            if (r8 != 0) goto L51
            goto L95
        L51:
            u46 r1 = u46.A     // Catch: java.io.IOException -> L2a
            u46 r5 = u46.D     // Catch: java.io.IOException -> L2a
            u46[] r5 = new u46[]{r1, r3, r5}     // Catch: java.io.IOException -> L2a
            boolean r5 = r6.F0(r5)     // Catch: java.io.IOException -> L2a
            if (r5 == 0) goto L60
            goto L95
        L60:
            u46 r5 = r6.E0()     // Catch: java.io.IOException -> L2a
            if (r5 != r1) goto L73
            t46 r1 = r6.A     // Catch: java.io.IOException -> L2a
            r1.getClass()     // Catch: java.io.IOException -> L2a
            r1.b = r4     // Catch: java.io.IOException -> L2a
            java.util.ArrayList r1 = r1.a     // Catch: java.io.IOException -> L2a
            r1.add(r8)     // Catch: java.io.IOException -> L2a
            goto L35
        L73:
            u46 r1 = r6.E0()     // Catch: java.io.IOException -> L2a
            if (r1 != r3) goto L95
            java.lang.String r1 = "didReceiveResponseData"
            r6.m0(r1, r8)     // Catch: java.io.IOException -> L2a
            goto L35
        L7f:
            r6.E = r7
            u46 r8 = r6.E0()
            if (r8 != r3) goto L90
            java.lang.String r8 = "didFailWithError"
            java.lang.String r7 = defpackage.qs5.A(r7)
            r6.m0(r8, r7)
        L90:
            u46 r7 = u46.E
            r6.G0(r7)
        L95:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.fetch.NativeResponse.D0(expo.modules.fetch.NativeResponse, q60, tt0):java.lang.Object");
    }

    public final u46 E0() {
        u46 u46Var;
        synchronized (this) {
            u46Var = this.B;
        }
        return u46Var;
    }

    public final boolean F0(u46... u46VarArr) {
        if (zk.R(E0(), u46VarArr)) {
            return false;
        }
        String strK0 = zk.k0(u46VarArr, ",", null, null, new w53(11), 30);
        Log.w("NativeResponse", "Invalid state - currentState[" + E0().x + "] validStates[" + strK0 + "]");
        return true;
    }

    public final void G0(u46 u46Var) {
        synchronized (this) {
            this.B = u46Var;
        }
        qj8.q(this.z, null, null, new li(this, u46Var, null, 21), 3);
    }

    public final byte[] H0() {
        u46 u46Var = u46.A;
        u46 u46Var2 = u46.B;
        if (F0(u46Var, u46Var2)) {
            return null;
        }
        u46 u46VarE0 = E0();
        t46 t46Var = this.A;
        if (u46VarE0 == u46Var) {
            G0(u46.C);
            m0("didReceiveResponseData", t46Var.b(false).array());
        } else if (E0() == u46Var2) {
            return t46Var.b(false).array();
        }
        return null;
    }

    public final void I0(List list, Function1 function1) {
        if (list.contains(E0())) {
            function1.invoke(E0());
        } else {
            this.C.add(new sw0(list, 5, function1));
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void Z() {
        this.A.b(false);
    }

    public final void onFailure(ya0 ya0Var, IOException iOException) {
        if (t73.d(iOException.getMessage(), "Canceled")) {
            return;
        }
        u46 u46Var = u46.D;
        u46 u46Var2 = u46.z;
        u46 u46Var3 = u46.A;
        u46 u46Var4 = u46.C;
        if (F0(u46Var2, u46Var3, u46Var4, u46Var)) {
            return;
        }
        if (E0() == u46Var4) {
            m0("didFailWithError", qs5.A(iOException));
        }
        this.E = iOException;
        G0(u46.E);
        o0("readyForJSFinalization", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a */
    /* JADX WARN: Code duplicated, block: B:23:0x007b */
    /* JADX WARN: Code duplicated, block: B:7:0x0010 */
    /* JADX WARN: Code duplicated, block: B:9:0x0016 */
    public final void onResponse(ya0 ya0Var, m46 m46Var) {
        z22 z22Var;
        int i = m46Var.A;
        boolean z = false;
        if (i != 307 && i != 308) {
            switch (i) {
                case 300:
                case 301:
                case 302:
                case 303:
                    if (this.F == NativeRequestRedirect.ERROR) {
                        m46Var.close();
                        z22Var = new z22("Redirect is not allowed when redirect mode is 'error'", null);
                        this.E = z22Var;
                        if (E0() == u46.C) {
                            m0("didFailWithError", qs5.A(z22Var));
                        }
                        G0(u46.E);
                        o0("readyForJSFinalization", new Object[0]);
                        return;
                    }
                    break;
            }
        } else if (this.F == NativeRequestRedirect.ERROR) {
            m46Var.close();
            z22Var = new z22("Redirect is not allowed when redirect mode is 'error'", null);
            this.E = z22Var;
            if (E0() == u46.C) {
                m0("didFailWithError", qs5.A(z22Var));
            }
            G0(u46.E);
            o0("readyForJSFinalization", new Object[0]);
            return;
        }
        String str = m46Var.z;
        fr2 fr2Var = m46Var.C;
        ArrayList arrayList = new ArrayList(il0.j0(fr2Var, 10));
        Iterator it = fr2Var.iterator();
        while (true) {
            a3 a3Var = (a3) it;
            if (!a3Var.hasNext()) {
                int i2 = m46Var.A;
                if (i2 != 307 && i2 != 308) {
                    switch (i2) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            z = true;
                            break;
                    }
                } else {
                    z = true;
                }
                this.D = new jk4(arrayList, i, str, ((jv2) m46Var.x.y).i, z);
                G0(u46.A);
                qj8.q(this.z, null, null, new xl(m46Var, this, null, 12), 3);
                return;
            }
            Pair pair = (Pair) a3Var.next();
            arrayList.add(new Pair(pair.x, pair.y));
        }
    }
}
