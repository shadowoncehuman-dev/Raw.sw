package com.facebook.react.views.modal;

import android.content.DialogInterface;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import defpackage.cq5;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactModalHostManager.REACT_CLASS)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0019\u0010\u0015J!\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u001a\u0010\u0012J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u001eH\u0017¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0013H\u0017¢\u0006\u0004\b!\u0010\u0015J!\u0010\"\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0012J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b)\u0010\u000fJ)\u0010.\u001a\u0004\u0018\u00010&2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\u000200H\u0014¢\u0006\u0004\b1\u00102R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"},
    d2 = {"Lcom/facebook/react/views/modal/ReactModalHostManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lhq5;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lhq5;", "view", "", "onDropViewInstance", "(Lhq5;)V", "value", "setAnimationType", "(Lhq5;Ljava/lang/String;)V", "", "setTransparent", "(Lhq5;Z)V", "setStatusBarTranslucent", "setNavigationBarTranslucent", "setHardwareAccelerated", "setVisible", "setPresentationStyle", "Lcom/facebook/react/bridge/ReadableArray;", "setSupportedOrientations", "(Lhq5;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setIdentifier", "(Lhq5;I)V", "setAllowSwipeDismissal", "setTestId", "addEventEmitters", "(Lz97;Lhq5;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "Lot5;", "props", "Lzz6;", "stateWrapper", "updateState", "(Lhq5;Lot5;Lzz6;)Ljava/lang/Object;", "Lyw7;", "getDelegate", "()Lyw7;", "delegate", "Lyw7;", "Companion", "cq5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactModalHostManager extends ViewGroupManager<hq5> implements jx7 {
    public static final cq5 Companion = new cq5();
    public static final String REACT_CLASS = "RCTModalHostView";
    private final yw7 delegate;

    public ReactModalHostManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(EventDispatcher eventDispatcher, z97 z97Var, hq5 hq5Var, DialogInterface dialogInterface) {
        eventDispatcher.e(new r20(t73.r(z97Var), hq5Var.getId(), 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$1(EventDispatcher eventDispatcher, z97 z97Var, hq5 hq5Var, DialogInterface dialogInterface) {
        eventDispatcher.e(new r20(t73.r(z97Var), hq5Var.getId(), 25));
    }

    public void addEventEmitters(z97 reactContext, hq5 view) {
        reactContext.getClass();
        view.getClass();
        EventDispatcher eventDispatcherN = t73.n(reactContext);
        view.setOnRequestCloseListener(new fm(eventDispatcherN, reactContext, view, 9));
        view.setOnShowListener(new bq5(eventDispatcherN, reactContext, view));
        view.setEventDispatcher(eventDispatcherN);
    }

    public hq5 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new hq5(reactContext);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topRequestClose", y14.R(new Pair("registrationName", "onRequestClose")));
        exportedCustomDirectEventTypeConstants.put("topShow", y14.R(new Pair("registrationName", "onShow")));
        exportedCustomDirectEventTypeConstants.put("topDismiss", y14.R(new Pair("registrationName", "onDismiss")));
        exportedCustomDirectEventTypeConstants.put("topOrientationChange", y14.R(new Pair("registrationName", "onOrientationChange")));
        return exportedCustomDirectEventTypeConstants;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onAfterUpdateTransaction(hq5 view) {
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        view.c();
    }

    public void onDropViewInstance(hq5 view) {
        view.getClass();
        super.onDropViewInstance((View) view);
        view.b();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setAllowSwipeDismissal(View view, boolean z) {
        setAllowSwipeDismissal((hq5) view, z);
    }

    @ls5(name = "animationType")
    public void setAnimationType(hq5 view, String value) {
        view.getClass();
        if (value != null) {
            view.setAnimationType(value);
        }
    }

    @ls5(name = "hardwareAccelerated")
    public void setHardwareAccelerated(hq5 view, boolean value) {
        view.getClass();
        view.setHardwareAccelerated(value);
    }

    public /* bridge */ void setIdentifier(View view, int i) {
        setIdentifier((hq5) view, i);
    }

    @ls5(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(hq5 view, boolean value) {
        view.getClass();
        view.setNavigationBarTranslucent(value);
    }

    public /* bridge */ void setPresentationStyle(View view, String str) {
        setPresentationStyle((hq5) view, str);
    }

    @ls5(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(hq5 view, boolean value) {
        view.getClass();
        view.setStatusBarTranslucent(value);
    }

    public /* bridge */ void setSupportedOrientations(View view, ReadableArray readableArray) {
        setSupportedOrientations((hq5) view, readableArray);
    }

    public void setTestId(hq5 view, String value) {
        view.getClass();
        super.setTestId((View) view, value);
        view.setDialogRootViewGroupTestId(value);
    }

    @ls5(name = "transparent")
    public void setTransparent(hq5 view, boolean value) {
        view.getClass();
        view.setTransparent(value);
    }

    public /* bridge */ void setVisible(View view, boolean z) {
        setVisible((hq5) view, z);
    }

    public Object updateState(hq5 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        view.setStateWrapper(stateWrapper);
        return null;
    }

    @ls5(name = "allowSwipeDismissal")
    public void setAllowSwipeDismissal(hq5 view, boolean value) {
        view.getClass();
    }

    @ls5(name = "identifier")
    public void setIdentifier(hq5 view, int value) {
        view.getClass();
    }

    @ls5(name = "presentationStyle")
    public void setPresentationStyle(hq5 view, String value) {
        view.getClass();
    }

    @ls5(name = "supportedOrientations")
    public void setSupportedOrientations(hq5 view, ReadableArray value) {
        view.getClass();
    }

    @ls5(name = "visible")
    public void setVisible(hq5 view, boolean value) {
        view.getClass();
    }

    public /* bridge */ void setHardwareAccelerated(View view, boolean z) {
        setHardwareAccelerated((hq5) view, z);
    }

    public /* bridge */ void setNavigationBarTranslucent(View view, boolean z) {
        setNavigationBarTranslucent((hq5) view, z);
    }

    public /* bridge */ void setStatusBarTranslucent(View view, boolean z) {
        setStatusBarTranslucent((hq5) view, z);
    }

    public /* bridge */ void setTransparent(View view, boolean z) {
        setTransparent((hq5) view, z);
    }

    public /* bridge */ void setAnimationType(View view, String str) {
        setAnimationType((hq5) view, str);
    }
}
