package com.swmansion.rnscreens.gamma.stack.screen;

import android.view.View;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.cy6;
import defpackage.dr0;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = StackScreenViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b \u0010!J\u001b\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020#0\"H\u0016¢\u0006\u0004\b$\u0010%J-\u0010*\u001a\u0004\u0018\u00010#2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b/\u0010.J\u001f\u00101\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010,\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"},
    d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lyx6;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lyw7;", "getDelegate", "()Lyw7;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lyx6;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Lyx6;Landroid/view/View;I)V", "view", "removeView", "(Lyx6;Landroid/view/View;)V", "removeViewAt", "(Lyx6;I)V", "getChildCount", "(Lyx6;)I", "getChildAt", "(Lyx6;I)Landroid/view/View;", "addEventEmitters", "(Lz97;Lyx6;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lot5;", "props", "Lzz6;", "stateWrapper", "updateState", "(Lyx6;Lot5;Lzz6;)Ljava/lang/Object;", "value", "setActivityMode", "(Lyx6;Ljava/lang/String;)V", "setScreenKey", "", "setPreventNativeDismiss", "(Lyx6;Z)V", "delegate", "Lyw7;", "Companion", "ey6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackScreenViewManager extends ViewGroupManager<yx6> implements jx7 {
    public static final ey6 Companion = new ey6();
    public static final String REACT_CLASS = "RNSStackScreen";
    private final yw7 delegate;

    public StackScreenViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 26);
    }

    public void addEventEmitters(z97 reactContext, yx6 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (View) view);
        if (view.getId() == -1) {
            a66.m("[RNScreens] StackScreen must have its tag set when registering event emitters");
            return;
        }
        z97 z97Var = view.x;
        int id = view.getId();
        z97Var.getClass();
        view.setEventEmitter$react_native_screens_release(new cy6(z97Var, id));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(yx6 parent, View child, int index) {
        uw6 uw6Var;
        parent.getClass();
        child.getClass();
        if (!(child instanceof qw6)) {
            if (index > parent.getChildCount()) {
                throw new JSApplicationCausedNativeException("[RNScreens] StackHeaderConfig must be the last child of StackScreen. ");
            }
            super.addView(parent, child, index);
        } else {
            if (index < parent.getChildCount()) {
                throw new JSApplicationCausedNativeException("[RNScreens] StackHeaderConfig must be the last child of StackScreen. ");
            }
            qw6 qw6Var = (qw6) child;
            parent.F = qw6Var;
            WeakReference weakReference = parent.G;
            if (weakReference == null || (uw6Var = (uw6) weakReference.get()) == null) {
                return;
            }
            uw6Var.a(qw6Var, qw6Var);
        }
    }

    public yx6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new yx6(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(yx6 parent, int index) {
        parent.getClass();
        return (index != parent.getChildCount() || parent.getHeaderConfig$react_native_screens_release() == null) ? parent.getChildAt(index) : parent.getHeaderConfig$react_native_screens_release();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(yx6 parent) {
        parent.getClass();
        return parent.getChildCount() + (parent.getHeaderConfig$react_native_screens_release() != null ? 1 : 0);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return x14.V(new Pair[]{new Pair("topWillAppear", x14.T(new Pair[]{new Pair("registrationName", "onWillAppear")})), new Pair("topWillDisappear", x14.T(new Pair[]{new Pair("registrationName", "onWillDisappear")})), new Pair("topDidAppear", x14.T(new Pair[]{new Pair("registrationName", "onDidAppear")})), new Pair("topDidDisappear", x14.T(new Pair[]{new Pair("registrationName", "onDidDisappear")})), new Pair("topDismiss", x14.T(new Pair[]{new Pair("registrationName", "onDismiss")})), new Pair("topNativeDismissPrevented", x14.T(new Pair[]{new Pair("registrationName", "onNativeDismissPrevented")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(yx6 parent, View view) {
        uw6 uw6Var;
        parent.getClass();
        view.getClass();
        if (!(view instanceof qw6)) {
            super.removeView(parent, view);
            return;
        }
        if (parent.F == ((qw6) view)) {
            parent.F = null;
            WeakReference weakReference = parent.G;
            if (weakReference == null || (uw6Var = (uw6) weakReference.get()) == null) {
                return;
            }
            uw6Var.a(null, null);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(yx6 parent, int index) {
        uw6 uw6Var;
        parent.getClass();
        if (index != getChildCount(parent) - 1 || parent.getHeaderConfig$react_native_screens_release() == null) {
            super.removeViewAt(parent, index);
            return;
        }
        qw6 headerConfig$react_native_screens_release = parent.getHeaderConfig$react_native_screens_release();
        if (headerConfig$react_native_screens_release == null || parent.F != headerConfig$react_native_screens_release) {
            return;
        }
        parent.F = null;
        WeakReference weakReference = parent.G;
        if (weakReference == null || (uw6Var = (uw6) weakReference.get()) == null) {
            return;
        }
        uw6Var.a(null, null);
    }

    public void setActivityMode(yx6 view, String value) {
        view.getClass();
        if (t73.d(value, "attached")) {
            view.setActivityMode(wx6.y);
        } else if (t73.d(value, "detached")) {
            view.setActivityMode(wx6.x);
        } else {
            jf4.p(dr0.j("[RNScreens] Invalid activity mode: ", value, "."));
        }
    }

    public void setPreventNativeDismiss(yx6 view, boolean value) {
        view.getClass();
        view.setPreventNativeDismissEnabled$react_native_screens_release(value);
    }

    public void setScreenKey(yx6 view, String value) {
        view.getClass();
        if (value != null) {
            view.setScreenKey(value);
        } else {
            p70.s("[RNScreens] screenKey must not be null.");
        }
    }

    public Object updateState(yx6 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        view.setStateWrapper$react_native_screens_release(stateWrapper);
        return super.updateState((View) view, props, stateWrapper);
    }

    public /* bridge */ void setPreventNativeDismiss(View view, boolean z) {
        setPreventNativeDismiss((yx6) view, z);
    }

    public /* bridge */ void setScreenKey(View view, String str) {
        setScreenKey((yx6) view, str);
    }

    public /* bridge */ void setActivityMode(View view, String str) {
        setActivityMode((yx6) view, str);
    }
}
