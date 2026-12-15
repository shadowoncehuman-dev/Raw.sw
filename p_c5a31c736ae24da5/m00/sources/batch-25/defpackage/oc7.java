package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ScrollView;
import android.widget.TextView;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oc7 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public oc7(yh yhVar, oc7 oc7Var, List list, String str, String str2) {
        Map linkedHashMap;
        this.a = 4;
        list.getClass();
        this.b = yhVar;
        this.c = oc7Var;
        this.d = str;
        this.e = str2;
        iw3 iw3Var = (iw3) ((df1) yhVar.a).a;
        int i = 0;
        this.f = iw3Var.c(new mh7(this, i));
        this.g = iw3Var.c(new mh7(this, 1));
        if (list.isEmpty()) {
            linkedHashMap = er1.x;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                xf5 xf5Var = (xf5) it.next();
                linkedHashMap.put(Integer.valueOf(xf5Var.A), new cg1((yh) this.b, xf5Var, i));
                i++;
            }
        }
        this.h = linkedHashMap;
    }

    public static bq6 a(bq6 bq6Var, vn3 vn3Var) {
        gn3 gn3VarR = ml6.r(bq6Var);
        cd annotations = bq6Var.getAnnotations();
        vn3 vn3VarS = to.s(bq6Var);
        List listO = to.o(bq6Var);
        List listY0 = gl0.y0(to.v(bq6Var));
        ArrayList arrayList = new ArrayList(il0.j0(listY0, 10));
        Iterator it = listY0.iterator();
        while (it.hasNext()) {
            arrayList.add(((ei7) it.next()).b());
        }
        return to.f(gn3VarR, annotations, vn3VarS, listO, arrayList, vn3Var, true).o0(bq6Var.N());
    }

    public static final ArrayList e(sf5 sf5Var, oc7 oc7Var) {
        List list = sf5Var.A;
        list.getClass();
        sf5 sf5VarT = l70.t(sf5Var, (ki7) ((yh) oc7Var.b).d);
        Iterable iterableE = sf5VarT != null ? e(sf5VarT, oc7Var) : null;
        if (iterableE == null) {
            iterableE = dr1.x;
        }
        return gl0.N0(list, iterableE);
    }

    public static zg7 f(List list, cd cdVar) {
        zg7 zg7VarV;
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((gc1) it.next()).getClass();
            if (cdVar.isEmpty()) {
                zg7.y.getClass();
                zg7VarV = zg7.z;
            } else {
                b57 b57Var = zg7.y;
                List listS = hl0.S(new fd(cdVar));
                b57Var.getClass();
                zg7VarV = b57.v(listS);
            }
            arrayList.add(zg7VarV);
        }
        ArrayList arrayListK0 = il0.k0(arrayList);
        zg7.y.getClass();
        return b57.v(arrayListK0);
    }

    public static final if4 h(oc7 oc7Var, sf5 sf5Var, int i) {
        yh yhVar = (yh) oc7Var.b;
        uh0 uh0VarN = yh7.n((wi4) yhVar.b, i);
        dj6<sf5> dj6VarT = ij6.T(sf5Var, new mh7(oc7Var, 2));
        ArrayList arrayList = new ArrayList();
        for (sf5 sf5Var2 : dj6VarT) {
            sf5Var2.getClass();
            arrayList.add(Integer.valueOf(sf5Var2.A.size()));
        }
        int iO = ij6.O(ij6.T(uh0VarN, nh7.y));
        while (arrayList.size() < iO) {
            arrayList.add(0);
        }
        return ((r57) ((df1) yhVar.a).l).s(uh0VarN, arrayList);
    }

    public ai7 b(int i) {
        ai7 ai7Var = (ai7) ((Map) this.h).get(Integer.valueOf(i));
        if (ai7Var != null) {
            return ai7Var;
        }
        oc7 oc7Var = (oc7) this.c;
        if (oc7Var != null) {
            return oc7Var.b(i);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008c */
    public void c(AtomicBoolean atomicBoolean) throws Throwable {
        Throwable th;
        Bitmap bitmapD;
        boolean z;
        Bitmap bitmap;
        int height;
        Bitmap bitmap2;
        Boolean bool = ((ly7) this.h).j;
        AtomicReference atomicReference = (AtomicReference) this.e;
        AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.g;
        View view = (View) this.c;
        try {
            if (atomicBoolean.get()) {
                atomicBoolean2.set(true);
                atomicBoolean.get();
                return;
            }
            int width = view.getWidth();
            int height2 = view.getHeight();
            if (width <= 0 || height2 <= 0) {
                throw new RuntimeException("Impossible to snapshot the view: view is invalid");
            }
            ArrayList arrayList = new ArrayList();
            try {
                ScrollView scrollView = (bool.booleanValue() && (view instanceof ScrollView)) ? (ScrollView) view : null;
                if (bool.booleanValue() && scrollView == null) {
                    r41 r41Var = ly7.n;
                    Log.w("ly7", "snapshotContentContainer requested but ref is not a ScrollView (got " + view.getClass().getName() + "); capturing the visible bounds instead.");
                }
                if (scrollView != null) {
                    height = 0;
                    for (int i = 0; i < scrollView.getChildCount(); i++) {
                        height += scrollView.getChildAt(i).getHeight();
                    }
                    if (height <= 0) {
                        height = height2;
                    }
                } else {
                    height = height2;
                }
                ((AtomicReference) this.b).set(new Point(width, height));
                bitmapD = ly7.d(width, height);
                try {
                    ((AtomicReference) this.d).set(bitmapD);
                    atomicReference.set(bitmapD);
                    Canvas canvas = new Canvas(bitmapD);
                    ((AtomicReference) this.f).set(canvas);
                    try {
                        ViewGroup.LayoutParams layoutParams = scrollView != null ? scrollView.getLayoutParams() : null;
                        int i2 = layoutParams != null ? layoutParams.width : 0;
                        int i3 = layoutParams != null ? layoutParams.height : 0;
                        int scrollX = scrollView != null ? scrollView.getScrollX() : 0;
                        int scrollY = scrollView != null ? scrollView.getScrollY() : 0;
                        try {
                            if (scrollView != null) {
                                if (layoutParams != null) {
                                    layoutParams.width = width;
                                    layoutParams.height = height;
                                    scrollView.setLayoutParams(layoutParams);
                                }
                                scrollView.scrollTo(0, 0);
                                ly7.i(scrollView, width, height);
                            }
                            ly7.k(view, arrayList);
                            view.draw(canvas);
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((View) it.next()).setLayerType(0, null);
                            }
                            if (scrollView != null) {
                                if (layoutParams != null) {
                                    layoutParams.width = i2;
                                    layoutParams.height = i3;
                                    scrollView.setLayoutParams(layoutParams);
                                }
                                ly7.i(scrollView, width, height2);
                                scrollView.scrollTo(scrollX, scrollY);
                            }
                            atomicBoolean2.set(true);
                            if (!atomicBoolean.get() || bitmapD == null || (bitmap2 = (Bitmap) atomicReference.getAndSet(null)) == null) {
                                return;
                            }
                            ly7.l(bitmap2);
                        } catch (Throwable th2) {
                            int i4 = scrollX;
                            int i5 = scrollY;
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                ((View) it2.next()).setLayerType(0, null);
                            }
                            if (scrollView != null) {
                                if (layoutParams != null) {
                                    layoutParams.width = i2;
                                    layoutParams.height = i3;
                                    scrollView.setLayoutParams(layoutParams);
                                }
                                ly7.i(scrollView, width, height2);
                                scrollView.scrollTo(i4, i5);
                            }
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z = true;
                        atomicBoolean2.set(z);
                        if (atomicBoolean.get()) {
                            ly7.l(bitmap);
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z = true;
                    atomicBoolean2.set(z);
                    if (atomicBoolean.get() && bitmapD != null && (bitmap = (Bitmap) atomicReference.getAndSet(null)) != null) {
                        ly7.l(bitmap);
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                z = true;
                bitmapD = null;
            }
        } catch (Throwable th6) {
            th = th6;
            bitmapD = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02ba */
    /* JADX WARN: Code duplicated, block: B:105:0x02ca */
    /* JADX WARN: Code duplicated, block: B:107:0x02d9 */
    /* JADX WARN: Code duplicated, block: B:109:0x02dc */
    /* JADX WARN: Code duplicated, block: B:110:0x02e0 */
    /* JADX WARN: Code duplicated, block: B:113:0x02fc */
    /* JADX WARN: Code duplicated, block: B:115:0x030a */
    /* JADX WARN: Code duplicated, block: B:116:0x030f */
    /* JADX WARN: Code duplicated, block: B:120:0x031a */
    /* JADX WARN: Code duplicated, block: B:127:0x0337 */
    /* JADX WARN: Code duplicated, block: B:128:0x033c */
    /* JADX WARN: Code duplicated, block: B:131:0x0349 */
    /* JADX WARN: Code duplicated, block: B:138:0x036f */
    /* JADX WARN: Code duplicated, block: B:139:0x0372 */
    /* JADX WARN: Code duplicated, block: B:141:0x0376 */
    /* JADX WARN: Code duplicated, block: B:142:0x037b */
    /* JADX WARN: Code duplicated, block: B:145:0x0385 */
    /* JADX WARN: Code duplicated, block: B:146:0x038a */
    /* JADX WARN: Code duplicated, block: B:148:0x0390 */
    /* JADX WARN: Code duplicated, block: B:149:0x039c */
    /* JADX WARN: Code duplicated, block: B:150:0x039e */
    /* JADX WARN: Code duplicated, block: B:152:0x03b0 */
    /* JADX WARN: Code duplicated, block: B:154:0x03b7 */
    /* JADX WARN: Code duplicated, block: B:155:0x03b9 */
    /* JADX WARN: Code duplicated, block: B:159:0x03c7 */
    /* JADX WARN: Code duplicated, block: B:160:0x03ca */
    /* JADX WARN: Code duplicated, block: B:162:0x03cf */
    /* JADX WARN: Code duplicated, block: B:163:0x03d6 */
    /* JADX WARN: Code duplicated, block: B:165:0x03da */
    /* JADX WARN: Code duplicated, block: B:167:0x03e4 */
    /* JADX WARN: Code duplicated, block: B:169:0x0214 */
    /* JADX WARN: Code duplicated, block: B:170:0x01bf */
    /* JADX WARN: Code duplicated, block: B:44:0x012e */
    /* JADX WARN: Code duplicated, block: B:46:0x0147 */
    /* JADX WARN: Code duplicated, block: B:49:0x017b */
    /* JADX WARN: Code duplicated, block: B:51:0x0183 */
    /* JADX WARN: Code duplicated, block: B:53:0x019a */
    /* JADX WARN: Code duplicated, block: B:54:0x019c */
    /* JADX WARN: Code duplicated, block: B:55:0x01aa */
    /* JADX WARN: Code duplicated, block: B:57:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:59:0x01bb */
    /* JADX WARN: Code duplicated, block: B:60:0x01bd */
    /* JADX WARN: Code duplicated, block: B:63:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:65:0x01c6 */
    /* JADX WARN: Code duplicated, block: B:67:0x01cc */
    /* JADX WARN: Code duplicated, block: B:68:0x01cf */
    /* JADX WARN: Code duplicated, block: B:69:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:72:0x01da */
    /* JADX WARN: Code duplicated, block: B:73:0x01dd */
    /* JADX WARN: Code duplicated, block: B:75:0x01e2 */
    /* JADX WARN: Code duplicated, block: B:76:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:78:0x01ed */
    /* JADX WARN: Code duplicated, block: B:79:0x0201 */
    public bq6 d(sf5 sf5Var, boolean z) {
        eh7 eh7VarD;
        li0 li0VarH;
        Object next;
        int i;
        zg7 zg7VarF;
        ArrayList arrayList;
        int i2;
        List listB1;
        boolean zBooleanValue;
        boolean z2;
        bq6 bq6VarG;
        sc1 sc1VarQ;
        int size;
        bq6 bq6VarG2;
        li0 li0VarA;
        dl2 dl2VarP;
        ei7 ei7Var;
        vn3 vn3VarB;
        li0 li0VarA2;
        nf2 nf2VarG;
        vn3 vn3VarB2;
        db0 db0Var;
        nf2 nf2VarC;
        int size2;
        int i3;
        sf5 sf5VarB;
        int i4;
        qf5 qf5Var;
        ai7 ai7Var;
        pf5 pf5Var;
        int iOrdinal;
        fs7 fs7Var;
        int i5;
        sf5 sf5VarB2;
        ei7 xy6Var;
        ei7 xy6Var2;
        yh yhVar = (yh) this.b;
        ki7 ki7Var = (ki7) yhVar.d;
        f51 f51Var = (f51) yhVar.c;
        df1 df1Var = (df1) yhVar.a;
        sf5Var.getClass();
        if (sf5Var.p()) {
            if (yh7.n((wi4) yhVar.b, sf5Var.F).c) {
                ((v60) ((df1) yhVar.a).g).getClass();
            }
        } else if ((sf5Var.z & 128) == 128) {
            if (yh7.n((wi4) yhVar.b, sf5Var.I).c) {
                ((v60) ((df1) yhVar.a).g).getClass();
            }
        }
        boolean z3 = false;
        if (!sf5Var.p()) {
            int i6 = sf5Var.z;
            if ((i6 & 32) == 32) {
                li0VarH = b(sf5Var.G);
                if (li0VarH == null) {
                    au1 au1Var = au1.a;
                    eh7VarD = au1.d(zt1.L, new String[]{String.valueOf(sf5Var.G), (String) this.e});
                }
            } else if ((i6 & 64) == 64) {
                String string = ((wi4) yhVar.b).getString(sf5Var.H);
                Iterator it = gl0.b1(((Map) this.h).values()).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!t73.d(((ai7) next).getName().b(), string));
                ai7 ai7Var2 = (ai7) next;
                if (ai7Var2 == null) {
                    au1 au1Var2 = au1.a;
                    eh7VarD = au1.d(zt1.M, new String[]{string, f51Var.toString()});
                } else {
                    li0VarH = ai7Var2;
                }
            } else if ((i6 & 128) == 128) {
                li0VarH = (li0) ((t52) this.g).invoke(Integer.valueOf(sf5Var.I));
                if (li0VarH == null) {
                    li0VarH = h(this, sf5Var, sf5Var.I);
                }
            } else {
                au1 au1Var3 = au1.a;
                eh7VarD = au1.d(zt1.O, new String[0]);
            }
            i = 1;
            if (au1.f(eh7VarD.a())) {
                au1 au1Var4 = au1.a;
                return au1.e(zt1.T, dr1.x, eh7VarD, (String[]) Arrays.copyOf(new String[]{eh7VarD.toString()}, 1));
            }
            ef1 ef1Var = new ef1((iw3) df1Var.a, new t4(this, sf5Var, 24, z3));
            zg7VarF = f((List) df1Var.r, ef1Var);
            ArrayList arrayListE = e(sf5Var, this);
            arrayList = new ArrayList(il0.j0(arrayListE, 10));
            i2 = 0;
            for (Object obj : arrayListE) {
                i4 = i2 + 1;
                if (i2 >= 0) {
                    hl0.c0();
                    throw null;
                }
                qf5Var = (qf5) obj;
                List parameters = eh7VarD.getParameters();
                parameters.getClass();
                ai7Var = (ai7) gl0.E0(i2, parameters);
                pf5Var = qf5Var.z;
                if (pf5Var == pf5.STAR) {
                    pf5Var.getClass();
                    iOrdinal = pf5Var.ordinal();
                    if (iOrdinal != 0) {
                        fs7Var = fs7.A;
                    } else if (iOrdinal != i) {
                        fs7Var = fs7.B;
                    } else {
                        if (iOrdinal != 2) {
                            if (iOrdinal != 3) {
                                c82.b();
                                return null;
                            }
                            c82.k(pf5Var, "Only IN, OUT and INV are supported. Actual argument: ");
                            return null;
                        }
                        fs7Var = fs7.z;
                    }
                    i5 = qf5Var.y;
                    if ((i5 & 2) == 2) {
                        sf5VarB2 = qf5Var.A;
                    } else if ((i5 & 4) == 4) {
                        sf5VarB2 = ki7Var.b(qf5Var.B);
                    } else {
                        sf5VarB2 = null;
                    }
                    if (sf5VarB2 == null) {
                        xy6Var2 = new xy6(au1.c(zt1.Y, new String[]{qf5Var.toString()}));
                    } else {
                        xy6Var = new xy6(g(sf5VarB2), fs7Var);
                        xy6Var2 = xy6Var;
                    }
                } else if (ai7Var == null) {
                    xy6Var2 = new wy6(((nf4) df1Var.b).g());
                } else {
                    xy6Var = new xy6(ai7Var);
                    xy6Var2 = xy6Var;
                }
                arrayList.add(xy6Var2);
                i2 = i4;
                i = 1;
            }
            listB1 = gl0.b1(arrayList);
            li0 li0VarA3 = eh7VarD.a();
            if (z || !(li0VarA3 instanceof bg1)) {
                zBooleanValue = ya2.a.c(sf5Var.N).booleanValue();
                z2 = sf5Var.B;
                if (zBooleanValue) {
                    size = eh7VarD.getParameters().size() - listB1.size();
                    if (size == 0) {
                        bq6VarG2 = l70.G(zg7VarF, eh7VarD, listB1, z2);
                        li0VarA = bq6VarG2.L().a();
                        if (li0VarA != null) {
                            dl2VarP = to.p(li0VarA);
                        } else {
                            dl2VarP = null;
                        }
                        if (t73.d(dl2VarP, zk2.c) || (ei7Var = (ei7) gl0.K0(to.v(bq6VarG2))) == null || (vn3VarB = ei7Var.b()) == null) {
                            bq6VarG2 = null;
                        } else {
                            li0VarA2 = vn3VarB.L().a();
                            if (li0VarA2 != null) {
                                nf2VarG = af1.g(li0VarA2);
                            } else {
                                nf2VarG = null;
                            }
                            if (vn3VarB.z().size() == 1 && (t73.d(nf2VarG, vy6.g) || t73.d(nf2VarG, oh7.a))) {
                                vn3VarB2 = ((ei7) gl0.R0(vn3VarB.z())).b();
                                vn3VarB2.getClass();
                                if (f51Var instanceof db0) {
                                    db0Var = (db0) f51Var;
                                } else {
                                    db0Var = null;
                                }
                                if (db0Var != null) {
                                    nf2VarC = af1.c(db0Var);
                                } else {
                                    nf2VarC = null;
                                }
                                if (t73.d(nf2VarC, g47.a)) {
                                    bq6VarG2 = a(bq6VarG2, vn3VarB2);
                                } else {
                                    bq6VarG2 = a(bq6VarG2, vn3VarB2);
                                }
                            }
                        }
                    } else if (size != 1 && (size2 = listB1.size() - 1) >= 0) {
                        eh7 eh7VarO = eh7VarD.g().w(size2).o();
                        eh7VarO.getClass();
                        bq6VarG2 = l70.G(zg7VarF, eh7VarO, listB1, z2);
                    } else {
                        bq6VarG2 = null;
                    }
                    if (bq6VarG2 == null) {
                        au1 au1Var5 = au1.a;
                        bq6VarG = au1.e(zt1.N, listB1, eh7VarD, new String[0]);
                    } else {
                        bq6VarG = bq6VarG2;
                    }
                } else {
                    bq6VarG = l70.G(zg7VarF, eh7VarD, listB1, z2);
                    if (ya2.b.c(sf5Var.N).booleanValue()) {
                        sc1VarQ = pr2.q(bq6VarG, true);
                        if (sc1VarQ == null) {
                            jf4.r(bq6VarG, "null DefinitelyNotNullType for '");
                            return null;
                        }
                        bq6VarG = sc1VarQ;
                    }
                }
            } else {
                bg1 bg1Var = (bg1) li0VarA3;
                ra4 ra4Var = new ra4(10);
                List parameters2 = bg1Var.F.getParameters();
                ArrayList arrayList2 = new ArrayList(il0.j0(parameters2, 10));
                Iterator it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ai7) it2.next()).a());
                }
                r57 r57Var = new r57(null, bg1Var, listB1, x14.a0(gl0.h1(arrayList2, listB1)), 22);
                zg7.y.getClass();
                zg7 zg7Var = zg7.z;
                zg7Var.getClass();
                bq6 bq6VarU = ra4Var.u(r57Var, zg7Var, false, 0, true);
                List list = (List) df1Var.r;
                ArrayList arrayListL0 = gl0.L0(ef1Var, bq6VarU.getAnnotations());
                bq6VarG = bq6VarU.o0(oi7.e(bq6VarU) || sf5Var.B).q0(f(list, arrayListL0.isEmpty() ? pr2.y : new ed(0, arrayListL0)));
            }
            i3 = sf5Var.z;
            if ((i3 & 1024) == 1024) {
                sf5VarB = sf5Var.L;
            } else if ((i3 & 2048) == 2048) {
                sf5VarB = ki7Var.b(sf5Var.M);
            } else {
                sf5VarB = null;
            }
            if (sf5VarB != null) {
                return pb6.W(bq6VarG, d(sf5VarB, false));
            }
            return bq6VarG;
        }
        li0VarH = (li0) ((t52) this.f).invoke(Integer.valueOf(sf5Var.F));
        if (li0VarH == null) {
            li0VarH = h(this, sf5Var, sf5Var.F);
        }
        eh7VarD = li0VarH.o();
        eh7VarD.getClass();
        i = 1;
        if (au1.f(eh7VarD.a())) {
            au1 au1Var6 = au1.a;
            return au1.e(zt1.T, dr1.x, eh7VarD, (String[]) Arrays.copyOf(new String[]{eh7VarD.toString()}, 1));
        }
        ef1 ef1Var2 = new ef1((iw3) df1Var.a, new t4(this, sf5Var, 24, z3));
        zg7VarF = f((List) df1Var.r, ef1Var2);
        ArrayList arrayListE2 = e(sf5Var, this);
        arrayList = new ArrayList(il0.j0(arrayListE2, 10));
        i2 = 0;
        while (r10.hasNext()) {
            i4 = i2 + 1;
            if (i2 >= 0) {
                hl0.c0();
                throw null;
            }
            qf5Var = (qf5) obj;
            List parameters3 = eh7VarD.getParameters();
            parameters3.getClass();
            ai7Var = (ai7) gl0.E0(i2, parameters3);
            pf5Var = qf5Var.z;
            if (pf5Var == pf5.STAR) {
                pf5Var.getClass();
                iOrdinal = pf5Var.ordinal();
                if (iOrdinal != 0) {
                    fs7Var = fs7.A;
                } else if (iOrdinal != i) {
                    fs7Var = fs7.B;
                } else {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            c82.b();
                            return null;
                        }
                        c82.k(pf5Var, "Only IN, OUT and INV are supported. Actual argument: ");
                        return null;
                    }
                    fs7Var = fs7.z;
                }
                i5 = qf5Var.y;
                if ((i5 & 2) == 2) {
                    sf5VarB2 = qf5Var.A;
                } else if ((i5 & 4) == 4) {
                    sf5VarB2 = ki7Var.b(qf5Var.B);
                } else {
                    sf5VarB2 = null;
                }
                if (sf5VarB2 == null) {
                    xy6Var2 = new xy6(au1.c(zt1.Y, new String[]{qf5Var.toString()}));
                } else {
                    xy6Var = new xy6(g(sf5VarB2), fs7Var);
                    xy6Var2 = xy6Var;
                }
            } else if (ai7Var == null) {
                xy6Var2 = new wy6(((nf4) df1Var.b).g());
            } else {
                xy6Var = new xy6(ai7Var);
                xy6Var2 = xy6Var;
            }
            arrayList.add(xy6Var2);
            i2 = i4;
            i = 1;
        }
        listB1 = gl0.b1(arrayList);
        li0 li0VarA4 = eh7VarD.a();
        if (z) {
            zBooleanValue = ya2.a.c(sf5Var.N).booleanValue();
            z2 = sf5Var.B;
            if (zBooleanValue) {
                size = eh7VarD.getParameters().size() - listB1.size();
                if (size == 0) {
                    bq6VarG2 = l70.G(zg7VarF, eh7VarD, listB1, z2);
                    li0VarA = bq6VarG2.L().a();
                    if (li0VarA != null) {
                        dl2VarP = to.p(li0VarA);
                    } else {
                        dl2VarP = null;
                    }
                    if (t73.d(dl2VarP, zk2.c)) {
                        bq6VarG2 = null;
                    } else {
                        li0VarA2 = vn3VarB.L().a();
                        if (li0VarA2 != null) {
                            nf2VarG = af1.g(li0VarA2);
                        } else {
                            nf2VarG = null;
                        }
                        if (vn3VarB.z().size() == 1) {
                            vn3VarB2 = ((ei7) gl0.R0(vn3VarB.z())).b();
                            vn3VarB2.getClass();
                            if (f51Var instanceof db0) {
                                db0Var = (db0) f51Var;
                            } else {
                                db0Var = null;
                            }
                            if (db0Var != null) {
                                nf2VarC = af1.c(db0Var);
                            } else {
                                nf2VarC = null;
                            }
                            if (t73.d(nf2VarC, g47.a)) {
                                bq6VarG2 = a(bq6VarG2, vn3VarB2);
                            } else {
                                bq6VarG2 = a(bq6VarG2, vn3VarB2);
                            }
                        }
                    }
                } else if (size != 1) {
                    bq6VarG2 = null;
                } else {
                    eh7 eh7VarO2 = eh7VarD.g().w(size2).o();
                    eh7VarO2.getClass();
                    bq6VarG2 = l70.G(zg7VarF, eh7VarO2, listB1, z2);
                }
                if (bq6VarG2 == null) {
                    au1 au1Var7 = au1.a;
                    bq6VarG = au1.e(zt1.N, listB1, eh7VarD, new String[0]);
                } else {
                    bq6VarG = bq6VarG2;
                }
            } else {
                bq6VarG = l70.G(zg7VarF, eh7VarD, listB1, z2);
                if (ya2.b.c(sf5Var.N).booleanValue()) {
                    sc1VarQ = pr2.q(bq6VarG, true);
                    if (sc1VarQ == null) {
                        jf4.r(bq6VarG, "null DefinitelyNotNullType for '");
                        return null;
                    }
                    bq6VarG = sc1VarQ;
                }
            }
        } else {
            zBooleanValue = ya2.a.c(sf5Var.N).booleanValue();
            z2 = sf5Var.B;
            if (zBooleanValue) {
                size = eh7VarD.getParameters().size() - listB1.size();
                if (size == 0) {
                    bq6VarG2 = l70.G(zg7VarF, eh7VarD, listB1, z2);
                    li0VarA = bq6VarG2.L().a();
                    if (li0VarA != null) {
                        dl2VarP = to.p(li0VarA);
                    } else {
                        dl2VarP = null;
                    }
                    if (t73.d(dl2VarP, zk2.c)) {
                        bq6VarG2 = null;
                    } else {
                        li0VarA2 = vn3VarB.L().a();
                        if (li0VarA2 != null) {
                            nf2VarG = af1.g(li0VarA2);
                        } else {
                            nf2VarG = null;
                        }
                        if (vn3VarB.z().size() == 1) {
                            vn3VarB2 = ((ei7) gl0.R0(vn3VarB.z())).b();
                            vn3VarB2.getClass();
                            if (f51Var instanceof db0) {
                                db0Var = (db0) f51Var;
                            } else {
                                db0Var = null;
                            }
                            if (db0Var != null) {
                                nf2VarC = af1.c(db0Var);
                            } else {
                                nf2VarC = null;
                            }
                            if (t73.d(nf2VarC, g47.a)) {
                                bq6VarG2 = a(bq6VarG2, vn3VarB2);
                            } else {
                                bq6VarG2 = a(bq6VarG2, vn3VarB2);
                            }
                        }
                    }
                } else if (size != 1) {
                    bq6VarG2 = null;
                } else {
                    eh7 eh7VarO3 = eh7VarD.g().w(size2).o();
                    eh7VarO3.getClass();
                    bq6VarG2 = l70.G(zg7VarF, eh7VarO3, listB1, z2);
                }
                if (bq6VarG2 == null) {
                    au1 au1Var8 = au1.a;
                    bq6VarG = au1.e(zt1.N, listB1, eh7VarD, new String[0]);
                } else {
                    bq6VarG = bq6VarG2;
                }
            } else {
                bq6VarG = l70.G(zg7VarF, eh7VarD, listB1, z2);
                if (ya2.b.c(sf5Var.N).booleanValue()) {
                    sc1VarQ = pr2.q(bq6VarG, true);
                    if (sc1VarQ == null) {
                        jf4.r(bq6VarG, "null DefinitelyNotNullType for '");
                        return null;
                    }
                    bq6VarG = sc1VarQ;
                }
            }
        }
        i3 = sf5Var.z;
        if ((i3 & 1024) == 1024) {
            sf5VarB = sf5Var.L;
        } else if ((i3 & 2048) == 2048) {
            sf5VarB = ki7Var.b(sf5Var.M);
        } else {
            sf5VarB = null;
        }
        if (sf5VarB != null) {
            return pb6.W(bq6VarG, d(sf5VarB, false));
        }
        return bq6VarG;
    }

    public vn3 g(sf5 sf5Var) {
        sf5 sf5VarB;
        yh yhVar = (yh) this.b;
        sf5Var.getClass();
        if ((sf5Var.z & 2) != 2) {
            return d(sf5Var, true);
        }
        String string = ((wi4) yhVar.b).getString(sf5Var.C);
        bq6 bq6VarD = d(sf5Var, true);
        ki7 ki7Var = (ki7) yhVar.d;
        int i = sf5Var.z;
        if ((i & 4) == 4) {
            sf5VarB = sf5Var.D;
        } else {
            sf5VarB = (i & 8) == 8 ? ki7Var.b(sf5Var.E) : null;
        }
        sf5VarB.getClass();
        return ((bb2) ((df1) yhVar.a).j).z0(sf5Var, string, bq6VarD, d(sf5VarB, true));
    }

    public String toString() {
        switch (this.a) {
            case 4:
                String str = (String) this.d;
                oc7 oc7Var = (oc7) this.c;
                return str.concat(oc7Var == null ? "" : ". Child of ".concat((String) oc7Var.d));
            default:
                return super.toString();
        }
    }

    public oc7() {
        this.a = 6;
        this.b = new AtomicBoolean();
        this.c = null;
        this.d = new HashMap(16, 1.0f);
        this.e = new HashMap(16, 1.0f);
        this.f = new HashMap(16, 1.0f);
        this.g = new HashMap(16, 1.0f);
        this.h = null;
    }

    public /* synthetic */ oc7(int i) {
        this.a = i;
    }

    public oc7(Context context) {
        this.a = 0;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.e = layoutParams;
        this.f = new Rect();
        this.g = new int[2];
        this.h = new int[2];
        this.b = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.c = viewInflate;
        this.d = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(oc7.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public oc7(ao2 ao2Var, ao2 ao2Var2, ao2 ao2Var3, ao2 ao2Var4, hs1 hs1Var, hs1 hs1Var2) {
        this.a = 2;
        this.h = lq7.M(150, new k66(this));
        this.b = ao2Var;
        this.c = ao2Var2;
        this.d = ao2Var3;
        this.e = ao2Var4;
        this.f = hs1Var;
        this.g = hs1Var2;
    }

    public oc7(ly7 ly7Var, View view, AtomicReference atomicReference, AtomicReference atomicReference2, AtomicReference atomicReference3, AtomicReference atomicReference4, AtomicBoolean atomicBoolean) {
        this.a = 5;
        this.h = ly7Var;
        this.c = view;
        this.b = atomicReference;
        this.d = atomicReference2;
        this.e = atomicReference3;
        this.f = atomicReference4;
        this.g = atomicBoolean;
    }
}
