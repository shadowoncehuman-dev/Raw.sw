package com.facebook.react.views.unimplementedview;

import android.view.View;
import android.widget.LinearLayout;
import com.facebook.react.uimanager.ViewGroupManager;
import com.razorpay.rn.RazorpayModuleImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactUnimplementedViewManager.REACT_CLASS)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/facebook/react/views/unimplementedview/ReactUnimplementedViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lpu5;", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lpu5;", "", "getName", "()Ljava/lang/String;", "view", "value", "", "setName", "(Lpu5;Ljava/lang/String;)V", "delegate", "Lyw7;", "Companion", "qu5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactUnimplementedViewManager extends ViewGroupManager<pu5> implements jx7 {
    public static final qu5 Companion = new qu5();
    public static final String REACT_CLASS = "UnimplementedNativeView";
    private final yw7 delegate;

    public ReactUnimplementedViewManager() {
        super(null, 1, null);
        this.delegate = new bk5(this, 29);
    }

    public pu5 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        pu5 pu5Var = new pu5(reactContext);
        bh bhVar = new bh(reactContext, null);
        bhVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        bhVar.setGravity(17);
        bhVar.setTextColor(-1);
        bhVar.setText("");
        pu5Var.setGravity(1);
        pu5Var.setOrientation(1);
        pu5Var.addView(bhVar);
        return pu5Var;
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

    @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
    public void setName(pu5 view, String value) {
        view.getClass();
        if (value == null) {
            value = "<null component name>";
        }
        view.setName$ReactAndroid(value);
    }

    public /* bridge */ void setName(View view, String str) {
        setName((pu5) view, str);
    }
}
