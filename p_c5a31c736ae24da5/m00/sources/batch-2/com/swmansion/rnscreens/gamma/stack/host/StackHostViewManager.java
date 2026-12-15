package com.swmansion.rnscreens.gamma.stack.host;

import android.view.View;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.ViewGroupManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = StackHostViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001*B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;",
    "Lux6;", "", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lyw7;", "getDelegate", "()Lyw7;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lux6;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Lux6;Landroid/view/View;I)V", "view", "removeView", "(Lux6;Landroid/view/View;)V", "removeViewAt", "(Lux6;I)V", "removeAllViews", "(Lux6;)V", "getChildAt", "(Lux6;I)Landroid/view/View;", "getChildCount", "(Lux6;)I", "onDropViewInstance", "", "needsCustomLayoutForChildren", "()Z", "delegate", "Lyw7;", "Companion", "vx6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackHostViewManager extends ViewGroupManager<ux6> implements jx7 {
    public static final vx6 Companion = new vx6();
    public static final String REACT_CLASS = "RNSStackHost";
    private final yw7 delegate;

    public StackHostViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 25);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(ux6 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof yx6)) {
            p70.s("[RNScreens] Attempt to attach child that is not of type javaClass");
            return;
        }
        yx6 yx6Var = (yx6) child;
        parent.y.add(index, yx6Var);
        yx6Var.setStackHost$react_native_screens_release(new WeakReference(parent));
        if (yx6Var.getActivityMode() == wx6.y) {
            vd2 vd2Var = parent.A;
            vd2Var.getClass();
            vd2Var.a.add(new hh5(yx6Var));
        }
    }

    public ux6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new ux6(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(ux6 parent, int index) {
        parent.getClass();
        return (View) gl0.E0(index, parent.getRenderedScreens$react_native_screens_release());
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(ux6 parent) {
        parent.getClass();
        return parent.getRenderedScreens$react_native_screens_release().size();
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.iy2
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    public void onDropViewInstance(ux6 view) {
        view.getClass();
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
    public void removeAllViews(ux6 parent) {
        parent.getClass();
        ArrayList arrayList = parent.y;
        Iterator it = gl0.t0(arrayList).iterator();
        while (true) {
            ListIterator listIterator = ((s56) it).y;
            if (!listIterator.hasPrevious()) {
                arrayList.clear();
                return;
            }
            parent.a((yx6) listIterator.previous());
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(ux6 parent, View view) {
        parent.getClass();
        view.getClass();
        if (!(view instanceof yx6)) {
            p70.s("[RNScreens] Attempt to attach child that is not of type javaClass");
            return;
        }
        yx6 yx6Var = (yx6) view;
        parent.y.remove(yx6Var);
        parent.a(yx6Var);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(ux6 parent, int index) {
        parent.getClass();
        Object objRemove = parent.y.remove(index);
        objRemove.getClass();
        parent.a((yx6) objRemove);
    }
}
