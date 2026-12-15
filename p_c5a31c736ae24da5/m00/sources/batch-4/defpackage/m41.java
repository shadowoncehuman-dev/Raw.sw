package defpackage;

import android.util.Log;
import expo.modules.appmetrics.networkrequests.NetworkRequestFilter;
import expo.modules.appmetrics.storage.MetricsDatabase;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m41 extends i47 implements Function2 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ int x = 1;
    public int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m41(n41 n41Var, ql qlVar, UpdatesDatabase updatesDatabase, aq1 aq1Var, JSONObject jSONObject, rt0 rt0Var) {
        super(2, rt0Var);
        this.z = n41Var;
        this.A = qlVar;
        this.B = updatesDatabase;
        this.C = aq1Var;
        this.D = jSONObject;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.D;
        Object obj3 = this.C;
        Object obj4 = this.B;
        switch (i) {
            case 0:
                return new m41((n41) this.z, (ql) this.A, (UpdatesDatabase) obj4, (aq1) obj3, (JSONObject) obj2, rt0Var);
            default:
                return new m41((jn4) obj4, (ArrayList) obj3, (kh) obj2, rt0Var);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
        }
        return ((m41) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0097 -> B:14:0x003d). Please report as a decompilation issue!!! */
    public final Object invokeSuspend(Object obj) throws Throwable {
        sn4 sn4Var;
        ?? it = "call to 'resume' before 'invoke' with coroutine";
        switch (this.x) {
            case 0:
                ql qlVar = (ql) this.A;
                ov0 ov0Var = ov0.x;
                int i = this.y;
                if (i == 0) {
                    tn2.C(obj);
                    n41 n41Var = (n41) this.z;
                    UpdatesDatabase updatesDatabase = (UpdatesDatabase) this.B;
                    aq1 aq1Var = (aq1) this.C;
                    JSONObject jSONObject = (JSONObject) this.D;
                    this.y = 1;
                    obj = n41Var.f(qlVar, updatesDatabase, aq1Var, jSONObject, this);
                    if (obj == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return new Pair(qlVar, (File) obj);
            default:
                ov0 ov0Var2 = ov0.x;
                int i2 = this.y;
                try {
                    if (i2 == 0) {
                        tn2.C(obj);
                        sn4Var = (sn4) ((jn4) this.B).d;
                        it = ((ArrayList) this.C).iterator();
                    } else {
                        if (i2 != 1) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Iterator it2 = (Iterator) this.A;
                        sn4Var = (sn4) this.z;
                        tn2.C(obj);
                        it = it2;
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    t78.b(Log.w("ExpoAppMetrics", "Failed to persist a network request span", e2));
                    it = it;
                }
                while (it.hasNext()) {
                    an4 an4Var = (an4) it.next();
                    String str = an4Var.b;
                    String str2 = an4Var.c;
                    sn4Var.getClass();
                    str2.getClass();
                    if (!sn4Var.a ? false : ((NetworkRequestFilter) sn4Var.d.getValue()).matches(str, str2)) {
                        ht6 ht6VarA = kn4.a(an4Var, ((jn4) this.B).a);
                        kt6 kt6VarA = ((MetricsDatabase) ((jn4) this.B).b).A();
                        this.z = sn4Var;
                        this.A = it;
                        this.y = 1;
                        if (g07.x(kt6VarA.a, new w31(kt6VarA, ht6VarA, null, 3), this) == ov0Var2) {
                            return ov0Var2;
                        }
                    }
                }
                ((kh) this.D).invoke();
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m41(jn4 jn4Var, ArrayList arrayList, kh khVar, rt0 rt0Var) {
        super(2, rt0Var);
        this.B = jn4Var;
        this.C = arrayList;
        this.D = khVar;
    }
}
