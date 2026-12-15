package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.view.ReactViewManager;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = SafeAreaViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0012\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "context", "Lqb6;", "createViewInstance", "(Lz97;)Lqb6;", "Lzb6;", "createShadowNodeInstance", "()Lzb6;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "view", "mode", "", "setMode", "(Lqb6;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "propList", "setEdges", "(Lqb6;Lcom/facebook/react/bridge/ReadableMap;)V", "Luu5;", "Lot5;", "props", "Lzz6;", "stateWrapper", "", "updateState", "(Luu5;Lot5;Lzz6;)Ljava/lang/Object;", "Companion", "wb6", "react-native-safe-area-context_release"},
    k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaViewManager extends ReactViewManager {
    public static final wb6 Companion = new wb6();
    public static final String REACT_CLASS = "RNCSafeAreaView";

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public zb6 createShadowNodeInstance() {
        return new zb6();
    }

    @Override // com.facebook.react.views.view.ReactViewManager
    public qb6 createViewInstance(z97 context) {
        context.getClass();
        qb6 qb6Var = new qb6(context);
        qb6Var.x = yb6.x;
        return qb6Var;
    }

    @Override // com.facebook.react.views.view.ReactViewManager
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public Class<zb6> getShadowNodeClass() {
        return zb6.class;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036 */
    /* JADX WARN: Code duplicated, block: B:18:0x004e */
    /* JADX WARN: Code duplicated, block: B:8:0x001e */
    @ls5(name = "edges")
    public final void setEdges(qb6 view, ReadableMap propList) {
        sb6 sb6VarValueOf;
        sb6 sb6VarValueOf2;
        sb6 sb6VarValueOf3;
        view.getClass();
        if (propList != null) {
            String string = propList.getString("top");
            sb6 sb6Var = sb6.x;
            if (string != null) {
                String upperCase = string.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb6VarValueOf = sb6.valueOf(upperCase);
                if (sb6VarValueOf == null) {
                    sb6VarValueOf = sb6Var;
                }
            } else {
                sb6VarValueOf = sb6Var;
            }
            String string2 = propList.getString("right");
            if (string2 != null) {
                String upperCase2 = string2.toUpperCase(Locale.ROOT);
                upperCase2.getClass();
                sb6VarValueOf2 = sb6.valueOf(upperCase2);
                if (sb6VarValueOf2 == null) {
                    sb6VarValueOf2 = sb6Var;
                }
            } else {
                sb6VarValueOf2 = sb6Var;
            }
            String string3 = propList.getString("bottom");
            if (string3 != null) {
                String upperCase3 = string3.toUpperCase(Locale.ROOT);
                upperCase3.getClass();
                sb6VarValueOf3 = sb6.valueOf(upperCase3);
                if (sb6VarValueOf3 == null) {
                    sb6VarValueOf3 = sb6Var;
                }
            } else {
                sb6VarValueOf3 = sb6Var;
            }
            String string4 = propList.getString("left");
            if (string4 != null) {
                String upperCase4 = string4.toUpperCase(Locale.ROOT);
                upperCase4.getClass();
                sb6 sb6VarValueOf4 = sb6.valueOf(upperCase4);
                if (sb6VarValueOf4 != null) {
                    sb6Var = sb6VarValueOf4;
                }
            }
            view.setEdges(new tb6(sb6VarValueOf, sb6VarValueOf2, sb6VarValueOf3, sb6Var));
        }
    }

    @ls5(name = "mode")
    public final void setMode(qb6 view, String mode) {
        view.getClass();
        if (t73.d(mode, "padding")) {
            view.setMode(yb6.x);
        } else if (t73.d(mode, "margin")) {
            view.setMode(yb6.y);
        }
    }

    public Object updateState(uu5 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        ((qb6) view).setStateWrapper(stateWrapper);
        return null;
    }
}
