package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.appmetrics.storage.MetricsDatabase;
import expo.modules.appmetrics.storage.SessionSharedObject;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ji extends i47 implements Function2 {
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ wi z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji(int i, wi wiVar, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = i;
        this.z = wiVar;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        wi wiVar = this.z;
        switch (i) {
            case 0:
                return new ji(0, wiVar, rt0Var);
            case 1:
                return new ji(1, wiVar, rt0Var);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new ji(2, wiVar, rt0Var);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new ji(3, wiVar, rt0Var);
            default:
                return new ji(4, wiVar, rt0Var);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                break;
        }
        return ((ji) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        Object z46Var;
        sn4 sn4Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        switch (this.x) {
            case 0:
                ov0 ov0Var = ov0.x;
                int i = this.y;
                if (i == 0) {
                    tn2.C(obj);
                    wi wiVar = this.z;
                    this.y = 1;
                    if (wi.a(wiVar, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case 1:
                ov0 ov0Var2 = ov0.x;
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    SessionSharedObject sessionSharedObjectC = this.z.c();
                    this.y = 1;
                    if (sessionSharedObjectC.F0(this) == ov0Var2) {
                        return ov0Var2;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                MetricsDatabase metricsDatabaseP = MetricsDatabase.l.p(this.z.b());
                nt0 nt0Var = this.z.getAppContext().g;
                String string = this.z.b().getSharedPreferences("dev.expo.app-metrics", 0).getString("networkTracesConfiguration", null);
                if (string != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        boolean zOptBoolean = jSONObject.optBoolean("enabled", false);
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("hosts");
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            arrayList = new ArrayList(length);
                            for (int i3 = 0; i3 < length; i3++) {
                                arrayList.add(jSONArrayOptJSONArray.getString(i3));
                            }
                        } else {
                            arrayList = null;
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("methods");
                        if (jSONArrayOptJSONArray2 != null) {
                            int length2 = jSONArrayOptJSONArray2.length();
                            arrayList2 = new ArrayList(length2);
                            for (int i4 = 0; i4 < length2; i4++) {
                                arrayList2.add(jSONArrayOptJSONArray2.getString(i4));
                            }
                        } else {
                            arrayList2 = null;
                        }
                        z46Var = new sn4(zOptBoolean, arrayList, arrayList2);
                    } catch (Throwable th) {
                        z46Var = new z46(th);
                    }
                    Object sn4Var2 = new sn4();
                    if (z46Var instanceof z46) {
                        z46Var = sn4Var2;
                    }
                    sn4Var = (sn4) z46Var;
                    break;
                } else {
                    sn4Var = new sn4();
                }
                jn4 jn4Var = new jn4(metricsDatabaseP, nt0Var, sn4Var, this.z.c().D);
                this.z.f = jn4Var;
                in4 in4Var = in4.f;
                in4Var.getClass();
                synchronized (in4Var.a) {
                    in4Var.d = jn4Var;
                    dk dkVar = in4Var.b;
                    arrayList3 = new ArrayList();
                    for (Object obj2 : dkVar) {
                        if (!in4Var.e.contains(((an4) obj2).a)) {
                            arrayList3.add(obj2);
                        }
                    }
                }
                if (!arrayList3.isEmpty()) {
                    kh khVar = new kh(in4Var, 8, arrayList3);
                    if (!arrayList3.isEmpty()) {
                        qj8.q((nv0) jn4Var.c, null, null, new m41(jn4Var, arrayList3, khVar, null), 3);
                    }
                }
                return Unit.INSTANCE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                wi wiVar2 = this.z;
                ov0 ov0Var3 = ov0.x;
                int i5 = this.y;
                if (i5 == 0) {
                    tn2.C(obj);
                    ReactApplicationContext reactApplicationContextB = wiVar2.b();
                    yd3 yd3Var = bw0.a;
                    z98 z98Var = new z98(10, new File(reactApplicationContextB.getNoBackupFilesDir(), "expo-app-metrics/crashes"));
                    j18 j18Var = new j18(14, wiVar2.b());
                    pm4 pm4Var = new pm4(wiVar2.b());
                    fi fiVar = (fi) wiVar2.g.getValue();
                    nc1 nc1Var = new nc1(z98Var, j18Var, pm4Var, fiVar != null ? fiVar.c : null, new ni(wiVar2, null), 2);
                    this.y = 1;
                    if (nc1Var.n(this) == ov0Var3) {
                        return ov0Var3;
                    }
                } else {
                    if (i5 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                ov0 ov0Var4 = ov0.x;
                int i6 = this.y;
                if (i6 == 0) {
                    tn2.C(obj);
                    wi wiVar3 = this.z;
                    this.y = 1;
                    if (wi.a(wiVar3, this) == ov0Var4) {
                        return ov0Var4;
                    }
                } else {
                    if (i6 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            default:
                ov0 ov0Var5 = ov0.x;
                int i7 = this.y;
                if (i7 == 0) {
                    tn2.C(obj);
                    SessionSharedObject sessionSharedObjectC2 = this.z.c();
                    this.y = 1;
                    if (sessionSharedObjectC2.I0(this) == ov0Var5) {
                        return ov0Var5;
                    }
                } else {
                    if (i7 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
