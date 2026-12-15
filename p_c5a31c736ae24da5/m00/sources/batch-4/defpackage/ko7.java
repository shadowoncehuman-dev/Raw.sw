package defpackage;

import expo.modules.updates.UpdatesModule;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ko7 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ UpdatesModule y;

    public /* synthetic */ ko7(UpdatesModule updatesModule, int i) {
        this.x = i;
        this.y = updatesModule;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c8 */
    public final Object invoke() throws JSONException {
        boolean z;
        p07 p07VarE;
        switch (this.x) {
            case 0:
                File filesDir = this.y.a().getFilesDir();
                filesDir.getClass();
                List listT = hl0.T(new k93[]{new k93("dev.expo.updates"), new k93(filesDir)});
                String strA = new jo7(new Date().getTime(), "UpdatesModule: getConstants called", "None", "info", null, null, null, null).a();
                ix3 ix3Var = ix3.Info;
                ix3.y.getClass();
                switch (ix3Var.ordinal()) {
                    case 0:
                    case 1:
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        break;
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        Iterator it = listT.iterator();
                        while (it.hasNext()) {
                            ((k93) it.next()).a(ix3Var, strA, null);
                        }
                        break;
                    default:
                        c82.b();
                        return null;
                }
                ey2 ey2VarP = eo7.k().p();
                rn7 rn7Var = ey2VarP.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Exception exc = ey2VarP.d;
                linkedHashMap.put("isEmergencyLaunch", Boolean.valueOf(exc != null));
                linkedHashMap.put("emergencyLaunchReason", exc != null ? qs5.A(exc) : null);
                rn7 rn7Var2 = ey2VarP.c;
                if (rn7Var2 != null) {
                    z = rn7Var != null ? rn7Var.a.equals(rn7Var2.a) : false;
                }
                linkedHashMap.put("isEmbeddedLaunch", Boolean.valueOf(z));
                linkedHashMap.put("isEnabled", Boolean.valueOf(ey2VarP.e));
                yn1 yn1Var = ey2VarP.b;
                linkedHashMap.put("launchDuration", yn1Var != null ? Long.valueOf(yn1.i(yn1Var.x, bo1.A)) : null);
                linkedHashMap.put("isUsingEmbeddedAssets", Boolean.valueOf(ey2VarP.f));
                String str = ey2VarP.g;
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("runtimeVersion", str);
                linkedHashMap.put("checkAutomatically", ey2VarP.h.a());
                String str2 = (String) ey2VarP.i.get("expo-channel-name");
                linkedHashMap.put("channel", str2 != null ? str2 : "");
                linkedHashMap.put("shouldDeferToNativeForAPIMethodAvailabilityInDevelopment", Boolean.FALSE);
                linkedHashMap.put("initialContext", ey2VarP.k.b());
                if (rn7Var != null) {
                    linkedHashMap.put("updateId", rn7Var.a.toString());
                    linkedHashMap.put("commitTime", Long.valueOf(rn7Var.b.getTime()));
                    linkedHashMap.put("manifestString", rn7Var.e.toString());
                }
                Map map = ey2VarP.j;
                if (map != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (ql qlVar : map.keySet()) {
                        String str3 = qlVar.a;
                        if (str3 != null) {
                            Object obj = map.get(qlVar);
                            obj.getClass();
                            linkedHashMap2.put(str3, obj);
                        }
                    }
                    linkedHashMap.put("localAssets", linkedHashMap2);
                }
                return linkedHashMap;
            default:
                WeakReference weakReference = new WeakReference(this.y);
                fy2 fy2Var = eo7.b;
                if (fy2Var != null && (p07VarE = fy2Var.e()) != null) {
                    p07VarE.y = weakReference;
                }
                fy2 fy2Var2 = eo7.b;
                if (fy2Var2 != null) {
                    fy2Var2.i();
                }
                return Unit.INSTANCE;
        }
    }
}
