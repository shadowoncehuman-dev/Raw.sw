package com.swmansion.rnscreens;

import android.util.Log;
import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.dr0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ScreenStackHeaderSubviewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0010J!\u0010\u0018\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020 H\u0014¢\u0006\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lsf6;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "context", "createViewInstance", "(Lz97;)Lsf6;", "view", "type", "", "setType", "(Lsf6;Ljava/lang/String;)V", "", "hidesSharedBackground", "setHidesSharedBackground", "(Lsf6;Z)V",
    "visibilityPriority", "setVisibilityPriority", "value", "setSynchronousShadowStateUpdatesEnabled", "Lot5;", "props", "Lzz6;", "stateWrapper", "", "updateState", "(Lsf6;Lot5;Lzz6;)Ljava/lang/Object;", "Lyw7;", "getDelegate", "()Lyw7;", "delegate", "Lyw7;", "Companion", "tf6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenStackHeaderSubviewManager extends ViewGroupManager<sf6> implements jx7 {
    public static final tf6 Companion = new tf6();
    public static final String REACT_CLASS = "RNSScreenStackHeaderSubview";
    private final yw7 delegate;

    public ScreenStackHeaderSubviewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 19);
    }

    public sf6 createViewInstance(z97 context) {
        context.getClass();
        sf6 sf6Var = new sf6(context);
        sf6Var.F = rf6.x;
        return sf6Var;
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

    public void setHidesSharedBackground(sf6 view, boolean hidesSharedBackground) {
        view.getClass();
        Log.w("[RNScreens]", "hidesSharedBackground prop is not available on Android");
    }

    public /* bridge */ void setSynchronousShadowStateUpdatesEnabled(View view, boolean z) {
        setSynchronousShadowStateUpdatesEnabled((sf6) view, z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void setType(sf6 view, String type) {
        rf6 rf6Var;
        view.getClass();
        if (type != null) {
            switch (type.hashCode()) {
                case -1364013995:
                    if (type.equals("center")) {
                        rf6Var = rf6.y;
                        view.setType(rf6Var);
                        return;
                    }
                    break;
                case 3015911:
                    if (type.equals("back")) {
                        rf6Var = rf6.A;
                        view.setType(rf6Var);
                        return;
                    }
                    break;
                case 3317767:
                    if (type.equals("left")) {
                        rf6Var = rf6.x;
                        view.setType(rf6Var);
                        return;
                    }
                    break;
                case 108511772:
                    if (type.equals("right")) {
                        rf6Var = rf6.z;
                        view.setType(rf6Var);
                        return;
                    }
                    break;
                case 1778179403:
                    if (type.equals("searchBar")) {
                        rf6Var = rf6.B;
                        view.setType(rf6Var);
                        return;
                    }
                    break;
            }
        }
        jf4.p(dr0.i("Unknown type ", type));
    }

    public void setVisibilityPriority(sf6 view, String visibilityPriority) {
        view.getClass();
        Log.w("[RNScreens]", "visibilityPriority prop is not available on Android");
    }

    public Object updateState(sf6 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        view.setStateWrapper(stateWrapper);
        return super.updateState((View) view, props, stateWrapper);
    }

    public void setSynchronousShadowStateUpdatesEnabled(sf6 view, boolean value) {
    }

    public /* bridge */ void setHidesSharedBackground(View view, boolean z) {
        setHidesSharedBackground((sf6) view, z);
    }

    public /* bridge */ void setVisibilityPriority(View view, String str) {
        setVisibilityPriority((sf6) view, str);
    }

    public /* bridge */ void setType(View view, String str) {
        setType((sf6) view, str);
    }
}
