package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.testranker.android.R;
import defpackage.a66;
import defpackage.ak4;
import defpackage.b40;
import defpackage.hm5;
import defpackage.xq7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import oo3;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class BaseViewManager<T extends View, C extends oo3> extends ViewManager<T, C> implements View.OnLayoutChangeListener {
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static final r34 sMatrixDecompositionContext = new r34();
    private static final double[] sTransformDecompositionArray = new double[16];

    public BaseViewManager() {
        super(null);
    }

    private static <T extends View> void clearSkewAnimationMatrixIfActive(T t) {
        if (Build.VERSION.SDK_INT >= 29 && t.getTag(R.id.skew_animation_matrix) != null) {
            g5.l(t);
            t.setTag(R.id.skew_animation_matrix, null);
        }
    }

    private void logUnsupportedPropertyWarning(String str) {
        g12.u("ReactNative", "%s doesn't support property '%s'", new Object[]{getName(), str});
    }

    private static void resetDisabledFromAccessibilityState(View view) {
        if (Boolean.TRUE.equals(view.getTag(R.id.accessibility_state_disabled))) {
            view.setEnabled(true);
        }
        view.setTag(R.id.accessibility_state_disabled, null);
    }

    private static float sanitizeFloatPropertyValue(float f) {
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            return f;
        }
        if (f < -3.4028235E38f || f == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f > Float.MAX_VALUE || f == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + f);
    }

    private static void setPointerEventsFlag(View view, y75 y75Var, boolean z) {
        Integer num = (Integer) view.getTag(R.id.pointer_events);
        int iIntValue = num != null ? num.intValue() : 0;
        int iOrdinal = 1 << y75Var.ordinal();
        view.setTag(R.id.pointer_events, Integer.valueOf(z ? iOrdinal | iIntValue : (~iOrdinal) & iIntValue));
    }

    private void updateViewContentDescription(T t) {
        Dynamic dynamic;
        String str = (String) t.getTag(R.id.accessibility_label);
        ReadableMap readableMap = (ReadableMap) t.getTag(R.id.accessibility_state);
        ArrayList arrayList = new ArrayList();
        ReadableMap readableMap2 = (ReadableMap) t.getTag(R.id.accessibility_value);
        if (str != null) {
            arrayList.add(str);
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic2 = readableMap.getDynamic(strNextKey);
                if (strNextKey.equals(STATE_CHECKED) && dynamic2.getType() == ReadableType.String && dynamic2.asString().equals(STATE_MIXED)) {
                    arrayList.add(t.getContext().getString(R.string.state_mixed_description));
                } else if (strNextKey.equals(STATE_BUSY) && dynamic2.getType() == ReadableType.Boolean && dynamic2.asBoolean()) {
                    arrayList.add(t.getContext().getString(R.string.state_busy_description));
                }
            }
        }
        if (readableMap2 != null && readableMap2.hasKey("text") && (dynamic = readableMap2.getDynamic("text")) != null && dynamic.getType() == ReadableType.String) {
            arrayList.add(dynamic.asString());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        t.setContentDescription(TextUtils.join(", ", arrayList));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(z97 z97Var, T t) {
        super.addEventEmitters(z97Var, t);
        View.OnFocusChangeListener onFocusChangeListener = t.getOnFocusChangeListener();
        cz czVar = new cz();
        czVar.a = onFocusChangeListener;
        t.setOnFocusChangeListener(czVar);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        b40 b40Var = new b40(8);
        b40Var.s("topPointerCancel", xq7.F("phasedRegistrationNames", xq7.H("onPointerCancel", "onPointerCancelCapture")));
        b40Var.s("topPointerDown", xq7.F("phasedRegistrationNames", xq7.H("onPointerDown", "onPointerDownCapture")));
        Boolean bool = Boolean.TRUE;
        b40Var.s("topPointerEnter", xq7.F("phasedRegistrationNames", xq7.G("bubbled", "onPointerEnter", "captured", "onPointerEnterCapture", "skipBubbling", bool)));
        b40Var.s("topPointerLeave", xq7.F("phasedRegistrationNames", xq7.G("bubbled", "onPointerLeave", "captured", "onPointerLeaveCapture", "skipBubbling", bool)));
        b40Var.s("topPointerMove", xq7.F("phasedRegistrationNames", xq7.H("onPointerMove", "onPointerMoveCapture")));
        b40Var.s("topPointerUp", xq7.F("phasedRegistrationNames", xq7.H("onPointerUp", "onPointerUpCapture")));
        b40Var.s("topPointerOut", xq7.F("phasedRegistrationNames", xq7.H("onPointerOut", "onPointerOutCapture")));
        b40Var.s("topPointerOver", xq7.F("phasedRegistrationNames", xq7.H("onPointerOver", "onPointerOverCapture")));
        b40Var.s("topClick", xq7.F("phasedRegistrationNames", xq7.H("onClick", "onClickCapture")));
        b40Var.s("topBlur", xq7.F("phasedRegistrationNames", xq7.H("onBlur", "onBlurCapture")));
        b40Var.s("topFocus", xq7.F("phasedRegistrationNames", xq7.H("onFocus", "onFocusCapture")));
        b40Var.s("topKeyDown", xq7.F("phasedRegistrationNames", xq7.H("onKeyDown", "onKeyDownCapture")));
        b40Var.s("topKeyUp", xq7.F("phasedRegistrationNames", xq7.H("onKeyUp", "onKeyUpCapture")));
        if (!b40Var.y) {
            a66.m("Underlying map has already been built");
            return null;
        }
        b40Var.y = false;
        exportedCustomDirectEventTypeConstants.putAll((HashMap) b40Var.z);
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap();
        }
        HashMap map = new HashMap();
        map.put("topAccessibilityAction", xq7.F("registrationName", "onAccessibilityAction"));
        exportedCustomDirectEventTypeConstants.putAll(map);
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(T t) {
        super.onAfterUpdateTransaction(t);
        updateViewAccessibility(t);
        Boolean bool = (Boolean) t.getTag(R.id.invalidate_transform);
        if (bool != null && bool.booleanValue()) {
            t.addOnLayoutChangeListener(this);
            setTransformProperty(t, (ReadableArray) t.getTag(R.id.transform), (ReadableArray) t.getTag(R.id.transform_origin));
            t.setTag(R.id.invalidate_transform, Boolean.FALSE);
        }
        hm5.E(t, (ReadableArray) t.getTag(R.id.filter), (Boolean) t.getTag(R.id.use_hardware_layer));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(T t) {
        super.onDropViewInstance(t);
        View.OnFocusChangeListener onFocusChangeListener = t.getOnFocusChangeListener();
        if (onFocusChangeListener instanceof cz) {
            t.setOnFocusChangeListener(((cz) onFocusChangeListener).a);
        }
        if (t instanceof ViewGroup) {
            ((ViewGroup) t).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i7 - i5;
        int i10 = i3 - i;
        if (i4 - i2 == i8 - i6 && i10 == i9) {
            return;
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(R.id.transform_origin);
        ReadableArray readableArray2 = (ReadableArray) view.getTag(R.id.transform);
        if (readableArray2 == null && readableArray == null) {
            return;
        }
        setTransformProperty(view, readableArray2, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public T prepareToRecycleView(z97 z97Var, T t) {
        t.setTag(null);
        t.setTag(R.id.pointer_events, null);
        t.setTag(R.id.important_for_interaction, null);
        t.setTag(R.id.react_test_id, null);
        t.setTag(R.id.view_tag_native_id, null);
        t.setTag(R.id.labelled_by, null);
        t.setTag(R.id.accessibility_label, null);
        t.setTag(R.id.accessibility_hint, null);
        t.setTag(R.id.accessibility_role, null);
        t.setTag(R.id.accessibility_state, null);
        t.setTag(R.id.accessibility_actions, null);
        t.setTag(R.id.accessibility_value, null);
        t.setTag(R.id.accessibility_state_expanded, null);
        t.setTag(R.id.accessibility_state_disabled, null);
        t.setEnabled(true);
        t.setTag(R.id.view_clipped, null);
        setTransformProperty(t, null, null);
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return null;
        }
        l5.m(t);
        t.setTop(0);
        t.setBottom(0);
        t.setLeft(0);
        t.setRight(0);
        t.setElevation(0.0f);
        if (i >= 29) {
            g5.l(t);
        }
        t.setTag(R.id.transform, null);
        t.setTag(R.id.transform_origin, null);
        t.setTag(R.id.invalidate_transform, null);
        t.removeOnLayoutChangeListener(this);
        t.setTag(R.id.use_hardware_layer, null);
        t.setTag(R.id.filter, null);
        t.setTag(R.id.mix_blend_mode, null);
        hm5.E(t, null, null);
        if (i >= 28) {
            l5.A(t);
            l5.D(t);
        }
        t.setNextFocusDownId(-1);
        t.setNextFocusForwardId(-1);
        t.setNextFocusRightId(-1);
        t.setNextFocusUpId(-1);
        t.setOnClickListener(null);
        t.setClickable(false);
        t.setFocusable(false);
        t.setFocusableInTouchMode(false);
        t.setElevation(0.0f);
        t.setAlpha(1.0f);
        setPadding(t, 0, 0, 0, 0);
        t.setForeground(null);
        return t;
    }

    @ls5(name = "accessibilityActions")
    public void setAccessibilityActions(T t, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        t.setTag(R.id.accessibility_actions, readableArray);
    }

    @ls5(name = "accessibilityCollection")
    public void setAccessibilityCollection(T t, ReadableMap readableMap) {
        t.setTag(R.id.accessibility_collection, readableMap);
    }

    @ls5(name = "accessibilityCollectionItem")
    public void setAccessibilityCollectionItem(T t, ReadableMap readableMap) {
        t.setTag(R.id.accessibility_collection_item, readableMap);
    }

    @ls5(name = "accessibilityHint")
    public void setAccessibilityHint(T t, String str) {
        t.setTag(R.id.accessibility_hint, str);
        updateViewContentDescription(t);
    }

    @ls5(name = "accessibilityLabel")
    public void setAccessibilityLabel(T t, String str) {
        t.setTag(R.id.accessibility_label, str);
        updateViewContentDescription(t);
    }

    @ls5(name = "accessibilityLabelledBy")
    public void setAccessibilityLabelledBy(T t, Dynamic dynamic) {
        if (dynamic == null || dynamic.isNull()) {
            t.setTag(R.id.labelled_by, null);
            return;
        }
        if (dynamic.getType() == ReadableType.String) {
            t.setTag(R.id.labelled_by, dynamic.asString());
        } else if (dynamic.getType() == ReadableType.Array) {
            ReadableArray readableArrayAsArray = dynamic.asArray();
            t.setTag(R.id.labelled_by, readableArrayAsArray.size() > 0 ? readableArrayAsArray.getString(0) : null);
        }
    }

    @ls5(name = "accessibilityLiveRegion")
    public void setAccessibilityLiveRegion(T t, String str) {
        if (str == null || str.equals("none")) {
            WeakHashMap weakHashMap = nw7.a;
            t.setAccessibilityLiveRegion(0);
        } else if (str.equals("polite")) {
            WeakHashMap weakHashMap2 = nw7.a;
            t.setAccessibilityLiveRegion(1);
        } else if (str.equals("assertive")) {
            WeakHashMap weakHashMap3 = nw7.a;
            t.setAccessibilityLiveRegion(2);
        }
    }

    @ls5(name = "accessibilityRole")
    public void setAccessibilityRole(T t, String str) {
        if (str == null) {
            t.setTag(R.id.accessibility_role, null);
        } else {
            lm5.x.getClass();
            t.setTag(R.id.accessibility_role, de4.m(str));
        }
    }

    @ls5(name = "accessibilityValue")
    public void setAccessibilityValue(T t, ReadableMap readableMap) {
        if (readableMap == null) {
            t.setTag(R.id.accessibility_value, null);
            t.setContentDescription(null);
        } else {
            t.setTag(R.id.accessibility_value, readableMap);
            if (readableMap.hasKey("text")) {
                updateViewContentDescription(t);
            }
        }
    }

    @ls5(customType = "Color", defaultInt = JfifUtil.MARKER_ESCAPE_BYTE, name = "backgroundColor")
    public void setBackgroundColor(T t, int i) {
        qx4.L(t, Integer.valueOf(i));
    }

    public void setBorderBottomLeftRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderBottomLeftRadius");
    }

    public void setBorderBottomRightRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderBottomRightRadius");
    }

    public void setBorderRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderRadius");
    }

    public void setBorderTopLeftRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderTopLeftRadius");
    }

    public void setBorderTopRightRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderTopRightRadius");
    }

    @ls5(customType = "BoxShadow", name = "boxShadow")
    public void setBoxShadow(T t, ReadableArray readableArray) {
        t.getClass();
        if (readableArray == null) {
            qx4.Q(t, dr1.x);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            Context context = t.getContext();
            context.getClass();
            d50 d50VarE0 = q58.E0(context, map);
            if (d50VarE0 == null) {
                a66.m("Required value was null.");
                return;
            }
            arrayList.add(d50VarE0);
        }
        qx4.Q(t, arrayList);
    }

    @ls5(name = "onClick")
    public void setClick(T t, boolean z) {
        setPointerEventsFlag(t, y75.z, z);
    }

    @ls5(name = "onClickCapture")
    public void setClickCapture(T t, boolean z) {
        setPointerEventsFlag(t, y75.A, z);
    }

    @ls5(name = "elevation")
    public void setElevation(T t, float f) {
        float fE = ak4.E(f);
        WeakHashMap weakHashMap = nw7.a;
        t.setElevation(fE);
    }

    @ls5(customType = "Filter", name = "filter")
    public void setFilter(T t, ReadableArray readableArray) {
        t.setTag(R.id.filter, readableArray);
    }

    @ls5(name = "importantForAccessibility")
    public void setImportantForAccessibility(T t, String str) {
        if (str == null || str.equals("auto")) {
            t.setImportantForAccessibility(0);
            return;
        }
        if (str.equals("yes")) {
            t.setImportantForAccessibility(1);
        } else if (str.equals("no")) {
            t.setImportantForAccessibility(2);
        } else if (str.equals("no-hide-descendants")) {
            t.setImportantForAccessibility(4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a5, code lost:
    
        if (r4.equals("normal") != false) goto L63;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "mixBlendMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setMixBlendMode(T r3, java.lang.String r4) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.BaseViewManager.setMixBlendMode(android.view.View, java.lang.String):void");
    }

    @ls5(name = "nativeID")
    public void setNativeId(T t, String str) {
        t.setTag(R.id.view_tag_native_id, str);
        ArrayList arrayList = ho5.a;
        Object tag = t.getTag(R.id.view_tag_native_id);
        String str2 = tag instanceof String ? (String) tag : null;
        if (str2 == null) {
            return;
        }
        Iterator it = ho5.a.iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
        for (Map.Entry entry : ho5.b.entrySet()) {
            if (entry.getKey() != null) {
                q80.b();
                return;
            } else if (((Set) entry.getValue()).contains(str2)) {
                throw null;
            }
        }
    }

    @ls5(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(T t, float f) {
        t.setAlpha(f);
    }

    @ls5(customType = "Color", name = "outlineColor")
    public void setOutlineColor(T t, Integer num) {
        int iIntValue;
        t.getClass();
        ry4 ry4VarQ = qx4.q(t);
        if (num == null || (iIntValue = num.intValue()) == ry4VarQ.f) {
            return;
        }
        ry4VarQ.f = iIntValue;
        ry4VarQ.h.setColor(iIntValue);
        ry4VarQ.invalidateSelf();
    }

    @ls5(name = "outlineOffset")
    public void setOutlineOffset(T t, float f) {
        t.getClass();
        ry4 ry4VarQ = qx4.q(t);
        float fE = ak4.E(f);
        if (fE == ry4VarQ.d) {
            return;
        }
        ry4VarQ.d = fE;
        ry4VarQ.invalidateSelf();
    }

    @ls5(name = "outlineStyle")
    public void setOutlineStyle(T t, String str) {
        sy4 sy4Var = null;
        if (str != null) {
            sy4.x.getClass();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1338941519) {
                if (iHashCode != -1325970902) {
                    if (iHashCode == 109618859 && lowerCase.equals("solid")) {
                        sy4Var = sy4.y;
                    }
                } else if (lowerCase.equals("dotted")) {
                    sy4Var = sy4.A;
                }
            } else if (lowerCase.equals("dashed")) {
                sy4Var = sy4.z;
            }
        }
        t.getClass();
        ry4 ry4VarQ = qx4.q(t);
        if (sy4Var == null || sy4Var == ry4VarQ.e) {
            return;
        }
        ry4VarQ.e = sy4Var;
        ry4VarQ.h.setPathEffect(ry4.b(sy4Var, ry4VarQ.g));
        ry4VarQ.invalidateSelf();
    }

    @ls5(name = "outlineWidth")
    public void setOutlineWidth(T t, float f) {
        t.getClass();
        ry4 ry4VarQ = qx4.q(t);
        float fE = ak4.E(f);
        Paint paint = ry4VarQ.h;
        if (fE == ry4VarQ.g) {
            return;
        }
        ry4VarQ.g = fE;
        paint.setStrokeWidth(fE);
        paint.setPathEffect(ry4.b(ry4VarQ.e, fE));
        ry4VarQ.invalidateSelf();
    }

    @ls5(name = "onPointerEnter")
    public void setPointerEnter(T t, boolean z) {
        setPointerEventsFlag(t, y75.D, z);
    }

    @ls5(name = "onPointerEnterCapture")
    public void setPointerEnterCapture(T t, boolean z) {
        setPointerEventsFlag(t, y75.E, z);
    }

    @ls5(name = "onPointerLeave")
    public void setPointerLeave(T t, boolean z) {
        setPointerEventsFlag(t, y75.F, z);
    }

    @ls5(name = "onPointerLeaveCapture")
    public void setPointerLeaveCapture(T t, boolean z) {
        setPointerEventsFlag(t, y75.G, z);
    }

    @ls5(name = "onPointerMove")
    public void setPointerMove(T t, boolean z) {
        setPointerEventsFlag(t, y75.H, z);
    }

    @ls5(name = "onPointerMoveCapture")
    public void setPointerMoveCapture(T t, boolean z) {
        setPointerEventsFlag(t, y75.I, z);
    }

    @ls5(name = "onPointerOut")
    public void setPointerOut(T t, boolean z) {
        setPointerEventsFlag(t, y75.L, z);
    }

    @ls5(name = "onPointerOutCapture")
    public void setPointerOutCapture(T t, boolean z) {
        setPointerEventsFlag(t, y75.M, z);
    }

    @ls5(name = "onPointerOver")
    public void setPointerOver(T t, boolean z) {
        setPointerEventsFlag(t, y75.N, z);
    }

    @ls5(name = "onPointerOverCapture")
    public void setPointerOverCapture(T t, boolean z) {
        setPointerEventsFlag(t, y75.O, z);
    }

    @ls5(name = "renderToHardwareTextureAndroid")
    public void setRenderToHardwareTexture(T t, boolean z) {
        t.setTag(R.id.use_hardware_layer, Boolean.valueOf(z));
    }

    @ls5(name = "role")
    public void setRole(T t, String str) {
        Object obj = null;
        if (str == null) {
            t.setTag(R.id.role, null);
            return;
        }
        mm5.x.getClass();
        ts1 ts1Var = mm5.A;
        ts1Var.getClass();
        a3 a3Var = new a3(0, ts1Var);
        while (a3Var.hasNext()) {
            mm5 mm5Var = (mm5) a3Var.next();
            if (u17.b0(mm5Var.name(), str, true)) {
                obj = mm5Var;
                break;
            }
        }
        t.setTag(R.id.role, obj);
    }

    @ls5(name = "rotation")
    @Deprecated
    public void setRotation(T t, float f) {
        t.setRotation(f);
    }

    @ls5(defaultFloat = 1.0f, name = "scaleX")
    @Deprecated
    public void setScaleX(T t, float f) {
        t.setScaleX(f);
    }

    @ls5(defaultFloat = 1.0f, name = "scaleY")
    @Deprecated
    public void setScaleY(T t, float f) {
        t.setScaleY(f);
    }

    @ls5(name = "screenReaderFocusable")
    public void setScreenReaderFocusable(T t, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            l5.o(t, z);
        }
    }

    @ls5(customType = "Color", defaultInt = -16777216, name = "shadowColor")
    public void setShadowColor(T t, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            l5.n(t, i);
            l5.B(t, i);
        }
    }

    @ls5(name = "testID")
    public void setTestId(T t, String str) {
        t.setTag(R.id.react_test_id, str);
        t.setTag(str);
    }

    @ls5(name = "transform")
    public void setTransform(T t, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t.getTag(R.id.transform), readableArray)) {
            return;
        }
        t.setTag(R.id.transform, readableArray);
        t.setTag(R.id.invalidate_transform, Boolean.TRUE);
    }

    @ls5(name = "transformOrigin")
    public void setTransformOrigin(T t, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t.getTag(R.id.transform_origin), readableArray)) {
            return;
        }
        t.setTag(R.id.transform_origin, readableArray);
        t.setTag(R.id.invalidate_transform, Boolean.TRUE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01b6 */
    /* JADX WARN: Code duplicated, block: B:102:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:104:0x01c1 */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:59:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:61:0x00fa */
    /* JADX WARN: Code duplicated, block: B:62:0x0107 */
    /* JADX WARN: Code duplicated, block: B:65:0x0128 */
    /* JADX WARN: Code duplicated, block: B:69:0x0136 */
    /* JADX WARN: Code duplicated, block: B:70:0x013a */
    /* JADX WARN: Code duplicated, block: B:96:0x01a5 */
    /* JADX WARN: Code duplicated, block: B:98:0x01ab */
    /* JADX WARN: Code duplicated, block: B:99:0x01b0 */
    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x007f. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void setTransformProperty(T t, ReadableArray readableArray, ReadableArray readableArray2) {
        boolean z;
        double d;
        ReadableMap map;
        ReadableArray array;
        float fA;
        float fA2;
        float fE;
        float fE2;
        int size;
        int i;
        int i2;
        float f;
        ReadableMap map2;
        double dB;
        double dB2;
        ReadableArray array2;
        double dB3;
        double d2;
        double d3;
        String string;
        double dB4;
        float f2 = 0.0f;
        if (readableArray == null) {
            t.setTranslationX(ak4.E(0.0f));
            t.setTranslationY(ak4.E(0.0f));
            t.setRotation(0.0f);
            t.setRotationX(0.0f);
            t.setRotationY(0.0f);
            t.setScaleX(1.0f);
            t.setScaleY(1.0f);
            t.setCameraDistance(0.0f);
            clearSkewAnimationMatrixIfActive(t);
            return;
        }
        int i3 = 1;
        if (Build.VERSION.SDK_INT >= 29) {
            if (readableArray.size() == 16 && readableArray.getType(0) == ReadableType.Number) {
                z = false;
            } else {
                int size2 = readableArray.size();
                int i4 = 0;
                z = false;
                while (true) {
                    if (i4 < size2) {
                        d = 0.0d;
                        if (readableArray.getType(i4) == ReadableType.Map && (map = readableArray.getMap(i4)) != null) {
                            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
                            if (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                                switch (strNextKey.hashCode()) {
                                    case -1081239615:
                                        if (strNextKey.equals("matrix")) {
                                            z = false;
                                        }
                                        break;
                                    case 109493390:
                                        if (strNextKey.equals("skewX")) {
                                            z = true;
                                        }
                                        break;
                                    case 109493391:
                                        if (strNextKey.equals("skewY")) {
                                            z = true;
                                        }
                                        break;
                                    case 207960636:
                                        if (strNextKey.equals("perspective")) {
                                            z = false;
                                        }
                                        break;
                                    case 1052832078:
                                        if (strNextKey.equals("translate") && (array = map.getArray(strNextKey)) != null && array.size() > 2 && array.getType(2) == ReadableType.Number && array.getDouble(2) != 0.0d) {
                                            z = false;
                                        }
                                        break;
                                    case 1384173149:
                                        if (strNextKey.equals("rotateX")) {
                                            z = false;
                                        }
                                        break;
                                    case 1384173150:
                                        if (strNextKey.equals("rotateY")) {
                                            z = false;
                                        }
                                        break;
                                    default:
                                        continue;
                                }
                            } else {
                                continue;
                            }
                        }
                        i4++;
                    }
                    if (z) {
                        fA = ak4.A(t.getWidth());
                        fA2 = ak4.A(t.getHeight());
                        if (readableArray2 == null) {
                            fE2 = ak4.E(fA / 2.0f);
                            fE = ak4.E(fA2 / 2.0f);
                        } else {
                            float fE3 = ak4.E(j93.S(readableArray2, 0, fA, fA / 2.0f));
                            fE = ak4.E(j93.S(readableArray2, 1, fA2, fA2 / 2.0f));
                            fE2 = fE3;
                        }
                        Matrix matrix = new Matrix();
                        size = readableArray.size();
                        i = 0;
                        while (i < size) {
                            if (readableArray.getType(i) == ReadableType.Map || (map2 = readableArray.getMap(i)) == null) {
                                size = size;
                                i2 = i;
                                f = 0.0f;
                            } else {
                                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator2 = map2.keySetIterator();
                                if (readableMapKeySetIteratorKeySetIterator2.hasNextKey()) {
                                    String strNextKey2 = readableMapKeySetIteratorKeySetIterator2.nextKey();
                                    switch (strNextKey2.hashCode()) {
                                        case -1721943862:
                                            size = size;
                                            i2 = i;
                                            if (!strNextKey2.equals("translateX")) {
                                                f = 0.0f;
                                            } else {
                                                if (map2.getType(strNextKey2) != ReadableType.String) {
                                                    dB = map2.getDouble(strNextKey2);
                                                } else {
                                                    String string2 = map2.getString(strNextKey2);
                                                    dB = string2 == null ? d : TransformHelper.b(string2, fA);
                                                }
                                                float fE4 = ak4.E((float) dB);
                                                f = 0.0f;
                                                matrix.preTranslate(fE4, 0.0f);
                                            }
                                            break;
                                        case -1721943861:
                                            size = size;
                                            i2 = i;
                                            if (!strNextKey2.equals("translateY")) {
                                                f = 0.0f;
                                            } else {
                                                if (map2.getType(strNextKey2) != ReadableType.String) {
                                                    dB2 = map2.getDouble(strNextKey2);
                                                } else {
                                                    String string3 = map2.getString(strNextKey2);
                                                    dB2 = string3 == null ? d : TransformHelper.b(string3, fA2);
                                                }
                                                float fE5 = ak4.E((float) dB2);
                                                f = 0.0f;
                                                matrix.preTranslate(0.0f, fE5);
                                            }
                                            break;
                                        case -925180581:
                                            size = size;
                                            i2 = i;
                                            if (strNextKey2.equals("rotate")) {
                                                matrix.preRotate((float) Math.toDegrees(TransformHelper.a(map2, strNextKey2)), fE2, fE);
                                            }
                                            f = 0.0f;
                                            break;
                                        case -908189618:
                                            size = size;
                                            i2 = i;
                                            if (strNextKey2.equals("scaleX")) {
                                                matrix.preScale((float) map2.getDouble(strNextKey2), 1.0f, fE2, fE);
                                            }
                                            f = 0.0f;
                                            break;
                                        case -908189617:
                                            size = size;
                                            i2 = i;
                                            if (strNextKey2.equals("scaleY")) {
                                                matrix.preScale(1.0f, (float) map2.getDouble(strNextKey2), fE2, fE);
                                            }
                                            f = 0.0f;
                                            break;
                                        case 109250890:
                                            size = size;
                                            i2 = i;
                                            if (strNextKey2.equals("scale")) {
                                                float f3 = (float) map2.getDouble(strNextKey2);
                                                matrix.preScale(f3, f3, fE2, fE);
                                            }
                                            f = 0.0f;
                                            break;
                                        case 109493390:
                                            size = size;
                                            i2 = i;
                                            f = 0.0f;
                                            if (strNextKey2.equals("skewX")) {
                                                matrix.preSkew((float) Math.tan(TransformHelper.a(map2, strNextKey2)), 0.0f, fE2, fE);
                                            }
                                            break;
                                        case 109493391:
                                            size = size;
                                            i2 = i;
                                            if (!strNextKey2.equals("skewY")) {
                                                f = 0.0f;
                                            } else {
                                                f = 0.0f;
                                                matrix.preSkew(0.0f, (float) Math.tan(TransformHelper.a(map2, strNextKey2)), fE2, fE);
                                            }
                                            break;
                                        case 1052832078:
                                            if (strNextKey2.equals("translate") && (array2 = map2.getArray(strNextKey2)) != null && array2.size() >= i3) {
                                                ReadableType type = array2.getType(0);
                                                ReadableType readableType = ReadableType.String;
                                                if (type != readableType) {
                                                    dB3 = array2.getDouble(0);
                                                } else {
                                                    String string4 = array2.getString(0);
                                                    if (string4 == null) {
                                                        size = size;
                                                        i = i;
                                                        d2 = d;
                                                    } else {
                                                        dB3 = TransformHelper.b(string4, fA);
                                                    }
                                                    i2 = i;
                                                    if (array2.size() > 1) {
                                                        if (array2.getType(1) != readableType) {
                                                            dB4 = array2.getDouble(1);
                                                        } else {
                                                            string = array2.getString(1);
                                                            if (string == null) {
                                                                dB4 = d;
                                                            } else {
                                                                dB4 = TransformHelper.b(string, fA2);
                                                            }
                                                        }
                                                        d3 = dB4;
                                                    } else {
                                                        d3 = d;
                                                    }
                                                    matrix.preTranslate(ak4.E((float) d2), ak4.E((float) d3));
                                                }
                                                d2 = dB3;
                                                i2 = i;
                                                if (array2.size() > 1) {
                                                    if (array2.getType(1) != readableType) {
                                                        dB4 = array2.getDouble(1);
                                                    } else {
                                                        string = array2.getString(1);
                                                        if (string == null) {
                                                            dB4 = d;
                                                        } else {
                                                            dB4 = TransformHelper.b(string, fA2);
                                                        }
                                                    }
                                                    d3 = dB4;
                                                } else {
                                                    d3 = d;
                                                }
                                                matrix.preTranslate(ak4.E((float) d2), ak4.E((float) d3));
                                            } else {
                                                size = size;
                                                i2 = i;
                                            }
                                            f = 0.0f;
                                            break;
                                        case 1384173151:
                                            if (strNextKey2.equals("rotateZ")) {
                                                size = size;
                                                i2 = i;
                                                matrix.preRotate((float) Math.toDegrees(TransformHelper.a(map2, strNextKey2)), fE2, fE);
                                            } else {
                                                size = size;
                                                i2 = i;
                                            }
                                            f = 0.0f;
                                            break;
                                        default:
                                            size = size;
                                            i2 = i;
                                            f = 0.0f;
                                            break;
                                    }
                                } else {
                                    size = size;
                                    i2 = i;
                                    f = 0.0f;
                                }
                            }
                            i = i2 + 1;
                            size = size;
                            f2 = f;
                            i3 = 1;
                        }
                        float f4 = f2;
                        t.setTranslationX(f4);
                        t.setTranslationY(f4);
                        t.setRotation(f4);
                        t.setRotationX(f4);
                        t.setRotationY(f4);
                        t.setScaleX(1.0f);
                        t.setScaleY(1.0f);
                        t.setCameraDistance(f4);
                        g5.m(t, matrix);
                        t.setTag(R.id.skew_animation_matrix, matrix);
                        return;
                    }
                }
            }
            d = 0.0d;
            if (z) {
                fA = ak4.A(t.getWidth());
                fA2 = ak4.A(t.getHeight());
                if (readableArray2 == null) {
                    fE2 = ak4.E(fA / 2.0f);
                    fE = ak4.E(fA2 / 2.0f);
                } else {
                    float fE6 = ak4.E(j93.S(readableArray2, 0, fA, fA / 2.0f));
                    fE = ak4.E(j93.S(readableArray2, 1, fA2, fA2 / 2.0f));
                    fE2 = fE6;
                }
                Matrix matrix2 = new Matrix();
                size = readableArray.size();
                i = 0;
                while (i < size) {
                    if (readableArray.getType(i) == ReadableType.Map) {
                        size = size;
                        i2 = i;
                        f = 0.0f;
                    } else {
                        size = size;
                        i2 = i;
                        f = 0.0f;
                    }
                    i = i2 + 1;
                    size = size;
                    f2 = f;
                    i3 = 1;
                }
                float f5 = f2;
                t.setTranslationX(f5);
                t.setTranslationY(f5);
                t.setRotation(f5);
                t.setRotationX(f5);
                t.setRotationY(f5);
                t.setScaleX(1.0f);
                t.setScaleY(1.0f);
                t.setCameraDistance(f5);
                g5.m(t, matrix2);
                t.setTag(R.id.skew_animation_matrix, matrix2);
                return;
            }
        }
        r34 r34Var = sMatrixDecompositionContext;
        double[] dArr = r34Var.a;
        double[] dArr2 = r34Var.d;
        double[] dArr3 = r34Var.b;
        double[] dArr4 = r34Var.e;
        uo4.f(dArr);
        uo4.f(dArr3);
        uo4.f(r34Var.c);
        uo4.f(dArr2);
        uo4.f(dArr4);
        double[] dArr5 = sTransformDecompositionArray;
        TransformHelper.c(readableArray, dArr5, ak4.A(t.getWidth()), ak4.A(t.getHeight()), readableArray2);
        vv.m(dArr5, r34Var);
        t.setTranslationX(ak4.E(sanitizeFloatPropertyValue((float) dArr2[0])));
        t.setTranslationY(ak4.E(sanitizeFloatPropertyValue((float) dArr2[1])));
        t.setRotation(sanitizeFloatPropertyValue((float) dArr4[2]));
        t.setRotationX(sanitizeFloatPropertyValue((float) dArr4[0]));
        t.setRotationY(sanitizeFloatPropertyValue((float) dArr4[1]));
        t.setScaleX(sanitizeFloatPropertyValue((float) dArr3[0]));
        t.setScaleY(sanitizeFloatPropertyValue((float) dArr3[1]));
        double[] dArr6 = r34Var.a;
        if (dArr6.length > 2) {
            float f6 = (float) dArr6[2];
            if (f6 == 0.0f) {
                f6 = 7.8125E-4f;
            }
            float f7 = (-1.0f) / f6;
            float f8 = sn2.n().density;
            t.setCameraDistance(sanitizeFloatPropertyValue(f8 * f8 * f7 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER));
        }
        clearSkewAnimationMatrixIfActive(t);
    }

    @ls5(defaultFloat = 0.0f, name = "translateX")
    @Deprecated
    public void setTranslateX(T t, float f) {
        t.setTranslationX(ak4.E(f));
    }

    @ls5(defaultFloat = 0.0f, name = "translateY")
    @Deprecated
    public void setTranslateY(T t, float f) {
        t.setTranslationY(ak4.E(f));
    }

    @ls5(name = "accessibilityState")
    public void setViewState(T t, ReadableMap readableMap) {
        if (readableMap == null) {
            resetDisabledFromAccessibilityState(t);
            return;
        }
        if (readableMap.hasKey(STATE_EXPANDED)) {
            t.setTag(R.id.accessibility_state_expanded, Boolean.valueOf(readableMap.getBoolean(STATE_EXPANDED)));
        }
        if (readableMap.hasKey("selected")) {
            boolean zIsSelected = t.isSelected();
            boolean z = readableMap.getBoolean("selected");
            t.setSelected(z);
            if (t.isAccessibilityFocused() && zIsSelected && !z) {
                t.announceForAccessibility(t.getContext().getString(R.string.state_unselected_description));
            }
        } else {
            t.setSelected(false);
        }
        t.setTag(R.id.accessibility_state, readableMap);
        if (!readableMap.hasKey("disabled") || readableMap.isNull("disabled")) {
            resetDisabledFromAccessibilityState(t);
        } else {
            boolean z2 = readableMap.getBoolean("disabled");
            t.setEnabled(!z2);
            t.setTag(R.id.accessibility_state_disabled, Boolean.valueOf(z2));
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (strNextKey.equals(STATE_BUSY) || strNextKey.equals(STATE_EXPANDED) || (strNextKey.equals(STATE_CHECKED) && readableMap.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(t);
                return;
            } else if (t.isAccessibilityFocused()) {
                t.sendAccessibilityEvent(1);
            }
        }
    }

    public void updateViewAccessibility(T t) {
        boolean zIsFocusable = t.isFocusable();
        int importantForAccessibility = t.getImportantForAccessibility();
        Map map = om5.u;
        if (nw7.f(t) != null) {
            return;
        }
        if (t.getTag(R.id.accessibility_role) == null && t.getTag(R.id.accessibility_state) == null && t.getTag(R.id.accessibility_actions) == null && t.getTag(R.id.react_test_id) == null && t.getTag(R.id.accessibility_collection_item) == null && t.getTag(R.id.accessibility_links) == null && t.getTag(R.id.role) == null) {
            return;
        }
        nw7.p(t, new om5(importantForAccessibility, t, zIsFocusable));
    }

    public BaseViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ls5(name = "onMoveShouldSetResponder")
    public void setMoveShouldSetResponder(T t, boolean z) {
    }

    @ls5(name = "onMoveShouldSetResponderCapture")
    public void setMoveShouldSetResponderCapture(T t, boolean z) {
    }

    @ls5(name = "onResponderEnd")
    public void setResponderEnd(T t, boolean z) {
    }

    @ls5(name = "onResponderGrant")
    public void setResponderGrant(T t, boolean z) {
    }

    @ls5(name = "onResponderMove")
    public void setResponderMove(T t, boolean z) {
    }

    @ls5(name = "onResponderReject")
    public void setResponderReject(T t, boolean z) {
    }

    @ls5(name = "onResponderRelease")
    public void setResponderRelease(T t, boolean z) {
    }

    @ls5(name = "onResponderStart")
    public void setResponderStart(T t, boolean z) {
    }

    @ls5(name = "onResponderTerminate")
    public void setResponderTerminate(T t, boolean z) {
    }

    @ls5(name = "onResponderTerminationRequest")
    public void setResponderTerminationRequest(T t, boolean z) {
    }

    @ls5(name = "onShouldBlockNativeResponder")
    public void setShouldBlockNativeResponder(T t, boolean z) {
    }

    @ls5(name = "onStartShouldSetResponder")
    public void setStartShouldSetResponder(T t, boolean z) {
    }

    @ls5(name = "onStartShouldSetResponderCapture")
    public void setStartShouldSetResponderCapture(T t, boolean z) {
    }

    @ls5(name = "onTouchCancel")
    public void setTouchCancel(T t, boolean z) {
    }

    @ls5(name = "onTouchEnd")
    public void setTouchEnd(T t, boolean z) {
    }

    @ls5(name = "onTouchMove")
    public void setTouchMove(T t, boolean z) {
    }

    @ls5(name = "onTouchStart")
    public void setTouchStart(T t, boolean z) {
    }

    @ls5(name = "zIndex")
    public void setZIndex(T t, float f) {
    }
}
