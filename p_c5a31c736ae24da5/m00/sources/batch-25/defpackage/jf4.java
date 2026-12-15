package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateListener;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerDetectorViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import javax.inject.Provider;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class jf4 implements qy2, kk2, d12, og1, uu1, Provider, TracingStateListener, UIConstantsProviderBinding.DefaultEventTypesProvider, UIManagerProvider {
    public final /* synthetic */ int x;

    public /* synthetic */ jf4(int i) {
        this.x = i;
    }

    public static /* synthetic */ void c(int i, Object obj, Object obj2, Object obj3, String str) {
        throw new IllegalArgumentException((str + obj + obj2 + i + obj3).toString());
    }

    public static /* synthetic */ void d(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void f(Object obj, Object obj2, Object obj3, String str) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void g(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new ce1(str + obj + obj2);
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void k(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void m(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static /* synthetic */ void n(StringBuilder sb, Object obj) {
        sb.append(", ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    public static /* synthetic */ void p(String str) {
        throw new JSApplicationIllegalArgumentException(str);
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void r(Object obj, String str) {
        throw new IllegalStateException((str + obj + '\'').toString());
    }

    public boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    public Object apply(Object obj) {
        return (jd7) obj;
    }

    @Override // defpackage.uu1
    public vu1 b(qv5 qv5Var) {
        return new dn4();
    }

    public UIManager createUIManager(ReactApplicationContext reactApplicationContext) {
        int i = sr5.c;
        reactApplicationContext.getClass();
        return null;
    }

    public a12[] e() {
        switch (this.x) {
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return new a12[]{new yg4(t27.n, 16)};
            case 7:
                return new a12[]{new pv4()};
            default:
                return new a12[]{new ah5()};
        }
    }

    public Object get() {
        switch (this.x) {
            case 16:
                return new RNGestureHandlerRootViewManager();
            case 17:
                return new RNGestureHandlerButtonViewManager();
            default:
                return new RNGestureHandlerDetectorViewManager();
        }
    }

    public NativeMap getDefaultEventTypes() {
        int i = ReactInstance.h;
        return Arguments.makeNativeMap(x14.U(new Pair("bubblingEventTypes", tj7.a), new Pair("directEventTypes", tj7.b)));
    }

    public void onStateChanged(TracingState tracingState, boolean z) {
        ReactHostInspectorTarget.e(null, tracingState, z);
    }

    public /* synthetic */ jf4(int i, Object obj) {
        this.x = i;
    }
}
