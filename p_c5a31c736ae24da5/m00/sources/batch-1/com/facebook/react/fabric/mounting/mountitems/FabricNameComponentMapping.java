package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.imageutils.JfifUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/FabricNameComponentMapping;", "", "<init>", "()V", "componentNames", "", "", "getFabricComponentName", "componentName", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class FabricNameComponentMapping {
    public static final FabricNameComponentMapping INSTANCE = new FabricNameComponentMapping();
    private static final Map<String, String> componentNames = x14.U(new Pair[]{new Pair("View", "RCTView"), new Pair("Image", "RCTImageView"), new Pair("ScrollView", "RCTScrollView"), new Pair("Slider", "RCTSlider"), new Pair("ModalHostView", "RCTModalHostView"), new Pair("Paragraph", "RCTText"), new Pair("SelectableParagraph", "RCTSelectableText"), new Pair("Text", "RCTText"), new Pair("RawText", "RCTRawText"), new Pair("ActivityIndicatorView", "AndroidProgressBar"), new Pair("ShimmeringView", "RKShimmeringView"), new Pair("TemplateView", "RCTTemplateView"), new Pair("AxialGradientView", "RCTAxialGradientView"), new Pair("Video", "RCTVideo"), new Pair("Map", "RCTMap"), new Pair("WebView", "RCTWebView"), new Pair("Keyframes", "RCTKeyframes"), new Pair("ImpressionTrackingView", "RCTImpressionTrackingView")});

    private FabricNameComponentMapping() {
    }

    public static final String getFabricComponentName(String componentName) {
        componentName.getClass();
        String str = componentNames.get(componentName);
        return str == null ? componentName : str;
    }
}
