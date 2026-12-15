package com.airbnb.android.react.lottie;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import defpackage.a66;
import defpackage.jx7;
import defpackage.xq7;
import defpackage.yw7;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "LottieAnimationView")
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010\u0018J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010\u0018J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010\u0018J!\u0010(\u001a" +
    "\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b+\u0010)J!\u0010-\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b-\u0010)J!\u0010.\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b.\u0010)J\u001f\u00101\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u00100\u001a\u00020/H\u0017¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b4\u0010)J!\u00106\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b6\u0010)J\u001f\u00109\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u00108\u001a\u000207H\u0017¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;H\u0017¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010?\u001a\u00020/H\u0017¢\u0006\u0004\b@\u00102J\u001f\u0010B\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010A\u001a\u00020/H\u0017¢\u0006\u0004\bB\u00102J!\u0010D\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010C\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\bD\u0010)J\u001f\u0010F\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010E\u001a\u00020/H\u0017¢\u0006\u0004\bF\u00102J\u001f\u0010H\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010G\u001a\u00020/H\u0017¢\u0006\u0004\bH\u00102J\u001f\u0010J\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010I\u001a\u00020/H\u0017¢\u0006\u0004\bJ\u00102J\u001f\u0010L\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010K\u001a\u00020/H" +
    "\u0017¢\u0006\u0004\bL\u00102J!\u0010N\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010M\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\bN\u0010OJ!\u0010Q\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\bQ\u0010OJ#\u0010S\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010R\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bS\u0010OJ!\u0010U\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010R\u001a\u0004\u0018\u00010TH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020W2\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\bX\u0010YR \u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020W0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006_"}, d2 = {"Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lry3;", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "Lz97;", "context", "createViewInstance", "(Lz97;)Lry3;", "", "getExportedCustomDirectEventTypeConstants", "view", "", "onAfterUpdateTransaction", "(Lry3;)V", "root", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Lry3;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "", "startFrame", "endFrame", "play", "(Lry3;II)V", "reset", "pause", "resume", "name", "setSourceName", "(Lry3;Ljava/lang/String;)V", "json", "setSourceJson", "urlString", "setSourceURL", "setSourceDotLottieURI", "", "cacheComposition", "setCacheComposition", "(Lry3;Z)V", "resizeMode", "setResizeMode", "renderMode", "setRenderMode", "", "progress", "setProgress", "(Lry3;F)V", "", "speed", "setSpeed", "(Lry3;D)V", "loop", "setLoop", "autoPlay", "setAutoPlay", "imageAssetsFolder", "setImageAssetsFolder", "enableMergePaths",
    "setEnableMergePathsAndroidForKitKatAndAbove", "applyOpacityToLayers", "setApplyOpacityToLayersAndroid", "enableSafeMode", "setEnableSafeModeAndroid", "hardwareAccelerationAndroid", "setHardwareAccelerationAndroid", "colorFilters", "setColorFilters", "(Lry3;Lcom/facebook/react/bridge/ReadableArray;)V", "textFilters", "setTextFiltersAndroid", "value", "setTextFiltersIOS", "Lcom/facebook/react/bridge/ReadableMap;", "setDummy", "(Lry3;Lcom/facebook/react/bridge/ReadableMap;)V", "Lyy3;", "getOrCreatePropertyManager", "(Lry3;)Lyy3;", "Ljava/util/WeakHashMap;", "propManagersMap", "Ljava/util/WeakHashMap;", "delegate", "Lyw7;", "lottie-react-native_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class LottieAnimationViewManager extends SimpleViewManager<ry3> implements jx7 {
    private final WeakHashMap<ry3, yy3> propManagersMap = new WeakHashMap<>();
    private final yw7 delegate = new ha(this, 5);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$0(ry3 ry3Var, Throwable th) {
        th.getClass();
        ry3Var.getClass();
        Context context = ry3Var.getContext();
        context.getClass();
        z97 z97Var = (z97) context;
        ry3Var.getId();
        t73.n(z97Var).e(new zt5(z97Var.b, ry3Var.getId(), th, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$1(ry3 ry3Var, zy3 zy3Var) {
        ry3Var.getClass();
        Context context = ry3Var.getContext();
        context.getClass();
        z97 z97Var = (z97) context;
        ry3Var.getId();
        t73.n(z97Var).e(new r20(z97Var.b, ry3Var.getId(), 13));
    }

    private final yy3 getOrCreatePropertyManager(ry3 view) {
        yy3 yy3Var = this.propManagersMap.get(view);
        if (yy3Var != null) {
            return yy3Var;
        }
        yy3 yy3Var2 = new yy3(view);
        this.propManagersMap.put(view, yy3Var2);
        return yy3Var2;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ry3 createViewInstance(z97 context) {
        context.getClass();
        ry3 ry3Var = new ry3(context);
        ry3Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ry3Var.setFailureListener(new sy3(ry3Var));
        ty3 ty3Var = new ty3(ry3Var);
        zy3 composition = ry3Var.getComposition();
        if (composition != null) {
            createViewInstance$lambda$1(ry3Var, composition);
        }
        ry3Var.L.add(ty3Var);
        ry3Var.E.y.addListener(new gt5(ry3Var, 2));
        return ry3Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public yw7 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return xq7.G("topAnimationFinish", xq7.F("registrationName", "onAnimationFinish"), "topAnimationFailure", xq7.F("registrationName", "onAnimationFailure"), "topAnimationLoaded", xq7.F("registrationName", "onAnimationLoaded"));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        HashMap map = new HashMap();
        map.put("VERSION", 1);
        return map;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "LottieAnimationView";
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ry3 view) {
        view.getClass();
        super.onAfterUpdateTransaction(view);
        getOrCreatePropertyManager(view).a();
    }

    public void pause(ry3 view) {
        view.getClass();
        new Handler(Looper.getMainLooper()).post(new uy3(view, 2));
    }

    public void play(ry3 view, int startFrame, int endFrame) {
        view.getClass();
        new Handler(Looper.getMainLooper()).post(new vy3((startFrame == -1 || endFrame == -1) ? false : true, startFrame, endFrame, view));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ry3 root, String commandId, ReadableArray args) {
        root.getClass();
        commandId.getClass();
        yw7 yw7Var = this.delegate;
        yw7Var.getClass();
        if (args != null) {
            yw7Var.i0(root, commandId, args);
        } else {
            a66.m("Required value was null.");
        }
    }

    public void reset(ry3 view) {
        view.getClass();
        new Handler(Looper.getMainLooper()).post(new uy3(view, 0));
    }

    public void resume(ry3 view) {
        view.getClass();
        new Handler(Looper.getMainLooper()).post(new uy3(view, 1));
    }

    @ls5(name = "applyOpacityToLayersAndroid")
    public void setApplyOpacityToLayersAndroid(ry3 view, boolean applyOpacityToLayers) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.g = Boolean.valueOf(applyOpacityToLayers);
    }

    @ls5(name = "autoPlay")
    public void setAutoPlay(ry3 view, boolean autoPlay) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.r = Boolean.valueOf(autoPlay);
    }

    @ls5(name = "cacheComposition")
    public void setCacheComposition(ry3 view, boolean cacheComposition) {
        view.getClass();
        view.setCacheComposition(cacheComposition);
    }

    @ls5(name = "colorFilters")
    public void setColorFilters(ry3 view, ReadableArray colorFilters) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.i = colorFilters;
    }

    public /* bridge */ void setDummy(View view, ReadableMap readableMap) {
        setDummy((ry3) view, readableMap);
    }

    @ls5(name = "enableMergePathsAndroidForKitKatAndAbove")
    public void setEnableMergePathsAndroidForKitKatAndAbove(ry3 view, boolean enableMergePaths) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.f = Boolean.valueOf(enableMergePaths);
    }

    @ls5(name = "enableSafeModeAndroid")
    public void setEnableSafeModeAndroid(ry3 view, boolean enableSafeMode) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.h = Boolean.valueOf(enableSafeMode);
    }

    @ls5(name = "hardwareAccelerationAndroid")
    public void setHardwareAccelerationAndroid(ry3 view, boolean hardwareAccelerationAndroid) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.l = hardwareAccelerationAndroid ? 2 : 1;
    }

    @ls5(name = "imageAssetsFolder")
    public void setImageAssetsFolder(ry3 view, String imageAssetsFolder) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.e = imageAssetsFolder;
    }

    @ls5(name = "loop")
    public void setLoop(ry3 view, boolean loop) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.q = Boolean.valueOf(loop);
    }

    @ls5(name = "progress")
    public void setProgress(ry3 view, float progress) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.p = Float.valueOf(progress);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044 */
    @ls5(name = "renderMode")
    public void setRenderMode(ry3 view, String renderMode) {
        k16 k16Var;
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        if (renderMode == null) {
            k16Var = null;
        } else {
            int iHashCode = renderMode.hashCode();
            if (iHashCode != 165298699) {
                if (iHashCode != 899536360) {
                    if (iHashCode == 2101957031 && renderMode.equals("SOFTWARE")) {
                        k16Var = k16.z;
                    } else {
                        k16Var = null;
                    }
                } else if (renderMode.equals("HARDWARE")) {
                    k16Var = k16.y;
                } else {
                    k16Var = null;
                }
            } else if (renderMode.equals("AUTOMATIC")) {
                k16Var = k16.x;
            } else {
                k16Var = null;
            }
        }
        orCreatePropertyManager.k = k16Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044 */
    @ls5(name = "resizeMode")
    public void setResizeMode(ry3 view, String resizeMode) {
        ImageView.ScaleType scaleType;
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        if (resizeMode == null) {
            scaleType = null;
        } else {
            int iHashCode = resizeMode.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612 && resizeMode.equals("contain")) {
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                    } else {
                        scaleType = null;
                    }
                } else if (resizeMode.equals("cover")) {
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                } else {
                    scaleType = null;
                }
            } else if (resizeMode.equals("center")) {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            } else {
                scaleType = null;
            }
        }
        orCreatePropertyManager.d = scaleType;
    }

    @ls5(name = "sourceDotLottieURI")
    public void setSourceDotLottieURI(ry3 view, String urlString) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.o = urlString;
        orCreatePropertyManager.a();
    }

    @ls5(name = "sourceJson")
    public void setSourceJson(ry3 view, String json) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.m = json;
        orCreatePropertyManager.a();
    }

    @ls5(name = "sourceName")
    public void setSourceName(ry3 view, String name) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        if (name != null && !m17.j0(name, ".", false)) {
            name = name.concat(".json");
        }
        orCreatePropertyManager.c = name;
        orCreatePropertyManager.b = true;
        orCreatePropertyManager.a();
    }

    @ls5(name = "sourceURL")
    public void setSourceURL(ry3 view, String urlString) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.n = urlString;
        orCreatePropertyManager.a();
    }

    @ls5(name = "speed")
    public void setSpeed(ry3 view, double speed) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.s = Float.valueOf((float) speed);
    }

    @ls5(name = "textFiltersAndroid")
    public void setTextFiltersAndroid(ry3 view, ReadableArray textFilters) {
        view.getClass();
        yy3 orCreatePropertyManager = getOrCreatePropertyManager(view);
        orCreatePropertyManager.getClass();
        orCreatePropertyManager.j = textFilters;
    }

    public /* bridge */ void setTextFiltersIOS(View view, ReadableArray readableArray) {
        setTextFiltersIOS((ry3) view, readableArray);
    }

    public void setDummy(ry3 view, ReadableMap value) {
        view.getClass();
    }

    public void setTextFiltersIOS(ry3 view, ReadableArray value) {
    }

    public /* bridge */ void setCacheComposition(View view, boolean z) {
        setCacheComposition((ry3) view, z);
    }

    public /* bridge */ void setColorFilters(View view, ReadableArray readableArray) {
        setColorFilters((ry3) view, readableArray);
    }

    public /* bridge */ void setImageAssetsFolder(View view, String str) {
        setImageAssetsFolder((ry3) view, str);
    }

    public /* bridge */ void setTextFiltersAndroid(View view, ReadableArray readableArray) {
        setTextFiltersAndroid((ry3) view, readableArray);
    }

    public /* bridge */ void setSourceDotLottieURI(View view, String str) {
        setSourceDotLottieURI((ry3) view, str);
    }

    public /* bridge */ void setSourceJson(View view, String str) {
        setSourceJson((ry3) view, str);
    }

    public /* bridge */ void setSourceURL(View view, String str) {
        setSourceURL((ry3) view, str);
    }

    public /* bridge */ void setApplyOpacityToLayersAndroid(View view, boolean z) {
        setApplyOpacityToLayersAndroid((ry3) view, z);
    }

    public /* bridge */ void setAutoPlay(View view, boolean z) {
        setAutoPlay((ry3) view, z);
    }

    public /* bridge */ void setEnableMergePathsAndroidForKitKatAndAbove(View view, boolean z) {
        setEnableMergePathsAndroidForKitKatAndAbove((ry3) view, z);
    }

    public /* bridge */ void setEnableSafeModeAndroid(View view, boolean z) {
        setEnableSafeModeAndroid((ry3) view, z);
    }

    public /* bridge */ void setLoop(View view, boolean z) {
        setLoop((ry3) view, z);
    }

    public /* bridge */ void setProgress(View view, float f) {
        setProgress((ry3) view, f);
    }

    public /* bridge */ void setSpeed(View view, double d) {
        setSpeed((ry3) view, d);
    }

    public /* bridge */ void pause(View view) {
        pause((ry3) view);
    }

    public /* bridge */ void reset(View view) {
        reset((ry3) view);
    }

    public /* bridge */ void resume(View view) {
        resume((ry3) view);
    }

    public /* bridge */ void setHardwareAccelerationAndroid(View view, boolean z) {
        setHardwareAccelerationAndroid((ry3) view, z);
    }

    public /* bridge */ void play(View view, int i, int i2) {
        play((ry3) view, i, i2);
    }

    public /* bridge */ void setSourceName(View view, String str) {
        setSourceName((ry3) view, str);
    }

    public /* bridge */ void setRenderMode(View view, String str) {
        setRenderMode((ry3) view, str);
    }

    public /* bridge */ void setResizeMode(View view, String str) {
        setResizeMode((ry3) view, str);
    }
}
