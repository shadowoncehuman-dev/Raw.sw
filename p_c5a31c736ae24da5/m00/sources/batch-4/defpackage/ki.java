package defpackage;

import expo.modules.appmetrics.logevents.Severity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ki extends i47 implements Function2 {
    public Object A;
    public Object B;
    public /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ int x = 1;
    public int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(wi wiVar, String str, String str2, Severity severity, Map map, vc6 vc6Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.z = wiVar;
        this.A = str;
        this.B = str2;
        this.C = severity;
        this.D = map;
        this.E = vc6Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.E;
        Object obj3 = this.D;
        switch (i) {
            case 0:
                return new ki((wi) this.z, (String) this.A, (String) this.B, (Severity) this.C, (Map) obj3, (vc6) obj2, rt0Var);
            default:
                ki kiVar = new ki((List) obj3, (ArrayList) obj2, rt0Var);
                kiVar.C = obj;
                return kiVar;
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case 0:
                return ((ki) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((ki) create(obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 */
    /* JADX WARN: Code duplicated, block: B:19:0x0078 */
    /* JADX WARN: Code duplicated, block: B:48:? */
    /* JADX WARN: Code duplicated, block: B:49:? */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0076 -> B:12:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a0 -> B:12:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions stack size limit reached
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(List list, ArrayList arrayList, rt0 rt0Var) {
        super(2, rt0Var);
        this.D = list;
        this.E = arrayList;
    }
}
