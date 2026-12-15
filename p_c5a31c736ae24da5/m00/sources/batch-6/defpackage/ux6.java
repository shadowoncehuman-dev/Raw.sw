package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ux6 extends ViewGroup implements UIManagerListener {
    public final vd2 A;
    public boolean B;
    public final z97 x;
    public final ArrayList y;
    public final hw6 z;

    public ux6(z97 z97Var) {
        super(z97Var);
        this.x = z97Var;
        this.y = new ArrayList();
        hw6 hw6Var = new hw6(z97Var, new WeakReference(this));
        this.z = hw6Var;
        this.A = new vd2(1);
        addView(hw6Var);
        UIManager uIManagerT = t73.t(z97Var);
        if (uIManagerT != null) {
            uIManagerT.addUIManagerEventListener(this);
        } else {
            a66.m("[RNScreens] UIManager must not be null");
            throw null;
        }
    }

    public final void a(yx6 yx6Var) {
        if (yx6Var.getActivityMode() == wx6.y && !yx6Var.A) {
            vd2 vd2Var = this.A;
            vd2Var.getClass();
            vd2Var.b.add(new e95(yx6Var));
        } else {
            Log.d("StackHost", "Ignoring pop operation of " + yx6Var.getScreenKey() + ", already not attached or natively dismissed");
        }
    }

    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
        vd2 vd2Var = this.A;
        ArrayList<e95> arrayList = vd2Var.b;
        hw6 hw6Var = this.z;
        hw6Var.getClass();
        ArrayList arrayList2 = this.y;
        arrayList2.getClass();
        ArrayList<hh5> arrayList3 = vd2Var.a;
        if (arrayList3.isEmpty() && arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = new ArrayList(il0.j0(arrayList, 10));
        for (e95 e95Var : arrayList) {
            arrayList4.add(new Pair(Integer.valueOf(arrayList2.indexOf(e95Var.i)), e95Var));
        }
        Iterator it = new g24(gl0.W0(arrayList4, new y94(20))).iterator();
        while (true) {
            ListIterator listIterator = ((s56) it).y;
            if (!listIterator.hasPrevious()) {
                break;
            }
            yx6 yx6Var = ((e95) ((Pair) listIterator.previous()).y).i;
            yx6Var.getClass();
            hw6Var.B.add(new e95(yx6Var));
        }
        ArrayList arrayList5 = new ArrayList(il0.j0(arrayList3, 10));
        for (hh5 hh5Var : arrayList3) {
            arrayList5.add(new Pair(Integer.valueOf(arrayList2.indexOf(hh5Var.i)), hh5Var));
        }
        Iterator it2 = gl0.W0(arrayList5, new y94(21)).iterator();
        while (it2.hasNext()) {
            yx6 yx6Var2 = ((hh5) ((Pair) it2.next()).y).i;
            yx6Var2.getClass();
            hw6Var.C.add(new hh5(yx6Var2));
        }
        hw6Var.c();
        arrayList.clear();
        arrayList3.clear();
    }

    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final ArrayList<yx6> getRenderedScreens$react_native_screens_release() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getId();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.z.layout(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.z.measure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        if (this.B) {
            return;
        }
        this.B = true;
        post(new h35(21, this));
    }

    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
    }

    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
    }
}
