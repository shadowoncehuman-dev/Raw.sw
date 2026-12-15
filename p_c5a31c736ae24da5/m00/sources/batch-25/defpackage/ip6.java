package defpackage;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.view.MenuItem;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ip6 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ip6(Context context, Looper looper, j57 j57Var) {
        this.c = new ca7(context.getApplicationContext());
        this.d = j57Var.a(looper, null);
        this.e = j57Var.a(Looper.getMainLooper(), null);
    }

    public static void a(Object obj, ArrayList arrayList, c1 c1Var) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) c1Var.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next(), arrayList, c1Var);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053 */
    /* JADX WARN: Code duplicated, block: B:28:0x005d */
    /* JADX WARN: Code duplicated, block: B:72:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static zq4 b(ai7 ai7Var) {
        ?? arrayList;
        yq4 yq4Var;
        ai7Var.getClass();
        if (!(ai7Var instanceof vp3)) {
            return null;
        }
        List<zn3> upperBounds = ((v4) ai7Var).getUpperBounds();
        if (upperBounds.isEmpty()) {
            return null;
        }
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            if (!q58.b0((zn3) it.next())) {
                if (!upperBounds.isEmpty()) {
                    Iterator it2 = upperBounds.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            if (upperBounds.isEmpty()) {
                                return null;
                            }
                            for (zn3 zn3Var : upperBounds) {
                                zn3Var.getClass();
                            }
                            return null;
                        }
                        if (c((zn3) it2.next()) != null) {
                            arrayList = upperBounds;
                        }
                    }
                } else {
                    if (upperBounds.isEmpty()) {
                        return null;
                    }
                    do {
                        if (!r0.hasNext()) {
                            return null;
                        }
                        zn3Var.getClass();
                    } while (sn2.k((vn3) zn3Var) == null);
                    arrayList = new ArrayList();
                    for (zn3 zn3Var2 : upperBounds) {
                        zn3Var2.getClass();
                        vn3 vn3VarK = sn2.k((vn3) zn3Var2);
                        if (vn3VarK != null) {
                            arrayList.add(vn3VarK);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    yq4Var = yq4.y;
                    break;
                }
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        yq4Var = yq4.y;
                        break;
                    }
                    if (!q58.i0((zn3) it3.next())) {
                        yq4Var = yq4.z;
                        break;
                    }
                }
                return new zq4(yq4Var, arrayList != upperBounds);
            }
        }
        return null;
    }

    public static yq4 c(zn3 zn3Var) {
        bq6 bq6VarN;
        bq6 bq6VarN2;
        zn3Var.getClass();
        ab2 ab2VarM = q58.m(zn3Var);
        if (ab2VarM == null || (bq6VarN = q58.p0(ab2VarM)) == null) {
            bq6VarN = q58.n(zn3Var);
            bq6VarN.getClass();
        }
        if (q58.f0(bq6VarN)) {
            return yq4.y;
        }
        ab2 ab2VarM2 = q58.m(zn3Var);
        if (ab2VarM2 == null || (bq6VarN2 = q58.W0(ab2VarM2)) == null) {
            bq6VarN2 = q58.n(zn3Var);
            bq6VarN2.getClass();
        }
        if (q58.f0(bq6VarN2)) {
            return null;
        }
        return yq4.z;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0098 */
    public static final void f(ip6 ip6Var, lx6[] lx6VarArr) {
        String strZ;
        ((dk) ip6Var.e).removeFirst();
        nw6 nw6Var = (nw6) ip6Var.d;
        ArrayList<lx6> arrayList = new ArrayList(lx6VarArr.length);
        for (lx6 lx6Var : lx6VarArr) {
            if (lx6Var == null) {
                p70.s("Required value was null.");
                return;
            }
            arrayList.add(lx6Var);
        }
        tw6 tw6Var = nw6Var.a.y;
        if (tw6Var != null) {
            ww6 ww6Var = (ww6) ((o66) tw6Var).y;
            lw6 lw6Var = ww6Var.f0;
            MaterialToolbar toolbar = lw6Var != null ? lw6Var.getToolbar() : null;
            if (toolbar == null) {
                Log.w("StackHeaderCoordinatorLayout", "[RNScreens] Dropping " + arrayList.size() + " resolved toolbar menu update(s): the header toolbar is not currently attached (header hidden or detached).");
                return;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (lx6 lx6Var2 : arrayList) {
                d66 d66Var = ww6Var.e0;
                Map map = ww6Var.g0;
                String str = lx6Var2.a;
                jx6 jx6Var = lx6Var2.b;
                d66Var.getClass();
                map.getClass();
                Integer num = (Integer) map.get(str);
                if (num != null) {
                    MenuItem menuItemFindItem = toolbar.getMenu().findItem(num.intValue());
                    if (menuItemFindItem == null) {
                        Log.e("StackHeaderApplicator", "[RNScreens] Unable to find menu element.");
                    } else {
                        d66.h(toolbar, menuItemFindItem, jx6Var);
                    }
                } else {
                    Log.e("StackHeaderApplicator", "[RNScreens] Unable to find menu element.");
                }
                Boolean bool = jx6Var.m;
                if (bool != null && (strZ = ww6Var.z(toolbar, lx6Var2.a, bool)) != null) {
                    linkedHashSet.add(strZ);
                }
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ww6Var.A(toolbar, (String) it.next());
            }
        }
    }

    public static final void g(lx6[] lx6VarArr, ip6 ip6Var, List list, wx5 wx5Var, vx5 vx5Var, int i, jx6 jx6Var) {
        if (lx6VarArr[i] != null) {
            a66.m("[RNScreens] Unexpected duplicated element resolution.");
            return;
        }
        if (ip6Var.b) {
            return;
        }
        lx6VarArr[i] = new lx6(((kx6) list.get(i)).a, jx6Var);
        int i2 = wx5Var.x - 1;
        wx5Var.x = i2;
        if (i2 != 0 || vx5Var.x) {
            return;
        }
        f(ip6Var, lx6VarArr);
        ip6Var.e();
    }

    public void d(final boolean z, final boolean z2) {
        p57 p57Var = (p57) this.d;
        if (z && z2) {
            p57Var.c(new Runnable() { // from class: j08
                @Override // java.lang.Runnable
                public final void run() {
                    ca7.a((ca7) this.x.c, z, z2);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        p57 p57Var2 = (p57) this.e;
        p57Var2.a.postDelayed(new wp5(this, 18, atomicBoolean), 1000L);
        p57Var.c(new Runnable() { // from class: k08
            @Override // java.lang.Runnable
            public final void run() {
                atomicBoolean.set(false);
                ca7.a((ca7) this.x.c, z, z2);
            }
        });
    }

    public void e() {
        ip6 ip6Var;
        while (true) {
            dk dkVar = (dk) this.e;
            List list = (List) (dkVar.isEmpty() ? null : dkVar.y[dkVar.x]);
            if (list == null) {
                this.a = false;
                return;
            }
            this.a = true;
            lx6[] lx6VarArr = new lx6[list.size()];
            wx5 wx5Var = new wx5();
            wx5Var.x = list.size();
            vx5 vx5Var = new vx5();
            vx5Var.x = true;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    hl0.c0();
                    throw null;
                }
                kx6 kx6Var = (kx6) obj;
                px6 px6Var = kx6Var.c;
                if (px6Var == null) {
                    jx6 jx6Var = kx6Var.b;
                    int i3 = i;
                    ip6Var = this;
                    g(lx6VarArr, ip6Var, list, wx5Var, vx5Var, i3, jx6Var);
                } else {
                    vx5 vx5Var2 = vx5Var;
                    ip6 ip6Var2 = this;
                    nw6 nw6Var = (nw6) ip6Var2.c;
                    wx5 wx5Var2 = wx5Var;
                    lx6[] lx6VarArr2 = lx6VarArr;
                    List list2 = list;
                    sx6 sx6Var = new sx6(i, kx6Var, lx6VarArr2, ip6Var2, list2, wx5Var2, vx5Var2);
                    ip6Var = ip6Var2;
                    list = list2;
                    vx5Var = vx5Var2;
                    lx6VarArr = lx6VarArr2;
                    wx5Var = wx5Var2;
                    z97 z97Var = nw6Var.a.x;
                    String str = px6Var.a;
                    String str2 = px6Var.b;
                    ow6 ow6Var = new ow6(1, sx6Var);
                    z97Var.getClass();
                    if (str != null) {
                        ow6Var.invoke(ve2.n(z97Var, str));
                    } else if (str2 != null) {
                        qj8.s(z97Var, str2, ow6Var);
                    } else {
                        ow6Var.invoke(null);
                    }
                }
                this = ip6Var;
                i = i2;
            }
            ip6 ip6Var3 = this;
            vx5Var.x = false;
            if (wx5Var.x > 0) {
                return;
            }
            f(ip6Var3, lx6VarArr);
            this = ip6Var3;
        }
    }

    public void h(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.a) {
            d(true, z);
        }
    }

    public ArrayList i(zn3 zn3Var) {
        fk6 fk6Var = (fk6) this.d;
        mb3 mb3Var = (mb3) ((Lazy) fk6Var.z).getValue();
        wc wcVar = ((ua3) fk6Var.x).q;
        zn3Var.getClass();
        m4 m4Var = new m4(zn3Var, wcVar.b(mb3Var, ((vn3) zn3Var).getAnnotations()), null);
        c1 c1Var = new c1(3, this);
        ArrayList arrayList = new ArrayList(1);
        a(m4Var, arrayList, c1Var);
        return arrayList;
    }

    public ip6(jc jcVar, boolean z, fk6 fk6Var, vc vcVar, boolean z2) {
        fk6Var.getClass();
        this.c = jcVar;
        this.a = z;
        this.d = fk6Var;
        this.e = vcVar;
        this.b = z2;
    }

    public ip6(nw6 nw6Var, nw6 nw6Var2) {
        this.c = nw6Var;
        this.d = nw6Var2;
        this.e = new dk();
    }

    public ip6(Context context, String str, w50 w50Var, boolean z, boolean z2) {
        context.getClass();
        w50Var.getClass();
        this.c = context;
        this.d = str;
        this.e = w50Var;
        this.a = z;
        this.b = z2;
    }
}
