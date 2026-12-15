package com.facebook.react.views.drawer;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactDrawerLayoutManager.REACT_CLASS)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0012\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ!\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u001c\u0010\u0013J\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ!\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b \u0010\u0013J!\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b$\u0010#J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010\u001aJ\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0*H\u0016¢\u0006\u0004\b+\u0010,J)\u00100\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010-\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010.H\u0017¢\u0006\u0004\b0\u00101J\u001b\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002020*H\u0016¢\u0006\u0004\b3\u0010,J\u001b\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002020*H\u0016¢\u0006\u0004\b4\u0010,J'\u00109\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00022\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020!H\u0016¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010\u0013R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"},
    d2 = {"Lcom/facebook/react/views/drawer/ReactDrawerLayoutManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lyn5;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "view", "", "addEventEmitters", "(Lz97;Lyn5;)V", "context", "createViewInstance", "(Lz97;)Lyn5;", "value", "setDrawerPosition", "(Lyn5;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", "drawerPosition", "(Lyn5;Lcom/facebook/react/bridge/Dynamic;)V", "", "width", "setDrawerWidth", "(Lyn5;F)V", "(Lyn5;Ljava/lang/Float;)V", "setDrawerLockMode", ReactDrawerLayoutManager.COMMAND_OPEN_DRAWER, "(Lyn5;)V", ReactDrawerLayoutManager.COMMAND_CLOSE_DRAWER, "setKeyboardDismissMode", "", "setDrawerBackgroundColor", "(Lyn5;Ljava/lang/Integer;)V", "setStatusBarBackgroundColor", "elevation", "setElevation", "", "needsCustomLayoutForChildren", "()Z", "", "getCommandsMap", "()Ljava/util/Map;", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Lyn5;ILcom/facebook/react/bridge/ReadableArray;)V", "", "getExportedViewConstants", "getExportedCustomDirectEventTypeConstants", "parent", "Landroid/view/View;", "child", "index", "addView", "(Lyn5;Landroid/view/View;I)V", "Lyw7;", "getDelegate", "()Lyw7;", "setDrawerPositionInternal", "delegate", "Lyw7;", "Companion", "ao5", "zn5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactDrawerLayoutManager extends ViewGroupManager<yn5> implements jx7 {
    public static final int CLOSE_DRAWER = 2;
    public static final String COMMAND_CLOSE_DRAWER = "closeDrawer";
    public static final String COMMAND_OPEN_DRAWER = "openDrawer";
    public static final zn5 Companion = new zn5();
    private static final String DRAWER_POSITION = "DrawerPosition";
    private static final String DRAWER_POSITION_LEFT = "Left";
    private static final String DRAWER_POSITION_RIGHT = "Right";
    public static final int OPEN_DRAWER = 1;
    public static final String REACT_CLASS = "AndroidDrawerLayout";
    private final yw7 delegate;

    public ReactDrawerLayoutManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 0);
    }

    private final void setDrawerPositionInternal(yn5 view, String drawerPosition) {
        if (t73.d(drawerPosition, "left")) {
            view.setDrawerPosition$ReactAndroid(8388611);
            return;
        }
        if (t73.d(drawerPosition, "right")) {
            view.setDrawerPosition$ReactAndroid(8388613);
            return;
        }
        g12.s("ReactNative", "drawerPosition must be 'left' or 'right', received" + drawerPosition);
        view.setDrawerPosition$ReactAndroid(8388611);
    }

    public void addEventEmitters(z97 reactContext, yn5 view) {
        reactContext.getClass();
        view.getClass();
        ao5 ao5Var = new ao5(view, t73.n(reactContext));
        if (((mm1) view).P == null) {
            ((mm1) view).P = new ArrayList();
        }
        ((mm1) view).P.add(ao5Var);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(yn5 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (getChildCount(parent) >= 2) {
            jf4.p("The Drawer cannot have more than two children");
        } else if (index != 0 && index != 1) {
            jf4.p(bv0.g("The only valid indices for drawer's child are 0 or 1. Got ", index, " instead."));
        } else {
            parent.addView(child, index);
            parent.s();
        }
    }

    public void closeDrawer(yn5 view) {
        view.getClass();
        view.q();
    }

    public yn5 createViewInstance(z97 context) {
        context.getClass();
        yn5 yn5Var = new yn5(context);
        yn5Var.f0 = 8388611;
        yn5Var.g0 = -1;
        nw7.p(yn5Var, new hm1(5));
        return yn5Var;
    }

    public Map<String, Integer> getCommandsMap() {
        return x14.U(new Pair[]{new Pair(COMMAND_OPEN_DRAWER, 1), new Pair(COMMAND_CLOSE_DRAWER, 2)});
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topDrawerSlide", y14.R(new Pair("registrationName", "onDrawerSlide")));
        exportedCustomDirectEventTypeConstants.put("topDrawerOpen", y14.R(new Pair("registrationName", "onDrawerOpen")));
        exportedCustomDirectEventTypeConstants.put("topDrawerClose", y14.R(new Pair("registrationName", "onDrawerClose")));
        exportedCustomDirectEventTypeConstants.put("topDrawerStateChanged", y14.R(new Pair("registrationName", "onDrawerStateChanged")));
        return exportedCustomDirectEventTypeConstants;
    }

    public Map<String, Object> getExportedViewConstants() {
        return y14.R(new Pair(DRAWER_POSITION, x14.U(new Pair[]{new Pair(DRAWER_POSITION_LEFT, 8388611), new Pair(DRAWER_POSITION_RIGHT, 8388613)})));
    }

    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.iy2
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    public void openDrawer(yn5 view) {
        view.getClass();
        view.r();
    }

    public void receiveCommand(yn5 view, int commandId, ReadableArray args) {
        view.getClass();
        if (commandId == 1) {
            view.r();
        } else {
            if (commandId != 2) {
                return;
            }
            view.q();
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setDrawerBackgroundColor(View view, Integer num) {
        setDrawerBackgroundColor((yn5) view, num);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        if (r4.equals("unlocked") != false) goto L25;
     */
    @ls5(name = "drawerLockMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setDrawerLockMode(yn5 r3, java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            r2 = 0
            if (r4 == 0) goto L4d
            int r0 = r4.hashCode()
            r1 = -1292600945(0xffffffffb2f4798f, float:-2.8460617E-8)
            if (r0 == r1) goto L31
            r1 = -210949405(0xfffffffff36d2ae3, float:-1.8790347E31)
            if (r0 == r1) goto L28
            r1 = 168848173(0xa106b2d, float:6.953505E-33)
            if (r0 == r1) goto L1a
            goto L39
        L1a:
            java.lang.String r0 = "locked-open"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L23
            goto L39
        L23:
            r2 = 2
            r3.setDrawerLockMode(r2)
            return
        L28:
            java.lang.String r0 = "unlocked"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L39
            goto L4d
        L31:
            java.lang.String r0 = "locked-closed"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L48
        L39:
            java.lang.String r0 = "Unknown drawerLockMode "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "ReactNative"
            g12.s(r0, r4)
            r3.setDrawerLockMode(r2)
            return
        L48:
            r2 = 1
            r3.setDrawerLockMode(r2)
            return
        L4d:
            r3.setDrawerLockMode(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.drawer.ReactDrawerLayoutManager.setDrawerLockMode(yn5, java.lang.String):void");
    }

    @ls5(name = "drawerPosition")
    public final void setDrawerPosition(yn5 view, Dynamic drawerPosition) {
        view.getClass();
        drawerPosition.getClass();
        if (drawerPosition.isNull()) {
            view.setDrawerPosition$ReactAndroid(8388611);
            return;
        }
        if (drawerPosition.getType() == ReadableType.Number) {
            int iAsInt = drawerPosition.asInt();
            if (8388611 == iAsInt || 8388613 == iAsInt) {
                view.setDrawerPosition$ReactAndroid(iAsInt);
                return;
            }
            g12.s("ReactNative", "Unknown drawerPosition " + iAsInt);
            view.setDrawerPosition$ReactAndroid(8388611);
            return;
        }
        if (drawerPosition.getType() != ReadableType.String) {
            g12.s("ReactNative", "drawerPosition must be a string or int");
            view.setDrawerPosition$ReactAndroid(8388611);
            return;
        }
        String strAsString = drawerPosition.asString();
        if (strAsString != null) {
            setDrawerPositionInternal(view, strAsString);
        } else {
            a66.m("Required value was null.");
        }
    }

    @ls5(defaultFloat = Float.NaN, name = "drawerWidth")
    public final void setDrawerWidth(yn5 view, float width) {
        view.getClass();
        view.setDrawerWidth$ReactAndroid(Float.isNaN(width) ? -1 : Math.round(ak4.E(width)));
    }

    public void setElevation(yn5 view, float elevation) {
        view.getClass();
        view.setDrawerElevation(ak4.E(elevation));
    }

    public /* bridge */ void setKeyboardDismissMode(View view, String str) {
        setKeyboardDismissMode((yn5) view, str);
    }

    public /* bridge */ void setStatusBarBackgroundColor(View view, Integer num) {
        setStatusBarBackgroundColor((yn5) view, num);
    }

    @ls5(customType = "Color", name = "drawerBackgroundColor")
    public void setDrawerBackgroundColor(yn5 view, Integer value) {
        view.getClass();
    }

    @ls5(name = "keyboardDismissMode")
    public void setKeyboardDismissMode(yn5 view, String value) {
        view.getClass();
    }

    @ls5(customType = "Color", name = "statusBarBackgroundColor")
    public void setStatusBarBackgroundColor(yn5 view, Integer value) {
        view.getClass();
    }

    public /* bridge */ void closeDrawer(View view) {
        closeDrawer((yn5) view);
    }

    public /* bridge */ void openDrawer(View view) {
        openDrawer((yn5) view);
    }

    public /* bridge */ void setDrawerWidth(View view, Float f) {
        setDrawerWidth((yn5) view, f);
    }

    public void setDrawerWidth(yn5 view, Float value) {
        view.getClass();
        view.setDrawerWidth$ReactAndroid(value != null ? Math.round(ak4.E(value.floatValue())) : -1);
    }

    public /* bridge */ void setDrawerLockMode(View view, String str) {
        setDrawerLockMode((yn5) view, str);
    }

    public void setDrawerPosition(yn5 view, String value) {
        view.getClass();
        if (value == null) {
            view.setDrawerPosition$ReactAndroid(8388611);
        } else {
            setDrawerPositionInternal(view, value);
        }
    }

    public /* bridge */ void setDrawerPosition(View view, String str) {
        setDrawerPosition((yn5) view, str);
    }
}
