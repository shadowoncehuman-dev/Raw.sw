package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.interfaces.constants.ConstantsInterface;
import expo.modules.observe.ObservabilityBackgroundWorker;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cv4 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ fv4 y;

    public /* synthetic */ cv4(fv4 fv4Var, int i) {
        this.x = i;
        this.y = fv4Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031 */
    /* JADX WARN: Code duplicated, block: B:14:0x0034 */
    /* JADX WARN: Code duplicated, block: B:17:0x0039 */
    /* JADX WARN: Code duplicated, block: B:20:0x003e */
    /* JADX WARN: Code duplicated, block: B:23:0x005f */
    /* JADX WARN: Code duplicated, block: B:25:0x006a */
    public final Object invoke() {
        Object next;
        qf4 qf4Var;
        hf4 hf4Var;
        wi wiVar;
        int i = this.x;
        fv4 fv4Var = this.y;
        switch (i) {
            case 0:
                String string = new ba5(fv4.a(fv4Var), 12).J0().toString();
                string.getClass();
                String lowerCase = string.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return lowerCase;
            case 1:
                zu4 zu4Var = fv4Var.a;
                if (zu4Var == null) {
                    t73.J("observabilityManager");
                    throw null;
                }
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) zu4Var.y;
                fy fyVar = (fy) zu4Var.A;
                String str = fyVar.c;
                String str2 = fyVar.d;
                rr0 rr0Var = new rr0(2, false, false, false, false, -1L, -1L, gl0.f1(new LinkedHashSet()));
                Pair[] pairArr = {new Pair("projectId", str), new Pair("baseUrl", str2)};
                j18 j18Var = new j18(11);
                for (int i2 = 0; i2 < 2; i2++) {
                    Pair pair = pairArr[i2];
                    j18Var.A(pair.y, (String) pair.x);
                }
                a21 a21Var = new a21((HashMap) j18Var.y);
                a21.b(a21Var);
                aw4 aw4Var = new aw4(ObservabilityBackgroundWorker.class);
                y58 y58Var = (y58) aw4Var.y;
                y58Var.j = rr0Var;
                y58Var.e = a21Var;
                nx4 nx4VarB = aw4Var.b();
                o58 o58VarA = o58.a(reactApplicationContext);
                o58VarA.getClass();
                new i58(o58VarA, "eas-observe-dispatch", Collections.singletonList(nx4VarB)).a();
                return Unit.INSTANCE;
            default:
                Iterator it = fv4Var.getAppContext().i.y.values().iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    qf4Var = (qf4) next;
                    if (qf4Var != null) {
                        hf4Var = qf4Var.a;
                    } else {
                        hf4Var = null;
                    }
                    if (!(hf4Var instanceof wi)) {
                        hf4Var = null;
                    }
                    wiVar = (wi) hf4Var;
                    if (wiVar != null) {
                        a66.m("AppMetricsModule is required by ObserveModule. Make sure expo-app-metrics is installed.");
                        return null;
                    }
                    fv4Var.b = wiVar;
                    sk6 sk6VarD = wiVar.d();
                    ReactApplicationContext reactApplicationContextA = fv4.a(fv4Var);
                    Object obj = ((LinkedHashMap) fv4Var.getAppContext().j.z).get(ConstantsInterface.class);
                    fv4Var.a = new zu4(reactApplicationContextA, (ConstantsInterface) (obj instanceof ConstantsInterface ? obj : null), sk6VarD);
                    return Unit.INSTANCE;
                } while (!(((qf4) next).a instanceof wi));
                qf4Var = (qf4) next;
                if (qf4Var != null) {
                    hf4Var = qf4Var.a;
                } else {
                    hf4Var = null;
                }
                if (!(hf4Var instanceof wi)) {
                    hf4Var = null;
                }
                wiVar = (wi) hf4Var;
                if (wiVar != null) {
                    a66.m("AppMetricsModule is required by ObserveModule. Make sure expo-app-metrics is installed.");
                    return null;
                }
                fv4Var.b = wiVar;
                sk6 sk6VarD2 = wiVar.d();
                ReactApplicationContext reactApplicationContextA2 = fv4.a(fv4Var);
                Object obj2 = ((LinkedHashMap) fv4Var.getAppContext().j.z).get(ConstantsInterface.class);
                fv4Var.a = new zu4(reactApplicationContextA2, (ConstantsInterface) (obj2 instanceof ConstantsInterface ? obj2 : null), sk6VarD2);
                return Unit.INSTANCE;
        }
    }
}
