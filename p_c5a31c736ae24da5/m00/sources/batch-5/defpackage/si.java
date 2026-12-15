package defpackage;

import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.appmetrics.MetricAttributes;
import expo.modules.appmetrics.NetworkTracesConfigParam;
import expo.modules.appmetrics.jserrors.ErrorReport;
import expo.modules.appmetrics.logevents.LogEventOptions;
import expo.modules.appmetrics.logevents.Severity;
import expo.modules.appmetrics.networkrequests.NetworkRequestFilter;
import expo.modules.appmetrics.networkrequests.NetworkRequestObserver;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class si implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ wi y;

    public /* synthetic */ si(wi wiVar, int i) {
        this.x = i;
        this.y = wiVar;
    }

    /* JADX WARN: Code duplicated, block: B:235:0x04d2 */
    /* JADX WARN: Code duplicated, block: B:284:0x0569 */
    /* JADX WARN: Code duplicated, block: B:318:0x05e9 */
    /* JADX WARN: Code duplicated, block: B:320:0x05f8 */
    /* JADX WARN: Code duplicated, block: B:323:0x0612 */
    /* JADX WARN: Code duplicated, block: B:325:0x0615 */
    /* JADX WARN: Code duplicated, block: B:326:0x0617 */
    /* JADX WARN: Code duplicated, block: B:328:0x061a */
    /* JADX WARN: Code duplicated, block: B:329:0x061c */
    /* JADX WARN: Code duplicated, block: B:330:0x061f */
    /* JADX WARN: Code duplicated, block: B:331:0x0623 */
    /* JADX WARN: Code duplicated, block: B:332:0x0626 */
    /* JADX WARN: Code duplicated, block: B:333:0x0629 */
    /* JADX WARN: Code duplicated, block: B:334:0x062c */
    /* JADX WARN: Code duplicated, block: B:337:0x0635 */
    /* JADX WARN: Code duplicated, block: B:340:0x063e */
    /* JADX WARN: Code duplicated, block: B:347:0x0685 */
    /* JADX WARN: Code duplicated, block: B:349:0x0694 */
    /* JADX WARN: Code duplicated, block: B:352:0x069d */
    /* JADX WARN: Code duplicated, block: B:355:0x06ae */
    /* JADX WARN: Code duplicated, block: B:358:0x06bf */
    /* JADX WARN: Code duplicated, block: B:361:0x06d0 */
    /* JADX WARN: Code duplicated, block: B:364:0x06e7 */
    /* JADX WARN: Code duplicated, block: B:365:0x06e9 */
    /* JADX WARN: Code duplicated, block: B:368:0x06ee */
    /* JADX WARN: Code duplicated, block: B:50:0x0164 */
    public final Object invoke(Object obj) throws JSONException {
        dj djVar;
        long j;
        double d;
        mn4 mn4Var;
        aa7 aa7Var;
        Double dValueOf;
        int i;
        boolean z;
        tn4 tn4Var;
        Boolean boolValueOf;
        nn4 nn4Var;
        int iOrdinal;
        String str;
        Boolean bool;
        Boolean bool2;
        ej ejVar;
        LinkedHashMap linkedHashMap;
        Long l;
        int i2;
        ln4 ln4Var;
        Double d2;
        String str2;
        Integer num;
        Double d3;
        Long l2;
        String str3;
        int intExtra;
        ArrayList<an4> arrayList;
        ln4 ln4Var2;
        Double dValueOf2;
        Date date;
        jv2 jv2VarB;
        Double dValueOf3;
        String str4;
        String strD;
        Severity severity;
        switch (this.x) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                ErrorReport errorReport = (ErrorReport) objArr[0];
                boolean zIsFatal = errorReport.isFatal();
                wi wiVar = this.y;
                if (!zIsFatal) {
                    return qj8.q(wiVar.getAppContext().g, null, null, new ii(wiVar, errorReport, null, 0), 3);
                }
                ReactApplicationContext reactApplicationContextB = wiVar.b();
                b25 pendingError = errorReport.toPendingError(wiVar.c().D);
                pendingError.getClass();
                try {
                    File file = new File(reactApplicationContextB.getNoBackupFilesDir(), "ExpoAppMetrics/pending-errors");
                    file.mkdirs();
                    String str5 = pendingError.f + "-" + UUID.randomUUID() + ".json";
                    File file2 = new File(file, str5);
                    File file3 = new File(file, str5.concat(".tmp"));
                    rc3 rc3Var = sc3.d;
                    rc3Var.getClass();
                    k82.P(file3, rc3Var.d(b25.Companion.serializer(), pendingError));
                    file3.renameTo(file2);
                    break;
                } catch (Throwable unused) {
                }
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                MetricAttributes metricAttributes = (MetricAttributes) objArr2[0];
                dj djVar2 = dj.a;
                ReactApplicationContext reactApplicationContextB2 = this.y.b();
                String routeName = metricAttributes != null ? metricAttributes.getRouteName() : null;
                Map params = metricAttributes != null ? metricAttributes.getParams() : null;
                if (dj.i == iz6.x && !dj.g) {
                    dj.g = true;
                    yh2 yh2VarA = dj.k.a();
                    Long l3 = dj.f;
                    if (l3 != null) {
                        j = 0;
                        long jLongValue = l3.longValue();
                        in4 in4Var = in4.f;
                        d = 1000.0d;
                        Date date2 = new Date(jLongValue);
                        Date date3 = new Date();
                        in4Var.getClass();
                        synchronized (in4Var.a) {
                            dk dkVar = in4Var.b;
                            arrayList = new ArrayList();
                            for (Object obj2 : dkVar) {
                                Date date4 = ((an4) obj2).h.a;
                                if (!date4.before(date2) && !date4.after(date3)) {
                                    arrayList.add(obj2);
                                }
                            }
                        }
                        if (arrayList.isEmpty()) {
                            mn4Var = mn4.h;
                            djVar = djVar2;
                        } else {
                            an4 an4Var = null;
                            int i3 = 0;
                            long jLongValue2 = 0;
                            long jLongValue3 = 0;
                            double d4 = 0.0d;
                            for (an4 an4Var2 : arrayList) {
                                an4Var2.getClass();
                                Integer num2 = an4Var2.d;
                                if (an4Var2.j != null || num2 == null || num2.intValue() >= 400) {
                                    i3++;
                                }
                                Long l4 = an4Var2.g;
                                jLongValue2 += l4 != null ? l4.longValue() : 0L;
                                Long l5 = an4Var2.f;
                                jLongValue3 += l5 != null ? l5.longValue() : 0L;
                                double d5 = an4Var2.h.m;
                                d4 += d5;
                                if (num2 != null && (an4Var == null || d5 > an4Var.h.m)) {
                                    an4Var = an4Var2;
                                }
                            }
                            int size = arrayList.size();
                            if (an4Var != null) {
                                String str6 = an4Var.b;
                                try {
                                    iv2 iv2Var = new iv2(0);
                                    iv2Var.g(null, str6);
                                    jv2VarB = iv2Var.b();
                                } catch (IllegalArgumentException unused2) {
                                    jv2VarB = null;
                                }
                                String str7 = jv2VarB != null ? jv2VarB.d : null;
                                zm4 zm4Var = an4Var.h;
                                double d6 = zm4Var.m;
                                Integer num3 = an4Var.d;
                                Date date5 = zm4Var.a;
                                Date date6 = zm4Var.j;
                                if (date6 == null) {
                                    djVar = djVar2;
                                    dValueOf3 = null;
                                } else {
                                    djVar = djVar2;
                                    double time = (date6.getTime() - date5.getTime()) / 1000.0d;
                                    if (time > 0.0d) {
                                        dValueOf3 = Double.valueOf(time);
                                    } else {
                                        dValueOf3 = null;
                                    }
                                }
                                ln4Var2 = new ln4(str7, d6, num3, dValueOf3, an4Var.g);
                            } else {
                                djVar = djVar2;
                                ln4Var2 = null;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : arrayList) {
                                an4 an4Var3 = (an4) obj3;
                                zm4 zm4Var2 = an4Var3.h;
                                Date date7 = zm4Var2.j;
                                Date date8 = zm4Var2.l;
                                if (an4Var3.d != null) {
                                    Long l6 = an4Var3.g;
                                    if ((l6 != null ? l6.longValue() : 0L) > 0 && date7 != null && date8 != null && date8.getTime() > date7.getTime()) {
                                        arrayList2.add(obj3);
                                    }
                                }
                            }
                            Iterator it = arrayList2.iterator();
                            long jLongValue4 = 0;
                            while (it.hasNext()) {
                                Long l7 = ((an4) it.next()).g;
                                jLongValue4 += l7 != null ? l7.longValue() : 0L;
                            }
                            if (jLongValue4 <= 0) {
                                dValueOf2 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    zm4 zm4Var3 = ((an4) it2.next()).h;
                                    Date date9 = zm4Var3.j;
                                    Pair pair = (date9 == null || (date = zm4Var3.l) == null || date.getTime() <= date9.getTime()) ? null : new Pair(Long.valueOf(date9.getTime()), Long.valueOf(date.getTime()));
                                    if (pair != null) {
                                        arrayList3.add(pair);
                                    }
                                }
                                Long lValueOf = null;
                                Long lValueOf2 = null;
                                long jLongValue5 = 0;
                                for (Pair pair2 : gl0.W0(arrayList3, new y94(12))) {
                                    long jLongValue6 = ((Number) pair2.x).longValue();
                                    long jLongValue7 = ((Number) pair2.y).longValue();
                                    if (lValueOf == null || lValueOf2 == null) {
                                        lValueOf = Long.valueOf(jLongValue6);
                                        lValueOf2 = Long.valueOf(jLongValue7);
                                    } else if (jLongValue6 <= lValueOf2.longValue()) {
                                        lValueOf2 = Long.valueOf(Math.max(lValueOf2.longValue(), jLongValue7));
                                        lValueOf = lValueOf;
                                    } else {
                                        jLongValue5 = (lValueOf2.longValue() - lValueOf.longValue()) + jLongValue5;
                                        lValueOf = Long.valueOf(jLongValue6);
                                        lValueOf2 = Long.valueOf(jLongValue7);
                                    }
                                }
                                Long l8 = lValueOf;
                                if (l8 != null) {
                                    long jLongValue8 = l8.longValue();
                                    if (lValueOf2 != null) {
                                        jLongValue5 = (lValueOf2.longValue() - jLongValue8) + jLongValue5;
                                    }
                                }
                                double d7 = jLongValue5 / 1000.0d;
                                dValueOf2 = d7 <= 0.0d ? null : Double.valueOf(jLongValue4 / d7);
                            }
                            mn4Var = new mn4(size, i3, jLongValue2, jLongValue3, d4, ln4Var2, dValueOf2);
                        }
                        break;
                    } else {
                        djVar = djVar2;
                        j = 0;
                        d = 1000.0d;
                        mn4Var = null;
                    }
                    Object systemService = reactApplicationContextB2.getSystemService("power");
                    PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                    Boolean boolValueOf2 = powerManager != null ? Boolean.valueOf(powerManager.isPowerSaveMode()) : null;
                    if (powerManager != null && Build.VERSION.SDK_INT >= 29) {
                        switch (e20.d(powerManager)) {
                            case 0:
                                aa7Var = aa7.x;
                                break;
                            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                            case 2:
                                aa7Var = aa7.y;
                                break;
                            case 3:
                                aa7Var = aa7.z;
                                break;
                            case 4:
                            case 5:
                            case 6:
                                aa7Var = aa7.A;
                                break;
                            default:
                                aa7Var = aa7.B;
                                break;
                        }
                    } else {
                        aa7Var = null;
                    }
                    Intent intentRegisterReceiver = reactApplicationContextB2.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                    if (intentRegisterReceiver != null) {
                        int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
                        int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                        if (intExtra2 < 0 || intExtra3 <= 0) {
                            dValueOf = null;
                        } else {
                            dValueOf = Double.valueOf(((double) intExtra2) / ((double) intExtra3));
                        }
                    } else {
                        dValueOf = null;
                    }
                    Boolean boolValueOf3 = (intentRegisterReceiver == null || (intExtra = intentRegisterReceiver.getIntExtra("status", -1)) == -1) ? null : Boolean.valueOf(intExtra == 2 || intExtra == 5);
                    Object systemService2 = reactApplicationContextB2.getSystemService("connectivity");
                    ConnectivityManager connectivityManager = systemService2 instanceof ConnectivityManager ? (ConnectivityManager) systemService2 : null;
                    if (connectivityManager == null) {
                        nn4Var = new nn4(false, tn4.B, null, null);
                    } else {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
                        if (networkCapabilities != null) {
                            i = 1;
                            if (networkCapabilities.hasCapability(12)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            i = 1;
                            z = false;
                        }
                        if (networkCapabilities == null) {
                            tn4Var = tn4.B;
                        } else if (networkCapabilities.hasTransport(i)) {
                            tn4Var = tn4.x;
                        } else if (networkCapabilities.hasTransport(0)) {
                            tn4Var = tn4.y;
                        } else {
                            tn4Var = networkCapabilities.hasTransport(3) ? tn4.z : tn4.A;
                        }
                        if (networkCapabilities == null) {
                            boolValueOf = null;
                        } else {
                            if (!networkCapabilities.hasCapability(12)) {
                                networkCapabilities = null;
                            }
                            if (networkCapabilities != null) {
                                boolValueOf = Boolean.valueOf(!networkCapabilities.hasCapability(11));
                            } else {
                                boolValueOf = null;
                            }
                        }
                        nn4Var = new nn4(z, tn4Var, boolValueOf, Boolean.valueOf(connectivityManager.getRestrictBackgroundStatus() == 3));
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (params != null) {
                        linkedHashMap2.putAll(params);
                    }
                    if (yh2VarA != null && yh2VarA.c > j) {
                        linkedHashMap2.put("expo.frameRate.slowFrames", Long.valueOf(yh2VarA.f));
                        linkedHashMap2.put("expo.frameRate.frozenFrames", Long.valueOf(yh2VarA.e));
                        linkedHashMap2.put("expo.frameRate.totalDelay", Double.valueOf(yh2VarA.g / d));
                    }
                    if (boolValueOf2 != null) {
                        linkedHashMap2.put("expo.device.lowPowerMode", boolValueOf2);
                    }
                    if (aa7Var == null) {
                        if (dValueOf != null) {
                            linkedHashMap2.put("expo.device.batteryLevel", Double.valueOf(dValueOf.doubleValue()));
                        }
                        if (boolValueOf3 != null) {
                            linkedHashMap2.put("expo.device.batteryCharging", boolValueOf3);
                        }
                        linkedHashMap2.put("expo.network.connected", Boolean.valueOf(nn4Var.a));
                        iOrdinal = nn4Var.b.ordinal();
                        if (iOrdinal != 0) {
                            str = "wifi";
                        } else if (iOrdinal != 1) {
                            str = "cellular";
                        } else if (iOrdinal != 2) {
                            str = "ethernet";
                        } else if (iOrdinal != 3) {
                            str = "other";
                        } else if (iOrdinal == 4) {
                            str = "none";
                        } else {
                            c82.b();
                        }
                        linkedHashMap2.put("expo.network.type", str);
                        bool = nn4Var.c;
                        if (bool != null) {
                            linkedHashMap2.put("expo.network.isExpensive", bool);
                        }
                        bool2 = nn4Var.d;
                        if (bool2 != null) {
                            linkedHashMap2.put("expo.network.dataSaverEnabled", bool2);
                        }
                        if (mn4Var != null && (i2 = mn4Var.a) != 0) {
                            linkedHashMap2.put("expo.network.requests.count", Integer.valueOf(i2));
                            linkedHashMap2.put("expo.network.requests.failed", Integer.valueOf(mn4Var.b));
                            linkedHashMap2.put("expo.network.requests.bytesReceived", Long.valueOf(mn4Var.c));
                            linkedHashMap2.put("expo.network.requests.bytesSent", Long.valueOf(mn4Var.d));
                            linkedHashMap2.put("expo.network.requests.totalDuration", Double.valueOf(mn4Var.e));
                            ln4Var = mn4Var.f;
                            if (ln4Var != null) {
                                linkedHashMap2.put("expo.network.requests.slowest.duration", Double.valueOf(ln4Var.b));
                                str2 = ln4Var.a;
                                if (str2 != null) {
                                    linkedHashMap2.put("expo.network.requests.slowest.host", str2);
                                }
                                num = ln4Var.c;
                                if (num != null) {
                                    linkedHashMap2.put("expo.network.requests.slowest.statusCode", Integer.valueOf(num.intValue()));
                                }
                                d3 = ln4Var.d;
                                if (d3 != null) {
                                    linkedHashMap2.put("expo.network.requests.slowest.timeToFirstByte", Double.valueOf(d3.doubleValue()));
                                }
                                l2 = ln4Var.e;
                                if (l2 != null) {
                                    linkedHashMap2.put("expo.network.requests.slowest.bytesReceived", Long.valueOf(l2.longValue()));
                                }
                            }
                            d2 = mn4Var.g;
                            if (d2 != null) {
                                linkedHashMap2.put("expo.network.requests.throughputBytesPerSecond", Double.valueOf(d2.doubleValue()));
                            }
                        }
                        ejVar = ej.C;
                        if (linkedHashMap2.isEmpty()) {
                            linkedHashMap = null;
                        } else {
                            linkedHashMap = linkedHashMap2;
                        }
                        l = dj.f;
                        if (l != null) {
                            long jLongValue9 = l.longValue();
                            db7 db7Var = eb7.a;
                            djVar.a(ejVar, SystemClock.uptimeMillis() - jLongValue9, routeName, linkedHashMap);
                        }
                        dj.i = iz6.y;
                    } else {
                        int iOrdinal2 = aa7Var.ordinal();
                        if (iOrdinal2 == 0) {
                            str3 = "nominal";
                        } else if (iOrdinal2 == 1) {
                            str3 = "fair";
                        } else if (iOrdinal2 == 2) {
                            str3 = "serious";
                        } else if (iOrdinal2 == 3) {
                            str3 = "critical";
                        } else if (iOrdinal2 == 4) {
                            str3 = "unknown";
                        } else {
                            c82.b();
                        }
                        linkedHashMap2.put("expo.device.thermalState", str3);
                        if (dValueOf != null) {
                            linkedHashMap2.put("expo.device.batteryLevel", Double.valueOf(dValueOf.doubleValue()));
                        }
                        if (boolValueOf3 != null) {
                            linkedHashMap2.put("expo.device.batteryCharging", boolValueOf3);
                        }
                        linkedHashMap2.put("expo.network.connected", Boolean.valueOf(nn4Var.a));
                        iOrdinal = nn4Var.b.ordinal();
                        if (iOrdinal != 0) {
                            str = "wifi";
                        } else if (iOrdinal != 1) {
                            str = "cellular";
                        } else if (iOrdinal != 2) {
                            str = "ethernet";
                        } else if (iOrdinal != 3) {
                            str = "other";
                        } else if (iOrdinal == 4) {
                            str = "none";
                        } else {
                            c82.b();
                        }
                        linkedHashMap2.put("expo.network.type", str);
                        bool = nn4Var.c;
                        if (bool != null) {
                            linkedHashMap2.put("expo.network.isExpensive", bool);
                        }
                        bool2 = nn4Var.d;
                        if (bool2 != null) {
                            linkedHashMap2.put("expo.network.dataSaverEnabled", bool2);
                        }
                        if (mn4Var != null) {
                            linkedHashMap2.put("expo.network.requests.count", Integer.valueOf(i2));
                            linkedHashMap2.put("expo.network.requests.failed", Integer.valueOf(mn4Var.b));
                            linkedHashMap2.put("expo.network.requests.bytesReceived", Long.valueOf(mn4Var.c));
                            linkedHashMap2.put("expo.network.requests.bytesSent", Long.valueOf(mn4Var.d));
                            linkedHashMap2.put("expo.network.requests.totalDuration", Double.valueOf(mn4Var.e));
                            ln4Var = mn4Var.f;
                            if (ln4Var != null) {
                                linkedHashMap2.put("expo.network.requests.slowest.duration", Double.valueOf(ln4Var.b));
                                str2 = ln4Var.a;
                                if (str2 != null) {
                                    linkedHashMap2.put("expo.network.requests.slowest.host", str2);
                                }
                                num = ln4Var.c;
                                if (num != null) {
                                    linkedHashMap2.put("expo.network.requests.slowest.statusCode", Integer.valueOf(num.intValue()));
                                }
                                d3 = ln4Var.d;
                                if (d3 != null) {
                                    linkedHashMap2.put("expo.network.requests.slowest.timeToFirstByte", Double.valueOf(d3.doubleValue()));
                                }
                                l2 = ln4Var.e;
                                if (l2 != null) {
                                    linkedHashMap2.put("expo.network.requests.slowest.bytesReceived", Long.valueOf(l2.longValue()));
                                }
                            }
                            d2 = mn4Var.g;
                            if (d2 != null) {
                                linkedHashMap2.put("expo.network.requests.throughputBytesPerSecond", Double.valueOf(d2.doubleValue()));
                            }
                        }
                        ejVar = ej.C;
                        if (linkedHashMap2.isEmpty()) {
                            linkedHashMap = null;
                        } else {
                            linkedHashMap = linkedHashMap2;
                        }
                        l = dj.f;
                        if (l != null) {
                            long jLongValue10 = l.longValue();
                            db7 db7Var2 = eb7.a;
                            djVar.a(ejVar, SystemClock.uptimeMillis() - jLongValue10, routeName, linkedHashMap);
                        }
                        dj.i = iz6.y;
                    }
                    return null;
                }
                return qj8.q(this.y.getAppContext().g, null, null, new ji(0, this.y, null), 3);
            case 2:
                wi wiVar2 = this.y;
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj4 = objArr3[0];
                LogEventOptions logEventOptions = (LogEventOptions) objArr3[1];
                String str8 = (String) obj4;
                str8.getClass();
                String string = m17.O0(str8).toString();
                if (string.length() == 0) {
                    Log.w("ExpoAppMetrics", "[AppMetrics] logEvent dropped: event name must not be empty.");
                    str4 = null;
                } else if (u17.h0(string, "expo.", false)) {
                    Log.w("ExpoAppMetrics", "[AppMetrics] logEvent dropped: event name `" + string + "` uses the reserved `expo.` prefix.");
                    str4 = null;
                } else if (string.length() > 256) {
                    Log.w("ExpoAppMetrics", "[AppMetrics] logEvent dropped: event name is " + string.length() + " characters long, exceeding the 256-character limit.");
                    str4 = null;
                } else {
                    str4 = string;
                }
                if (str4 != null) {
                    String body = logEventOptions != null ? logEventOptions.getBody() : null;
                    String strD2 = body == null ? null : qj8.D(body, 4096, "[AppMetrics] logEvent truncated body from " + body.length() + " characters to the 4096-character limit.");
                    vc6 vc6VarA = in.a(logEventOptions != null ? logEventOptions.getAttributes() : null);
                    Map mapX = vc6VarA.a;
                    String displayName = logEventOptions != null ? logEventOptions.getDisplayName() : null;
                    if (displayName == null) {
                        strD = null;
                    } else {
                        String string2 = m17.O0(displayName).toString();
                        if (string2.length() == 0) {
                            strD = null;
                        } else {
                            strD = qj8.D(string2, 128, "[AppMetrics] logEvent truncated displayName from " + string2.length() + " characters to the 128-character limit.");
                        }
                    }
                    if (strD != null) {
                        if (mapX == null) {
                            mapX = er1.x;
                        }
                        mapX = x14.X(mapX, new Pair("expo.log.display_name", strD));
                    }
                    Map map = mapX;
                    if (logEventOptions == null || (severity = logEventOptions.getSeverity()) == null) {
                        severity = Severity.INFO;
                    }
                    qj8.q(wiVar2.getAppContext().g, null, null, new ki(wiVar2, str4, strD2, severity, map, vc6VarA, null), 3);
                }
                return Unit.INSTANCE;
            case 3:
                Object[] objArr4 = (Object[]) obj;
                wi wiVar3 = this.y;
                objArr4.getClass();
                NetworkTracesConfigParam networkTracesConfigParam = (NetworkTracesConfigParam) objArr4[0];
                boolean enabled = networkTracesConfigParam.getEnabled();
                NetworkRequestFilter filter = networkTracesConfigParam.getFilter();
                List hosts = filter != null ? filter.getHosts() : null;
                NetworkRequestFilter filter2 = networkTracesConfigParam.getFilter();
                List methods = filter2 != null ? filter2.getMethods() : null;
                sn4 sn4Var = new sn4(enabled, hosts, methods);
                SharedPreferences sharedPreferences = wiVar3.b().getSharedPreferences("dev.expo.app-metrics", 0);
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enabled", enabled);
                if (hosts != null) {
                    jSONObject.put("hosts", new JSONArray((Collection) hosts));
                }
                if (methods != null) {
                    jSONObject.put("methods", new JSONArray((Collection) methods));
                }
                String string3 = jSONObject.toString();
                string3.getClass();
                editorEdit.putString("networkTracesConfiguration", string3);
                editorEdit.apply();
                return qj8.q(wiVar3.getAppContext().g, null, null, new li(wiVar3, sn4Var, null, 0), 3);
            case 4:
                ((Object[]) obj).getClass();
                return this.y.c();
            default:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                return new NetworkRequestObserver(this.y.getAppContext(), (NetworkRequestFilter) objArr5[0]);
        }
    }
}
