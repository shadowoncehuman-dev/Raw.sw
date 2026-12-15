package com.swmansion.rnscreens.gamma.tabs.screen;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.eo7;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = TabsScreenViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b$\u0010\u001bJ!\u0010%\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b%\u0010\u001bJ!\u0010&\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b&\u0010\u001bJ!\u0010'\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010\u001bJ!\u0010(\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b(\u0010\u001bJ!\u0010)\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b)\u0010\u001bJ!\u0010*\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010 J!\u0010+\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b+\u0010 J!\u0010,\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b,\u0010 J\u001f\u00101\u001a\u0002002\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u001eH\u0002¢\u0006\u0004\b1\u00102J#\u00105\u001a\u0004\u0018\u0001042\u0006\u0010.\u001a\u00020-2\b\u00103\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b5\u00106R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R$\u0010.\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006@"},
    d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lv67;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lv67;", "Lyw7;", "getDelegate", "()Lyw7;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "view", "", "addEventEmitters", "(Lz97;Lv67;)V", "onAfterUpdateTransaction", "(Lv67;)V", "value", "setScreenKey", "(Lv67;Ljava/lang/String;)V", "setBadgeValue", "setTitle", "Lcom/facebook/react/bridge/ReadableMap;", "setSpecialEffects", "(Lv67;Lcom/facebook/react/bridge/ReadableMap;)V", "", "setPreventNativeSelection", "(Lv67;Z)V", "setTabBarItemTestID", "setTabBarItemAccessibilityLabel", "setDrawableIconResourceName", "setSelectedDrawableIconResourceName", "setIconTinting", "setSelectedIconTinting", "setImageIconResource", "setSelectedImageIconResource", "setStandardAppearance", "Landroid/content/Context;", "context", "appearance", "Lg67;", "parseAndroidTabsAppearance", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)Lg67;", "itemStateAppearance", "Lz83;", "parseItemStateAppearance", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)Lz83;", "delegate", "Lyw7;", "Lz97;", "getContext", "()Lz97;", "setContext", "(Lz97;)V", "Companion", "b77", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsScreenViewManager extends ViewGroupManager<v67> implements jx7 {
    public static final b77 Companion = new b77();
    public static final String REACT_CLASS = "RNSTabsScreenAndroid";
    private z97 context;
    private final yw7 delegate;

    public TabsScreenViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 28);
    }

    private final g67 parseAndroidTabsAppearance(Context context, ReadableMap appearance) {
        return new g67(eo7.G(appearance, context, "tabBarBackgroundColor"), eo7.G(appearance, context, "tabBarItemRippleColor"), eo7.I(appearance, "tabBarItemLabelVisibilityMode"), appearance.hasKey("normal") ? parseItemStateAppearance(context, appearance.getMap("normal")) : null, appearance.hasKey("selected") ? parseItemStateAppearance(context, appearance.getMap("selected")) : null, appearance.hasKey("focused") ? parseItemStateAppearance(context, appearance.getMap("focused")) : null, appearance.hasKey("disabled") ? parseItemStateAppearance(context, appearance.getMap("disabled")) : null, eo7.H(appearance, "tabBarItemIconSize"), eo7.G(appearance, context, "tabBarItemActiveIndicatorColor"), eo7.F(appearance, "tabBarItemActiveIndicatorEnabled"), eo7.H(appearance, "tabBarItemActiveIndicatorWidth"), eo7.H(appearance, "tabBarItemActiveIndicatorHeight"), eo7.I(appearance, "tabBarItemTitleFontFamily"), eo7.H(appearance, "tabBarItemTitleSmallLabelFontSize"), eo7.H(appearance, "tabBarItemTitleLargeLabelFontSize"), eo7.I(appearance, "tabBarItemTitleFontWeight"), eo7.I(appearance, "tabBarItemTitleFontStyle"), eo7.G(appearance, context, "tabBarItemBadgeBackgroundColor"), eo7.G(appearance, context, "tabBarItemBadgeTextColor"));
    }

    private final z83 parseItemStateAppearance(Context context, ReadableMap itemStateAppearance) {
        if (itemStateAppearance == null) {
            return null;
        }
        return new z83(eo7.G(itemStateAppearance, context, "tabBarItemIconColor"), eo7.G(itemStateAppearance, context, "tabBarItemTitleFontColor"));
    }

    public void addEventEmitters(z97 reactContext, v67 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (View) view);
        if (view.getId() == -1) {
            a66.m("[RNScreens] TabsScreen must have its tag set when registering event emitters");
            return;
        }
        z97 z97Var = view.x;
        int id = view.getId();
        z97Var.getClass();
        view.setEventEmitter$react_native_screens_release(new x67(z97Var, id));
    }

    public v67 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new v67(reactContext);
    }

    public final z97 getContext() {
        return this.context;
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return x14.V(new Pair[]{new Pair("topWillAppear", x14.T(new Pair[]{new Pair("registrationName", "onWillAppear")})), new Pair("topDidAppear", x14.T(new Pair[]{new Pair("registrationName", "onDidAppear")})), new Pair("topWillDisappear", x14.T(new Pair[]{new Pair("registrationName", "onWillDisappear")})), new Pair("topDidDisappear", x14.T(new Pair[]{new Pair("registrationName", "onDidDisappear")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onAfterUpdateTransaction(v67 view) {
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        view.H.c();
        view.I.c();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public void setBadgeValue(v67 view, String value) {
        view.getClass();
        view.setBadgeValue(value);
    }

    public final void setContext(z97 z97Var) {
        this.context = z97Var;
    }

    public void setDrawableIconResourceName(v67 view, String value) {
        view.getClass();
        view.getIcon$react_native_screens_release().c.c(z67.k[0], value);
    }

    public void setIconTinting(v67 view, String value) {
        a77 a77Var;
        view.getClass();
        z67 icon$react_native_screens_release = view.getIcon$react_native_screens_release();
        a77.x.getClass();
        if (t73.d(value, "tinted")) {
            a77Var = a77.z;
        } else {
            a77Var = t73.d(value, "original") ? a77.A : a77.y;
        }
        icon$react_native_screens_release.d.c(z67.k[1], a77Var);
    }

    public void setImageIconResource(v67 view, ReadableMap value) {
        view.getClass();
        view.getIcon$react_native_screens_release().e.c(z67.k[2], value != null ? value.getString("uri") : null);
    }

    public void setPreventNativeSelection(v67 view, boolean value) {
        view.getClass();
        view.setPreventNativeSelection(value);
    }

    public void setScreenKey(v67 view, String value) {
        view.getClass();
        view.setScreenKey(value);
    }

    public void setSelectedDrawableIconResourceName(v67 view, String value) {
        view.getClass();
        view.getSelectedIcon$react_native_screens_release().c.c(z67.k[0], value);
    }

    public void setSelectedIconTinting(v67 view, String value) {
        a77 a77Var;
        view.getClass();
        z67 selectedIcon$react_native_screens_release = view.getSelectedIcon$react_native_screens_release();
        a77.x.getClass();
        if (t73.d(value, "tinted")) {
            a77Var = a77.z;
        } else {
            a77Var = t73.d(value, "original") ? a77.A : a77.y;
        }
        selectedIcon$react_native_screens_release.d.c(z67.k[1], a77Var);
    }

    public void setSelectedImageIconResource(v67 view, ReadableMap value) {
        view.getClass();
        view.getSelectedIcon$react_native_screens_release().e.c(z67.k[2], value != null ? value.getString("uri") : null);
    }

    public void setSpecialEffects(v67 view, ReadableMap value) {
        boolean z;
        ReadableMap map;
        view.getClass();
        boolean z2 = true;
        if (!(value != null ? value.hasKey("repeatedTabSelection") : false) || (map = value.getMap("repeatedTabSelection")) == null) {
            z = true;
        } else {
            z = map.hasKey("scrollToTop") ? map.getBoolean("scrollToTop") : true;
            if (map.hasKey("popToRoot")) {
                z2 = map.getBoolean("popToRoot");
            }
        }
        view.setShouldUseRepeatedTabSelectionPopToRootSpecialEffect(z2);
        view.setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect(z);
    }

    public void setStandardAppearance(v67 view, ReadableMap value) {
        view.getClass();
        if (value == null) {
            view.setAppearance$react_native_screens_release(null);
            return;
        }
        Context context = view.getContext();
        context.getClass();
        view.setAppearance$react_native_screens_release(parseAndroidTabsAppearance(context, value));
    }

    public void setTabBarItemAccessibilityLabel(v67 view, String value) {
        view.getClass();
        view.setTabBarItemAccessibilityLabel(value);
    }

    public void setTabBarItemTestID(v67 view, String value) {
        view.getClass();
        view.setTabBarItemTestID(value);
    }

    public void setTitle(v67 view, String value) {
        view.getClass();
        view.setTabTitle(value);
    }

    public /* bridge */ void setBadgeValue(View view, String str) {
        setBadgeValue((v67) view, str);
    }

    public /* bridge */ void setPreventNativeSelection(View view, boolean z) {
        setPreventNativeSelection((v67) view, z);
    }

    public /* bridge */ void setScreenKey(View view, String str) {
        setScreenKey((v67) view, str);
    }

    public /* bridge */ void setTabBarItemAccessibilityLabel(View view, String str) {
        setTabBarItemAccessibilityLabel((v67) view, str);
    }

    public /* bridge */ void setTabBarItemTestID(View view, String str) {
        setTabBarItemTestID((v67) view, str);
    }

    public /* bridge */ void setTitle(View view, String str) {
        setTitle((v67) view, str);
    }

    public /* bridge */ void setDrawableIconResourceName(View view, String str) {
        setDrawableIconResourceName((v67) view, str);
    }

    public /* bridge */ void setSelectedDrawableIconResourceName(View view, String str) {
        setSelectedDrawableIconResourceName((v67) view, str);
    }

    public /* bridge */ void setStandardAppearance(View view, ReadableMap readableMap) {
        setStandardAppearance((v67) view, readableMap);
    }

    public /* bridge */ void setImageIconResource(View view, ReadableMap readableMap) {
        setImageIconResource((v67) view, readableMap);
    }

    public /* bridge */ void setSelectedImageIconResource(View view, ReadableMap readableMap) {
        setSelectedImageIconResource((v67) view, readableMap);
    }

    public /* bridge */ void setIconTinting(View view, String str) {
        setIconTinting((v67) view, str);
    }

    public /* bridge */ void setSelectedIconTinting(View view, String str) {
        setSelectedIconTinting((v67) view, str);
    }

    public /* bridge */ void setSpecialEffects(View view, ReadableMap readableMap) {
        setSpecialEffects((v67) view, readableMap);
    }
}
