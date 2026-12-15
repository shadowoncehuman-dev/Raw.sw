package defpackage;

import android.content.ContentResolver;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ra4 implements j10, wn3, pz2, ql1, xc8, an8 {
    public final /* synthetic */ int x;
    public static final /* synthetic */ ra4 y = new ra4(13);
    public static final /* synthetic */ ra4 z = new ra4(14);
    public static final /* synthetic */ ra4 A = new ra4(15);
    public static final /* synthetic */ ra4 B = new ra4(16);
    public static final /* synthetic */ ra4 C = new ra4(17);
    public static final /* synthetic */ ra4 D = new ra4(18);
    public static final /* synthetic */ ra4 E = new ra4(19);
    public static final /* synthetic */ ra4 F = new ra4(20);
    public static final /* synthetic */ ra4 G = new ra4(21);
    public static final /* synthetic */ ra4 H = new ra4(22);
    public static final /* synthetic */ ra4 I = new ra4(23);
    public static final /* synthetic */ ra4 J = new ra4(24);

    public ra4(uo4 uo4Var) {
        this.x = 7;
    }

    public static /* synthetic */ void l(int i) {
        Object[] objArr = new Object[3];
        if (i != 1) {
            objArr[0] = "a";
        } else {
            objArr[0] = "b";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        objArr[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final void o(ax5 ax5Var, pt0 pt0Var, o77 o77Var, Executor executor) {
        o77 o77Var2 = o77.g;
        try {
            executor.execute(new n77(pt0Var, o77Var, ax5Var, 0));
        } catch (Exception e) {
            ax5Var.s(new ow1(e));
        }
    }

    public static o77 p(Callable callable, Executor executor) {
        executor.getClass();
        ax5 ax5Var = new ax5();
        try {
            executor.execute(new wp5(callable, 11, ax5Var));
        } catch (Exception e) {
            ax5Var.s(new ow1(e));
        }
        return (o77) ax5Var.x;
    }

    public static o77 w(Exception exc) {
        o77 o77Var = new o77();
        synchronized (o77Var.a) {
            if (o77Var.b) {
                a66.m("Cannot set the error on a completed task.");
                return null;
            }
            o77Var.b = true;
            o77Var.e = exc;
            o77Var.a.notifyAll();
            o77Var.h();
            return o77Var;
        }
    }

    public static o77 x(Object obj) {
        if (obj == null) {
            o77 o77Var = o77.g;
            o77Var.getClass();
            return o77Var;
        }
        if (obj instanceof Boolean) {
            o77 o77Var2 = ((Boolean) obj).booleanValue() ? o77.h : o77.i;
            o77Var2.getClass();
            return o77Var2;
        }
        o77 o77Var3 = new o77();
        if (o77Var3.j(obj)) {
            return o77Var3;
        }
        a66.m("Cannot set the result of a completed task.");
        return null;
    }

    public Object a() {
        switch (this.x) {
            case 13:
                return new Boolean(((Boolean) rp8.a.b()).booleanValue());
            case 14:
                List list = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.l0.b()).longValue());
            case 15:
                List list2 = xf8.a;
                ap8.y.a();
                Long l = (Long) dp8.A.b();
                l.getClass();
                return l;
            case 16:
                List list3 = xf8.a;
                ap8.y.a();
                Long l2 = (Long) dp8.I.b();
                l2.getClass();
                return l2;
            case 17:
                List list4 = xf8.a;
                ap8.y.a();
                Long l3 = (Long) dp8.F.b();
                l3.getClass();
                return l3;
            case 18:
                List list5 = xf8.a;
                ap8.y.a();
                Long l4 = (Long) dp8.H.b();
                l4.getClass();
                return l4;
            case 19:
                List list6 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.q.b()).longValue());
            case 20:
                List list7 = xf8.a;
                ap8.y.a();
                Long l5 = (Long) dp8.j.b();
                l5.getClass();
                return l5;
            case 21:
                List list8 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.v.b()).longValue());
            case 22:
                List list9 = xf8.a;
                Boolean bool = (Boolean) ir8.a.b();
                bool.getClass();
                return bool;
            case 23:
                List list10 = xf8.a;
                mq8.y.b();
                Boolean bool2 = (Boolean) nq8.h.b();
                bool2.getClass();
                return bool2;
            default:
                List list11 = xf8.a;
                ap8.y.a();
                Long l6 = (Long) dp8.a.b();
                l6.getClass();
                return l6;
        }
    }

    public Drawable b(bk0 bk0Var) {
        Drawable drawable;
        Drawable.ConstantState constantState;
        u71 u71Var = bk0Var instanceof u71 ? (u71) bk0Var : null;
        if (u71Var == null || (drawable = u71Var.A) == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    @Override // defpackage.pz2
    public Object c(Uri uri, File file, ContentResolver contentResolver, tt0 tt0Var) {
        vl5 vl5Var;
        if (tt0Var instanceof vl5) {
            vl5Var = (vl5) tt0Var;
            int i = vl5Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                vl5Var.A = i - Integer.MIN_VALUE;
            } else {
                vl5Var = new vl5(this, tt0Var);
            }
        } else {
            vl5Var = new vl5(this, tt0Var);
        }
        Object obj = vl5Var.y;
        int i2 = vl5Var.A;
        if (i2 == 0) {
            tn2.C(obj);
            vl5Var.x = file;
            vl5Var.A = 1;
            Object objA = ve2.A(new q13(file, uri, contentResolver, 0), vl5Var);
            ov0 ov0Var = ov0.x;
            if (objA == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file = vl5Var.x;
            tn2.C(obj);
        }
        t58 t58Var = new t58(file);
        z47 z47Var = (z47) t58Var.A;
        z47 z47Var2 = (z47) t58Var.z;
        return new oz2(((Boolean) z47Var2.getValue()).booleanValue() ? ((BitmapFactory.Options) z47Var.getValue()).outHeight : ((BitmapFactory.Options) z47Var.getValue()).outWidth, ((Boolean) z47Var2.getValue()).booleanValue() ? ((BitmapFactory.Options) z47Var.getValue()).outWidth : ((BitmapFactory.Options) z47Var.getValue()).outHeight, file);
    }

    public boolean d(eh7 eh7Var, eh7 eh7Var2) {
        if (eh7Var == null) {
            l(0);
            throw null;
        }
        if (eh7Var2 != null) {
            return eh7Var.equals(eh7Var2);
        }
        l(1);
        throw null;
    }

    public boolean e(int i) {
        return false;
    }

    public boolean f(Class cls) {
        return false;
    }

    public void g(int i, s71 s71Var) {
        s71Var.getClass();
    }

    public void h(int i, s71 s71Var) {
        s71Var.getClass();
    }

    public s71 i() {
        return null;
    }

    public boolean j(bk0 bk0Var) {
        return bk0Var instanceof u71;
    }

    public nn8 k(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    public s71 m() {
        return null;
    }

    public s71 n(int i) {
        return null;
    }

    public void q(cd cdVar, cd cdVar2) {
        HashSet hashSet = new HashSet();
        Iterator it = cdVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((rc) it.next()).f());
        }
        Iterator it2 = cdVar2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(((rc) it2.next()).f());
        }
    }

    public vn3 r(ca3 ca3Var, db0 db0Var, boolean z2, fk6 fk6Var, vc vcVar, ph7 ph7Var, boolean z3, Function1 function1) {
        ip6 ip6Var = new ip6(db0Var, z2, fk6Var, vcVar, false);
        vn3 vn3Var = (vn3) function1.invoke(ca3Var);
        Collection<fb0> collectionI = ca3Var.i();
        collectionI.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(collectionI, 10));
        for (fb0 fb0Var : collectionI) {
            fb0Var.getClass();
            arrayList.add((vn3) function1.invoke(fb0Var));
        }
        return s(ip6Var, vn3Var, arrayList, ph7Var, z3);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d6 */
    /* JADX WARN: Code duplicated, block: B:110:0x01e8 */
    /* JADX WARN: Code duplicated, block: B:115:0x01fd */
    /* JADX WARN: Code duplicated, block: B:119:0x0207 */
    /* JADX WARN: Code duplicated, block: B:122:0x0210 */
    /* JADX WARN: Code duplicated, block: B:126:0x0218 */
    /* JADX WARN: Code duplicated, block: B:129:0x021e */
    /* JADX WARN: Code duplicated, block: B:130:0x0227 */
    /* JADX WARN: Code duplicated, block: B:132:0x022a */
    /* JADX WARN: Code duplicated, block: B:133:0x022f */
    /* JADX WARN: Code duplicated, block: B:136:0x0233 */
    /* JADX WARN: Code duplicated, block: B:137:0x0239 */
    /* JADX WARN: Code duplicated, block: B:138:0x023b */
    /* JADX WARN: Code duplicated, block: B:139:0x023e */
    /* JADX WARN: Code duplicated, block: B:141:0x0241 */
    /* JADX WARN: Code duplicated, block: B:142:0x0244 */
    /* JADX WARN: Code duplicated, block: B:150:0x0253 */
    /* JADX WARN: Code duplicated, block: B:157:0x0266 */
    /* JADX WARN: Code duplicated, block: B:160:0x026a */
    /* JADX WARN: Code duplicated, block: B:163:0x026f */
    /* JADX WARN: Code duplicated, block: B:175:0x028c */
    /* JADX WARN: Code duplicated, block: B:178:0x0291 */
    /* JADX WARN: Code duplicated, block: B:179:0x0294 */
    /* JADX WARN: Code duplicated, block: B:184:0x029e */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce */
    /* JADX WARN: Code duplicated, block: B:343:0x014b */
    /* JADX WARN: Code duplicated, block: B:345:0x0146 */
    /* JADX WARN: Code duplicated, block: B:346:0x01f6 */
    /* JADX WARN: Code duplicated, block: B:349:0x01ec */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:53:0x0104 */
    /* JADX WARN: Code duplicated, block: B:58:0x0120 */
    /* JADX WARN: Code duplicated, block: B:60:0x0134 */
    /* JADX WARN: Code duplicated, block: B:61:0x0136 */
    /* JADX WARN: Code duplicated, block: B:63:0x013e */
    /* JADX WARN: Code duplicated, block: B:73:0x016b */
    /* JADX WARN: Code duplicated, block: B:75:0x0181 */
    /* JADX WARN: Code duplicated, block: B:77:0x0187 */
    /* JADX WARN: Code duplicated, block: B:79:0x018d */
    /* JADX WARN: Code duplicated, block: B:81:0x0193 */
    /* JADX WARN: Code duplicated, block: B:84:0x019c */
    /* JADX WARN: Code duplicated, block: B:87:0x01a9 */
    /* JADX WARN: Code duplicated, block: B:88:0x01ad */
    /* JADX WARN: Code duplicated, block: B:90:0x01bd */
    /* JADX WARN: Code duplicated, block: B:92:0x01c1 */
    /* JADX WARN: Code duplicated, block: B:94:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:99:0x01d2 */
    /* JADX WARN: Multi-variable type inference failed */
    public vn3 s(ip6 ip6Var, vn3 vn3Var, List list, ph7 ph7Var, boolean z2) {
        int size;
        boolean z3;
        dr1 dr1Var;
        Iterable iterableL0;
        ai7 ai7VarP;
        boolean z4;
        Iterable annotations;
        Iterator it;
        ci4 ci4Var;
        vc vcVar;
        wc wcVar;
        l4 l4Var;
        Iterator it2;
        zq4 zq4Var;
        lb3[] lb3VarArr;
        ai7 ai7Var;
        yq4 yq4Var;
        zq4 zq4Var2;
        vc vcVar2;
        mb3 mb3Var;
        ha3 ha3Var;
        zq4 zq4VarB;
        zq4 zq4VarA;
        yq4 yq4Var2;
        boolean z5;
        zq4 zq4VarA2;
        lb3 lb3Var;
        yq4 yq4Var3;
        boolean z6;
        boolean z7;
        zq4 zq4VarB2;
        lb3 lb3Var2;
        yq4 yq4Var4;
        boolean z8;
        Object next;
        zq4 zq4VarG;
        Object objI;
        d26 d26VarH;
        zq4 zq4VarG2;
        boolean z9;
        zq4 zq4Var3;
        zq4 zq4VarA3;
        boolean z10;
        nf2 nf2VarD;
        ci4 ci4Var2;
        eh7 eh7VarE0;
        boolean z11;
        lb3 lb3Var3;
        zn3 zn3Var;
        yq4 yq4VarC;
        ci4 ci4Var3;
        qi7 qi7VarG;
        ip6 ip6Var2 = ip6Var;
        jc jcVar = (jc) ip6Var2.c;
        fk6 fk6Var = (fk6) ip6Var2.d;
        so4 so4Var = so4.J;
        boolean z12 = ip6Var2.a;
        vn3Var.getClass();
        ArrayList arrayListI = ip6Var.i(vn3Var);
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList.add(ip6Var2.i((zn3) it3.next()));
        }
        if (!z12 || list.isEmpty()) {
            size = arrayListI.size();
            break;
        }
        Iterator it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                size = arrayListI.size();
                break;
            }
            zn3 zn3Var2 = (zn3) it4.next();
            zn3Var2.getClass();
            if (!((ko4) ((ua3) fk6Var.x).u).a(vn3Var, (vn3) zn3Var2)) {
                size = 1;
                break;
            }
        }
        lb3[] lb3VarArr2 = new lb3[size];
        int i = 0;
        while (i < size) {
            m4 m4Var = (m4) arrayListI.get(i);
            vc vcVar3 = (vc) ip6Var2.e;
            zn3 zn3Var3 = m4Var.a;
            ai7 ai7Var2 = m4Var.c;
            yq4 yq4Var5 = yq4.x;
            boolean z13 = z12;
            ci4 ci4Var4 = ci4.y;
            ArrayList arrayList2 = arrayListI;
            ci4 ci4Var5 = ci4.x;
            ArrayList arrayList3 = arrayList;
            yq4 yq4Var6 = yq4.y;
            yq4 yq4Var7 = yq4.z;
            int i2 = size;
            if (zn3Var3 != null) {
                if (ai7Var2 == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                dr1Var = dr1.x;
                if (zn3Var3 != null) {
                    iterableL0 = ((vn3) zn3Var3).getAnnotations();
                } else {
                    iterableL0 = dr1Var;
                }
                if (zn3Var3 != null || (eh7VarE0 = so4Var.e0(zn3Var3)) == null) {
                    ai7VarP = null;
                } else {
                    ai7VarP = q58.P(eh7VarE0);
                }
                if (vcVar3 == vc.C) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3) {
                    if (!z4) {
                        ((ua3) fk6Var.x).t.getClass();
                    }
                    if (jcVar != null || (annotations = jcVar.getAnnotations()) == null) {
                        annotations = dr1Var;
                    }
                    iterableL0 = gl0.L0(annotations, iterableL0);
                }
                ((ua3) fk6Var.x).q.getClass();
                it = iterableL0.iterator();
                Iterable iterable = iterableL0;
                ci4Var = null;
                while (true) {
                    if (it.hasNext()) {
                        vcVar = vcVar3;
                        break;
                    }
                    Iterator it5 = it;
                    nf2VarD = wc.d(it.next());
                    vcVar = vcVar3;
                    if (gl0.w0(hf3.n, nf2VarD)) {
                        ci4Var2 = ci4Var5;
                    } else {
                        if (gl0.w0(hf3.o, nf2VarD)) {
                            ci4Var2 = ci4Var4;
                        } else {
                            continue;
                        }
                        vcVar3 = vcVar;
                        it = it5;
                    }
                    if (ci4Var == null && ci4Var != ci4Var2) {
                        ci4Var = null;
                        break;
                    }
                    ci4Var = ci4Var2;
                    vcVar3 = vcVar;
                    it = it5;
                }
                wcVar = ((ua3) fk6Var.x).q;
                l4Var = new l4(ip6Var2, 0, m4Var);
                wcVar.getClass();
                it2 = iterable.iterator();
                zq4Var = null;
                while (true) {
                    if (it2.hasNext()) {
                        lb3VarArr = lb3VarArr2;
                        ai7Var = ai7VarP;
                        yq4Var = null;
                        zq4Var2 = zq4Var;
                        break;
                    }
                    ai7Var = ai7VarP;
                    next = it2.next();
                    zq4VarG = wcVar.g(next, ((Boolean) l4Var.invoke(next)).booleanValue());
                    if (zq4VarG != null) {
                        lb3VarArr = lb3VarArr2;
                        zq4Var3 = zq4VarG;
                    } else {
                        objI = wcVar.i(next);
                        if (objI == null) {
                            lb3VarArr = lb3VarArr2;
                        } else {
                            d26VarH = wcVar.h(next);
                            if (d26VarH == null) {
                                d26VarH = ((ef3) wcVar.a.z).a;
                            }
                            lb3VarArr = lb3VarArr2;
                            if (d26VarH == d26.y) {
                                zq4Var3 = null;
                            } else {
                                zq4VarG2 = wcVar.g(objI, ((Boolean) l4Var.invoke(objI)).booleanValue());
                                if (zq4VarG2 != null) {
                                    if (d26VarH == d26.z) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    wcVar = wcVar;
                                    yq4Var = null;
                                    zq4VarA3 = zq4.a(zq4VarG2, null, z9, 1);
                                }
                            }
                            if (zq4Var == null) {
                                zq4Var = zq4VarA3;
                            } else {
                                boolean z14 = zq4Var.b;
                                if (zq4VarA3 != null && !zq4VarA3.equals(zq4Var) && (!(z10 = zq4VarA3.b) || z14)) {
                                    if (z10 || !z14) {
                                        zq4Var2 = yq4Var;
                                        break;
                                    }
                                    zq4Var = zq4VarA3;
                                }
                            }
                            wcVar = wcVar;
                            ai7VarP = ai7Var;
                            lb3VarArr2 = lb3VarArr;
                            zq4Var = zq4Var;
                        }
                        wcVar = wcVar;
                        yq4Var = null;
                        zq4VarA3 = null;
                        if (zq4Var == null) {
                            zq4Var = zq4VarA3;
                        } else {
                            boolean z15 = zq4Var.b;
                            if (zq4VarA3 != null) {
                                continue;
                            }
                        }
                        wcVar = wcVar;
                        ai7VarP = ai7Var;
                        lb3VarArr2 = lb3VarArr;
                        zq4Var = zq4Var;
                    }
                    yq4Var = null;
                    zq4VarA3 = zq4Var3;
                    if (zq4Var == null) {
                        zq4Var = zq4VarA3;
                    } else {
                        boolean z16 = zq4Var.b;
                        if (zq4VarA3 != null) {
                            continue;
                        }
                    }
                    wcVar = wcVar;
                    ai7VarP = ai7Var;
                    lb3VarArr2 = lb3VarArr;
                    zq4Var = zq4Var;
                }
                if (zq4Var2 != 0) {
                    yq4Var4 = zq4Var2.a;
                    if (yq4Var4 == yq4Var7 || ai7Var == null) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    lb3Var = new lb3(yq4Var4, ci4Var, z8, zq4Var2.b);
                } else {
                    if (!z3 || z4) {
                        vcVar2 = vcVar;
                    } else {
                        vcVar2 = vc.B;
                    }
                    mb3Var = m4Var.b;
                    if (mb3Var != null) {
                        ha3Var = (ha3) mb3Var.a.get(vcVar2);
                    } else {
                        ha3Var = yq4Var;
                    }
                    if (ai7Var != null) {
                        zq4VarB = ip6.b(ai7Var);
                    } else {
                        zq4VarB = yq4Var;
                    }
                    if (zq4VarB != 0) {
                        zq4VarA = zq4.a(zq4VarB, yq4Var7, false, 2);
                    } else if (ha3Var != 0) {
                        zq4VarA = ha3Var.a;
                    } else {
                        zq4VarA = yq4Var;
                    }
                    if (zq4VarB != 0) {
                        yq4Var2 = zq4VarB.a;
                    } else {
                        yq4Var2 = yq4Var;
                    }
                    if (yq4Var2 == yq4Var7 && (ai7Var == null || ha3Var == 0 || !ha3Var.c)) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (ai7Var2 != null || (zq4VarB2 = ip6.b(ai7Var2)) == null) {
                        zq4VarA2 = yq4Var;
                    } else {
                        yq4 yq4Var8 = zq4VarB2.a;
                        zq4VarA2 = zq4VarB2;
                        if (yq4Var8 == yq4Var6) {
                            zq4VarA2 = zq4.a(zq4VarB2, yq4Var5, false, 2);
                        }
                    }
                    if (zq4VarA2 != 0) {
                        yq4 yq4Var9 = zq4VarA2.a;
                        if (zq4VarA == 0) {
                            zq4VarA = zq4VarA2;
                        } else {
                            yq4 yq4Var10 = zq4VarA.a;
                            boolean z17 = zq4VarA.b;
                            z7 = zq4VarA2.b;
                            if ((z7 || z17) && ((!z7 && z17) || (yq4Var9.compareTo(yq4Var10) >= 0 && yq4Var9.compareTo(yq4Var10) > 0))) {
                                zq4VarA = zq4VarA2;
                            }
                        }
                    }
                    if (zq4VarA != 0) {
                        yq4Var3 = zq4VarA.a;
                    } else {
                        yq4Var3 = null;
                    }
                    if (zq4VarA == 0 && zq4VarA.b) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    lb3Var = new lb3(yq4Var3, ci4Var, z5, z6);
                }
                lb3Var2 = lb3Var;
            } else {
                if (ai7Var2 != null) {
                    fs7 fs7VarC = ai7Var2.C();
                    fs7VarC.getClass();
                    qi7VarG = ej2.g(fs7VarC);
                } else {
                    qi7VarG = null;
                }
                if (qi7VarG == qi7.y) {
                    lb3Var2 = lb3.e;
                    lb3VarArr = lb3VarArr2;
                } else {
                    if (ai7Var2 == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    dr1Var = dr1.x;
                    if (zn3Var3 != null) {
                        iterableL0 = ((vn3) zn3Var3).getAnnotations();
                    } else {
                        iterableL0 = dr1Var;
                    }
                    if (zn3Var3 != null) {
                        ai7VarP = null;
                    } else {
                        ai7VarP = null;
                    }
                    if (vcVar3 == vc.C) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                        if (!z4) {
                            ((ua3) fk6Var.x).t.getClass();
                        }
                        if (jcVar != null) {
                            annotations = dr1Var;
                        } else {
                            annotations = dr1Var;
                        }
                        iterableL0 = gl0.L0(annotations, iterableL0);
                    }
                    ((ua3) fk6Var.x).q.getClass();
                    it = iterableL0.iterator();
                    Iterable iterable2 = iterableL0;
                    ci4Var = null;
                    while (true) {
                        if (it.hasNext()) {
                            vcVar = vcVar3;
                            break;
                        }
                        Iterator it6 = it;
                        nf2VarD = wc.d(it.next());
                        vcVar = vcVar3;
                        if (gl0.w0(hf3.n, nf2VarD)) {
                            ci4Var2 = ci4Var5;
                        } else {
                            if (gl0.w0(hf3.o, nf2VarD)) {
                                ci4Var2 = ci4Var4;
                            } else {
                                continue;
                            }
                            vcVar3 = vcVar;
                            it = it6;
                        }
                        if (ci4Var == null) {
                        }
                        ci4Var = ci4Var2;
                        vcVar3 = vcVar;
                        it = it6;
                    }
                    wcVar = ((ua3) fk6Var.x).q;
                    l4Var = new l4(ip6Var2, 0, m4Var);
                    wcVar.getClass();
                    it2 = iterable2.iterator();
                    zq4Var = null;
                    while (true) {
                        if (it2.hasNext()) {
                            lb3VarArr = lb3VarArr2;
                            ai7Var = ai7VarP;
                            yq4Var = null;
                            zq4Var2 = zq4Var;
                            break;
                        }
                        ai7Var = ai7VarP;
                        next = it2.next();
                        zq4VarG = wcVar.g(next, ((Boolean) l4Var.invoke(next)).booleanValue());
                        if (zq4VarG != null) {
                            lb3VarArr = lb3VarArr2;
                            zq4Var3 = zq4VarG;
                        } else {
                            objI = wcVar.i(next);
                            if (objI == null) {
                                lb3VarArr = lb3VarArr2;
                            } else {
                                d26VarH = wcVar.h(next);
                                if (d26VarH == null) {
                                    d26VarH = ((ef3) wcVar.a.z).a;
                                }
                                lb3VarArr = lb3VarArr2;
                                if (d26VarH == d26.y) {
                                    zq4Var3 = null;
                                } else {
                                    zq4VarG2 = wcVar.g(objI, ((Boolean) l4Var.invoke(objI)).booleanValue());
                                    if (zq4VarG2 != null) {
                                        if (d26VarH == d26.z) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        wcVar = wcVar;
                                        yq4Var = null;
                                        zq4VarA3 = zq4.a(zq4VarG2, null, z9, 1);
                                    }
                                }
                                if (zq4Var == null) {
                                    zq4Var = zq4VarA3;
                                } else {
                                    boolean z18 = zq4Var.b;
                                    if (zq4VarA3 != null) {
                                        continue;
                                    }
                                }
                                wcVar = wcVar;
                                ai7VarP = ai7Var;
                                lb3VarArr2 = lb3VarArr;
                                zq4Var = zq4Var;
                            }
                            wcVar = wcVar;
                            yq4Var = null;
                            zq4VarA3 = null;
                            if (zq4Var == null) {
                                zq4Var = zq4VarA3;
                            } else {
                                boolean z19 = zq4Var.b;
                                if (zq4VarA3 != null) {
                                    continue;
                                }
                            }
                            wcVar = wcVar;
                            ai7VarP = ai7Var;
                            lb3VarArr2 = lb3VarArr;
                            zq4Var = zq4Var;
                        }
                        yq4Var = null;
                        zq4VarA3 = zq4Var3;
                        if (zq4Var == null) {
                            zq4Var = zq4VarA3;
                        } else {
                            boolean z110 = zq4Var.b;
                            if (zq4VarA3 != null) {
                                continue;
                            }
                        }
                        wcVar = wcVar;
                        ai7VarP = ai7Var;
                        lb3VarArr2 = lb3VarArr;
                        zq4Var = zq4Var;
                    }
                    if (zq4Var2 != 0) {
                        yq4Var4 = zq4Var2.a;
                        if (yq4Var4 == yq4Var7) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        lb3Var = new lb3(yq4Var4, ci4Var, z8, zq4Var2.b);
                    } else {
                        if (z3) {
                            vcVar2 = vcVar;
                        } else {
                            vcVar2 = vcVar;
                        }
                        mb3Var = m4Var.b;
                        if (mb3Var != null) {
                            ha3Var = (ha3) mb3Var.a.get(vcVar2);
                        } else {
                            ha3Var = yq4Var;
                        }
                        if (ai7Var != null) {
                            zq4VarB = ip6.b(ai7Var);
                        } else {
                            zq4VarB = yq4Var;
                        }
                        if (zq4VarB != 0) {
                            zq4VarA = zq4.a(zq4VarB, yq4Var7, false, 2);
                        } else if (ha3Var != 0) {
                            zq4VarA = ha3Var.a;
                        } else {
                            zq4VarA = yq4Var;
                        }
                        if (zq4VarB != 0) {
                            yq4Var2 = zq4VarB.a;
                        } else {
                            yq4Var2 = yq4Var;
                        }
                        if (yq4Var2 == yq4Var7) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        if (ai7Var2 != null) {
                            zq4VarA2 = yq4Var;
                        } else {
                            zq4VarA2 = yq4Var;
                        }
                        if (zq4VarA2 != 0) {
                            yq4 yq4Var11 = zq4VarA2.a;
                            if (zq4VarA == 0) {
                                zq4VarA = zq4VarA2;
                            } else {
                                yq4 yq4Var12 = zq4VarA.a;
                                boolean z111 = zq4VarA.b;
                                z7 = zq4VarA2.b;
                                if (z7) {
                                    zq4VarA = zq4VarA2;
                                } else {
                                    zq4VarA = zq4VarA2;
                                }
                            }
                        }
                        if (zq4VarA != 0) {
                            yq4Var3 = zq4VarA.a;
                        } else {
                            yq4Var3 = null;
                        }
                        if (zq4VarA == 0) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        lb3Var = new lb3(yq4Var3, ci4Var, z5, z6);
                    }
                    lb3Var2 = lb3Var;
                }
            }
            boolean z20 = lb3Var2.d;
            ArrayList<lb3> arrayList4 = new ArrayList();
            for (Iterator it7 = arrayList3.iterator(); it7.hasNext(); it7 = it7) {
                m4 m4Var2 = (m4) gl0.E0(i, (List) it7.next());
                if (m4Var2 == null || (zn3Var = m4Var2.a) == null) {
                    lb3Var3 = null;
                } else {
                    yq4 yq4VarC2 = ip6.c(zn3Var);
                    if (yq4VarC2 == null) {
                        vn3 vn3VarK = sn2.k((vn3) zn3Var);
                        yq4VarC = vn3VarK != null ? ip6.c(vn3VarK) : null;
                    } else {
                        yq4VarC = yq4VarC2;
                    }
                    String str = gb3.a;
                    bq6 bq6VarS = so4Var.s(zn3Var);
                    xt1 xt1Var = oi7.a;
                    li0 li0VarA = bq6VarS.L().a();
                    if4 if4Var = li0VarA instanceof if4 ? (if4) li0VarA : null;
                    if (gb3.k.containsKey(if4Var != null ? ye1.g(if4Var) : null)) {
                        ci4Var3 = ci4Var5;
                    } else {
                        li0 li0VarA2 = so4Var.O(zn3Var).L().a();
                        if4 if4Var2 = li0VarA2 instanceof if4 ? (if4) li0VarA2 : null;
                        ci4Var3 = gb3.j.containsKey(if4Var2 != null ? ye1.g(if4Var2) : null) ? ci4Var4 : null;
                    }
                    lb3Var3 = new lb3(yq4VarC, ci4Var3, so4Var.z(zn3Var) || (((vn3) zn3Var).d0() instanceof tp4), yq4VarC != yq4VarC2);
                }
                if (lb3Var3 != null) {
                    arrayList4.add(lb3Var3);
                }
            }
            boolean z21 = i == 0 && z13;
            boolean z22 = i == 0 && (jcVar instanceof bs7) && ((bs7) jcVar).H != null;
            yq4 yq4Var13 = lb3Var2.a;
            ArrayList arrayList5 = new ArrayList();
            for (lb3 lb3Var4 : arrayList4) {
                jc jcVar2 = jcVar;
                ArrayList arrayList6 = arrayList4;
                yq4 yq4Var14 = lb3Var4.d ? null : lb3Var4.a;
                if (yq4Var14 != null) {
                    arrayList5.add(yq4Var14);
                }
                arrayList4 = arrayList6;
                jcVar = jcVar2;
            }
            jc jcVar3 = jcVar;
            ArrayList arrayList7 = arrayList4;
            Set setF1 = gl0.f1(arrayList5);
            yq4 yq4Var15 = z20 ? null : yq4Var13;
            yq4 yq4Var16 = yq4Var15 == yq4Var5 ? yq4Var5 : (yq4) l70.E(setF1, yq4Var7, yq4Var6, yq4Var15, z21);
            if (yq4Var16 == null) {
                ArrayList arrayList8 = new ArrayList();
                Iterator it8 = arrayList7.iterator();
                while (it8.hasNext()) {
                    yq4 yq4Var17 = ((lb3) it8.next()).a;
                    if (yq4Var17 != null) {
                        arrayList8.add(yq4Var17);
                    }
                }
                Set setF2 = gl0.f1(arrayList8);
                if (yq4Var13 != yq4Var5) {
                    yq4Var5 = (yq4) l70.E(setF2, yq4Var7, yq4Var6, yq4Var13, z21);
                }
            } else {
                yq4Var5 = yq4Var16;
            }
            ArrayList arrayList9 = new ArrayList();
            Iterator it9 = arrayList7.iterator();
            while (it9.hasNext()) {
                ci4 ci4Var6 = ((lb3) it9.next()).b;
                if (ci4Var6 != null) {
                    arrayList9.add(ci4Var6);
                }
            }
            ci4 ci4Var7 = (ci4) l70.E(gl0.f1(arrayList9), ci4Var4, ci4Var5, lb3Var2.b, z21);
            if (yq4Var5 == null || z2 || (z22 && yq4Var5 == yq4Var6)) {
                yq4Var5 = null;
            }
            boolean z23 = yq4Var5 != null && yq4Var16 == null;
            if (yq4Var5 != yq4Var7) {
                z11 = false;
            } else {
                if (z20 != z23 || !lb3Var2.c) {
                    if (!arrayList7.isEmpty()) {
                        Iterator it10 = arrayList7.iterator();
                        while (true) {
                            if (it10.hasNext()) {
                                lb3 lb3Var5 = (lb3) it10.next();
                                if (lb3Var5.d != z23 || !lb3Var5.c) {
                                }
                            }
                        }
                    }
                    z11 = false;
                }
                z11 = true;
            }
            lb3VarArr[i] = new lb3(yq4Var5, ci4Var7, z11, z23);
            i++;
            ip6Var2 = ip6Var;
            z12 = z13;
            arrayListI = arrayList2;
            arrayList = arrayList3;
            size = i2;
            jcVar = jcVar3;
            fk6Var = fk6Var;
            lb3VarArr2 = lb3VarArr;
        }
        return (vn3) uo4.m(vn3Var.d0(), new l4(ph7Var, 1, lb3VarArr2), 0, ip6Var.b).z;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fb */
    /* JADX WARN: Code duplicated, block: B:103:0x0206 */
    /* JADX WARN: Code duplicated, block: B:107:0x0222 */
    /* JADX WARN: Code duplicated, block: B:108:0x0226 */
    /* JADX WARN: Code duplicated, block: B:114:0x0233 */
    /* JADX WARN: Code duplicated, block: B:116:0x0238 */
    /* JADX WARN: Code duplicated, block: B:117:0x023d */
    /* JADX WARN: Code duplicated, block: B:120:0x025b */
    /* JADX WARN: Code duplicated, block: B:122:0x0261 */
    /* JADX WARN: Code duplicated, block: B:123:0x026a */
    /* JADX WARN: Code duplicated, block: B:125:0x026d */
    /* JADX WARN: Code duplicated, block: B:128:0x027b */
    /* JADX WARN: Code duplicated, block: B:131:0x0285 */
    /* JADX WARN: Code duplicated, block: B:135:0x029c */
    /* JADX WARN: Code duplicated, block: B:141:0x02b4 */
    /* JADX WARN: Code duplicated, block: B:144:0x02be */
    /* JADX WARN: Code duplicated, block: B:147:0x02c7 */
    /* JADX WARN: Code duplicated, block: B:149:0x02ca */
    /* JADX WARN: Code duplicated, block: B:151:0x02cf */
    /* JADX WARN: Code duplicated, block: B:153:0x02d5 */
    /* JADX WARN: Code duplicated, block: B:154:0x02da */
    /* JADX WARN: Code duplicated, block: B:158:0x02f1 */
    /* JADX WARN: Code duplicated, block: B:160:0x02f9 */
    /* JADX WARN: Code duplicated, block: B:162:0x02fd */
    /* JADX WARN: Code duplicated, block: B:167:0x031b */
    /* JADX WARN: Code duplicated, block: B:173:0x0313 */
    /* JADX WARN: Code duplicated, block: B:180:0x029a */
    /* JADX WARN: Code duplicated, block: B:181:0x029c */
    /* JADX WARN: Code duplicated, block: B:182:? */
    /* JADX WARN: Code duplicated, block: B:183:0x02cd */
    /* JADX WARN: Code duplicated, block: B:184:0x02c7 */
    /* JADX WARN: Code duplicated, block: B:185:? */
    /* JADX WARN: Code duplicated, block: B:188:0x030e */
    /* JADX WARN: Code duplicated, block: B:81:0x0176 */
    /* JADX WARN: Code duplicated, block: B:96:0x01d9 */
    /* JADX WARN: Code duplicated, block: B:98:0x01e1 */
    /* JADX WARN: Code duplicated, block: B:99:0x01ee */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [db0] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r25v0, types: [ra4] */
    /* JADX WARN: Type inference failed for: r5v3, types: [db0, f51, fb0] */
    /* JADX WARN: Type inference failed for: r5v4, types: [ca3] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v38 */
    public ArrayList t(fk6 fk6Var, Collection collection) {
        cd annotations;
        vn3 type;
        r95 r95Var;
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        rd5 rd5Var;
        vc vcVar;
        ph7 ph7Var;
        vn3 vn3VarR;
        vn3 returnType;
        Pair pair;
        ArrayList arrayList3;
        int i;
        int i2;
        int i3;
        vn3 type2;
        so3 so3VarU;
        Iterator it;
        so3 so3VarU2;
        boolean zC;
        List listK;
        Iterator it2;
        vn3 type3;
        ph7 ph7Var2;
        fk6 fk6VarG;
        ud5 ud5Var;
        di3 di3Var = di3.a0;
        fk6Var.getClass();
        int i4 = 10;
        ArrayList arrayList4 = new ArrayList(il0.j0(collection, 10));
        Iterator it3 = collection.iterator();
        while (it3.hasNext()) {
            ?? S0 = (fb0) it3.next();
            if (!(S0 instanceof ca3)) {
                i = i4;
            } else if (S0.k() == 2 && S0.a().i().size() == 1) {
                i = 10;
            } else {
                li0 li0VarU = x78.u(S0);
                if (li0VarU == null) {
                    annotations = ((ko8) S0).getAnnotations();
                } else {
                    bp3 bp3Var = li0VarU instanceof bp3 ? (bp3) li0VarU : null;
                    List list = bp3Var != null ? (List) bp3Var.H.getValue() : null;
                    if (list == null || list.isEmpty()) {
                        annotations = ((ko8) S0).getAnnotations();
                    } else {
                        ArrayList arrayList5 = new ArrayList(il0.j0(list, i4));
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            arrayList5.add(new yo3((cy5) it4.next(), fk6Var, true));
                        }
                        ArrayList arrayListL0 = gl0.L0(((ko8) S0).getAnnotations(), arrayList5);
                        annotations = arrayListL0.isEmpty() ? pr2.y : new ed(0, arrayListL0);
                    }
                }
                fk6 fk6VarG2 = ml6.g(fk6Var, annotations);
                ?? r12 = (!(S0 instanceof ta3) || (ud5Var = ((td5) S0).U) == null || ((ld5) ud5Var).C) ? S0 : ud5Var;
                so3 so3VarU3 = S0.U();
                vc vcVar2 = vc.z;
                if (so3VarU3 != null) {
                    tk2 tk2Var = r12 instanceof tk2 ? (tk2) r12 : null;
                    bs7 bs7Var = tk2Var != null ? (bs7) tk2Var.n(qa3.d0) : null;
                    type = r((ca3) S0, bs7Var, false, bs7Var != null ? ml6.g(fk6VarG2, bs7Var.getAnnotations()) : fk6VarG2, vcVar2, null, false, di3.X);
                } else {
                    type = null;
                }
                qa3 qa3Var = S0 instanceof qa3 ? (qa3) S0 : null;
                if (qa3Var != null) {
                    f51 f51VarH = qa3Var.h();
                    f51VarH.getClass();
                    if4 if4Var = (if4) f51VarH;
                    String strL = zj4.l(qa3Var, 3);
                    String str = gb3.a;
                    uh0 uh0VarG = gb3.g(af1.g(if4Var).a);
                    r95Var = (r95) q95.d.get((uh0VarG != null ? tf3.e(uh0VarG) : vl8.d(if4Var, lp1.J)) + '.' + strL);
                    if (r95Var != null) {
                        String str2 = r95Var.c;
                        if (str2 != null && !u17.h0(str2, "2.", false)) {
                            a66.m("Check failed.");
                            return null;
                        }
                        if (str2 != null) {
                            r95Var = r95Var.d;
                        }
                    } else {
                        r95Var = null;
                    }
                } else {
                    r95Var = null;
                }
                if (r95Var != null) {
                    r95Var.b.size();
                    ((qa3) S0).K().size();
                }
                dk8 dk8Var = ((ua3) fk6Var.x).v;
                dk8Var.getClass();
                if (((c1) dk8Var.A).invoke(ra3.a) == d26.A) {
                    if ((S0 instanceof tk2) && t73.d(S0.n(qa3.e0), Boolean.TRUE)) {
                        z2 = true;
                    }
                    List<bs7> listK2 = r12.K();
                    listK2.getClass();
                    arrayList = new ArrayList(il0.j0(listK2, i4));
                    for (bs7 bs7Var2 : listK2) {
                        if (r95Var != null) {
                            ph7Var2 = (ph7) gl0.E0(bs7Var2.D, r95Var.b);
                        } else {
                            ph7Var2 = null;
                        }
                        z45 z45Var = new z45(3, bs7Var2);
                        ca3 ca3Var = (ca3) S0;
                        if (bs7Var2 != null) {
                            fk6VarG = ml6.g(fk6VarG2, bs7Var2.getAnnotations());
                        } else {
                            fk6VarG = fk6VarG2;
                        }
                        ArrayList arrayList6 = arrayList;
                        arrayList6.add(r(ca3Var, bs7Var2, false, fk6VarG, vcVar2, ph7Var2, z2, z45Var));
                        arrayList = arrayList6;
                    }
                    arrayList2 = arrayList;
                    if (S0 instanceof rd5) {
                        rd5Var = (rd5) S0;
                    } else {
                        rd5Var = null;
                    }
                    if (rd5Var == null && j93.A(rd5Var)) {
                        vcVar = vc.A;
                    } else {
                        vcVar = vc.y;
                    }
                    vc vcVar3 = vcVar;
                    if (r95Var != null) {
                        ph7Var = r95Var.a;
                    } else {
                        ph7Var = null;
                    }
                    ca3 ca3Var2 = (ca3) S0;
                    vn3VarR = r(ca3Var2, r12, true, fk6VarG2, vcVar3, ph7Var, false, di3.Y);
                    returnType = S0.getReturnType();
                    returnType.getClass();
                    if (oi7.c(returnType, di3Var, null)) {
                        pair = new Pair(ak4.b, new fe1());
                    } else {
                        so3VarU2 = S0.U();
                        if (so3VarU2 != null) {
                            zC = oi7.c(so3VarU2.getType(), di3Var, null);
                        } else {
                            zC = false;
                        }
                        if (zC) {
                            pair = new Pair(ak4.b, new fe1());
                        } else {
                            listK = S0.K();
                            listK.getClass();
                            if (!listK.isEmpty()) {
                                it2 = listK.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        type3 = ((bs7) it2.next()).getType();
                                        type3.getClass();
                                        if (oi7.c(type3, di3Var, null)) {
                                            pair = new Pair(ak4.b, new fe1());
                                        }
                                    }
                                }
                            }
                            pair = null;
                        }
                    }
                    if (type == null && vn3VarR == null) {
                        if (arrayList2.isEmpty()) {
                            it = arrayList2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((vn3) it.next()) != null) {
                                    }
                                } else if (pair != null) {
                                    i = 10;
                                }
                            }
                        } else if (pair != null) {
                            i = 10;
                        }
                    }
                    if (type == null) {
                        so3VarU = S0.U();
                        if (so3VarU != null) {
                            type = so3VarU.getType();
                        } else {
                            type = null;
                        }
                    }
                    i = 10;
                    arrayList3 = new ArrayList(il0.j0(arrayList2, 10));
                    i2 = 0;
                    for (Object obj : arrayList2) {
                        i3 = i2 + 1;
                        if (i2 >= 0) {
                            hl0.c0();
                            throw null;
                        }
                        type2 = (vn3) obj;
                        if (type2 == null) {
                            type2 = ((bs7) S0.K().get(i2)).getType();
                            type2.getClass();
                        }
                        arrayList3.add(type2);
                        i2 = i3;
                    }
                    if (vn3VarR == null) {
                        vn3VarR = S0.getReturnType();
                        vn3VarR.getClass();
                    }
                    S0 = ca3Var2.s0(type, arrayList3, vn3VarR, pair);
                } else {
                    ((ua3) fk6VarG2.x).t.getClass();
                }
                z2 = false;
                List<bs7> listK3 = r12.K();
                listK3.getClass();
                arrayList = new ArrayList(il0.j0(listK3, i4));
                while (r7.hasNext()) {
                    if (r95Var != null) {
                        ph7Var2 = (ph7) gl0.E0(bs7Var2.D, r95Var.b);
                    } else {
                        ph7Var2 = null;
                    }
                    z45 z45Var2 = new z45(3, bs7Var2);
                    ca3 ca3Var3 = (ca3) S0;
                    if (bs7Var2 != null) {
                        fk6VarG = ml6.g(fk6VarG2, bs7Var2.getAnnotations());
                    } else {
                        fk6VarG = fk6VarG2;
                    }
                    ArrayList arrayList7 = arrayList;
                    arrayList7.add(r(ca3Var3, bs7Var2, false, fk6VarG, vcVar2, ph7Var2, z2, z45Var2));
                    arrayList = arrayList7;
                }
                arrayList2 = arrayList;
                if (S0 instanceof rd5) {
                    rd5Var = (rd5) S0;
                } else {
                    rd5Var = null;
                }
                if (rd5Var == null) {
                    vcVar = vc.y;
                } else {
                    vcVar = vc.y;
                }
                vc vcVar4 = vcVar;
                if (r95Var != null) {
                    ph7Var = r95Var.a;
                } else {
                    ph7Var = null;
                }
                ca3 ca3Var4 = (ca3) S0;
                vn3VarR = r(ca3Var4, r12, true, fk6VarG2, vcVar4, ph7Var, false, di3.Y);
                returnType = S0.getReturnType();
                returnType.getClass();
                if (oi7.c(returnType, di3Var, null)) {
                    pair = new Pair(ak4.b, new fe1());
                } else {
                    so3VarU2 = S0.U();
                    if (so3VarU2 != null) {
                        zC = oi7.c(so3VarU2.getType(), di3Var, null);
                    } else {
                        zC = false;
                    }
                    if (zC) {
                        listK = S0.K();
                        listK.getClass();
                        if (!listK.isEmpty()) {
                            it2 = listK.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    type3 = ((bs7) it2.next()).getType();
                                    type3.getClass();
                                    if (oi7.c(type3, di3Var, null)) {
                                        pair = new Pair(ak4.b, new fe1());
                                    }
                                }
                            }
                        }
                        pair = null;
                    } else {
                        pair = new Pair(ak4.b, new fe1());
                    }
                }
                if (type == null) {
                    if (arrayList2.isEmpty()) {
                        it = arrayList2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((vn3) it.next()) != null) {
                                }
                            } else if (pair != null) {
                                i = 10;
                            }
                        }
                    } else if (pair != null) {
                        i = 10;
                    }
                }
                if (type == null) {
                    so3VarU = S0.U();
                    if (so3VarU != null) {
                        type = so3VarU.getType();
                    } else {
                        type = null;
                    }
                }
                i = 10;
                arrayList3 = new ArrayList(il0.j0(arrayList2, 10));
                i2 = 0;
                while (r3.hasNext()) {
                    i3 = i2 + 1;
                    if (i2 >= 0) {
                        hl0.c0();
                        throw null;
                    }
                    type2 = (vn3) obj;
                    if (type2 == null) {
                        type2 = ((bs7) S0.K().get(i2)).getType();
                        type2.getClass();
                    }
                    arrayList3.add(type2);
                    i2 = i3;
                }
                if (vn3VarR == null) {
                    vn3VarR = S0.getReturnType();
                    vn3VarR.getClass();
                }
                S0 = ca3Var4.s0(type, arrayList3, vn3VarR, pair);
            }
            arrayList4.add(S0);
            i4 = i;
        }
        return arrayList4;
    }

    public bq6 u(r57 r57Var, zg7 zg7Var, boolean z2, int i, boolean z3) {
        zg7 zg7VarV;
        bg1 bg1Var = (bg1) r57Var.z;
        ei7 ei7VarV = v(new xy6(bg1Var.l1(), fs7.z), r57Var, null, i);
        vn3 vn3VarB = ei7VarV.b();
        vn3VarB.getClass();
        bq6 bq6VarB = bj2.b(vn3VarB);
        if (a51.n(bq6VarB)) {
            return bq6VarB;
        }
        ei7VarV.a();
        q(bq6VarB.getAnnotations(), gd.a(zg7Var));
        if (!a51.n(bq6VarB)) {
            if (a51.n(bq6VarB)) {
                zg7VarV = bq6VarB.J();
            } else {
                zg7 zg7VarJ = bq6VarB.J();
                b57 b57Var = zg7.y;
                zg7VarJ.getClass();
                if (zg7Var.isEmpty() && zg7VarJ.isEmpty()) {
                    zg7VarV = zg7Var;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Collection collectionValues = ((ConcurrentHashMap) b57Var.x).values();
                    collectionValues.getClass();
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        fd fdVar = (fd) zg7Var.x.get(iIntValue);
                        fd fdVar2 = (fd) zg7VarJ.x.get(iIntValue);
                        if (fdVar != null) {
                            if (fdVar2 != null) {
                                cd edVar = fdVar.a;
                                cd cdVar = fdVar2.a;
                                edVar.getClass();
                                cdVar.getClass();
                                if (edVar.isEmpty()) {
                                    edVar = cdVar;
                                } else if (!cdVar.isEmpty()) {
                                    edVar = new ed(new cd[]{edVar, cdVar});
                                }
                                fdVar = new fd(edVar);
                            }
                            fdVar2 = fdVar;
                        } else if (fdVar2 == null) {
                            fdVar2 = null;
                        } else if (fdVar != null) {
                            cd edVar2 = fdVar2.a;
                            cd cdVar2 = fdVar.a;
                            edVar2.getClass();
                            cdVar2.getClass();
                            if (edVar2.isEmpty()) {
                                edVar2 = cdVar2;
                            } else if (!cdVar2.isEmpty()) {
                                edVar2 = new ed(new cd[]{edVar2, cdVar2});
                            }
                            fdVar2 = new fd(edVar2);
                        }
                        if (fdVar2 != null) {
                            arrayList.add(fdVar2);
                        }
                    }
                    zg7VarV = b57.v(arrayList);
                }
            }
            bq6VarB = bj2.u(bq6VarB, null, zg7VarV, 1);
        }
        bq6 bq6VarJ = oi7.j(bq6VarB, z2);
        if (!z3) {
            return bq6VarJ;
        }
        p4 p4Var = bg1Var.F;
        p4Var.getClass();
        return pb6.W(bq6VarJ, l70.H(ia4.b, zg7Var, p4Var, (List) r57Var.A, z2));
    }

    public ei7 v(ei7 ei7Var, r57 r57Var, ai7 ai7Var, int i) {
        fs7 fs7VarC;
        bg1 bg1Var = (bg1) r57Var.z;
        if (i > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + bg1Var.getName());
        }
        if (ei7Var.c()) {
            ai7Var.getClass();
            return oi7.k(ai7Var);
        }
        vn3 vn3VarB = ei7Var.b();
        vn3VarB.getClass();
        eh7 eh7VarL = vn3VarB.L();
        eh7VarL.getClass();
        li0 li0VarA = eh7VarL.a();
        ei7 ei7Var2 = li0VarA instanceof ai7 ? (ei7) ((Map) r57Var.B).get(li0VarA) : null;
        int i2 = 0;
        fs7 fs7Var = fs7.z;
        if (ei7Var2 == null) {
            bq6 bq6VarB = bj2.b(ei7Var.b().d0());
            if (!a51.n(bq6VarB) && oi7.c(bq6VarB, st6.H, null)) {
                eh7 eh7VarL2 = bq6VarB.L();
                li0 li0VarA2 = eh7VarL2.a();
                eh7VarL2.getParameters().size();
                bq6VarB.z().size();
                if (!(li0VarA2 instanceof ai7)) {
                    if (!(li0VarA2 instanceof bg1)) {
                        bq6 bq6VarY = y(bq6VarB, r57Var, i);
                        ji7.d(bq6VarY);
                        for (Object obj : bq6VarY.z()) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                hl0.c0();
                                throw null;
                            }
                            ei7 ei7Var3 = (ei7) obj;
                            if (!ei7Var3.c()) {
                                vn3 vn3VarB2 = ei7Var3.b();
                                vn3VarB2.getClass();
                                if (!oi7.c(vn3VarB2, st6.G, null)) {
                                }
                            }
                            i2 = i3;
                        }
                        return new xy6(bq6VarY, ei7Var.a());
                    }
                    bg1 bg1Var2 = (bg1) li0VarA2;
                    if (r57Var.L(bg1Var2)) {
                        return new xy6(au1.c(zt1.C, new String[]{bg1Var2.getName().x}), fs7Var);
                    }
                    List listZ = bq6VarB.z();
                    int i4 = 0;
                    ArrayList arrayList = new ArrayList(il0.j0(listZ, 10));
                    for (Object obj2 : listZ) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            hl0.c0();
                            throw null;
                        }
                        arrayList.add(v((ei7) obj2, r57Var, (ai7) eh7VarL2.getParameters().get(i4), i + 1));
                        i4 = i5;
                    }
                    List parameters = bg1Var2.F.getParameters();
                    ArrayList arrayList2 = new ArrayList(il0.j0(parameters, 10));
                    Iterator it = parameters.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((ai7) it.next()).a());
                    }
                    return new xy6(pb6.W(u(new r57(r57Var, bg1Var2, arrayList, x14.a0(gl0.h1(arrayList2, arrayList)), 22), bq6VarB.J(), bq6VarB.N(), i + 1, false), y(bq6VarB, r57Var, i)), ei7Var.a());
                }
            }
            return ei7Var;
        }
        if (ei7Var2.c()) {
            ai7Var.getClass();
            return oi7.k(ai7Var);
        }
        ln7 ln7VarD0 = ei7Var2.b().d0();
        fs7 fs7VarA = ei7Var2.a();
        fs7VarA.getClass();
        fs7 fs7VarA2 = ei7Var.a();
        fs7VarA2.getClass();
        if (fs7VarA2 != fs7VarA && fs7VarA2 != fs7Var && fs7VarA == fs7Var) {
            fs7VarA = fs7VarA2;
        }
        if (ai7Var == null || (fs7VarC = ai7Var.C()) == null) {
            fs7VarC = fs7Var;
        }
        if (fs7VarC == fs7VarA || fs7VarC == fs7Var || fs7VarA != fs7Var) {
            fs7Var = fs7VarA;
        }
        q(vn3VarB.getAnnotations(), ln7VarD0.getAnnotations());
        bq6 bq6VarJ = oi7.j(bj2.b(ln7VarD0), vn3VarB.N());
        zg7 zg7VarJ = vn3VarB.J();
        if (!a51.n(bq6VarJ)) {
            if (a51.n(bq6VarJ)) {
                zg7VarJ = bq6VarJ.J();
            } else {
                zg7 zg7VarJ2 = bq6VarJ.J();
                zg7VarJ.getClass();
                b57 b57Var = zg7.y;
                zg7VarJ2.getClass();
                if (!zg7VarJ.isEmpty() || !zg7VarJ2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Collection collectionValues = ((ConcurrentHashMap) b57Var.x).values();
                    collectionValues.getClass();
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        int iIntValue = ((Number) it2.next()).intValue();
                        fd fdVar = (fd) zg7VarJ.x.get(iIntValue);
                        fd fdVar2 = (fd) zg7VarJ2.x.get(iIntValue);
                        if (fdVar != null) {
                            if (fdVar2 != null) {
                                cd edVar = fdVar.a;
                                cd cdVar = fdVar2.a;
                                edVar.getClass();
                                cdVar.getClass();
                                if (edVar.isEmpty()) {
                                    edVar = cdVar;
                                } else if (!cdVar.isEmpty()) {
                                    edVar = new ed(new cd[]{edVar, cdVar});
                                }
                                fdVar = new fd(edVar);
                            }
                            fdVar2 = fdVar;
                        } else if (fdVar2 == null) {
                            fdVar2 = null;
                        } else if (fdVar != null) {
                            cd edVar2 = fdVar2.a;
                            cd cdVar2 = fdVar.a;
                            edVar2.getClass();
                            cdVar2.getClass();
                            if (edVar2.isEmpty()) {
                                edVar2 = cdVar2;
                            } else if (!cdVar2.isEmpty()) {
                                edVar2 = new ed(new cd[]{edVar2, cdVar2});
                            }
                            fdVar2 = new fd(edVar2);
                        }
                        if (fdVar2 != null) {
                            arrayList3.add(fdVar2);
                        }
                    }
                    zg7VarJ = b57.v(arrayList3);
                }
            }
            bq6VarJ = bj2.u(bq6VarJ, null, zg7VarJ, 1);
        }
        return new xy6(bq6VarJ, fs7Var);
    }

    public bq6 y(bq6 bq6Var, r57 r57Var, int i) {
        eh7 eh7VarL = bq6Var.L();
        List listZ = bq6Var.z();
        ArrayList arrayList = new ArrayList(il0.j0(listZ, 10));
        int i2 = 0;
        for (Object obj : listZ) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                hl0.c0();
                throw null;
            }
            ei7 ei7Var = (ei7) obj;
            ei7 ei7VarV = v(ei7Var, r57Var, (ai7) eh7VarL.getParameters().get(i2), i + 1);
            if (!ei7VarV.c()) {
                ei7VarV = new xy6(oi7.i(ei7VarV.b(), ei7Var.b().N()), ei7VarV.a());
            }
            arrayList.add(ei7VarV);
            i2 = i3;
        }
        return bj2.u(bq6Var, arrayList, null, 2);
    }

    public /* synthetic */ ra4(int i) {
        this.x = i;
    }

    public void clear() {
    }
}
