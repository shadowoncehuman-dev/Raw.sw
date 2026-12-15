package defpackage;

import android.graphics.PointF;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vj5 {
    public final ReactContext a;
    public final int b;
    public final om2 c;
    public final uj5 d;
    public final ViewGroup e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    public vj5(ReactContext reactContext, wj5 wj5Var, int i) throws Exception {
        this.a = reactContext;
        this.b = i;
        RNGestureHandlerModule.Companion.getClass();
        tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(Integer.valueOf(i));
        if (tj5Var == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        UiThreadUtil.assertOnUiThread();
        int id = wj5Var.getId();
        NativeModule nativeModule = reactContext.getNativeModule(RNGestureHandlerModule.class);
        nativeModule.getClass();
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        UiThreadUtil.assertOnUiThread();
        ViewParent parent = wj5Var;
        while (parent != null && !(parent instanceof m66)) {
            parent = parent.getParent();
        }
        if (parent == null) {
            a66.l(wj5Var, " has not been mounted under ReactRootView", "View ");
            throw null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.e = viewGroup;
        Log.i("ReactNative", "[GESTURE HANDLER] Initialize gesture handler for root view " + viewGroup);
        om2 om2Var = new om2(wj5Var, tj5Var, new dk4(3), viewGroup, new k66(this));
        om2Var.e = 0.1f;
        this.c = om2Var;
        uj5 uj5Var = new uj5(this, -id);
        this.d = uj5Var;
        tj5Var.h(uj5Var);
        tj5Var.a(((mm2) uj5Var).d, id, 0, null);
        rNGestureHandlerModule.registerRootHelper(this);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034 */
    /* JADX WARN: Code duplicated, block: B:28:0x0089 */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(MotionEvent motionEvent) {
        boolean z;
        this.h = true;
        om2 om2Var = this.c;
        om2Var.getClass();
        ArrayList arrayList = om2Var.f;
        om2Var.l = true;
        int actionMasked = motionEvent.getActionMasked();
        SparseArray sparseArray = om2Var.j;
        int actionIndex = motionEvent.getActionIndex();
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            sparseArray.put(motionEvent.getPointerId(actionIndex), new PointF(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex)));
        } else if (actionMasked2 == 1 || actionMasked2 == 3) {
            sparseArray.clear();
        } else if (actionMasked2 == 5) {
            sparseArray.put(motionEvent.getPointerId(actionIndex), new PointF(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex)));
        } else if (actionMasked2 == 6) {
            sparseArray.remove(motionEvent.getPointerId(actionIndex));
        }
        if (actionMasked == 0) {
            int actionIndex2 = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex2);
            float[] fArr = om2.s;
            fArr[0] = motionEvent.getX(actionIndex2);
            fArr[1] = motionEvent.getY(actionIndex2);
            wj5 wj5Var = om2Var.a;
            om2Var.n(wj5Var, fArr, pointerId, motionEvent);
            om2Var.e(wj5Var, fArr, pointerId, motionEvent);
        } else if (actionMasked == 3) {
            Iterator it = gl0.b1(gl0.t0(om2Var.g)).iterator();
            while (it.hasNext()) {
                ((mm2) it.next()).e();
            }
            Iterator it2 = gl0.P0(arrayList).iterator();
            while (it2.hasNext()) {
                ((mm2) it2.next()).e();
            }
        } else if (actionMasked == 5 || actionMasked == 7) {
            int actionIndex3 = motionEvent.getActionIndex();
            int pointerId2 = motionEvent.getPointerId(actionIndex3);
            float[] fArr2 = om2.s;
            fArr2[0] = motionEvent.getX(actionIndex3);
            fArr2[1] = motionEvent.getY(actionIndex3);
            wj5 wj5Var2 = om2Var.a;
            om2Var.n(wj5Var2, fArr2, pointerId2, motionEvent);
            om2Var.e(wj5Var2, fArr2, pointerId2, motionEvent);
        }
        ArrayDeque arrayDeque = om2Var.h;
        ArrayList arrayList2 = (ArrayList) arrayDeque.pollLast();
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList2.addAll(arrayList);
        ll0.l0(om2.t, arrayList2);
        try {
            Iterator it3 = arrayList2.iterator();
            it3.getClass();
            while (it3.hasNext()) {
                om2Var.d((mm2) it3.next(), motionEvent);
            }
            arrayList2.clear();
            arrayDeque.addLast(arrayList2);
            om2Var.l = false;
            if (om2Var.n && om2Var.m == 0) {
                om2Var.b();
            }
            if ((actionMasked == 1 || actionMasked == 3 || actionMasked == 10) && arrayList.isEmpty()) {
                ViewGroup viewGroup = om2Var.c;
                if (viewGroup instanceof m66) {
                    ((m66) viewGroup).b(viewGroup, motionEvent);
                }
            }
            this.h = false;
            if (this.f && !this.g) {
                om2 om2Var2 = this.c;
                om2Var2.getClass();
                om2Var2.i.clear();
                int size = om2Var2.j.size();
                for (int i = 0; i < size; i++) {
                    PointF pointF = (PointF) om2Var2.j.valueAt(i);
                    float[] fArr3 = om2.s;
                    fArr3[0] = pointF.x;
                    fArr3[1] = pointF.y;
                    om2Var2.c(om2Var2.a, om2Var2.i, fArr3);
                }
                if (!om2Var2.i.isEmpty()) {
                    ArrayList arrayList3 = om2Var2.f;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj : arrayList3) {
                        if (((mm2) obj).L) {
                            arrayList4.add(obj);
                        }
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    Iterator it4 = om2Var2.i.iterator();
                    it4.getClass();
                    while (it4.hasNext()) {
                        Object next = it4.next();
                        next.getClass();
                        View view = (View) next;
                        if (view != om2Var2.a) {
                            ArrayList arrayListG = om2Var2.b.g(view);
                            if (arrayListG != null) {
                                synchronized (arrayListG) {
                                    if (arrayListG.isEmpty()) {
                                        z = false;
                                    } else {
                                        Iterator it5 = arrayListG.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                mm2 mm2Var = (mm2) it5.next();
                                                if (mm2Var instanceof fl4) {
                                                    if (!mm2Var.L && !arrayList4.isEmpty()) {
                                                        Iterator it6 = arrayList4.iterator();
                                                        while (true) {
                                                            if (it6.hasNext()) {
                                                                mm2 mm2Var2 = (mm2) it6.next();
                                                                PointF pointF2 = om2.p;
                                                                if (o71.e(mm2Var, mm2Var2)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    z = true;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                    }
                                }
                            } else {
                                z = false;
                            }
                            if (!z) {
                                view.onTouchEvent(motionEventObtain);
                            }
                        }
                    }
                    motionEventObtain.recycle();
                    om2Var2.i.clear();
                }
            }
            boolean z2 = this.f;
            this.g = z2;
            return z2;
        } catch (Throwable th) {
            arrayList2.clear();
            arrayDeque.addLast(arrayList2);
            throw th;
        }
    }

    public final void b() throws Exception {
        RNGestureHandlerModule.Companion.getClass();
        tj5 tj5Var = (tj5) RNGestureHandlerModule.access$getRegistries$cp().get(Integer.valueOf(this.b));
        if (tj5Var == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        Log.i("ReactNative", "[GESTURE HANDLER] Tearing down gesture handler registered for root view " + this.e);
        NativeModule nativeModule = ((z97) this.a).a.getNativeModule(RNGestureHandlerModule.class);
        nativeModule.getClass();
        uj5 uj5Var = this.d;
        uj5Var.getClass();
        tj5Var.e(((mm2) uj5Var).d);
        ((RNGestureHandlerModule) nativeModule).unregisterRootHelper(this);
    }
}
