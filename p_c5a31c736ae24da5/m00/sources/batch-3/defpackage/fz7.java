package defpackage;

import android.graphics.Rect;
import android.widget.FrameLayout;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fz7 extends dz7 {
    public final r73 f;
    public Set g;
    public Set h;
    public HashSet i;

    public fz7(FrameLayout frameLayout) {
        super(frameLayout);
        boolean z = false;
        if (!(frameLayout instanceof us5) && (frameLayout instanceof po5)) {
            z = true;
        }
        this.f = new r73(z);
        this.g = new LinkedHashSet();
        this.h = new LinkedHashSet();
        this.i = new LinkedHashSet();
    }

    public final Collection a() {
        return this.f;
    }

    public final void b(xu5 xu5Var) {
        this.f.a(xu5Var);
        d(xu5Var);
    }

    public final void c(xu5 xu5Var) {
        ((r73) a()).remove(xu5Var);
        this.g.remove(xu5Var.getVirtualViewID());
        this.h.remove(xu5Var.getVirtualViewID());
        this.i.remove(xu5Var.getVirtualViewID());
    }

    public final void d(xu5 xu5Var) {
        FrameLayout frameLayout = ((dz7) this).e;
        Rect rect = ((dz7) this).c;
        frameLayout.getDrawingRect(rect);
        boolean zIsEmpty = rect.isEmpty();
        Rect rect2 = ((dz7) this).d;
        if (zIsEmpty) {
            rect2.set(rect);
        } else {
            rect2.set(rect);
            double d = -rect2.width();
            double d2 = ((dz7) this).a;
            rect2.inset((int) (d * d2), (int) (((double) (-rect2.height())) * d2));
        }
        iz7 iz7Var = iz7.z;
        iz7 iz7Var2 = iz7.y;
        iz7 iz7Var3 = iz7.A;
        Rect rect3 = ((dz7) this).b;
        if (xu5Var != null) {
            Rect containerRelativeRect = xu5Var.getContainerRelativeRect();
            if (un2.N(containerRelativeRect, rect)) {
                iz7Var = iz7Var2;
            } else if (un2.N(containerRelativeRect, rect2)) {
                rect = rect2;
            } else {
                iz7Var = iz7Var3;
                rect = rect3;
            }
            xu5Var.i(iz7Var, rect);
            int iOrdinal = iz7Var.ordinal();
            if (iOrdinal == 0) {
                this.g.add(xu5Var.getVirtualViewID());
                this.h.remove(xu5Var.getVirtualViewID());
                this.i.add(xu5Var.getVirtualViewID());
                return;
            } else if (iOrdinal == 1) {
                this.g.add(xu5Var.getVirtualViewID());
                this.h.add(xu5Var.getVirtualViewID());
                this.i.remove(xu5Var.getVirtualViewID());
                return;
            } else {
                if (iOrdinal != 2) {
                    c82.b();
                    return;
                }
                this.g.remove(xu5Var.getVirtualViewID());
                this.h.remove(xu5Var.getVirtualViewID());
                this.i.remove(xu5Var.getVirtualViewID());
                return;
            }
        }
        r73 r73Var = this.f;
        r73Var.getClass();
        p73 p73VarL = r73Var.l(rect, "");
        HashSet hashSet = new HashSet();
        r73.k(r73Var.y, p73VarL, hashSet);
        rect2.getClass();
        p73 p73VarL2 = r73Var.l(rect2, "");
        HashSet hashSet2 = new HashSet();
        r73.k(r73Var.y, p73VarL2, hashSet2);
        Set setE = ml6.E(hashSet2, hashSet);
        Set setE2 = ml6.E(hashSet, this.i);
        Set setE3 = ml6.E(setE, this.h);
        Set setE4 = ml6.E(this.g, hashSet2);
        Iterator it = setE2.iterator();
        while (it.hasNext()) {
            xu5 xu5VarH = r73Var.h((String) it.next());
            if (xu5VarH != null) {
                xu5VarH.i(iz7Var2, rect);
            }
        }
        Iterator it2 = setE3.iterator();
        while (it2.hasNext()) {
            xu5 xu5VarH2 = r73Var.h((String) it2.next());
            if (xu5VarH2 != null) {
                xu5VarH2.i(iz7Var, rect2);
            }
        }
        Iterator it3 = setE4.iterator();
        while (it3.hasNext()) {
            xu5 xu5VarH3 = r73Var.h((String) it3.next());
            if (xu5VarH3 != null) {
                xu5VarH3.i(iz7Var3, rect3);
            }
        }
        this.i = hashSet;
        this.h = gl0.e1(setE);
        this.g = gl0.e1(hashSet2);
    }
}
