package com.swmansion.rnscreens.gamma.modals.formsheet;

import android.animation.AnimatorSet;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.de2;
import defpackage.dr1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = FormSheetHostViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010%J\u001f\u0010+\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010\u001aJ\u001f\u0010.\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010\u001aJ\u001f\u0010/\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b/\u0010%J\u001f\u00100\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b0\u0010%J!\u00101\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b1\u00102J\u001b\u00105\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020403H\u0016¢\u0006\u0004\b5\u00106J-\u0010;\u001a\u0004\u0018\u0001042\u0006\u0010!\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b=\u0010\u001cJ\u001f\u0010>\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b@\u0010\u001cR\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"},
    d2 = {"Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetHostViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lle2;", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lle2;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Lle2;Landroid/view/View;I)V", "removeView", "(Lle2;Landroid/view/View;)V", "removeViewAt", "(Lle2;I)V", "removeAllViews", "(Lle2;)V", "getChildCount", "(Lle2;)I", "getChildAt", "(Lle2;I)Landroid/view/View;", "view", "", "value", "setIsOpen", "(Lle2;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "setDetents", "(Lle2;Lcom/facebook/react/bridge/ReadableArray;)V", "setPrefersGrabberVisible", "", "setPreferredCornerRadius", "(Lle2;F)V", "setLargestUndimmedDetentIndex", "setInitialDetentIndex", "setPrefersScrollingExpandsWhenScrolledToEdge", "setPreventNativeDismiss", "setNativeContainerBackgroundColor", "(Lle2;Ljava/lang/Integer;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lot5;", "props", "Lzz6;", "stateWrapper", "updateState", "(Lle2;Lot5;Lzz6;)Ljava/lang/Object;", "onAfterUpdateTransaction", "addEventEmitters", "(Lz97;Lle2;)V", "onDropViewInstance", "delegate", "Lyw7;", "Companion", "ne2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FormSheetHostViewManager extends ViewGroupManager<le2> implements jx7 {
    public static final ne2 Companion = new ne2();
    public static final String REACT_CLASS = "RNSFormSheetHost";
    private final yw7 delegate;

    public FormSheetHostViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 12);
    }

    public void addEventEmitters(z97 reactContext, le2 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (View) view);
        if (view.getId() == -1) {
            a66.m("[RNScreens] FormSheetHost must have its tag set when registering event emitters");
            return;
        }
        z97 z97Var = view.x;
        int id = view.getId();
        z97Var.getClass();
        view.setEventEmitter$react_native_screens_release(new me2(z97Var, id));
        je2 je2Var = view.H;
        je2Var.i.c(je2.j[0], view.getEventEmitter$react_native_screens_release());
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(le2 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        parent.G.addView(child, index);
    }

    public le2 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new le2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(le2 parent, int index) {
        parent.getClass();
        return parent.G.getChildAt(index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(le2 parent) {
        parent.getClass();
        return parent.getReactSubviewCount$react_native_screens_release();
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return x14.V(new Pair[]{new Pair("topNativeDismiss", x14.T(new Pair[]{new Pair("registrationName", "onNativeDismiss")})), new Pair("topSyncFlush", x14.T(new Pair[]{new Pair("registrationName", "onSyncFlush")})), new Pair("topWillAppear", x14.T(new Pair[]{new Pair("registrationName", "onWillAppear")})), new Pair("topDidAppear", x14.T(new Pair[]{new Pair("registrationName", "onDidAppear")})), new Pair("topWillDisappear", x14.T(new Pair[]{new Pair("registrationName", "onWillDisappear")})), new Pair("topDidDisappear", x14.T(new Pair[]{new Pair("registrationName", "onDidDisappear")})), new Pair("topDetentChanged", x14.T(new Pair[]{new Pair("registrationName", "onDetentChanged")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onAfterUpdateTransaction(le2 view) {
        r21 r21Var;
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        boolean z = view.A;
        List list = view.E;
        boolean z2 = view.B;
        int i = view.F;
        float f = view.C;
        Integer num = view.D;
        ce2 ce2Var = new ce2(z, list, z2, i, f, num);
        je2 je2Var = view.H;
        be2 be2Var = je2Var.f;
        ce2 ce2Var2 = je2Var.a;
        je2Var.a = ce2Var;
        boolean z3 = !ce2Var2.a && z;
        if (!t73.d(ce2Var2.b, list) || z3) {
            fk fkVar = je2Var.g;
            Double dValueOf = Double.valueOf(1.0d);
            if (list.isEmpty()) {
                r21Var = new r21(hl0.S(dValueOf));
            } else {
                try {
                    r21Var = new r21(list);
                } catch (IllegalArgumentException e) {
                    Log.e("[RNScreens]", "Invalid FormSheet detents: " + list + ". Falling back to large detent.", e);
                    r21Var = new r21(hl0.S(dValueOf));
                }
            }
            fkVar.k = r21Var;
            fkVar.d = ce2Var.d;
            fkVar.e = z3;
            fkVar.i();
        }
        boolean z4 = ce2Var2.c;
        boolean z5 = ce2Var.c;
        if (z4 != z5) {
            je2Var.b.setGrabberVisible$react_native_screens_release(z5);
        }
        float f2 = ce2Var2.e;
        float f3 = ce2Var.e;
        if (f2 != f3 && be2Var.h) {
            be2Var.b = f3;
            FrameLayout frameLayout = be2Var.a;
            if (frameLayout != null) {
                Drawable background = frameLayout.getBackground();
                m34 m34Var = background instanceof m34 ? (m34) background : null;
                if (m34Var != null) {
                    be2Var.b(m34Var);
                } else if (!be2Var.d) {
                    be2Var.d = true;
                    frameLayout.addOnLayoutChangeListener(new ae2(be2Var, 1));
                }
            }
        }
        if (!t73.d(ce2Var2.f, num)) {
            be2Var.c = num;
            FrameLayout frameLayout2 = be2Var.a;
            if (frameLayout2 != null) {
                Drawable background2 = frameLayout2.getBackground();
                m34 m34Var2 = background2 instanceof m34 ? (m34) background2 : null;
                if (m34Var2 != null) {
                    be2Var.a(m34Var2);
                } else if (!be2Var.e) {
                    be2Var.e = true;
                    frameLayout2.addOnLayoutChangeListener(new ae2(be2Var, 0));
                }
            }
        }
        if (ce2Var2.a != z) {
            xf7 xf7Var = je2Var.h;
            xf7Var.a = z;
            xf7Var.g();
        }
    }

    public void onDropViewInstance(le2 view) {
        view.getClass();
        je2 je2Var = view.H;
        c71 c71Var = je2Var.e;
        if (c71Var != null) {
            ((BottomSheetBehavior) c71Var.e).L((g40) c71Var.f);
        }
        xf7 xf7Var = je2Var.h;
        AnimatorSet animatorSet = (AnimatorSet) xf7Var.i;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        xf7Var.i = null;
        ((ie2) xf7Var.b).setOnShowListener(null);
        xf7Var.g = re2.x;
        t58 t58Var = (t58) xf7Var.j;
        wq6 wq6Var = (wq6) t58Var.z;
        ((uh1) wq6Var.z).setOnClickListener(new b81(2));
        ((ie2) t58Var.y).setOnCancelListener(null);
        de2 de2Var = (de2) je2Var.g.h;
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(de2Var, null);
        je2Var.c.dismiss();
        super.onDropViewInstance((View) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public void removeAllViews(le2 parent) {
        parent.getClass();
        parent.G.removeAllViews();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(le2 parent, View child) {
        parent.getClass();
        child.getClass();
        parent.G.removeView(child);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(le2 parent, int index) {
        parent.getClass();
        parent.G.removeViewAt(index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, le2] */
    public void setDetents(le2 view, ReadableArray value) {
        ?? arrayList;
        view.getClass();
        if (value != null) {
            int size = value.size();
            arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(Double.valueOf(value.getDouble(i)));
            }
        } else {
            arrayList = dr1.x;
        }
        view.setDetents$react_native_screens_release(arrayList);
    }

    public void setInitialDetentIndex(le2 view, int value) {
        view.getClass();
        view.setInitialDetentIndex$react_native_screens_release(value);
    }

    public void setIsOpen(le2 view, boolean value) {
        view.getClass();
        view.setOpen$react_native_screens_release(value);
    }

    public /* bridge */ void setLargestUndimmedDetentIndex(View view, int i) {
        setLargestUndimmedDetentIndex((le2) view, i);
    }

    public void setNativeContainerBackgroundColor(le2 view, Integer value) {
        view.getClass();
        view.setNativeContainerBackgroundColor$react_native_screens_release(value);
    }

    public void setPreferredCornerRadius(le2 view, float value) {
        view.getClass();
        view.setPreferredCornerRadius$react_native_screens_release(value);
    }

    public void setPrefersGrabberVisible(le2 view, boolean value) {
        view.getClass();
        view.setPrefersGrabberVisible$react_native_screens_release(value);
    }

    public /* bridge */ void setPrefersScrollingExpandsWhenScrolledToEdge(View view, boolean z) {
        setPrefersScrollingExpandsWhenScrolledToEdge((le2) view, z);
    }

    public /* bridge */ void setPreventNativeDismiss(View view, boolean z) {
        setPreventNativeDismiss((le2) view, z);
    }

    public Object updateState(le2 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        view.setStateWrapper$react_native_screens_release(stateWrapper);
        return super.updateState((View) view, props, stateWrapper);
    }

    public void setLargestUndimmedDetentIndex(le2 view, int value) {
        view.getClass();
    }

    public void setPrefersScrollingExpandsWhenScrolledToEdge(le2 view, boolean value) {
        view.getClass();
    }

    public void setPreventNativeDismiss(le2 view, boolean value) {
        view.getClass();
    }

    public /* bridge */ void setInitialDetentIndex(View view, int i) {
        setInitialDetentIndex((le2) view, i);
    }

    public /* bridge */ void setIsOpen(View view, boolean z) {
        setIsOpen((le2) view, z);
    }

    public /* bridge */ void setNativeContainerBackgroundColor(View view, Integer num) {
        setNativeContainerBackgroundColor((le2) view, num);
    }

    public /* bridge */ void setPreferredCornerRadius(View view, float f) {
        setPreferredCornerRadius((le2) view, f);
    }

    public /* bridge */ void setPrefersGrabberVisible(View view, boolean z) {
        setPrefersGrabberVisible((le2) view, z);
    }

    public /* bridge */ void setDetents(View view, ReadableArray readableArray) {
        setDetents((le2) view, readableArray);
    }
}
