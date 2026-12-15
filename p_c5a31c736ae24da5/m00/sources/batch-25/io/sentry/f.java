package io.sentry;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f implements y1 {
    public final /* synthetic */ int a;

    public /* synthetic */ f(int i) {
        this.a = i;
    }

    public static g b(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        Date date = new Date();
        String strNextStringOrNull = null;
        String strNextStringOrNull2 = null;
        ConcurrentHashMap concurrentHashMap = null;
        String strNextStringOrNull3 = null;
        String strNextStringOrNull4 = null;
        r5 r5VarValueOf = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            switch (strS) {
                case "origin":
                    strNextStringOrNull4 = m3Var.nextStringOrNull();
                    break;
                case "data":
                    ConcurrentHashMap concurrentHashMapP = io.sentry.util.c.p((Map) m3Var.k0());
                    if (concurrentHashMapP != null && !concurrentHashMapP.isEmpty()) {
                        concurrentHashMap = concurrentHashMapP;
                        break;
                    } else {
                        break;
                    }
                    break;
                case "type":
                    strNextStringOrNull2 = m3Var.nextStringOrNull();
                    break;
                case "category":
                    strNextStringOrNull3 = m3Var.nextStringOrNull();
                    break;
                case "timestamp":
                    Date dateY = m3Var.Y(iLogger);
                    if (dateY == null) {
                        break;
                    } else {
                        date = dateY;
                        break;
                    }
                    break;
                case "level":
                    try {
                        r5VarValueOf = r5.valueOf(m3Var.nextString().toUpperCase(Locale.ROOT));
                        break;
                    } catch (Exception e) {
                        iLogger.k(r5.ERROR, e, "Error when deserializing SentryLevel", new Object[0]);
                        break;
                    }
                    break;
                case "message":
                    strNextStringOrNull = m3Var.nextStringOrNull();
                    break;
                default:
                    if (concurrentHashMap2 == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }
                    m3Var.A(iLogger, concurrentHashMap2, strS);
                    break;
            }
        }
        g gVar = new g(date);
        gVar.A = strNextStringOrNull;
        gVar.B = strNextStringOrNull2;
        if (concurrentHashMap != null) {
            gVar.C = concurrentHashMap;
        }
        gVar.D = strNextStringOrNull3;
        gVar.E = strNextStringOrNull4;
        gVar.F = r5VarValueOf;
        gVar.G = concurrentHashMap2;
        m3Var.j();
        return gVar;
    }

    public static s4 c(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        s4 s4Var = new s4();
        s4Var.z = false;
        ConcurrentHashMap concurrentHashMap = null;
        s4Var.A = null;
        s4Var.x = false;
        s4Var.y = null;
        s4Var.F = false;
        s4Var.B = null;
        s4Var.C = false;
        s4Var.D = false;
        s4Var.J = u3.MANUAL;
        s4Var.E = 0;
        s4Var.G = true;
        s4Var.H = false;
        s4Var.I = true;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            switch (strS) {
                case "is_enable_app_start_profiling":
                    Boolean boolNextBooleanOrNull = m3Var.nextBooleanOrNull();
                    if (boolNextBooleanOrNull != null) {
                        s4Var.G = boolNextBooleanOrNull.booleanValue();
                        break;
                    } else {
                        break;
                    }
                    break;
                case "trace_sampled":
                    Boolean boolNextBooleanOrNull2 = m3Var.nextBooleanOrNull();
                    if (boolNextBooleanOrNull2 != null) {
                        s4Var.z = boolNextBooleanOrNull2.booleanValue();
                        break;
                    } else {
                        break;
                    }
                    break;
                case "profiling_traces_dir_path":
                    String strNextStringOrNull = m3Var.nextStringOrNull();
                    if (strNextStringOrNull != null) {
                        s4Var.B = strNextStringOrNull;
                        break;
                    } else {
                        break;
                    }
                    break;
                case "is_continuous_profiling_enabled":
                    Boolean boolNextBooleanOrNull3 = m3Var.nextBooleanOrNull();
                    if (boolNextBooleanOrNull3 != null) {
                        s4Var.D = boolNextBooleanOrNull3.booleanValue();
                        break;
                    } else {
                        break;
                    }
                    break;
                case "is_profiling_enabled":
                    Boolean boolNextBooleanOrNull4 = m3Var.nextBooleanOrNull();
                    if (boolNextBooleanOrNull4 != null) {
                        s4Var.C = boolNextBooleanOrNull4.booleanValue();
                        break;
                    } else {
                        break;
                    }
                    break;
                case "is_start_profiler_on_app_start":
                    Boolean boolNextBooleanOrNull5 = m3Var.nextBooleanOrNull();
                    if (boolNextBooleanOrNull5 != null) {
                        s4Var.H = boolNextBooleanOrNull5.booleanValue();
                        break;
                    } else {
                        break;
                    }
                    break;
                case "profile_sampled":
                    Boolean boolNextBooleanOrNull6 = m3Var.nextBooleanOrNull();
                    if (boolNextBooleanOrNull6 != null) {
                        s4Var.x = boolNextBooleanOrNull6.booleanValue();
                        break;
                    } else {
                        break;
                    }
                    break;
                case "profile_lifecycle":
                    String strNextStringOrNull2 = m3Var.nextStringOrNull();
                    if (strNextStringOrNull2 != null) {
                        try {
                            s4Var.J = u3.valueOf(strNextStringOrNull2);
                        } catch (IllegalArgumentException unused) {
                            iLogger.t(r5.ERROR, "Error when deserializing ProfileLifecycle: ".concat(strNextStringOrNull2), new Object[0]);
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case "continuous_profile_sampled":
                    Boolean boolNextBooleanOrNull7 = m3Var.nextBooleanOrNull();
                    if (boolNextBooleanOrNull7 != null) {
                        s4Var.F = boolNextBooleanOrNull7.booleanValue();
                        break;
                    } else {
                        break;
                    }
                    break;
                case "profiling_traces_hz":
                    Integer numY = m3Var.y();
                    if (numY != null) {
                        s4Var.E = numY.intValue();
                        break;
                    } else {
                        break;
                    }
                    break;
                case "trace_sample_rate":
                    Double dNextDoubleOrNull = m3Var.nextDoubleOrNull();
                    if (dNextDoubleOrNull != null) {
                        s4Var.A = dNextDoubleOrNull;
                        break;
                    } else {
                        break;
                    }
                    break;
                case "enable_legacy_profiling":
                    Boolean boolNextBooleanOrNull8 = m3Var.nextBooleanOrNull();
                    if (boolNextBooleanOrNull8 != null) {
                        s4Var.I = boolNextBooleanOrNull8.booleanValue();
                        break;
                    } else {
                        break;
                    }
                    break;
                case "profile_sample_rate":
                    Double dNextDoubleOrNull2 = m3Var.nextDoubleOrNull();
                    if (dNextDoubleOrNull2 != null) {
                        s4Var.y = dNextDoubleOrNull2;
                        break;
                    } else {
                        break;
                    }
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    m3Var.A(iLogger, concurrentHashMap, strS);
                    break;
            }
        }
        s4Var.K = concurrentHashMap;
        m3Var.j();
        return s4Var;
    }

    public static f7 d(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        io.sentry.protocol.w wVar = null;
        h7 h7Var = null;
        String strNextString = null;
        ConcurrentHashMap concurrentHashMap = null;
        h7 h7Var2 = null;
        String strNextString2 = null;
        j7 j7Var = null;
        String strNextString3 = null;
        ConcurrentHashMap concurrentHashMapP = null;
        Map map = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            switch (strS) {
                case "span_id":
                    h7Var = new h7(m3Var.nextString());
                    break;
                case "parent_span_id":
                    h7Var2 = (h7) m3Var.h0(iLogger, new f(23));
                    break;
                case "description":
                    strNextString2 = m3Var.nextString();
                    break;
                case "origin":
                    strNextString3 = m3Var.nextString();
                    break;
                case "status":
                    j7Var = (j7) m3Var.h0(iLogger, new f(24));
                    break;
                case "op":
                    strNextString = m3Var.nextString();
                    break;
                case "data":
                    map = (Map) m3Var.k0();
                    break;
                case "tags":
                    concurrentHashMapP = io.sentry.util.c.p((Map) m3Var.k0());
                    break;
                case "trace_id":
                    wVar = new io.sentry.protocol.w(m3Var.nextString());
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    m3Var.A(iLogger, concurrentHashMap, strS);
                    break;
            }
        }
        if (wVar == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
            iLogger.m(r5.ERROR, "Missing required field \"trace_id\"", illegalStateException);
            throw illegalStateException;
        }
        if (h7Var == null) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"span_id\"");
            iLogger.m(r5.ERROR, "Missing required field \"span_id\"", illegalStateException2);
            throw illegalStateException2;
        }
        if (strNextString == null) {
            strNextString = "";
        }
        f7 f7Var = new f7(wVar, h7Var, strNextString, h7Var2);
        f7Var.C = strNextString2;
        f7Var.D = j7Var;
        f7Var.F = strNextString3;
        if (concurrentHashMapP != null) {
            f7Var.E = concurrentHashMapP;
        }
        if (map != null) {
            f7Var.G = map;
        }
        f7Var.H = concurrentHashMap;
        m3Var.j();
        return f7Var;
    }

    public static IllegalStateException e(String str, ILogger iLogger) {
        String strJ = dr0.j("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(strJ);
        iLogger.m(r5.ERROR, strJ, illegalStateException);
        return illegalStateException;
    }

    public static IllegalStateException f(String str, ILogger iLogger) {
        String strJ = dr0.j("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(strJ);
        iLogger.m(r5.ERROR, strJ, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v62 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r42v0, types: [io.sentry.m3] */
    public final Object a(m3 m3Var, ILogger iLogger) {
        ?? r11;
        ArrayList arrayList;
        int i = 17;
        int i2 = 11;
        int i3 = 10;
        int i4 = 2;
        switch (this.a) {
            case 0:
                return b(m3Var, iLogger);
            case 1:
                boolean z = true;
                char c = 3;
                m3Var.l();
                io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
                s3 s3Var = new s3(wVar, wVar, null, new HashMap(), Double.valueOf(0.0d), "android", r6.empty());
                ConcurrentHashMap concurrentHashMap = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS = m3Var.S();
                    strS.getClass();
                    switch (strS.hashCode()) {
                        case -1840434063:
                            r11 = strS.equals("debug_meta") ? 0 : -1;
                            break;
                        case -362243017:
                            r11 = strS.equals("measurements") ? z : -1;
                            break;
                        case -309425751:
                            r11 = strS.equals("profile") ? 2 : -1;
                            break;
                        case -85904877:
                            r11 = strS.equals("environment") ? c : -1;
                            break;
                        case 55126294:
                            r11 = strS.equals("timestamp") ? 4 : -1;
                            break;
                        case 178573617:
                            r11 = strS.equals("profiler_id") ? 5 : -1;
                            break;
                        case 351608024:
                            r11 = strS.equals("version") ? 6 : -1;
                            break;
                        case 831846208:
                            r11 = strS.equals("content_type") ? 7 : -1;
                            break;
                        case 1090594823:
                            r11 = strS.equals("release") ? 8 : -1;
                            break;
                        case 1102774726:
                            r11 = strS.equals("client_sdk") ? 9 : -1;
                            break;
                        case 1874684019:
                            r11 = strS.equals("platform") ? 10 : -1;
                            break;
                        case 1953158756:
                            r11 = strS.equals("sampled_profile") ? 11 : -1;
                            break;
                        case 2005113901:
                            r11 = strS.equals("chunk_id") ? 12 : -1;
                            break;
                        default:
                            r11 = -1;
                            break;
                    }
                    switch (r11) {
                        case 0:
                            io.sentry.protocol.f fVar = (io.sentry.protocol.f) m3Var.h0(iLogger, new io.sentry.clientreport.a(8));
                            if (fVar != null) {
                                s3Var.x = fVar;
                            }
                            break;
                        case 1:
                            HashMap mapM = m3Var.M(iLogger, new io.sentry.clientreport.a(i4));
                            if (mapM != null) {
                                s3Var.B.putAll(mapM);
                            }
                            break;
                        case 2:
                            io.sentry.protocol.profiling.a aVar = (io.sentry.protocol.profiling.a) m3Var.h0(iLogger, new io.sentry.protocol.d0(5));
                            if (aVar != null) {
                                s3Var.K = aVar;
                            }
                            break;
                        case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            String strNextStringOrNull = m3Var.nextStringOrNull();
                            if (strNextStringOrNull != null) {
                                s3Var.E = strNextStringOrNull;
                            }
                            break;
                        case 4:
                            Double dNextDoubleOrNull = m3Var.nextDoubleOrNull();
                            if (dNextDoubleOrNull != null) {
                                s3Var.G = dNextDoubleOrNull.doubleValue();
                            }
                            break;
                        case 5:
                            io.sentry.protocol.w wVar2 = (io.sentry.protocol.w) m3Var.h0(iLogger, new io.sentry.clientreport.a(23));
                            if (wVar2 != null) {
                                s3Var.y = wVar2;
                            }
                            break;
                        case 6:
                            String strNextStringOrNull2 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull2 != null) {
                                s3Var.F = strNextStringOrNull2;
                            }
                            break;
                        case 7:
                            String strNextStringOrNull3 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull3 != null) {
                                s3Var.H = strNextStringOrNull3;
                            }
                            break;
                        case 8:
                            String strNextStringOrNull4 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull4 != null) {
                                s3Var.D = strNextStringOrNull4;
                            }
                            break;
                        case 9:
                            io.sentry.protocol.u uVar = (io.sentry.protocol.u) m3Var.h0(iLogger, new io.sentry.clientreport.a(21));
                            if (uVar != null) {
                                s3Var.A = uVar;
                            }
                            break;
                        case 10:
                            String strNextStringOrNull5 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull5 != null) {
                                s3Var.C = strNextStringOrNull5;
                            }
                            break;
                        case 11:
                            String strNextStringOrNull6 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull6 != null) {
                                s3Var.J = strNextStringOrNull6;
                            }
                            break;
                        case 12:
                            io.sentry.protocol.w wVar3 = (io.sentry.protocol.w) m3Var.h0(iLogger, new io.sentry.clientreport.a(23));
                            if (wVar3 != null) {
                                s3Var.z = wVar3;
                            }
                            break;
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap, strS);
                            break;
                    }
                    c = 3;
                    z = true;
                }
                s3Var.L = concurrentHashMap;
                m3Var.j();
                return s3Var;
            case 2:
                m3Var.l();
                t3 t3Var = new t3(io.sentry.protocol.w.y);
                ConcurrentHashMap concurrentHashMap2 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS2 = m3Var.S();
                    strS2.getClass();
                    if (strS2.equals("profiler_id")) {
                        io.sentry.protocol.w wVar4 = (io.sentry.protocol.w) m3Var.h0(iLogger, new io.sentry.clientreport.a(23));
                        if (wVar4 != null) {
                            t3Var.x = wVar4;
                        }
                    } else {
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap2 = new ConcurrentHashMap();
                        }
                        m3Var.A(iLogger, concurrentHashMap2, strS2);
                    }
                }
                t3Var.y = concurrentHashMap2;
                m3Var.j();
                return t3Var;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                m3Var.l();
                File file = new File("dummy");
                Date date = new Date();
                ArrayList arrayList2 = new ArrayList();
                io.sentry.protocol.w wVar5 = io.sentry.protocol.w.y;
                v3 v3Var = new v3(file, date, arrayList2, "", wVar5.a(), new f7(wVar5, h7.y, "op", null).x.a(), "0", 0, "", new m0(1), null, null, null, null, null, null, null, null, "normal", new HashMap());
                ConcurrentHashMap concurrentHashMap3 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS3 = m3Var.S();
                    strS3.getClass();
                    switch (strS3) {
                        case "device_manufacturer":
                            String strNextStringOrNull7 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull7 == null) {
                                break;
                            } else {
                                v3Var.B = strNextStringOrNull7;
                                break;
                            }
                            break;
                        case "android_api_level":
                            Integer numY = m3Var.y();
                            if (numY == null) {
                                break;
                            } else {
                                v3Var.z = numY.intValue();
                                break;
                            }
                            break;
                        case "build_id":
                            String strNextStringOrNull8 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull8 == null) {
                                break;
                            } else {
                                v3Var.L = strNextStringOrNull8;
                                break;
                            }
                            break;
                        case "device_locale":
                            String strNextStringOrNull9 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull9 == null) {
                                break;
                            } else {
                                v3Var.A = strNextStringOrNull9;
                                break;
                            }
                            break;
                        case "profile_id":
                            String strNextStringOrNull10 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull10 == null) {
                                break;
                            } else {
                                v3Var.T = strNextStringOrNull10;
                                break;
                            }
                            break;
                        case "device_os_build_number":
                            String strNextStringOrNull11 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull11 == null) {
                                break;
                            } else {
                                v3Var.D = strNextStringOrNull11;
                                break;
                            }
                            break;
                        case "device_model":
                            String strNextStringOrNull12 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull12 == null) {
                                break;
                            } else {
                                v3Var.C = strNextStringOrNull12;
                                break;
                            }
                            break;
                        case "device_is_emulator":
                            Boolean boolNextBooleanOrNull = m3Var.nextBooleanOrNull();
                            if (boolNextBooleanOrNull == null) {
                                break;
                            } else {
                                v3Var.G = boolNextBooleanOrNull.booleanValue();
                                break;
                            }
                            break;
                        case "duration_ns":
                            String strNextStringOrNull13 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull13 == null) {
                                break;
                            } else {
                                v3Var.O = strNextStringOrNull13;
                                break;
                            }
                            break;
                        case "measurements":
                            HashMap mapM2 = m3Var.M(iLogger, new io.sentry.clientreport.a(i4));
                            if (mapM2 == null) {
                                break;
                            } else {
                                v3Var.X.putAll(mapM2);
                                break;
                            }
                            break;
                        case "device_physical_memory_bytes":
                            String strNextStringOrNull14 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull14 == null) {
                                break;
                            } else {
                                v3Var.J = strNextStringOrNull14;
                                break;
                            }
                            break;
                        case "device_cpu_frequencies":
                            List list = (List) m3Var.k0();
                            if (list == null) {
                                break;
                            } else {
                                v3Var.I = list;
                                break;
                            }
                            break;
                        case "version_code":
                            String strNextStringOrNull15 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull15 == null) {
                                break;
                            } else {
                                v3Var.P = strNextStringOrNull15;
                                break;
                            }
                            break;
                        case "version_name":
                            String strNextStringOrNull16 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull16 == null) {
                                break;
                            } else {
                                v3Var.Q = strNextStringOrNull16;
                                break;
                            }
                            break;
                        case "environment":
                            String strNextStringOrNull17 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull17 == null) {
                                break;
                            } else {
                                v3Var.U = strNextStringOrNull17;
                                break;
                            }
                            break;
                        case "timestamp":
                            Date dateY = m3Var.Y(iLogger);
                            if (dateY == null) {
                                break;
                            } else {
                                v3Var.W = dateY;
                                break;
                            }
                            break;
                        case "transaction_name":
                            String strNextStringOrNull18 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull18 == null) {
                                break;
                            } else {
                                v3Var.N = strNextStringOrNull18;
                                break;
                            }
                            break;
                        case "device_os_name":
                            String strNextStringOrNull19 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull19 == null) {
                                break;
                            } else {
                                v3Var.E = strNextStringOrNull19;
                                break;
                            }
                            break;
                        case "architecture":
                            String strNextStringOrNull20 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull20 == null) {
                                break;
                            } else {
                                v3Var.H = strNextStringOrNull20;
                                break;
                            }
                            break;
                        case "transaction_id":
                            String strNextStringOrNull21 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull21 == null) {
                                break;
                            } else {
                                v3Var.R = strNextStringOrNull21;
                                break;
                            }
                            break;
                        case "device_os_version":
                            String strNextStringOrNull22 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull22 == null) {
                                break;
                            } else {
                                v3Var.F = strNextStringOrNull22;
                                break;
                            }
                            break;
                        case "truncation_reason":
                            String strNextStringOrNull23 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull23 == null) {
                                break;
                            } else {
                                v3Var.V = strNextStringOrNull23;
                                break;
                            }
                            break;
                        case "trace_id":
                            String strNextStringOrNull24 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull24 == null) {
                                break;
                            } else {
                                v3Var.S = strNextStringOrNull24;
                                break;
                            }
                            break;
                        case "platform":
                            String strNextStringOrNull25 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull25 == null) {
                                break;
                            } else {
                                v3Var.K = strNextStringOrNull25;
                                break;
                            }
                            break;
                        case "sampled_profile":
                            String strNextStringOrNull26 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull26 == null) {
                                break;
                            } else {
                                v3Var.Y = strNextStringOrNull26;
                                break;
                            }
                            break;
                        case "transactions":
                            ArrayList arrayListP0 = m3Var.p0(iLogger, new f(4));
                            if (arrayListP0 == null) {
                                break;
                            } else {
                                v3Var.M.addAll(arrayListP0);
                                break;
                            }
                            break;
                        default:
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap3, strS3);
                            break;
                    }
                }
                v3Var.Z = concurrentHashMap3;
                m3Var.j();
                return v3Var;
            case 4:
                m3Var.l();
                w3 w3Var = new w3(j3.a, 0L, 0L);
                ConcurrentHashMap concurrentHashMap4 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS4 = m3Var.S();
                    strS4.getClass();
                    switch (strS4) {
                        case "relative_start_ns":
                            Long lNextLongOrNull = m3Var.nextLongOrNull();
                            if (lNextLongOrNull == null) {
                                break;
                            } else {
                                w3Var.A = lNextLongOrNull;
                                break;
                            }
                            break;
                        case "relative_end_ns":
                            Long lNextLongOrNull2 = m3Var.nextLongOrNull();
                            if (lNextLongOrNull2 == null) {
                                break;
                            } else {
                                w3Var.B = lNextLongOrNull2;
                                break;
                            }
                            break;
                        case "id":
                            String strNextStringOrNull27 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull27 == null) {
                                break;
                            } else {
                                w3Var.x = strNextStringOrNull27;
                                break;
                            }
                            break;
                        case "name":
                            String strNextStringOrNull28 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull28 == null) {
                                break;
                            } else {
                                w3Var.z = strNextStringOrNull28;
                                break;
                            }
                            break;
                        case "trace_id":
                            String strNextStringOrNull29 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull29 == null) {
                                break;
                            } else {
                                w3Var.y = strNextStringOrNull29;
                                break;
                            }
                            break;
                        case "relative_cpu_end_ms":
                            Long lNextLongOrNull3 = m3Var.nextLongOrNull();
                            if (lNextLongOrNull3 == null) {
                                break;
                            } else {
                                w3Var.D = lNextLongOrNull3;
                                break;
                            }
                            break;
                        case "relative_cpu_start_ms":
                            Long lNextLongOrNull4 = m3Var.nextLongOrNull();
                            if (lNextLongOrNull4 == null) {
                                break;
                            } else {
                                w3Var.C = lNextLongOrNull4;
                                break;
                            }
                            break;
                        default:
                            if (concurrentHashMap4 == null) {
                                concurrentHashMap4 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap4, strS4);
                            break;
                    }
                }
                w3Var.E = concurrentHashMap4;
                m3Var.j();
                return w3Var;
            case 5:
                b4 b4Var = new b4();
                m3Var.l();
                HashMap map = null;
                Integer numY2 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS5 = m3Var.S();
                    strS5.getClass();
                    if (strS5.equals("segment_id")) {
                        numY2 = m3Var.y();
                    } else {
                        if (map == null) {
                            map = new HashMap();
                        }
                        m3Var.A(iLogger, map, strS5);
                    }
                }
                m3Var.j();
                m3Var.g(true);
                List list2 = (List) m3Var.k0();
                m3Var.g(false);
                if (list2 != null) {
                    arrayList = new ArrayList(list2.size());
                    for (Object obj : list2) {
                        if (obj instanceof Map) {
                            Map map2 = (Map) obj;
                            io.sentry.util.i iVar = new io.sentry.util.i(map2);
                            for (Map.Entry entry : map2.entrySet()) {
                                String str = (String) entry.getKey();
                                Object value = entry.getValue();
                                if (str.equals("type")) {
                                    io.sentry.rrweb.c cVar = io.sentry.rrweb.c.values()[((Integer) value).intValue()];
                                    int i5 = a4.b[cVar.ordinal()];
                                    if (i5 == 1) {
                                        Map map3 = (Map) map2.get("data");
                                        if (map3 == null) {
                                            map3 = Collections.EMPTY_MAP;
                                        }
                                        Integer num = (Integer) map3.get("source");
                                        if (num != null) {
                                            io.sentry.rrweb.d dVar = io.sentry.rrweb.d.values()[num.intValue()];
                                            int i6 = a4.a[dVar.ordinal()];
                                            if (i6 == 1) {
                                                arrayList.add(io.sentry.protocol.d0.d(iVar, iLogger));
                                            } else if (i6 != 2) {
                                                iLogger.t(r5.DEBUG, "Unsupported rrweb incremental snapshot type %s", new Object[]{dVar});
                                            } else {
                                                arrayList.add(io.sentry.protocol.d0.e(iVar, iLogger));
                                            }
                                        }
                                    } else if (i5 == 2) {
                                        arrayList.add(io.sentry.protocol.d0.f(iVar, iLogger));
                                    } else if (i5 != 3) {
                                        iLogger.t(r5.DEBUG, "Unsupported rrweb event type %s", new Object[]{cVar});
                                    } else {
                                        Map map4 = (Map) map2.get("data");
                                        if (map4 == null) {
                                            map4 = Collections.EMPTY_MAP;
                                        }
                                        String str2 = (String) map4.get("tag");
                                        if (str2 != null) {
                                            switch (str2) {
                                                case "performanceSpan":
                                                    arrayList.add(io.sentry.protocol.d0.g(iVar, iLogger));
                                                    break;
                                                case "video":
                                                    arrayList.add(io.sentry.protocol.d0.h(iVar, iLogger));
                                                    break;
                                                case "breadcrumb":
                                                    arrayList.add(io.sentry.protocol.d0.c(iVar, iLogger));
                                                    break;
                                                default:
                                                    iLogger.t(r5.DEBUG, "Unsupported rrweb event type %s", new Object[]{cVar});
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    arrayList = null;
                }
                b4Var.x = numY2;
                b4Var.y = arrayList;
                b4Var.z = map;
                return b4Var;
            case 6:
                return c(m3Var, iLogger);
            case 7:
                m3Var.l();
                io.sentry.protocol.u uVar2 = null;
                l7 l7Var = null;
                Date dateY2 = null;
                HashMap map5 = null;
                io.sentry.protocol.w wVar6 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS6 = m3Var.S();
                    strS6.getClass();
                    switch (strS6) {
                        case "sdk":
                            uVar2 = (io.sentry.protocol.u) m3Var.h0(iLogger, new io.sentry.clientreport.a(21));
                            break;
                        case "trace":
                            l7Var = (l7) m3Var.h0(iLogger, new f(25));
                            break;
                        case "event_id":
                            wVar6 = (io.sentry.protocol.w) m3Var.h0(iLogger, new io.sentry.clientreport.a(23));
                            break;
                        case "sent_at":
                            dateY2 = m3Var.Y(iLogger);
                            break;
                        default:
                            if (map5 == null) {
                                map5 = new HashMap();
                            }
                            m3Var.A(iLogger, map5, strS6);
                            break;
                    }
                }
                a5 a5Var = new a5(wVar6, uVar2, l7Var);
                a5Var.A = dateY2;
                a5Var.B = map5;
                m3Var.j();
                return a5Var;
            case 8:
                m3Var.l();
                Integer numY3 = null;
                HashMap map6 = null;
                q5 q5Var = null;
                int iNextInt = 0;
                String strNextStringOrNull30 = null;
                String strNextStringOrNull31 = null;
                String strNextStringOrNull32 = null;
                String strNextStringOrNull33 = null;
                Integer numY4 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS7 = m3Var.S();
                    strS7.getClass();
                    switch (strS7) {
                        case "item_count":
                            numY4 = m3Var.y();
                            break;
                        case "meta_length":
                            numY3 = m3Var.y();
                            break;
                        case "length":
                            iNextInt = m3Var.nextInt();
                            break;
                        case "filename":
                            strNextStringOrNull31 = m3Var.nextStringOrNull();
                            break;
                        case "attachment_type":
                            strNextStringOrNull32 = m3Var.nextStringOrNull();
                            break;
                        case "type":
                            q5Var = (q5) m3Var.h0(iLogger, new f(i3));
                            break;
                        case "content_type":
                            strNextStringOrNull30 = m3Var.nextStringOrNull();
                            break;
                        case "platform":
                            strNextStringOrNull33 = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (map6 == null) {
                                map6 = new HashMap();
                            }
                            m3Var.A(iLogger, map6, strS7);
                            break;
                    }
                }
                if (q5Var == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"type\"");
                    iLogger.m(r5.ERROR, "Missing required field \"type\"", illegalStateException);
                    throw illegalStateException;
                }
                g5 g5Var = new g5(q5Var, iNextInt, null, strNextStringOrNull30, strNextStringOrNull31, strNextStringOrNull32, strNextStringOrNull33, numY4, numY3 != null ? new n0(2, numY3) : null);
                g5Var.G = map6;
                m3Var.j();
                return g5Var;
            case 9:
                m3Var.l();
                h5 h5Var = new h5();
                ConcurrentHashMap concurrentHashMap5 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS8 = m3Var.S();
                    strS8.getClass();
                    switch (strS8) {
                        case "fingerprint":
                            List list3 = (List) m3Var.k0();
                            if (list3 == null) {
                                break;
                            } else {
                                h5Var.T = list3;
                                break;
                            }
                            break;
                        case "threads":
                            m3Var.l();
                            m3Var.S();
                            h5Var.P = new i2(m3Var.p0(iLogger, new io.sentry.protocol.d0(0)));
                            m3Var.j();
                            break;
                        case "logger":
                            h5Var.O = m3Var.nextStringOrNull();
                            break;
                        case "timestamp":
                            Date dateY3 = m3Var.Y(iLogger);
                            if (dateY3 == null) {
                                break;
                            } else {
                                h5Var.M = dateY3;
                                break;
                            }
                            break;
                        case "level":
                            h5Var.R = (r5) m3Var.h0(iLogger, new f(i2));
                            break;
                        case "message":
                            h5Var.N = (io.sentry.protocol.p) m3Var.h0(iLogger, new io.sentry.clientreport.a(i));
                            break;
                        case "modules":
                            h5Var.V = io.sentry.util.c.p((Map) m3Var.k0());
                            break;
                        case "exception":
                            m3Var.l();
                            m3Var.S();
                            h5Var.Q = new i2(m3Var.p0(iLogger, new io.sentry.clientreport.a(22)));
                            m3Var.j();
                            break;
                        case "transaction":
                            h5Var.S = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (!io.sentry.config.a.e(h5Var, strS8, m3Var, iLogger)) {
                                if (concurrentHashMap5 == null) {
                                    concurrentHashMap5 = new ConcurrentHashMap();
                                }
                                m3Var.A(iLogger, concurrentHashMap5, strS8);
                                break;
                            } else {
                                break;
                            }
                            break;
                    }
                }
                h5Var.U = concurrentHashMap5;
                m3Var.j();
                return h5Var;
            case 10:
                return q5.valueOfLabel(m3Var.nextString().toLowerCase(Locale.ROOT));
            case 11:
                return r5.valueOf(m3Var.nextString().toUpperCase(Locale.ROOT));
            case 12:
                s5 s5Var = new s5();
                m3Var.l();
                ConcurrentHashMap concurrentHashMap6 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS9 = m3Var.S();
                    strS9.getClass();
                    switch (strS9) {
                        case "package_name":
                            s5Var.z = m3Var.nextStringOrNull();
                            break;
                        case "thread_id":
                            s5Var.B = m3Var.nextLongOrNull();
                            break;
                        case "address":
                            s5Var.y = m3Var.nextStringOrNull();
                            break;
                        case "class_name":
                            s5Var.A = m3Var.nextStringOrNull();
                            break;
                        case "type":
                            s5Var.x = m3Var.nextInt();
                            break;
                        default:
                            if (concurrentHashMap6 == null) {
                                concurrentHashMap6 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap6, strS9);
                            break;
                    }
                }
                s5Var.C = concurrentHashMap6;
                m3Var.j();
                return s5Var;
            case 13:
                m3Var.l();
                Double dNextDoubleOrNull2 = null;
                String strNextStringOrNull34 = null;
                HashMap map7 = null;
                v5 v5Var = null;
                HashMap mapM3 = null;
                Integer numY5 = null;
                h7 h7Var = null;
                io.sentry.protocol.w wVar7 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS10 = m3Var.S();
                    strS10.getClass();
                    switch (strS10) {
                        case "span_id":
                            h7Var = (h7) m3Var.h0(iLogger, new f(23));
                            break;
                        case "severity_number":
                            numY5 = m3Var.y();
                            break;
                        case "body":
                            strNextStringOrNull34 = m3Var.nextStringOrNull();
                            break;
                        case "timestamp":
                            dNextDoubleOrNull2 = m3Var.nextDoubleOrNull();
                            break;
                        case "level":
                            v5Var = (v5) m3Var.h0(iLogger, new f(16));
                            break;
                        case "attributes":
                            mapM3 = m3Var.M(iLogger, new f(14));
                            break;
                        case "trace_id":
                            wVar7 = (io.sentry.protocol.w) m3Var.h0(iLogger, new io.sentry.clientreport.a(23));
                            break;
                        default:
                            if (map7 == null) {
                                map7 = new HashMap();
                            }
                            m3Var.A(iLogger, map7, strS10);
                            break;
                    }
                }
                m3Var.j();
                if (wVar7 == null) {
                    IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"trace_id\"");
                    iLogger.m(r5.ERROR, "Missing required field \"trace_id\"", illegalStateException2);
                    throw illegalStateException2;
                }
                if (dNextDoubleOrNull2 == null) {
                    IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"timestamp\"");
                    iLogger.m(r5.ERROR, "Missing required field \"timestamp\"", illegalStateException3);
                    throw illegalStateException3;
                }
                if (strNextStringOrNull34 == null) {
                    IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"body\"");
                    iLogger.m(r5.ERROR, "Missing required field \"body\"", illegalStateException4);
                    throw illegalStateException4;
                }
                if (v5Var == null) {
                    IllegalStateException illegalStateException5 = new IllegalStateException("Missing required field \"level\"");
                    iLogger.m(r5.ERROR, "Missing required field \"level\"", illegalStateException5);
                    throw illegalStateException5;
                }
                t5 t5Var = new t5();
                t5Var.x = wVar7;
                t5Var.z = dNextDoubleOrNull2;
                t5Var.A = strNextStringOrNull34;
                t5Var.B = v5Var;
                t5Var.D = mapM3;
                t5Var.C = numY5;
                t5Var.y = h7Var;
                t5Var.E = map7;
                return t5Var;
            case 14:
                m3Var.l();
                Object objK0 = null;
                HashMap map8 = null;
                String strNextStringOrNull35 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS11 = m3Var.S();
                    strS11.getClass();
                    if (strS11.equals("type")) {
                        strNextStringOrNull35 = m3Var.nextStringOrNull();
                    } else if (strS11.equals("value")) {
                        objK0 = m3Var.k0();
                    } else {
                        if (map8 == null) {
                            map8 = new HashMap();
                        }
                        m3Var.A(iLogger, map8, strS11);
                    }
                }
                m3Var.j();
                if (strNextStringOrNull35 == null) {
                    IllegalStateException illegalStateException6 = new IllegalStateException("Missing required field \"type\"");
                    iLogger.m(r5.ERROR, "Missing required field \"type\"", illegalStateException6);
                    throw illegalStateException6;
                }
                io.sentry.protocol.n nVar = new io.sentry.protocol.n();
                nVar.y = strNextStringOrNull35;
                if (objK0 == null || !strNextStringOrNull35.equals("string")) {
                    nVar.z = objK0;
                } else {
                    nVar.z = objK0.toString();
                }
                nVar.A = map8;
                return nVar;
            case 15:
                m3Var.l();
                HashMap map9 = null;
                ArrayList arrayListP1 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS12 = m3Var.S();
                    strS12.getClass();
                    if (strS12.equals("items")) {
                        arrayListP1 = m3Var.p0(iLogger, new f(13));
                    } else {
                        if (map9 == null) {
                            map9 = new HashMap();
                        }
                        m3Var.A(iLogger, map9, strS12);
                    }
                }
                m3Var.j();
                if (arrayListP1 != null) {
                    u5 u5Var = new u5(0, arrayListP1);
                    u5Var.z = map9;
                    return u5Var;
                }
                IllegalStateException illegalStateException7 = new IllegalStateException("Missing required field \"items\"");
                iLogger.m(r5.ERROR, "Missing required field \"items\"", illegalStateException7);
                throw illegalStateException7;
            case 16:
                return v5.valueOf(m3Var.nextString().toUpperCase(Locale.ROOT));
            case 17:
                m3Var.l();
                Double dNextDoubleOrNull3 = null;
                String strNextStringOrNull36 = null;
                HashMap map10 = null;
                String strNextStringOrNull37 = null;
                Double dNextDoubleOrNull4 = null;
                HashMap mapM4 = null;
                h7 h7Var2 = null;
                io.sentry.protocol.w wVar8 = null;
                String strNextStringOrNull38 = null;
                while (true) {
                    HashMap map11 = map10;
                    if (m3Var.peek() != io.sentry.vendor.gson.stream.b.NAME) {
                        m3Var.j();
                        if (wVar8 == null) {
                            IllegalStateException illegalStateException8 = new IllegalStateException("Missing required field \"trace_id\"");
                            iLogger.m(r5.ERROR, "Missing required field \"trace_id\"", illegalStateException8);
                            throw illegalStateException8;
                        }
                        if (dNextDoubleOrNull3 == null) {
                            IllegalStateException illegalStateException9 = new IllegalStateException("Missing required field \"timestamp\"");
                            iLogger.m(r5.ERROR, "Missing required field \"timestamp\"", illegalStateException9);
                            throw illegalStateException9;
                        }
                        if (strNextStringOrNull36 == null) {
                            IllegalStateException illegalStateException10 = new IllegalStateException("Missing required field \"type\"");
                            iLogger.m(r5.ERROR, "Missing required field \"type\"", illegalStateException10);
                            throw illegalStateException10;
                        }
                        if (strNextStringOrNull37 == null) {
                            IllegalStateException illegalStateException11 = new IllegalStateException("Missing required field \"name\"");
                            iLogger.m(r5.ERROR, "Missing required field \"name\"", illegalStateException11);
                            throw illegalStateException11;
                        }
                        if (dNextDoubleOrNull4 == null) {
                            IllegalStateException illegalStateException12 = new IllegalStateException("Missing required field \"value\"");
                            iLogger.m(r5.ERROR, "Missing required field \"value\"", illegalStateException12);
                            throw illegalStateException12;
                        }
                        x5 x5Var = new x5();
                        x5Var.x = wVar8;
                        x5Var.z = dNextDoubleOrNull3;
                        x5Var.A = strNextStringOrNull37;
                        x5Var.C = strNextStringOrNull36;
                        x5Var.D = dNextDoubleOrNull4;
                        x5Var.E = mapM4;
                        x5Var.y = h7Var2;
                        x5Var.B = strNextStringOrNull38;
                        x5Var.F = map11;
                        return x5Var;
                    }
                    String strS13 = m3Var.S();
                    strS13.getClass();
                    switch (strS13) {
                        case "span_id":
                            h7Var2 = (h7) m3Var.h0(iLogger, new f(23));
                            break;
                        case "name":
                            strNextStringOrNull37 = m3Var.nextStringOrNull();
                            break;
                        case "type":
                            strNextStringOrNull36 = m3Var.nextStringOrNull();
                            break;
                        case "unit":
                            strNextStringOrNull38 = m3Var.nextStringOrNull();
                            break;
                        case "timestamp":
                            dNextDoubleOrNull3 = m3Var.nextDoubleOrNull();
                            break;
                        case "value":
                            dNextDoubleOrNull4 = m3Var.nextDoubleOrNull();
                            break;
                        case "attributes":
                            mapM4 = m3Var.M(iLogger, new f(14));
                            break;
                        case "trace_id":
                            wVar8 = (io.sentry.protocol.w) m3Var.h0(iLogger, new io.sentry.clientreport.a(23));
                            break;
                        default:
                            HashMap map12 = map11 == null ? new HashMap() : map11;
                            m3Var.A(iLogger, map12, strS13);
                            map10 = map12;
                            continue;
                            break;
                    }
                    map10 = map11;
                }
                break;
            case 18:
                m3Var.l();
                HashMap map13 = null;
                ArrayList arrayListP2 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS14 = m3Var.S();
                    strS14.getClass();
                    if (strS14.equals("items")) {
                        arrayListP2 = m3Var.p0(iLogger, new f(i));
                    } else {
                        if (map13 == null) {
                            map13 = new HashMap();
                        }
                        m3Var.A(iLogger, map13, strS14);
                    }
                }
                m3Var.j();
                if (arrayListP2 != null) {
                    y5 y5Var = new y5(arrayListP2);
                    y5Var.y = map13;
                    return y5Var;
                }
                IllegalStateException illegalStateException13 = new IllegalStateException("Missing required field \"items\"");
                iLogger.m(r5.ERROR, "Missing required field \"items\"", illegalStateException13);
                throw illegalStateException13;
            case 19:
                t6 t6Var = new t6();
                m3Var.l();
                s6 s6Var = null;
                Date dateY4 = null;
                HashMap map14 = null;
                io.sentry.protocol.w wVar9 = null;
                Date dateY5 = null;
                List list4 = null;
                List list5 = null;
                List list6 = null;
                List list7 = null;
                String strNextStringOrNull39 = null;
                Integer numY6 = null;
                while (true) {
                    HashMap map15 = map14;
                    if (m3Var.peek() != io.sentry.vendor.gson.stream.b.NAME) {
                        m3Var.j();
                        if (strNextStringOrNull39 != null) {
                            t6Var.N = strNextStringOrNull39;
                        }
                        if (s6Var != null) {
                            t6Var.O = s6Var;
                        }
                        if (numY6 != null) {
                            t6Var.Q = numY6.intValue();
                        }
                        if (dateY4 != null) {
                            t6Var.R = dateY4;
                        }
                        t6Var.P = wVar9;
                        t6Var.S = dateY5;
                        t6Var.T = list4;
                        t6Var.U = list5;
                        t6Var.V = list6;
                        t6Var.W = list7;
                        t6Var.X = map15;
                        return t6Var;
                    }
                    String strS15 = m3Var.S();
                    strS15.getClass();
                    switch (strS15) {
                        case "segment_names":
                            list7 = (List) m3Var.k0();
                            map14 = map15;
                            break;
                        case "replay_id":
                            wVar9 = (io.sentry.protocol.w) m3Var.h0(iLogger, new io.sentry.clientreport.a(23));
                            map14 = map15;
                            break;
                        case "replay_start_timestamp":
                            dateY5 = m3Var.Y(iLogger);
                            map14 = map15;
                            break;
                        case "type":
                            strNextStringOrNull39 = m3Var.nextStringOrNull();
                            map14 = map15;
                            break;
                        case "urls":
                            list4 = (List) m3Var.k0();
                            map14 = map15;
                            break;
                        case "timestamp":
                            dateY4 = m3Var.Y(iLogger);
                            map14 = map15;
                            break;
                        case "error_ids":
                            list5 = (List) m3Var.k0();
                            map14 = map15;
                            break;
                        case "trace_ids":
                            list6 = (List) m3Var.k0();
                            map14 = map15;
                            break;
                        case "replay_type":
                            s6Var = (s6) m3Var.h0(iLogger, new f(20));
                            map14 = map15;
                            break;
                        case "segment_id":
                            numY6 = m3Var.y();
                            map14 = map15;
                            break;
                        default:
                            if (!io.sentry.config.a.e(t6Var, strS15, m3Var, iLogger)) {
                                HashMap map16 = map15 == null ? new HashMap() : map15;
                                m3Var.A(iLogger, map16, strS15);
                                map14 = map16;
                                break;
                            } else {
                                map14 = map15;
                                break;
                            }
                            break;
                    }
                }
                break;
            case 20:
                return s6.valueOf(m3Var.nextString().toUpperCase(Locale.ROOT));
            case 21:
                m3Var.l();
                ConcurrentHashMap concurrentHashMap7 = null;
                boolean z2 = false;
                Integer numY7 = null;
                c7 c7VarValueOf = null;
                Date dateY6 = null;
                Date dateY7 = null;
                String strNextStringOrNull40 = null;
                String str3 = null;
                Boolean boolNextBooleanOrNull2 = null;
                Long lNextLongOrNull5 = null;
                Double dNextDoubleOrNull5 = null;
                String strNextStringOrNull41 = null;
                String strNextStringOrNull42 = null;
                String strNextStringOrNull43 = null;
                String strNextStringOrNull44 = null;
                String strNextStringOrNull45 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS16 = m3Var.S();
                    strS16.getClass();
                    switch (strS16) {
                        case "duration":
                            dNextDoubleOrNull5 = m3Var.nextDoubleOrNull();
                            break;
                        case "started":
                            dateY6 = m3Var.Y(iLogger);
                            break;
                        case "errors":
                            numY7 = m3Var.y();
                            break;
                        case "status":
                            String strA = io.sentry.util.q.a(m3Var.nextStringOrNull());
                            if (strA == null) {
                                break;
                            } else {
                                c7VarValueOf = c7.valueOf(strA);
                                break;
                            }
                            break;
                        case "did":
                            strNextStringOrNull40 = m3Var.nextStringOrNull();
                            break;
                        case "seq":
                            lNextLongOrNull5 = m3Var.nextLongOrNull();
                            break;
                        case "sid":
                            String strNextStringOrNull46 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull46 != null && (strNextStringOrNull46.length() == 36 || strNextStringOrNull46.length() == 32)) {
                                str3 = strNextStringOrNull46;
                                break;
                            } else {
                                iLogger.t(r5.ERROR, "%s sid is not valid.", new Object[]{strNextStringOrNull46});
                                break;
                            }
                            break;
                        case "init":
                            boolNextBooleanOrNull2 = m3Var.nextBooleanOrNull();
                            break;
                        case "timestamp":
                            dateY7 = m3Var.Y(iLogger);
                            break;
                        case "attrs":
                            m3Var.l();
                            while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                                String strS17 = m3Var.S();
                                strS17.getClass();
                                switch (strS17) {
                                    case "environment":
                                        strNextStringOrNull43 = m3Var.nextStringOrNull();
                                        break;
                                    case "release":
                                        strNextStringOrNull44 = m3Var.nextStringOrNull();
                                        break;
                                    case "ip_address":
                                        strNextStringOrNull41 = m3Var.nextStringOrNull();
                                        break;
                                    case "user_agent":
                                        strNextStringOrNull42 = m3Var.nextStringOrNull();
                                        break;
                                    default:
                                        m3Var.x();
                                        break;
                                }
                            }
                            m3Var.j();
                            break;
                        case "abnormal_mechanism":
                            strNextStringOrNull45 = m3Var.nextStringOrNull();
                            break;
                        case "non_terminating_unhandled_error":
                            Boolean boolNextBooleanOrNull3 = m3Var.nextBooleanOrNull();
                            if (boolNextBooleanOrNull3 != null && boolNextBooleanOrNull3.booleanValue()) {
                                z2 = true;
                                break;
                            } else {
                                z2 = false;
                                break;
                            }
                            break;
                        default:
                            if (concurrentHashMap7 == null) {
                                concurrentHashMap7 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap7, strS16);
                            break;
                    }
                }
                if (c7VarValueOf == null) {
                    throw e("status", iLogger);
                }
                if (dateY6 == null) {
                    throw e("started", iLogger);
                }
                if (numY7 == null) {
                    throw e("errors", iLogger);
                }
                if (strNextStringOrNull44 == null) {
                    throw e("release", iLogger);
                }
                d7 d7Var = new d7(c7VarValueOf, dateY6, dateY7, numY7.intValue(), strNextStringOrNull40, str3, boolNextBooleanOrNull2, lNextLongOrNull5, dNextDoubleOrNull5, strNextStringOrNull41, strNextStringOrNull42, strNextStringOrNull43, strNextStringOrNull44, strNextStringOrNull45);
                d7Var.L = z2;
                d7Var.N = concurrentHashMap7;
                m3Var.j();
                return d7Var;
            case 22:
                return d(m3Var, iLogger);
            case 23:
                return new h7(m3Var.nextString());
            case 24:
                return j7.valueOf(m3Var.nextString().toUpperCase(Locale.ROOT));
            case 25:
                m3Var.l();
                String strNextStringOrNull47 = null;
                String strNextStringOrNull48 = null;
                io.sentry.protocol.w wVar10 = null;
                String strNextStringOrNull49 = null;
                String strNextStringOrNull50 = null;
                String strNextStringOrNull51 = null;
                io.sentry.protocol.w wVar11 = null;
                String strNextStringOrNull52 = null;
                ConcurrentHashMap concurrentHashMap8 = null;
                String strNextStringOrNull53 = null;
                String strNextString = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS18 = m3Var.S();
                    strS18.getClass();
                    switch (strS18) {
                        case "replay_id":
                            wVar11 = new io.sentry.protocol.w(m3Var.nextString());
                            break;
                        case "user_id":
                            strNextStringOrNull49 = m3Var.nextStringOrNull();
                            break;
                        case "environment":
                            strNextStringOrNull47 = m3Var.nextStringOrNull();
                            break;
                        case "sample_rand":
                            strNextStringOrNull52 = m3Var.nextStringOrNull();
                            break;
                        case "sample_rate":
                            strNextStringOrNull48 = m3Var.nextStringOrNull();
                            break;
                        case "release":
                            strNextStringOrNull53 = m3Var.nextStringOrNull();
                            break;
                        case "trace_id":
                            wVar10 = new io.sentry.protocol.w(m3Var.nextString());
                            break;
                        case "sampled":
                            strNextStringOrNull51 = m3Var.nextStringOrNull();
                            break;
                        case "public_key":
                            strNextString = m3Var.nextString();
                            break;
                        case "transaction":
                            strNextStringOrNull50 = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (concurrentHashMap8 == null) {
                                concurrentHashMap8 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap8, strS18);
                            break;
                    }
                }
                if (wVar10 == null) {
                    throw f("trace_id", iLogger);
                }
                if (strNextString == null) {
                    throw f("public_key", iLogger);
                }
                l7 l7Var2 = new l7(wVar10, strNextString, strNextStringOrNull53, strNextStringOrNull47, strNextStringOrNull49, strNextStringOrNull50, strNextStringOrNull48, strNextStringOrNull51, wVar11, strNextStringOrNull52);
                l7Var2.H = concurrentHashMap8;
                m3Var.j();
                return l7Var2;
            default:
                m3Var.l();
                io.sentry.protocol.w wVar12 = null;
                String strNextStringOrNull54 = null;
                String strNextStringOrNull55 = null;
                String strNextStringOrNull56 = null;
                HashMap map17 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS19 = m3Var.S();
                    strS19.getClass();
                    switch (strS19) {
                        case "comments":
                            strNextStringOrNull56 = m3Var.nextStringOrNull();
                            break;
                        case "name":
                            strNextStringOrNull54 = m3Var.nextStringOrNull();
                            break;
                        case "email":
                            strNextStringOrNull55 = m3Var.nextStringOrNull();
                            break;
                        case "event_id":
                            wVar12 = new io.sentry.protocol.w(m3Var.nextString());
                            break;
                        default:
                            if (map17 == null) {
                                map17 = new HashMap();
                            }
                            m3Var.A(iLogger, map17, strS19);
                            break;
                    }
                }
                m3Var.j();
                if (wVar12 != null) {
                    q7 q7Var = new q7(wVar12, strNextStringOrNull54, strNextStringOrNull55, strNextStringOrNull56);
                    q7Var.B = map17;
                    return q7Var;
                }
                IllegalStateException illegalStateException14 = new IllegalStateException("Missing required field \"event_id\"");
                iLogger.m(r5.ERROR, "Missing required field \"event_id\"", illegalStateException14);
                throw illegalStateException14;
        }
    }
}
