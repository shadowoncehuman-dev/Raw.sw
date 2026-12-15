package com.swmansion.rnscreens.gamma.stack.header.config;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.dk;
import defpackage.dr0;
import defpackage.dr1;
import defpackage.eo7;
import defpackage.ex6;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = StackHeaderConfigViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0011\u0018\u0000 O2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b%\u0010&J-\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\f\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010'2\b" +
    "\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b.\u0010\"J\u0017\u0010/\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u0010\"J!\u00101\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b1\u00102J!\u00103\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b3\u00102J\u001f\u00104\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u00105J\u001f\u00107\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b7\u00105J!\u00108\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b:\u00109J!\u0010;\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b;\u00109J!\u0010<\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b<\u00102J!\u0010>\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b@\u00105J\u001f\u0010A\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bA\u00105J\u001f\u0010B\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bB\u00105J\u001f\u0010C\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bC\u00105J\u001f\u0010D" +
    "\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bD\u00105J\u001f\u0010E\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\bE\u00105J\u001f\u0010G\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00100\u001a\u00020FH\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010K\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderConfigViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lqw6;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lqw6;", "view", "", "addEventEmitters", "(Lz97;Lqw6;)V", "Lyw7;", "getDelegate", "()Lyw7;", "", "needsCustomLayoutForChildren", "()Z", "parent", "Landroid/view/View;", "child", "", "index", "addView", "(Lqw6;Landroid/view/View;I)V", "removeView", "(Lqw6;Landroid/view/View;)V", "removeViewAt", "(Lqw6;I)V", "removeAllViews", "(Lqw6;)V", "getChildCount", "(Lqw6;)I", "getChildAt", "(Lqw6;I)Landroid/view/View;", "Lot5;", "props", "Lzz6;", "stateWrapper", "", "updateState", "(Lqw6;Lot5;Lzz6;)Ljava/lang/Object;", "onAfterUpdateTransaction", "onDropViewInstance", "value", "setType", "(Lqw6;Ljava/lang/String;)V", "setTitle", "setHidden", "(Lqw6;Z)V", "setTransparent", "setBackButtonHidden", "setBackButtonTintColorNormal", "(Lqw6;Ljava/lang/Integer;)V", "setBackButtonTintColorPressed", "setBackButtonTintColorFocused", "setBackButtonDrawableIconResourceName", "Lcom/facebook/react/bridge/ReadableMap;", "setBackButtonImageIconResource", "(Lqw6;Lcom/facebook/react/bridge/ReadableMap;)V", "setScrollFlagScroll", "setScrollFlagEnterAlways", "setScrollFlagEnterAlwaysCollapsed", "setScrollFlagExitUntilCollapsed", "setScrollFlagSnap", "setToolbarMenuGroupDividerEnabled", "Lcom/facebook/react/bridge/Dynamic;",
    "setToolbarMenu", "(Lqw6;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableArray;", "updates", "updateToolbarMenuElements", "(Lqw6;Lcom/facebook/react/bridge/ReadableArray;)V", "delegate", "Lyw7;", "Companion", "sw6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class StackHeaderConfigViewManager extends ViewGroupManager<qw6> implements jx7 {
    public static final sw6 Companion = new sw6();
    public static final String REACT_CLASS = "RNSStackHeaderConfigAndroid";
    private static final String TAG = "StackHeaderConfigViewManager";
    private final yw7 delegate;

    public StackHeaderConfigViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 23);
    }

    public void addEventEmitters(z97 reactContext, qw6 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (View) view);
        if (view.getId() == -1) {
            a66.m("[RNScreens] StackHeaderConfig must have its tag set when registering event emitters");
            return;
        }
        z97 z97Var = view.x;
        int id = view.getId();
        z97Var.getClass();
        view.setEventEmitter$react_native_screens_release(new rw6(z97Var, id));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(qw6 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (child instanceof xw6) {
            parent.i((xw6) child);
        } else {
            a66.c(child, " instead.", "[RNScreens] StackHeaderConfig can only have children of type StackHeaderSubview. Received ");
        }
    }

    public qw6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new qw6(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(qw6 parent, int index) {
        parent.getClass();
        return parent.l(index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(qw6 parent) {
        parent.getClass();
        return parent.getConfigSubviewsCount$react_native_screens_release();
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

    public void onAfterUpdateTransaction(qw6 view) {
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        hd5 hd5Var = view.S;
        z97 z97Var = view.x;
        hd5Var.a(z97Var, view.Q, view.R, new ow6(0, view));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : view.T.entrySet()) {
            String str = (String) entry.getKey();
            px6 px6Var = (px6) entry.getValue();
            hd5 hd5Var2 = (hd5) view.U.get(str);
            if (hd5Var2 == null) {
                hd5Var2 = new hd5();
            }
            linkedHashMap.put(str, hd5Var2);
            hd5Var2.a(z97Var, px6Var.a, px6Var.b, new sw0(view, 12, str));
        }
        view.U = linkedHashMap;
        Map map = view.V;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            if (view.T.containsKey((String) entry2.getKey())) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        view.V = linkedHashMap2;
    }

    public void onDropViewInstance(qw6 view) {
        view.getClass();
        z97 z97Var = view.x;
        z97Var.getClass();
        UIManager uIManagerT = t73.t(z97Var);
        if (uIManagerT == null) {
            a66.m("[RNScreens] UIManager must not be null");
            return;
        }
        uIManagerT.removeUIManagerEventListener(view);
        ip6 ip6Var = view.f0;
        ((dk) ip6Var.e).clear();
        ip6Var.b = true;
        ip6Var.a = false;
        view.setInvalidationFlags-gLpVZxs(0);
        view.y = null;
        super.onDropViewInstance((View) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public void removeAllViews(qw6 parent) {
        parent.getClass();
        xw6 backgroundSubview = parent.getBackgroundSubview();
        if (backgroundSubview != null) {
            parent.n(backgroundSubview);
        }
        xw6 leadingSubview = parent.getLeadingSubview();
        if (leadingSubview != null) {
            parent.n(leadingSubview);
        }
        xw6 centerSubview = parent.getCenterSubview();
        if (centerSubview != null) {
            parent.n(centerSubview);
        }
        xw6 trailingSubview = parent.getTrailingSubview();
        if (trailingSubview != null) {
            parent.n(trailingSubview);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(qw6 parent, View view) {
        parent.getClass();
        view.getClass();
        if (view instanceof xw6) {
            parent.n((xw6) view);
        } else {
            a66.c(view, " instead.", "[RNScreens] StackHeaderConfig can only have children of type StackHeaderSubview. Attempted to remove ");
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(qw6 parent, int index) {
        parent.getClass();
        xw6 xw6VarL = parent.l(index);
        if (xw6VarL != null) {
            parent.n(xw6VarL);
        }
    }

    public void setBackButtonDrawableIconResourceName(qw6 view, String value) {
        view.getClass();
        view.setBackButtonDrawableIconResourceName$react_native_screens_release(value);
    }

    public void setBackButtonHidden(qw6 view, boolean value) {
        view.getClass();
        view.setBackButtonHidden$react_native_screens_release(value);
    }

    public void setBackButtonImageIconResource(qw6 view, ReadableMap value) {
        view.getClass();
        view.setBackButtonImageIconUri$react_native_screens_release(value != null ? value.getString("uri") : null);
    }

    public void setBackButtonTintColorFocused(qw6 view, Integer value) {
        view.getClass();
        view.setBackButtonTintColorFocused$react_native_screens_release(value);
    }

    public void setBackButtonTintColorNormal(qw6 view, Integer value) {
        view.getClass();
        view.setBackButtonTintColorNormal$react_native_screens_release(value);
    }

    public void setBackButtonTintColorPressed(qw6 view, Integer value) {
        view.getClass();
        view.setBackButtonTintColorPressed$react_native_screens_release(value);
    }

    public void setHidden(qw6 view, boolean value) {
        view.getClass();
        view.setHidden$react_native_screens_release(value);
    }

    public void setScrollFlagEnterAlways(qw6 view, boolean value) {
        view.getClass();
        view.setScrollFlagEnterAlways$react_native_screens_release(value);
    }

    public void setScrollFlagEnterAlwaysCollapsed(qw6 view, boolean value) {
        view.getClass();
        view.setScrollFlagEnterAlwaysCollapsed$react_native_screens_release(value);
    }

    public void setScrollFlagExitUntilCollapsed(qw6 view, boolean value) {
        view.getClass();
        view.setScrollFlagExitUntilCollapsed$react_native_screens_release(value);
    }

    public void setScrollFlagScroll(qw6 view, boolean value) {
        view.getClass();
        view.setScrollFlagScroll$react_native_screens_release(value);
    }

    public void setScrollFlagSnap(qw6 view, boolean value) {
        view.getClass();
        view.setScrollFlagSnap$react_native_screens_release(value);
    }

    public void setTitle(qw6 view, String value) {
        view.getClass();
        if (value == null) {
            value = "";
        }
        view.setTitle$react_native_screens_release(value);
    }

    public void setToolbarMenu(qw6 view, Dynamic value) {
        Pair pair;
        view.getClass();
        value.getClass();
        Context context = view.getContext();
        context.getClass();
        if (value.isNull()) {
            dr1 dr1Var = dr1.x;
            pair = new Pair(new fx6(dr1Var, dr1Var), er1.x);
        } else {
            ReadableMap readableMapAsMap = (value.isNull() || value.getType() != ReadableType.Map) ? null : value.asMap();
            if (readableMapAsMap == null) {
                jf4.p("[RNScreens] toolbarMenu must be an object.");
                return;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                pair = new Pair(new fx6(eo7.w(readableMapAsMap), eo7.u(context, readableMapAsMap, linkedHashMap)), linkedHashMap);
            }
        }
        fx6 fx6Var = (fx6) pair.x;
        Map map = (Map) pair.y;
        view.setToolbarMenu$react_native_screens_release(fx6Var);
        view.setToolbarMenuItemIconSourceMap$react_native_screens_release(map);
    }

    public void setToolbarMenuGroupDividerEnabled(qw6 view, boolean value) {
        view.getClass();
        view.setToolbarMenuGroupDividerEnabled$react_native_screens_release(value);
    }

    public void setTransparent(qw6 view, boolean value) {
        view.getClass();
        view.setTransparent$react_native_screens_release(value);
    }

    public void setType(qw6 view, String value) {
        tx6 tx6Var;
        view.getClass();
        if (value != null) {
            int iHashCode = value.hashCode();
            if (iHashCode != -1078030475) {
                if (iHashCode != 102742843) {
                    if (iHashCode == 109548807 && value.equals("small")) {
                        tx6Var = tx6.x;
                        view.setType$react_native_screens_release(tx6Var);
                        return;
                    }
                } else if (value.equals("large")) {
                    tx6Var = tx6.z;
                    view.setType$react_native_screens_release(tx6Var);
                    return;
                }
            } else if (value.equals("medium")) {
                tx6Var = tx6.y;
                view.setType$react_native_screens_release(tx6Var);
                return;
            }
        }
        jf4.p(dr0.j("[RNScreens] Invalid StackHeaderConfig type: ", value, "."));
    }

    public Object updateState(qw6 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        view.setStateWrapper$react_native_screens_release(stateWrapper);
        return super.updateState((View) view, props, stateWrapper);
    }

    public void updateToolbarMenuElements(qw6 view, ReadableArray updates) {
        String string;
        view.getClass();
        updates.getClass();
        ArrayList arrayList = new ArrayList(updates.size());
        int i = 0;
        for (int size = updates.size(); i < size; size = size) {
            ReadableMap map = updates.getMap(i);
            if (map == null) {
                Log.w(TAG, "[RNScreens] Skipping toolbar menu update at index " + i + ": not an object.");
            } else {
                String string2 = map.getString("id");
                if (string2 == null) {
                    Log.w(TAG, "[RNScreens] Skipping toolbar menu update at index " + i + ": missing 'id'.");
                } else {
                    Context context = view.getContext();
                    context.getClass();
                    ex6 ex6VarE = eo7.E(map, "title");
                    ex6 ex6VarE2 = eo7.E(map, "titleCondensed");
                    ex6 ex6VarE3 = eo7.E(map, "tooltipText");
                    ex6 ex6VarE4 = eo7.E(map, "accessibilityLabel");
                    Boolean boolC = eo7.C(map, "hidden");
                    Boolean boolC2 = eo7.C(map, "disabled");
                    qx6 qx6VarU = xq7.c;
                    if (!map.hasKey("showAsAction")) {
                        qx6VarU = null;
                    } else if (!map.isNull("showAsAction") && (string = map.getString("showAsAction")) != null) {
                        qx6VarU = eo7.U(string);
                    }
                    arrayList.add(new kx6(string2, new jx6(ex6VarE, ex6VarE2, ex6VarE3, ex6VarE4, boolC, boolC2, qx6VarU, null, eo7.D(map, context, "iconTintColorNormal"), eo7.D(map, context, "iconTintColorPressed"), eo7.D(map, context, "iconTintColorFocused"), eo7.D(map, context, "iconTintColorDisabled"), eo7.C(map, "checked"), eo7.E(map, "menuTitle")), (map.hasKey("drawableIconResourceName") || map.hasKey("imageIconResource")) ? new px6(map.getString("drawableIconResourceName"), eo7.B(map)) : null));
                }
                i++;
            }
            i++;
        }
        ip6 ip6Var = view.f0;
        ip6Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ((dk) ip6Var.e).addLast(arrayList);
        if (ip6Var.a) {
            return;
        }
        ip6Var.e();
    }

    public /* bridge */ void setBackButtonDrawableIconResourceName(View view, String str) {
        setBackButtonDrawableIconResourceName((qw6) view, str);
    }

    public /* bridge */ void setBackButtonHidden(View view, boolean z) {
        setBackButtonHidden((qw6) view, z);
    }

    public /* bridge */ void setBackButtonTintColorFocused(View view, Integer num) {
        setBackButtonTintColorFocused((qw6) view, num);
    }

    public /* bridge */ void setBackButtonTintColorNormal(View view, Integer num) {
        setBackButtonTintColorNormal((qw6) view, num);
    }

    public /* bridge */ void setBackButtonTintColorPressed(View view, Integer num) {
        setBackButtonTintColorPressed((qw6) view, num);
    }

    public /* bridge */ void setHidden(View view, boolean z) {
        setHidden((qw6) view, z);
    }

    public /* bridge */ void setScrollFlagEnterAlways(View view, boolean z) {
        setScrollFlagEnterAlways((qw6) view, z);
    }

    public /* bridge */ void setScrollFlagEnterAlwaysCollapsed(View view, boolean z) {
        setScrollFlagEnterAlwaysCollapsed((qw6) view, z);
    }

    public /* bridge */ void setScrollFlagExitUntilCollapsed(View view, boolean z) {
        setScrollFlagExitUntilCollapsed((qw6) view, z);
    }

    public /* bridge */ void setScrollFlagScroll(View view, boolean z) {
        setScrollFlagScroll((qw6) view, z);
    }

    public /* bridge */ void setScrollFlagSnap(View view, boolean z) {
        setScrollFlagSnap((qw6) view, z);
    }

    public /* bridge */ void setToolbarMenuGroupDividerEnabled(View view, boolean z) {
        setToolbarMenuGroupDividerEnabled((qw6) view, z);
    }

    public /* bridge */ void setTransparent(View view, boolean z) {
        setTransparent((qw6) view, z);
    }

    public /* bridge */ void setTitle(View view, String str) {
        setTitle((qw6) view, str);
    }

    public /* bridge */ void setBackButtonImageIconResource(View view, ReadableMap readableMap) {
        setBackButtonImageIconResource((qw6) view, readableMap);
    }

    public /* bridge */ void setType(View view, String str) {
        setType((qw6) view, str);
    }

    public /* bridge */ void setToolbarMenu(View view, Dynamic dynamic) {
        setToolbarMenu((qw6) view, dynamic);
    }

    public /* bridge */ void updateToolbarMenuElements(View view, ReadableArray readableArray) {
        updateToolbarMenuElements((qw6) view, readableArray);
    }
}
