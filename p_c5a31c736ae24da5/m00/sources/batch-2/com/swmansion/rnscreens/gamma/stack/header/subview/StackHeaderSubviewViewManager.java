package com.swmansion.rnscreens.gamma.stack.header.subview;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.dr0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = StackHeaderSubviewViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0017\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lxw6;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lxw6;", "Lyw7;", "getDelegate", "()Lyw7;", "view", "value", "", "setType", "(Lxw6;Ljava/lang/String;)V", "setCollapseMode", "Lot5;", "props", "Lzz6;", "stateWrapper", "", "updateState", "(Lxw6;Lot5;Lzz6;)Ljava/lang/Object;", "delegate", "Lyw7;", "Companion", "bx6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class StackHeaderSubviewViewManager extends ViewGroupManager<xw6> implements jx7 {
    public static final bx6 Companion = new bx6();
    public static final String REACT_CLASS = "RNSStackHeaderSubviewAndroid";
    private final yw7 delegate;

    public StackHeaderSubviewViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 24);
    }

    public xw6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new xw6(reactContext);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public void setCollapseMode(xw6 view, String value) {
        yw6 yw6Var;
        view.getClass();
        if (t73.d(value, "off")) {
            yw6Var = yw6.x;
        } else {
            if (!t73.d(value, "parallax")) {
                jf4.p(dr0.i("[RNScreens] Invalid StackHeaderSubview collapseMode: ", value));
                return;
            }
            yw6Var = yw6.y;
        }
        view.setCollapseMode$react_native_screens_release(yw6Var);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void setType(xw6 view, String value) {
        ax6 ax6Var;
        view.getClass();
        if (value != null) {
            switch (value.hashCode()) {
                case -1364013995:
                    if (value.equals("center")) {
                        ax6Var = ax6.z;
                        view.setType$react_native_screens_release(ax6Var);
                        return;
                    }
                    break;
                case -1332194002:
                    if (value.equals("background")) {
                        ax6Var = ax6.x;
                        view.setType$react_native_screens_release(ax6Var);
                        return;
                    }
                    break;
                case 50359046:
                    if (value.equals("leading")) {
                        ax6Var = ax6.y;
                        view.setType$react_native_screens_release(ax6Var);
                        return;
                    }
                    break;
                case 1276059676:
                    if (value.equals("trailing")) {
                        ax6Var = ax6.A;
                        view.setType$react_native_screens_release(ax6Var);
                        return;
                    }
                    break;
            }
        }
        jf4.p(dr0.i("[RNScreens] Invalid StackHeaderSubview type: ", value));
    }

    public Object updateState(xw6 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        view.setStateWrapper$react_native_screens_release(stateWrapper);
        return super.updateState((View) view, props, stateWrapper);
    }

    public /* bridge */ void setCollapseMode(View view, String str) {
        setCollapseMode((xw6) view, str);
    }

    public /* bridge */ void setType(View view, String str) {
        setType((xw6) view, str);
    }
}
