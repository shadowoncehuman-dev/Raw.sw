package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.uimanager.SimpleViewManager;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = DebuggingOverlayManager.REACT_CLASS)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lb51;", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "view", "Lcom/facebook/react/bridge/ReadableArray;", "updates", "", "highlightTraceUpdates", "(Lb51;Lcom/facebook/react/bridge/ReadableArray;)V", "elements", "highlightElements", "clearElementsHighlights", "(Lb51;)V", "Lz97;", "context", "createViewInstance", "(Lz97;)Lb51;", "", "getName", "()Ljava/lang/String;", "delegate", "Lyw7;", "Companion", "c51", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DebuggingOverlayManager extends SimpleViewManager<b51> implements jx7 {
    public static final c51 Companion = new c51();
    public static final String REACT_CLASS = "DebuggingOverlay";
    private final yw7 delegate = new ha(this, 4);

    public void clearElementsHighlights(b51 view) {
        view.getClass();
        view.B.clear();
        view.invalidate();
    }

    public b51 createViewInstance(z97 context) {
        context.getClass();
        return new b51(context);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void highlightElements(b51 view, ReadableArray elements) throws Exception {
        view.getClass();
        elements.getClass();
        ArrayList arrayList = new ArrayList();
        int size = elements.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            ReadableMap map = elements.getMap(i);
            if (map != null) {
                try {
                    float f = (float) map.getDouble("x");
                    float f2 = (float) map.getDouble("y");
                    arrayList.add(new RectF(ak4.E(f), ak4.E(f2), ak4.E((float) (((double) f) + map.getDouble("width"))), ak4.E((float) (((double) f2) + map.getDouble("height")))));
                } catch (Exception e) {
                    if (!(e instanceof NoSuchKeyException) && !(e instanceof UnexpectedNativeTypeException)) {
                        throw e;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                    z = false;
                }
            }
        }
        if (z) {
            view.setHighlightedElementsRectangles(arrayList);
        }
    }

    public void highlightTraceUpdates(b51 view, ReadableArray updates) throws Exception {
        view.getClass();
        updates.getClass();
        ArrayList arrayList = new ArrayList();
        int size = updates.size();
        boolean z = true;
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z2 = z;
                break;
            }
            ReadableMap map = updates.getMap(i);
            if (map != null) {
                ReadableMap map2 = map.getMap("rectangle");
                if (map2 == null) {
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field is null"));
                    break;
                }
                int i2 = map.getInt("id");
                int i3 = map.getInt("color");
                try {
                    float f = (float) map2.getDouble("x");
                    float f2 = (float) map2.getDouble("y");
                    arrayList.add(new id7(new RectF(ak4.E(f), ak4.E(f2), ak4.E((float) (((double) f) + map2.getDouble("width"))), ak4.E((float) (((double) f2) + map2.getDouble("height")))), i2, i3));
                } catch (Exception e) {
                    if (!(e instanceof NoSuchKeyException) && !(e instanceof UnexpectedNativeTypeException)) {
                        throw e;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"));
                    z = false;
                }
            }
            i++;
        }
        if (z2) {
            view.setTraceUpdates(arrayList);
        }
    }

    public /* bridge */ void clearElementsHighlights(View view) {
        clearElementsHighlights((b51) view);
    }

    public /* bridge */ void highlightElements(View view, ReadableArray readableArray) throws Exception {
        highlightElements((b51) view, readableArray);
    }

    public /* bridge */ void highlightTraceUpdates(View view, ReadableArray readableArray) throws Exception {
        highlightTraceUpdates((b51) view, readableArray);
    }
}
