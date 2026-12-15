package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.testranker.android.MainActivity;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bn5 extends tm5 {
    public static final String p = iz5.a.b(tm5.class).j();
    public final MainActivity f;
    public tm5 g;
    public final ArrayList h;
    public final ArrayList i;
    public final ok j;
    public final z47 k;
    public final z47 l;
    public final zm0 m;
    public final ni4 n;
    public final z47 o;

    public bn5(MainActivity mainActivity, m04 m04Var) {
        super((qm5) mainActivity, (String) null);
        this.f = mainActivity;
        this.g = m04Var;
        z47 z47Var = vz1.b;
        List listL = a51.l();
        ArrayList arrayList = new ArrayList();
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            List listCreateReactActivityLifecycleListeners = ((nz4) it.next()).createReactActivityLifecycleListeners(this.f);
            listCreateReactActivityLifecycleListeners.getClass();
            ml0.n0(arrayList, listCreateReactActivityLifecycleListeners);
        }
        this.h = arrayList;
        z47 z47Var2 = vz1.b;
        List listL2 = a51.l();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listL2.iterator();
        while (it2.hasNext()) {
            List listCreateReactActivityHandlers = ((nz4) it2.next()).createReactActivityHandlers(this.f);
            listCreateReactActivityHandlers.getClass();
            ml0.n0(arrayList2, listCreateReactActivityHandlers);
        }
        this.i = arrayList2;
        this.j = new ok(0);
        this.k = new z47(new um5(this, 0));
        this.l = new z47(new um5(this, 1));
        this.m = ua1.a();
        this.n = new ni4();
        this.o = new z47(new vm5(0));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Unit a(bn5 bn5Var, tt0 tt0Var) {
        wm5 wm5Var;
        if (tt0Var instanceof wm5) {
            wm5Var = (wm5) tt0Var;
            int i = wm5Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                wm5Var.z = i - Integer.MIN_VALUE;
            } else {
                wm5Var = new wm5(bn5Var, tt0Var);
            }
        } else {
            wm5Var = new wm5(bn5Var, tt0Var);
        }
        Object obj = wm5Var.x;
        int i2 = wm5Var.z;
        if (i2 == 0) {
            tn2.C(obj);
            bn5Var.f.getClass();
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            tn2.C(obj);
            return Unit.INSTANCE;
        }
        a66.m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public static final Object b(bn5 bn5Var, String str, boolean z, tt0 tt0Var) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InvocationTargetException {
        xm5 xm5Var;
        View view;
        ArrayList arrayList = bn5Var.h;
        Activity activity = bn5Var.f;
        if (tt0Var instanceof xm5) {
            xm5Var = (xm5) tt0Var;
            int i = xm5Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                xm5Var.A = i - Integer.MIN_VALUE;
            } else {
                xm5Var = new xm5(bn5Var, tt0Var);
            }
        } else {
            xm5Var = new xm5(bn5Var, tt0Var);
        }
        Object obj = xm5Var.y;
        int i2 = xm5Var.A;
        if (i2 == 0) {
            tn2.C(obj);
            ViewGroup viewGroup = (ViewGroup) ij6.Q(ij6.V(gl0.u0(bn5Var.i), new w53(bn5Var, 25)));
            if (viewGroup != null) {
                Field declaredField = tm5.class.getDeclaredField("e");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(bn5Var.g);
                obj2.getClass();
                tn5 tn5Var = (tn5) obj2;
                if (str == null) {
                    p70.s("Required value was null.");
                    return null;
                }
                tn5Var.c(str);
                if (ak4.c.enableBridgelessArchitecture()) {
                    pt5 pt5Var = tn5Var.g;
                    view = pt5Var != null ? (rt5) ((qt5) pt5Var).c.get() : null;
                } else {
                    view = tn5Var.b;
                }
                ViewParent parent = view != null ? view.getParent() : null;
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(view);
                }
                viewGroup.addView(view, -1);
                activity.setContentView(viewGroup);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((dn5) it.next()).onContentChanged(activity);
                }
                return Unit.INSTANCE;
            }
            if (!z) {
                bn5Var.e(new Class[]{String.class}, new String[]{str});
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((dn5) it2.next()).onContentChanged(activity);
                }
                return Unit.INSTANCE;
            }
            so7 so7Var = (so7) bn5Var.l.getValue();
            xm5Var.x = str;
            xm5Var.A = 1;
            Object objC = c(so7Var, xm5Var);
            ov0 ov0Var = ov0.x;
            if (objC == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = xm5Var.x;
            tn2.C(obj);
        }
        bn5Var.e(new Class[]{String.class}, new String[]{str});
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((dn5) it3.next()).onContentChanged(activity);
        }
        return Unit.INSTANCE;
    }

    public static Object c(so7 so7Var, tt0 tt0Var) {
        if (so7Var == null) {
            return Unit.INSTANCE;
        }
        xc0 xc0Var = new xc0(1, ej2.u(tt0Var));
        xc0Var.u();
        c7 c7Var = new c7(22, xc0Var);
        uo7 uo7Var = so7Var.a;
        Context context = so7Var.b;
        boolean z = so7Var.c;
        ra1 ra1Var = xj1.a;
        qj8.q(zj4.c(m91.x), null, null, new to7(uo7Var, context, z, c7Var, null), 3);
        Object objS = xc0Var.s();
        return objS == ov0.x ? objS : Unit.INSTANCE;
    }

    public static /* synthetic */ void g(bn5 bn5Var, Function2 function2) {
        bn5Var.f(qv0.x, function2);
    }

    @Override // defpackage.tm5
    public final Bundle composeLaunchOptions() {
        return (Bundle) d("composeLaunchOptions");
    }

    @Override // defpackage.tm5
    public final ps5 createRootView() {
        return (ps5) d("createRootView");
    }

    public final Object d(String str) throws NoSuchMethodException {
        ok okVar = this.j;
        Method declaredMethod = (Method) okVar.get(str);
        if (declaredMethod == null) {
            declaredMethod = tm5.class.getDeclaredMethod(str, null);
            declaredMethod.setAccessible(true);
            okVar.put(str, declaredMethod);
        }
        return declaredMethod.invoke(this.g, null);
    }

    public final void e(Class[] clsArr, Object[] objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        ok okVar = this.j;
        Method declaredMethod = (Method) okVar.get("loadApp");
        if (declaredMethod == null) {
            declaredMethod = tm5.class.getDeclaredMethod("loadApp", (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            declaredMethod.setAccessible(true);
            okVar.put("loadApp", declaredMethod);
        }
        declaredMethod.invoke(this.g, Arrays.copyOf(objArr, objArr.length));
    }

    public final void f(qv0 qv0Var, Function2 function2) {
        xq3 xq3Var;
        MainActivity mainActivity = this.f;
        mainActivity.getClass();
        ir3 ir3Var = mainActivity.x;
        ir3Var.getClass();
        r21 r21Var = ir3Var.a;
        loop0: while (true) {
            xq3Var = (xq3) ((AtomicReference) r21Var.x).get();
            if (xq3Var != null) {
                break;
            }
            h37 h37VarA = a51.a();
            ra1 ra1Var = xj1.a;
            xq3Var = new xq3(ir3Var, u53.D(h37VarA, n04.a.z));
            AtomicReference atomicReference = (AtomicReference) r21Var.x;
            do {
                if (atomicReference.compareAndSet(null, xq3Var)) {
                    ra1 ra1Var2 = xj1.a;
                    qj8.q(xq3Var, n04.a.z, null, new li(19, null, xq3Var), 2);
                    break loop0;
                }
            } while (atomicReference.get() == null);
        }
        qj8.q(xq3Var, null, qv0Var, new do2(this, function2, null, 1), 1);
    }

    @Override // defpackage.tm5
    public final Context getContext() {
        return (Context) d("getContext");
    }

    @Override // defpackage.tm5
    public final Bundle getLaunchOptions() {
        return (Bundle) d("getLaunchOptions");
    }

    @Override // defpackage.tm5
    public final String getMainComponentName() {
        return this.g.getMainComponentName();
    }

    @Override // defpackage.tm5
    public final Activity getPlainActivity() {
        return (Activity) d("getPlainActivity");
    }

    @Override // defpackage.tm5
    public final tn5 getReactDelegate() {
        return (tn5) d("getReactDelegate");
    }

    @Override // defpackage.tm5
    public final so5 getReactHost() {
        return (so5) this.k.getValue();
    }

    @Override // defpackage.tm5
    public final xp5 getReactInstanceManager() {
        xp5 reactInstanceManager = this.g.getReactInstanceManager();
        reactInstanceManager.getClass();
        return reactInstanceManager;
    }

    @Override // defpackage.tm5
    public final boolean isFabricEnabled() {
        return ((Boolean) d("isFabricEnabled")).booleanValue();
    }

    @Override // defpackage.tm5
    public final boolean isWideColorGamutEnabled() {
        return ((Boolean) d("isWideColorGamutEnabled")).booleanValue();
    }

    @Override // defpackage.tm5
    public final void loadApp(String str) {
        f(qv0.A, new ii(this, str, null, 26));
    }

    @Override // defpackage.tm5
    public final void onActivityResult(int i, int i2, Intent intent) {
        g(this, new ym5(this, i, i2, intent, null));
    }

    @Override // defpackage.tm5
    public final boolean onBackPressed() {
        boolean z;
        if (this.m.L()) {
            ArrayList arrayList = this.h;
            ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(((dn5) it.next()).onBackPressed()));
            }
            Iterator it2 = arrayList2.iterator();
            loop1: while (true) {
                z = false;
                while (true) {
                    if (!it2.hasNext()) {
                        break loop1;
                    }
                    boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || zBooleanValue) {
                        z = true;
                    }
                }
            }
            boolean zOnBackPressed = this.g.onBackPressed();
            if (z || zOnBackPressed) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.tm5
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        g(this, new ii(this, configuration, null, 27));
    }

    @Override // defpackage.tm5
    public final void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException {
        MainActivity mainActivity;
        ArrayList arrayList = this.i;
        tm5 tm5Var = (tm5) ij6.Q(ij6.V(gl0.u0(arrayList), new w53(this, 24)));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            mainActivity = this.f;
            if (!zHasNext) {
                break;
            } else {
                ((cn5) it.next()).b(mainActivity);
            }
        }
        if (tm5Var == null || tm5Var.equals(this)) {
            f(qv0.A, new zm5(this, null, 0));
        } else {
            Field declaredField = qm5.class.getDeclaredField("W");
            declaredField.setAccessible(true);
            Field declaredField2 = Field.class.getDeclaredField("accessFlags");
            declaredField2.setAccessible(true);
            declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
            declaredField.set(mainActivity, tm5Var);
            this.g = tm5Var;
            tm5Var.onCreate(bundle);
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((dn5) it2.next()).onCreate(mainActivity, bundle);
        }
    }

    @Override // defpackage.tm5
    public final void onDestroy() {
        qj8.q((nv0) this.o.getValue(), null, null, new gm0(this, null), 3);
    }

    @Override // defpackage.tm5
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z;
        keyEvent.getClass();
        if (this.m.L()) {
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((cn5) it.next()).getClass();
                arrayList2.add(Boolean.FALSE);
            }
            Iterator it2 = arrayList2.iterator();
            loop1: while (true) {
                z = false;
                while (true) {
                    if (!it2.hasNext()) {
                        break loop1;
                    }
                    boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || zBooleanValue) {
                        z = true;
                    }
                }
            }
            if (z || this.g.onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.tm5
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        boolean z;
        keyEvent.getClass();
        if (this.m.L()) {
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((cn5) it.next()).getClass();
                arrayList2.add(Boolean.FALSE);
            }
            Iterator it2 = arrayList2.iterator();
            loop1: while (true) {
                z = false;
                while (true) {
                    if (!it2.hasNext()) {
                        break loop1;
                    }
                    boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || zBooleanValue) {
                        z = true;
                    }
                }
            }
            if (z || this.g.onKeyLongPress(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.tm5
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        boolean z;
        keyEvent.getClass();
        if (this.m.L()) {
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((cn5) it.next()).getClass();
                arrayList2.add(Boolean.FALSE);
            }
            Iterator it2 = arrayList2.iterator();
            loop1: while (true) {
                z = false;
                while (true) {
                    if (!it2.hasNext()) {
                        break loop1;
                    }
                    boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || zBooleanValue) {
                        z = true;
                    }
                }
            }
            if (z || this.g.onKeyUp(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.tm5
    public final boolean onNewIntent(Intent intent) {
        boolean z;
        if (this.m.L()) {
            ArrayList arrayList = this.h;
            ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(((dn5) it.next()).onNewIntent(intent)));
            }
            Iterator it2 = arrayList2.iterator();
            loop1: while (true) {
                z = false;
                while (true) {
                    if (!it2.hasNext()) {
                        break loop1;
                    }
                    boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || zBooleanValue) {
                        z = true;
                    }
                }
            }
            boolean zOnNewIntent = this.g.onNewIntent(intent);
            if (z || zOnNewIntent) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.tm5
    public final void onPause() {
        g(this, new zm5(this, null, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tm5
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (i == 19534) {
            return;
        }
        g(this, new gm0(this, i, strArr, iArr, null, 2));
    }

    @Override // defpackage.tm5
    public final void onResume() {
        g(this, new zm5(this, null, 2));
    }

    @Override // defpackage.tm5
    public final void onUserLeaveHint() {
        g(this, new zm5(this, null, 3));
    }

    @Override // defpackage.tm5
    public final void onWindowFocusChanged(boolean z) {
        g(this, new an5(this, z, null));
    }

    @Override // defpackage.tm5
    public final void requestPermissions(String[] strArr, int i, o25 o25Var) {
        strArr.getClass();
        g(this, new gm0(this, strArr, i, o25Var, null));
    }
}
