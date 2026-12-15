package expo.modules.kotlin.views;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u001bJ\u001b\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030 H\u0016¢\u0006\u0004\b!\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lexpo/modules/kotlin/views/SimpleViewManagerWrapper;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Landroid/view/View;", "", "Lkx7;", "viewWrapperDelegate", "<init>", "(Lkx7;)V", "", "getName", "()Ljava/lang/String;", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Landroid/view/View;", "viewToUpdate", "Lot5;", "props", "", "updateProperties", "(Landroid/view/View;Lot5;)V",
    "view", "Lzz6;", "stateWrapper", "updateState", "(Landroid/view/View;Lot5;Lzz6;)Ljava/lang/Object;", "onAfterUpdateTransaction", "(Landroid/view/View;)V", "", "getNativeProps", "()Ljava/util/Map;", "onDropViewInstance", "", "getExportedCustomDirectEventTypeConstants", "Lkx7;", "getViewWrapperDelegate", "()Lkx7;", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class SimpleViewManagerWrapper extends SimpleViewManager<View> {
    private final kx7 viewWrapperDelegate;

    public SimpleViewManagerWrapper(kx7 kx7Var) {
        kx7Var.getClass();
        this.viewWrapperDelegate = kx7Var;
    }

    public View createViewInstance(z97 reactContext) {
        reactContext.getClass();
        kx7 viewWrapperDelegate = getViewWrapperDelegate();
        viewWrapperDelegate.getClass();
        xw7 xw7Var = viewWrapperDelegate.b;
        mh appContext = viewWrapperDelegate.a.a.getAppContext();
        xw7Var.getClass();
        appContext.getClass();
        return (View) xw7Var.a.invoke(reactContext, appContext);
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        k14 k14VarA = getViewWrapperDelegate().a();
        Map exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        return exportedCustomDirectEventTypeConstants != null ? x14.W(exportedCustomDirectEventTypeConstants, k14VarA) : k14VarA;
    }

    public String getName() {
        return "ViewManagerAdapter_".concat(getViewWrapperDelegate().b());
    }

    public Map<String, String> getNativeProps() {
        Map<String, String> nativeProps = super.getNativeProps();
        for (Map.Entry entry : getViewWrapperDelegate().b.c.entrySet()) {
            String str = (String) entry.getKey();
            zo0 zo0Var = (zo0) entry.getValue();
            nativeProps.getClass();
            nativeProps.put(str, zo0Var.b.a.a.a().toString());
        }
        nativeProps.getClass();
        return nativeProps;
    }

    public kx7 getViewWrapperDelegate() {
        return this.viewWrapperDelegate;
    }

    public void onAfterUpdateTransaction(View view) {
        view.getClass();
        super.onAfterUpdateTransaction(view);
        getViewWrapperDelegate().d(view);
    }

    public void onDropViewInstance(View view) {
        view.getClass();
        super.onDropViewInstance(view);
        getViewWrapperDelegate().c(view);
    }

    public void updateProperties(View viewToUpdate, ot5 props) {
        viewToUpdate.getClass();
        props.getClass();
        ReadableMap readableMap = props.a;
        readableMap.getClass();
        ArrayList arrayListE = getViewWrapperDelegate().e(viewToUpdate, readableMap);
        getViewWrapperDelegate().getClass();
        super.updateProperties(viewToUpdate, new ot5(new z82(readableMap, arrayListE)));
    }

    public Object updateState(View view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        l02 l02Var = view instanceof l02 ? (l02) view : null;
        if (l02Var != null) {
            l02Var.setStateWrapper(stateWrapper);
        }
        getViewWrapperDelegate().getClass();
        return null;
    }
}
