package defpackage;

import android.view.View;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bk5 extends ko8 {
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk5(BaseViewManager baseViewManager, int i) {
        super(baseViewManager);
        this.z = i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void h1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    b = 0;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 1;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 2;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 3;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 4;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 5;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 6;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 7;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 8;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 9;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 10;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 11;
                }
                break;
            case 3769:
                if (str.equals("x1")) {
                    b = 12;
                }
                break;
            case 3770:
                if (str.equals("x2")) {
                    b = 13;
                }
                break;
            case 3800:
                if (str.equals("y1")) {
                    b = 14;
                }
                break;
            case 3801:
                if (str.equals("y2")) {
                    b = 15;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 16;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 17;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 18;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 19;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 20;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 21;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 22;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 23;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 24;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 25;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 26;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 27;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 28;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 29;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 30;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((qk5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((qk5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((qk5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 4:
                ((qk5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((qk5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((qk5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((qk5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 8:
                ((qk5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 9:
                ((qk5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 10:
                ((qk5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                ((qk5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 12:
                ((qk5) baseViewManager).setX1(view, new DynamicFromObject(obj));
                break;
            case 13:
                ((qk5) baseViewManager).setX2(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((qk5) baseViewManager).setY1(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((qk5) baseViewManager).setY2(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((qk5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 17:
                ((qk5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 18:
                ((qk5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((qk5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 20:
                ((qk5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 21:
                ((qk5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 22:
                ((qk5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 23:
                ((qk5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 24:
                ((qk5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((qk5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 26:
                ((qk5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 27:
                ((qk5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 28:
                ((qk5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 29:
                ((qk5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 30:
                ((qk5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void i1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1932235233:
                if (str.equals("gradientUnits")) {
                    b = 0;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 1;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 2;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 3;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 4;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 5;
                }
                break;
            case 3769:
                if (str.equals("x1")) {
                    b = 6;
                }
                break;
            case 3770:
                if (str.equals("x2")) {
                    b = 7;
                }
                break;
            case 3800:
                if (str.equals("y1")) {
                    b = 8;
                }
                break;
            case 3801:
                if (str.equals("y2")) {
                    b = 9;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 10;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 11;
                }
                break;
            case 89650992:
                if (str.equals("gradient")) {
                    b = 12;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 13;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 14;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 15;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 16;
                }
                break;
            case 1822665244:
                if (str.equals("gradientTransform")) {
                    b = 17;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 18;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((rk5) baseViewManager).setGradientUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case 2:
                ((rk5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((rk5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((rk5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((rk5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((rk5) baseViewManager).setX1(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((rk5) baseViewManager).setX2(view, new DynamicFromObject(obj));
                break;
            case 8:
                ((rk5) baseViewManager).setY1(view, new DynamicFromObject(obj));
                break;
            case 9:
                ((rk5) baseViewManager).setY2(view, new DynamicFromObject(obj));
                break;
            case 10:
                ((rk5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((rk5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 12:
                ((rk5) baseViewManager).setGradient(view, (ReadableArray) obj);
                break;
            case 13:
                ((rk5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 14:
                ((rk5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((rk5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((rk5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((rk5) baseViewManager).setGradientTransform(view, (ReadableArray) obj);
                break;
            case 18:
                ((rk5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void j1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1567958285:
                if (str.equals("vbHeight")) {
                    b = 0;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    b = 1;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 2;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 3;
                }
                break;
            case -1008621499:
                if (str.equals("orient")) {
                    b = 4;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 5;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 6;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 7;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 8;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b = 9;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 10;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 11;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 12;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 13;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 14;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 15;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b = 16;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 17;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    b = 18;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    b = 19;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 20;
                }
                break;
            case 3496485:
                if (str.equals("refX")) {
                    b = 21;
                }
                break;
            case 3496486:
                if (str.equals("refY")) {
                    b = 22;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 23;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    b = 24;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 25;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 26;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 27;
                }
                break;
            case 218785621:
                if (str.equals("markerUnits")) {
                    b = 28;
                }
                break;
            case 220478892:
                if (str.equals("markerWidth")) {
                    b = 29;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    b = 30;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    b = 31;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 32;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 33;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 34;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 35;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 36;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 37;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 38;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    b = 39;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 40;
                }
                break;
            case 2106883585:
                if (str.equals("markerHeight")) {
                    b = 41;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((sk5) baseViewManager).setVbHeight(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 1:
                ((sk5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((sk5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((sk5) baseViewManager).setOrient(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((sk5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 6:
                ((sk5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((sk5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 8:
                ((sk5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 9:
                ((sk5) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case 10:
                ((sk5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 11:
                ((sk5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 12:
                ((sk5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 13:
                ((sk5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 14:
                ((sk5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 15:
                ((sk5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((sk5) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 17:
                ((sk5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 18:
                ((sk5) baseViewManager).setMinX(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 19:
                ((sk5) baseViewManager).setMinY(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 20:
                ((sk5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 21:
                ((sk5) baseViewManager).setRefX(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((sk5) baseViewManager).setRefY(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((sk5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 24:
                ((sk5) baseViewManager).setAlign(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((sk5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 26:
                ((sk5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 27:
                ((sk5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 28:
                ((sk5) baseViewManager).setMarkerUnits(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((sk5) baseViewManager).setMarkerWidth(view, new DynamicFromObject(obj));
                break;
            case 30:
                ((sk5) baseViewManager).setVbWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 31:
                ((sk5) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((sk5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 33:
                ((sk5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 34:
                ((sk5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 35:
                ((sk5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 36:
                ((sk5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 37:
                ((sk5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 38:
                ((sk5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 39:
                ((sk5) baseViewManager).setMeetOrSlice(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 40:
                ((sk5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            case 41:
                ((sk5) baseViewManager).setMarkerHeight(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void k1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    b = 0;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 1;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    b = 2;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 3;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 4;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 5;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 6;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 7;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b = 8;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 9;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 10;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 11;
                }
                break;
            case -61221917:
                if (str.equals("maskUnits")) {
                    b = 12;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 13;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 14;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    b = 15;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    b = 16;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 17;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b = 18;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 19;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 20;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 21;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 22;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 23;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    b = 24;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 25;
                }
                break;
            case 275100742:
                if (str.equals("maskType")) {
                    b = 26;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    b = 27;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 28;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 29;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 30;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 31;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 32;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 33;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 34;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 35;
                }
                break;
            case 2037673858:
                if (str.equals("maskContentUnits")) {
                    b = 36;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((uk5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((uk5) baseViewManager).setHeight(view, new DynamicFromObject(obj));
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((uk5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((uk5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 5:
                ((uk5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((uk5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((uk5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 8:
                ((uk5) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case 9:
                ((uk5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 10:
                ((uk5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                ((uk5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 12:
                ((uk5) baseViewManager).setMaskUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 13:
                ((uk5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 14:
                ((uk5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 15:
                ((uk5) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((uk5) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 17:
                ((uk5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((uk5) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((uk5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 20:
                ((uk5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 21:
                ((uk5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 22:
                ((uk5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 23:
                ((uk5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 24:
                ((uk5) baseViewManager).setWidth(view, new DynamicFromObject(obj));
                break;
            case 25:
                ((uk5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 26:
                ((uk5) baseViewManager).setMaskType(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 27:
                ((uk5) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 28:
                ((uk5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 29:
                ((uk5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 30:
                ((uk5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 31:
                ((uk5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((uk5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 33:
                ((uk5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 34:
                ((uk5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 35:
                ((uk5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            case 36:
                ((uk5) baseViewManager).setMaskContentUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void l1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    b = 0;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 1;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 2;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 3;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 4;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 5;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 6;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 7;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 8;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 9;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 10;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 11;
                }
                break;
            case 100:
                if (str.equals("d")) {
                    b = 12;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 13;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 14;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 15;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 16;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 17;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 18;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 19;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 20;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 21;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 22;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 23;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 24;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 25;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 26;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 27;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((vk5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((vk5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((vk5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 4:
                ((vk5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((vk5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((vk5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((vk5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 8:
                ((vk5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 9:
                ((vk5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 10:
                ((vk5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                ((vk5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 12:
                ((vk5) baseViewManager).setD(view, obj != null ? (String) obj : null);
                break;
            case 13:
                ((vk5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((vk5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((vk5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((vk5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 17:
                ((vk5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 18:
                ((vk5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 19:
                ((vk5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 20:
                ((vk5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((vk5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((vk5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 23:
                ((vk5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 24:
                ((vk5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((vk5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 26:
                ((vk5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 27:
                ((vk5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void m1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1567958285:
                if (str.equals("vbHeight")) {
                    b = 0;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    b = 1;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 2;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    b = 3;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 4;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 5;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 6;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 7;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 8;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b = 9;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 10;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 11;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 12;
                }
                break;
            case -207800897:
                if (str.equals("patternUnits")) {
                    b = 13;
                }
                break;
            case -128680410:
                if (str.equals("patternContentUnits")) {
                    b = 14;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 15;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 16;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    b = 17;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    b = 18;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 19;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b = 20;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 21;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    b = 22;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    b = 23;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 24;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 25;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    b = 26;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 27;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 28;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    b = 29;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 30;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    b = 31;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    b = 32;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 33;
                }
                break;
            case 746561980:
                if (str.equals("patternTransform")) {
                    b = 34;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 35;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 36;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 37;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 38;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 39;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 40;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    b = 41;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 42;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((wk5) baseViewManager).setVbHeight(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 1:
                ((wk5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((wk5) baseViewManager).setHeight(view, new DynamicFromObject(obj));
                break;
            case 4:
                ((wk5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 5:
                ((wk5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 6:
                ((wk5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((wk5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 8:
                ((wk5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 9:
                ((wk5) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case 10:
                ((wk5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 11:
                ((wk5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 12:
                ((wk5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 13:
                ((wk5) baseViewManager).setPatternUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 14:
                ((wk5) baseViewManager).setPatternContentUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 15:
                ((wk5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((wk5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 17:
                ((wk5) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((wk5) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((wk5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 20:
                ((wk5) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((wk5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((wk5) baseViewManager).setMinX(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 23:
                ((wk5) baseViewManager).setMinY(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 24:
                ((wk5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((wk5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 26:
                ((wk5) baseViewManager).setAlign(view, obj != null ? (String) obj : null);
                break;
            case 27:
                ((wk5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 28:
                ((wk5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 29:
                ((wk5) baseViewManager).setWidth(view, new DynamicFromObject(obj));
                break;
            case 30:
                ((wk5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 31:
                ((wk5) baseViewManager).setVbWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((wk5) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 33:
                ((wk5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 34:
                ((wk5) baseViewManager).setPatternTransform(view, (ReadableArray) obj);
                break;
            case 35:
                ((wk5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 36:
                ((wk5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 37:
                ((wk5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 38:
                ((wk5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 39:
                ((wk5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 40:
                ((wk5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 41:
                ((wk5) baseViewManager).setMeetOrSlice(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 42:
                ((wk5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void n1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1932235233:
                if (str.equals("gradientUnits")) {
                    b = 0;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 1;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 2;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 3;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 4;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 5;
                }
                break;
            case 3189:
                if (str.equals("cx")) {
                    b = 6;
                }
                break;
            case 3190:
                if (str.equals("cy")) {
                    b = 7;
                }
                break;
            case 3282:
                if (str.equals("fx")) {
                    b = 8;
                }
                break;
            case 3283:
                if (str.equals("fy")) {
                    b = 9;
                }
                break;
            case 3654:
                if (str.equals("rx")) {
                    b = 10;
                }
                break;
            case 3655:
                if (str.equals("ry")) {
                    b = 11;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 12;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 13;
                }
                break;
            case 89650992:
                if (str.equals("gradient")) {
                    b = 14;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 15;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 16;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 17;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 18;
                }
                break;
            case 1822665244:
                if (str.equals("gradientTransform")) {
                    b = 19;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 20;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((xk5) baseViewManager).setGradientUnits(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj == null ? 1.0f : ((Double) obj).floatValue());
                break;
            case 2:
                ((xk5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((xk5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((xk5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((xk5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((xk5) baseViewManager).setCx(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((xk5) baseViewManager).setCy(view, new DynamicFromObject(obj));
                break;
            case 8:
                ((xk5) baseViewManager).setFx(view, new DynamicFromObject(obj));
                break;
            case 9:
                ((xk5) baseViewManager).setFy(view, new DynamicFromObject(obj));
                break;
            case 10:
                ((xk5) baseViewManager).setRx(view, new DynamicFromObject(obj));
                break;
            case 11:
                ((xk5) baseViewManager).setRy(view, new DynamicFromObject(obj));
                break;
            case 12:
                ((xk5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 13:
                ((xk5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 14:
                ((xk5) baseViewManager).setGradient(view, (ReadableArray) obj);
                break;
            case 15:
                ((xk5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((xk5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((xk5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 18:
                ((xk5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((xk5) baseViewManager).setGradientTransform(view, (ReadableArray) obj);
                break;
            case 20:
                ((xk5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void o1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    b = 0;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 1;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    b = 2;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 3;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 4;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 5;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 6;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 7;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 8;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 9;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 10;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 11;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 12;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    b = 13;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    b = 14;
                }
                break;
            case 3654:
                if (str.equals("rx")) {
                    b = 15;
                }
                break;
            case 3655:
                if (str.equals("ry")) {
                    b = 16;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 17;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 18;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 19;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 20;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 21;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 22;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    b = 23;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 24;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 25;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 26;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 27;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 28;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 29;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 30;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 31;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 32;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((yk5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((yk5) baseViewManager).setHeight(view, new DynamicFromObject(obj));
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((yk5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((yk5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 5:
                ((yk5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((yk5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((yk5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 8:
                ((yk5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 9:
                ((yk5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 10:
                ((yk5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((yk5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 12:
                ((yk5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 13:
                ((yk5) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((yk5) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((yk5) baseViewManager).setRx(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((yk5) baseViewManager).setRy(view, new DynamicFromObject(obj));
                break;
            case 17:
                ((yk5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((yk5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((yk5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 20:
                ((yk5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 21:
                ((yk5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 22:
                ((yk5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 23:
                ((yk5) baseViewManager).setWidth(view, new DynamicFromObject(obj));
                break;
            case 24:
                ((yk5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((yk5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 26:
                ((yk5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 27:
                ((yk5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((yk5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 29:
                ((yk5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 30:
                ((yk5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 31:
                ((yk5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((yk5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void p1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -2064426617:
                if (str.equals("bbHeight")) {
                    b = 0;
                }
                break;
            case -1989576717:
                if (str.equals("borderRightColor")) {
                    b = 1;
                }
                break;
            case -1697814026:
                if (str.equals("backfaceVisibility")) {
                    b = 2;
                }
                break;
            case -1567958285:
                if (str.equals("vbHeight")) {
                    b = 3;
                }
                break;
            case -1470826662:
                if (str.equals("borderTopColor")) {
                    b = 4;
                }
                break;
            case -1308858324:
                if (str.equals("borderBottomColor")) {
                    b = 5;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    b = 6;
                }
                break;
            case -1141400650:
                if (str.equals("accessible")) {
                    b = 7;
                }
                break;
            case -1122140597:
                if (str.equals("borderTopStartRadius")) {
                    b = 8;
                }
                break;
            case -867333731:
                if (str.equals("borderBottomStartRadius")) {
                    b = 9;
                }
                break;
            case -679581037:
                if (str.equals("hasTVPreferredFocus")) {
                    b = 10;
                }
                break;
            case -631506969:
                if (str.equals("nextFocusDown")) {
                    b = 11;
                }
                break;
            case -631278772:
                if (str.equals("nextFocusLeft")) {
                    b = 12;
                }
                break;
            case -483490364:
                if (str.equals("borderTopEndRadius")) {
                    b = 13;
                }
                break;
            case -329721498:
                if (str.equals("bbWidth")) {
                    b = 14;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 15;
                }
                break;
            case -252105751:
                if (str.equals("removeClippedSubviews")) {
                    b = 16;
                }
                break;
            case -242276144:
                if (str.equals("borderLeftColor")) {
                    b = 17;
                }
                break;
            case -223134121:
                if (str.equals("borderStartEndRadius")) {
                    b = 18;
                }
                break;
            case -148030058:
                if (str.equals("borderBottomEndRadius")) {
                    b = 19;
                }
                break;
            case -109689771:
                if (str.equals("nativeForegroundAndroid")) {
                    b = 20;
                }
                break;
            case -27894242:
                if (str.equals("borderStartStartRadius")) {
                    b = 21;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    b = 22;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    b = 23;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    b = 24;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 25;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    b = 26;
                }
                break;
            case 306963138:
                if (str.equals("borderBlockStartColor")) {
                    b = 27;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    b = 28;
                }
                break;
            case 503397728:
                if (str.equals("nextFocusForward")) {
                    b = 29;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    b = 30;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    b = 31;
                }
                break;
            case 660795168:
                if (str.equals("nextFocusUp")) {
                    b = 32;
                }
                break;
            case 684610594:
                if (str.equals("borderBlockColor")) {
                    b = 33;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    b = 34;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    b = 35;
                }
                break;
            case 762983977:
                if (str.equals("borderBlockEndColor")) {
                    b = 36;
                }
                break;
            case 910681861:
                if (str.equals("borderEndStartRadius")) {
                    b = 37;
                }
                break;
            case 926871597:
                if (str.equals("hitSlop")) {
                    b = 38;
                }
                break;
            case 1220735892:
                if (str.equals("borderEndColor")) {
                    b = 39;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    b = 40;
                }
                break;
            case 1629011506:
                if (str.equals("focusable")) {
                    b = 41;
                }
                break;
            case 1667773924:
                if (str.equals("needsOffscreenAlphaCompositing")) {
                    b = 42;
                }
                break;
            case 1735382270:
                if (str.equals("borderEndEndRadius")) {
                    b = 43;
                }
                break;
            case 1747724810:
                if (str.equals("nativeBackgroundAndroid")) {
                    b = 44;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    b = 45;
                }
                break;
            case 1910855543:
                if (str.equals("nextFocusRight")) {
                    b = 46;
                }
                break;
            case 2119889261:
                if (str.equals("borderStartColor")) {
                    b = 47;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((zk5) baseViewManager).setBbHeight(view, new DynamicFromObject(obj));
                break;
            case 1:
                ((zk5) baseViewManager).setBorderRightColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 2:
                ((zk5) baseViewManager).setBackfaceVisibility(view, obj != null ? (String) obj : null);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((zk5) baseViewManager).setVbHeight(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 4:
                ((zk5) baseViewManager).setBorderTopColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 5:
                ((zk5) baseViewManager).setBorderBottomColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 6:
                ((zk5) baseViewManager).setBorderTopLeftRadius(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((zk5) baseViewManager).setAccessible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 8:
                ((zk5) baseViewManager).setBorderTopStartRadius(view, new DynamicFromObject(obj));
                break;
            case 9:
                ((zk5) baseViewManager).setBorderBottomStartRadius(view, new DynamicFromObject(obj));
                break;
            case 10:
                ((zk5) baseViewManager).setHasTVPreferredFocus(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 11:
                ((zk5) baseViewManager).setNextFocusDown(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 12:
                ((zk5) baseViewManager).setNextFocusLeft(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 13:
                ((zk5) baseViewManager).setBorderTopEndRadius(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((zk5) baseViewManager).setBbWidth(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((zk5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((zk5) baseViewManager).setRemoveClippedSubviews(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 17:
                ((zk5) baseViewManager).setBorderLeftColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 18:
                ((zk5) baseViewManager).setBorderStartEndRadius(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((zk5) baseViewManager).setBorderBottomEndRadius(view, new DynamicFromObject(obj));
                break;
            case 20:
                ((zk5) baseViewManager).setNativeForegroundAndroid(view, (ReadableMap) obj);
                break;
            case 21:
                ((zk5) baseViewManager).setBorderStartStartRadius(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((zk5) baseViewManager).setMinX(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 23:
                ((zk5) baseViewManager).setMinY(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 24:
                ((zk5) baseViewManager).setAlign(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((zk5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 26:
                ((zk5) baseViewManager).setVbWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 27:
                ((zk5) baseViewManager).setBorderBlockStartColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 28:
                ((zk5) baseViewManager).setBorderTopRightRadius(view, new DynamicFromObject(obj));
                break;
            case 29:
                ((zk5) baseViewManager).setNextFocusForward(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 30:
                ((zk5) baseViewManager).setBorderBottomLeftRadius(view, new DynamicFromObject(obj));
                break;
            case 31:
                ((zk5) baseViewManager).setBorderBottomRightRadius(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((zk5) baseViewManager).setNextFocusUp(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 33:
                ((zk5) baseViewManager).setBorderBlockColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 34:
                ((zk5) baseViewManager).setBorderColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 35:
                ((zk5) baseViewManager).setBorderStyle(view, obj != null ? (String) obj : null);
                break;
            case 36:
                ((zk5) baseViewManager).setBorderBlockEndColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 37:
                ((zk5) baseViewManager).setBorderEndStartRadius(view, new DynamicFromObject(obj));
                break;
            case 38:
                ((zk5) baseViewManager).setHitSlop(view, new DynamicFromObject(obj));
                break;
            case 39:
                ((zk5) baseViewManager).setBorderEndColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 40:
                ((zk5) baseViewManager).setBorderRadius(view, new DynamicFromObject(obj));
                break;
            case 41:
                ((zk5) baseViewManager).setFocusable(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 42:
                ((zk5) baseViewManager).setNeedsOffscreenAlphaCompositing(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 43:
                ((zk5) baseViewManager).setBorderEndEndRadius(view, new DynamicFromObject(obj));
                break;
            case 44:
                ((zk5) baseViewManager).setNativeBackgroundAndroid(view, (ReadableMap) obj);
                break;
            case 45:
                ((zk5) baseViewManager).setMeetOrSlice(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 46:
                ((zk5) baseViewManager).setNextFocusRight(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 47:
                ((zk5) baseViewManager).setBorderStartColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void q1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1567958285:
                if (str.equals("vbHeight")) {
                    b = 0;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    b = 1;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 2;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 3;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 4;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 5;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 6;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 7;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b = 8;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 9;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 10;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 11;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 12;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 13;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 14;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b = 15;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 16;
                }
                break;
            case 3351622:
                if (str.equals("minX")) {
                    b = 17;
                }
                break;
            case 3351623:
                if (str.equals("minY")) {
                    b = 18;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 19;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 20;
                }
                break;
            case 92903173:
                if (str.equals("align")) {
                    b = 21;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 22;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 23;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 24;
                }
                break;
            case 240482938:
                if (str.equals("vbWidth")) {
                    b = 25;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    b = 26;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 27;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 28;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 29;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 30;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 31;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 32;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 33;
                }
                break;
            case 1908075304:
                if (str.equals("meetOrSlice")) {
                    b = 34;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 35;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((al5) baseViewManager).setVbHeight(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 1:
                ((al5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((al5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((al5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 5:
                ((al5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((al5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((al5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 8:
                ((al5) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case 9:
                ((al5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 10:
                ((al5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                ((al5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 12:
                ((al5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 13:
                ((al5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 14:
                ((al5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((al5) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((al5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((al5) baseViewManager).setMinX(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 18:
                ((al5) baseViewManager).setMinY(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 19:
                ((al5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 20:
                ((al5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 21:
                ((al5) baseViewManager).setAlign(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((al5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 23:
                ((al5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 24:
                ((al5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((al5) baseViewManager).setVbWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 26:
                ((al5) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 27:
                ((al5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 28:
                ((al5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((al5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 30:
                ((al5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 31:
                ((al5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((al5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 33:
                ((al5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 34:
                ((al5) baseViewManager).setMeetOrSlice(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 35:
                ((al5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void r1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1603134955:
                if (str.equals("lengthAdjust")) {
                    b = 0;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    b = 1;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 2;
                }
                break;
            case -1171891896:
                if (str.equals("alignmentBaseline")) {
                    b = 3;
                }
                break;
            case -1139902161:
                if (str.equals("verticalAlign")) {
                    b = 4;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 5;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 6;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 7;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 8;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    b = 9;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 10;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b = 11;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 12;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 13;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 14;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 15;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 16;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    b = 17;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    b = 18;
                }
                break;
            case 3220:
                if (str.equals("dx")) {
                    b = 19;
                }
                break;
            case 3221:
                if (str.equals("dy")) {
                    b = 20;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 21;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b = 22;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 23;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 24;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 25;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 26;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 27;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 28;
                }
                break;
            case 275888445:
                if (str.equals("baselineShift")) {
                    b = 29;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    b = 30;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 31;
                }
                break;
            case 778043962:
                if (str.equals("inlineSize")) {
                    b = 32;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 33;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 34;
                }
                break;
            case 951530617:
                if (str.equals("content")) {
                    b = 35;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 36;
                }
                break;
            case 1637488243:
                if (str.equals("textLength")) {
                    b = 37;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 38;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 39;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 40;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 41;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((bl5) baseViewManager).setLengthAdjust(view, obj != null ? (String) obj : null);
                break;
            case 1:
                ((bl5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((bl5) baseViewManager).setAlignmentBaseline(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((bl5) baseViewManager).setVerticalAlign(view, new DynamicFromObject(obj));
                break;
            case 5:
                ((bl5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 6:
                ((bl5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 7:
                ((bl5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 8:
                ((bl5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 9:
                ((bl5) baseViewManager).setRotate(view, new DynamicFromObject(obj));
                break;
            case 10:
                ((bl5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 11:
                ((bl5) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case 12:
                ((bl5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 13:
                ((bl5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 14:
                ((bl5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((bl5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((bl5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 17:
                ((bl5) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((bl5) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((bl5) baseViewManager).setDx(view, new DynamicFromObject(obj));
                break;
            case 20:
                ((bl5) baseViewManager).setDy(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((bl5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((bl5) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((bl5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((bl5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((bl5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 26:
                ((bl5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 27:
                ((bl5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((bl5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((bl5) baseViewManager).setBaselineShift(view, new DynamicFromObject(obj));
                break;
            case 30:
                ((bl5) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 31:
                ((bl5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((bl5) baseViewManager).setInlineSize(view, new DynamicFromObject(obj));
                break;
            case 33:
                ((bl5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 34:
                ((bl5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 35:
                ((bl5) baseViewManager).setContent(view, obj != null ? (String) obj : null);
                break;
            case 36:
                ((bl5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 37:
                ((bl5) baseViewManager).setTextLength(view, new DynamicFromObject(obj));
                break;
            case 38:
                ((bl5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 39:
                ((bl5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 40:
                ((bl5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 41:
                ((bl5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void s1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1603134955:
                if (str.equals("lengthAdjust")) {
                    b = 0;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    b = 1;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 2;
                }
                break;
            case -1171891896:
                if (str.equals("alignmentBaseline")) {
                    b = 3;
                }
                break;
            case -1139902161:
                if (str.equals("verticalAlign")) {
                    b = 4;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 5;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 6;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 7;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 8;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    b = 9;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 10;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b = 11;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 12;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 13;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 14;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 15;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 16;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    b = 17;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    b = 18;
                }
                break;
            case 3220:
                if (str.equals("dx")) {
                    b = 19;
                }
                break;
            case 3221:
                if (str.equals("dy")) {
                    b = 20;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 21;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b = 22;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 23;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 24;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 25;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 26;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 27;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 28;
                }
                break;
            case 275888445:
                if (str.equals("baselineShift")) {
                    b = 29;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    b = 30;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 31;
                }
                break;
            case 778043962:
                if (str.equals("inlineSize")) {
                    b = 32;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 33;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 34;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 35;
                }
                break;
            case 1637488243:
                if (str.equals("textLength")) {
                    b = 36;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 37;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 38;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 39;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 40;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((cl5) baseViewManager).setLengthAdjust(view, obj != null ? (String) obj : null);
                break;
            case 1:
                ((cl5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 2:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((cl5) baseViewManager).setAlignmentBaseline(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((cl5) baseViewManager).setVerticalAlign(view, new DynamicFromObject(obj));
                break;
            case 5:
                ((cl5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 6:
                ((cl5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 7:
                ((cl5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 8:
                ((cl5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 9:
                ((cl5) baseViewManager).setRotate(view, new DynamicFromObject(obj));
                break;
            case 10:
                ((cl5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 11:
                ((cl5) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case 12:
                ((cl5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 13:
                ((cl5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 14:
                ((cl5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((cl5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((cl5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 17:
                ((cl5) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 18:
                ((cl5) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 19:
                ((cl5) baseViewManager).setDx(view, new DynamicFromObject(obj));
                break;
            case 20:
                ((cl5) baseViewManager).setDy(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((cl5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((cl5) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((cl5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((cl5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 25:
                ((cl5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 26:
                ((cl5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 27:
                ((cl5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((cl5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((cl5) baseViewManager).setBaselineShift(view, new DynamicFromObject(obj));
                break;
            case 30:
                ((cl5) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 31:
                ((cl5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((cl5) baseViewManager).setInlineSize(view, new DynamicFromObject(obj));
                break;
            case 33:
                ((cl5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 34:
                ((cl5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 35:
                ((cl5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 36:
                ((cl5) baseViewManager).setTextLength(view, new DynamicFromObject(obj));
                break;
            case 37:
                ((cl5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 38:
                ((cl5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 39:
                ((cl5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 40:
                ((cl5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void t1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -2012158909:
                if (str.equals("spacing")) {
                    b = 0;
                }
                break;
            case -1993948267:
                if (str.equals("startOffset")) {
                    b = 1;
                }
                break;
            case -1603134955:
                if (str.equals("lengthAdjust")) {
                    b = 2;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    b = 3;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 4;
                }
                break;
            case -1171891896:
                if (str.equals("alignmentBaseline")) {
                    b = 5;
                }
                break;
            case -1139902161:
                if (str.equals("verticalAlign")) {
                    b = 6;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 7;
                }
                break;
            case -1077554975:
                if (str.equals("method")) {
                    b = 8;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 9;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 10;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 11;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    b = 12;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 13;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    b = 14;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 15;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 16;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 17;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 18;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 19;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    b = 20;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    b = 21;
                }
                break;
            case 3220:
                if (str.equals("dx")) {
                    b = 22;
                }
                break;
            case 3221:
                if (str.equals("dy")) {
                    b = 23;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 24;
                }
                break;
            case 3148879:
                if (str.equals("font")) {
                    b = 25;
                }
                break;
            case 3211051:
                if (str.equals("href")) {
                    b = 26;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 27;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 28;
                }
                break;
            case 3530071:
                if (str.equals("side")) {
                    b = 29;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 30;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 31;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 32;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 33;
                }
                break;
            case 275888445:
                if (str.equals("baselineShift")) {
                    b = 34;
                }
                break;
            case 365601008:
                if (str.equals("fontSize")) {
                    b = 35;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 36;
                }
                break;
            case 778043962:
                if (str.equals("inlineSize")) {
                    b = 37;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 38;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 39;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 40;
                }
                break;
            case 1054434908:
                if (str.equals("midLine")) {
                    b = 41;
                }
                break;
            case 1637488243:
                if (str.equals("textLength")) {
                    b = 42;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 43;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 44;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 45;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 46;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((dl5) baseViewManager).setSpacing(view, obj != null ? (String) obj : null);
                break;
            case 1:
                ((dl5) baseViewManager).setStartOffset(view, new DynamicFromObject(obj));
                break;
            case 2:
                ((dl5) baseViewManager).setLengthAdjust(view, obj != null ? (String) obj : null);
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((dl5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 4:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 5:
                ((dl5) baseViewManager).setAlignmentBaseline(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((dl5) baseViewManager).setVerticalAlign(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((dl5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 8:
                ((dl5) baseViewManager).setMethod(view, obj != null ? (String) obj : null);
                break;
            case 9:
                ((dl5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 10:
                ((dl5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((dl5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 12:
                ((dl5) baseViewManager).setRotate(view, new DynamicFromObject(obj));
                break;
            case 13:
                ((dl5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((dl5) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((dl5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((dl5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 17:
                ((dl5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 18:
                ((dl5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 19:
                ((dl5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 20:
                ((dl5) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 21:
                ((dl5) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 22:
                ((dl5) baseViewManager).setDx(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((dl5) baseViewManager).setDy(view, new DynamicFromObject(obj));
                break;
            case 24:
                ((dl5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 25:
                ((dl5) baseViewManager).setFont(view, new DynamicFromObject(obj));
                break;
            case 26:
                ((dl5) baseViewManager).setHref(view, obj != null ? (String) obj : null);
                break;
            case 27:
                ((dl5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 28:
                ((dl5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((dl5) baseViewManager).setSide(view, obj != null ? (String) obj : null);
                break;
            case 30:
                ((dl5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 31:
                ((dl5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((dl5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 33:
                ((dl5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 34:
                ((dl5) baseViewManager).setBaselineShift(view, new DynamicFromObject(obj));
                break;
            case 35:
                ((dl5) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                break;
            case 36:
                ((dl5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 37:
                ((dl5) baseViewManager).setInlineSize(view, new DynamicFromObject(obj));
                break;
            case 38:
                ((dl5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 39:
                ((dl5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 40:
                ((dl5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 41:
                ((dl5) baseViewManager).setMidLine(view, obj != null ? (String) obj : null);
                break;
            case 42:
                ((dl5) baseViewManager).setTextLength(view, new DynamicFromObject(obj));
                break;
            case 43:
                ((dl5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 44:
                ((dl5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 45:
                ((dl5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 46:
                ((dl5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void u1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    b = 0;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 1;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    b = 2;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 3;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 4;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 5;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 6;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 7;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 8;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 9;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 10;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 11;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 12;
                }
                break;
            case 120:
                if (str.equals("x")) {
                    b = 13;
                }
                break;
            case 121:
                if (str.equals("y")) {
                    b = 14;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 15;
                }
                break;
            case 3211051:
                if (str.equals("href")) {
                    b = 16;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 17;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 18;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 19;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 20;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 21;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    b = 22;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 23;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 24;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 25;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 26;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 27;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 28;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 29;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 30;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 31;
                }
                break;
        }
        switch (b) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((el5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case 1:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((el5) baseViewManager).setHeight(view, new DynamicFromObject(obj));
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((el5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 4:
                ((el5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 5:
                ((el5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((el5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((el5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 8:
                ((el5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 9:
                ((el5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 10:
                ((el5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((el5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 12:
                ((el5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 13:
                ((el5) baseViewManager).setX(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((el5) baseViewManager).setY(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((el5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                ((el5) baseViewManager).setHref(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((el5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 18:
                ((el5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 19:
                ((el5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 20:
                ((el5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 21:
                ((el5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 22:
                ((el5) baseViewManager).setWidth(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((el5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((el5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 25:
                ((el5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 26:
                ((el5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 27:
                ((el5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((el5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 29:
                ((el5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 30:
                ((el5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 31:
                ((el5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ko8, defpackage.yw7
    public void o0(View view, String str, Object obj) {
        byte b = 8;
        byte b2 = 7;
        byte b3 = 6;
        switch (this.z) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                BaseViewManager baseViewManager = (BaseViewManager) this.y;
                str.getClass();
                switch (str) {
                    case "filter":
                        ((ck5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                        break;
                    case "opacity":
                        baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "matrix":
                        ((ck5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                        break;
                    case "propList":
                        ((ck5) baseViewManager).setPropList(view, (ReadableArray) obj);
                        break;
                    case "markerEnd":
                        ((ck5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                        break;
                    case "markerMid":
                        ((ck5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                        break;
                    case "stroke":
                        ((ck5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                        break;
                    case "fontWeight":
                        ((ck5) baseViewManager).setFontWeight(view, new DynamicFromObject(obj));
                        break;
                    case "fillRule":
                        ((ck5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                        break;
                    case "strokeOpacity":
                        ((ck5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "pointerEvents":
                        ((ck5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                        break;
                    case "fillOpacity":
                        ((ck5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "strokeDashoffset":
                        ((ck5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "fill":
                        ((ck5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                        break;
                    case "font":
                        ((ck5) baseViewManager).setFont(view, new DynamicFromObject(obj));
                        break;
                    case "mask":
                        ((ck5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                        break;
                    case "name":
                        ((ck5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeMiterlimit":
                        ((ck5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "color":
                        ((ck5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case "vectorEffect":
                        ((ck5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "markerStart":
                        ((ck5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                        break;
                    case "fontSize":
                        ((ck5) baseViewManager).setFontSize(view, new DynamicFromObject(obj));
                        break;
                    case "strokeDasharray":
                        ((ck5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                        break;
                    case "clipPath":
                        ((ck5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                        break;
                    case "clipRule":
                        ((ck5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "strokeLinecap":
                        ((ck5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "display":
                        ((ck5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeLinejoin":
                        ((ck5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "responsible":
                        ((ck5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case "strokeWidth":
                        ((ck5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 1:
                BaseViewManager baseViewManager2 = (BaseViewManager) this.y;
                str.getClass();
                switch (str) {
                    case "opacity":
                        baseViewManager2.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "matrix":
                        ((dk5) baseViewManager2).setMatrix(view, (ReadableArray) obj);
                        break;
                    case "markerEnd":
                        ((dk5) baseViewManager2).setMarkerEnd(view, obj != null ? (String) obj : null);
                        break;
                    case "markerMid":
                        ((dk5) baseViewManager2).setMarkerMid(view, obj != null ? (String) obj : null);
                        break;
                    case "pointerEvents":
                        ((dk5) baseViewManager2).setPointerEvents(view, obj != null ? (String) obj : null);
                        break;
                    case "mask":
                        ((dk5) baseViewManager2).setMask(view, obj != null ? (String) obj : null);
                        break;
                    case "name":
                        ((dk5) baseViewManager2).setName(view, obj != null ? (String) obj : null);
                        break;
                    case "markerStart":
                        ((dk5) baseViewManager2).setMarkerStart(view, obj != null ? (String) obj : null);
                        break;
                    case "clipPath":
                        ((dk5) baseViewManager2).setClipPath(view, obj != null ? (String) obj : null);
                        break;
                    case "clipRule":
                        ((dk5) baseViewManager2).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "display":
                        ((dk5) baseViewManager2).setDisplay(view, obj != null ? (String) obj : null);
                        break;
                    case "responsible":
                        ((dk5) baseViewManager2).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 2:
                BaseViewManager baseViewManager3 = (BaseViewManager) this.y;
                str.getClass();
                switch (str) {
                    case "filter":
                        ((ek5) baseViewManager3).setFilter(view, obj != null ? (String) obj : null);
                        break;
                    case "opacity":
                        baseViewManager3.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "matrix":
                        ((ek5) baseViewManager3).setMatrix(view, (ReadableArray) obj);
                        break;
                    case "propList":
                        ((ek5) baseViewManager3).setPropList(view, (ReadableArray) obj);
                        break;
                    case "markerEnd":
                        ((ek5) baseViewManager3).setMarkerEnd(view, obj != null ? (String) obj : null);
                        break;
                    case "markerMid":
                        ((ek5) baseViewManager3).setMarkerMid(view, obj != null ? (String) obj : null);
                        break;
                    case "stroke":
                        ((ek5) baseViewManager3).setStroke(view, new DynamicFromObject(obj));
                        break;
                    case "fillRule":
                        ((ek5) baseViewManager3).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                        break;
                    case "strokeOpacity":
                        ((ek5) baseViewManager3).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "pointerEvents":
                        ((ek5) baseViewManager3).setPointerEvents(view, obj != null ? (String) obj : null);
                        break;
                    case "fillOpacity":
                        ((ek5) baseViewManager3).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "strokeDashoffset":
                        ((ek5) baseViewManager3).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "cx":
                        ((ek5) baseViewManager3).setCx(view, new DynamicFromObject(obj));
                        break;
                    case "cy":
                        ((ek5) baseViewManager3).setCy(view, new DynamicFromObject(obj));
                        break;
                    case "rx":
                        ((ek5) baseViewManager3).setRx(view, new DynamicFromObject(obj));
                        break;
                    case "ry":
                        ((ek5) baseViewManager3).setRy(view, new DynamicFromObject(obj));
                        break;
                    case "fill":
                        ((ek5) baseViewManager3).setFill(view, new DynamicFromObject(obj));
                        break;
                    case "mask":
                        ((ek5) baseViewManager3).setMask(view, obj != null ? (String) obj : null);
                        break;
                    case "name":
                        ((ek5) baseViewManager3).setName(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeMiterlimit":
                        ((ek5) baseViewManager3).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "color":
                        ((ek5) baseViewManager3).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case "vectorEffect":
                        ((ek5) baseViewManager3).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "markerStart":
                        ((ek5) baseViewManager3).setMarkerStart(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeDasharray":
                        ((ek5) baseViewManager3).setStrokeDasharray(view, new DynamicFromObject(obj));
                        break;
                    case "clipPath":
                        ((ek5) baseViewManager3).setClipPath(view, obj != null ? (String) obj : null);
                        break;
                    case "clipRule":
                        ((ek5) baseViewManager3).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "strokeLinecap":
                        ((ek5) baseViewManager3).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "display":
                        ((ek5) baseViewManager3).setDisplay(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeLinejoin":
                        ((ek5) baseViewManager3).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "responsible":
                        ((ek5) baseViewManager3).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case "strokeWidth":
                        ((ek5) baseViewManager3).setStrokeWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                BaseViewManager baseViewManager4 = (BaseViewManager) this.y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1221029593:
                        b2 = !str.equals("height") ? (byte) -1 : (byte) 0;
                        break;
                    case -934426595:
                        b2 = !str.equals("result") ? (byte) -1 : (byte) 1;
                        break;
                    case 120:
                        b2 = !str.equals("x") ? (byte) -1 : (byte) 2;
                        break;
                    case 121:
                        b2 = !str.equals("y") ? (byte) -1 : (byte) 3;
                        break;
                    case 104364:
                        b2 = !str.equals("in1") ? (byte) -1 : (byte) 4;
                        break;
                    case 104365:
                        b2 = !str.equals("in2") ? (byte) -1 : (byte) 5;
                        break;
                    case 3357091:
                        b2 = !str.equals("mode") ? (byte) -1 : (byte) 6;
                        break;
                    case 113126854:
                        if (!str.equals("width")) {
                            b2 = -1;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        ((fk5) baseViewManager4).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case 1:
                        ((fk5) baseViewManager4).setResult(view, obj != null ? (String) obj : null);
                        break;
                    case 2:
                        ((fk5) baseViewManager4).setX(view, new DynamicFromObject(obj));
                        break;
                    case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                        ((fk5) baseViewManager4).setY(view, new DynamicFromObject(obj));
                        break;
                    case 4:
                        ((fk5) baseViewManager4).setIn1(view, obj != null ? (String) obj : null);
                        break;
                    case 5:
                        ((fk5) baseViewManager4).setIn2(view, obj != null ? (String) obj : null);
                        break;
                    case 6:
                        ((fk5) baseViewManager4).setMode(view, (String) obj);
                        break;
                    case 7:
                        ((fk5) baseViewManager4).setWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 4:
                BaseViewManager baseViewManager5 = (BaseViewManager) this.y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1221029593:
                        b2 = !str.equals("height") ? (byte) -1 : (byte) 0;
                        break;
                    case -934426595:
                        b2 = !str.equals("result") ? (byte) -1 : (byte) 1;
                        break;
                    case -823812830:
                        b2 = !str.equals("values") ? (byte) -1 : (byte) 2;
                        break;
                    case 120:
                        b2 = !str.equals("x") ? (byte) -1 : (byte) 3;
                        break;
                    case 121:
                        b2 = !str.equals("y") ? (byte) -1 : (byte) 4;
                        break;
                    case 104364:
                        b2 = !str.equals("in1") ? (byte) -1 : (byte) 5;
                        break;
                    case 3575610:
                        b2 = !str.equals("type") ? (byte) -1 : (byte) 6;
                        break;
                    case 113126854:
                        if (!str.equals("width")) {
                            b2 = -1;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        ((gk5) baseViewManager5).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case 1:
                        ((gk5) baseViewManager5).setResult(view, obj != null ? (String) obj : null);
                        break;
                    case 2:
                        ((gk5) baseViewManager5).setValues(view, (ReadableArray) obj);
                        break;
                    case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                        ((gk5) baseViewManager5).setX(view, new DynamicFromObject(obj));
                        break;
                    case 4:
                        ((gk5) baseViewManager5).setY(view, new DynamicFromObject(obj));
                        break;
                    case 5:
                        ((gk5) baseViewManager5).setIn1(view, obj != null ? (String) obj : null);
                        break;
                    case 6:
                        ((gk5) baseViewManager5).setType(view, (String) obj);
                        break;
                    case 7:
                        ((gk5) baseViewManager5).setWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 5:
                BaseViewManager baseViewManager6 = (BaseViewManager) this.y;
                str.getClass();
                switch (str) {
                    case "height":
                        ((hk5) baseViewManager6).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case "result":
                        ((hk5) baseViewManager6).setResult(view, obj != null ? (String) obj : null);
                        break;
                    case "x":
                        ((hk5) baseViewManager6).setX(view, new DynamicFromObject(obj));
                        break;
                    case "y":
                        ((hk5) baseViewManager6).setY(view, new DynamicFromObject(obj));
                        break;
                    case "k1":
                        ((hk5) baseViewManager6).setK1(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "k2":
                        ((hk5) baseViewManager6).setK2(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "k3":
                        ((hk5) baseViewManager6).setK3(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "k4":
                        ((hk5) baseViewManager6).setK4(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "in1":
                        ((hk5) baseViewManager6).setIn1(view, obj != null ? (String) obj : null);
                        break;
                    case "in2":
                        ((hk5) baseViewManager6).setIn2(view, obj != null ? (String) obj : null);
                        break;
                    case "width":
                        ((hk5) baseViewManager6).setWidth(view, new DynamicFromObject(obj));
                        break;
                    case "operator1":
                        ((hk5) baseViewManager6).setOperator1(view, (String) obj);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 6:
                BaseViewManager baseViewManager7 = (BaseViewManager) this.y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1960777211:
                        b3 = !str.equals("floodColor") ? (byte) -1 : (byte) 0;
                        break;
                    case -1221029593:
                        b3 = !str.equals("height") ? (byte) -1 : (byte) 1;
                        break;
                    case -1033006547:
                        b3 = !str.equals("floodOpacity") ? (byte) -1 : (byte) 2;
                        break;
                    case -934426595:
                        b3 = !str.equals("result") ? (byte) -1 : (byte) 3;
                        break;
                    case 120:
                        b3 = !str.equals("x") ? (byte) -1 : (byte) 4;
                        break;
                    case 121:
                        b3 = !str.equals("y") ? (byte) -1 : (byte) 5;
                        break;
                    case 113126854:
                        if (!str.equals("width")) {
                            b3 = -1;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                switch (b3) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        ((ik5) baseViewManager7).setFloodColor(view, new DynamicFromObject(obj));
                        break;
                    case 1:
                        ((ik5) baseViewManager7).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case 2:
                        ((ik5) baseViewManager7).setFloodOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                        ((ik5) baseViewManager7).setResult(view, obj != null ? (String) obj : null);
                        break;
                    case 4:
                        ((ik5) baseViewManager7).setX(view, new DynamicFromObject(obj));
                        break;
                    case 5:
                        ((ik5) baseViewManager7).setY(view, new DynamicFromObject(obj));
                        break;
                    case 6:
                        ((ik5) baseViewManager7).setWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 7:
                BaseViewManager baseViewManager8 = (BaseViewManager) this.y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1221029593:
                        b = !str.equals("height") ? (byte) -1 : (byte) 0;
                        break;
                    case -934426595:
                        b = !str.equals("result") ? (byte) -1 : (byte) 1;
                        break;
                    case 120:
                        b = !str.equals("x") ? (byte) -1 : (byte) 2;
                        break;
                    case 121:
                        b = !str.equals("y") ? (byte) -1 : (byte) 3;
                        break;
                    case 104364:
                        b = !str.equals("in1") ? (byte) -1 : (byte) 4;
                        break;
                    case 113126854:
                        b = !str.equals("width") ? (byte) -1 : (byte) 5;
                        break;
                    case 1530721536:
                        b = !str.equals("edgeMode") ? (byte) -1 : (byte) 6;
                        break;
                    case 1837475450:
                        b = !str.equals("stdDeviationX") ? (byte) -1 : (byte) 7;
                        break;
                    case 1837475451:
                        if (!str.equals("stdDeviationY")) {
                            b = -1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        ((jk5) baseViewManager8).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case 1:
                        ((jk5) baseViewManager8).setResult(view, obj != null ? (String) obj : null);
                        break;
                    case 2:
                        ((jk5) baseViewManager8).setX(view, new DynamicFromObject(obj));
                        break;
                    case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                        ((jk5) baseViewManager8).setY(view, new DynamicFromObject(obj));
                        break;
                    case 4:
                        ((jk5) baseViewManager8).setIn1(view, obj != null ? (String) obj : null);
                        break;
                    case 5:
                        ((jk5) baseViewManager8).setWidth(view, new DynamicFromObject(obj));
                        break;
                    case 6:
                        ((jk5) baseViewManager8).setEdgeMode(view, (String) obj);
                        break;
                    case 7:
                        ((jk5) baseViewManager8).setStdDeviationX(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 8:
                        ((jk5) baseViewManager8).setStdDeviationY(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 8:
                BaseViewManager baseViewManager9 = (BaseViewManager) this.y;
                str.getClass();
                switch (str) {
                    case "height":
                        ((kk5) baseViewManager9).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case "result":
                        ((kk5) baseViewManager9).setResult(view, obj != null ? (String) obj : null);
                        break;
                    case "x":
                        ((kk5) baseViewManager9).setX(view, new DynamicFromObject(obj));
                        break;
                    case "y":
                        ((kk5) baseViewManager9).setY(view, new DynamicFromObject(obj));
                        break;
                    case "nodes":
                        ((kk5) baseViewManager9).setNodes(view, (ReadableArray) obj);
                        break;
                    case "width":
                        ((kk5) baseViewManager9).setWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 9:
                BaseViewManager baseViewManager10 = (BaseViewManager) this.y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1221029593:
                        b2 = !str.equals("height") ? (byte) -1 : (byte) 0;
                        break;
                    case -934426595:
                        b2 = !str.equals("result") ? (byte) -1 : (byte) 1;
                        break;
                    case 120:
                        b2 = !str.equals("x") ? (byte) -1 : (byte) 2;
                        break;
                    case 121:
                        b2 = !str.equals("y") ? (byte) -1 : (byte) 3;
                        break;
                    case 3220:
                        b2 = !str.equals("dx") ? (byte) -1 : (byte) 4;
                        break;
                    case 3221:
                        b2 = !str.equals("dy") ? (byte) -1 : (byte) 5;
                        break;
                    case 104364:
                        b2 = !str.equals("in1") ? (byte) -1 : (byte) 6;
                        break;
                    case 113126854:
                        if (!str.equals("width")) {
                            b2 = -1;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        ((lk5) baseViewManager10).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case 1:
                        ((lk5) baseViewManager10).setResult(view, obj != null ? (String) obj : null);
                        break;
                    case 2:
                        ((lk5) baseViewManager10).setX(view, new DynamicFromObject(obj));
                        break;
                    case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                        ((lk5) baseViewManager10).setY(view, new DynamicFromObject(obj));
                        break;
                    case 4:
                        ((lk5) baseViewManager10).setDx(view, new DynamicFromObject(obj));
                        break;
                    case 5:
                        ((lk5) baseViewManager10).setDy(view, new DynamicFromObject(obj));
                        break;
                    case 6:
                        ((lk5) baseViewManager10).setIn1(view, obj != null ? (String) obj : null);
                        break;
                    case 7:
                        ((lk5) baseViewManager10).setWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 10:
                BaseViewManager baseViewManager11 = (BaseViewManager) this.y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1535814968:
                        b3 = !str.equals("primitiveUnits") ? (byte) -1 : (byte) 0;
                        break;
                    case -1221029593:
                        b3 = !str.equals("height") ? (byte) -1 : (byte) 1;
                        break;
                    case -899348777:
                        b3 = !str.equals("filterUnits") ? (byte) -1 : (byte) 2;
                        break;
                    case 120:
                        b3 = !str.equals("x") ? (byte) -1 : (byte) 3;
                        break;
                    case 121:
                        b3 = !str.equals("y") ? (byte) -1 : (byte) 4;
                        break;
                    case 3373707:
                        b3 = !str.equals("name") ? (byte) -1 : (byte) 5;
                        break;
                    case 113126854:
                        if (!str.equals("width")) {
                            b3 = -1;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                switch (b3) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        ((mk5) baseViewManager11).setPrimitiveUnits(view, (String) obj);
                        break;
                    case 1:
                        ((mk5) baseViewManager11).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case 2:
                        ((mk5) baseViewManager11).setFilterUnits(view, (String) obj);
                        break;
                    case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                        ((mk5) baseViewManager11).setX(view, new DynamicFromObject(obj));
                        break;
                    case 4:
                        ((mk5) baseViewManager11).setY(view, new DynamicFromObject(obj));
                        break;
                    case 5:
                        ((mk5) baseViewManager11).setName(view, obj != null ? (String) obj : null);
                        break;
                    case 6:
                        ((mk5) baseViewManager11).setWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 11:
                BaseViewManager baseViewManager12 = (BaseViewManager) this.y;
                str.getClass();
                switch (str) {
                    case "filter":
                        ((nk5) baseViewManager12).setFilter(view, obj != null ? (String) obj : null);
                        break;
                    case "opacity":
                        baseViewManager12.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "height":
                        ((nk5) baseViewManager12).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case "matrix":
                        ((nk5) baseViewManager12).setMatrix(view, (ReadableArray) obj);
                        break;
                    case "propList":
                        ((nk5) baseViewManager12).setPropList(view, (ReadableArray) obj);
                        break;
                    case "markerEnd":
                        ((nk5) baseViewManager12).setMarkerEnd(view, obj != null ? (String) obj : null);
                        break;
                    case "markerMid":
                        ((nk5) baseViewManager12).setMarkerMid(view, obj != null ? (String) obj : null);
                        break;
                    case "stroke":
                        ((nk5) baseViewManager12).setStroke(view, new DynamicFromObject(obj));
                        break;
                    case "fontWeight":
                        ((nk5) baseViewManager12).setFontWeight(view, new DynamicFromObject(obj));
                        break;
                    case "fillRule":
                        ((nk5) baseViewManager12).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                        break;
                    case "strokeOpacity":
                        ((nk5) baseViewManager12).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "pointerEvents":
                        ((nk5) baseViewManager12).setPointerEvents(view, obj != null ? (String) obj : null);
                        break;
                    case "fillOpacity":
                        ((nk5) baseViewManager12).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "strokeDashoffset":
                        ((nk5) baseViewManager12).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "x":
                        ((nk5) baseViewManager12).setX(view, new DynamicFromObject(obj));
                        break;
                    case "y":
                        ((nk5) baseViewManager12).setY(view, new DynamicFromObject(obj));
                        break;
                    case "fill":
                        ((nk5) baseViewManager12).setFill(view, new DynamicFromObject(obj));
                        break;
                    case "font":
                        ((nk5) baseViewManager12).setFont(view, new DynamicFromObject(obj));
                        break;
                    case "mask":
                        ((nk5) baseViewManager12).setMask(view, obj != null ? (String) obj : null);
                        break;
                    case "name":
                        ((nk5) baseViewManager12).setName(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeMiterlimit":
                        ((nk5) baseViewManager12).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "color":
                        ((nk5) baseViewManager12).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case "vectorEffect":
                        ((nk5) baseViewManager12).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "width":
                        ((nk5) baseViewManager12).setWidth(view, new DynamicFromObject(obj));
                        break;
                    case "markerStart":
                        ((nk5) baseViewManager12).setMarkerStart(view, obj != null ? (String) obj : null);
                        break;
                    case "fontSize":
                        ((nk5) baseViewManager12).setFontSize(view, new DynamicFromObject(obj));
                        break;
                    case "strokeDasharray":
                        ((nk5) baseViewManager12).setStrokeDasharray(view, new DynamicFromObject(obj));
                        break;
                    case "clipPath":
                        ((nk5) baseViewManager12).setClipPath(view, obj != null ? (String) obj : null);
                        break;
                    case "clipRule":
                        ((nk5) baseViewManager12).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "strokeLinecap":
                        ((nk5) baseViewManager12).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "display":
                        ((nk5) baseViewManager12).setDisplay(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeLinejoin":
                        ((nk5) baseViewManager12).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "responsible":
                        ((nk5) baseViewManager12).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case "strokeWidth":
                        ((nk5) baseViewManager12).setStrokeWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 12:
                BaseViewManager baseViewManager13 = (BaseViewManager) this.y;
                str.getClass();
                switch (str) {
                    case "filter":
                        ((ok5) baseViewManager13).setFilter(view, obj != null ? (String) obj : null);
                        break;
                    case "opacity":
                        baseViewManager13.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "matrix":
                        ((ok5) baseViewManager13).setMatrix(view, (ReadableArray) obj);
                        break;
                    case "propList":
                        ((ok5) baseViewManager13).setPropList(view, (ReadableArray) obj);
                        break;
                    case "markerEnd":
                        ((ok5) baseViewManager13).setMarkerEnd(view, obj != null ? (String) obj : null);
                        break;
                    case "markerMid":
                        ((ok5) baseViewManager13).setMarkerMid(view, obj != null ? (String) obj : null);
                        break;
                    case "stroke":
                        ((ok5) baseViewManager13).setStroke(view, new DynamicFromObject(obj));
                        break;
                    case "fontWeight":
                        ((ok5) baseViewManager13).setFontWeight(view, new DynamicFromObject(obj));
                        break;
                    case "fillRule":
                        ((ok5) baseViewManager13).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                        break;
                    case "strokeOpacity":
                        ((ok5) baseViewManager13).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "pointerEvents":
                        ((ok5) baseViewManager13).setPointerEvents(view, obj != null ? (String) obj : null);
                        break;
                    case "fillOpacity":
                        ((ok5) baseViewManager13).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "strokeDashoffset":
                        ((ok5) baseViewManager13).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "fill":
                        ((ok5) baseViewManager13).setFill(view, new DynamicFromObject(obj));
                        break;
                    case "font":
                        ((ok5) baseViewManager13).setFont(view, new DynamicFromObject(obj));
                        break;
                    case "mask":
                        ((ok5) baseViewManager13).setMask(view, obj != null ? (String) obj : null);
                        break;
                    case "name":
                        ((ok5) baseViewManager13).setName(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeMiterlimit":
                        ((ok5) baseViewManager13).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "color":
                        ((ok5) baseViewManager13).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case "vectorEffect":
                        ((ok5) baseViewManager13).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "markerStart":
                        ((ok5) baseViewManager13).setMarkerStart(view, obj != null ? (String) obj : null);
                        break;
                    case "fontSize":
                        ((ok5) baseViewManager13).setFontSize(view, new DynamicFromObject(obj));
                        break;
                    case "strokeDasharray":
                        ((ok5) baseViewManager13).setStrokeDasharray(view, new DynamicFromObject(obj));
                        break;
                    case "clipPath":
                        ((ok5) baseViewManager13).setClipPath(view, obj != null ? (String) obj : null);
                        break;
                    case "clipRule":
                        ((ok5) baseViewManager13).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "strokeLinecap":
                        ((ok5) baseViewManager13).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "display":
                        ((ok5) baseViewManager13).setDisplay(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeLinejoin":
                        ((ok5) baseViewManager13).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "responsible":
                        ((ok5) baseViewManager13).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case "strokeWidth":
                        ((ok5) baseViewManager13).setStrokeWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 13:
                BaseViewManager baseViewManager14 = (BaseViewManager) this.y;
                str.getClass();
                switch (str) {
                    case "filter":
                        ((pk5) baseViewManager14).setFilter(view, obj != null ? (String) obj : null);
                        break;
                    case "opacity":
                        baseViewManager14.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "height":
                        ((pk5) baseViewManager14).setHeight(view, new DynamicFromObject(obj));
                        break;
                    case "matrix":
                        ((pk5) baseViewManager14).setMatrix(view, (ReadableArray) obj);
                        break;
                    case "propList":
                        ((pk5) baseViewManager14).setPropList(view, (ReadableArray) obj);
                        break;
                    case "markerEnd":
                        ((pk5) baseViewManager14).setMarkerEnd(view, obj != null ? (String) obj : null);
                        break;
                    case "markerMid":
                        ((pk5) baseViewManager14).setMarkerMid(view, obj != null ? (String) obj : null);
                        break;
                    case "stroke":
                        ((pk5) baseViewManager14).setStroke(view, new DynamicFromObject(obj));
                        break;
                    case "fillRule":
                        ((pk5) baseViewManager14).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                        break;
                    case "strokeOpacity":
                        ((pk5) baseViewManager14).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "pointerEvents":
                        ((pk5) baseViewManager14).setPointerEvents(view, obj != null ? (String) obj : null);
                        break;
                    case "fillOpacity":
                        ((pk5) baseViewManager14).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case "strokeDashoffset":
                        ((pk5) baseViewManager14).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "x":
                        ((pk5) baseViewManager14).setX(view, new DynamicFromObject(obj));
                        break;
                    case "y":
                        ((pk5) baseViewManager14).setY(view, new DynamicFromObject(obj));
                        break;
                    case "src":
                        ((pk5) baseViewManager14).setSrc(view, (ReadableMap) obj);
                        break;
                    case "fill":
                        ((pk5) baseViewManager14).setFill(view, new DynamicFromObject(obj));
                        break;
                    case "mask":
                        ((pk5) baseViewManager14).setMask(view, obj != null ? (String) obj : null);
                        break;
                    case "name":
                        ((pk5) baseViewManager14).setName(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeMiterlimit":
                        ((pk5) baseViewManager14).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case "align":
                        ((pk5) baseViewManager14).setAlign(view, obj != null ? (String) obj : null);
                        break;
                    case "color":
                        ((pk5) baseViewManager14).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case "vectorEffect":
                        ((pk5) baseViewManager14).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "width":
                        ((pk5) baseViewManager14).setWidth(view, new DynamicFromObject(obj));
                        break;
                    case "markerStart":
                        ((pk5) baseViewManager14).setMarkerStart(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeDasharray":
                        ((pk5) baseViewManager14).setStrokeDasharray(view, new DynamicFromObject(obj));
                        break;
                    case "clipPath":
                        ((pk5) baseViewManager14).setClipPath(view, obj != null ? (String) obj : null);
                        break;
                    case "clipRule":
                        ((pk5) baseViewManager14).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "strokeLinecap":
                        ((pk5) baseViewManager14).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "display":
                        ((pk5) baseViewManager14).setDisplay(view, obj != null ? (String) obj : null);
                        break;
                    case "strokeLinejoin":
                        ((pk5) baseViewManager14).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "responsible":
                        ((pk5) baseViewManager14).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case "meetOrSlice":
                        ((pk5) baseViewManager14).setMeetOrSlice(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case "strokeWidth":
                        ((pk5) baseViewManager14).setStrokeWidth(view, new DynamicFromObject(obj));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 14:
                h1(view, str, obj);
                break;
            case 15:
                i1(view, str, obj);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                j1(view, str, obj);
                break;
            case 17:
                k1(view, str, obj);
                break;
            case 18:
                l1(view, str, obj);
                break;
            case 19:
                m1(view, str, obj);
                break;
            case 20:
                n1(view, str, obj);
                break;
            case 21:
                o1(view, str, obj);
                break;
            case 22:
                p1(view, str, obj);
                break;
            case 23:
                q1(view, str, obj);
                break;
            case 24:
                r1(view, str, obj);
                break;
            case 25:
                s1(view, str, obj);
                break;
            case 26:
                t1(view, str, obj);
                break;
            case 27:
                u1(view, str, obj);
                break;
            case 28:
            default:
                super.o0(view, str, obj);
                break;
            case 29:
                str.getClass();
                if (!str.equals("name")) {
                    super.o0(view, str, obj);
                } else {
                    ((ReactUnimplementedViewManager) ((BaseViewManager) this.y)).setName(view, obj == null ? "" : (String) obj);
                }
                break;
        }
    }
}
