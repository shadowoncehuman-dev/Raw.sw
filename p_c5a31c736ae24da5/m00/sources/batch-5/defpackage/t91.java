package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t91 extends yw5 {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((rx5) arrayList.get(size)).a.animate().cancel();
        }
    }

    @Override // defpackage.yw5
    public final boolean a(rx5 rx5Var, rx5 rx5Var2, jl jlVar, jl jlVar2) {
        int i;
        int i2;
        int i3 = jlVar.a;
        int i4 = jlVar.b;
        if (rx5Var2.o()) {
            int i5 = jlVar.a;
            i2 = jlVar.b;
            i = i5;
        } else {
            i = jlVar2.a;
            i2 = jlVar2.b;
        }
        if (rx5Var == rx5Var2) {
            return g(rx5Var, i3, i4, i, i2);
        }
        View view = rx5Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(rx5Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = rx5Var2.a;
        l(rx5Var2);
        view2.setTranslationX(-((int) ((i - i3) - translationX)));
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        r91 r91Var = new r91();
        r91Var.a = rx5Var;
        r91Var.b = rx5Var2;
        r91Var.c = i3;
        r91Var.d = i4;
        r91Var.e = i;
        r91Var.f = i2;
        arrayList.add(r91Var);
        return true;
    }

    @Override // defpackage.yw5
    public final void d(rx5 rx5Var) {
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.n;
        View view = rx5Var.a;
        view.animate().cancel();
        ArrayList arrayList4 = this.j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((s91) arrayList4.get(size)).a == rx5Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(rx5Var);
                arrayList4.remove(size);
            }
        }
        j(this.k, rx5Var);
        if (this.h.remove(rx5Var)) {
            view.setAlpha(1.0f);
            c(rx5Var);
        }
        if (this.i.remove(rx5Var)) {
            view.setAlpha(1.0f);
            c(rx5Var);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, rx5Var);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            for (int size4 = arrayList6.size() - 1; size4 >= 0; size4--) {
                if (((s91) arrayList6.get(size4)).a == rx5Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(rx5Var);
                    arrayList6.remove(size4);
                    if (!arrayList6.isEmpty()) {
                        break;
                    }
                    arrayList2.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(rx5Var)) {
                view.setAlpha(1.0f);
                c(rx5Var);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.q.remove(rx5Var);
        this.o.remove(rx5Var);
        this.r.remove(rx5Var);
        this.p.remove(rx5Var);
        i();
    }

    @Override // defpackage.yw5
    public final void e() {
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.n;
        ArrayList arrayList3 = this.l;
        ArrayList arrayList4 = this.m;
        ArrayList arrayList5 = this.i;
        ArrayList arrayList6 = this.h;
        ArrayList arrayList7 = this.j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            s91 s91Var = (s91) arrayList7.get(size);
            View view = s91Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(s91Var.a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((rx5) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            rx5 rx5Var = (rx5) arrayList5.get(size3);
            rx5Var.a.setAlpha(1.0f);
            c(rx5Var);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            r91 r91Var = (r91) arrayList.get(size4);
            rx5 rx5Var2 = r91Var.a;
            if (rx5Var2 != null) {
                k(r91Var, rx5Var2);
            }
            rx5 rx5Var3 = r91Var.b;
            if (rx5Var3 != null) {
                k(r91Var, rx5Var3);
            }
        }
        arrayList.clear();
        if (f()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    s91 s91Var2 = (s91) arrayList8.get(size6);
                    View view2 = s91Var2.a.a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(s91Var2.a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    rx5 rx5Var4 = (rx5) arrayList9.get(size8);
                    rx5Var4.a.setAlpha(1.0f);
                    c(rx5Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    r91 r91Var2 = (r91) arrayList10.get(size10);
                    rx5 rx5Var5 = r91Var2.a;
                    if (rx5Var5 != null) {
                        k(r91Var2, rx5Var5);
                    }
                    rx5 rx5Var6 = r91Var2.b;
                    if (rx5Var6 != null) {
                        k(r91Var2, rx5Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() > 0) {
                throw d37.h(0, arrayList11);
            }
            arrayList11.clear();
        }
    }

    @Override // defpackage.yw5
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(rx5 rx5Var, int i, int i2, int i3, int i4) {
        View view = rx5Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) rx5Var.a.getTranslationY());
        l(rx5Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(rx5Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        s91 s91Var = new s91();
        s91Var.a = rx5Var;
        s91Var.b = translationX;
        s91Var.c = translationY;
        s91Var.d = i3;
        s91Var.e = i4;
        arrayList.add(s91Var);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() > 0) {
            throw d37.h(0, arrayList);
        }
        arrayList.clear();
    }

    public final void j(ArrayList arrayList, rx5 rx5Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            r91 r91Var = (r91) arrayList.get(size);
            if (k(r91Var, rx5Var) && r91Var.a == null && r91Var.b == null) {
                arrayList.remove(r91Var);
            }
        }
    }

    public final boolean k(r91 r91Var, rx5 rx5Var) {
        if (r91Var.b == rx5Var) {
            r91Var.b = null;
        } else {
            if (r91Var.a != rx5Var) {
                return false;
            }
            r91Var.a = null;
        }
        View view = rx5Var.a;
        View view2 = rx5Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        c(rx5Var);
        return true;
    }

    public final void l(rx5 rx5Var) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        rx5Var.a.animate().setInterpolator(s);
        d(rx5Var);
    }
}
