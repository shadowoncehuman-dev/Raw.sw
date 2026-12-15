package io.sentry.clientreport;

import io.sentry.ILogger;
import io.sentry.h7;
import io.sentry.j7;
import io.sentry.m3;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.a0;
import io.sentry.protocol.b0;
import io.sentry.protocol.c0;
import io.sentry.protocol.g;
import io.sentry.protocol.g0;
import io.sentry.protocol.h;
import io.sentry.protocol.i;
import io.sentry.protocol.j;
import io.sentry.protocol.k;
import io.sentry.protocol.l;
import io.sentry.protocol.m;
import io.sentry.protocol.n;
import io.sentry.protocol.o;
import io.sentry.protocol.p;
import io.sentry.protocol.q;
import io.sentry.protocol.r;
import io.sentry.protocol.s;
import io.sentry.protocol.t;
import io.sentry.protocol.u;
import io.sentry.protocol.v;
import io.sentry.protocol.w;
import io.sentry.protocol.x;
import io.sentry.protocol.y;
import io.sentry.protocol.z;
import io.sentry.r5;
import io.sentry.s5;
import io.sentry.t3;
import io.sentry.y1;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements y1 {
    public final /* synthetic */ int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    public static io.sentry.protocol.a b(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        io.sentry.protocol.a aVar = new io.sentry.protocol.a();
        ConcurrentHashMap concurrentHashMap = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            switch (strS) {
                case "split_names":
                    List list = (List) m3Var.k0();
                    if (list == null) {
                        break;
                    } else {
                        aVar.J = list;
                        break;
                    }
                    break;
                case "device_app_hash":
                    aVar.z = m3Var.nextStringOrNull();
                    break;
                case "start_type":
                    aVar.G = m3Var.nextStringOrNull();
                    break;
                case "view_names":
                    List list2 = (List) m3Var.k0();
                    if (list2 == null) {
                        break;
                    } else {
                        aVar.F = list2;
                        break;
                    }
                    break;
                case "app_version":
                    aVar.C = m3Var.nextStringOrNull();
                    break;
                case "in_foreground":
                    aVar.H = m3Var.nextBooleanOrNull();
                    break;
                case "build_type":
                    aVar.A = m3Var.nextStringOrNull();
                    break;
                case "app_identifier":
                    aVar.x = m3Var.nextStringOrNull();
                    break;
                case "app_start_time":
                    aVar.y = m3Var.Y(iLogger);
                    break;
                case "permissions":
                    aVar.E = io.sentry.util.c.p((Map) m3Var.k0());
                    break;
                case "app_name":
                    aVar.B = m3Var.nextStringOrNull();
                    break;
                case "app_build":
                    aVar.D = m3Var.nextStringOrNull();
                    break;
                case "is_split_apks":
                    aVar.I = m3Var.nextBooleanOrNull();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    m3Var.A(iLogger, concurrentHashMap, strS);
                    break;
            }
        }
        aVar.K = concurrentHashMap;
        m3Var.j();
        return aVar;
    }

    public static io.sentry.protocol.e c(m3 m3Var, ILogger iLogger) {
        byte b;
        io.sentry.protocol.e eVar = new io.sentry.protocol.e();
        m3Var.l();
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            int i = 11;
            switch (strS) {
                case "device":
                    b = 0;
                    break;
                case "spring":
                    b = 1;
                    break;
                case "response":
                    b = 2;
                    break;
                case "profile":
                    b = 3;
                    break;
                case "feedback":
                    b = 4;
                    break;
                case "os":
                    b = 5;
                    break;
                case "app":
                    b = 6;
                    break;
                case "art":
                    b = 7;
                    break;
                case "gpu":
                    b = 8;
                    break;
                case "flags":
                    b = 9;
                    break;
                case "trace":
                    b = 10;
                    break;
                case "browser":
                    b = 11;
                    break;
                case "runtime":
                    b = 12;
                    break;
                default:
                    b = -1;
                    break;
            }
            ArrayList arrayList = null;
            switch (b) {
                case 0:
                    eVar.q(d(m3Var, iLogger));
                    break;
                case 1:
                    m3Var.l();
                    g0 g0Var = new g0();
                    ConcurrentHashMap concurrentHashMap = null;
                    while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String strS2 = m3Var.S();
                        strS2.getClass();
                        if (strS2.equals("active_profiles")) {
                            List list = (List) m3Var.k0();
                            if (list != null) {
                                String[] strArr = new String[list.size()];
                                list.toArray(strArr);
                                g0Var.x = strArr;
                            }
                        } else {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap, strS2);
                        }
                    }
                    g0Var.y = concurrentHashMap;
                    m3Var.j();
                    eVar.w(g0Var);
                    break;
                case 2:
                    m3Var.l();
                    s sVar = new s();
                    ConcurrentHashMap concurrentHashMap2 = null;
                    while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String strS3 = m3Var.S();
                        strS3.getClass();
                        switch (strS3) {
                            case "status_code":
                                sVar.z = m3Var.y();
                                break;
                            case "data":
                                sVar.B = m3Var.k0();
                                break;
                            case "headers":
                                Map map = (Map) m3Var.k0();
                                if (map != null) {
                                    sVar.y = io.sentry.util.c.p(map);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "cookies":
                                sVar.x = m3Var.nextStringOrNull();
                                break;
                            case "body_size":
                                sVar.A = m3Var.nextLongOrNull();
                                break;
                            default:
                                if (concurrentHashMap2 == null) {
                                    concurrentHashMap2 = new ConcurrentHashMap();
                                }
                                m3Var.A(iLogger, concurrentHashMap2, strS3);
                                break;
                        }
                    }
                    sVar.C = concurrentHashMap2;
                    m3Var.j();
                    eVar.u(sVar);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    m3Var.l();
                    t3 t3Var = new t3(w.y);
                    ConcurrentHashMap concurrentHashMap3 = null;
                    while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String strS4 = m3Var.S();
                        strS4.getClass();
                        if (strS4.equals("profiler_id")) {
                            w wVar = (w) m3Var.h0(iLogger, new a(23));
                            if (wVar != null) {
                                t3Var.x = wVar;
                            }
                        } else {
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap3, strS4);
                        }
                    }
                    t3Var.y = concurrentHashMap3;
                    m3Var.j();
                    eVar.l(t3Var, "profile");
                    break;
                case 4:
                    eVar.l(e(m3Var, iLogger), "feedback");
                    break;
                case 5:
                    eVar.t(g(m3Var, iLogger));
                    break;
                case 6:
                    eVar.o(b(m3Var, iLogger));
                    break;
                case 7:
                    m3Var.l();
                    io.sentry.protocol.c cVar = new io.sentry.protocol.c();
                    ConcurrentHashMap concurrentHashMap4 = null;
                    while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String strS5 = m3Var.S();
                        strS5.getClass();
                        switch (strS5) {
                            case "gc.total_time":
                                cVar.y = m3Var.nextDoubleOrNull();
                                break;
                            case "memory.free_until_gc":
                                cVar.E = m3Var.nextLongOrNull();
                                break;
                            case "gc.blocking_time":
                                cVar.A = m3Var.nextDoubleOrNull();
                                break;
                            case "gc.waiting_time":
                                cVar.C = m3Var.nextDoubleOrNull();
                                break;
                            case "memory.free_until_oome":
                                cVar.F = m3Var.nextLongOrNull();
                                break;
                            case "memory.total":
                                cVar.G = m3Var.nextLongOrNull();
                                break;
                            case "gc.pre_oome_count":
                                cVar.B = m3Var.nextLongOrNull();
                                break;
                            case "memory.free":
                                cVar.D = m3Var.nextLongOrNull();
                                break;
                            case "gc.blocking_count":
                                cVar.z = m3Var.nextLongOrNull();
                                break;
                            case "gc.total_count":
                                cVar.x = m3Var.nextLongOrNull();
                                break;
                            case "memory.max":
                                cVar.H = m3Var.nextLongOrNull();
                                break;
                            default:
                                if (concurrentHashMap4 == null) {
                                    concurrentHashMap4 = new ConcurrentHashMap();
                                }
                                m3Var.A(iLogger, concurrentHashMap4, strS5);
                                break;
                        }
                    }
                    cVar.I = concurrentHashMap4;
                    m3Var.j();
                    eVar.l(cVar, "art");
                    break;
                case 8:
                    eVar.s(f(m3Var, iLogger));
                    break;
                case 9:
                    m3Var.l();
                    ConcurrentHashMap concurrentHashMap5 = null;
                    while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String strS6 = m3Var.S();
                        strS6.getClass();
                        if (strS6.equals("values")) {
                            arrayList = m3Var.p0(iLogger, new a(i));
                        } else {
                            if (concurrentHashMap5 == null) {
                                concurrentHashMap5 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap5, strS6);
                        }
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    j jVar = new j(arrayList);
                    jVar.y = concurrentHashMap5;
                    m3Var.j();
                    eVar.r(jVar);
                    break;
                case 10:
                    eVar.x(io.sentry.f.d(m3Var, iLogger));
                    break;
                case 11:
                    m3Var.l();
                    io.sentry.protocol.d dVar = new io.sentry.protocol.d();
                    ConcurrentHashMap concurrentHashMap6 = null;
                    while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String strS7 = m3Var.S();
                        strS7.getClass();
                        if (strS7.equals("name")) {
                            dVar.x = m3Var.nextStringOrNull();
                        } else if (strS7.equals("version")) {
                            dVar.y = m3Var.nextStringOrNull();
                        } else {
                            if (concurrentHashMap6 == null) {
                                concurrentHashMap6 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap6, strS7);
                        }
                    }
                    dVar.z = concurrentHashMap6;
                    m3Var.j();
                    eVar.p(dVar);
                    break;
                case 12:
                    m3Var.l();
                    y yVar = new y();
                    ConcurrentHashMap concurrentHashMap7 = null;
                    while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String strS8 = m3Var.S();
                        strS8.getClass();
                        switch (strS8) {
                            case "raw_description":
                                yVar.z = m3Var.nextStringOrNull();
                                break;
                            case "name":
                                yVar.x = m3Var.nextStringOrNull();
                                break;
                            case "version":
                                yVar.y = m3Var.nextStringOrNull();
                                break;
                            default:
                                if (concurrentHashMap7 == null) {
                                    concurrentHashMap7 = new ConcurrentHashMap();
                                }
                                m3Var.A(iLogger, concurrentHashMap7, strS8);
                                break;
                        }
                    }
                    yVar.A = concurrentHashMap7;
                    m3Var.j();
                    eVar.v(yVar);
                    break;
                default:
                    Object objK0 = m3Var.k0();
                    if (objK0 != null) {
                        eVar.l(objK0, strS);
                    }
                    break;
            }
        }
        m3Var.j();
        return eVar;
    }

    public static h d(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        h hVar = new h();
        ConcurrentHashMap concurrentHashMap = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            int i = 10;
            switch (strS) {
                case "timezone":
                    hVar.W = m3Var.I(iLogger);
                    break;
                case "boot_time":
                    if (m3Var.peek() != io.sentry.vendor.gson.stream.b.STRING) {
                        break;
                    } else {
                        hVar.V = m3Var.Y(iLogger);
                        break;
                    }
                    break;
                case "simulator":
                    hVar.I = m3Var.nextBooleanOrNull();
                    break;
                case "manufacturer":
                    hVar.y = m3Var.nextStringOrNull();
                    break;
                case "processor_count":
                    hVar.b0 = m3Var.y();
                    break;
                case "orientation":
                    hVar.H = (g) m3Var.h0(iLogger, new a(i));
                    break;
                case "battery_temperature":
                    hVar.a0 = m3Var.nextFloatOrNull();
                    break;
                case "family":
                    hVar.A = m3Var.nextStringOrNull();
                    break;
                case "locale":
                    hVar.Y = m3Var.nextStringOrNull();
                    break;
                case "online":
                    hVar.G = m3Var.nextBooleanOrNull();
                    break;
                case "battery_level":
                    hVar.E = m3Var.nextFloatOrNull();
                    break;
                case "model_id":
                    hVar.C = m3Var.nextStringOrNull();
                    break;
                case "screen_density":
                    hVar.T = m3Var.nextFloatOrNull();
                    break;
                case "screen_dpi":
                    hVar.U = m3Var.y();
                    break;
                case "free_memory":
                    hVar.K = m3Var.nextLongOrNull();
                    break;
                case "id":
                    hVar.X = m3Var.nextStringOrNull();
                    break;
                case "name":
                    hVar.x = m3Var.nextStringOrNull();
                    break;
                case "low_memory":
                    hVar.M = m3Var.nextBooleanOrNull();
                    break;
                case "archs":
                    List list = (List) m3Var.k0();
                    if (list == null) {
                        break;
                    } else {
                        String[] strArr = new String[list.size()];
                        list.toArray(strArr);
                        hVar.D = strArr;
                        break;
                    }
                    break;
                case "brand":
                    hVar.z = m3Var.nextStringOrNull();
                    break;
                case "model":
                    hVar.B = m3Var.nextStringOrNull();
                    break;
                case "cpu_description":
                    hVar.d0 = m3Var.nextStringOrNull();
                    break;
                case "processor_frequency":
                    hVar.c0 = m3Var.nextDoubleOrNull();
                    break;
                case "connection_type":
                    hVar.Z = m3Var.nextStringOrNull();
                    break;
                case "chipset":
                    hVar.e0 = m3Var.nextStringOrNull();
                    break;
                case "screen_width_pixels":
                    hVar.R = m3Var.y();
                    break;
                case "external_storage_size":
                    hVar.P = m3Var.nextLongOrNull();
                    break;
                case "storage_size":
                    hVar.N = m3Var.nextLongOrNull();
                    break;
                case "usable_memory":
                    hVar.L = m3Var.nextLongOrNull();
                    break;
                case "memory_size":
                    hVar.J = m3Var.nextLongOrNull();
                    break;
                case "charging":
                    hVar.F = m3Var.nextBooleanOrNull();
                    break;
                case "external_free_storage":
                    hVar.Q = m3Var.nextLongOrNull();
                    break;
                case "free_storage":
                    hVar.O = m3Var.nextLongOrNull();
                    break;
                case "screen_height_pixels":
                    hVar.S = m3Var.y();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    m3Var.A(iLogger, concurrentHashMap, strS);
                    break;
            }
        }
        hVar.f0 = concurrentHashMap;
        m3Var.j();
        return hVar;
    }

    public static k e(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        String strNextStringOrNull = null;
        String strNextStringOrNull2 = null;
        String strNextStringOrNull3 = null;
        w wVar = null;
        w wVar2 = null;
        String strNextStringOrNull4 = null;
        HashMap map = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            switch (strS) {
                case "associated_event_id":
                    wVar = new w(m3Var.nextString());
                    break;
                case "replay_id":
                    wVar2 = new w(m3Var.nextString());
                    break;
                case "url":
                    strNextStringOrNull4 = m3Var.nextStringOrNull();
                    break;
                case "name":
                    strNextStringOrNull3 = m3Var.nextStringOrNull();
                    break;
                case "contact_email":
                    strNextStringOrNull2 = m3Var.nextStringOrNull();
                    break;
                case "message":
                    strNextStringOrNull = m3Var.nextStringOrNull();
                    break;
                default:
                    if (map == null) {
                        map = new HashMap();
                    }
                    m3Var.A(iLogger, map, strS);
                    break;
            }
        }
        m3Var.j();
        if (strNextStringOrNull == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"message\"");
            iLogger.m(r5.ERROR, "Missing required field \"message\"", illegalStateException);
            throw illegalStateException;
        }
        k kVar = new k(strNextStringOrNull);
        kVar.y = strNextStringOrNull2;
        kVar.z = strNextStringOrNull3;
        kVar.A = wVar;
        kVar.B = wVar2;
        kVar.C = strNextStringOrNull4;
        kVar.D = map;
        return kVar;
    }

    public static m f(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        m mVar = new m();
        ConcurrentHashMap concurrentHashMap = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            switch (strS) {
                case "npot_support":
                    mVar.F = m3Var.nextStringOrNull();
                    break;
                case "vendor_id":
                    mVar.z = m3Var.nextStringOrNull();
                    break;
                case "multi_threaded_rendering":
                    mVar.D = m3Var.nextBooleanOrNull();
                    break;
                case "id":
                    mVar.y = m3Var.y();
                    break;
                case "name":
                    mVar.x = m3Var.nextStringOrNull();
                    break;
                case "vendor_name":
                    mVar.A = m3Var.nextStringOrNull();
                    break;
                case "version":
                    mVar.E = m3Var.nextStringOrNull();
                    break;
                case "api_type":
                    mVar.C = m3Var.nextStringOrNull();
                    break;
                case "memory_size":
                    mVar.B = m3Var.y();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    m3Var.A(iLogger, concurrentHashMap, strS);
                    break;
            }
        }
        mVar.G = concurrentHashMap;
        m3Var.j();
        return mVar;
    }

    public static q g(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        q qVar = new q();
        ConcurrentHashMap concurrentHashMap = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            switch (strS) {
                case "rooted":
                    qVar.C = m3Var.nextBooleanOrNull();
                    break;
                case "raw_description":
                    qVar.z = m3Var.nextStringOrNull();
                    break;
                case "name":
                    qVar.x = m3Var.nextStringOrNull();
                    break;
                case "build":
                    qVar.A = m3Var.nextStringOrNull();
                    break;
                case "version":
                    qVar.y = m3Var.nextStringOrNull();
                    break;
                case "kernel_version":
                    qVar.B = m3Var.nextStringOrNull();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    m3Var.A(iLogger, concurrentHashMap, strS);
                    break;
            }
        }
        qVar.D = concurrentHashMap;
        m3Var.j();
        return qVar;
    }

    public static IllegalStateException h(String str, ILogger iLogger) {
        String strJ = dr0.j("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(strJ);
        iLogger.m(r5.ERROR, strJ, illegalStateException);
        return illegalStateException;
    }

    public static IllegalStateException i(String str, ILogger iLogger) {
        String strJ = dr0.j("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(strJ);
        iLogger.m(r5.ERROR, strJ, illegalStateException);
        return illegalStateException;
    }

    public static IllegalStateException j(String str, ILogger iLogger) {
        String strJ = dr0.j("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(strJ);
        iLogger.m(r5.ERROR, strJ, illegalStateException);
        return illegalStateException;
    }

    public final Object a(m3 m3Var, ILogger iLogger) {
        Double dValueOf;
        int i = 7;
        int i2 = 3;
        int i3 = 1;
        Boolean boolNextBooleanOrNull = null;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                m3Var.l();
                Date dateY = null;
                HashMap map = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS = m3Var.S();
                    strS.getClass();
                    if (strS.equals("discarded_events")) {
                        arrayList.addAll(m3Var.p0(iLogger, new a(i3)));
                    } else if (strS.equals("timestamp")) {
                        dateY = m3Var.Y(iLogger);
                    } else {
                        if (map == null) {
                            map = new HashMap();
                        }
                        m3Var.A(iLogger, map, strS);
                    }
                }
                m3Var.j();
                if (dateY == null) {
                    throw h("timestamp", iLogger);
                }
                if (arrayList.isEmpty()) {
                    throw h("discarded_events", iLogger);
                }
                b bVar = new b(dateY, arrayList);
                bVar.z = map;
                return bVar;
            case 1:
                m3Var.l();
                String strNextStringOrNull = null;
                String strNextStringOrNull2 = null;
                Long lNextLongOrNull = null;
                HashMap map2 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS2 = m3Var.S();
                    strS2.getClass();
                    switch (strS2) {
                        case "quantity":
                            lNextLongOrNull = m3Var.nextLongOrNull();
                            break;
                        case "reason":
                            strNextStringOrNull = m3Var.nextStringOrNull();
                            break;
                        case "category":
                            strNextStringOrNull2 = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (map2 == null) {
                                map2 = new HashMap();
                            }
                            m3Var.A(iLogger, map2, strS2);
                            break;
                    }
                }
                m3Var.j();
                if (strNextStringOrNull == null) {
                    throw i("reason", iLogger);
                }
                if (strNextStringOrNull2 == null) {
                    throw i("category", iLogger);
                }
                if (lNextLongOrNull == null) {
                    throw i("quantity", iLogger);
                }
                e eVar = new e(strNextStringOrNull, strNextStringOrNull2, lNextLongOrNull);
                eVar.A = map2;
                return eVar;
            case 2:
                m3Var.l();
                io.sentry.profilemeasurements.a aVar = new io.sentry.profilemeasurements.a("unknown", new ArrayList());
                ConcurrentHashMap concurrentHashMap = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS3 = m3Var.S();
                    strS3.getClass();
                    if (strS3.equals("values")) {
                        ArrayList arrayListP0 = m3Var.p0(iLogger, new a(i2));
                        if (arrayListP0 != null) {
                            aVar.z = arrayListP0;
                        }
                    } else if (strS3.equals("unit")) {
                        String strNextStringOrNull3 = m3Var.nextStringOrNull();
                        if (strNextStringOrNull3 != null) {
                            aVar.y = strNextStringOrNull3;
                        }
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        m3Var.A(iLogger, concurrentHashMap, strS3);
                    }
                }
                aVar.x = concurrentHashMap;
                m3Var.j();
                return aVar;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                m3Var.l();
                io.sentry.profilemeasurements.b bVar2 = new io.sentry.profilemeasurements.b(0L, 0, 0L);
                ConcurrentHashMap concurrentHashMap2 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS4 = m3Var.S();
                    strS4.getClass();
                    switch (strS4) {
                        case "elapsed_since_start_ns":
                            String strNextStringOrNull4 = m3Var.nextStringOrNull();
                            if (strNextStringOrNull4 != null) {
                                bVar2.z = strNextStringOrNull4;
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "timestamp":
                            try {
                                dValueOf = m3Var.nextDoubleOrNull();
                                break;
                            } catch (NumberFormatException unused) {
                                Date dateY2 = m3Var.Y(iLogger);
                                dValueOf = dateY2 != null ? Double.valueOf(dateY2.getTime() / 1000.0d) : null;
                            }
                            if (dValueOf != null) {
                                bVar2.y = dValueOf.doubleValue();
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "value":
                            Double dNextDoubleOrNull = m3Var.nextDoubleOrNull();
                            if (dNextDoubleOrNull != null) {
                                bVar2.A = dNextDoubleOrNull.doubleValue();
                                break;
                            } else {
                                break;
                            }
                            break;
                        default:
                            if (concurrentHashMap2 == null) {
                                concurrentHashMap2 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap2, strS4);
                            break;
                    }
                }
                bVar2.x = concurrentHashMap2;
                m3Var.j();
                return bVar2;
            case 4:
                return b(m3Var, iLogger);
            case 5:
                m3Var.l();
                io.sentry.protocol.d dVar = new io.sentry.protocol.d();
                ConcurrentHashMap concurrentHashMap3 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS5 = m3Var.S();
                    strS5.getClass();
                    if (strS5.equals("name")) {
                        dVar.x = m3Var.nextStringOrNull();
                    } else if (strS5.equals("version")) {
                        dVar.y = m3Var.nextStringOrNull();
                    } else {
                        if (concurrentHashMap3 == null) {
                            concurrentHashMap3 = new ConcurrentHashMap();
                        }
                        m3Var.A(iLogger, concurrentHashMap3, strS5);
                    }
                }
                dVar.z = concurrentHashMap3;
                m3Var.j();
                return dVar;
            case 6:
                return c(m3Var, iLogger);
            case 7:
                DebugImage debugImage = new DebugImage();
                m3Var.l();
                AbstractMap map3 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS6 = m3Var.S();
                    strS6.getClass();
                    switch (strS6) {
                        case "debug_file":
                            debugImage.debugFile = m3Var.nextStringOrNull();
                            break;
                        case "image_addr":
                            debugImage.imageAddr = m3Var.nextStringOrNull();
                            break;
                        case "image_size":
                            debugImage.imageSize = m3Var.nextLongOrNull();
                            break;
                        case "code_file":
                            debugImage.codeFile = m3Var.nextStringOrNull();
                            break;
                        case "arch":
                            debugImage.arch = m3Var.nextStringOrNull();
                            break;
                        case "type":
                            debugImage.type = m3Var.nextStringOrNull();
                            break;
                        case "uuid":
                            debugImage.uuid = m3Var.nextStringOrNull();
                            break;
                        case "debug_id":
                            debugImage.debugId = m3Var.nextStringOrNull();
                            break;
                        case "code_id":
                            debugImage.codeId = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (map3 == null) {
                                map3 = new HashMap();
                            }
                            m3Var.A(iLogger, map3, strS6);
                            break;
                    }
                }
                m3Var.j();
                debugImage.setUnknown(map3);
                return debugImage;
            case 8:
                io.sentry.protocol.f fVar = new io.sentry.protocol.f();
                m3Var.l();
                HashMap map4 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS7 = m3Var.S();
                    strS7.getClass();
                    if (strS7.equals("images")) {
                        fVar.y = m3Var.p0(iLogger, new a(i));
                    } else if (strS7.equals("sdk_info")) {
                        fVar.x = (t) m3Var.h0(iLogger, new a(20));
                    } else {
                        if (map4 == null) {
                            map4 = new HashMap();
                        }
                        m3Var.A(iLogger, map4, strS7);
                    }
                }
                m3Var.j();
                fVar.z = map4;
                return fVar;
            case 9:
                return d(m3Var, iLogger);
            case 10:
                return g.valueOf(m3Var.nextString().toUpperCase(Locale.ROOT));
            case 11:
                m3Var.l();
                String strNextStringOrNull5 = null;
                ConcurrentHashMap concurrentHashMap4 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS8 = m3Var.S();
                    strS8.getClass();
                    if (strS8.equals("result")) {
                        boolNextBooleanOrNull = m3Var.nextBooleanOrNull();
                    } else if (strS8.equals("flag")) {
                        strNextStringOrNull5 = m3Var.nextStringOrNull();
                    } else {
                        if (concurrentHashMap4 == null) {
                            concurrentHashMap4 = new ConcurrentHashMap();
                        }
                        m3Var.A(iLogger, concurrentHashMap4, strS8);
                    }
                }
                if (strNextStringOrNull5 == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"flag\"");
                    iLogger.m(r5.ERROR, "Missing required field \"flag\"", illegalStateException);
                    throw illegalStateException;
                }
                if (boolNextBooleanOrNull == null) {
                    IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"result\"");
                    iLogger.m(r5.ERROR, "Missing required field \"result\"", illegalStateException2);
                    throw illegalStateException2;
                }
                i iVar = new i(strNextStringOrNull5, boolNextBooleanOrNull.booleanValue());
                iVar.z = concurrentHashMap4;
                m3Var.j();
                return iVar;
            case 12:
                return e(m3Var, iLogger);
            case 13:
                m3Var.l();
                l lVar = new l();
                ConcurrentHashMap concurrentHashMap5 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS9 = m3Var.S();
                    strS9.getClass();
                    switch (strS9) {
                        case "region":
                            lVar.z = m3Var.nextStringOrNull();
                            break;
                        case "city":
                            lVar.x = m3Var.nextStringOrNull();
                            break;
                        case "country_code":
                            lVar.y = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (concurrentHashMap5 == null) {
                                concurrentHashMap5 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap5, strS9);
                            break;
                    }
                }
                lVar.A = concurrentHashMap5;
                m3Var.j();
                return lVar;
            case 14:
                return f(m3Var, iLogger);
            case 15:
                m3Var.l();
                Number number = null;
                String strNextStringOrNull6 = null;
                AbstractMap concurrentHashMap6 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS10 = m3Var.S();
                    strS10.getClass();
                    if (strS10.equals("unit")) {
                        strNextStringOrNull6 = m3Var.nextStringOrNull();
                    } else if (strS10.equals("value")) {
                        number = (Number) m3Var.k0();
                    } else {
                        if (concurrentHashMap6 == null) {
                            concurrentHashMap6 = new ConcurrentHashMap();
                        }
                        m3Var.A(iLogger, concurrentHashMap6, strS10);
                    }
                }
                m3Var.j();
                if (number != null) {
                    n nVar = new n(number, strNextStringOrNull6);
                    nVar.A = concurrentHashMap6;
                    return nVar;
                }
                IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"value\"");
                iLogger.m(r5.ERROR, "Missing required field \"value\"", illegalStateException3);
                throw illegalStateException3;
            case 16:
                o oVar = new o();
                m3Var.l();
                HashMap map5 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS11 = m3Var.S();
                    strS11.getClass();
                    switch (strS11) {
                        case "description":
                            oVar.y = m3Var.nextStringOrNull();
                            break;
                        case "exception_id":
                            oVar.E = m3Var.y();
                            break;
                        case "data":
                            oVar.C = io.sentry.util.c.p((Map) m3Var.k0());
                            break;
                        case "meta":
                            oVar.B = io.sentry.util.c.p((Map) m3Var.k0());
                            break;
                        case "type":
                            oVar.x = m3Var.nextStringOrNull();
                            break;
                        case "handled":
                            oVar.A = m3Var.nextBooleanOrNull();
                            break;
                        case "synthetic":
                            oVar.D = m3Var.nextBooleanOrNull();
                            break;
                        case "is_exception_group":
                            oVar.G = m3Var.nextBooleanOrNull();
                            break;
                        case "help_link":
                            oVar.z = m3Var.nextStringOrNull();
                            break;
                        case "parent_id":
                            oVar.F = m3Var.y();
                            break;
                        default:
                            if (map5 == null) {
                                map5 = new HashMap();
                            }
                            m3Var.A(iLogger, map5, strS11);
                            break;
                    }
                }
                m3Var.j();
                oVar.H = map5;
                return oVar;
            case 17:
                m3Var.l();
                p pVar = new p();
                ConcurrentHashMap concurrentHashMap7 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS12 = m3Var.S();
                    strS12.getClass();
                    switch (strS12) {
                        case "params":
                            List list = (List) m3Var.k0();
                            if (list != null) {
                                pVar.z = list;
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "message":
                            pVar.y = m3Var.nextStringOrNull();
                            break;
                        case "formatted":
                            pVar.x = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (concurrentHashMap7 == null) {
                                concurrentHashMap7 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap7, strS12);
                            break;
                    }
                }
                pVar.A = concurrentHashMap7;
                m3Var.j();
                return pVar;
            case 18:
                return g(m3Var, iLogger);
            case 19:
                m3Var.l();
                r rVar = new r();
                ConcurrentHashMap concurrentHashMap8 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS13 = m3Var.S();
                    strS13.getClass();
                    switch (strS13) {
                        case "fragment":
                            rVar.G = m3Var.nextStringOrNull();
                            break;
                        case "method":
                            rVar.y = m3Var.nextStringOrNull();
                            break;
                        case "env":
                            Map map6 = (Map) m3Var.k0();
                            if (map6 != null) {
                                rVar.D = io.sentry.util.c.p(map6);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "url":
                            rVar.x = m3Var.nextStringOrNull();
                            break;
                        case "data":
                            rVar.A = m3Var.k0();
                            break;
                        case "other":
                            Map map7 = (Map) m3Var.k0();
                            if (map7 != null) {
                                rVar.F = io.sentry.util.c.p(map7);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "headers":
                            Map map8 = (Map) m3Var.k0();
                            if (map8 != null) {
                                rVar.C = io.sentry.util.c.p(map8);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "cookies":
                            rVar.B = m3Var.nextStringOrNull();
                            break;
                        case "body_size":
                            rVar.E = m3Var.nextLongOrNull();
                            break;
                        case "query_string":
                            rVar.z = m3Var.nextStringOrNull();
                            break;
                        case "api_target":
                            rVar.H = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (concurrentHashMap8 == null) {
                                concurrentHashMap8 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap8, strS13);
                            break;
                    }
                }
                rVar.I = concurrentHashMap8;
                m3Var.j();
                return rVar;
            case 20:
                t tVar = new t();
                m3Var.l();
                HashMap map9 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS14 = m3Var.S();
                    strS14.getClass();
                    switch (strS14) {
                        case "sdk_name":
                            tVar.x = m3Var.nextStringOrNull();
                            break;
                        case "version_patchlevel":
                            tVar.A = m3Var.y();
                            break;
                        case "version_major":
                            tVar.y = m3Var.y();
                            break;
                        case "version_minor":
                            tVar.z = m3Var.y();
                            break;
                        default:
                            if (map9 == null) {
                                map9 = new HashMap();
                            }
                            m3Var.A(iLogger, map9, strS14);
                            break;
                    }
                }
                m3Var.j();
                tVar.B = map9;
                return tVar;
            case 21:
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                m3Var.l();
                String strNextString = null;
                String strNextString2 = null;
                HashMap map10 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS15 = m3Var.S();
                    strS15.getClass();
                    switch (strS15) {
                        case "name":
                            strNextString = m3Var.nextString();
                            break;
                        case "version":
                            strNextString2 = m3Var.nextString();
                            break;
                        case "packages":
                            ArrayList arrayListP1 = m3Var.p0(iLogger, new a(24));
                            if (arrayListP1 != null) {
                                arrayList2.addAll(arrayListP1);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "integrations":
                            List list2 = (List) m3Var.k0();
                            if (list2 != null) {
                                arrayList3.addAll(list2);
                                break;
                            } else {
                                break;
                            }
                            break;
                        default:
                            if (map10 == null) {
                                map10 = new HashMap();
                            }
                            m3Var.A(iLogger, map10, strS15);
                            break;
                    }
                }
                m3Var.j();
                if (strNextString == null) {
                    IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"name\"");
                    iLogger.m(r5.ERROR, "Missing required field \"name\"", illegalStateException4);
                    throw illegalStateException4;
                }
                if (strNextString2 == null) {
                    IllegalStateException illegalStateException5 = new IllegalStateException("Missing required field \"version\"");
                    iLogger.m(r5.ERROR, "Missing required field \"version\"", illegalStateException5);
                    throw illegalStateException5;
                }
                u uVar = new u(strNextString, strNextString2);
                uVar.z = new CopyOnWriteArraySet(arrayList2);
                uVar.A = new CopyOnWriteArraySet(arrayList3);
                uVar.B = map10;
                return uVar;
            case 22:
                v vVar = new v();
                m3Var.l();
                HashMap map11 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS16 = m3Var.S();
                    strS16.getClass();
                    switch (strS16) {
                        case "thread_id":
                            vVar.A = m3Var.nextLongOrNull();
                            break;
                        case "module":
                            vVar.z = m3Var.nextStringOrNull();
                            break;
                        case "type":
                            vVar.x = m3Var.nextStringOrNull();
                            break;
                        case "value":
                            vVar.y = m3Var.nextStringOrNull();
                            break;
                        case "mechanism":
                            vVar.C = (o) m3Var.h0(iLogger, new a(16));
                            break;
                        case "stacktrace":
                            vVar.B = (c0) m3Var.h0(iLogger, new a(28));
                            break;
                        default:
                            if (map11 == null) {
                                map11 = new HashMap();
                            }
                            m3Var.A(iLogger, map11, strS16);
                            break;
                    }
                }
                m3Var.j();
                vVar.D = map11;
                return vVar;
            case 23:
                return new w(m3Var.nextString());
            case 24:
                m3Var.l();
                String strNextString3 = null;
                String strNextString4 = null;
                HashMap map12 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS17 = m3Var.S();
                    strS17.getClass();
                    if (strS17.equals("name")) {
                        strNextString3 = m3Var.nextString();
                    } else if (strS17.equals("version")) {
                        strNextString4 = m3Var.nextString();
                    } else {
                        if (map12 == null) {
                            map12 = new HashMap();
                        }
                        m3Var.A(iLogger, map12, strS17);
                    }
                }
                m3Var.j();
                if (strNextString3 == null) {
                    IllegalStateException illegalStateException6 = new IllegalStateException("Missing required field \"name\"");
                    iLogger.m(r5.ERROR, "Missing required field \"name\"", illegalStateException6);
                    throw illegalStateException6;
                }
                if (strNextString4 != null) {
                    x xVar = new x(strNextString3, strNextString4);
                    xVar.z = map12;
                    return xVar;
                }
                IllegalStateException illegalStateException7 = new IllegalStateException("Missing required field \"version\"");
                iLogger.m(r5.ERROR, "Missing required field \"version\"", illegalStateException7);
                throw illegalStateException7;
            case 25:
                m3Var.l();
                y yVar = new y();
                ConcurrentHashMap concurrentHashMap9 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS18 = m3Var.S();
                    strS18.getClass();
                    switch (strS18) {
                        case "raw_description":
                            yVar.z = m3Var.nextStringOrNull();
                            break;
                        case "name":
                            yVar.x = m3Var.nextStringOrNull();
                            break;
                        case "version":
                            yVar.y = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (concurrentHashMap9 == null) {
                                concurrentHashMap9 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap9, strS18);
                            break;
                    }
                }
                yVar.A = concurrentHashMap9;
                m3Var.j();
                return yVar;
            case 26:
                m3Var.l();
                ConcurrentHashMap concurrentHashMap10 = null;
                Map map13 = null;
                HashMap map14 = null;
                Double dValueOf2 = null;
                Double dValueOf3 = null;
                w wVar = null;
                h7 h7Var = null;
                h7 h7Var2 = null;
                String strNextStringOrNull7 = null;
                String strNextStringOrNull8 = null;
                j7 j7Var = null;
                String strNextStringOrNull9 = null;
                Map map15 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS19 = m3Var.S();
                    strS19.getClass();
                    switch (strS19) {
                        case "span_id":
                            h7Var = new h7(m3Var.nextString());
                            break;
                        case "parent_span_id":
                            h7Var2 = (h7) m3Var.h0(iLogger, new io.sentry.f(23));
                            break;
                        case "description":
                            strNextStringOrNull8 = m3Var.nextStringOrNull();
                            break;
                        case "start_timestamp":
                            try {
                                dValueOf2 = m3Var.nextDoubleOrNull();
                                break;
                            } catch (NumberFormatException unused2) {
                                Date dateY3 = m3Var.Y(iLogger);
                                dValueOf2 = dateY3 == null ? null : Double.valueOf(dateY3.getTime() / 1000.0d);
                                break;
                            }
                            break;
                        case "origin":
                            strNextStringOrNull9 = m3Var.nextStringOrNull();
                            break;
                        case "status":
                            j7Var = (j7) m3Var.h0(iLogger, new io.sentry.f(24));
                            break;
                        case "measurements":
                            map14 = m3Var.M(iLogger, new a(15));
                            break;
                        case "op":
                            strNextStringOrNull7 = m3Var.nextStringOrNull();
                            break;
                        case "data":
                            map15 = (Map) m3Var.k0();
                            break;
                        case "tags":
                            map13 = (Map) m3Var.k0();
                            break;
                        case "timestamp":
                            try {
                                dValueOf3 = m3Var.nextDoubleOrNull();
                                break;
                            } catch (NumberFormatException unused3) {
                                Date dateY4 = m3Var.Y(iLogger);
                                dValueOf3 = dateY4 == null ? null : Double.valueOf(dateY4.getTime() / 1000.0d);
                                break;
                            }
                            break;
                        case "trace_id":
                            wVar = new w(m3Var.nextString());
                            break;
                        default:
                            if (concurrentHashMap10 == null) {
                                concurrentHashMap10 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap10, strS19);
                            break;
                    }
                }
                if (dValueOf2 == null) {
                    throw j("start_timestamp", iLogger);
                }
                if (wVar == null) {
                    throw j("trace_id", iLogger);
                }
                if (h7Var == null) {
                    throw j("span_id", iLogger);
                }
                if (strNextStringOrNull7 == null) {
                    throw j("op", iLogger);
                }
                if (map13 == null) {
                    map13 = new HashMap();
                }
                Map map16 = map13;
                if (map14 == null) {
                    map14 = new HashMap();
                }
                z zVar = new z(dValueOf2, dValueOf3, wVar, h7Var, h7Var2, strNextStringOrNull7, strNextStringOrNull8, j7Var, strNextStringOrNull9, map16, map14, map15);
                zVar.J = concurrentHashMap10;
                m3Var.j();
                return zVar;
            case 27:
                a0 a0Var = new a0();
                m3Var.l();
                ConcurrentHashMap concurrentHashMap11 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS20 = m3Var.S();
                    strS20.getClass();
                    switch (strS20) {
                        case "post_context":
                            a0Var.y = (List) m3Var.k0();
                            break;
                        case "image_addr":
                            a0Var.L = m3Var.nextStringOrNull();
                            break;
                        case "in_app":
                            a0Var.H = m3Var.nextBooleanOrNull();
                            break;
                        case "raw_function":
                            a0Var.R = m3Var.nextStringOrNull();
                            break;
                        case "lineno":
                            a0Var.D = m3Var.y();
                            break;
                        case "module":
                            a0Var.C = m3Var.nextStringOrNull();
                            break;
                        case "native":
                            a0Var.J = m3Var.nextBooleanOrNull();
                            break;
                        case "symbol":
                            a0Var.P = m3Var.nextStringOrNull();
                            break;
                        case "package":
                            a0Var.I = m3Var.nextStringOrNull();
                            break;
                        case "filename":
                            a0Var.A = m3Var.nextStringOrNull();
                            break;
                        case "symbol_addr":
                            a0Var.M = m3Var.nextStringOrNull();
                            break;
                        case "lock":
                            a0Var.S = (s5) m3Var.h0(iLogger, new io.sentry.f(12));
                            break;
                        case "vars":
                            a0Var.z = (Map) m3Var.k0();
                            break;
                        case "colno":
                            a0Var.E = m3Var.y();
                            break;
                        case "instruction_addr":
                            a0Var.N = m3Var.nextStringOrNull();
                            break;
                        case "pre_context":
                            a0Var.x = (List) m3Var.k0();
                            break;
                        case "addr_mode":
                            a0Var.O = m3Var.nextStringOrNull();
                            break;
                        case "context_line":
                            a0Var.G = m3Var.nextStringOrNull();
                            break;
                        case "function":
                            a0Var.B = m3Var.nextStringOrNull();
                            break;
                        case "abs_path":
                            a0Var.F = m3Var.nextStringOrNull();
                            break;
                        case "platform":
                            a0Var.K = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (concurrentHashMap11 == null) {
                                concurrentHashMap11 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap11, strS20);
                            break;
                    }
                }
                a0Var.Q = concurrentHashMap11;
                m3Var.j();
                return a0Var;
            case 28:
                c0 c0Var = new c0();
                m3Var.l();
                ConcurrentHashMap concurrentHashMap12 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS21 = m3Var.S();
                    strS21.getClass();
                    switch (strS21) {
                        case "frames":
                            c0Var.x = m3Var.p0(iLogger, new a(27));
                            break;
                        case "instruction_addr_adjustment":
                            c0Var.A = (b0) m3Var.h0(iLogger, new a(29));
                            break;
                        case "registers":
                            c0Var.y = io.sentry.util.c.p((Map) m3Var.k0());
                            break;
                        case "snapshot":
                            c0Var.z = m3Var.nextBooleanOrNull();
                            break;
                        default:
                            if (concurrentHashMap12 == null) {
                                concurrentHashMap12 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap12, strS21);
                            break;
                    }
                }
                c0Var.B = concurrentHashMap12;
                m3Var.j();
                return c0Var;
            default:
                return b0.valueOf(m3Var.nextString().toUpperCase(Locale.ROOT));
        }
    }
}
