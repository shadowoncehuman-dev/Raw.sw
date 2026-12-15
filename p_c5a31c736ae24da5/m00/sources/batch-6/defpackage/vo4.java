package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import com.facebook.hermes.instrumentation.HermesSamplingProfiler;
import com.facebook.hermes.reactexecutor.HermesExecutor;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vo4 implements cb4, t40, ev0, x93, ss1, ou4, it2, dw5, ll1, q12, JavaScriptExecutorFactory, e44 {
    public static be1 G;
    public static vo4 L;
    public static vo4 y;
    public final /* synthetic */ int x;
    public static final vo4 z = new vo4(1);
    public static final /* synthetic */ vo4 A = new vo4(2);
    public static final vo4 B = new vo4(3);
    public static final vo4 C = new vo4(4);
    public static final vo4 D = new vo4(5);
    public static final vo4 E = new vo4(6);
    public static final vo4 F = new vo4(7);
    public static final vo4 H = new vo4(8);
    public static final vo4 I = new vo4(9);
    public static final vo4 J = new vo4(11);
    public static final vo4 K = new vo4(12);

    public vo4(yv4 yv4Var) {
        this.x = 15;
        yv4Var.getClass();
    }

    public static vo4 j(Context context, int i) {
        qj8.c("Cannot create a CalendarItemStyle with a styleResId of 0", i != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, vh5.u);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        vj8.j(context, typedArrayObtainStyledAttributes, 4);
        vj8.j(context, typedArrayObtainStyledAttributes, 9);
        vj8.j(context, typedArrayObtainStyledAttributes, 7);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        am6.e(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0)).a();
        typedArrayObtainStyledAttributes.recycle();
        vo4 vo4Var = new vo4(16);
        qj8.d(rect.left);
        qj8.d(rect.top);
        qj8.d(rect.right);
        qj8.d(rect.bottom);
        return vo4Var;
    }

    public static synchronized vo4 k() {
        try {
            if (y == null) {
                y = new vo4(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return y;
    }

    public static boolean l(int i) {
        return 5 <= i;
    }

    public static ze4 m(cf5 cf5Var) {
        int i = cf5Var == null ? -1 : ng5.a[cf5Var.ordinal()];
        ze4 ze4Var = ze4.y;
        if (i == 1) {
            return ze4Var;
        }
        if (i == 2) {
            return ze4.A;
        }
        if (i != 3) {
            return i != 4 ? ze4Var : ze4.z;
        }
        return ze4.B;
    }

    public static void n(int i, String str, String str2, Throwable th) {
        String strI = dr0.i("unknown:", str);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append('\n');
        sb.append(th == null ? "" : Log.getStackTraceString(th));
        Log.println(i, strI, sb.toString());
    }

    public static void o(String str, int i, String str2) {
        Log.println(i, "unknown:" + str, str2);
    }

    public Object S(Object obj) {
        switch (this.x) {
            case 5:
                Collection collection = (Collection) obj;
                if (collection != null) {
                    return un2.Y(collection);
                }
                return null;
            default:
                Map map = (Map) obj;
                if (map != null) {
                    return un2.a0(map);
                }
                return null;
        }
    }

    public c15 a(et2 et2Var, at2 at2Var) {
        return new ht2(et2Var, at2Var);
    }

    public long b() {
        throw new NoSuchElementException();
    }

    public JavaScriptExecutor create() {
        as2 as2Var = HermesExecutor.a;
        return new HermesExecutor(as2.a());
    }

    public Rect d(Activity activity) throws Exception {
        s40 s40Var = t40.b;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutoutL = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                objInvoke.getClass();
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                objInvoke2.getClass();
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            s40Var.getClass();
            Log.w(s40.b, e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (l10.v(obj2)) {
                    displayCutoutL = l10.l(obj2);
                }
            } catch (Exception e2) {
                if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                    throw e2;
                }
                s40Var.getClass();
                Log.w(s40.b, e2);
            }
            if (displayCutoutL != null) {
                if (rect.left == l10.x(displayCutoutL)) {
                    rect.left = 0;
                }
                if (point.x - rect.right == l10.C(displayCutoutL)) {
                    rect.right = l10.C(displayCutoutL) + rect.right;
                }
                if (rect.top == l10.b(displayCutoutL)) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == l10.A(displayCutoutL)) {
                    rect.bottom = l10.A(displayCutoutL) + rect.bottom;
                }
            }
        }
        return rect;
    }

    public long e() {
        throw new NoSuchElementException();
    }

    public void f(Object obj) {
        ((List) obj).clear();
    }

    public i56 getReturnType() {
        switch (this.x) {
            case 5:
                return i56.I;
            default:
                return i56.H;
        }
    }

    public vn3 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    public c15 h() {
        return new ht2(et2.n, null);
    }

    public Boolean i() {
        return Boolean.TRUE;
    }

    public boolean next() {
        return false;
    }

    public void startSamplingProfiler() {
        HermesSamplingProfiler.enable();
    }

    public void stopSamplingProfiler(String str) {
        str.getClass();
        HermesSamplingProfiler.dumpSampledTraceToFile(str);
        HermesSamplingProfiler.disable();
    }

    public Object t0() {
        return new is3(true);
    }

    public String toString() {
        switch (this.x) {
            case 26:
                return "JSIExecutor+HermesRuntime";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ vo4(int i) {
        this.x = i;
    }

    public void c() {
    }

    public void g(x10 x10Var, Bitmap bitmap) {
    }
}
