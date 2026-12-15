package defpackage;

import expo.modules.sqlite.SQLiteModule;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.io.File;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class tw0 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ String y;

    public /* synthetic */ tw0(ax5 ax5Var, String str) {
        this.x = 13;
        this.y = str;
    }

    public final Object invoke(Object obj) throws Exception {
        ww0 ww0Var;
        String strD0;
        ik6 ik6Var;
        int i = this.x;
        String str = this.y;
        switch (i) {
            case 0:
                w76 w76Var = (w76) obj;
                w76Var.getClass();
                j86 j86VarB0 = w76Var.B0("SELECT * FROM crash_reports WHERE sessionId = ?");
                try {
                    j86VarB0.N(1, str);
                    int iN = qs5.n(j86VarB0, "id");
                    int iN2 = qs5.n(j86VarB0, "sessionId");
                    int iN3 = qs5.n(j86VarB0, "payload");
                    int iN4 = qs5.n(j86VarB0, "createdAt");
                    if (j86VarB0.v0()) {
                        ww0Var = new ww0(j86VarB0.d0(iN), j86VarB0.isNull(iN2) ? null : j86VarB0.d0(iN2), j86VarB0.d0(iN3), j86VarB0.d0(iN4));
                    } else {
                        ww0Var = null;
                    }
                    return ww0Var;
                } finally {
                    j86VarB0.close();
                }
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                w76 w76Var2 = (w76) obj;
                w76Var2.getClass();
                j86 j86VarB1 = w76Var2.B0("DELETE FROM crash_reports WHERE createdAt < ? AND sessionId IS NULL");
                try {
                    j86VarB1.N(1, str);
                    j86VarB1.v0();
                    return Unit.INSTANCE;
                } finally {
                    j86VarB1.close();
                }
            case 2:
                File file = (File) obj;
                return new Pair(file, new File(file, str).getCanonicalFile());
            case 3:
                w76 w76Var3 = (w76) obj;
                w76Var3.getClass();
                j86 j86VarB2 = w76Var3.B0("SELECT * FROM logs WHERE sessionId = ? ORDER BY timestamp ASC");
                try {
                    j86VarB2.N(1, str);
                    int iN5 = qs5.n(j86VarB2, "id");
                    int iN6 = qs5.n(j86VarB2, "sessionId");
                    int iN7 = qs5.n(j86VarB2, "timestamp");
                    int iN8 = qs5.n(j86VarB2, "name");
                    int iN9 = qs5.n(j86VarB2, "body");
                    int iN10 = qs5.n(j86VarB2, "severity");
                    int iN11 = qs5.n(j86VarB2, "attributes");
                    int iN12 = qs5.n(j86VarB2, "droppedAttributesCount");
                    ArrayList arrayList = new ArrayList();
                    while (j86VarB2.v0()) {
                        arrayList.add(new ex3(j86VarB2.getLong(iN5), j86VarB2.d0(iN6), j86VarB2.d0(iN7), j86VarB2.d0(iN8), j86VarB2.isNull(iN9) ? null : j86VarB2.d0(iN9), j86VarB2.d0(iN10), j86VarB2.isNull(iN11) ? null : j86VarB2.d0(iN11), (int) j86VarB2.getLong(iN12)));
                        break;
                    }
                    return arrayList;
                } finally {
                    j86VarB2.close();
                }
            case 4:
                w76 w76Var4 = (w76) obj;
                w76Var4.getClass();
                j86 j86VarB3 = w76Var4.B0("DELETE FROM logs WHERE timestamp < ?");
                try {
                    j86VarB3.N(1, str);
                    j86VarB3.v0();
                    return Unit.INSTANCE;
                } finally {
                    j86VarB3.close();
                }
            case 5:
                w76 w76Var5 = (w76) obj;
                w76Var5.getClass();
                j86 j86VarB4 = w76Var5.B0("SELECT * FROM metrics WHERE sessionId = ? ORDER BY timestamp ASC");
                try {
                    j86VarB4.N(1, str);
                    int iN13 = qs5.n(j86VarB4, "id");
                    int iN14 = qs5.n(j86VarB4, "sessionId");
                    int iN15 = qs5.n(j86VarB4, "timestamp");
                    int iN16 = qs5.n(j86VarB4, "category");
                    int iN17 = qs5.n(j86VarB4, "name");
                    int iN18 = qs5.n(j86VarB4, "value");
                    int iN19 = qs5.n(j86VarB4, "routeName");
                    int iN20 = qs5.n(j86VarB4, "updateId");
                    int iN21 = qs5.n(j86VarB4, "params");
                    ArrayList arrayList2 = new ArrayList();
                    while (j86VarB4.v0()) {
                        arrayList2.add(new zd4(j86VarB4.getLong(iN13), j86VarB4.d0(iN14), j86VarB4.d0(iN15), j86VarB4.d0(iN16), j86VarB4.d0(iN17), j86VarB4.getDouble(iN18), j86VarB4.isNull(iN19) ? null : j86VarB4.d0(iN19), j86VarB4.isNull(iN20) ? null : j86VarB4.d0(iN20), j86VarB4.isNull(iN21) ? null : j86VarB4.d0(iN21)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    j86VarB4.close();
                }
            case 6:
                i41 i41Var = (i41) obj;
                TypeDescriptor.Parametrized parametrized = SQLiteModule.e;
                i41Var.getClass();
                return Boolean.valueOf(i41Var.a.equals(str));
            case 7:
                w76 w76Var6 = (w76) obj;
                w76Var6.getClass();
                j86 j86VarB5 = w76Var6.B0("SELECT id FROM sessions WHERE ? IS NULL OR id != ? ORDER BY startTimestamp DESC LIMIT 1");
                try {
                    if (str == null) {
                        j86VarB5.k(1);
                    } else {
                        j86VarB5.N(1, str);
                    }
                    if (str == null) {
                        j86VarB5.k(2);
                    } else {
                        j86VarB5.N(2, str);
                    }
                    if (j86VarB5.v0() && !j86VarB5.isNull(0)) {
                        strD0 = j86VarB5.d0(0);
                        break;
                    } else {
                        strD0 = null;
                    }
                    j86VarB5.close();
                    return strD0;
                } catch (Throwable th) {
                    j86VarB5.close();
                    throw th;
                }
            case 8:
                w76 w76Var7 = (w76) obj;
                w76Var7.getClass();
                j86 j86VarB6 = w76Var7.B0("UPDATE sessions SET isActive = 0, endTimestamp = ? WHERE startTimestamp < ? AND endTimestamp IS NULL");
                try {
                    j86VarB6.N(1, str);
                    j86VarB6.N(2, str);
                    j86VarB6.v0();
                    return Unit.INSTANCE;
                } finally {
                    j86VarB6.close();
                }
            case 9:
                w76 w76Var8 = (w76) obj;
                w76Var8.getClass();
                j86 j86VarB7 = w76Var8.B0("UPDATE sessions SET environment = ? WHERE isActive = 1");
                try {
                    j86VarB7.N(1, str);
                    j86VarB7.v0();
                    return Unit.INSTANCE;
                } finally {
                    j86VarB7.close();
                }
            case 10:
                w76 w76Var9 = (w76) obj;
                w76Var9.getClass();
                j86 j86VarB8 = w76Var9.B0("SELECT * FROM sessions WHERE id = ?");
                try {
                    j86VarB8.N(1, str);
                    int iN22 = qs5.n(j86VarB8, "id");
                    int iN23 = qs5.n(j86VarB8, "startTimestamp");
                    int iN24 = qs5.n(j86VarB8, "endTimestamp");
                    int iN25 = qs5.n(j86VarB8, "isActive");
                    int iN26 = qs5.n(j86VarB8, "environment");
                    int iN27 = qs5.n(j86VarB8, "appName");
                    int iN28 = qs5.n(j86VarB8, "appIdentifier");
                    int iN29 = qs5.n(j86VarB8, "appVersion");
                    int iN30 = qs5.n(j86VarB8, "appBuildNumber");
                    int iN31 = qs5.n(j86VarB8, "appUpdateId");
                    int iN32 = qs5.n(j86VarB8, "appUpdateRuntimeVersion");
                    int iN33 = qs5.n(j86VarB8, "appUpdateRequestHeaders");
                    int iN34 = qs5.n(j86VarB8, "appEasBuildId");
                    int iN35 = qs5.n(j86VarB8, "deviceOs");
                    int iN36 = qs5.n(j86VarB8, "deviceOsVersion");
                    int iN37 = qs5.n(j86VarB8, "deviceModel");
                    int iN38 = qs5.n(j86VarB8, "deviceName");
                    int iN39 = qs5.n(j86VarB8, "expoSdkVersion");
                    int iN40 = qs5.n(j86VarB8, "reactNativeVersion");
                    int iN41 = qs5.n(j86VarB8, "clientVersion");
                    int iN42 = qs5.n(j86VarB8, "languageTag");
                    if (j86VarB8.v0()) {
                        ik6Var = new ik6(j86VarB8.d0(iN22), j86VarB8.d0(iN23), j86VarB8.isNull(iN24) ? null : j86VarB8.d0(iN24), ((int) j86VarB8.getLong(iN25)) != 0, j86VarB8.isNull(iN26) ? null : j86VarB8.d0(iN26), j86VarB8.isNull(iN27) ? null : j86VarB8.d0(iN27), j86VarB8.isNull(iN28) ? null : j86VarB8.d0(iN28), j86VarB8.isNull(iN29) ? null : j86VarB8.d0(iN29), j86VarB8.isNull(iN30) ? null : j86VarB8.d0(iN30), j86VarB8.isNull(iN31) ? null : j86VarB8.d0(iN31), j86VarB8.isNull(iN32) ? null : j86VarB8.d0(iN32), j86VarB8.isNull(iN33) ? null : j86VarB8.d0(iN33), j86VarB8.isNull(iN34) ? null : j86VarB8.d0(iN34), j86VarB8.isNull(iN35) ? null : j86VarB8.d0(iN35), j86VarB8.isNull(iN36) ? null : j86VarB8.d0(iN36), j86VarB8.isNull(iN37) ? null : j86VarB8.d0(iN37), j86VarB8.isNull(iN38) ? null : j86VarB8.d0(iN38), j86VarB8.isNull(iN39) ? null : j86VarB8.d0(iN39), j86VarB8.isNull(iN40) ? null : j86VarB8.d0(iN40), j86VarB8.isNull(iN41) ? null : j86VarB8.d0(iN41), j86VarB8.isNull(iN42) ? null : j86VarB8.d0(iN42));
                    } else {
                        ik6Var = null;
                    }
                    return ik6Var;
                } finally {
                    j86VarB8.close();
                }
            case 11:
                w76 w76Var10 = (w76) obj;
                w76Var10.getClass();
                j86 j86VarB9 = w76Var10.B0("DELETE FROM sessions WHERE startTimestamp < ? AND isActive = 0");
                try {
                    j86VarB9.N(1, str);
                    j86VarB9.v0();
                    return Unit.INSTANCE;
                } finally {
                    j86VarB9.close();
                }
            case 12:
                String str2 = (String) obj;
                str2.getClass();
                if (m17.s0(str2)) {
                    return str2.length() < str.length() ? str : str2;
                }
                return str.concat(str2);
            default:
                Long l = (Long) obj;
                l.getClass();
                return ax5.e(this.y, ho7.y, ix3.z, l, null, null);
        }
    }

    public /* synthetic */ tw0(String str, int i) {
        this.x = i;
        this.y = str;
    }
}
