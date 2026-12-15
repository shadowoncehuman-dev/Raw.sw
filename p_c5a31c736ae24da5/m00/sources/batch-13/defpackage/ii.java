package defpackage;

import android.content.res.Configuration;
import android.net.Uri;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.appmetrics.jserrors.ErrorReport;
import expo.modules.audio.BaseAudioPlayer;
import java.util.List;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ii extends i47 implements Function2 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(rt0 rt0Var, e66 e66Var, Function1 function1) {
        super(2, rt0Var);
        this.x = 13;
        this.z = e66Var;
        this.A = function1;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.A;
        switch (i) {
            case 0:
                return new ii((wi) this.z, (ErrorReport) obj2, rt0Var, 0);
            case 1:
                return new ii((wi) this.z, (zd4) obj2, rt0Var, 1);
            case 2:
                return new ii((t58) this.z, (Cipher) obj2, rt0Var, 2);
            case 3:
                ii iiVar = new ii(3, rt0Var, (BaseAudioPlayer) obj2);
                iiVar.z = obj;
                return iiVar;
            case 4:
                ii iiVar2 = new ii(4, rt0Var, (d10) obj2);
                iiVar2.z = obj;
                return iiVar2;
            case 5:
                ii iiVar3 = new ii(5, rt0Var, (p10) obj2);
                iiVar3.z = obj;
                return iiVar3;
            case 6:
                ii iiVar4 = new ii(6, rt0Var, (se0) obj2);
                iiVar4.z = obj;
                return iiVar4;
            case 7:
                ii iiVar5 = new ii(7, rt0Var, (te0) obj2);
                iiVar5.z = obj;
                return iiVar5;
            case 8:
                return new ii((Function2) this.z, (a95) obj2, rt0Var, 8);
            case 9:
                return new ii((Function2) this.z, (yx5) obj2, rt0Var, 9);
            case 10:
                ii iiVar6 = new ii(10, rt0Var, (wq0) obj2);
                iiVar6.z = obj;
                return iiVar6;
            case 11:
                return new ii((lx0) this.z, (ReactApplicationContext) obj2, rt0Var, 11);
            case 12:
                return new ii((e66) this.z, (i1) obj2, rt0Var, 12);
            case 13:
                return new ii(rt0Var, (e66) this.z, (Function1) obj2);
            case 14:
                ii iiVar7 = new ii(14, rt0Var, (List) obj2);
                iiVar7.z = obj;
                return iiVar7;
            case 15:
                return new ii((Function2) this.z, (b21) obj2, rt0Var, 15);
            case 16:
                ii iiVar8 = new ii(16, rt0Var, (c41) obj2);
                iiVar8.z = obj;
                return iiVar8;
            case 17:
                return new ii((n62) this.z, (d62) obj2, rt0Var, 17);
            case 18:
                return new ii((ga3) this.z, (Function1) obj2, rt0Var, 18);
            case 19:
                return new ii((ga3) this.z, (da5) obj2, rt0Var, 19);
            case 20:
                return new ii((g16) this.z, (fv3) obj2, rt0Var, 20);
            case 21:
                return new ii((lc1) this.z, (n23) obj2, rt0Var, 21);
            case 22:
                return new ii((z34) this.z, (Uri) obj2, rt0Var, 22);
            case 23:
                return new ii((Function2) this.z, (qf4) obj2, rt0Var, 23);
            case 24:
                return new ii((an4) this.z, (jn4) obj2, rt0Var, 24);
            case 25:
                return new ii((Function2) this.z, (k15) obj2, rt0Var, 25);
            case 26:
                return new ii((bn5) this.z, (String) obj2, rt0Var, 26);
            case 27:
                return new ii((bn5) this.z, (Configuration) obj2, rt0Var, 27);
            case 28:
                return new ii((so5) this.z, (kw5) obj2, rt0Var, 28);
            default:
                return new ii((q06) this.z, (so5) obj2, rt0Var, 29);
        }
    }

    public final Object invoke(Object obj, Object obj2) throws rs {
        switch (this.x) {
            case 0:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                ((ii) create((ub2) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
                return ov0.x;
            case 4:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((ii) create((vb5) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((ii) create((ub2) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((ii) create((vb5) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 13:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 14:
                return ((ii) create((j31) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 15:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 16:
                return ((ii) create((nc4) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 17:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 18:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 19:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 20:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 21:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 22:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 23:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 24:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 25:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 26:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 27:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 28:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((ii) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:429:0x0797 */
    /* JADX WARN: Code duplicated, block: B:432:0x07a5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:433:0x07b5 -> B:429:0x0797). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws rs {
        /*
            Method dump skipped, instruction units count: 2520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii(int i, rt0 rt0Var, Object obj) {
        super(2, rt0Var);
        this.x = i;
        this.A = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii(Object obj, Object obj2, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = obj;
        this.A = obj2;
    }
}
