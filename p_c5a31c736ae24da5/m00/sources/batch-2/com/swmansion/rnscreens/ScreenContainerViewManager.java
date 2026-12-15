package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ScreenContainerViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001&B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/swmansion/rnscreens/ScreenContainerViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lpe6;", "", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lpe6;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Lpe6;Landroid/view/View;I)V",
    "removeViewAt", "(Lpe6;I)V", "removeAllViews", "(Lpe6;)V", "getChildCount", "(Lpe6;)I", "getChildAt", "(Lpe6;I)Landroid/view/View;", "", "needsCustomLayoutForChildren", "()Z", "delegate", "Lyw7;", "Companion", "qe6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenContainerViewManager extends ViewGroupManager<pe6> implements jx7 {
    public static final qe6 Companion = new qe6();
    public static final String REACT_CLASS = "RNSScreenContainer";
    private final yw7 delegate;

    public ScreenContainerViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 14);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(pe6 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof fe6)) {
            p70.s("Attempt attach child that is not of type RNScreens");
            return;
        }
        fe6 fe6Var = (fe6) child;
        af6 af6VarA = parent.a(fe6Var);
        fe6Var.setFragmentWrapper(af6VarA);
        parent.x.add(index, af6VarA);
        fe6Var.setContainer(parent);
        parent.e();
    }

    public pe6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new pe6(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(pe6 parent, int index) {
        parent.getClass();
        return ((ScreenFragment) ((af6) parent.x.get(index))).e0();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(pe6 parent) {
        parent.getClass();
        return parent.getScreenCount();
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

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public void removeAllViews(pe6 parent) {
        parent.getClass();
        parent.h();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(pe6 parent, int index) {
        parent.getClass();
        parent.i(index);
    }
}
