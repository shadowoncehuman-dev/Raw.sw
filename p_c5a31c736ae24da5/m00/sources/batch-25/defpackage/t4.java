package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.AudioSource;
import expo.modules.audio.LoopMode;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t4 implements pj2 {
    public final /* synthetic */ int x;
    public final Object y;
    public final Object z;

    public t4(rp3 rp3Var, sy5 sy5Var, yx5 yx5Var) {
        this.x = 19;
        this.y = rp3Var;
        this.z = yx5Var;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x027f */
    public final Object invoke() {
        y54 y54Var;
        Collection collectionQ;
        ArrayList arrayList;
        String strC;
        lk3 lk3VarS;
        NativeModulesProxy nativeModulesProxy;
        Map constants;
        int i = this.x;
        List list = dr1.x;
        int i2 = 0;
        int i3 = 2;
        Object obj = this.y;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                zg7.y.getClass();
                zg7 zg7Var = zg7.z;
                eh7 eh7VarO = ((v4) obj2).o();
                List list2 = Collections.EMPTY_LIST;
                o4 o4Var = new o4(i3, this);
                aw3 aw3Var = iw3.e;
                aw3Var.getClass();
                return l70.H(new zp3(aw3Var, o4Var), zg7Var, eh7VarO, list2, false);
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append('@');
                sb.append(((Class) obj).getCanonicalName());
                gl0.G0(((Map) obj2).entrySet(), sb, ", ", "(", ")", qc.y, 48);
                return sb.toString();
            case 2:
                ra1 ra1Var = xj1.a;
                qj8.q(qo2.x, n04.a, null, new li((bq) obj, (String) obj2, null, 2), 2);
                return Unit.INSTANCE;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                ((AudioPlaylist) obj).S0((LoopMode) obj2);
                return Unit.INSTANCE;
            case 4:
                AudioPlaylist audioPlaylist = (AudioPlaylist) obj;
                AudioSource audioSource = (AudioSource) obj2;
                audioPlaylist.getClass();
                audioSource.getClass();
                bp bpVar = audioPlaylist.W;
                if (bpVar != null && (y54Var = (y54) bpVar.invoke(audioSource)) != null) {
                    audioPlaylist.Q.add(audioSource);
                    wx1 wx1Var = (wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z);
                    wx1Var.getClass();
                    wx1Var.w0(e33.o(y54Var));
                    audioPlaylist.N0(y14.R(new Pair("trackCount", Integer.valueOf(audioPlaylist.R0()))));
                }
                return Unit.INSTANCE;
            case 5:
                fk6 fk6Var = (fk6) obj;
                cd annotations = ((zh0) obj2).getAnnotations();
                fk6Var.getClass();
                annotations.getClass();
                return ((ua3) fk6Var.x).q.b((mb3) ((Lazy) fk6Var.z).getValue(), annotations);
            case 6:
                fk6 fk6Var2 = (fk6) obj;
                cd cdVar = (cd) obj2;
                fk6Var2.getClass();
                cdVar.getClass();
                return ((ua3) fk6Var2.x).q.b((mb3) ((Lazy) fk6Var2.z).getValue(), cdVar);
            case 7:
                nf1 nf1Var = (nf1) obj;
                return gl0.b1(((kc) ((df1) nf1Var.I.a).e).j(nf1Var.R, (ve5) obj2));
            case 8:
                yr6 yr6Var = new yr6();
                Iterator it = ((vk2) obj2).i().iterator();
                while (it.hasNext()) {
                    yr6Var.add(((tk2) it.next()).d((ji7) obj));
                }
                return yr6Var;
            case 9:
                ou2 ou2Var = (ou2) obj2;
                ru2 ru2Var = (ru2) obj;
                try {
                    if (!ru2Var.e(true, this)) {
                        throw new IOException("Required SETTINGS preface not received");
                    }
                    while (ru2Var.e(false, this)) {
                    }
                    ou2Var.e(1, 9, null);
                    rq7.c(ru2Var);
                    return Unit.INSTANCE;
                } catch (IOException e) {
                    ou2Var.e(2, 2, e);
                } catch (Throwable th) {
                    ou2Var.e(3, 3, null);
                    rq7.c(ru2Var);
                    throw th;
                }
                break;
            case 10:
                bq6 bq6VarZ = ((ua3) ((fk6) obj).x).o.g().j(((y93) obj2).a).Z();
                bq6VarZ.getClass();
                return bq6VarZ;
            case 11:
                if3 if3Var = (if3) obj;
                iw3 iw3Var = (iw3) obj2;
                Function1 function1 = if3Var.b;
                of4 of4Var = if3Var.a;
                qh0 qh0Var = new qh0((f51) function1.invoke(of4Var), if3.g, ze4.B, wh0.y, hl0.S(of4Var.B.e()), iw3Var);
                qh0Var.w0(new xj0(iw3Var, qh0Var), ir1.x, null);
                return qh0Var;
            case 12:
                lf3 lf3Var = (lf3) obj;
                of4 of4VarL = lf3Var.l();
                of4VarL.getClass();
                return new of3(of4VarL, (iw3) obj2, new o4(19, lf3Var));
            case 13:
                of3 of3Var = (of3) obj;
                of4 of4Var2 = of3Var.b().a;
                if3.d.getClass();
                return qx4.v(of4Var2, if3.h, new r57((iw3) obj2, of3Var.b().a)).Z();
            case 14:
                bp3 bp3Var = (bp3) obj;
                fk6 fk6Var3 = bp3Var.G;
                ua3 ua3Var = (ua3) fk6Var3.x;
                fk6 fk6Var4 = new fk6(new ua3(ua3Var.a, ua3Var.b, ua3Var.c, ua3Var.d, ua3Var.e, ua3Var.f, ua3Var.h, ua3Var.i, ua3Var.j, ua3Var.k, ua3Var.l, ua3Var.m, ua3Var.n, ua3Var.o, ua3Var.p, ua3Var.q, ua3Var.r, ua3Var.s, ua3Var.t, ua3Var.u, ua3Var.v, ua3Var.w), (ci7) fk6Var3.y, (Lazy) fk6Var3.z);
                f51 f51VarH = bp3Var.h();
                f51VarH.getClass();
                return new bp3(fk6Var4, f51VarH, bp3Var.E, (if4) obj2);
            case 15:
                mi3 mi3Var = (mi3) obj;
                String str = (String) obj2;
                hi3 hi3Var = mi3Var.D;
                String str2 = mi3Var.E;
                hi3Var.getClass();
                str2.getClass();
                if (str.equals("<init>")) {
                    collectionQ = gl0.b1(hi3Var.p());
                    arrayList = new ArrayList();
                    for (Object obj3 : collectionQ) {
                        as0 as0Var = (as0) obj3;
                        if (as0Var.s()) {
                            mi0 mi0VarH = as0Var.h();
                            mi0VarH.getClass();
                            if (a53.c(mi0VarH)) {
                                String strC2 = t76.c(as0Var).c();
                                if (!u17.h0(strC2, "constructor-impl", false) || !u17.a0(strC2, ")V", false)) {
                                    throw new IllegalArgumentException(("Invalid signature of " + as0Var + ": " + strC2).toString());
                                }
                                String strA0 = m17.A0(strC2, "V");
                                mi0 mi0VarH2 = as0Var.h();
                                mi0VarH2.getClass();
                                uh0 uh0VarF = af1.f(mi0VarH2);
                                uh0VarF.getClass();
                                strC = strA0.concat(yh0.b(uh0VarF.b()));
                            } else {
                                strC = t76.c(as0Var).c();
                            }
                        } else {
                            strC = t76.c(as0Var).c();
                        }
                        if (t73.d(strC, str2)) {
                            arrayList.add(obj3);
                        }
                    }
                } else {
                    collectionQ = hi3Var.q(vi4.e(str));
                    arrayList = new ArrayList();
                    for (Object obj4 : collectionQ) {
                        if (t73.d(t76.c((tk2) obj4).c(), str2)) {
                            arrayList.add(obj4);
                        }
                    }
                }
                Collection collection = collectionQ;
                if (arrayList.size() == 1) {
                    return (tk2) gl0.R0(arrayList);
                }
                String strH0 = gl0.H0(collection, "\n", null, null, di3.z, 30);
                StringBuilder sbO = dr0.o("Function '", str, "' (JVM signature: ", str2, ") not resolved in ");
                sbO.append(hi3Var);
                sbO.append(':');
                sbO.append(strH0.length() == 0 ? " no members found" : "\n".concat(strH0));
                throw new rn3(sbO.toString());
            case 16:
                hk3 hk3Var = (hk3) obj;
                pj2 pj2Var = (pj2) obj2;
                List listZ = hk3Var.x.z();
                if (listZ.isEmpty()) {
                    return list;
                }
                Lazy lazyA = ej2.A(fq3.y, new gk3(hk3Var, 1));
                ArrayList arrayList2 = new ArrayList(il0.j0(listZ, 10));
                for (Object obj5 : listZ) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        hl0.c0();
                        throw null;
                    }
                    ei7 ei7Var = (ei7) obj5;
                    if (ei7Var.c()) {
                        lk3VarS = lk3.c;
                    } else {
                        vn3 vn3VarB = ei7Var.b();
                        vn3VarB.getClass();
                        hk3 hk3Var2 = new hk3(vn3VarB, pj2Var == null ? null : new lp(hk3Var, i2, lazyA, 2));
                        int iOrdinal = ei7Var.a().ordinal();
                        if (iOrdinal == 0) {
                            lk3 lk3Var = lk3.c;
                            lk3VarS = ek8.s(hk3Var2);
                        } else if (iOrdinal == 1) {
                            lk3VarS = new lk3(mk3.y, hk3Var2);
                        } else {
                            if (iOrdinal != 2) {
                                c82.b();
                                return null;
                            }
                            lk3VarS = new lk3(mk3.z, hk3Var2);
                        }
                    }
                    arrayList2.add(lk3VarS);
                    i2 = i4;
                }
                return arrayList2;
            case 17:
                return new hp3(((ip3) obj).a, (wy5) obj2);
            case 18:
                jm4 jm4Var = ((ua3) ((fk6) obj).x).b;
                nf2 nf2Var = ((pz4) ((np3) obj2).o).C;
                jm4Var.getClass();
                nf2Var.getClass();
                return null;
            case 19:
                v60 v60Var = ((ua3) ((rp3) obj).b.x).h;
                rd5 rd5Var = (rd5) ((yx5) obj2).x;
                v60Var.getClass();
                rd5Var.getClass();
                return null;
            case 20:
                zn3 zn3Var = (zn3) ((gq3) obj2).z.invoke();
                ((bo3) obj).getClass();
                zn3Var.getClass();
                return (vn3) zn3Var;
            case 21:
                WeakReference weakReference = ((ek4) obj).getAppContext().k;
                if (weakReference == null || (nativeModulesProxy = (NativeModulesProxy) weakReference.get()) == null || (constants = nativeModulesProxy.getConstants()) == null) {
                    return null;
                }
                return constants.get((String) obj2);
            case 22:
                bo3 bo3Var = (bo3) obj2;
                List list3 = (List) ((fo4) obj).e.getValue();
                if (list3 != null) {
                    list = list3;
                }
                ArrayList arrayList3 = new ArrayList(il0.j0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((ln7) it2.next()).i0(bo3Var));
                }
                return arrayList3;
            case 23:
                wg7 wg7Var = (wg7) obj;
                jh0 jh0Var = (jh0) obj2;
                iw3 iw3Var2 = wg7Var.b0;
                bg1 bg1Var = wg7Var.c0;
                cd annotations2 = jh0Var.getAnnotations();
                int iK = jh0Var.k();
                if (iK == 0) {
                    throw null;
                }
                bg1 bg1Var2 = wg7Var.c0;
                dt6 dt6VarE = bg1Var2.e();
                dt6VarE.getClass();
                wg7 wg7Var2 = new wg7(iw3Var2, bg1Var, jh0Var, wg7Var, annotations2, iK, dt6VarE);
                wg7.e0.getClass();
                ji7 ji7VarD = bg1Var2.j1() == null ? null : ji7.d(bg1Var2.k1());
                if (ji7VarD == null) {
                    return null;
                }
                so3 so3Var = ((vk2) jh0Var).H;
                so3 so3VarD = so3Var != null ? so3Var.d(ji7VarD) : null;
                List listA0 = jh0Var.a0();
                listA0.getClass();
                ArrayList arrayList4 = new ArrayList(il0.j0(listA0, 10));
                Iterator it3 = listA0.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((so3) it3.next()).d(ji7VarD));
                }
                List listP0 = bg1Var2.p0();
                List listK = wg7Var.K();
                vn3 vn3Var = ((vk2) wg7Var).E;
                vn3Var.getClass();
                wg7Var2.o1(null, so3VarD, arrayList4, listP0, listK, vn3Var, ze4.y, bg1Var2.D);
                return wg7Var2;
            default:
                yh yhVar = (yh) ((oc7) obj).b;
                return ((kc) ((df1) yhVar.a).e).g((sf5) obj2, (wi4) yhVar.b);
        }
    }

    public /* synthetic */ t4(Object obj, int i, Object obj2) {
        this.x = i;
        this.z = obj;
        this.y = obj2;
    }

    public /* synthetic */ t4(Object obj, Object obj2, int i, boolean z) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }
}
