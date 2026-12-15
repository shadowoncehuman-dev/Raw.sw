package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hw6 extends FrameLayout implements es0 {
    public final ArrayList A;
    public final ArrayList B;
    public final ArrayList C;
    public final to4 D;
    public final ArrayList E;
    public final WeakReference x;
    public kg2 y;
    public final no2 z;

    public hw6(z97 z97Var, WeakReference weakReference) {
        super(z97Var);
        this.x = weakReference;
        this.z = new no2();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.D = new to4(25);
        this.E = new ArrayList();
        setId(vw7.a.a());
    }

    private final boolean getHasPendingOperations() {
        return (this.C.isEmpty() && this.B.isEmpty()) ? false : true;
    }

    public final ViewGroup a() {
        yx6 yx6Var;
        List listC = d().c.C();
        listC.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (obj instanceof StackScreenFragment) {
                arrayList.add(obj);
            }
        }
        StackScreenFragment stackScreenFragment = (StackScreenFragment) gl0.K0(arrayList);
        if (stackScreenFragment == null || (yx6Var = stackScreenFragment.t0) == null) {
            return null;
        }
        return yx6Var.y.q(yx6Var);
    }

    public final void b(uf2 uf2Var) {
        uf2Var.getClass();
        if (!(uf2Var instanceof StackScreenFragment)) {
            Log.w("StackContainer", "[RNScreens] Unexpected type of fragment: ".concat(uf2Var.getClass().getSimpleName()));
            return;
        }
        StackScreenFragment stackScreenFragment = (StackScreenFragment) uf2Var;
        if (((uf2) stackScreenFragment).I) {
            if (((ux6) this.x.get()) != null) {
                yx6 yx6Var = stackScreenFragment.t0;
                yx6Var.getClass();
                if (yx6Var.getActivityMode() == wx6.y) {
                    yx6Var.setNativelyDismissed$react_native_screens_release(true);
                }
            }
            ArrayList arrayList = this.A;
            if (arrayList.contains(uf2Var)) {
                if (!arrayList.remove(stackScreenFragment)) {
                    p70.s("[RNScreens] onNativeFragmentPop must be called with the fragment present in stack model");
                    return;
                }
                if (arrayList.isEmpty()) {
                    a66.m("[RNScreens] Stack model should not be empty after a native pop");
                } else if (d().z != stackScreenFragment) {
                    e();
                } else {
                    a66.m("[RNScreens] Primary navigation fragment not updated by native pop");
                }
            }
        }
    }

    public final void c() {
        ArrayList arrayList;
        Object next;
        StackScreenFragment stackScreenFragment;
        if (getHasPendingOperations() && isAttachedToWindow()) {
            kg2 kg2VarD = d();
            ArrayList arrayList2 = this.E;
            arrayList2.clear();
            if (getHasPendingOperations()) {
                arrayList2.add(new ww4(0, new h35(20, this)));
            }
            ArrayList arrayList3 = this.B;
            Iterator it = arrayList3.iterator();
            do {
                boolean zHasNext = it.hasNext();
                arrayList = this.A;
                if (!zHasNext) {
                    ArrayList arrayList4 = this.C;
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        yx6 yx6Var = ((hh5) it2.next()).i;
                        StackScreenFragment stackScreenFragment2 = new StackScreenFragment(yx6Var, !arrayList.isEmpty());
                        Log.d("StackContainer", "Created Fragment " + stackScreenFragment2 + " for screen " + yx6Var.getScreenKey());
                        arrayList2.add(new n8(stackScreenFragment2, getId(), arrayList.isEmpty() ^ true));
                        arrayList.add(stackScreenFragment2);
                    }
                    if (arrayList.isEmpty()) {
                        a66.m("[RNScreens] Stack should never be empty after updates");
                        return;
                    }
                    arrayList3.clear();
                    arrayList4.clear();
                    to4 to4Var = this.D;
                    to4Var.getClass();
                    arrayList2.getClass();
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        ((qg2) it3.next()).a(kg2VarD, to4Var);
                    }
                    Log.d("StackContainer", "StackContainer [" + getId() + "] MODEL BEGIN");
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        Log.d("StackContainer", String.valueOf(((StackScreenFragment) it4.next()).t0.getScreenKey()));
                    }
                    return;
                }
                e95 e95Var = (e95) it.next();
                Iterator it5 = arrayList.iterator();
                do {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                } while (((StackScreenFragment) next).t0 != e95Var.i);
                if (next == null) {
                    a66.m("[RNScreens] Unable to find a fragment to pop");
                    return;
                }
                stackScreenFragment = (StackScreenFragment) next;
                if (arrayList.size() <= 1) {
                    a66.m("[RNScreens] Attempt to pop last screen from the stack");
                    return;
                }
                arrayList2.add(new ww4(1, stackScreenFragment));
            } while (arrayList.remove(arrayList.size() - 1) == stackScreenFragment);
            a66.m("[RNScreens] Attempt to pop non-top screen");
        }
    }

    public final kg2 d() {
        kg2 kg2Var = this.y;
        if (kg2Var != null) {
            return kg2Var;
        }
        a66.m("[RNScreens] Attempt to use nullish FragmentManager");
        return null;
    }

    public final void e() {
        kg2 kg2VarD = d();
        List listC = kg2VarD.c.C();
        listC.getClass();
        ArrayList<StackScreenFragment> arrayList = new ArrayList();
        for (Object obj : listC) {
            if (obj instanceof StackScreenFragment) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            a66.m("[RNScreens] Empty fragment manager while attempting to update top fragment");
            return;
        }
        for (StackScreenFragment stackScreenFragment : arrayList) {
            if (stackScreenFragment.w0) {
                stackScreenFragment.w0 = false;
                va5 va5Var = stackScreenFragment.v0;
                if (va5Var == null) {
                    a66.m("[RNScreens] Attempt to require nullish OnBackPressedCallback");
                    return;
                } else {
                    va5Var.B = false;
                    va5Var.h();
                }
            }
        }
        StackScreenFragment stackScreenFragment2 = (StackScreenFragment) gl0.J0(arrayList);
        if (!stackScreenFragment2.w0) {
            stackScreenFragment2.w0 = true;
            va5 va5Var2 = stackScreenFragment2.v0;
            if (va5Var2 == null) {
                a66.m("[RNScreens] Attempt to require nullish OnBackPressedCallback");
                return;
            } else {
                va5Var2.B = true;
                va5Var2.h();
            }
        }
        if (kg2VarD.z == gl0.J0(arrayList)) {
            return;
        }
        a66.m("[RNScreens] Top fragment different from primary navigation fragment");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ux6 ux6Var;
        getId();
        super.onAttachedToWindow();
        this.z.S(this);
        kg2 kg2VarJ = vl8.j(this);
        if (kg2VarJ == null) {
            a66.m("[RNScreens] Nullish fragment manager - can't run container operations");
            return;
        }
        kg2VarJ.n.add(this);
        this.y = kg2VarJ;
        if (isAttachedToWindow() && ((getMeasuredWidth() != 0 || getMeasuredHeight() != 0 || isLaidOut()) && !isLaidOut() && !isInLayout() && (ux6Var = (ux6) getParent()) != null)) {
            int measuredWidth = ux6Var.getMeasuredWidth();
            hw6 hw6Var = ux6Var.z;
            if (measuredWidth != hw6Var.getMeasuredWidth() || ux6Var.getMeasuredHeight() != hw6Var.getMeasuredHeight()) {
                hw6Var.measure(View.MeasureSpec.makeMeasureSpec(ux6Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ux6Var.getMeasuredHeight(), 1073741824));
            }
            hw6Var.layout(ux6Var.getLeft(), ux6Var.getTop(), ux6Var.getRight(), ux6Var.getBottom());
        }
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d().n.remove(this);
        this.y = null;
        no2 no2Var = this.z;
        fs0 fs0Var = (fs0) no2Var.x;
        if (fs0Var != null) {
            fs0Var.b(this);
        }
        no2Var.x = null;
    }
}
