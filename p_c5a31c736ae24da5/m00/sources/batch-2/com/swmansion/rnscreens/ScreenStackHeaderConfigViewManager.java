package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ScreenStackHeaderConfigViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 p2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001qB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b(\u0010\u001dJ\u001f\u0010+\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020%H\u0016¢\u0006\u0004\b+\u0010,J\u001f" +
    "\u0010.\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010-\u001a\u00020%H\u0016¢\u0006\u0004\b.\u0010,J\u001f\u00100\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010/\u001a\u00020%H\u0016¢\u0006\u0004\b0\u0010,J\u001f\u00102\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u00101\u001a\u00020%H\u0016¢\u0006\u0004\b2\u0010,J\u001f\u00104\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u00103\u001a\u00020%H\u0016¢\u0006\u0004\b4\u0010,J!\u00106\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b6\u00107J!\u00109\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b9\u00107J\u001f\u0010;\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u000fH\u0016¢\u0006\u0004\b;\u0010 J!\u0010=\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b=\u00107J!\u0010?\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010>\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b?\u0010@J!\u0010B\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bB\u0010@J\u001f\u0010D\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010C\u001a\u00020%H\u0016¢\u0006\u0004\bD\u0010,J\u001f\u0010F\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010E\u001a\u00020%H\u0016¢\u0006\u0004\bF\u0010,J!\u0010H\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010G\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bH\u0010@J\u001f\u0010J\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010I\u001a\u00020%H\u0016¢\u0006\u0004\bJ\u0010,J\u001f\u0010L\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010K\u001a\u00020%H\u0016¢\u0006\u0004\bL\u0010,J\u001f\u0010N\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010M\u001a\u00020%H\u0016¢\u0006\u0004\bN\u0010,J!\u0010P\u001a" +
    "\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bP\u00107J!\u0010R\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\bR\u0010,J\u001b\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190SH\u0016¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00020VH\u0014¢\u0006\u0004\bW\u0010XJ#\u0010Y\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bY\u00107J#\u0010Z\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bZ\u00107J!\u0010[\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020\u000fH\u0016¢\u0006\u0004\b[\u0010 J!\u0010\\\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\b\\\u0010,J!\u0010]\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\b]\u0010,J#\u0010^\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b^\u00107J!\u0010_\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020\u000fH\u0016¢\u0006\u0004\b_\u0010 J#\u0010`\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b`\u00107J#\u0010a\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\ba\u0010@J!\u0010b\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\bb\u0010,J#\u0010c\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bc\u0010@J!\u0010d\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004" +
    "\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\bd\u0010,J#\u0010e\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\be\u00107J#\u0010f\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bf\u00107J\u001f\u0010h\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010g\u001a\u00020%H\u0016¢\u0006\u0004\bh\u0010,J#\u0010j\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\bj\u0010kJ#\u0010l\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\bl\u0010kJ#\u0010m\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bm\u00107R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lof6;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lof6;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Lof6;Landroid/view/View;I)V", "view", "Lot5;", "props", "Lzz6;", "stateWrapper", "", "updateState", "(Lof6;Lot5;Lzz6;)Ljava/lang/Object;", "onDropViewInstance", "(Lof6;)V", "removeAllViews", "removeViewAt", "(Lof6;I)V", "getChildCount", "(Lof6;)I", "getChildAt", "(Lof6;I)Landroid/view/View;", "", "needsCustomLayoutForChildren", "()Z", "onAfterUpdateTransaction", "config", "consumeTopInset", "setConsumeTopInset", "(Lof6;Z)V", "consumeLeftInset", "setConsumeLeftInset", "consumeRightInset", "setConsumeRightInset", "consumeBottomInset", "setConsumeBottomInset", "legacyTopInsetBehavior", "setLegacyTopInsetBehavior", "title", "setTitle", "(Lof6;Ljava/lang/String;)V", "titleFontFamily",
    "setTitleFontFamily", "titleFontSize", "setTitleFontSize", "titleFontWeight", "setTitleFontWeight", "titleColor", "setTitleColor", "(Lof6;Ljava/lang/Integer;)V", "backgroundColor", "setBackgroundColor", "hideShadow", "setHideShadow", "hideBackButton", "setHideBackButton", "color", "setColor", "hidden", "setHidden", "translucent", "setTranslucent", "backButtonInCustomView", "setBackButtonInCustomView", "direction", "setDirection", "value", "setSynchronousShadowStateUpdatesEnabled", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lyw7;", "getDelegate", "()Lyw7;", "setBackTitle", "setBackTitleFontFamily", "setBackTitleFontSize", "setBackTitleVisible", "setLargeTitle", "setLargeTitleFontFamily", "setLargeTitleFontSize", "setLargeTitleFontWeight", "setLargeTitleBackgroundColor", "setLargeTitleHideShadow", "setLargeTitleColor", "setDisableBackButtonMenu", "setBackButtonDisplayMode", "setBlurEffect", "topInsetEnabled", "setTopInsetEnabled", "Lcom/facebook/react/bridge/ReadableArray;", "setHeaderLeftBarButtonItems", "(Lof6;Lcom/facebook/react/bridge/ReadableArray;)V", "setHeaderRightBarButtonItems", "setUserInterfaceStyle", "delegate", "Lyw7;", "Companion", "pf6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenStackHeaderConfigViewManager extends ViewGroupManager<of6> implements jx7 {
    public static final pf6 Companion = new pf6();
    public static final String REACT_CLASS = "RNSScreenStackHeaderConfig";
    private final yw7 delegate;

    public ScreenStackHeaderConfigViewManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 18);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(of6 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof sf6)) {
            throw new JSApplicationCausedNativeException("Config children should be of type RNSScreenStackHeaderSubview");
        }
        parent.D.add(index, (sf6) child);
        parent.b();
    }

    public of6 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new of6(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(of6 parent, int index) {
        parent.getClass();
        Object obj = parent.D.get(index);
        obj.getClass();
        return (sf6) obj;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(of6 parent) {
        parent.getClass();
        return parent.getConfigSubviewsCount();
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return x14.T(new Pair[]{new Pair("topAttached", x14.T(new Pair[]{new Pair("registrationName", "onAttached")})), new Pair("topDetached", x14.T(new Pair[]{new Pair("registrationName", "onDetached")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.iy2
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    public void onAfterUpdateTransaction(of6 parent) {
        parent.getClass();
        super.onAfterUpdateTransaction((View) parent);
        parent.d();
    }

    public void onDropViewInstance(of6 view) {
        view.getClass();
        view.V = true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public void removeAllViews(of6 parent) {
        parent.getClass();
        parent.D.clear();
        parent.b();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(of6 parent, int index) {
        parent.getClass();
        parent.D.remove(index);
        parent.b();
    }

    public /* bridge */ void setBackButtonDisplayMode(View view, String str) {
        setBackButtonDisplayMode((of6) view, str);
    }

    public void setBackButtonInCustomView(of6 config, boolean backButtonInCustomView) {
        config.getClass();
        config.setBackButtonInCustomView(backButtonInCustomView);
    }

    public /* bridge */ void setBackTitle(View view, String str) {
        setBackTitle((of6) view, str);
    }

    public /* bridge */ void setBackTitleFontFamily(View view, String str) {
        setBackTitleFontFamily((of6) view, str);
    }

    public /* bridge */ void setBackTitleFontSize(View view, int i) {
        setBackTitleFontSize((of6) view, i);
    }

    public /* bridge */ void setBackTitleVisible(View view, boolean z) {
        setBackTitleVisible((of6) view, z);
    }

    public void setBackgroundColor(of6 config, Integer backgroundColor) {
        config.getClass();
        config.setBackgroundColor(backgroundColor);
    }

    public /* bridge */ void setBlurEffect(View view, String str) {
        setBlurEffect((of6) view, str);
    }

    public void setColor(of6 config, Integer color) {
        config.getClass();
        config.setTintColor(color != null ? color.intValue() : 0);
    }

    public void setConsumeBottomInset(of6 config, boolean consumeBottomInset) {
        config.getClass();
        config.setConsumeBottomInset(consumeBottomInset);
    }

    public void setConsumeLeftInset(of6 config, boolean consumeLeftInset) {
        config.getClass();
        config.setConsumeLeftInset(consumeLeftInset);
    }

    public void setConsumeRightInset(of6 config, boolean consumeRightInset) {
        config.getClass();
        config.setConsumeRightInset(consumeRightInset);
    }

    public void setConsumeTopInset(of6 config, boolean consumeTopInset) {
        config.getClass();
        config.setConsumeTopInset(consumeTopInset);
    }

    public void setDirection(of6 config, String direction) {
        config.getClass();
        config.setDirection(direction);
    }

    public /* bridge */ void setDisableBackButtonMenu(View view, boolean z) {
        setDisableBackButtonMenu((of6) view, z);
    }

    public /* bridge */ void setHeaderLeftBarButtonItems(View view, ReadableArray readableArray) {
        setHeaderLeftBarButtonItems((of6) view, readableArray);
    }

    public /* bridge */ void setHeaderRightBarButtonItems(View view, ReadableArray readableArray) {
        setHeaderRightBarButtonItems((of6) view, readableArray);
    }

    public void setHidden(of6 config, boolean hidden) {
        config.getClass();
        config.setHidden(hidden);
    }

    public void setHideBackButton(of6 config, boolean hideBackButton) {
        config.getClass();
        config.setHideBackButton(hideBackButton);
    }

    public void setHideShadow(of6 config, boolean hideShadow) {
        config.getClass();
        config.setHideShadow(hideShadow);
    }

    public /* bridge */ void setLargeTitle(View view, boolean z) {
        setLargeTitle((of6) view, z);
    }

    public /* bridge */ void setLargeTitleBackgroundColor(View view, Integer num) {
        setLargeTitleBackgroundColor((of6) view, num);
    }

    public /* bridge */ void setLargeTitleColor(View view, Integer num) {
        setLargeTitleColor((of6) view, num);
    }

    public /* bridge */ void setLargeTitleFontFamily(View view, String str) {
        setLargeTitleFontFamily((of6) view, str);
    }

    public /* bridge */ void setLargeTitleFontSize(View view, int i) {
        setLargeTitleFontSize((of6) view, i);
    }

    public /* bridge */ void setLargeTitleFontWeight(View view, String str) {
        setLargeTitleFontWeight((of6) view, str);
    }

    public /* bridge */ void setLargeTitleHideShadow(View view, boolean z) {
        setLargeTitleHideShadow((of6) view, z);
    }

    public void setLegacyTopInsetBehavior(of6 config, boolean legacyTopInsetBehavior) {
        config.getClass();
        config.setLegacyTopInsetBehavior(legacyTopInsetBehavior);
    }

    public /* bridge */ void setSynchronousShadowStateUpdatesEnabled(View view, boolean z) {
        setSynchronousShadowStateUpdatesEnabled((of6) view, z);
    }

    public void setTitle(of6 config, String title) {
        config.getClass();
        config.setTitle(title);
    }

    public void setTitleColor(of6 config, Integer titleColor) {
        config.getClass();
        if (titleColor != null) {
            config.setTitleColor(titleColor.intValue());
        }
    }

    public void setTitleFontFamily(of6 config, String titleFontFamily) {
        config.getClass();
        config.setTitleFontFamily(titleFontFamily);
    }

    public void setTitleFontSize(of6 config, int titleFontSize) {
        config.getClass();
        config.setTitleFontSize(titleFontSize);
    }

    public void setTitleFontWeight(of6 config, String titleFontWeight) {
        config.getClass();
        config.setTitleFontWeight(titleFontWeight);
    }

    public /* bridge */ void setTopInsetEnabled(View view, boolean z) {
        setTopInsetEnabled((of6) view, z);
    }

    public void setTranslucent(of6 config, boolean translucent) {
        config.getClass();
        config.setTranslucent(translucent);
    }

    public /* bridge */ void setUserInterfaceStyle(View view, String str) {
        setUserInterfaceStyle((of6) view, str);
    }

    public Object updateState(of6 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        view.setStateWrapper(stateWrapper);
        return super.updateState((View) view, props, stateWrapper);
    }

    public void setBackButtonDisplayMode(of6 view, String value) {
    }

    public void setBackTitle(of6 view, String value) {
    }

    public void setBackTitleFontFamily(of6 view, String value) {
    }

    public void setBackTitleFontSize(of6 view, int value) {
    }

    public void setBackTitleVisible(of6 view, boolean value) {
    }

    public void setBlurEffect(of6 view, String value) {
    }

    public void setDisableBackButtonMenu(of6 view, boolean value) {
    }

    public void setHeaderLeftBarButtonItems(of6 view, ReadableArray value) {
    }

    public void setHeaderRightBarButtonItems(of6 view, ReadableArray value) {
    }

    public void setLargeTitle(of6 view, boolean value) {
    }

    public void setLargeTitleBackgroundColor(of6 view, Integer value) {
    }

    public void setLargeTitleColor(of6 view, Integer value) {
    }

    public void setLargeTitleFontFamily(of6 view, String value) {
    }

    public void setLargeTitleFontSize(of6 view, int value) {
    }

    public void setLargeTitleFontWeight(of6 view, String value) {
    }

    public void setLargeTitleHideShadow(of6 view, boolean value) {
    }

    public void setSynchronousShadowStateUpdatesEnabled(of6 config, boolean value) {
    }

    public void setTopInsetEnabled(of6 config, boolean topInsetEnabled) {
        config.getClass();
    }

    public void setUserInterfaceStyle(of6 view, String value) {
    }

    public /* bridge */ void setBackButtonInCustomView(View view, boolean z) {
        setBackButtonInCustomView((of6) view, z);
    }

    public /* bridge */ void setBackgroundColor(View view, Integer num) {
        setBackgroundColor((of6) view, num);
    }

    public /* bridge */ void setConsumeBottomInset(View view, boolean z) {
        setConsumeBottomInset((of6) view, z);
    }

    public /* bridge */ void setConsumeLeftInset(View view, boolean z) {
        setConsumeLeftInset((of6) view, z);
    }

    public /* bridge */ void setConsumeRightInset(View view, boolean z) {
        setConsumeRightInset((of6) view, z);
    }

    public /* bridge */ void setConsumeTopInset(View view, boolean z) {
        setConsumeTopInset((of6) view, z);
    }

    public /* bridge */ void setDirection(View view, String str) {
        setDirection((of6) view, str);
    }

    public /* bridge */ void setHidden(View view, boolean z) {
        setHidden((of6) view, z);
    }

    public /* bridge */ void setHideBackButton(View view, boolean z) {
        setHideBackButton((of6) view, z);
    }

    public /* bridge */ void setHideShadow(View view, boolean z) {
        setHideShadow((of6) view, z);
    }

    public /* bridge */ void setLegacyTopInsetBehavior(View view, boolean z) {
        setLegacyTopInsetBehavior((of6) view, z);
    }

    public /* bridge */ void setTitle(View view, String str) {
        setTitle((of6) view, str);
    }

    public /* bridge */ void setTitleFontFamily(View view, String str) {
        setTitleFontFamily((of6) view, str);
    }

    public /* bridge */ void setTitleFontWeight(View view, String str) {
        setTitleFontWeight((of6) view, str);
    }

    public /* bridge */ void setTranslucent(View view, boolean z) {
        setTranslucent((of6) view, z);
    }

    public /* bridge */ void setTitleFontSize(View view, int i) {
        setTitleFontSize((of6) view, i);
    }

    public /* bridge */ void setTitleColor(View view, Integer num) {
        setTitleColor((of6) view, num);
    }

    public /* bridge */ void setColor(View view, Integer num) {
        setColor((of6) view, num);
    }
}
