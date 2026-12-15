package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.m3;
import io.sentry.r5;
import io.sentry.u5;
import io.sentry.y1;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d0 implements y1 {
    public final /* synthetic */ int a;

    public /* synthetic */ d0(int i) {
        this.a = i;
    }

    public static i0 b(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        i0 i0Var = new i0();
        ConcurrentHashMap concurrentHashMap = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            switch (strS) {
                case "username":
                    i0Var.z = m3Var.nextStringOrNull();
                    break;
                case "id":
                    i0Var.y = m3Var.nextStringOrNull();
                    break;
                case "geo":
                    m3Var.l();
                    l lVar = new l();
                    ConcurrentHashMap concurrentHashMap2 = null;
                    while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String strS2 = m3Var.S();
                        strS2.getClass();
                        switch (strS2) {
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
                                if (concurrentHashMap2 == null) {
                                    concurrentHashMap2 = new ConcurrentHashMap();
                                }
                                m3Var.A(iLogger, concurrentHashMap2, strS2);
                                break;
                        }
                    }
                    lVar.A = concurrentHashMap2;
                    m3Var.j();
                    i0Var.C = lVar;
                    break;
                case "data":
                    i0Var.D = io.sentry.util.c.p((Map) m3Var.k0());
                    break;
                case "name":
                    i0Var.B = m3Var.nextStringOrNull();
                    break;
                case "email":
                    i0Var.x = m3Var.nextStringOrNull();
                    break;
                case "ip_address":
                    i0Var.A = m3Var.nextStringOrNull();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    m3Var.A(iLogger, concurrentHashMap, strS);
                    break;
            }
        }
        i0Var.E = concurrentHashMap;
        m3Var.j();
        return i0Var;
    }

    public static io.sentry.rrweb.a c(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        io.sentry.rrweb.a aVar = new io.sentry.rrweb.a();
        HashMap map = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            if (strS.equals("data")) {
                m3Var.l();
                ConcurrentHashMap concurrentHashMap = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS2 = m3Var.S();
                    strS2.getClass();
                    if (strS2.equals("payload")) {
                        m3Var.l();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            String strS3 = m3Var.S();
                            strS3.getClass();
                            switch (strS3) {
                                case "data":
                                    ConcurrentHashMap concurrentHashMapP = io.sentry.util.c.p((Map) m3Var.k0());
                                    if (concurrentHashMapP == null) {
                                        break;
                                    } else {
                                        aVar.F = concurrentHashMapP;
                                        break;
                                    }
                                    break;
                                case "type":
                                    aVar.B = m3Var.nextStringOrNull();
                                    break;
                                case "category":
                                    aVar.C = m3Var.nextStringOrNull();
                                    break;
                                case "timestamp":
                                    aVar.A = m3Var.nextDouble();
                                    break;
                                case "level":
                                    try {
                                        aVar.E = r5.valueOf(m3Var.nextString().toUpperCase(Locale.ROOT));
                                        break;
                                    } catch (Exception e) {
                                        iLogger.k(r5.DEBUG, e, "Error when deserializing SentryLevel", new Object[0]);
                                        break;
                                    }
                                    break;
                                case "message":
                                    aVar.D = m3Var.nextStringOrNull();
                                    break;
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    m3Var.A(iLogger, concurrentHashMap2, strS3);
                                    break;
                            }
                        }
                        aVar.H = concurrentHashMap2;
                        m3Var.j();
                    } else if (strS2.equals("tag")) {
                        String strNextStringOrNull = m3Var.nextStringOrNull();
                        if (strNextStringOrNull == null) {
                            strNextStringOrNull = "";
                        }
                        aVar.z = strNextStringOrNull;
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        m3Var.A(iLogger, concurrentHashMap, strS2);
                    }
                }
                aVar.I = concurrentHashMap;
                m3Var.j();
            } else if (strS.equals("type")) {
                io.sentry.rrweb.c cVar = (io.sentry.rrweb.c) m3Var.h0(iLogger, new d0(10));
                io.sentry.util.c.s(cVar, "");
                aVar.x = cVar;
            } else if (strS.equals("timestamp")) {
                aVar.y = m3Var.nextLong();
            } else {
                if (map == null) {
                    map = new HashMap();
                }
                m3Var.A(iLogger, map, strS);
            }
        }
        aVar.G = map;
        m3Var.j();
        return aVar;
    }

    public static io.sentry.rrweb.g d(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        io.sentry.rrweb.g gVar = new io.sentry.rrweb.g();
        HashMap map = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            if (strS.equals("data")) {
                m3Var.l();
                HashMap map2 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS2 = m3Var.S();
                    strS2.getClass();
                    switch (strS2) {
                        case "x":
                            gVar.C = m3Var.nextFloat();
                            break;
                        case "y":
                            gVar.D = m3Var.nextFloat();
                            break;
                        case "id":
                            gVar.B = m3Var.nextInt();
                            break;
                        case "type":
                            gVar.A = (io.sentry.rrweb.f) m3Var.h0(iLogger, new d0(13));
                            break;
                        case "pointerType":
                            gVar.E = m3Var.nextInt();
                            break;
                        case "pointerId":
                            gVar.F = m3Var.nextInt();
                            break;
                        default:
                            if (!strS2.equals("source")) {
                                if (map2 == null) {
                                    map2 = new HashMap();
                                }
                                m3Var.A(iLogger, map2, strS2);
                                break;
                            } else {
                                io.sentry.rrweb.d dVar = (io.sentry.rrweb.d) m3Var.h0(iLogger, new d0(11));
                                io.sentry.util.c.s(dVar, "");
                                gVar.z = dVar;
                                break;
                            }
                            break;
                    }
                }
                gVar.H = map2;
                m3Var.j();
            } else if (strS.equals("type")) {
                io.sentry.rrweb.c cVar = (io.sentry.rrweb.c) m3Var.h0(iLogger, new d0(10));
                io.sentry.util.c.s(cVar, "");
                gVar.x = cVar;
            } else if (strS.equals("timestamp")) {
                gVar.y = m3Var.nextLong();
            } else {
                if (map == null) {
                    map = new HashMap();
                }
                m3Var.A(iLogger, map, strS);
            }
        }
        gVar.G = map;
        m3Var.j();
        return gVar;
    }

    public static io.sentry.rrweb.i e(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        io.sentry.rrweb.i iVar = new io.sentry.rrweb.i();
        HashMap map = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            if (strS.equals("data")) {
                m3Var.l();
                HashMap map2 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS2 = m3Var.S();
                    strS2.getClass();
                    if (strS2.equals("pointerId")) {
                        iVar.A = m3Var.nextInt();
                    } else if (strS2.equals("positions")) {
                        iVar.B = m3Var.p0(iLogger, new d0(15));
                    } else if (strS2.equals("source")) {
                        io.sentry.rrweb.d dVar = (io.sentry.rrweb.d) m3Var.h0(iLogger, new d0(11));
                        io.sentry.util.c.s(dVar, "");
                        iVar.z = dVar;
                    } else {
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        m3Var.A(iLogger, map2, strS2);
                    }
                }
                iVar.D = map2;
                m3Var.j();
            } else if (strS.equals("type")) {
                io.sentry.rrweb.c cVar = (io.sentry.rrweb.c) m3Var.h0(iLogger, new d0(10));
                io.sentry.util.c.s(cVar, "");
                iVar.x = cVar;
            } else if (strS.equals("timestamp")) {
                iVar.y = m3Var.nextLong();
            } else {
                if (map == null) {
                    map = new HashMap();
                }
                m3Var.A(iLogger, map, strS);
            }
        }
        iVar.C = map;
        m3Var.j();
        return iVar;
    }

    public static io.sentry.rrweb.j f(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        io.sentry.rrweb.j jVar = new io.sentry.rrweb.j();
        HashMap map = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            if (strS.equals("data")) {
                m3Var.l();
                AbstractMap concurrentHashMap = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS2 = m3Var.S();
                    strS2.getClass();
                    switch (strS2) {
                        case "height":
                            Integer numY = m3Var.y();
                            jVar.A = numY != null ? numY.intValue() : 0;
                            break;
                        case "href":
                            String strNextStringOrNull = m3Var.nextStringOrNull();
                            if (strNextStringOrNull == null) {
                                strNextStringOrNull = "";
                            }
                            jVar.z = strNextStringOrNull;
                            break;
                        case "width":
                            Integer numY2 = m3Var.y();
                            jVar.B = numY2 != null ? numY2.intValue() : 0;
                            break;
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap, strS2);
                            break;
                    }
                }
                m3Var.j();
            } else if (strS.equals("type")) {
                io.sentry.rrweb.c cVar = (io.sentry.rrweb.c) m3Var.h0(iLogger, new d0(10));
                io.sentry.util.c.s(cVar, "");
                jVar.x = cVar;
            } else if (strS.equals("timestamp")) {
                jVar.y = m3Var.nextLong();
            } else {
                if (map == null) {
                    map = new HashMap();
                }
                m3Var.A(iLogger, map, strS);
            }
        }
        jVar.C = map;
        m3Var.j();
        return jVar;
    }

    public static io.sentry.rrweb.l g(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        io.sentry.rrweb.l lVar = new io.sentry.rrweb.l();
        HashMap map = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            if (strS.equals("data")) {
                m3Var.l();
                ConcurrentHashMap concurrentHashMap = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS2 = m3Var.S();
                    strS2.getClass();
                    if (strS2.equals("payload")) {
                        m3Var.l();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            String strS3 = m3Var.S();
                            strS3.getClass();
                            switch (strS3) {
                                case "description":
                                    lVar.B = m3Var.nextStringOrNull();
                                    break;
                                case "endTimestamp":
                                    lVar.D = m3Var.nextDouble();
                                    break;
                                case "startTimestamp":
                                    lVar.C = m3Var.nextDouble();
                                    break;
                                case "op":
                                    lVar.A = m3Var.nextStringOrNull();
                                    break;
                                case "data":
                                    ConcurrentHashMap concurrentHashMapP = io.sentry.util.c.p((Map) m3Var.k0());
                                    if (concurrentHashMapP == null) {
                                        break;
                                    } else {
                                        lVar.E = concurrentHashMapP;
                                        break;
                                    }
                                    break;
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    m3Var.A(iLogger, concurrentHashMap2, strS3);
                                    break;
                            }
                        }
                        lVar.G = concurrentHashMap2;
                        m3Var.j();
                    } else if (strS2.equals("tag")) {
                        String strNextStringOrNull = m3Var.nextStringOrNull();
                        if (strNextStringOrNull == null) {
                            strNextStringOrNull = "";
                        }
                        lVar.z = strNextStringOrNull;
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        m3Var.A(iLogger, concurrentHashMap, strS2);
                    }
                }
                lVar.H = concurrentHashMap;
                m3Var.j();
            } else if (strS.equals("type")) {
                io.sentry.rrweb.c cVar = (io.sentry.rrweb.c) m3Var.h0(iLogger, new d0(10));
                io.sentry.util.c.s(cVar, "");
                lVar.x = cVar;
            } else if (strS.equals("timestamp")) {
                lVar.y = m3Var.nextLong();
            } else {
                if (map == null) {
                    map = new HashMap();
                }
                m3Var.A(iLogger, map, strS);
            }
        }
        lVar.F = map;
        m3Var.j();
        return lVar;
    }

    public static io.sentry.rrweb.m h(m3 m3Var, ILogger iLogger) {
        m3Var.l();
        io.sentry.rrweb.m mVar = new io.sentry.rrweb.m();
        HashMap map = null;
        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String strS = m3Var.S();
            strS.getClass();
            int i = 10;
            if (strS.equals("data")) {
                m3Var.l();
                ConcurrentHashMap concurrentHashMap = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS2 = m3Var.S();
                    strS2.getClass();
                    if (strS2.equals("payload")) {
                        m3Var.l();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            String strS3 = m3Var.S();
                            strS3.getClass();
                            switch (strS3) {
                                case "duration":
                                    mVar.C = m3Var.nextLong();
                                    break;
                                case "segmentId":
                                    mVar.A = m3Var.nextInt();
                                    break;
                                case "height":
                                    Integer numY = m3Var.y();
                                    mVar.F = numY != null ? numY.intValue() : 0;
                                    break;
                                case "container":
                                    String strNextStringOrNull = m3Var.nextStringOrNull();
                                    if (strNextStringOrNull == null) {
                                        strNextStringOrNull = "";
                                    }
                                    mVar.E = strNextStringOrNull;
                                    break;
                                case "frameCount":
                                    Integer numY2 = m3Var.y();
                                    mVar.H = numY2 != null ? numY2.intValue() : 0;
                                    break;
                                case "top":
                                    Integer numY3 = m3Var.y();
                                    mVar.L = numY3 != null ? numY3.intValue() : 0;
                                    break;
                                case "left":
                                    Integer numY4 = m3Var.y();
                                    mVar.K = numY4 != null ? numY4.intValue() : 0;
                                    break;
                                case "size":
                                    Long lNextLongOrNull = m3Var.nextLongOrNull();
                                    mVar.B = lNextLongOrNull == null ? 0L : lNextLongOrNull.longValue();
                                    break;
                                case "width":
                                    Integer numY5 = m3Var.y();
                                    mVar.G = numY5 != null ? numY5.intValue() : 0;
                                    break;
                                case "frameRate":
                                    Integer numY6 = m3Var.y();
                                    mVar.J = numY6 != null ? numY6.intValue() : 0;
                                    break;
                                case "encoding":
                                    String strNextStringOrNull2 = m3Var.nextStringOrNull();
                                    if (strNextStringOrNull2 == null) {
                                        strNextStringOrNull2 = "";
                                    }
                                    mVar.D = strNextStringOrNull2;
                                    break;
                                case "frameRateType":
                                    String strNextStringOrNull3 = m3Var.nextStringOrNull();
                                    if (strNextStringOrNull3 == null) {
                                        strNextStringOrNull3 = "";
                                    }
                                    mVar.I = strNextStringOrNull3;
                                    break;
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    m3Var.A(iLogger, concurrentHashMap2, strS3);
                                    break;
                            }
                        }
                        mVar.N = concurrentHashMap2;
                        m3Var.j();
                    } else if (strS2.equals("tag")) {
                        String strNextStringOrNull4 = m3Var.nextStringOrNull();
                        if (strNextStringOrNull4 == null) {
                            strNextStringOrNull4 = "";
                        }
                        mVar.z = strNextStringOrNull4;
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        m3Var.A(iLogger, concurrentHashMap, strS2);
                    }
                }
                mVar.O = concurrentHashMap;
                m3Var.j();
            } else if (strS.equals("type")) {
                io.sentry.rrweb.c cVar = (io.sentry.rrweb.c) m3Var.h0(iLogger, new d0(i));
                io.sentry.util.c.s(cVar, "");
                mVar.x = cVar;
            } else if (strS.equals("timestamp")) {
                mVar.y = m3Var.nextLong();
            } else {
                if (map == null) {
                    map = new HashMap();
                }
                m3Var.A(iLogger, map, strS);
            }
        }
        mVar.M = map;
        m3Var.j();
        return mVar;
    }

    public final Object a(m3 m3Var, ILogger iLogger) {
        int i = 7;
        int i2 = 8;
        int i3 = 6;
        switch (this.a) {
            case 0:
                e0 e0Var = new e0();
                m3Var.l();
                ConcurrentHashMap concurrentHashMap = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS = m3Var.S();
                    strS.getClass();
                    switch (strS) {
                        case "daemon":
                            e0Var.D = m3Var.nextBooleanOrNull();
                            break;
                        case "priority":
                            e0Var.y = m3Var.y();
                            break;
                        case "held_locks":
                            HashMap mapM = m3Var.M(iLogger, new io.sentry.f(12));
                            if (mapM != null) {
                                e0Var.G = new HashMap(mapM);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "id":
                            e0Var.x = m3Var.nextLongOrNull();
                            break;
                        case "main":
                            e0Var.E = m3Var.nextBooleanOrNull();
                            break;
                        case "name":
                            e0Var.z = m3Var.nextStringOrNull();
                            break;
                        case "state":
                            e0Var.A = m3Var.nextStringOrNull();
                            break;
                        case "crashed":
                            e0Var.B = m3Var.nextBooleanOrNull();
                            break;
                        case "current":
                            e0Var.C = m3Var.nextBooleanOrNull();
                            break;
                        case "stacktrace":
                            e0Var.F = (c0) m3Var.h0(iLogger, new io.sentry.clientreport.a(28));
                            break;
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap, strS);
                            break;
                    }
                }
                e0Var.H = concurrentHashMap;
                m3Var.j();
                return e0Var;
            case 1:
                m3Var.l();
                f0 f0Var = new f0(new ArrayList(), new HashMap(), new u5(1, h0.CUSTOM.apiName()));
                ConcurrentHashMap concurrentHashMap2 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS2 = m3Var.S();
                    strS2.getClass();
                    switch (strS2) {
                        case "start_timestamp":
                            try {
                                Double dNextDoubleOrNull = m3Var.nextDoubleOrNull();
                                if (dNextDoubleOrNull != null) {
                                    f0Var.N = dNextDoubleOrNull;
                                }
                                break;
                            } catch (NumberFormatException unused) {
                                Date dateY = m3Var.Y(iLogger);
                                if (dateY != null) {
                                    f0Var.N = Double.valueOf(dateY.getTime() / 1000.0d);
                                }
                                break;
                            }
                            break;
                        case "measurements":
                            HashMap mapM2 = m3Var.M(iLogger, new io.sentry.clientreport.a(15));
                            if (mapM2 != null) {
                                f0Var.Q.putAll(mapM2);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "type":
                            m3Var.nextString();
                            break;
                        case "timestamp":
                            try {
                                Double dNextDoubleOrNull2 = m3Var.nextDoubleOrNull();
                                if (dNextDoubleOrNull2 != null) {
                                    f0Var.O = dNextDoubleOrNull2;
                                }
                                break;
                            } catch (NumberFormatException unused2) {
                                Date dateY2 = m3Var.Y(iLogger);
                                if (dateY2 != null) {
                                    f0Var.O = Double.valueOf(dateY2.getTime() / 1000.0d);
                                }
                                break;
                            }
                            break;
                        case "spans":
                            ArrayList arrayListP0 = m3Var.p0(iLogger, new io.sentry.clientreport.a(26));
                            if (arrayListP0 != null) {
                                f0Var.P.addAll(arrayListP0);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "transaction_info":
                            m3Var.l();
                            String strNextStringOrNull = null;
                            AbstractMap concurrentHashMap3 = null;
                            while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                                String strS3 = m3Var.S();
                                strS3.getClass();
                                if (strS3.equals("source")) {
                                    strNextStringOrNull = m3Var.nextStringOrNull();
                                } else {
                                    if (concurrentHashMap3 == null) {
                                        concurrentHashMap3 = new ConcurrentHashMap();
                                    }
                                    m3Var.A(iLogger, concurrentHashMap3, strS3);
                                }
                            }
                            u5 u5Var = new u5(1, strNextStringOrNull);
                            u5Var.z = concurrentHashMap3;
                            m3Var.j();
                            f0Var.R = u5Var;
                            break;
                        case "transaction":
                            f0Var.M = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (io.sentry.config.a.e(f0Var, strS2, m3Var, iLogger)) {
                                break;
                            } else {
                                if (concurrentHashMap2 == null) {
                                    concurrentHashMap2 = new ConcurrentHashMap();
                                }
                                m3Var.A(iLogger, concurrentHashMap2, strS2);
                                break;
                            }
                            break;
                    }
                }
                f0Var.S = concurrentHashMap2;
                m3Var.j();
                return f0Var;
            case 2:
                return b(m3Var, iLogger);
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                m3Var.l();
                String strNextStringOrNull2 = null;
                ArrayList arrayListP1 = null;
                HashMap map = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS4 = m3Var.S();
                    strS4.getClass();
                    if (strS4.equals("rendering_system")) {
                        strNextStringOrNull2 = m3Var.nextStringOrNull();
                    } else if (strS4.equals("windows")) {
                        arrayListP1 = m3Var.p0(iLogger, new d0(4));
                    } else {
                        if (map == null) {
                            map = new HashMap();
                        }
                        m3Var.A(iLogger, map, strS4);
                    }
                }
                m3Var.j();
                j0 j0Var = new j0(strNextStringOrNull2, arrayListP1);
                j0Var.z = map;
                return j0Var;
            case 4:
                k0 k0Var = new k0();
                m3Var.l();
                HashMap map2 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS5 = m3Var.S();
                    strS5.getClass();
                    switch (strS5) {
                        case "rendering_system":
                            k0Var.x = m3Var.nextStringOrNull();
                            break;
                        case "identifier":
                            k0Var.z = m3Var.nextStringOrNull();
                            break;
                        case "height":
                            k0Var.C = m3Var.nextDoubleOrNull();
                            break;
                        case "x":
                            k0Var.D = m3Var.nextDoubleOrNull();
                            break;
                        case "y":
                            k0Var.E = m3Var.nextDoubleOrNull();
                            break;
                        case "tag":
                            k0Var.A = m3Var.nextStringOrNull();
                            break;
                        case "type":
                            k0Var.y = m3Var.nextStringOrNull();
                            break;
                        case "alpha":
                            k0Var.G = m3Var.nextDoubleOrNull();
                            break;
                        case "width":
                            k0Var.B = m3Var.nextDoubleOrNull();
                            break;
                        case "children":
                            k0Var.H = m3Var.p0(iLogger, this);
                            break;
                        case "visibility":
                            k0Var.F = m3Var.nextStringOrNull();
                            break;
                        default:
                            if (map2 == null) {
                                map2 = new HashMap();
                            }
                            m3Var.A(iLogger, map2, strS5);
                            break;
                    }
                }
                m3Var.j();
                k0Var.I = map2;
                return k0Var;
            case 5:
                m3Var.l();
                io.sentry.protocol.profiling.a aVar = new io.sentry.protocol.profiling.a();
                ConcurrentHashMap concurrentHashMap4 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS6 = m3Var.S();
                    strS6.getClass();
                    switch (strS6) {
                        case "frames":
                            ArrayList arrayListP2 = m3Var.p0(iLogger, new io.sentry.clientreport.a(27));
                            if (arrayListP2 != null) {
                                aVar.z = arrayListP2;
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "stacks":
                            List list = (List) m3Var.h0(iLogger, new d0(i3));
                            if (list != null) {
                                aVar.y = list;
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "samples":
                            ArrayList arrayListP3 = m3Var.p0(iLogger, new d0(i));
                            if (arrayListP3 != null) {
                                aVar.x = arrayListP3;
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "thread_metadata":
                            HashMap mapM3 = m3Var.M(iLogger, new d0(i2));
                            if (mapM3 != null) {
                                aVar.A = mapM3;
                                break;
                            } else {
                                break;
                            }
                            break;
                        default:
                            if (concurrentHashMap4 == null) {
                                concurrentHashMap4 = new ConcurrentHashMap();
                            }
                            m3Var.A(iLogger, concurrentHashMap4, strS6);
                            break;
                    }
                }
                aVar.B = concurrentHashMap4;
                m3Var.j();
                return aVar;
            case 6:
                ArrayList arrayList = new ArrayList();
                m3Var.t0();
                while (m3Var.hasNext()) {
                    ArrayList arrayList2 = new ArrayList();
                    m3Var.t0();
                    while (m3Var.hasNext()) {
                        arrayList2.add(Integer.valueOf(m3Var.nextInt()));
                    }
                    m3Var.n0();
                    arrayList.add(arrayList2);
                }
                m3Var.n0();
                return arrayList;
            case 7:
                m3Var.l();
                io.sentry.protocol.profiling.b bVar = new io.sentry.protocol.profiling.b();
                AbstractMap map3 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS7 = m3Var.S();
                    strS7.getClass();
                    switch (strS7) {
                        case "thread_id":
                            bVar.z = m3Var.nextStringOrNull();
                            break;
                        case "timestamp":
                            bVar.x = m3Var.nextDouble();
                            break;
                        case "stack_id":
                            bVar.y = m3Var.nextInt();
                            break;
                        default:
                            if (map3 == null) {
                                map3 = new HashMap();
                            }
                            m3Var.A(iLogger, map3, strS7);
                            break;
                    }
                }
                bVar.A = map3;
                m3Var.j();
                return bVar;
            case 8:
                m3Var.l();
                io.sentry.protocol.profiling.c cVar = new io.sentry.protocol.profiling.c();
                HashMap map4 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS8 = m3Var.S();
                    strS8.getClass();
                    if (strS8.equals("priority")) {
                        cVar.y = m3Var.nextInt();
                    } else if (strS8.equals("name")) {
                        cVar.x = m3Var.nextStringOrNull();
                    } else {
                        if (map4 == null) {
                            map4 = new HashMap();
                        }
                        m3Var.A(iLogger, map4, strS8);
                    }
                }
                cVar.z = map4;
                m3Var.j();
                return cVar;
            case 9:
                return c(m3Var, iLogger);
            case 10:
                return io.sentry.rrweb.c.values()[m3Var.nextInt()];
            case 11:
                return io.sentry.rrweb.d.values()[m3Var.nextInt()];
            case 12:
                return d(m3Var, iLogger);
            case 13:
                return io.sentry.rrweb.f.values()[m3Var.nextInt()];
            case 14:
                return e(m3Var, iLogger);
            case 15:
                m3Var.l();
                io.sentry.rrweb.h hVar = new io.sentry.rrweb.h();
                HashMap map5 = null;
                while (m3Var.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String strS9 = m3Var.S();
                    strS9.getClass();
                    switch (strS9) {
                        case "x":
                            hVar.y = m3Var.nextFloat();
                            break;
                        case "y":
                            hVar.z = m3Var.nextFloat();
                            break;
                        case "id":
                            hVar.x = m3Var.nextInt();
                            break;
                        case "timeOffset":
                            hVar.A = m3Var.nextLong();
                            break;
                        default:
                            if (map5 == null) {
                                map5 = new HashMap();
                            }
                            m3Var.A(iLogger, map5, strS9);
                            break;
                    }
                }
                hVar.B = map5;
                m3Var.j();
                return hVar;
            case 16:
                return f(m3Var, iLogger);
            case 17:
                return g(m3Var, iLogger);
            default:
                return h(m3Var, iLogger);
        }
    }
}
