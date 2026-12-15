package com.facebook.react.views.switchview;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u0000 D2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001e\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b!\u0010 J!\u0010\"\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\"\u0010 J!\u0010#\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b#\u0010 J!\u0010$\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b$\u0010 J\u001f\u0010%\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u001f\u0010'\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020.H\u0014¢\u0006\u0004\b/\u00100J_\u0010?\u001a\u00020>2\u0006\u0010\u000f\u001a\u0002012\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u0001022\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002062\u0006\u0010;\u001a\u0002082\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bA\u0010\u001bR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"},
    d2 = {"Lcom/facebook/react/views/switchview/ReactSwitchManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Ltt5;", "Loo3;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "createShadowNodeInstance", "()Loo3;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "Lz97;", "context", "createViewInstance", "(Lz97;)Ltt5;", "view", "", "backgroundColor", "", "setBackgroundColor", "(Ltt5;I)V", "", "value", "setDisabled", "(Ltt5;Z)V", "setEnabled", "setOn", "setValue", "setThumbTintColor", "(Ltt5;Ljava/lang/Integer;)V", "setThumbColor", "setTrackColorForFalse", "setTrackColorForTrue", "setTrackTintColor", "setNativeValue", "reactContext", "addEventEmitters", "(Lz97;Ltt5;)V", "root", "", "extraData", "updateExtraData", "(Ltt5;Ljava/lang/Object;)V", "Lyw7;", "getDelegate", "()Lyw7;", "Landroid/content/Context;", "Lcom/facebook/react/bridge/ReadableMap;", "localData", "props", "state", "", "width", "Ll78;", "widthMode", "height", "heightMode", "", "attachmentsPositions", "", "measure", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLl78;FLl78;[F)J", "setValueInternal", "delegate", "Lyw7;", "Companion", "vt5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactSwitchManager extends BaseViewManager<tt5, oo3> implements jx7 {
    public static final vt5 Companion = new vt5();
    private static final CompoundButton.OnCheckedChangeListener ON_CHECKED_CHANGE_LISTENER = new ut5();
    public static final String REACT_CLASS = "AndroidSwitch";
    private final yw7 delegate = new ha(this, 3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ON_CHECKED_CHANGE_LISTENER$lambda$2(CompoundButton compoundButton, boolean z) {
        compoundButton.getClass();
        Context context = compoundButton.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        t73.n(reactContext).e(new kw4(t73.r(reactContext), compoundButton.getId(), 1, z));
    }

    private final void setValueInternal(tt5 view, boolean value) {
        view.setOnCheckedChangeListener(null);
        view.setOn(value);
        view.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    public void addEventEmitters(z97 reactContext, tt5 view) {
        reactContext.getClass();
        view.getClass();
        view.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    public oo3 createShadowNodeInstance() {
        return new oo3();
    }

    public tt5 createViewInstance(z97 context) {
        context.getClass();
        tt5 tt5Var = new tt5(context);
        tt5Var.setShowText(false);
        return tt5Var;
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public Class<oo3> getShadowNodeClass() {
        return oo3.class;
    }

    public long measure(Context context, ReadableMap localData, ReadableMap props, ReadableMap state, float width, l78 widthMode, float height, l78 heightMode, float[] attachmentsPositions) {
        context.getClass();
        widthMode.getClass();
        heightMode.getClass();
        tt5 tt5Var = new tt5(context);
        tt5Var.setShowText(false);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        tt5Var.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        return (((long) Float.floatToRawIntBits(ak4.A(tt5Var.getMeasuredWidth()))) << 32) | ((long) Float.floatToRawIntBits(ak4.A(tt5Var.getMeasuredHeight())));
    }

    public void setBackgroundColor(tt5 view, int backgroundColor) {
        view.getClass();
        view.setBackgroundColor(backgroundColor);
    }

    @ls5(defaultBoolean = false, name = "disabled")
    public void setDisabled(tt5 view, boolean value) {
        view.getClass();
        view.setEnabled(!value);
    }

    @ls5(defaultBoolean = true, name = "enabled")
    public void setEnabled(tt5 view, boolean value) {
        view.getClass();
        view.setEnabled(value);
    }

    public void setNativeValue(tt5 view, boolean value) {
        view.getClass();
        setValueInternal(view, value);
    }

    @ls5(name = "on")
    public void setOn(tt5 view, boolean value) {
        view.getClass();
        setValueInternal(view, value);
    }

    @ls5(customType = "Color", name = "thumbColor")
    public void setThumbColor(tt5 view, Integer value) {
        view.getClass();
        view.setThumbColor(value);
    }

    @ls5(customType = "Color", name = "thumbTintColor")
    public void setThumbTintColor(tt5 view, Integer value) {
        view.getClass();
        setThumbColor(view, value);
    }

    @ls5(customType = "Color", name = "trackColorForFalse")
    public void setTrackColorForFalse(tt5 view, Integer value) {
        view.getClass();
        view.setTrackColorForFalse(value);
    }

    @ls5(customType = "Color", name = "trackColorForTrue")
    public void setTrackColorForTrue(tt5 view, Integer value) {
        view.getClass();
        view.setTrackColorForTrue(value);
    }

    @ls5(customType = "Color", name = "trackTintColor")
    public void setTrackTintColor(tt5 view, Integer value) {
        view.getClass();
        view.setTrackColor(value);
    }

    @ls5(name = "value")
    public void setValue(tt5 view, boolean value) {
        view.getClass();
        setValueInternal(view, value);
    }

    public void updateExtraData(tt5 root, Object extraData) {
        root.getClass();
        extraData.getClass();
    }

    public /* bridge */ void setEnabled(View view, boolean z) {
        setEnabled((tt5) view, z);
    }

    public /* bridge */ void setNativeValue(View view, boolean z) {
        setNativeValue((tt5) view, z);
    }

    public /* bridge */ void setOn(View view, boolean z) {
        setOn((tt5) view, z);
    }

    public /* bridge */ void setThumbColor(View view, Integer num) {
        setThumbColor((tt5) view, num);
    }

    public /* bridge */ void setThumbTintColor(View view, Integer num) {
        setThumbTintColor((tt5) view, num);
    }

    public /* bridge */ void setTrackColorForFalse(View view, Integer num) {
        setTrackColorForFalse((tt5) view, num);
    }

    public /* bridge */ void setTrackColorForTrue(View view, Integer num) {
        setTrackColorForTrue((tt5) view, num);
    }

    public /* bridge */ void setTrackTintColor(View view, Integer num) {
        setTrackTintColor((tt5) view, num);
    }

    public /* bridge */ void setValue(View view, boolean z) {
        setValue((tt5) view, z);
    }

    public /* bridge */ void setDisabled(View view, boolean z) {
        setDisabled((tt5) view, z);
    }
}
