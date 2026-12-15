package com.facebook.react.views.image;

import android.graphics.PorterDuff;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.horcrux.svg.events.SvgLoadEvent;
import defpackage.d45;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactImageManager.REACT_CLASS)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\r\b\u0007\u0018\u0000 Y2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001ZB=\b\u0007\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB-\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\rB7\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b \u0010\u001fJ\u001f" +
    "\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J!\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b*\u0010'J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b,\u0010+J!\u0010,\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b,\u0010'J!\u0010/\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b/\u00100J!\u00102\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b2\u00100J\u001f\u00104\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00103\u001a\u00020!H\u0007¢\u0006\u0004\b4\u0010$J'\u00107\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00105\u001a\u00020-2\u0006\u00106\u001a\u00020(H\u0007¢\u0006\u0004\b7\u00108J'\u00107\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00105\u001a\u00020-2\u0006\u00109\u001a\u00020!H\u0007¢\u0006\u0004\b7\u0010:J!\u0010<\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b<\u0010'J!\u0010>\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b>\u0010'J\u001f\u0010@\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010?\u001a\u00020!H\u0007¢\u0006\u0004\b@\u0010$J!\u0010B\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\bB\u00100J\u001f\u0010D\u001a" +
    "\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\u0017H\u0007¢\u0006\u0004\bD\u0010\u001bJ\u001f\u0010F\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010E\u001a\u00020-H\u0007¢\u0006\u0004\bF\u0010GJ\u001f\u0010I\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u0017H\u0007¢\u0006\u0004\bI\u0010\u001bJ!\u0010L\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010K\u001a\u0004\u0018\u00010JH\u0007¢\u0006\u0004\bL\u0010MJ\u001b\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0NH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\bQ\u0010RJ\u0019\u0010S\u001a\u0004\u0018\u00010\u00132\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\bS\u0010TR&\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010UR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010VR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010WR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010X¨\u0006["}, d2 = {"Lcom/facebook/react/views/image/ReactImageManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lsp5;", "Lt1;", "draweeControllerBuilder", "Lmo2;", "globalImageLoadListener", "Lgn5;", "callerContextFactory", "<init>", "(Lt1;Lmo2;Lgn5;)V", "", "callerContext", "(Lt1;Ljava/lang/Object;)V", "(Lt1;Lmo2;Ljava/lang/Object;)V", "Lz97;", "context", "createViewInstance", "(Lz97;)Lsp5;", "", "getName", "()Ljava/lang/String;", "view", "", "accessible", "", "setAccessible", "(Lsp5;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "sources", "setSrc", "(Lsp5;Lcom/facebook/react/bridge/ReadableArray;)V", "setSource", "", "blurRadius", "setBlurRadius", "(Lsp5;F)V", "analyticTag", "setInternal_AnalyticsTag",
    "(Lsp5;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", "source", "setDefaultSource", "(Lsp5;Lcom/facebook/react/bridge/Dynamic;)V", "setLoadingIndicatorSource", "", "borderColor", "setBorderColor", "(Lsp5;Ljava/lang/Integer;)V", "overlayColor", "setOverlayColor", "borderWidth", "setBorderWidth", "index", "rawBorderRadius", "setBorderRadius", "(Lsp5;ILcom/facebook/react/bridge/Dynamic;)V", "borderRadius", "(Lsp5;IF)V", "resizeMode", "setResizeMode", "resizeMethod", "setResizeMethod", "resizeMultiplier", "setResizeMultiplier", "tintColor", "setTintColor", "enabled", "setProgressiveRenderingEnabled", "durationMs", "setFadeDuration", "(Lsp5;I)V", "shouldNotifyLoadEvents", "setLoadHandlersRegistered", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "setHeaders", "(Lsp5;Lcom/facebook/react/bridge/ReadableMap;)V", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "(Lsp5;)V", "imageSourceUri", "(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/String;", "Lt1;", "Lmo2;", "Lgn5;", "Ljava/lang/Object;", "Companion", "np5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactImageManager extends SimpleViewManager<sp5> {
    public static final np5 Companion = new np5();
    private static final String ON_ERROR = "onError";
    private static final String ON_LOAD = "onLoad";
    private static final String ON_LOAD_END = "onLoadEnd";
    private static final String ON_LOAD_START = "onLoadStart";
    private static final String ON_PROGRESS = "onProgress";
    public static final String REACT_CLASS = "RCTImageView";
    private static final String REGISTRATION_NAME = "registrationName";
    private Object callerContext;
    private final gn5 callerContextFactory;
    private final t1 draweeControllerBuilder;
    private final mo2 globalImageLoadListener;

    public /* synthetic */ ReactImageManager(t1 t1Var, mo2 mo2Var, gn5 gn5Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : t1Var, (i & 2) != 0 ? null : mo2Var, (i & 4) != 0 ? null : gn5Var);
    }

    private final String imageSourceUri(Dynamic source) {
        ReadableMap readableMapAsMap;
        int i = op5.a[source.getType().ordinal()];
        if (i == 1) {
            return source.asString();
        }
        if (i == 2 && (readableMapAsMap = source.asMap()) != null) {
            return readableMapAsMap.getString("uri");
        }
        return null;
    }

    public sp5 createViewInstance(z97 context) {
        context.getClass();
        Object obj = this.callerContext;
        if (obj == null) {
            obj = null;
        }
        t1 c45Var = this.draweeControllerBuilder;
        if (c45Var == null) {
            d45 d45Var = bj2.a;
            d45Var.getClass();
            c45Var = new c45(d45Var.a, d45Var.c, d45Var.b);
        }
        return new sp5(context, c45Var, obj);
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put(oc8.n(4), y14.R(new Pair(REGISTRATION_NAME, ON_LOAD_START)));
        exportedCustomDirectEventTypeConstants.put(oc8.n(5), y14.R(new Pair(REGISTRATION_NAME, ON_PROGRESS)));
        exportedCustomDirectEventTypeConstants.put(SvgLoadEvent.EVENT_NAME, y14.R(new Pair(REGISTRATION_NAME, ON_LOAD)));
        exportedCustomDirectEventTypeConstants.put("topError", y14.R(new Pair(REGISTRATION_NAME, ON_ERROR)));
        exportedCustomDirectEventTypeConstants.put("topLoadEnd", y14.R(new Pair(REGISTRATION_NAME, ON_LOAD_END)));
        return exportedCustomDirectEventTypeConstants;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onAfterUpdateTransaction(sp5 view) {
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        view.e();
    }

    @ls5(name = "accessible")
    public final void setAccessible(sp5 view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @ls5(name = "blurRadius")
    public final void setBlurRadius(sp5 view, float blurRadius) {
        view.getClass();
        view.setBlurRadius(blurRadius);
    }

    @ls5(customType = "Color", name = "borderColor")
    public final void setBorderColor(sp5 view, Integer borderColor) {
        view.getClass();
        qx4.M(view, zx3.y, borderColor);
    }

    public final void setBorderRadius(sp5 view, int index, float borderRadius) {
        view.getClass();
        qx4.N(view, r30.values()[index], Float.isNaN(borderRadius) ? null : new pq3(borderRadius, qq3.x));
    }

    @ls5(name = "borderWidth")
    public final void setBorderWidth(sp5 view, float borderWidth) {
        view.getClass();
        qx4.P(view, zx3.y, Float.valueOf(borderWidth));
    }

    @ls5(name = "defaultSource")
    public final void setDefaultSource(sp5 view, Dynamic source) {
        view.getClass();
        source.getClass();
        view.setDefaultSource(imageSourceUri(source));
    }

    @ls5(name = "fadeDuration")
    public final void setFadeDuration(sp5 view, int durationMs) {
        view.getClass();
        view.setFadeDuration(durationMs);
    }

    @ls5(name = "headers")
    public final void setHeaders(sp5 view, ReadableMap headers) {
        view.getClass();
        if (headers != null) {
            view.setHeaders(headers);
        }
    }

    @ls5(name = "internal_analyticTag")
    public final void setInternal_AnalyticsTag(sp5 view, String analyticTag) {
        view.getClass();
    }

    @ls5(name = "shouldNotifyLoadEvents")
    public final void setLoadHandlersRegistered(sp5 view, boolean shouldNotifyLoadEvents) {
        view.getClass();
        view.setShouldNotifyLoadEvents(shouldNotifyLoadEvents);
    }

    @ls5(name = "loadingIndicatorSrc")
    public final void setLoadingIndicatorSource(sp5 view, Dynamic source) {
        view.getClass();
        source.getClass();
        view.setLoadingIndicatorSource(imageSourceUri(source));
    }

    @ls5(customType = "Color", name = "overlayColor")
    public final void setOverlayColor(sp5 view, Integer overlayColor) {
        view.getClass();
        if (overlayColor == null) {
            view.setOverlayColor(0);
        } else {
            view.setOverlayColor(overlayColor.intValue());
        }
    }

    @ls5(name = "progressiveRenderingEnabled")
    public final void setProgressiveRenderingEnabled(sp5 view, boolean enabled) {
        view.getClass();
        view.setProgressiveRenderingEnabled(enabled);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059 */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0059, please report this as an issue */
    @ls5(name = "resizeMethod")
    public final void setResizeMethod(sp5 view, String resizeMethod) {
        view.getClass();
        g23.x.getClass();
        g23 g23Var = g23.y;
        if (resizeMethod != null) {
            int iHashCode = resizeMethod.hashCode();
            if (iHashCode != -934437708) {
                if (iHashCode != 0) {
                    if (iHashCode != 3005871) {
                        if (iHashCode != 3387192) {
                            if (iHashCode == 109250890 && resizeMethod.equals("scale")) {
                                g23Var = g23.A;
                            } else {
                                g12.s("ReactNative", "Invalid resize method: '" + resizeMethod + "'");
                            }
                        } else if (resizeMethod.equals("none")) {
                            g23Var = g23.B;
                        } else {
                            g12.s("ReactNative", "Invalid resize method: '" + resizeMethod + "'");
                        }
                    } else if (!resizeMethod.equals("auto")) {
                        g12.s("ReactNative", "Invalid resize method: '" + resizeMethod + "'");
                    }
                } else if (!resizeMethod.equals("")) {
                    g12.s("ReactNative", "Invalid resize method: '" + resizeMethod + "'");
                }
            } else if (resizeMethod.equals("resize")) {
                g23Var = g23.z;
            } else {
                g12.s("ReactNative", "Invalid resize method: '" + resizeMethod + "'");
            }
        }
        view.setResizeMethod(g23Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0058 */
    /* JADX WARN: Code duplicated, block: B:30:0x005a */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r13.equals("none") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r13.equals("repeat") == false) goto L29;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x005a, please report this as an issue */
    @ls5(name = "resizeMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setResizeMode(sp5 r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.ReactImageManager.setResizeMode(sp5, java.lang.String):void");
    }

    @ls5(name = "resizeMultiplier")
    public final void setResizeMultiplier(sp5 view, float resizeMultiplier) {
        view.getClass();
        if (resizeMultiplier < 0.01f) {
            g12.s("ReactNative", "Invalid resize multiplier: '" + resizeMultiplier + "'");
        }
        view.setResizeMultiplier(resizeMultiplier);
    }

    @ls5(name = "source")
    public final void setSource(sp5 view, ReadableArray sources) {
        view.getClass();
        view.setSource(sources);
    }

    @ls5(name = "src")
    public final void setSrc(sp5 view, ReadableArray sources) {
        view.getClass();
        setSource(view, sources);
    }

    @ls5(customType = "Color", name = "tintColor")
    public final void setTintColor(sp5 view, Integer tintColor) {
        view.getClass();
        if (tintColor == null) {
            view.clearColorFilter();
        } else {
            view.setColorFilter(tintColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    public final void setDefaultSource(sp5 view, String source) {
        view.getClass();
        view.setDefaultSource(source);
    }

    public final void setLoadingIndicatorSource(sp5 view, String source) {
        view.getClass();
        view.setLoadingIndicatorSource(source);
    }

    public ReactImageManager(t1 t1Var) {
        this(t1Var, null, null, 6, null);
    }

    public ReactImageManager(t1 t1Var, mo2 mo2Var) {
        this(t1Var, mo2Var, null, 4, null);
    }

    public ReactImageManager() {
        this(null, null, null, 7, null);
    }

    public ReactImageManager(t1 t1Var, mo2 mo2Var, gn5 gn5Var) {
        this.draweeControllerBuilder = t1Var;
    }

    public ReactImageManager(t1 t1Var, Object obj) {
        this(t1Var, (mo2) null, (gn5) null);
        this.callerContext = obj;
    }

    public ReactImageManager(t1 t1Var, mo2 mo2Var, Object obj) {
        this(t1Var, mo2Var, (gn5) null);
        this.callerContext = obj;
    }

    @ms5(names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(sp5 view, int index, Dynamic rawBorderRadius) {
        view.getClass();
        rawBorderRadius.getClass();
        qx4.N(view, r30.values()[index], o71.r(rawBorderRadius, false));
    }
}
