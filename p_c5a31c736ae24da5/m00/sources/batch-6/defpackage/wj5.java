package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wj5 extends uu5 {
    public static final /* synthetic */ int B = 0;
    public vj5 A;
    public int x;
    public boolean y;
    public boolean z;

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.y && (u02.b(motionEvent) || motionEvent.getActionMasked() == 11 || motionEvent.getActionMasked() == 12)) {
            vj5 vj5Var = this.A;
            vj5Var.getClass();
            if (vj5Var.a(motionEvent)) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.y && motionEvent.getActionMasked() == 0) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        if (this.y) {
            vj5 vj5Var = this.A;
            vj5Var.getClass();
            if (vj5Var.a(motionEvent)) {
                return true;
            }
        }
        vj5 vj5Var2 = this.A;
        if (vj5Var2 != null) {
            vj5Var2.i = true;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        vj5 vj5Var3 = this.A;
        if (vj5Var3 != null) {
            vj5Var3.i = false;
            if (vj5Var3.j) {
                vj5Var3.j = false;
                boolean z = (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) ? false : true;
                om2 om2Var = vj5Var3.c;
                if (om2Var != null) {
                    ArrayDeque arrayDeque = om2Var.h;
                    ArrayList<mm2> arrayList = (ArrayList) arrayDeque.pollLast();
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(om2Var.f);
                    try {
                        for (mm2 mm2Var : arrayList) {
                            if ((mm2Var instanceof fl4) && ((fl4) mm2Var).X.k(z)) {
                                mm2Var.e();
                            }
                        }
                        om2Var.i();
                        return zDispatchTouchEvent;
                    } finally {
                        arrayList.clear();
                        arrayDeque.addLast(arrayList);
                    }
                }
            }
        }
        return zDispatchTouchEvent;
    }

    public final om2 getOrchestrator() {
        vj5 vj5Var = this.A;
        if (vj5Var != null) {
            return vj5Var.c;
        }
        return null;
    }

    public final void i(hj5 hj5Var) {
        om2 om2Var;
        ArrayList<mm2> arrayListG;
        vj5 vj5Var = this.A;
        if (vj5Var == null || (om2Var = vj5Var.c) == null || (arrayListG = om2Var.b.g(hj5Var)) == null) {
            return;
        }
        for (mm2 mm2Var : arrayListG) {
            if (mm2Var instanceof fl4) {
                om2Var.g(mm2Var, hj5Var);
                fl4 fl4Var = (fl4) mm2Var;
                mm2Var.k = true;
                fl4Var.d();
                fl4Var.a(false);
                fl4Var.k();
                mm2Var.k = false;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        if (!this.z) {
            UiThreadUtil.assertOnUiThread();
            ViewParent parent = getParent();
            while (true) {
                if (parent != null) {
                    if (parent instanceof wj5) {
                        z = false;
                        break;
                    } else if (!(parent instanceof m66)) {
                        parent = parent.getParent();
                    }
                }
                z = true;
                break;
            }
        } else {
            z = true;
            break;
        }
        this.y = z;
        if (!z) {
            Log.i("ReactNative", "[GESTURE HANDLER] Gesture handler is already enabled for a parent view");
        }
        if (this.y && this.A == null) {
            Context context = getContext();
            context.getClass();
            this.A = new vj5((ReactContext) context, this, this.x);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.y && z) {
            vj5 vj5Var = this.A;
            vj5Var.getClass();
            om2 om2Var = vj5Var.c;
            if (om2Var != null && !vj5Var.h) {
                if (vj5Var.i) {
                    vj5Var.j = true;
                }
                ArrayDeque arrayDeque = om2Var.h;
                ArrayList<mm2> arrayList = (ArrayList) arrayDeque.pollLast();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.addAll(om2Var.f);
                try {
                    for (mm2 mm2Var : arrayList) {
                        int i = mm2Var.m;
                        if (i == 3 || i == 4 || i == 1 || i == 2) {
                            mm2Var.e();
                        }
                    }
                    om2Var.i();
                    arrayList.clear();
                    arrayDeque.addLast(arrayList);
                } catch (Throwable th) {
                    arrayList.clear();
                    arrayDeque.addLast(arrayList);
                    throw th;
                }
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setModuleId(int i) {
        this.x = i;
    }

    public final void setUnstableForceActive(boolean z) {
        this.z = z;
    }
}
