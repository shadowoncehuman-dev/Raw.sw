package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import com.razorpay.rn.RazorpayModuleImpl;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class om5 extends ly1 {
    public static final Map u = x14.U(new Pair[]{new Pair("activate", Integer.valueOf(p5.g.a())), new Pair("longpress", Integer.valueOf(p5.h.a())), new Pair("increment", Integer.valueOf(p5.i.a())), new Pair("decrement", Integer.valueOf(p5.j.a())), new Pair("expand", Integer.valueOf(p5.k.a())), new Pair("collapse", Integer.valueOf(p5.l.a()))});
    public static int v = 1056964608;
    public static final HashMap w = new HashMap();
    public final View q;
    public final nm5 r;
    public final HashMap s;
    public View t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om5(int i, View view, boolean z) {
        super(view);
        view.getClass();
        this.q = view;
        this.r = new nm5();
        this.s = new HashMap();
        view.setFocusable(z);
        view.setImportantForAccessibility(i);
    }

    @Override // defpackage.ly1, defpackage.f5
    public rr5 b(View view) {
        view.getClass();
        return null;
    }

    @Override // defpackage.f5
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        view.getClass();
        accessibilityEvent.getClass();
        super.c(view, accessibilityEvent);
        ReadableMap readableMap = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (readableMap != null && readableMap.hasKey("min") && readableMap.hasKey("now") && readableMap.hasKey("max")) {
            Dynamic dynamic = readableMap.getDynamic("min");
            Dynamic dynamic2 = readableMap.getDynamic("now");
            Dynamic dynamic3 = readableMap.getDynamic("max");
            ReadableType type = dynamic.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic2.getType() == readableType && dynamic3.getType() == readableType) {
                int iAsInt = dynamic.asInt();
                int iAsInt2 = dynamic2.asInt();
                int iAsInt3 = dynamic3.asInt();
                if (iAsInt3 <= iAsInt || iAsInt2 < iAsInt || iAsInt3 < iAsInt2) {
                    return;
                }
                accessibilityEvent.setItemCount(iAsInt3 - iAsInt);
                accessibilityEvent.setCurrentItemIndex(iAsInt2);
            }
        }
    }

    @Override // defpackage.ly1, defpackage.f5
    public void d(v5 v5Var, View view) {
        String string;
        int iIntValue;
        view.getClass();
        AccessibilityNodeInfo accessibilityNodeInfo = v5Var.a;
        super.d(v5Var, view);
        if (view.getTag(R.id.accessibility_state_expanded) != null) {
            Object tag = view.getTag(R.id.accessibility_state_expanded);
            tag.getClass();
            v5Var.a(((Boolean) tag).booleanValue() ? 524288 : 262144);
        }
        lm5.x.getClass();
        lm5 lm5VarN = de4.n(view);
        String str = (String) view.getTag(R.id.accessibility_hint);
        if (lm5VarN != null) {
            Context context = view.getContext();
            context.getClass();
            e74.A(v5Var, lm5VarN, context);
        }
        if (str != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                l5.q(accessibilityNodeInfo, str);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY", str);
            }
        }
        Object tag2 = view.getTag(R.id.labelled_by);
        if (tag2 != null) {
            View rootView = view.getRootView();
            rootView.getClass();
            View viewA = ho5.a(rootView, (String) tag2);
            this.t = viewA;
            if (viewA != null) {
                accessibilityNodeInfo.setLabeledBy(viewA);
            }
        }
        ReadableMap readableMap = (ReadableMap) view.getTag(R.id.accessibility_state);
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic = readableMap.getDynamic(strNextKey);
                if (t73.d(strNextKey, "selected") && dynamic.getType() == ReadableType.Boolean) {
                    accessibilityNodeInfo.setSelected(dynamic.asBoolean());
                } else if (t73.d(strNextKey, "disabled") && dynamic.getType() == ReadableType.Boolean) {
                    accessibilityNodeInfo.setEnabled(!dynamic.asBoolean());
                } else if (t73.d(strNextKey, "checked") && dynamic.getType() == ReadableType.Boolean) {
                    boolean zAsBoolean = dynamic.asBoolean();
                    accessibilityNodeInfo.setCheckable(true);
                    accessibilityNodeInfo.setChecked(zAsBoolean);
                }
            }
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(R.id.accessibility_actions);
        ReadableMap readableMap2 = (ReadableMap) view.getTag(R.id.accessibility_collection_item);
        if (readableMap2 != null) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(readableMap2.getInt("rowIndex"), readableMap2.getInt("rowSpan"), readableMap2.getInt("columnIndex"), readableMap2.getInt("columnSpan"), readableMap2.getBoolean("heading")));
        }
        if (readableArray != null) {
            int size = readableArray.size();
            for (int i = 0; i < size; i++) {
                ReadableMap map = readableArray.getMap(i);
                if (map == null || !map.hasKey(RazorpayModuleImpl.MAP_KEY_WALLET_NAME)) {
                    p70.s("Unknown accessibility action.");
                    return;
                }
                String string2 = map.getString(RazorpayModuleImpl.MAP_KEY_WALLET_NAME);
                if (map.hasKey("label")) {
                    string = map.getString("label");
                    sn2.c(string);
                } else {
                    string = "";
                }
                Integer num = (Integer) u.get(string2);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    HashMap map2 = w;
                    Object objValueOf = map2.get(string2);
                    if (objValueOf == null) {
                        int i2 = v;
                        v = i2 + 1;
                        objValueOf = Integer.valueOf(i2);
                        map2.put(string2, objValueOf);
                    }
                    iIntValue = ((Number) objValueOf).intValue();
                }
                this.s.put(Integer.valueOf(iIntValue), string2);
                v5Var.b(new p5(iIntValue, string));
            }
        }
        ReadableMap readableMap3 = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (readableMap3 != null && readableMap3.hasKey("min") && readableMap3.hasKey("now") && readableMap3.hasKey("max")) {
            Dynamic dynamic2 = readableMap3.getDynamic("min");
            Dynamic dynamic3 = readableMap3.getDynamic("now");
            Dynamic dynamic4 = readableMap3.getDynamic("max");
            ReadableType type = dynamic2.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic3.getType() == readableType && dynamic4.getType() == readableType) {
                int iAsInt = dynamic2.asInt();
                int iAsInt2 = dynamic3.asInt();
                int iAsInt3 = dynamic4.asInt();
                if (iAsInt3 > iAsInt && iAsInt2 >= iAsInt && iAsInt3 >= iAsInt2) {
                    accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, iAsInt, iAsInt3, iAsInt2));
                }
            }
        }
        String str2 = (String) view.getTag(R.id.react_test_id);
        if (str2 != null) {
            accessibilityNodeInfo.setViewIdResourceName(str2);
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        boolean z = contentDescription == null || contentDescription.length() == 0;
        CharSequence charSequenceG = v5Var.g();
        boolean z2 = z && (charSequenceG == null || charSequenceG.length() == 0);
        boolean z3 = (readableArray == null && readableMap == null && tag2 == null && lm5VarN == null) ? false : true;
        if (z2 && z3) {
            v5Var.l(e74.q(v5Var, view));
        }
    }

    @Override // defpackage.f5
    public boolean g(View view, int i, Bundle bundle) {
        view.getClass();
        if (i == 524288) {
            view.setTag(R.id.accessibility_state_expanded, Boolean.FALSE);
        }
        if (i == 262144) {
            view.setTag(R.id.accessibility_state_expanded, Boolean.TRUE);
        }
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.s;
        if (!map.containsKey(numValueOf)) {
            return super.g(view, i, bundle);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("actionName", (String) map.get(Integer.valueOf(i)));
        Context context = view.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        if (reactContext.hasActiveReactInstance()) {
            int id = view.getId();
            int iR = t73.r(reactContext);
            UIManager uIManagerT = t73.t(reactContext);
            if (uIManagerT != null) {
                uIManagerT.getEventDispatcher().e(new km5(writableMapCreateMap, iR, id));
            }
        } else {
            ReactSoftExceptionLogger.logSoftException("ReactAccessibilityDelegate", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
        }
        lm5 lm5Var = (lm5) view.getTag(R.id.accessibility_role);
        ReadableMap readableMap = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (lm5Var != lm5.D || (i != p5.i.a() && i != p5.j.a())) {
            return true;
        }
        if (readableMap != null && !readableMap.hasKey("text")) {
            nm5 nm5Var = this.r;
            if (nm5Var.hasMessages(1, view)) {
                nm5Var.removeMessages(1, view);
            }
            Message messageObtainMessage = nm5Var.obtainMessage(1, view);
            messageObtainMessage.getClass();
            nm5Var.sendMessageDelayed(messageObtainMessage, 200L);
        }
        return super.g(view, i, bundle);
    }

    @Override // defpackage.ly1
    public int n(float f, float f2) {
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.ly1
    public boolean s(int i, int i2) {
        return false;
    }

    @Override // defpackage.ly1
    public void u(int i, v5 v5Var) {
        v5Var.l("");
        v5Var.i(new Rect(0, 0, 1, 1));
    }

    public final ky1 y(View view) {
        view.getClass();
        return (ky1) super.b(view);
    }

    @Override // defpackage.ly1
    public void o(ArrayList arrayList) {
    }
}
