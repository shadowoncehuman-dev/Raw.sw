package com.swmansion.rnscreens.gamma.tabs.host;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import defpackage.dr0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = TabsHostViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010\u001cJ!\u0010'\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010&\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010&\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010+J!\u0010-\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010&\u001a\u00020)H\u0016¢\u0006\u0004\b/\u0010+J!\u00100\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b0\u00101R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"},
    d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/host/TabsHostViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lm67;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lm67;", "Lyw7;", "getDelegate", "()Lyw7;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Lm67;Landroid/view/View;I)V", "removeView", "(Lm67;Landroid/view/View;)V", "removeViewAt", "(Lm67;I)V", "removeAllViews", "(Lm67;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "view", "addEventEmitters", "(Lz97;Lm67;)V", "onDropViewInstance", "Lcom/facebook/react/bridge/ReadableMap;", "value", "setNavStateRequest", "(Lm67;Lcom/facebook/react/bridge/ReadableMap;)V", "", "setRejectStaleNavStateUpdates", "(Lm67;Z)V", "setTabBarHidden", "setNativeContainerBackgroundColor", "(Lm67;Ljava/lang/Integer;)V", "setTabBarRespectsIMEInsets", "setColorScheme", "(Lm67;Ljava/lang/String;)V", "delegate", "Lyw7;", "Companion", "p67", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsHostViewManager extends ViewGroupManager<m67> implements jx7 {
    public static final p67 Companion = new p67();
    public static final String REACT_CLASS = "RNSTabsHostAndroid";
    private final yw7 delegate;

    public TabsHostViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 27);
    }

    public void addEventEmitters(z97 reactContext, m67 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (View) view);
        if (view.getId() == -1) {
            a66.m("[RNScreens] TabsHost must have its tag set when registering event emitters");
            return;
        }
        z97 z97Var = view.x;
        int id = view.getId();
        z97Var.getClass();
        view.setEventEmitter$react_native_screens_release(new n67(z97Var, id));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(m67 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof v67)) {
            p70.s("[RNScreens] Attempt to attach child that is not of type javaClass");
            return;
        }
        v67 v67Var = (v67) child;
        k67 k67Var = parent.B;
        int maxItemCount = k67Var.getBottomNavigationView$react_native_screens_release().getMaxItemCount();
        if (index >= maxItemCount) {
            p70.q(dr0.f(index, "[RNScreens] Attempt to insert TabsScreen at index ", maxItemCount, "; BottomNavigationView supports at most ", " items"));
            return;
        }
        parent.y.add(index, v67Var);
        v67Var.setTabsScreenDelegate$react_native_screens_release(k67Var);
        k67Var.z.add(index, new TabsScreenFragment(v67Var));
        l67 l67Var = k67Var.C;
        l67Var.a = true;
        l67Var.b = true;
        l67Var.c = true;
    }

    public m67 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new m67(reactContext);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return x14.V(new Pair[]{new Pair("topTabSelected", x14.T(new Pair[]{new Pair("registrationName", "onTabSelected")})), new Pair("topTabSelectionPrevented", x14.T(new Pair[]{new Pair("registrationName", "onTabSelectionPrevented")})), new Pair("topTabSelectionRejected", x14.T(new Pair[]{new Pair("registrationName", "onTabSelectionRejected")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onDropViewInstance(m67 view) {
        view.getClass();
        k67 k67Var = view.B;
        k67Var.getClass();
        t46 t46Var = k67Var.K;
        t46Var.getClass();
        ArrayList arrayList = t46Var.a;
        if (!t46Var.b) {
            arrayList.remove(view);
        }
        if (t46Var.b) {
            a66.m("[RNScreens] TabsNavigationStateObserverRegistry.clear during emission");
            return;
        }
        arrayList.clear();
        k67Var.setPendingNavigationStateUpdate$react_native_screens_release(null);
        z97 z97Var = view.x;
        z97Var.getClass();
        UIManager uIManagerT = t73.t(z97Var);
        if (uIManagerT == null) {
            a66.m("[RNScreens] UIManager must not be null");
        } else {
            uIManagerT.removeUIManagerEventListener(view);
            super.onDropViewInstance((View) view);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public void removeAllViews(m67 parent) {
        parent.getClass();
        ArrayList arrayList = parent.y;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((v67) it.next()).setTabsScreenDelegate$react_native_screens_release(null);
        }
        arrayList.clear();
        k67 k67Var = parent.B;
        k67Var.z.clear();
        l67 l67Var = k67Var.C;
        l67Var.a = true;
        l67Var.b = true;
        l67Var.c = true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(m67 parent, View child) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof v67)) {
            p70.s("[RNScreens] Attempt to detach child that is not of type javaClass");
            return;
        }
        v67 v67Var = (v67) child;
        if (parent.y.removeIf(new j67(1, new i67(v67Var, 1)))) {
            k67 k67Var = parent.B;
            k67Var.getClass();
            if (k67Var.z.removeIf(new j67(0, new i67(v67Var, 0)))) {
                l67 l67Var = k67Var.C;
                l67Var.a = true;
                l67Var.b = true;
                l67Var.c = true;
            }
            v67Var.setTabsScreenDelegate$react_native_screens_release(null);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(m67 parent, int index) {
        parent.getClass();
        v67 v67Var = (v67) parent.y.remove(index);
        k67 k67Var = parent.B;
        v67 v67Var2 = ((TabsScreenFragment) k67Var.z.remove(index)).t0;
        l67 l67Var = k67Var.C;
        l67Var.a = true;
        l67Var.b = true;
        l67Var.c = true;
        v67Var.setTabsScreenDelegate$react_native_screens_release(null);
    }

    public void setColorScheme(m67 view, String value) {
        view.getClass();
        if (value != null) {
            int iHashCode = value.hashCode();
            if (iHashCode != 3075958) {
                if (iHashCode != 102970646) {
                    if (iHashCode == 1946980603 && value.equals("inherit")) {
                        view.setColorScheme$react_native_screens_release(vl0.x);
                        return;
                    }
                } else if (value.equals("light")) {
                    view.setColorScheme$react_native_screens_release(vl0.y);
                    return;
                }
            } else if (value.equals("dark")) {
                view.setColorScheme$react_native_screens_release(vl0.z);
                return;
            }
        }
        jf4.p(dr0.j("[RNScreens] Invalid color scheme: ", value, "."));
    }

    public void setNativeContainerBackgroundColor(m67 view, Integer value) {
        view.getClass();
        view.setNativeContainerBackgroundColor(value);
    }

    public void setNavStateRequest(m67 view, ReadableMap value) {
        view.getClass();
        if (value == null) {
            p70.s("[RNScreens] navStateRequest must not be nullish");
            return;
        }
        String string = value.getString("selectedScreenKey");
        if (string == null) {
            p70.s("Required value was null.");
        } else {
            view.B.setPendingNavigationStateUpdate$react_native_screens_release(new t67(string, value.getInt("baseProvenance"), f67.y));
        }
    }

    public void setRejectStaleNavStateUpdates(m67 view, boolean value) {
        view.getClass();
        view.setRejectStaleNavigationStateUpdates$react_native_screens_release(value);
    }

    public void setTabBarHidden(m67 view, boolean value) {
        view.getClass();
        view.setTabBarHidden(value);
    }

    public void setTabBarRespectsIMEInsets(m67 view, boolean value) {
        view.getClass();
        view.setTabBarRespectsIMEInsets(value);
    }

    public /* bridge */ void setNativeContainerBackgroundColor(View view, Integer num) {
        setNativeContainerBackgroundColor((m67) view, num);
    }

    public /* bridge */ void setRejectStaleNavStateUpdates(View view, boolean z) {
        setRejectStaleNavStateUpdates((m67) view, z);
    }

    public /* bridge */ void setTabBarHidden(View view, boolean z) {
        setTabBarHidden((m67) view, z);
    }

    public /* bridge */ void setTabBarRespectsIMEInsets(View view, boolean z) {
        setTabBarRespectsIMEInsets((m67) view, z);
    }

    public /* bridge */ void setNavStateRequest(View view, ReadableMap readableMap) {
        setNavStateRequest((m67) view, readableMap);
    }

    public /* bridge */ void setColorScheme(View view, String str) {
        setColorScheme((m67) view, str);
    }
}
