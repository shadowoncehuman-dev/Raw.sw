package com.swmansion.rnscreens.safearea;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.ep1;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = SafeAreaViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/swmansion/rnscreens/safearea/SafeAreaViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lrb6;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lrb6;", "Lyw7;", "getDelegate", "()Lyw7;", "view", "Lcom/facebook/react/bridge/ReadableMap;", "value", "", "setEdges", "(Lrb6;Lcom/facebook/react/bridge/ReadableMap;)V", "setInsetType", "(Lrb6;Ljava/lang/String;)V", "Lot5;", "props", "Lzz6;", "stateWrapper", "", "updateState", "(Lrb6;Lot5;Lzz6;)Ljava/lang/Object;", "delegate", "Lyw7;", "Companion", "xb6", "react-native-screens_release"}, k = 1, mv = {2,
    2, 0}, xi = 48)
public final class SafeAreaViewManager extends ViewGroupManager<rb6> implements jx7 {
    public static final xb6 Companion = new xb6();
    public static final String REACT_CLASS = "RNSSafeAreaView";
    private final yw7 delegate;

    public SafeAreaViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 13);
    }

    public rb6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        rb6 rb6Var = new rb6(reactContext);
        rb6Var.x = new WeakReference(null);
        ep1 ep1Var = ep1.e;
        rb6Var.y = ep1Var;
        rb6Var.z = ep1Var;
        rb6Var.D = m53.x;
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(rb6Var, rb6Var);
        return rb6Var;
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

    public void setEdges(rb6 view, ReadableMap value) {
        view.getClass();
        ub6 ub6Var = value != null ? new ub6(value.getBoolean("left"), value.getBoolean("top"), value.getBoolean("right"), value.getBoolean("bottom")) : null;
        if (ub6Var != null) {
            view.setEdges(ub6Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r3.equals("all") != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setInsetType(rb6 r2, java.lang.String r3) {
        /*
            r1 = this;
            r2.getClass()
            if (r3 == 0) goto L41
            int r1 = r3.hashCode()
            r0 = -887328209(0xffffffffcb1c722f, float:-1.0252847E7)
            if (r1 == r0) goto L2c
            r0 = 96673(0x179a1, float:1.35468E-40)
            if (r1 == r0) goto L23
            r0 = 502623545(0x1df56d39, float:6.4963894E-21)
            if (r1 != r0) goto L37
            java.lang.String r1 = "interface"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L37
            m53 r1 = m53.z
            goto L43
        L23:
            java.lang.String r1 = "all"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L37
            goto L41
        L2c:
            java.lang.String r1 = "system"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L37
            m53 r1 = m53.y
            goto L43
        L37:
            java.lang.String r1 = "Unknown inset type "
            java.lang.String r1 = r1.concat(r3)
            jf4.p(r1)
            return
        L41:
            m53 r1 = m53.x
        L43:
            r2.setInsetType(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.safearea.SafeAreaViewManager.setInsetType(rb6, java.lang.String):void");
    }

    public Object updateState(rb6 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        view.setStateWrapper(stateWrapper);
        return super.updateState((View) view, props, stateWrapper);
    }

    public /* bridge */ void setEdges(View view, ReadableMap readableMap) {
        setEdges((rb6) view, readableMap);
    }

    public /* bridge */ void setInsetType(View view, String str) {
        setInsetType((rb6) view, str);
    }
}
