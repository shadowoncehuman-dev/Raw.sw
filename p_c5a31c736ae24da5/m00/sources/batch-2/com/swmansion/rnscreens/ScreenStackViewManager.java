package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ScreenStackViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackViewManager;",
    "Lcom/facebook/react/uimanager/ViewGroupManager;", "Ljf6;", "<init>", "()V", "Lfe6;", "screen", "", "prepareOutTransition", "(Lfe6;)V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Ljf6;", "parent", "Landroid/view/View;", "child", "", "index", "addView", "(Ljf6;Landroid/view/View;I)V", "removeViewAt", "(Ljf6;I)V", "invalidate", "getChildCount", "(Ljf6;)I", "getChildAt", "(Ljf6;I)Landroid/view/View;", "", "needsCustomLayoutForChildren", "()Z", "Lyw7;", "getDelegate", "()Lyw7;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "view", "value", "setNativeContainerBackgroundColor", "(Ljf6;Ljava/lang/Integer;)V", "delegate", "Lyw7;", "Companion", "uf6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenStackViewManager extends ViewGroupManager<jf6> implements jx7 {
    public static final uf6 Companion = new uf6();
    public static final String REACT_CLASS = "RNSScreenStack";
    private final yw7 delegate;

    public ScreenStackViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 20);
    }

    private final void prepareOutTransition(fe6 screen) {
        if (screen != null) {
            screen.O = true;
            if (screen.P) {
                return;
            }
            screen.P = true;
            screen.e(screen);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(jf6 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof fe6)) {
            p70.s("Attempt attach child that is not of type Screen");
            return;
        }
        ConcurrentHashMap concurrentHashMap = NativeProxy.a;
        fe6 fe6Var = (fe6) child;
        NativeProxy.a.put(Integer.valueOf(fe6Var.getId()), new WeakReference(fe6Var));
        af6 af6VarA = parent.a(fe6Var);
        fe6Var.setFragmentWrapper(af6VarA);
        ((pe6) parent).x.add(index, af6VarA);
        fe6Var.setContainer(parent);
        parent.e();
    }

    public jf6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new jf6(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(jf6 parent, int index) {
        parent.getClass();
        return ((ScreenFragment) ((af6) ((pe6) parent).x.get(index))).e0();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(jf6 parent) {
        parent.getClass();
        return parent.getScreenCount();
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return x14.V(new Pair[]{new Pair("topFinishTransitioning", x14.V(new Pair[]{new Pair("registrationName", "onFinishTransitioning")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void invalidate() {
        super.invalidate();
        ConcurrentHashMap concurrentHashMap = NativeProxy.a;
        NativeProxy.a.clear();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.iy2
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(jf6 parent, int index) {
        parent.getClass();
        fe6 fe6VarE0 = ((ScreenFragment) ((af6) ((pe6) parent).x.get(index))).e0();
        prepareOutTransition(fe6VarE0);
        parent.i(index);
        ConcurrentHashMap concurrentHashMap = NativeProxy.a;
        NativeProxy.a.remove(Integer.valueOf(fe6VarE0.getId()));
    }

    public /* bridge */ void setNativeContainerBackgroundColor(View view, Integer num) {
        setNativeContainerBackgroundColor((jf6) view, num);
    }

    public void setNativeContainerBackgroundColor(jf6 view, Integer value) {
        view.getClass();
    }
}
