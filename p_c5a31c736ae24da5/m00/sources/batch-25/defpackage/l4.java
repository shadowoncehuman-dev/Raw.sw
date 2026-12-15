package defpackage;

import expo.modules.fetch.NativeRequest;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l4 implements Function1 {
    public final /* synthetic */ int x;
    public final Object y;
    public final Object z;

    public /* synthetic */ l4(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x03e6 */
    /* JADX WARN: Code duplicated, block: B:164:0x03e8 */
    /* JADX WARN: Code duplicated, block: B:180:0x043b */
    public final Object invoke(Object obj) {
        li0 li0VarA;
        lb3 lb3Var;
        CodedException c32Var;
        CodedException unexpectedException;
        Class<?> cls;
        no2 no2VarN;
        Class<?> cls2;
        String str;
        int i = this.x;
        boolean z = true;
        boolean z2 = false;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (i) {
            case 0:
                ip6 ip6Var = (ip6) obj3;
                fk6 fk6Var = (fk6) ip6Var.d;
                obj.getClass();
                zn3 zn3Var = ((m4) obj2).a;
                rc rcVar = (rc) obj;
                if (rcVar instanceof yo3) {
                    ((ua3) fk6Var.x).t.getClass();
                    if (!((yo3) rcVar).g && ((vc) ip6Var.e) != vc.TYPE_PARAMETER_BOUNDS) {
                        if (zn3Var != null) {
                            vi4 vi4Var = gn3.e;
                            li0VarA = ((vn3) zn3Var).L().a();
                            if (li0VarA != null || gn3.s(li0VarA) == null) {
                                z = false;
                            } else {
                                ((ua3) fk6Var.x).q.getClass();
                                Object objC = wc.c(rcVar, uy6.t);
                                if (objC == null) {
                                    z = false;
                                } else {
                                    ArrayList arrayListA = wc.a(objC, false);
                                    if (arrayListA.isEmpty()) {
                                        z = false;
                                    } else {
                                        Iterator it = arrayListA.iterator();
                                        while (it.hasNext()) {
                                            if (t73.d((String) it.next(), "TYPE")) {
                                                ((ua3) fk6Var.x).t.getClass();
                                            }
                                        }
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                    }
                } else if (zn3Var != null) {
                    vi4 vi4Var2 = gn3.e;
                    li0VarA = ((vn3) zn3Var).L().a();
                    if (li0VarA != null) {
                        z = false;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                ph7 ph7Var = (ph7) obj3;
                lb3[] lb3VarArr = (lb3[]) obj2;
                int iIntValue = ((Number) obj).intValue();
                if (ph7Var == null || (lb3Var = (lb3) ph7Var.a.get(Integer.valueOf(iIntValue))) == null) {
                    return (iIntValue < 0 || iIntValue >= lb3VarArr.length) ? lb3.e : lb3VarArr[iIntValue];
                }
                return lb3Var;
            case 2:
                ((se) obj3).b((y7) obj2);
                return Unit.INSTANCE;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                ((b8) obj3).b((a8) obj2);
                return Unit.INSTANCE;
            case 4:
                fk6 fk6Var2 = (fk6) obj3;
                nf1 nf1Var = (nf1) obj2;
                yh yhVar = nf1Var.I;
                vi4 vi4Var3 = (vi4) obj;
                vi4Var3.getClass();
                ve5 ve5Var = (ve5) ((LinkedHashMap) fk6Var2.x).get(vi4Var3);
                if (ve5Var != null) {
                    return ws1.w0((iw3) ((df1) yhVar.a).a, nf1Var, vi4Var3, (gw3) fk6Var2.z, new ef1((iw3) ((df1) yhVar.a).a, new t4(nf1Var, ve5Var, 7, z2)), dt6.l);
                }
                return null;
            case 5:
                u46 u46Var = (u46) obj;
                cd5 cd5Var = (cd5) obj3;
                u46Var.getClass();
                if (u46Var == u46.A) {
                    cd5Var.e();
                } else if (u46Var == u46.E) {
                    Exception exc = ((NativeRequest) obj2).z.E;
                    if (exc == null) {
                        c32Var = new c32("Unknown error", null);
                    } else if (exc instanceof CodedException) {
                        c32Var = (CodedException) exc;
                    } else {
                        if (exc instanceof ok0) {
                            ok0 ok0Var = (ok0) exc;
                            unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                        } else {
                            unexpectedException = new UnexpectedException(exc);
                        }
                        c32Var = unexpectedException;
                    }
                    cd5Var.g(c32Var);
                }
                return Unit.INSTANCE;
            case 6:
                r23 r23Var = (r23) obj;
                if (r23Var == null) {
                    return null;
                }
                ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) obj2;
                if (r23Var != ((r23) obj3)) {
                    z26 requestManager$expo_image_release = expoImageViewWrapper.getRequestManager$expo_image_release();
                    requestManager$expo_image_release.getClass();
                    r23Var.I.a();
                    requestManager$expo_image_release.k(r23Var);
                }
                return r23Var;
            case 7:
                fp3 fp3Var = (fp3) obj3;
                fk6 fk6Var3 = (fk6) obj2;
                vi4 vi4Var4 = (vi4) obj;
                vi4Var4.getClass();
                gw3 gw3Var = fp3Var.r;
                if4 if4Var = fp3Var.n;
                if (((Set) gw3Var.invoke()).contains(vi4Var4)) {
                    jm4 jm4Var = ((ua3) fk6Var3.x).b;
                    uh0 uh0VarF = af1.f(if4Var);
                    uh0VarF.getClass();
                    uh0 uh0VarD = uh0VarF.d(vi4Var4);
                    jm4Var.getClass();
                    nf2 nf2Var = uh0VarD.a;
                    String strE0 = u17.e0(uh0VarD.b.a.a, '.', '$');
                    if (!nf2Var.a.c()) {
                        strE0 = nf2Var.a.a + '.' + strE0;
                    }
                    try {
                        cls = Class.forName(strE0, false, (ClassLoader) jm4Var.y);
                        break;
                    } catch (ClassNotFoundException unused) {
                        cls = null;
                    }
                    my5 my5Var = cls != null ? new my5(cls) : null;
                    if (my5Var == null) {
                        return null;
                    }
                    bp3 bp3Var = new bp3(fk6Var3, if4Var, my5Var, null);
                    ((ua3) fk6Var3.x).s.getClass();
                    return bp3Var;
                }
                if (((Set) fp3Var.s.invoke()).contains(vi4Var4)) {
                    ms3 ms3VarB = hl0.B();
                    ((uo4) ((ua3) fk6Var3.x).x).getClass();
                    if4Var.getClass();
                    vi4Var4.getClass();
                    fk6Var3.getClass();
                    ms3 ms3VarI = hl0.i(ms3VarB);
                    int iA = ms3VarI.a();
                    if (iA == 0) {
                        return null;
                    }
                    if (iA == 1) {
                        return (if4) gl0.R0(ms3VarI);
                    }
                    jf4.i(ms3VarI, "Multiple classes with same name are generated: ");
                    return null;
                }
                sy5 sy5Var = (sy5) ((Map) fp3Var.t.invoke()).get(vi4Var4);
                if (sy5Var == null) {
                    return null;
                }
                ua3 ua3Var = (ua3) fk6Var3.x;
                iw3 iw3Var = ua3Var.a;
                dp3 dp3Var = new dp3(fp3Var, 2);
                iw3Var.getClass();
                gw3 gw3Var2 = new gw3(iw3Var, dp3Var);
                iw3 iw3Var2 = ua3Var.a;
                if4 if4Var2 = fp3Var.n;
                zo3 zo3VarY = ve2.y(fk6Var3, sy5Var);
                ua3Var.j.getClass();
                return ws1.w0(iw3Var2, if4Var2, vi4Var4, gw3Var2, zo3VarY, v60.r(sy5Var));
            case 8:
                wp6 wp6Var = (wp6) obj3;
                fp3 fp3Var2 = (fp3) obj2;
                vi4 vi4Var5 = (vi4) obj;
                vi4Var5.getClass();
                return t73.d(wp6Var.getName(), vi4Var5) ? hl0.S(wp6Var) : gl0.N0(fp3Var2.N(vi4Var5), fp3Var2.O(vi4Var5));
            case 9:
                np3 np3Var = (np3) obj3;
                fk6 fk6Var4 = ((rp3) np3Var).b;
                fk6 fk6Var5 = (fk6) obj2;
                jp3 jp3Var = (jp3) obj;
                jp3Var.getClass();
                hp3 hp3Var = np3Var.o;
                nf2 nf2Var2 = ((pz4) hp3Var).C;
                vi4 vi4Var6 = jp3Var.a;
                nf2Var2.getClass();
                of2 of2Var = nf2Var2.a;
                vi4Var6.getClass();
                nf2 nf2Var3 = nf2.c;
                of2 of2Var2 = oc8.E(vi4Var6).a;
                of2Var2.c();
                String str2 = of2Var2.a;
                my5 my5Var2 = jp3Var.b;
                ua3 ua3Var2 = (ua3) fk6Var5.x;
                if (my5Var2 != null) {
                    pm4 pm4Var = ua3Var2.c;
                    ((pr2) ((ua3) fk6Var4.x).d.c().c).getClass();
                    td4 td4Var = td4.g;
                    pm4Var.getClass();
                    td4Var.getClass();
                    nf2 nf2VarC = my5Var2.c();
                    no2VarN = (nf2VarC == null || (str = nf2VarC.a.a) == null) ? null : pm4Var.n(str);
                } else {
                    pm4 pm4Var2 = ua3Var2.c;
                    ((pr2) ((ua3) fk6Var4.x).d.c().c).getClass();
                    td4 td4Var2 = td4.g;
                    pm4Var2.getClass();
                    td4Var2.getClass();
                    String strE1 = u17.e0(str2, '.', '$');
                    if (!of2Var.c()) {
                        strE1 = nf2Var2 + '.' + strE1;
                    }
                    no2VarN = pm4Var2.n(strE1);
                }
                dz5 dz5Var = no2VarN != null ? (dz5) no2VarN.x : null;
                uh0 uh0VarA = dz5Var != null ? by5.a(dz5Var.a) : null;
                if (uh0VarA != null && (uh0VarA.g() || uh0VarA.c)) {
                    return null;
                }
                Object kp3Var = lp3.p;
                if (dz5Var != null) {
                    if (((hn3) dz5Var.b.c) == hn3.B) {
                        rf1 rf1Var = ((ua3) fk6Var4.x).d;
                        rf1Var.getClass();
                        kh0 kh0VarG = rf1Var.g(dz5Var);
                        if4 if4VarA = kh0VarG == null ? null : ((sh0) rf1Var.c().t).a(by5.a(dz5Var.a), kh0VarG);
                        if (if4VarA != null) {
                            kp3Var = new kp3(if4VarA);
                        }
                    } else {
                        kp3Var = mp3.p;
                    }
                }
                if (kp3Var instanceof kp3) {
                    return ((kp3) kp3Var).p;
                }
                if (kp3Var instanceof mp3) {
                    return null;
                }
                if (!(kp3Var instanceof lp3)) {
                    c82.b();
                    return null;
                }
                if (my5Var2 == null) {
                    jm4 jm4Var2 = ua3Var2.b;
                    jm4Var2.getClass();
                    String strE2 = u17.e0(str2, '.', '$');
                    if (!of2Var.c()) {
                        strE2 = of2Var.a + '.' + strE2;
                    }
                    try {
                        cls2 = Class.forName(strE2, false, (ClassLoader) jm4Var2.y);
                    } catch (ClassNotFoundException unused2) {
                        cls2 = null;
                    }
                    my5Var2 = cls2 != null ? new my5(cls2) : null;
                    break;
                }
                nf2 nf2VarC2 = my5Var2 != null ? my5Var2.c() : null;
                if (nf2VarC2 == null || nf2VarC2.a.c() || !nf2VarC2.b().equals(((pz4) hp3Var).C)) {
                    return null;
                }
                bp3 bp3Var2 = new bp3(fk6Var5, hp3Var, my5Var2, null);
                ua3Var2.s.getClass();
                return bp3Var2;
            case 10:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                String str3 = (String) objArr[0];
                Iterator it2 = ((ru4) obj3).j.iterator();
                while (it2.hasNext()) {
                    ((jv1) it2.next()).a((iv1) obj2, str3);
                }
                return Unit.INSTANCE;
            default:
                fb0 fb0Var = (fb0) obj;
                fb0Var.getClass();
                ((qj8) obj3).g((fb0) obj2, fb0Var);
                return Unit.INSTANCE;
        }
    }
}
