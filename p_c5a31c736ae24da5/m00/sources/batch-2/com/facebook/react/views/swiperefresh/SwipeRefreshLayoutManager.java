package com.facebook.react.views.swiperefresh;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = SwipeRefreshLayoutManager.REACT_CLASS)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u0018\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u001e\u0010\u0011J\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u001fH\u0017¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u0011J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b)\u0010(J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0014¢\u0006\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"},
    d2 = {"Lcom/facebook/react/views/swiperefresh/SwipeRefreshLayoutManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lst5;", "<init>", "()V", "Lz97;", "reactContext", "createViewInstance", "(Lz97;)Lst5;", "", "getName", "()Ljava/lang/String;", "view", "", "value", "", "setEnabled", "(Lst5;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "setColors", "(Lst5;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setProgressBackgroundColor", "(Lst5;Ljava/lang/Integer;)V", "setSize", "(Lst5;I)V", "(Lst5;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", "size", "(Lst5;Lcom/facebook/react/bridge/Dynamic;)V", "setRefreshing", "", "setProgressViewOffset", "(Lst5;F)V", "setNativeRefreshing", "addEventEmitters", "(Lz97;Lst5;)V", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "Lyw7;", "getDelegate", "()Lyw7;", "delegate", "Lyw7;", "Companion", "s47", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SwipeRefreshLayoutManager extends ViewGroupManager<st5> implements jx7 {
    public static final s47 Companion = new s47();
    public static final String REACT_CLASS = "AndroidSwipeRefreshLayout";
    private final yw7 delegate;

    public SwipeRefreshLayoutManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(z97 z97Var, st5 st5Var) {
        t73.n(z97Var).e(new r20(t73.s(st5Var), st5Var.getId(), 14));
    }

    public void addEventEmitters(z97 reactContext, st5 view) {
        reactContext.getClass();
        view.getClass();
        view.setOnRefreshListener(new m60(reactContext, 21, view));
    }

    public st5 createViewInstance(z97 reactContext) {
        reactContext.getClass();
        return new st5(reactContext);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(x14.V(new Pair[]{new Pair("topRefresh", x14.V(new Pair[]{new Pair("registrationName", "onRefresh")}))}));
        return exportedCustomDirectEventTypeConstants;
    }

    public Map<String, Object> getExportedViewConstants() {
        return x14.V(new Pair[]{new Pair("SIZE", x14.V(new Pair[]{new Pair("DEFAULT", 1), new Pair("LARGE", 0)}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @ls5(customType = "ColorArray", name = "colors")
    public void setColors(st5 view, ReadableArray value) {
        view.getClass();
        if (value == null) {
            view.setColorSchemeColors(new int[0]);
            return;
        }
        int size = value.size();
        int[] iArr = new int[size];
        int size2 = value.size();
        for (int i = 0; i < size2; i++) {
            if (value.getType(i) == ReadableType.Map) {
                ReadableMap map = value.getMap(i);
                Context context = view.getContext();
                context.getClass();
                iArr[i] = ColorPropConverter.getColor(map, context, 0);
            } else {
                iArr[i] = value.getInt(i);
            }
        }
        view.setColorSchemeColors(Arrays.copyOf(iArr, size));
    }

    @ls5(defaultBoolean = true, name = "enabled")
    public void setEnabled(st5 view, boolean value) {
        view.getClass();
        view.setEnabled(value);
    }

    public void setNativeRefreshing(st5 view, boolean value) {
        view.getClass();
        setRefreshing(view, value);
    }

    @ls5(customType = "Color", name = "progressBackgroundColor")
    public void setProgressBackgroundColor(st5 view, Integer value) {
        view.getClass();
        view.setProgressBackgroundColorSchemeColor(value != null ? value.intValue() : 0);
    }

    @ls5(defaultFloat = 0.0f, name = "progressViewOffset")
    public void setProgressViewOffset(st5 view, float value) {
        view.getClass();
        view.setProgressViewOffset(value);
    }

    @ls5(name = "refreshing")
    public void setRefreshing(st5 view, boolean value) {
        view.getClass();
        view.setRefreshing(value);
    }

    @ls5(name = "size")
    public final void setSize(st5 view, Dynamic size) {
        view.getClass();
        size.getClass();
        if (size.isNull()) {
            view.setSize(1);
            return;
        }
        if (size.getType() == ReadableType.Number) {
            view.setSize(size.asInt());
        } else if (size.getType() == ReadableType.String) {
            setSize(view, size.asString());
        } else {
            p70.s("Size must be 'default' or 'large'");
        }
    }

    public /* bridge */ void setEnabled(View view, boolean z) {
        setEnabled((st5) view, z);
    }

    public /* bridge */ void setNativeRefreshing(View view, boolean z) {
        setNativeRefreshing((st5) view, z);
    }

    public /* bridge */ void setProgressViewOffset(View view, float f) {
        setProgressViewOffset((st5) view, f);
    }

    public /* bridge */ void setRefreshing(View view, boolean z) {
        setRefreshing((st5) view, z);
    }

    public /* bridge */ void setProgressBackgroundColor(View view, Integer num) {
        setProgressBackgroundColor((st5) view, num);
    }

    public final void setSize(st5 view, int value) {
        view.getClass();
        view.setSize(value);
    }

    public void setSize(st5 view, String value) {
        view.getClass();
        if (value != null && !value.equals("default")) {
            if (value.equals("large")) {
                view.setSize(0);
                return;
            } else {
                p70.s("Size must be 'default' or 'large', received: ".concat(value));
                return;
            }
        }
        view.setSize(1);
    }

    public /* bridge */ void setSize(View view, String str) {
        setSize((st5) view, str);
    }

    public /* bridge */ void setColors(View view, ReadableArray readableArray) {
        setColors((st5) view, readableArray);
    }
}
