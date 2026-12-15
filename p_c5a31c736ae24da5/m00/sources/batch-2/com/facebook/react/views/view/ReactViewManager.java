package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import defpackage.cw;
import defpackage.dw;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010%\n\u0002\b\u0012\b\u0017\u0018\u0000 o2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001pB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0016\u0010\u0010J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0019\u0010\u0014J!\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001b\u0010\u0014J!\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001c\u0010\u0014J!\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001e\u0010\u0014J!\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0007" +
    "\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001f\u0010\u0014J!\u0010!\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b!\u0010\u0014J!\u0010\"\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\"\u0010\u0014J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b'\u0010&J\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b(\u0010&J\u001f\u0010)\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b)\u0010&J\u001f\u0010*\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b*\u0010&J'\u0010.\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#2\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b.\u0010/J'\u0010.\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#2\u0006\u00101\u001a\u000200H\u0017¢\u0006\u0004\b.\u00102J!\u00105\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u000103H\u0017¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u00107\u001a\u00020,H\u0017¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u000103H\u0017¢\u0006\u0004\b;\u00106J!\u0010>\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010<H\u0017¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010<H\u0017¢\u0006\u0004\bA\u0010?J\u001f\u0010C\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\rH\u0017¢" +
    "\u0006\u0004\bC\u0010\u0010J'\u0010E\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#2\u0006\u0010D\u001a\u000200H\u0017¢\u0006\u0004\bE\u00102J)\u0010G\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010+\u001a\u00020#2\b\u0010F\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\bG\u0010HJ\u001f\u0010J\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\rH\u0017¢\u0006\u0004\bJ\u0010\u0010J\u001f\u0010L\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\rH\u0017¢\u0006\u0004\bL\u0010\u0010J\u001f\u0010N\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\rH\u0017¢\u0006\u0004\bN\u0010\u0010J!\u0010P\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010O\u001a\u0004\u0018\u000103H\u0017¢\u0006\u0004\bP\u00106J\u001f\u0010R\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010Q\u001a\u000203H\u0017¢\u0006\u0004\bR\u00106J\u001f\u0010T\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010S\u001a\u000200H\u0016¢\u0006\u0004\bT\u0010UJ+\u0010X\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010V\u001a\u0004\u0018\u00010\u00112\b\u0010W\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u000203H\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020\u0005H\u0016¢\u0006\u0004\b]\u0010^J\u001b\u0010`\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020#0_H\u0016¢\u0006\u0004\b`\u0010aJ)\u0010e\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u00022\u0006\u0010c\u001a\u00020#2\b\u0010d\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\be\u0010fJ)\u0010e\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u00022\u0006\u0010c\u001a\u0002032\b\u0010d\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\be\u0010gJ\u001b\u0010i\u001a\u00020#*\u00020<2\u0006\u0010h\u001a\u000203H\u0002¢\u0006\u0004\bi\u0010jJ!\u0010k\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u00022\b\u0010d\u001a\u0004\u0018\u00010\u0011H" +
    "\u0002¢\u0006\u0004\bk\u0010\u0014J!\u0010l\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u00022\b\u0010d\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bl\u0010\u0014J\u0017\u0010m\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u0002H\u0002¢\u0006\u0004\bm\u0010\fJ\u0017\u0010n\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u0002H\u0002¢\u0006\u0004\bn\u0010\f¨\u0006q"}, d2 = {"Lcom/facebook/react/views/view/ReactViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Luu5;", "<init>", "()V", "Lz97;", "reactContext", "view", "prepareToRecycleView", "(Lz97;Luu5;)Luu5;", "", "onDropViewInstance", "(Luu5;)V", "", "accessible", "setAccessible", "(Luu5;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "nativeIds", "setAccessibilityOrder", "(Luu5;Lcom/facebook/react/bridge/ReadableArray;)V", "hasTVPreferredFocus", "setTVPreferredFocus", "backgroundImage", "setBackgroundImage", "setExperimentalBackgroundImage", "backgroundSize", "setBackgroundSize", "setExperimentalBackgroundSize", "backgroundPosition", "setBackgroundPosition", "setExperimentalBackgroundPosition", "backgroundRepeat", "setBackgroundRepeat", "setExperimentalBackgroundRepeat", "", "viewId", "nextFocusDown", "(Luu5;I)V", "nextFocusForward", "nextFocusLeft", "nextFocusRight", "nextFocusUp", "index", "Lcom/facebook/react/bridge/Dynamic;", "rawBorderRadius", "setBorderRadius", "(Luu5;ILcom/facebook/react/bridge/Dynamic;)V", "", "borderRadius", "(Luu5;IF)V", "", "borderStyle", "setBorderStyle", "(Luu5;Ljava/lang/String;)V", "hitSlop", "setHitSlop", "(Luu5;Lcom/facebook/react/bridge/Dynamic;)V", "pointerEventsStr", "setPointerEvents", "Lcom/facebook/react/bridge/ReadableMap;", "background", "setNativeBackground", "(Luu5;Lcom/facebook/react/bridge/ReadableMap;)V", "foreground", "setNativeForeground", "needsOffscreenAlphaCompositing", "setNeedsOffscreenAlphaCompositing", "width", "setBorderWidth", "color", "setBorderColor", "(Luu5;ILjava/lang/Integer;)V", "collapsable", "setCollapsable", "collapsableChildren", "setCollapsableChildren", "focusable",
    "setFocusable", "overflow", "setOverflow", "backfaceVisibility", "setBackfaceVisibility", "opacity", "setOpacity", "(Luu5;F)V", "transforms", "transformOrigin", "setTransformProperty", "(Luu5;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lz97;)Luu5;", "", "getCommandsMap", "()Ljava/util/Map;", "root", "commandId", "args", "receiveCommand", "(Luu5;ILcom/facebook/react/bridge/ReadableArray;)V", "(Luu5;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "key", "px", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I", "handleSetPressed", "handleHotspotUpdate", "handleFocus", "handleBlur", "Companion", "vu5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReactViewManager extends ReactClippingViewManager<uu5> {
    private static final int CMD_HOTSPOT_UPDATE = 1;
    private static final int CMD_SET_PRESSED = 2;
    private static final String HOTSPOT_UPDATE_KEY = "hotspotUpdate";
    public static final String REACT_CLASS = "RCTView";
    public static final vu5 Companion = new vu5();
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5, 9, 10, 11};

    public ReactViewManager() {
        if (ak4.c.enableViewRecyclingForView() && getClass().equals(ReactViewManager.class)) {
            setupViewRecycling();
        }
    }

    private final void handleBlur(uu5 root) {
        if (ak4.c.enableImperativeFocus()) {
            root.clearFocusFromJS$ReactAndroid();
        }
    }

    private final void handleFocus(uu5 root) {
        if (ak4.c.enableImperativeFocus()) {
            root.requestFocusFromJS$ReactAndroid();
        }
    }

    private final void handleHotspotUpdate(uu5 root, ReadableArray args) {
        if (args == null || args.size() != 2) {
            jf4.p("Illegal number of arguments for 'updateHotspot' command");
        } else {
            root.drawableHotspotChanged(ak4.E((float) args.getDouble(0)), ak4.E((float) args.getDouble(1)));
        }
    }

    private final void handleSetPressed(uu5 root, ReadableArray args) {
        if (args == null || args.size() != 1) {
            jf4.p("Illegal number of arguments for 'setPressed' command");
        } else {
            root.setPressed(args.getBoolean(0));
        }
    }

    private final int px(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return (int) ak4.E((float) readableMap.getDouble(str));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFocusable$lambda$3(uu5 uu5Var, View view) {
        Context context = uu5Var.getContext();
        context.getClass();
        t73.n((ReactContext) context).e(new c77(t73.r(uu5Var.getContext()), uu5Var.getId(), 1));
    }

    @Override // 
    public uu5 createViewInstance(z97 context) {
        context.getClass();
        return new uu5(context);
    }

    public Map<String, Integer> getCommandsMap() {
        return x14.V(new Pair[]{new Pair(HOTSPOT_UPDATE_KEY, 1), new Pair("setPressed", 2)});
    }

    public String getName() {
        return REACT_CLASS;
    }

    @ls5(defaultInt = -1, name = "nextFocusDown")
    public void nextFocusDown(uu5 view, int viewId) {
        view.getClass();
        view.setNextFocusDownId(viewId);
    }

    @ls5(defaultInt = -1, name = "nextFocusForward")
    public void nextFocusForward(uu5 view, int viewId) {
        view.getClass();
        view.setNextFocusForwardId(viewId);
    }

    @ls5(defaultInt = -1, name = "nextFocusLeft")
    public void nextFocusLeft(uu5 view, int viewId) {
        view.getClass();
        view.setNextFocusLeftId(viewId);
    }

    @ls5(defaultInt = -1, name = "nextFocusRight")
    public void nextFocusRight(uu5 view, int viewId) {
        view.getClass();
        view.setNextFocusRightId(viewId);
    }

    @ls5(defaultInt = -1, name = "nextFocusUp")
    public void nextFocusUp(uu5 view, int viewId) {
        view.getClass();
        view.setNextFocusUpId(viewId);
    }

    @Override // 
    public void onDropViewInstance(uu5 view) {
        view.getClass();
        super.onDropViewInstance((View) view);
        view.cleanUpAxOrderListener();
    }

    public uu5 prepareToRecycleView(z97 reactContext, uu5 view) {
        reactContext.getClass();
        view.getClass();
        view.setRemoveClippedSubviews(false);
        uu5 uu5Var = (uu5) super.prepareToRecycleView(reactContext, (View) view);
        if (uu5Var != null) {
            uu5Var.recycleView$ReactAndroid();
        }
        return uu5Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void receiveCommand(uu5 root, String commandId, ReadableArray args) {
        root.getClass();
        commandId.getClass();
        switch (commandId.hashCode()) {
            case -1639565984:
                if (commandId.equals("setPressed")) {
                    handleSetPressed(root, args);
                    break;
                }
                break;
            case -399823752:
                if (commandId.equals(HOTSPOT_UPDATE_KEY)) {
                    handleHotspotUpdate(root, args);
                    break;
                }
                break;
            case 3027047:
                if (commandId.equals("blur")) {
                    handleBlur(root);
                    break;
                }
                break;
            case 97604824:
                if (commandId.equals("focus")) {
                    handleFocus(root);
                    break;
                }
                break;
        }
    }

    @ls5(name = "experimental_accessibilityOrder")
    public void setAccessibilityOrder(uu5 view, ReadableArray nativeIds) {
        view.getClass();
        if (ak4.c.enableAccessibilityOrder()) {
            int childCount = view.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = view.getChildAt(i);
                childAt.getClass();
                zj4.k(childAt);
            }
            if (nativeIds == null) {
                view.setAxOrderList(null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = nativeIds.size();
            for (int i2 = 0; i2 < size; i2++) {
                String string = nativeIds.getString(i2);
                if (string != null) {
                    arrayList.add(string);
                }
            }
            view.setAxOrderList(arrayList);
        }
    }

    @ls5(name = "accessible")
    public void setAccessible(uu5 view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @ls5(name = "backfaceVisibility")
    public void setBackfaceVisibility(uu5 view, String backfaceVisibility) {
        view.getClass();
        backfaceVisibility.getClass();
        view.setBackfaceVisibility(backfaceVisibility);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b */
    /* JADX WARN: Code duplicated, block: B:119:0x01da */
    /* JADX WARN: Code duplicated, block: B:192:0x0111 */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:46:0x00bb */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:63:0x0100 */
    /* JADX WARN: Code duplicated, block: B:66:0x0114 */
    /* JADX WARN: Code duplicated, block: B:70:0x0122 */
    /* JADX WARN: Code duplicated, block: B:86:0x015b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24, types: [int] */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [com.facebook.react.bridge.ReadableArray] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20, types: [int] */
    /* JADX WARN: Type inference failed for: r9v25 */
    @ls5(customType = "BackgroundImage", name = "backgroundImage")
    public void setBackgroundImage(uu5 view, ReadableArray backgroundImage) {
        fp2 fk6Var;
        xv xvVar;
        nl5 nl5Var;
        Object ll5Var;
        r57 r57Var;
        ArrayList arrayList;
        boolean z;
        pq3 pq3VarR;
        pq3 pq3VarR2;
        pq3 pq3VarR3;
        pq3 pq3VarR4;
        ml5 ml5Var;
        ReadableMap map;
        String string;
        Object rr3Var;
        ArrayList arrayList2;
        ?? array;
        int size;
        ?? r9;
        ReadableMap map2;
        Integer color;
        sr3 sr3Var;
        ReadableArray readableArray = backgroundImage;
        view.getClass();
        if (readableArray == null || readableArray.size() <= 0) {
            wv wvVarN = qx4.n(view);
            if (t73.d(wvVarN.h, null)) {
                return;
            }
            wvVarN.h = null;
            wvVarN.invalidateSelf();
            return;
        }
        ArrayList arrayList3 = new ArrayList(readableArray.size());
        int size2 = readableArray.size();
        boolean z2 = false;
        int i = 0;
        while (i < size2) {
            ReadableMap map3 = readableArray.getMap(i);
            Context context = view.getContext();
            context.getClass();
            if (map3 != null) {
                if (map3.hasKey("type") && map3.getType("type") == ReadableType.String) {
                    String string2 = map3.getString("type");
                    if (t73.d(string2, "linear-gradient")) {
                        ReadableMap readableMap = map3.hasKey("direction") ? map3 : null;
                        if (readableMap == null) {
                            rr3Var = null;
                            if (!map3.hasKey("colorStops")) {
                                map3 = null;
                            }
                            if (map3 != null) {
                                array = map3.getArray("colorStops");
                                if (array == 0) {
                                    arrayList2 = new ArrayList(array.size());
                                    size = array.size();
                                    for (r9 = z2; r9 < size; r9++) {
                                        map2 = array.getMap(r9);
                                        if (map2 != null) {
                                            if (map2.hasKey("color") || map2.isNull("color")) {
                                                color = null;
                                            } else {
                                                color = map2.getType("color") == ReadableType.Map ? ColorPropConverter.getColor(map2.getMap("color"), context) : Integer.valueOf(map2.getInt("color"));
                                            }
                                            arrayList2.add(new zl0(color, o71.r(map2.getDynamic("position"), z2)));
                                        }
                                    }
                                }
                            } else {
                                arrayList2 = null;
                            }
                            if (rr3Var == null && arrayList2 != null) {
                                fk6Var = new be1(rr3Var, 20, arrayList2);
                            }
                        } else {
                            ReadableMap map4 = readableMap.getMap("direction");
                            if (map4 != null) {
                                String string3 = map4.getString("type");
                                if (t73.d(string3, "angle")) {
                                    rr3Var = new qr3(map4.getDouble("value"));
                                } else if (t73.d(string3, "keyword")) {
                                    String string4 = map4.getString("value");
                                    sr3.y.getClass();
                                    sr3[] sr3VarArrValues = sr3.values();
                                    int length = sr3VarArrValues.length;
                                    ?? r14 = z2;
                                    while (true) {
                                        if (r14 >= length) {
                                            sr3Var = null;
                                            break;
                                        }
                                        sr3Var = sr3VarArrValues[r14];
                                        if (sr3Var.x.equals(string4)) {
                                            break;
                                        } else {
                                            r14++;
                                        }
                                    }
                                    if (sr3Var != null) {
                                        rr3Var = new rr3(sr3Var);
                                    } else {
                                        rr3Var = null;
                                    }
                                } else {
                                    rr3Var = null;
                                }
                                if (!map3.hasKey("colorStops")) {
                                    map3 = null;
                                }
                                if (map3 != null) {
                                    array = map3.getArray("colorStops");
                                    if (array == 0) {
                                        arrayList2 = new ArrayList(array.size());
                                        size = array.size();
                                        while (r9 < size) {
                                            map2 = array.getMap(r9);
                                            if (map2 != null) {
                                                if (map2.hasKey("color")) {
                                                    color = null;
                                                } else {
                                                    color = null;
                                                }
                                                arrayList2.add(new zl0(color, o71.r(map2.getDynamic("position"), z2)));
                                            }
                                        }
                                    }
                                } else {
                                    arrayList2 = null;
                                }
                                if (rr3Var == null) {
                                }
                            }
                        }
                        fk6Var = null;
                    } else if (t73.d(string2, "radial-gradient")) {
                        ReadableMap readableMap2 = map3.hasKey("shape") ? map3 : null;
                        if (readableMap2 == null || (string = readableMap2.getString("shape")) == null) {
                            nl5Var = null;
                        } else {
                            nl5.x.getClass();
                            if (string.equals("circle")) {
                                nl5Var = nl5.y;
                            } else if (string.equals("ellipse")) {
                                nl5Var = nl5.z;
                            } else {
                                nl5Var = null;
                            }
                        }
                        ReadableMap readableMap3 = map3.hasKey("size") ? map3 : null;
                        if (readableMap3 != null) {
                            int i2 = jl5.a[readableMap3.getType("size").ordinal()];
                            if (i2 == 1) {
                                String string5 = readableMap3.getString("size");
                                ml5.y.getClass();
                                ml5[] ml5VarArrValues = ml5.values();
                                int length2 = ml5VarArrValues.length;
                                ?? r15 = z2;
                                while (true) {
                                    if (r15 >= length2) {
                                        ml5Var = null;
                                        break;
                                    }
                                    ml5Var = ml5VarArrValues[r15];
                                    if (ml5Var.x.equals(string5)) {
                                        break;
                                    } else {
                                        r15++;
                                    }
                                }
                                if (ml5Var != null) {
                                    ll5Var = new ll5(ml5Var);
                                } else {
                                    ll5Var = null;
                                }
                            } else if (i2 == 2 && (map = readableMap3.getMap("size")) != null) {
                                if (!map.hasKey("x") || !map.hasKey("y")) {
                                    map = null;
                                }
                                if (map != null) {
                                    pq3 pq3VarR5 = o71.r(map.getDynamic("x"), z2);
                                    pq3 pq3VarR6 = o71.r(map.getDynamic("y"), z2);
                                    if (pq3VarR5 == null || pq3VarR6 == null) {
                                        ll5Var = null;
                                    } else {
                                        ll5Var = new kl5(pq3VarR5, pq3VarR6);
                                    }
                                } else {
                                    ll5Var = null;
                                }
                            } else {
                                ll5Var = null;
                            }
                        } else {
                            ll5Var = null;
                        }
                        ReadableMap readableMap4 = map3.hasKey("position") ? map3 : null;
                        if (readableMap4 != null) {
                            ReadableMap map5 = readableMap4.getMap("position");
                            if (map5 != null) {
                                if (map5.hasKey("top")) {
                                    z = false;
                                    pq3VarR2 = o71.r(map5.getDynamic("top"), false);
                                    pq3VarR = null;
                                } else {
                                    z = false;
                                    if (map5.hasKey("bottom")) {
                                        pq3VarR = o71.r(map5.getDynamic("bottom"), false);
                                        pq3VarR2 = null;
                                    }
                                }
                                if (map5.hasKey("left")) {
                                    pq3VarR4 = o71.r(map5.getDynamic("left"), z);
                                    pq3VarR3 = null;
                                } else if (map5.hasKey("right")) {
                                    pq3VarR3 = o71.r(map5.getDynamic("right"), z);
                                    pq3VarR4 = null;
                                }
                                r57Var = new r57(pq3VarR2, pq3VarR4, pq3VarR3, pq3VarR, 17);
                            }
                            fk6Var = null;
                        } else {
                            r57Var = null;
                        }
                        if (!map3.hasKey("colorStops")) {
                            map3 = null;
                        }
                        if (map3 != null) {
                            ReadableArray array2 = map3.getArray("colorStops");
                            if (array2 == null) {
                                fk6Var = null;
                            } else {
                                arrayList = new ArrayList(array2.size());
                                int size3 = array2.size();
                                for (int i3 = 0; i3 < size3; i3++) {
                                    ReadableMap map6 = array2.getMap(i3);
                                    if (map6 != null) {
                                        arrayList.add(new zl0((!map6.hasKey("color") || map6.isNull("color")) ? null : map6.getType("color") == ReadableType.Map ? ColorPropConverter.getColor(map6.getMap("color"), context) : Integer.valueOf(map6.getInt("color")), o71.r(map6.getDynamic("position"), false)));
                                    }
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        if (nl5Var == null || ll5Var == null || r57Var == null || arrayList == null) {
                            fk6Var = null;
                        } else {
                            fk6Var = new fk6(nl5Var, ll5Var, r57Var, arrayList);
                        }
                    } else {
                        fk6Var = null;
                    }
                } else {
                    fk6Var = null;
                }
                if (fk6Var == null) {
                    xvVar = null;
                } else {
                    xvVar = new xv();
                    xvVar.a = fk6Var;
                }
            } else {
                xvVar = null;
            }
            if (xvVar != null) {
                arrayList3.add(xvVar);
            }
            i++;
            readableArray = backgroundImage;
            z2 = false;
        }
        wv wvVarN2 = qx4.n(view);
        if (t73.d(wvVarN2.h, arrayList3)) {
            return;
        }
        wvVarN2.h = arrayList3;
        wvVarN2.invalidateSelf();
    }

    @ls5(customType = "BackgroundPosition", name = "backgroundPosition")
    public void setBackgroundPosition(uu5 view, ReadableArray backgroundPosition) {
        view.getClass();
        if (backgroundPosition == null || backgroundPosition.size() <= 0) {
            wv wvVarN = qx4.n(view);
            if (t73.d(wvVarN.j, null)) {
                return;
            }
            wvVarN.j = null;
            wvVarN.invalidateSelf();
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundPosition.size());
        int size = backgroundPosition.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = backgroundPosition.getMap(i);
            yv yvVar = map == null ? null : new yv((!map.hasKey("top") || map.getType("top") == ReadableType.Null) ? null : o71.r(map.getDynamic("top"), true), (!map.hasKey("left") || map.getType("left") == ReadableType.Null) ? null : o71.r(map.getDynamic("left"), true), (!map.hasKey("right") || map.getType("right") == ReadableType.Null) ? null : o71.r(map.getDynamic("right"), true), (!map.hasKey("bottom") || map.getType("bottom") == ReadableType.Null) ? null : o71.r(map.getDynamic("bottom"), true));
            if (yvVar != null) {
                arrayList.add(yvVar);
            }
        }
        ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
        wv wvVarN2 = qx4.n(view);
        if (t73.d(wvVarN2.j, arrayList2)) {
            return;
        }
        wvVarN2.j = arrayList2;
        wvVarN2.invalidateSelf();
    }

    @ls5(customType = "BackgroundRepeat", name = "backgroundRepeat")
    public void setBackgroundRepeat(uu5 view, ReadableArray backgroundRepeat) {
        zv zvVar;
        view.getClass();
        if (backgroundRepeat == null || backgroundRepeat.size() <= 0) {
            wv wvVarN = qx4.n(view);
            if (t73.d(wvVarN.k, null)) {
                return;
            }
            wvVarN.k = null;
            wvVarN.invalidateSelf();
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundRepeat.size());
        int size = backgroundRepeat.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = backgroundRepeat.getMap(i);
            if (map == null) {
                zvVar = null;
            } else {
                aw awVarW = ak4.w(map, "x");
                aw awVar = aw.x;
                if (awVarW == null) {
                    awVarW = awVar;
                }
                aw awVarW2 = ak4.w(map, "y");
                if (awVarW2 != null) {
                    awVar = awVarW2;
                }
                zvVar = new zv(awVarW, awVar);
            }
            if (zvVar != null) {
                arrayList.add(zvVar);
            }
        }
        ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
        wv wvVarN2 = qx4.n(view);
        if (t73.d(wvVarN2.k, arrayList2)) {
            return;
        }
        wvVarN2.k = arrayList2;
        wvVarN2.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023 */
    /* JADX WARN: Code duplicated, block: B:23:0x0061 */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7 */
    @ls5(customType = "BackgroundSize", name = "backgroundSize")
    public void setBackgroundSize(uu5 view, ReadableArray backgroundSize) {
        ReadableMap readableMapAsMap;
        pq3 pq3VarR;
        pq3 pq3VarR2;
        cw cwVar;
        view.getClass();
        if (backgroundSize == null || backgroundSize.size() <= 0) {
            wv wvVarN = qx4.n(view);
            if (t73.d(wvVarN.i, null)) {
                return;
            }
            wvVarN.i = null;
            wvVarN.invalidateSelf();
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundSize.size());
        int size = backgroundSize.size();
        for (int i = 0; i < size; i++) {
            Dynamic dynamic = backgroundSize.getDynamic(i);
            if (dynamic == null) {
                cwVar = null;
            } else if (bw.a[dynamic.getType().ordinal()] != 1 || (readableMapAsMap = dynamic.asMap()) == null) {
                cwVar = null;
            } else {
                if (!readableMapAsMap.hasKey("x") || readableMapAsMap.getType("x") == ReadableType.Null) {
                    pq3VarR = null;
                } else {
                    int i2 = dw.a[readableMapAsMap.getType("x").ordinal()];
                    if (i2 == 1) {
                        pq3VarR = o71.r(readableMapAsMap.getDynamic("x"), false);
                    } else if (i2 != 2) {
                        pq3VarR = null;
                    } else {
                        String string = readableMapAsMap.getString("x");
                        if (t73.d(string, "auto") || string == null || !u17.a0(string, "%", false)) {
                            pq3VarR = null;
                        } else {
                            pq3VarR = o71.r(readableMapAsMap.getDynamic("x"), false);
                        }
                    }
                }
                if (!readableMapAsMap.hasKey("y") || readableMapAsMap.getType("y") == ReadableType.Null) {
                    pq3VarR2 = null;
                } else {
                    int i3 = dw.a[readableMapAsMap.getType("y").ordinal()];
                    if (i3 == 1) {
                        pq3VarR2 = o71.r(readableMapAsMap.getDynamic("y"), false);
                    } else if (i3 != 2) {
                        pq3VarR2 = null;
                    } else {
                        String string2 = readableMapAsMap.getString("y");
                        if (t73.d(string2, "auto") || string2 == null || !u17.a0(string2, "%", false)) {
                            pq3VarR2 = null;
                        } else {
                            pq3VarR2 = o71.r(readableMapAsMap.getDynamic("y"), false);
                        }
                    }
                }
                cwVar = new cw(new s58(pq3VarR, 5, pq3VarR2));
            }
            if (cwVar != null) {
                arrayList.add(cwVar);
            }
        }
        ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
        wv wvVarN2 = qx4.n(view);
        if (t73.d(wvVarN2.i, arrayList2)) {
            return;
        }
        wvVarN2.i = arrayList2;
        wvVarN2.invalidateSelf();
    }

    @ms5(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public void setBorderColor(uu5 view, int index, Integer color) {
        view.getClass();
        int i = SPACING_TYPES[index];
        zx3.x.getClass();
        qx4.M(view, lp1.o(i), color);
    }

    @ms5(names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius", "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"})
    public void setBorderRadius(uu5 view, int index, Dynamic rawBorderRadius) {
        view.getClass();
        rawBorderRadius.getClass();
        qx4.N(view, r30.values()[index], o71.r(rawBorderRadius, false));
    }

    @ls5(name = "borderStyle")
    public void setBorderStyle(uu5 view, String borderStyle) {
        t30 t30VarL;
        view.getClass();
        if (borderStyle == null) {
            t30VarL = null;
        } else {
            t30.x.getClass();
            t30VarL = pr2.l(borderStyle);
        }
        qx4.O(view, t30VarL);
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public void setBorderWidth(uu5 view, int index, float width) {
        view.getClass();
        qx4.P(view, zx3.values()[index], Float.valueOf(width));
    }

    @ls5(name = "collapsable")
    public void setCollapsable(uu5 view, boolean collapsable) {
        view.getClass();
    }

    @ls5(name = "collapsableChildren")
    public void setCollapsableChildren(uu5 view, boolean collapsableChildren) {
        view.getClass();
    }

    @ls5(customType = "BackgroundImage", name = "experimental_backgroundImage")
    public void setExperimentalBackgroundImage(uu5 view, ReadableArray backgroundImage) {
        view.getClass();
        setBackgroundImage(view, backgroundImage);
    }

    @ls5(customType = "BackgroundPosition", name = "experimental_backgroundPosition")
    public void setExperimentalBackgroundPosition(uu5 view, ReadableArray backgroundPosition) {
        view.getClass();
        setBackgroundPosition(view, backgroundPosition);
    }

    @ls5(customType = "BackgroundRepeat", name = "experimental_backgroundRepeat")
    public void setExperimentalBackgroundRepeat(uu5 view, ReadableArray backgroundRepeat) {
        view.getClass();
        setBackgroundRepeat(view, backgroundRepeat);
    }

    @ls5(customType = "BackgroundSize", name = "experimental_backgroundSize")
    public void setExperimentalBackgroundSize(uu5 view, ReadableArray backgroundSize) {
        view.getClass();
        setBackgroundSize(view, backgroundSize);
    }

    @ls5(name = "focusable")
    public void setFocusable(uu5 view, boolean focusable) {
        view.getClass();
        if (focusable) {
            view.setOnClickListener(new pi0(12, view));
            view.setFocusable(true);
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    @ls5(name = "hitSlop")
    public void setHitSlop(uu5 view, Dynamic hitSlop) {
        view.getClass();
        hitSlop.getClass();
        int i = wu5.a[hitSlop.getType().ordinal()];
        if (i == 1) {
            ReadableMap readableMapAsMap = hitSlop.asMap();
            if (readableMapAsMap == null) {
                view.setHitSlopRect(null);
                return;
            } else {
                view.setHitSlopRect(new Rect(px(readableMapAsMap, "left"), px(readableMapAsMap, "top"), px(readableMapAsMap, "right"), px(readableMapAsMap, "bottom")));
                return;
            }
        }
        if (i == 2) {
            int iE = (int) ak4.E((float) hitSlop.asDouble());
            view.setHitSlopRect(new Rect(iE, iE, iE, iE));
        } else {
            if (i == 3) {
                view.setHitSlopRect(null);
                return;
            }
            g12.s("ReactNative", "Invalid type for 'hitSlop' value " + hitSlop.getType());
            view.setHitSlopRect(null);
        }
    }

    @ls5(name = "nativeBackgroundAndroid")
    public void setNativeBackground(uu5 view, ReadableMap background) {
        view.getClass();
        view.applyNativeBackground$ReactAndroid(background);
    }

    @ls5(name = "nativeForegroundAndroid")
    public void setNativeForeground(uu5 view, ReadableMap foreground) {
        view.getClass();
        view.applyNativeForeground$ReactAndroid(foreground);
    }

    @ls5(name = "needsOffscreenAlphaCompositing")
    public void setNeedsOffscreenAlphaCompositing(uu5 view, boolean needsOffscreenAlphaCompositing) {
        view.getClass();
        view.setNeedsOffscreenAlphaCompositing(needsOffscreenAlphaCompositing);
    }

    public void setOpacity(uu5 view, float opacity) {
        view.getClass();
        view.setOpacityIfPossible(opacity);
    }

    @ls5(name = "overflow")
    public void setOverflow(uu5 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @ls5(name = "pointerEvents")
    public void setPointerEvents(uu5 view, String pointerEventsStr) {
        view.getClass();
        z75.x.getClass();
        view.setPointerEvents(yk4.h(pointerEventsStr));
    }

    @ls5(name = "hasTVPreferredFocus")
    public void setTVPreferredFocus(uu5 view, boolean hasTVPreferredFocus) {
        view.getClass();
        if (hasTVPreferredFocus) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
    }

    public void setTransformProperty(uu5 view, ReadableArray transforms, ReadableArray transformOrigin) {
        view.getClass();
        super.setTransformProperty((View) view, transforms, transformOrigin);
        view.setBackfaceVisibilityDependantOpacity();
    }

    public void setBorderRadius(uu5 view, int index, float borderRadius) {
        view.getClass();
        setBorderRadius(view, index, new DynamicFromObject(Float.valueOf(borderRadius)));
    }

    public void receiveCommand(uu5 root, int commandId, ReadableArray args) {
        root.getClass();
        if (commandId == 1) {
            handleHotspotUpdate(root, args);
        } else {
            if (commandId != 2) {
                return;
            }
            handleSetPressed(root, args);
        }
    }
}
