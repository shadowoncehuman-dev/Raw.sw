package com.facebook.react.views.safeareaview;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactSafeAreaViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/facebook/react/views/safeareaview/ReactSafeAreaViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lss5;", "", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "Lz97;", "context", "createViewInstance", "(Lz97;)Lss5;", "", "getName", "()Ljava/lang/String;", "Loo3;", "createShadowNodeInstance", "()Loo3;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "view", "Lot5;", "props", "Lzz6;", "stateWrapper", "updateState", "(Lss5;Lot5;Lzz6;)Ljava/lang/Object;", "delegate", "Lyw7;", "Companion", "ts5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactSafeAreaViewManager extends ViewGroupManager<ss5> implements jx7 {
    public static final ts5 Companion = new ts5();
    public static final String REACT_CLASS = "RCTSafeAreaView";
    private final yw7 delegate;

    public ReactSafeAreaViewManager() {
        super(null, 1, null);
        this.delegate = new bk5(this, 28);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public oo3 createShadowNodeInstance() {
        return new oo3();
    }

    public ss5 createViewInstance(z97 context) {
        context.getClass();
        return new ss5(context);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public Class<? extends oo3> getShadowNodeClass() {
        return oo3.class;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public Object updateState(ss5 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        view.setStateWrapper$ReactAndroid(stateWrapper);
        return null;
    }
}
