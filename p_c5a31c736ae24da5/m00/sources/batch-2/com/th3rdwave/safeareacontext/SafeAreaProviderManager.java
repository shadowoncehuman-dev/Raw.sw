package com.th3rdwave.safeareacontext;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = SafeAreaProviderManager.REACT_CLASS)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\b\u001a\u001e\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00000\u00000\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00110\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R0\u0010\u0019\u001a\u001e\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00000\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaProviderManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lmb6;", "", "<init>", "()V", "Lii5;", "kotlin.jvm.PlatformType", "getDelegate", "()Lii5;", "", "getName", "()Ljava/lang/String;", "Lz97;", "context", "createViewInstance", "(Lz97;)Lmb6;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "reactContext", "view", "", "addEventEmitters", "(Lz97;Lmb6;)V", "mDelegate", "Lii5;", "Companion", "nb6", "react-native-safe-area-context_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeAreaProviderManager extends ViewGroupManager<mb6> implements jx7 {
    public static final nb6 Companion = new nb6();
    public static final String REACT_CLASS = "RNCSafeAreaProvider";
    private final ii5 mDelegate;

    public SafeAreaProviderManager() {
        super(null, 1, null);
        this.mDelegate = new ii5(this);
    }

    public void addEventEmitters(z97 reactContext, mb6 view) {
        reactContext.getClass();
        view.getClass();
        super.addEventEmitters(reactContext, (View) view);
        view.setOnInsetsChangeHandler(ob6.x);
    }

    public mb6 createViewInstance(z97 context) {
        context.getClass();
        return new mb6(context);
    }

    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        return x14.V(new Pair[]{new Pair("topInsetsChange", x14.V(new Pair[]{new Pair("registrationName", "onInsetsChange")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    /* JADX INFO: renamed from: getDelegate, reason: from bridge method before code generation and from getter and merged with bridge method [inline-methods] */
    public ii5 m69getDelegate() {
        return this.mDelegate;
    }
}
