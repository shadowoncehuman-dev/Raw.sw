package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import defpackage.cv0;
import defpackage.gy3;
import defpackage.yh7;
import io.sentry.b4;
import io.sentry.g1;
import io.sentry.m4;
import io.sentry.protocol.u;
import io.sentry.protocol.w;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.s6;
import io.sentry.t6;
import io.sentry.v4;
import io.sentry.v6;
import java.io.File;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h {
    /* JADX WARN: Code duplicated, block: B:101:0x024a */
    /* JADX WARN: Code duplicated, block: B:103:0x0252 */
    /* JADX WARN: Code duplicated, block: B:105:0x025d */
    /* JADX WARN: Code duplicated, block: B:106:0x0268 */
    /* JADX WARN: Code duplicated, block: B:108:0x026e */
    /* JADX WARN: Code duplicated, block: B:112:0x02ea */
    /* JADX WARN: Code duplicated, block: B:128:0x033d */
    /* JADX WARN: Code duplicated, block: B:138:0x0375 */
    /* JADX WARN: Code duplicated, block: B:139:0x0379 */
    /* JADX WARN: Code duplicated, block: B:141:0x037c */
    /* JADX WARN: Code duplicated, block: B:142:0x037f */
    /* JADX WARN: Code duplicated, block: B:145:0x0388 */
    /* JADX WARN: Code duplicated, block: B:147:0x0390 */
    /* JADX WARN: Code duplicated, block: B:149:0x0396 */
    /* JADX WARN: Code duplicated, block: B:152:0x039b */
    /* JADX WARN: Code duplicated, block: B:161:0x03d9 */
    /* JADX WARN: Code duplicated, block: B:165:0x03ee */
    /* JADX WARN: Code duplicated, block: B:167:0x0406 */
    /* JADX WARN: Code duplicated, block: B:170:0x0467 */
    /* JADX WARN: Code duplicated, block: B:171:0x046a */
    /* JADX WARN: Code duplicated, block: B:174:0x048a */
    /* JADX WARN: Code duplicated, block: B:176:0x04b2 */
    /* JADX WARN: Code duplicated, block: B:210:0x03ac */
    /* JADX WARN: Code duplicated, block: B:211:0x03ac */
    /* JADX WARN: Code duplicated, block: B:213:0x03e5 */
    /* JADX WARN: Code duplicated, block: B:215:0x03d3 */
    /* JADX WARN: Code duplicated, block: B:70:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:79:0x01dc */
    public static k a(g1 g1Var, r6 r6Var, long j, Date date, w wVar, int i, int i2, int i3, s6 s6Var, io.sentry.android.replay.j jVar, int i4, int i5, String str, List list, Deque deque, List list2, List list3) {
        Throwable th;
        ArrayList arrayList;
        int i6;
        int i7;
        int i8;
        int i9;
        io.sentry.android.replay.c cVar;
        Object obj;
        int i10;
        Object obj2;
        io.sentry.util.a aVar;
        AbstractCollection abstractCollection;
        List list4;
        List<io.sentry.g> list5;
        ArrayList arrayList2;
        LinkedList linkedList;
        io.sentry.g gVar;
        long time;
        cv0 cv0Var;
        Iterator it;
        HashMap map;
        u sdkVersion;
        v6 sessionReplay;
        String str2;
        io.sentry.rrweb.b bVar;
        boolean z;
        io.sentry.rrweb.b bVarA;
        io.sentry.rrweb.a aVar2;
        String str3;
        io.sentry.rrweb.a aVar3;
        ConcurrentHashMap concurrentHashMap;
        Object obj3;
        yx5 yx5Var;
        r6Var.getClass();
        wVar.getClass();
        list2.getClass();
        list3.getClass();
        if (jVar != null) {
            r6 r6Var2 = jVar.x;
            long jMin = Math.min(j, 300000L);
            long time2 = date.getTime();
            File file = new File(jVar.p(), i + ".mp4");
            io.sentry.util.a aVar4 = jVar.B;
            ArrayList arrayList3 = jVar.E;
            long j2 = 0;
            if (file.exists() && file.length() > 0) {
                file.delete();
            }
            aVar4.e();
            try {
                if (arrayList3.isEmpty()) {
                    try {
                        arrayList = new ArrayList();
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            j93.e(aVar4, th);
                            throw th3;
                        }
                    }
                } else {
                    arrayList = gl0.c1(arrayList3);
                }
                ArrayList arrayList4 = arrayList;
                j93.e(aVar4, null);
                if (arrayList4.isEmpty()) {
                    r6Var2.getLogger().t(r5.DEBUG, "No captured frames, skipping generating a video segment", new Object[0]);
                    i6 = i2;
                    i7 = i3;
                    i8 = i4;
                } else {
                    io.sentry.util.a aVar5 = aVar4;
                    AbstractCollection abstractCollection2 = arrayList3;
                    List list6 = arrayList4;
                    i6 = i2;
                    i7 = i3;
                    i8 = i4;
                    l85 l85Var = new l85(r6Var2, new io.sentry.android.replay.video.a(file, i7, i6, i8, i5));
                    try {
                        MediaCodec mediaCodec = (MediaCodec) l85Var.d;
                        mediaCodec.configure((MediaFormat) l85Var.e.getValue(), (Surface) null, (MediaCrypto) null, 1);
                        l85Var.h = mediaCodec.createInputSurface();
                        mediaCodec.start();
                        l85Var.a(false);
                        jVar.C = l85Var;
                        long j3 = 1000 / ((long) i8);
                        Object objD0 = gl0.D0(list6);
                        File file2 = file;
                        long j4 = time2 + jMin;
                        iy3 iy3Var = j4 <= Long.MIN_VALUE ? iy3.A : new iy3(time2, j4 - 1);
                        iy3Var.getClass();
                        j93.d(j3 > 0, Long.valueOf(j3));
                        long j5 = iy3Var.x;
                        long j6 = iy3Var.y;
                        long j7 = iy3Var.z > 0 ? j3 : -j3;
                        long j8 = new gy3(j5, j6, j7).y;
                        if ((j7 > 0 && j5 <= j8) || (j7 < 0 && j8 <= j5)) {
                            Object obj4 = objD0;
                            i9 = 0;
                            while (true) {
                                Iterator it2 = list6.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj = obj4;
                                        io.sentry.android.replay.k kVar = (io.sentry.android.replay.k) it2.next();
                                        long j9 = j5 + j3;
                                        i10 = i9;
                                        Iterator it3 = it2;
                                        long j10 = kVar.b;
                                        if (j5 <= j10 && j10 <= j9) {
                                            obj2 = kVar;
                                            break;
                                        }
                                        if (j10 <= j9) {
                                            obj4 = obj;
                                            i9 = i10;
                                            it2 = it3;
                                        }
                                    } else {
                                        obj = obj4;
                                        i10 = i9;
                                    }
                                    obj2 = obj;
                                    break;
                                }
                                io.sentry.android.replay.k kVar2 = (io.sentry.android.replay.k) obj2;
                                if (kVar2 != null) {
                                    try {
                                        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(kVar2.a.getAbsolutePath());
                                        l85 l85Var2 = jVar.C;
                                        if (l85Var2 != null) {
                                            bitmapDecodeFile.getClass();
                                            l85Var2.b(bitmapDecodeFile);
                                        }
                                        bitmapDecodeFile.recycle();
                                        Object obj5 = obj2;
                                        i9 = i10 + 1;
                                        obj4 = obj5;
                                        file2 = file2;
                                        j8 = j8;
                                        aVar = aVar5;
                                        abstractCollection = abstractCollection2;
                                        list4 = list6;
                                    } catch (Throwable th4) {
                                        r6Var2.getLogger().m(r5.WARNING, "Unable to decode bitmap and encode it into a video, skipping frame", th4);
                                        if (obj2 != null) {
                                            jVar.i(((io.sentry.android.replay.k) obj2).a);
                                            aVar5.e();
                                            try {
                                                yh7.e(abstractCollection2);
                                                abstractCollection = abstractCollection2;
                                                abstractCollection.remove(obj2);
                                                aVar = aVar5;
                                                j93.e(aVar, null);
                                                list4 = list6;
                                                list4.remove(obj2);
                                                i9 = i10;
                                                obj4 = null;
                                            } catch (Throwable th5) {
                                                io.sentry.util.a aVar6 = aVar5;
                                                try {
                                                    throw th5;
                                                } catch (Throwable th6) {
                                                    j93.e(aVar6, th5);
                                                    throw th6;
                                                }
                                            }
                                        } else {
                                            aVar = aVar5;
                                            abstractCollection = abstractCollection2;
                                            list4 = list6;
                                            obj4 = obj2;
                                            i9 = i10;
                                        }
                                    }
                                } else if (obj2 != null) {
                                    jVar.i(((io.sentry.android.replay.k) obj2).a);
                                    aVar5.e();
                                    try {
                                        yh7.e(abstractCollection2);
                                        abstractCollection = abstractCollection2;
                                        abstractCollection.remove(obj2);
                                        aVar = aVar5;
                                        j93.e(aVar, null);
                                        list4 = list6;
                                        list4.remove(obj2);
                                        i9 = i10;
                                        obj4 = null;
                                    } catch (Throwable th7) {
                                        io.sentry.util.a aVar7 = aVar5;
                                        try {
                                            throw th7;
                                        } catch (Throwable th8) {
                                            j93.e(aVar7, th7);
                                            throw th8;
                                        }
                                    }
                                } else {
                                    aVar = aVar5;
                                    abstractCollection = abstractCollection2;
                                    list4 = list6;
                                    obj4 = obj2;
                                    i9 = i10;
                                }
                                if (j5 == j8) {
                                    break;
                                }
                                j5 += j7;
                                abstractCollection2 = abstractCollection;
                                aVar5 = aVar;
                                list6 = list4;
                                j8 = j8;
                                file2 = file2;
                            }
                        } else {
                            file2 = file2;
                            i9 = 0;
                        }
                        if (i9 == 0) {
                            r6Var2.getLogger().t(r5.DEBUG, "Generated a video with no frames, not capturing a replay segment", new Object[0]);
                            l85 l85Var3 = jVar.C;
                            if (l85Var3 != null) {
                                l85Var3.e();
                            }
                            jVar.C = null;
                            jVar.i(file2);
                        } else {
                            File file3 = file2;
                            l85 l85Var4 = jVar.C;
                            if (l85Var4 != null) {
                                l85Var4.e();
                            }
                            l85 l85Var5 = jVar.C;
                            if (l85Var5 != null) {
                                io.sentry.android.replay.video.b bVar2 = (io.sentry.android.replay.video.b) l85Var5.g;
                                if (bVar2.e != 0) {
                                    j2 = (bVar2.f + bVar2.a) / 1000;
                                }
                            }
                            jVar.C = null;
                            jVar.w(j4);
                            cVar = new io.sentry.android.replay.c(file3, i9, j2);
                        }
                        if (cVar != null) {
                            File file4 = cVar.a;
                            int i11 = cVar.b;
                            long j11 = cVar.c;
                            if (list == null) {
                                yx5Var = new yx5();
                                yx5Var.x = dr1.x;
                                if (g1Var != null) {
                                    g1Var.o(null, new io.sentry.android.replay.l(1, yx5Var));
                                }
                                list5 = (List) yx5Var.x;
                            } else {
                                list5 = list;
                            }
                            Date date2 = new Date(date.getTime() + j11);
                            t6 t6Var = new t6();
                            ((v4) t6Var).x = wVar;
                            t6Var.P = wVar;
                            t6Var.Q = i;
                            t6Var.R = date2;
                            t6Var.S = date;
                            t6Var.O = s6Var;
                            t6Var.M = file4;
                            t6Var.V = list2;
                            t6Var.W = list3;
                            arrayList2 = new ArrayList();
                            io.sentry.rrweb.j jVar2 = new io.sentry.rrweb.j();
                            ((io.sentry.rrweb.b) jVar2).y = date.getTime();
                            jVar2.A = i6;
                            jVar2.B = i7;
                            arrayList2.add(jVar2);
                            io.sentry.rrweb.m mVar = new io.sentry.rrweb.m();
                            ((io.sentry.rrweb.b) mVar).y = date.getTime();
                            mVar.A = i;
                            mVar.C = j11;
                            mVar.H = i11;
                            mVar.B = file4.length();
                            mVar.J = i8;
                            mVar.F = i6;
                            mVar.G = i7;
                            mVar.K = 0;
                            mVar.L = 0;
                            arrayList2.add(mVar);
                            linkedList = new LinkedList();
                            gVar = null;
                            for (io.sentry.g gVar2 : list5) {
                                if (gVar == null && t73.d(gVar.D, "network.event")) {
                                    Map mapB = gVar.b();
                                    mapB.getClass();
                                    Object obj6 = mapB.get("action");
                                    if (obj6 == null) {
                                        obj6 = null;
                                    }
                                    if (t73.d(obj6, "NETWORK_AVAILABLE") && t73.d(gVar2.D, "network.event") && gVar2.b().containsKey("network_type") && gVar2.c().getTime() + 5000 >= date.getTime()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                if ((gVar2.c().getTime() < date.getTime() || z) && gVar2.c().getTime() < date2.getTime() && (bVarA = r6Var.getReplayController().x0().a(gVar2)) != null) {
                                    arrayList2.add(bVarA);
                                    if (bVarA instanceof io.sentry.rrweb.a) {
                                        aVar2 = (io.sentry.rrweb.a) bVarA;
                                    } else {
                                        aVar2 = null;
                                    }
                                    if (aVar2 != null) {
                                        str3 = aVar2.C;
                                    } else {
                                        str3 = null;
                                    }
                                    if (t73.d(str3, "navigation")) {
                                        aVar3 = (io.sentry.rrweb.a) bVarA;
                                        concurrentHashMap = aVar3.F;
                                        if (concurrentHashMap != null || (obj3 = concurrentHashMap.get("to")) == null) {
                                            obj3 = null;
                                        }
                                        if (obj3 instanceof String) {
                                            ConcurrentHashMap concurrentHashMap2 = aVar3.F;
                                            concurrentHashMap2.getClass();
                                            Object obj7 = concurrentHashMap2.get("to");
                                            obj7.getClass();
                                            linkedList.add((String) obj7);
                                        }
                                    }
                                }
                                gVar = gVar2;
                            }
                            if (str != null && !t73.d(gl0.D0(linkedList), str)) {
                                linkedList.addFirst(str);
                            }
                            time = date2.getTime();
                            cv0Var = new cv0(date, 4, arrayList2);
                            it = deque.iterator();
                            it.getClass();
                            while (it.hasNext()) {
                                bVar = (io.sentry.rrweb.b) it.next();
                                if (bVar.y < time) {
                                    cv0Var.invoke(bVar);
                                    it.remove();
                                }
                            }
                            if (i == 0) {
                                io.sentry.rrweb.k kVar3 = new io.sentry.rrweb.k(io.sentry.rrweb.c.Custom);
                                map = new HashMap();
                                kVar3.A = map;
                                kVar3.z = "options";
                                sdkVersion = r6Var.getSdkVersion();
                                if (sdkVersion != null) {
                                    map.put("nativeSdkName", sdkVersion.x);
                                    map.put("nativeSdkVersion", sdkVersion.y);
                                }
                                sessionReplay = r6Var.getSessionReplay();
                                Double d = sessionReplay.g;
                                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((vv6) sessionReplay).c;
                                map.put("errorSampleRate", d);
                                map.put("sessionSampleRate", sessionReplay.f);
                                map.put("maskAllImages", Boolean.valueOf(copyOnWriteArraySet.contains("android.widget.ImageView")));
                                map.put("maskAllText", Boolean.valueOf(copyOnWriteArraySet.contains("android.widget.TextView")));
                                map.put("quality", sessionReplay.h.serializedName());
                                map.put("maskedViewClasses", copyOnWriteArraySet);
                                map.put("unmaskedViewClasses", (CopyOnWriteArraySet) ((vv6) sessionReplay).d);
                                if (sessionReplay.p == m4.PIXEL_COPY) {
                                    str2 = "pixelCopy";
                                } else {
                                    str2 = "canvas";
                                }
                                map.put("screenshotStrategy", str2);
                                map.put("networkDetailHasUrls", Boolean.valueOf(!sessionReplay.r.isEmpty()));
                                if (!sessionReplay.r.isEmpty()) {
                                    map.put("networkDetailAllowUrls", sessionReplay.r);
                                    map.put("networkRequestHeaders", sessionReplay.u);
                                    map.put("networkResponseHeaders", sessionReplay.v);
                                    map.put("networkCaptureBodies", Boolean.valueOf(sessionReplay.t));
                                    if (!sessionReplay.s.isEmpty()) {
                                        map.put("networkDetailDenyUrls", sessionReplay.s);
                                    }
                                }
                                arrayList2.add(kVar3);
                            }
                            b4 b4Var = new b4();
                            b4Var.x = Integer.valueOf(i);
                            b4Var.y = gl0.W0(arrayList2, new g());
                            t6Var.T = linkedList;
                            return new i(t6Var, b4Var);
                        }
                    } catch (Throwable th9) {
                        l85Var.e();
                        throw th9;
                    }
                }
                cVar = null;
                if (cVar != null) {
                    File file5 = cVar.a;
                    int i12 = cVar.b;
                    long j12 = cVar.c;
                    if (list == null) {
                        yx5Var = new yx5();
                        yx5Var.x = dr1.x;
                        if (g1Var != null) {
                            g1Var.o(null, new io.sentry.android.replay.l(1, yx5Var));
                        }
                        list5 = (List) yx5Var.x;
                    } else {
                        list5 = list;
                    }
                    Date date3 = new Date(date.getTime() + j12);
                    t6 t6Var2 = new t6();
                    ((v4) t6Var2).x = wVar;
                    t6Var2.P = wVar;
                    t6Var2.Q = i;
                    t6Var2.R = date3;
                    t6Var2.S = date;
                    t6Var2.O = s6Var;
                    t6Var2.M = file5;
                    t6Var2.V = list2;
                    t6Var2.W = list3;
                    arrayList2 = new ArrayList();
                    io.sentry.rrweb.j jVar3 = new io.sentry.rrweb.j();
                    ((io.sentry.rrweb.b) jVar3).y = date.getTime();
                    jVar3.A = i6;
                    jVar3.B = i7;
                    arrayList2.add(jVar3);
                    io.sentry.rrweb.m mVar2 = new io.sentry.rrweb.m();
                    ((io.sentry.rrweb.b) mVar2).y = date.getTime();
                    mVar2.A = i;
                    mVar2.C = j12;
                    mVar2.H = i12;
                    mVar2.B = file5.length();
                    mVar2.J = i8;
                    mVar2.F = i6;
                    mVar2.G = i7;
                    mVar2.K = 0;
                    mVar2.L = 0;
                    arrayList2.add(mVar2);
                    linkedList = new LinkedList();
                    gVar = null;
                    while (r1.hasNext()) {
                        if (gVar == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (gVar2.c().getTime() < date.getTime()) {
                            arrayList2.add(bVarA);
                            if (bVarA instanceof io.sentry.rrweb.a) {
                                aVar2 = (io.sentry.rrweb.a) bVarA;
                            } else {
                                aVar2 = null;
                            }
                            if (aVar2 != null) {
                                str3 = aVar2.C;
                            } else {
                                str3 = null;
                            }
                            if (t73.d(str3, "navigation")) {
                                aVar3 = (io.sentry.rrweb.a) bVarA;
                                concurrentHashMap = aVar3.F;
                                if (concurrentHashMap != null) {
                                    obj3 = null;
                                } else {
                                    obj3 = null;
                                }
                                if (obj3 instanceof String) {
                                    ConcurrentHashMap concurrentHashMap3 = aVar3.F;
                                    concurrentHashMap3.getClass();
                                    Object obj8 = concurrentHashMap3.get("to");
                                    obj8.getClass();
                                    linkedList.add((String) obj8);
                                }
                            }
                        } else {
                            arrayList2.add(bVarA);
                            if (bVarA instanceof io.sentry.rrweb.a) {
                                aVar2 = (io.sentry.rrweb.a) bVarA;
                            } else {
                                aVar2 = null;
                            }
                            if (aVar2 != null) {
                                str3 = aVar2.C;
                            } else {
                                str3 = null;
                            }
                            if (t73.d(str3, "navigation")) {
                                aVar3 = (io.sentry.rrweb.a) bVarA;
                                concurrentHashMap = aVar3.F;
                                if (concurrentHashMap != null) {
                                    obj3 = null;
                                } else {
                                    obj3 = null;
                                }
                                if (obj3 instanceof String) {
                                    ConcurrentHashMap concurrentHashMap4 = aVar3.F;
                                    concurrentHashMap4.getClass();
                                    Object obj9 = concurrentHashMap4.get("to");
                                    obj9.getClass();
                                    linkedList.add((String) obj9);
                                }
                            }
                        }
                        gVar = gVar2;
                    }
                    if (str != null) {
                        linkedList.addFirst(str);
                    }
                    time = date3.getTime();
                    cv0Var = new cv0(date, 4, arrayList2);
                    it = deque.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        bVar = (io.sentry.rrweb.b) it.next();
                        if (bVar.y < time) {
                            cv0Var.invoke(bVar);
                            it.remove();
                        }
                    }
                    if (i == 0) {
                        io.sentry.rrweb.k kVar4 = new io.sentry.rrweb.k(io.sentry.rrweb.c.Custom);
                        map = new HashMap();
                        kVar4.A = map;
                        kVar4.z = "options";
                        sdkVersion = r6Var.getSdkVersion();
                        if (sdkVersion != null) {
                            map.put("nativeSdkName", sdkVersion.x);
                            map.put("nativeSdkVersion", sdkVersion.y);
                        }
                        sessionReplay = r6Var.getSessionReplay();
                        Double d2 = sessionReplay.g;
                        CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) ((vv6) sessionReplay).c;
                        map.put("errorSampleRate", d2);
                        map.put("sessionSampleRate", sessionReplay.f);
                        map.put("maskAllImages", Boolean.valueOf(copyOnWriteArraySet2.contains("android.widget.ImageView")));
                        map.put("maskAllText", Boolean.valueOf(copyOnWriteArraySet2.contains("android.widget.TextView")));
                        map.put("quality", sessionReplay.h.serializedName());
                        map.put("maskedViewClasses", copyOnWriteArraySet2);
                        map.put("unmaskedViewClasses", (CopyOnWriteArraySet) ((vv6) sessionReplay).d);
                        if (sessionReplay.p == m4.PIXEL_COPY) {
                            str2 = "pixelCopy";
                        } else {
                            str2 = "canvas";
                        }
                        map.put("screenshotStrategy", str2);
                        map.put("networkDetailHasUrls", Boolean.valueOf(!sessionReplay.r.isEmpty()));
                        if (!sessionReplay.r.isEmpty()) {
                            map.put("networkDetailAllowUrls", sessionReplay.r);
                            map.put("networkRequestHeaders", sessionReplay.u);
                            map.put("networkResponseHeaders", sessionReplay.v);
                            map.put("networkCaptureBodies", Boolean.valueOf(sessionReplay.t));
                            if (!sessionReplay.s.isEmpty()) {
                                map.put("networkDetailDenyUrls", sessionReplay.s);
                            }
                        }
                        arrayList2.add(kVar4);
                    }
                    b4 b4Var2 = new b4();
                    b4Var2.x = Integer.valueOf(i);
                    b4Var2.y = gl0.W0(arrayList2, new g());
                    t6Var2.T = linkedList;
                    return new i(t6Var2, b4Var2);
                }
            } catch (Throwable th10) {
                th = th10;
            }
        }
        return j.a;
    }
}
