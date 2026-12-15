package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.Path;
import android.net.Uri;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.horcrux.svg.RenderableView;
import com.horcrux.svg.events.SvgLoadEvent;
import com.horcrux.svg.events.SvgOnLayoutEvent;
import com.razorpay.rn.RazorpayModuleImpl;
import defpackage.d37;
import defpackage.dk5;
import defpackage.dl5;
import defpackage.dr0;
import defpackage.ek5;
import defpackage.el5;
import defpackage.fk5;
import defpackage.gk5;
import defpackage.hk5;
import defpackage.ik5;
import defpackage.jk5;
import defpackage.kk5;
import defpackage.lk5;
import defpackage.mk5;
import defpackage.nk5;
import defpackage.o82;
import defpackage.ok5;
import defpackage.pk5;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.sk5;
import defpackage.to;
import defpackage.uk5;
import defpackage.vk5;
import defpackage.wk5;
import defpackage.xk5;
import defpackage.yk5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class RenderableViewManager<T extends RenderableView> extends VirtualViewManager<T> {

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class CircleViewManager extends RenderableViewManager<a> implements ak5 {
        public static final String REACT_CLASS = "RNSVGCircle";

        public CircleViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGCircle);
            this.mDelegate = new ha(this, 29);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @ls5(name = "cx")
        public void setCx(a aVar, Dynamic dynamic) {
            aVar.getClass();
            aVar.x = ua6.b(dynamic);
            aVar.invalidate();
        }

        @ls5(name = "cy")
        public void setCy(a aVar, Dynamic dynamic) {
            aVar.getClass();
            aVar.y = ua6.b(dynamic);
            aVar.invalidate();
        }

        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @ls5(name = "r")
        public void setR(a aVar, Dynamic dynamic) {
            aVar.getClass();
            aVar.z = ua6.b(dynamic);
            aVar.invalidate();
        }

        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class ClipPathViewManager extends GroupViewManagerAbstract<b> implements ck5 {
        public static final String REACT_CLASS = "RNSVGClipPath";

        public ClipPathViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGClipPath);
            this.mDelegate = new bk5(this, 0);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((g) view, dynamic);
        }

        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class DefsViewManager extends VirtualViewManager<vc1> implements dk5 {
        public static final String REACT_CLASS = "RNSVGDefs";

        public DefsViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGDefs);
            this.mDelegate = new bk5(this, 1);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.dk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.dk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        @Override // defpackage.dk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        @Override // defpackage.dk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.dk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.dk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.dk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.dk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.dk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.dk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        @Override // defpackage.dk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class EllipseViewManager extends RenderableViewManager<c> implements ek5 {
        public static final String REACT_CLASS = "RNSVGEllipse";

        public EllipseViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGEllipse);
            this.mDelegate = new bk5(this, 2);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.ek5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.ek5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.ek5
        @ls5(name = "cx")
        public void setCx(c cVar, Dynamic dynamic) {
            cVar.getClass();
            cVar.x = ua6.b(dynamic);
            cVar.invalidate();
        }

        @Override // defpackage.ek5
        @ls5(name = "cy")
        public void setCy(c cVar, Dynamic dynamic) {
            cVar.getClass();
            cVar.y = ua6.b(dynamic);
            cVar.invalidate();
        }

        @Override // defpackage.ek5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.ek5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.ek5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.ek5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.ek5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.ek5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.ek5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.ek5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.ek5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        @Override // defpackage.ek5
        @ls5(name = "rx")
        public void setRx(c cVar, Dynamic dynamic) {
            cVar.getClass();
            cVar.z = ua6.b(dynamic);
            cVar.invalidate();
        }

        @Override // defpackage.ek5
        @ls5(name = "ry")
        public void setRy(c cVar, Dynamic dynamic) {
            cVar.getClass();
            cVar.A = ua6.b(dynamic);
            cVar.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ek5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class FeBlendManager extends FilterPrimitiveManager<p22> implements fk5 {
        public static final String REACT_CLASS = "RNSVGFeBlend";

        public FeBlendManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeBlend);
            this.mDelegate = new bk5(this, 3);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.fk5
        @ls5(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((o82) view, dynamic);
        }

        @Override // defpackage.fk5
        @ls5(name = "in1")
        public void setIn1(p22 p22Var, String str) {
            p22Var.z = str;
            p22Var.invalidate();
        }

        @Override // defpackage.fk5
        @ls5(name = "in2")
        public void setIn2(p22 p22Var, String str) {
            p22Var.A = str;
            p22Var.invalidate();
        }

        @Override // defpackage.fk5
        @ls5(name = "mode")
        public void setMode(p22 p22Var, String str) {
            p22Var.getClass();
            HashMap map = q82.z;
            if (!map.containsKey(str)) {
                p70.s(dr0.i("Unknown String Value: ", str));
            } else {
                p22Var.B = (q82) map.get(str);
                p22Var.invalidate();
            }
        }

        @Override // defpackage.fk5
        @ls5(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((o82) view, str);
        }

        @Override // defpackage.fk5
        @ls5(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((o82) view, dynamic);
        }

        @Override // defpackage.fk5
        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((o82) view, dynamic);
        }

        @Override // defpackage.fk5
        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((o82) view, dynamic);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class FeColorMatrixManager extends FilterPrimitiveManager<q22> implements gk5 {
        public static final String REACT_CLASS = "RNSVGFeColorMatrix";

        public FeColorMatrixManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeColorMatrix);
            this.mDelegate = new bk5(this, 4);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.gk5
        @ls5(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((o82) view, dynamic);
        }

        @Override // defpackage.gk5
        @ls5(name = "in1")
        public void setIn1(q22 q22Var, String str) {
            q22Var.z = str;
            q22Var.invalidate();
        }

        @Override // defpackage.gk5
        @ls5(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((o82) view, str);
        }

        @Override // defpackage.gk5
        @ls5(name = "type")
        public void setType(q22 q22Var, String str) {
            q22Var.getClass();
            HashMap map = r82.y;
            if (!map.containsKey(str)) {
                p70.s(dr0.i("Unknown String Value: ", str));
            } else {
                q22Var.A = (r82) map.get(str);
                q22Var.invalidate();
            }
        }

        @Override // defpackage.gk5
        @ls5(name = "values")
        public void setValues(q22 q22Var, ReadableArray readableArray) {
            q22Var.B = readableArray;
            q22Var.invalidate();
        }

        @Override // defpackage.gk5
        @ls5(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((o82) view, dynamic);
        }

        @Override // defpackage.gk5
        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((o82) view, dynamic);
        }

        @Override // defpackage.gk5
        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((o82) view, dynamic);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class FeCompositeManager extends FilterPrimitiveManager<r22> implements hk5 {
        public static final String REACT_CLASS = "RNSVGFeComposite";

        public FeCompositeManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeComposite);
            this.mDelegate = new bk5(this, 5);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.hk5
        @ls5(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((o82) view, dynamic);
        }

        @Override // defpackage.hk5
        @ls5(name = "in1")
        public void setIn1(r22 r22Var, String str) {
            r22Var.z = str;
            r22Var.invalidate();
        }

        @Override // defpackage.hk5
        @ls5(name = "in2")
        public void setIn2(r22 r22Var, String str) {
            r22Var.A = str;
            r22Var.invalidate();
        }

        @Override // defpackage.hk5
        @ls5(name = "k1")
        public void setK1(r22 r22Var, float f) {
            r22Var.getClass();
            r22Var.B = f;
            r22Var.invalidate();
        }

        @Override // defpackage.hk5
        @ls5(name = "k2")
        public void setK2(r22 r22Var, float f) {
            r22Var.getClass();
            r22Var.C = f;
            r22Var.invalidate();
        }

        @Override // defpackage.hk5
        @ls5(name = "k3")
        public void setK3(r22 r22Var, float f) {
            r22Var.getClass();
            r22Var.D = f;
            r22Var.invalidate();
        }

        @Override // defpackage.hk5
        @ls5(name = "k4")
        public void setK4(r22 r22Var, float f) {
            r22Var.getClass();
            r22Var.E = f;
            r22Var.invalidate();
        }

        @Override // defpackage.hk5
        @ls5(name = "operator1")
        public void setOperator1(r22 r22Var, String str) {
            r22Var.getClass();
            HashMap map = s82.z;
            if (!map.containsKey(str)) {
                p70.s(dr0.i("Unknown String Value: ", str));
            } else {
                r22Var.F = (s82) map.get(str);
                r22Var.invalidate();
            }
        }

        @Override // defpackage.hk5
        @ls5(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((o82) view, str);
        }

        @Override // defpackage.hk5
        @ls5(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((o82) view, dynamic);
        }

        @Override // defpackage.hk5
        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((o82) view, dynamic);
        }

        @Override // defpackage.hk5
        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((o82) view, dynamic);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class FeGaussianBlurManager extends FilterPrimitiveManager<s22> implements jk5 {
        public static final String REACT_CLASS = "RNSVGFeGaussianBlur";

        public FeGaussianBlurManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeGaussianBlur);
            this.mDelegate = new bk5(this, 7);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.jk5
        @ls5(name = "values")
        public void setEdgeMode(s22 s22Var, String str) {
            s22Var.getClass();
            HashMap map = p82.y;
            if (!map.containsKey(str)) {
                p70.s(dr0.i("Unknown 'edgeMode' Value: ", str));
            } else {
                s22Var.invalidate();
            }
        }

        @Override // defpackage.jk5
        @ls5(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((o82) view, dynamic);
        }

        @Override // defpackage.jk5
        @ls5(name = "in1")
        public void setIn1(s22 s22Var, String str) {
            s22Var.z = str;
            s22Var.invalidate();
        }

        @Override // defpackage.jk5
        @ls5(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((o82) view, str);
        }

        @Override // defpackage.jk5
        @ls5(name = "stdDeviationX")
        public void setStdDeviationX(s22 s22Var, float f) {
            s22Var.A = f;
            s22Var.invalidate();
        }

        @Override // defpackage.jk5
        @ls5(name = "stdDeviationY")
        public void setStdDeviationY(s22 s22Var, float f) {
            s22Var.B = f;
            s22Var.invalidate();
        }

        @Override // defpackage.jk5
        @ls5(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((o82) view, dynamic);
        }

        @Override // defpackage.jk5
        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((o82) view, dynamic);
        }

        @Override // defpackage.jk5
        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((o82) view, dynamic);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class FeMergeManager extends FilterPrimitiveManager<t22> implements kk5 {
        public static final String REACT_CLASS = "RNSVGFeMerge";

        public FeMergeManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeMerge);
            this.mDelegate = new bk5(this, 8);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.kk5
        @ls5(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((o82) view, dynamic);
        }

        @Override // defpackage.kk5
        @ls5(name = "nodes")
        public void setNodes(t22 t22Var, ReadableArray readableArray) {
            t22Var.z = readableArray;
            t22Var.invalidate();
        }

        @Override // defpackage.kk5
        @ls5(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((o82) view, str);
        }

        @Override // defpackage.kk5
        @ls5(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((o82) view, dynamic);
        }

        @Override // defpackage.kk5
        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((o82) view, dynamic);
        }

        @Override // defpackage.kk5
        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((o82) view, dynamic);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class FeOffsetManager extends FilterPrimitiveManager<u22> implements lk5 {
        public static final String REACT_CLASS = "RNSVGFeOffset";

        public FeOffsetManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeOffset);
            this.mDelegate = new bk5(this, 9);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.lk5
        @ls5(name = "dx")
        public void setDx(u22 u22Var, Dynamic dynamic) {
            u22Var.getClass();
            u22Var.A = ua6.b(dynamic);
            u22Var.invalidate();
        }

        @Override // defpackage.lk5
        @ls5(name = "dy")
        public void setDy(u22 u22Var, Dynamic dynamic) {
            u22Var.getClass();
            u22Var.B = ua6.b(dynamic);
            u22Var.invalidate();
        }

        @Override // defpackage.lk5
        @ls5(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((o82) view, dynamic);
        }

        @Override // defpackage.lk5
        @ls5(name = "in1")
        public void setIn1(u22 u22Var, String str) {
            u22Var.z = str;
            u22Var.invalidate();
        }

        @Override // defpackage.lk5
        @ls5(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((o82) view, str);
        }

        @Override // defpackage.lk5
        @ls5(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((o82) view, dynamic);
        }

        @Override // defpackage.lk5
        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((o82) view, dynamic);
        }

        @Override // defpackage.lk5
        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((o82) view, dynamic);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class FilterManager extends VirtualViewManager<e> implements mk5 {
        public static final String REACT_CLASS = "RNSVGFilter";

        public FilterManager() {
            super(VirtualViewManager.SVGClass.RNSVGFilter);
            this.mDelegate = new bk5(this, 10);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.mk5
        @ls5(name = "filterUnits")
        public void setFilterUnits(e eVar, String str) {
            eVar.getClass();
            eVar.y = t82.a(str);
            eVar.invalidate();
        }

        @Override // defpackage.mk5
        @ls5(name = "height")
        public void setHeight(e eVar, Dynamic dynamic) {
            eVar.A.setHeight(dynamic);
            eVar.invalidate();
        }

        @Override // defpackage.mk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @Override // defpackage.mk5
        @ls5(name = "primitiveUnits")
        public void setPrimitiveUnits(e eVar, String str) {
            eVar.getClass();
            eVar.z = t82.a(str);
            eVar.invalidate();
        }

        @Override // defpackage.mk5
        @ls5(name = "width")
        public void setWidth(e eVar, Dynamic dynamic) {
            eVar.A.setWidth(dynamic);
            eVar.invalidate();
        }

        @Override // defpackage.mk5
        @ls5(name = "x")
        public void setX(e eVar, Dynamic dynamic) {
            eVar.A.setX(dynamic);
            eVar.invalidate();
        }

        @Override // defpackage.mk5
        @ls5(name = "y")
        public void setY(e eVar, Dynamic dynamic) {
            eVar.A.setY(dynamic);
            eVar.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class FilterPrimitiveManager<T extends o82> extends VirtualViewManager<T> {
        public FilterPrimitiveManager(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @ls5(name = "height")
        public void setHeight(T t, Dynamic dynamic) {
            t.y.setHeight(dynamic);
            t.invalidate();
        }

        @ls5(name = "result")
        public void setResult(T t, String str) {
            t.x = str;
            t.invalidate();
        }

        @ls5(name = "width")
        public void setWidth(T t, Dynamic dynamic) {
            t.y.setWidth(dynamic);
            t.invalidate();
        }

        @ls5(name = "x")
        public void setX(T t, Dynamic dynamic) {
            t.y.setX(dynamic);
            t.invalidate();
        }

        @ls5(name = "y")
        public void setY(T t, Dynamic dynamic) {
            t.y.setY(dynamic);
            t.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class ForeignObjectManager extends GroupViewManagerAbstract<f> implements nk5 {
        public static final String REACT_CLASS = "RNSVGForeignObject";

        public ForeignObjectManager() {
            super(VirtualViewManager.SVGClass.RNSVGForeignObject);
            this.mDelegate = new bk5(this, 11);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.nk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.nk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.nk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.nk5
        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((g) view, dynamic);
        }

        @Override // defpackage.nk5
        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @Override // defpackage.nk5
        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @Override // defpackage.nk5
        @ls5(name = "height")
        public void setHeight(f fVar, Dynamic dynamic) {
            fVar.getClass();
            fVar.F = ua6.b(dynamic);
            fVar.invalidate();
        }

        @Override // defpackage.nk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.nk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.nk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.nk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.nk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.nk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.nk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.nk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.nk5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @Override // defpackage.nk5
        @ls5(name = "width")
        public void setWidth(f fVar, Dynamic dynamic) {
            fVar.getClass();
            fVar.E = ua6.b(dynamic);
            fVar.invalidate();
        }

        @Override // defpackage.nk5
        @ls5(name = "x")
        public void setX(f fVar, Dynamic dynamic) {
            fVar.getClass();
            fVar.C = ua6.b(dynamic);
            fVar.invalidate();
        }

        @Override // defpackage.nk5
        @ls5(name = "y")
        public void setY(f fVar, Dynamic dynamic) {
            fVar.getClass();
            fVar.D = ua6.b(dynamic);
            fVar.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class GroupViewManager extends GroupViewManagerAbstract<g> implements ok5 {
        public static final String REACT_CLASS = "RNSVGGroup";

        public GroupViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGGroup);
            this.mDelegate = new bk5(this, 12);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.ok5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.ok5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.ok5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.ok5
        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((g) view, dynamic);
        }

        @Override // defpackage.ok5
        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @Override // defpackage.ok5
        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @Override // defpackage.ok5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.ok5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.ok5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.ok5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.ok5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.ok5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.ok5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.ok5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ok5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class GroupViewManagerAbstract<U extends g> extends RenderableViewManager<U> {
        public GroupViewManagerAbstract(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @ls5(name = "font")
        public void setFont(U u, Dynamic dynamic) {
            u.getClass();
            if (dynamic.getType() == ReadableType.Map) {
                u.x = dynamic.asMap();
            } else {
                u.x = null;
            }
            u.invalidate();
        }

        @ls5(name = "fontSize")
        public void setFontSize(U u, Dynamic dynamic) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            int i = p16.a[dynamic.getType().ordinal()];
            if (i == 1) {
                javaOnlyMap.putDouble("fontSize", dynamic.asDouble());
            } else if (i != 2) {
                return;
            } else {
                javaOnlyMap.putString("fontSize", dynamic.asString());
            }
            u.x = javaOnlyMap;
            u.invalidate();
        }

        @ls5(name = "fontWeight")
        public void setFontWeight(U u, Dynamic dynamic) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            int i = p16.a[dynamic.getType().ordinal()];
            if (i == 1) {
                javaOnlyMap.putDouble("fontWeight", dynamic.asDouble());
            } else if (i != 2) {
                return;
            } else {
                javaOnlyMap.putString("fontWeight", dynamic.asString());
            }
            u.x = javaOnlyMap;
            u.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class ImageViewManager extends RenderableViewManager<i> implements pk5 {
        public static final String REACT_CLASS = "RNSVGImage";

        public ImageViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGImage);
            this.mDelegate = new bk5(this, 13);
        }

        @Override // com.horcrux.svg.RenderableViewManager
        public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
            HashMap map = new HashMap();
            map.put(SvgLoadEvent.EVENT_NAME, xq7.F("registrationName", "onLoad"));
            return map;
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.pk5
        @ls5(name = "align")
        public void setAlign(i iVar, String str) {
            iVar.E = str;
            iVar.invalidate();
        }

        @Override // defpackage.pk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.pk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.pk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.pk5
        @ls5(name = "height")
        public void setHeight(i iVar, Dynamic dynamic) {
            iVar.getClass();
            iVar.A = ua6.b(dynamic);
            iVar.invalidate();
        }

        @Override // defpackage.pk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.pk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.pk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.pk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.pk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.pk5
        @ls5(name = "meetOrSlice")
        public void setMeetOrSlice(i iVar, int i) {
            iVar.F = i;
            iVar.invalidate();
        }

        @Override // defpackage.pk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.pk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.pk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        @Override // defpackage.pk5
        @ls5(customType = "ImageSource", name = "src")
        public void setSrc(i iVar, ReadableMap readableMap) {
            iVar.getClass();
            if (readableMap != null) {
                String string = readableMap.getString("uri");
                iVar.B = string;
                if (string == null || string.isEmpty()) {
                    return;
                }
                if (readableMap.hasKey("width") && readableMap.hasKey("height")) {
                    iVar.C = readableMap.getInt("width");
                    iVar.D = readableMap.getInt("height");
                } else {
                    iVar.C = 0;
                    iVar.D = 0;
                }
                if (Uri.parse(iVar.B).getScheme() == null) {
                    w36 w36Var = w36.a;
                    w36.c(iVar.mContext, iVar.B);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.pk5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @Override // defpackage.pk5
        @ls5(name = "width")
        public void setWidth(i iVar, Dynamic dynamic) {
            iVar.getClass();
            iVar.z = ua6.b(dynamic);
            iVar.invalidate();
        }

        @Override // defpackage.pk5
        @ls5(name = "x")
        public void setX(i iVar, Dynamic dynamic) {
            iVar.getClass();
            iVar.x = ua6.b(dynamic);
            iVar.invalidate();
        }

        @Override // defpackage.pk5
        @ls5(name = "y")
        public void setY(i iVar, Dynamic dynamic) {
            iVar.getClass();
            iVar.y = ua6.b(dynamic);
            iVar.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class LineViewManager extends RenderableViewManager<j> implements qk5 {
        public static final String REACT_CLASS = "RNSVGLine";

        public LineViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGLine);
            this.mDelegate = new bk5(this, 14);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.qk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.qk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.qk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.qk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.qk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.qk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.qk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.qk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.qk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.qk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.qk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.qk5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @Override // defpackage.qk5
        @ls5(name = "x1")
        public void setX1(j jVar, Dynamic dynamic) {
            jVar.getClass();
            jVar.x = ua6.b(dynamic);
            jVar.invalidate();
        }

        @Override // defpackage.qk5
        @ls5(name = "x2")
        public void setX2(j jVar, Dynamic dynamic) {
            jVar.getClass();
            jVar.z = ua6.b(dynamic);
            jVar.invalidate();
        }

        @Override // defpackage.qk5
        @ls5(name = "y1")
        public void setY1(j jVar, Dynamic dynamic) {
            jVar.getClass();
            jVar.y = ua6.b(dynamic);
            jVar.invalidate();
        }

        @Override // defpackage.qk5
        @ls5(name = "y2")
        public void setY2(j jVar, Dynamic dynamic) {
            jVar.getClass();
            jVar.A = ua6.b(dynamic);
            jVar.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class LinearGradientManager extends VirtualViewManager<k> implements rk5 {
        public static final String REACT_CLASS = "RNSVGLinearGradient";

        public LinearGradientManager() {
            super(VirtualViewManager.SVGClass.RNSVGLinearGradient);
            this.mDelegate = new bk5(this, 15);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.rk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.rk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        @Override // defpackage.rk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        @Override // defpackage.rk5
        @ls5(name = "gradient")
        public void setGradient(k kVar, ReadableArray readableArray) {
            kVar.B = readableArray;
            kVar.invalidate();
        }

        @Override // defpackage.rk5
        @ls5(name = "gradientTransform")
        public void setGradientTransform(k kVar, ReadableArray readableArray) {
            if (readableArray != null) {
                float[] fArr = k.E;
                int iF = to.F(readableArray, fArr, kVar.mScale);
                if (iF == 6) {
                    if (kVar.D == null) {
                        kVar.D = new Matrix();
                    }
                    kVar.D.setValues(fArr);
                } else if (iF != -1) {
                    g12.s("ReactNative", "RNSVG: Transform matrices must be of size 6");
                }
            } else {
                kVar.D = null;
            }
            kVar.invalidate();
        }

        @Override // defpackage.rk5
        @ls5(name = "gradientUnits")
        public void setGradientUnits(k kVar, int i) {
            if (i == 0) {
                kVar.C = 1;
            } else if (i == 1) {
                kVar.C = 2;
            }
            kVar.invalidate();
        }

        @Override // defpackage.rk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.rk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.rk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.rk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.rk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.rk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.rk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        @Override // defpackage.rk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        @Override // defpackage.rk5
        @ls5(name = "x1")
        public void setX1(k kVar, Dynamic dynamic) {
            kVar.getClass();
            kVar.x = ua6.b(dynamic);
            kVar.invalidate();
        }

        @Override // defpackage.rk5
        @ls5(name = "x2")
        public void setX2(k kVar, Dynamic dynamic) {
            kVar.getClass();
            kVar.z = ua6.b(dynamic);
            kVar.invalidate();
        }

        @Override // defpackage.rk5
        @ls5(name = "y1")
        public void setY1(k kVar, Dynamic dynamic) {
            kVar.getClass();
            kVar.y = ua6.b(dynamic);
            kVar.invalidate();
        }

        @Override // defpackage.rk5
        @ls5(name = "y2")
        public void setY2(k kVar, Dynamic dynamic) {
            kVar.getClass();
            kVar.A = ua6.b(dynamic);
            kVar.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class MarkerManager extends GroupViewManagerAbstract<l> implements sk5 {
        public static final String REACT_CLASS = "RNSVGMarker";

        public MarkerManager() {
            super(VirtualViewManager.SVGClass.RNSVGMarker);
            this.mDelegate = new bk5(this, 16);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.sk5
        @ls5(name = "align")
        public void setAlign(l lVar, String str) {
            lVar.M = str;
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.sk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.sk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.sk5
        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((g) view, dynamic);
        }

        @Override // defpackage.sk5
        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @Override // defpackage.sk5
        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @Override // defpackage.sk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.sk5
        @ls5(name = "markerHeight")
        public void setMarkerHeight(l lVar, Dynamic dynamic) {
            lVar.getClass();
            lVar.F = ua6.b(dynamic);
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.sk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.sk5
        @ls5(name = "markerUnits")
        public void setMarkerUnits(l lVar, String str) {
            lVar.G = str;
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "markerWidth")
        public void setMarkerWidth(l lVar, Dynamic dynamic) {
            lVar.getClass();
            lVar.E = ua6.b(dynamic);
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.sk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.sk5
        @ls5(name = "meetOrSlice")
        public void setMeetOrSlice(l lVar, int i) {
            lVar.N = i;
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "minX")
        public void setMinX(l lVar, float f) {
            lVar.I = f;
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "minY")
        public void setMinY(l lVar, float f) {
            lVar.J = f;
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.sk5
        @ls5(name = "orient")
        public void setOrient(l lVar, String str) {
            lVar.H = str;
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.sk5
        @ls5(name = "refX")
        public void setRefX(l lVar, Dynamic dynamic) {
            lVar.getClass();
            lVar.C = ua6.b(dynamic);
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "refY")
        public void setRefY(l lVar, Dynamic dynamic) {
            lVar.getClass();
            lVar.D = ua6.b(dynamic);
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        @Override // defpackage.sk5
        @ls5(name = "vbHeight")
        public void setVbHeight(l lVar, float f) {
            lVar.L = f;
            lVar.invalidate();
        }

        @Override // defpackage.sk5
        @ls5(name = "vbWidth")
        public void setVbWidth(l lVar, float f) {
            lVar.K = f;
            lVar.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.sk5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class PathViewManager extends RenderableViewManager<w15> implements vk5 {
        public static final String REACT_CLASS = "RNSVGPath";

        public PathViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGPath);
            this.mDelegate = new bk5(this, 18);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.vk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.vk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.vk5
        @ls5(name = "d")
        public void setD(w15 w15Var, String str) {
            w15Var.getClass();
            q23.o = new ArrayList();
            Path path = new Path();
            q23.n = path;
            if (str != null) {
                q23.l = str.length();
                q23.m = str;
                q23.k = 0;
                q23.p = 0.0f;
                q23.q = 0.0f;
                q23.r = 0.0f;
                q23.s = 0.0f;
                q23.t = 0.0f;
                q23.u = 0.0f;
                q23.v = false;
                char c = ' ';
                while (q23.k < q23.l) {
                    q23.K();
                    int i = q23.k;
                    if (i >= q23.l) {
                        path = q23.n;
                    } else {
                        boolean z = true;
                        boolean z2 = c != ' ';
                        char cCharAt = q23.m.charAt(i);
                        if (!z2 && cCharAt != 'M' && cCharAt != 'm') {
                            jf4.m("Unexpected character '%c' (i=%d, s=%s)", new Object[]{Character.valueOf(cCharAt), Integer.valueOf(q23.k), q23.m});
                            return;
                        }
                        switch (cCharAt) {
                            case 'A':
                            case 'C':
                            case 'H':
                            case 'L':
                            case 'M':
                            case 'Q':
                            case 'S':
                            case 'T':
                            case 'V':
                            case 'Z':
                            case 'a':
                            case 'c':
                            case 'h':
                            case 'l':
                            case 'm':
                            case 'q':
                            case 's':
                            case 't':
                            case 'v':
                            case 'z':
                                q23.k++;
                                z = false;
                                c = cCharAt;
                                break;
                            default:
                                if (((cCharAt < '0' || cCharAt > '9') && cCharAt != '.' && cCharAt != '-' && cCharAt != '+') || !z2) {
                                    jf4.m("Unexpected character '%c' (i=%d, s=%s)", new Object[]{Character.valueOf(cCharAt), Integer.valueOf(q23.k), q23.m});
                                    return;
                                }
                                if (c == 'Z' || c == 'z') {
                                    p70.s(dr0.j("Unexpected number after 'z' (s=", q23.m, ")"));
                                    return;
                                } else if (c != 'M' && c != 'm') {
                                    z = false;
                                } else if (Character.isUpperCase(c)) {
                                    c = 'L';
                                } else {
                                    c = 'l';
                                }
                                break;
                                break;
                        }
                        boolean zIsUpperCase = Character.isUpperCase(c);
                        switch (c) {
                            case 'A':
                                q23.b(q23.F(), q23.F(), q23.F(), q23.E(), q23.E(), q23.F(), q23.F());
                                break;
                            case 'C':
                                float F = q23.F();
                                float F2 = q23.F();
                                float F3 = q23.F();
                                float F4 = q23.F();
                                float F5 = q23.F();
                                float F6 = q23.F();
                                q23.r = F3;
                                q23.s = F4;
                                q23.n(F, F2, F3, F4, F5, F6);
                                break;
                            case 'H':
                                q23.A(q23.F(), q23.q);
                                break;
                            case 'L':
                                q23.A(q23.F(), q23.F());
                                break;
                            case 'M':
                                q23.C(q23.F(), q23.F());
                                break;
                            case 'Q':
                                q23.G(q23.F(), q23.F(), q23.F(), q23.F());
                                break;
                            case 'S':
                                float F7 = q23.F();
                                float F8 = q23.F();
                                float F9 = q23.F();
                                float F10 = q23.F();
                                float f = (q23.p * 2.0f) - q23.r;
                                float f2 = (q23.q * 2.0f) - q23.s;
                                q23.r = F7;
                                q23.s = F8;
                                q23.n(f, f2, F7, F8, F9, F10);
                                break;
                            case 'T':
                                q23.G((q23.p * 2.0f) - q23.r, (q23.q * 2.0f) - q23.s, q23.F(), q23.F());
                                break;
                            case 'V':
                                q23.A(q23.p, q23.F());
                                break;
                            case 'Z':
                            case 'z':
                                if (q23.v) {
                                    q23.p = q23.t;
                                    q23.q = q23.u;
                                    q23.v = false;
                                    q23.n.close();
                                    q23.o.add(new r15(5, new u75[]{new u75(q23.p, q23.q)}));
                                }
                                break;
                            case 'a':
                                q23.b(q23.F(), q23.F(), q23.F(), q23.E(), q23.E(), q23.F() + q23.p, q23.F() + q23.q);
                                break;
                            case 'c':
                                float F11 = q23.F();
                                float F12 = q23.F();
                                float F13 = q23.F();
                                float F14 = q23.F();
                                float F15 = q23.F();
                                float F16 = q23.F();
                                float f3 = q23.p;
                                float f4 = F11 + f3;
                                float f5 = q23.q;
                                float f6 = F13 + f3;
                                float f7 = F14 + f5;
                                q23.r = f6;
                                q23.s = f7;
                                q23.n(f4, F12 + f5, f6, f7, F15 + f3, F16 + f5);
                                break;
                            case 'h':
                                q23.A(q23.F() + q23.p, q23.q + 0.0f);
                                break;
                            case 'l':
                                q23.A(q23.F() + q23.p, q23.F() + q23.q);
                                break;
                            case 'm':
                                q23.C(q23.F() + q23.p, q23.F() + q23.q);
                                break;
                            case 'q':
                                float F17 = q23.F();
                                float F18 = q23.F();
                                float F19 = q23.F();
                                float F20 = q23.F();
                                float f8 = q23.p;
                                float f9 = q23.q;
                                q23.G(F17 + f8, F18 + f9, F19 + f8, F20 + f9);
                                break;
                            case 's':
                                float F21 = q23.F();
                                float F22 = q23.F();
                                float F23 = q23.F();
                                float F24 = q23.F();
                                float f10 = q23.p;
                                float f11 = F21 + f10;
                                float f12 = q23.q;
                                float f13 = F22 + f12;
                                float f14 = (f10 * 2.0f) - q23.r;
                                float f15 = (f12 * 2.0f) - q23.s;
                                q23.r = f11;
                                q23.s = f13;
                                q23.n(f14, f15, f11, f13, F23 + f10, F24 + f12);
                                break;
                            case 't':
                                float F25 = q23.F();
                                float F26 = q23.F();
                                float f16 = q23.p;
                                float f17 = q23.q;
                                q23.G((f16 * 2.0f) - q23.r, (f17 * 2.0f) - q23.s, F25 + f16, F26 + f17);
                                break;
                            case 'v':
                                q23.A(q23.p + 0.0f, q23.F() + q23.q);
                                break;
                            default:
                                jf4.m("Unexpected comand '%c' (s=%s)", new Object[]{Character.valueOf(c), q23.m});
                                return;
                        }
                        if (z) {
                            c = zIsUpperCase ? 'M' : 'm';
                        }
                    }
                }
                path = q23.n;
            }
            w15Var.x = path;
            ArrayList<r15> arrayList = q23.o;
            w15Var.elements = arrayList;
            Iterator<r15> it = arrayList.iterator();
            while (it.hasNext()) {
                for (u75 u75Var : it.next().b) {
                    double d = u75Var.a;
                    double d2 = w15Var.mScale;
                    u75Var.a = d * d2;
                    u75Var.b *= d2;
                }
            }
            w15Var.invalidate();
        }

        @Override // defpackage.vk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.vk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.vk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.vk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.vk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.vk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.vk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.vk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.vk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.vk5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class PatternManager extends GroupViewManagerAbstract<n> implements wk5 {
        public static final String REACT_CLASS = "RNSVGPattern";

        public PatternManager() {
            super(VirtualViewManager.SVGClass.RNSVGPattern);
            this.mDelegate = new bk5(this, 19);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.wk5
        @ls5(name = "align")
        public void setAlign(n nVar, String str) {
            nVar.M = str;
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.wk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.wk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.wk5
        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((g) view, dynamic);
        }

        @Override // defpackage.wk5
        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @Override // defpackage.wk5
        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @Override // defpackage.wk5
        @ls5(name = "height")
        public void setHeight(n nVar, Dynamic dynamic) {
            nVar.getClass();
            nVar.F = ua6.b(dynamic);
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.wk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.wk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.wk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.wk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.wk5
        @ls5(name = "meetOrSlice")
        public void setMeetOrSlice(n nVar, int i) {
            nVar.N = i;
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "minX")
        public void setMinX(n nVar, float f) {
            nVar.I = f;
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "minY")
        public void setMinY(n nVar, float f) {
            nVar.J = f;
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.wk5
        @ls5(name = "patternContentUnits")
        public void setPatternContentUnits(n nVar, int i) {
            if (i == 0) {
                nVar.H = 1;
            } else if (i == 1) {
                nVar.H = 2;
            }
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "patternTransform")
        public void setPatternTransform(n nVar, ReadableArray readableArray) {
            if (readableArray != null) {
                float[] fArr = n.P;
                int iF = to.F(readableArray, fArr, nVar.mScale);
                if (iF == 6) {
                    if (nVar.O == null) {
                        nVar.O = new Matrix();
                    }
                    nVar.O.setValues(fArr);
                } else if (iF != -1) {
                    g12.s("ReactNative", "RNSVG: Transform matrices must be of size 6");
                }
            } else {
                nVar.O = null;
            }
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "patternUnits")
        public void setPatternUnits(n nVar, int i) {
            if (i == 0) {
                nVar.G = 1;
            } else if (i == 1) {
                nVar.G = 2;
            }
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.wk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        @Override // defpackage.wk5
        @ls5(name = "vbHeight")
        public void setVbHeight(n nVar, float f) {
            nVar.L = f;
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "vbWidth")
        public void setVbWidth(n nVar, float f) {
            nVar.K = f;
            nVar.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wk5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @Override // defpackage.wk5
        @ls5(name = "width")
        public void setWidth(n nVar, Dynamic dynamic) {
            nVar.getClass();
            nVar.E = ua6.b(dynamic);
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "x")
        public void setX(n nVar, Dynamic dynamic) {
            nVar.getClass();
            nVar.C = ua6.b(dynamic);
            nVar.invalidate();
        }

        @Override // defpackage.wk5
        @ls5(name = "y")
        public void setY(n nVar, Dynamic dynamic) {
            nVar.getClass();
            nVar.D = ua6.b(dynamic);
            nVar.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class RadialGradientManager extends VirtualViewManager<o> implements xk5 {
        public static final String REACT_CLASS = "RNSVGRadialGradient";

        public RadialGradientManager() {
            super(VirtualViewManager.SVGClass.RNSVGRadialGradient);
            this.mDelegate = new bk5(this, 20);
        }

        @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.xk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.xk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        @Override // defpackage.xk5
        @ls5(name = "cx")
        public void setCx(o oVar, Dynamic dynamic) {
            oVar.getClass();
            oVar.B = ua6.b(dynamic);
            oVar.invalidate();
        }

        @Override // defpackage.xk5
        @ls5(name = "cy")
        public void setCy(o oVar, Dynamic dynamic) {
            oVar.getClass();
            oVar.C = ua6.b(dynamic);
            oVar.invalidate();
        }

        @Override // defpackage.xk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        @Override // defpackage.xk5
        @ls5(name = "fx")
        public void setFx(o oVar, Dynamic dynamic) {
            oVar.getClass();
            oVar.x = ua6.b(dynamic);
            oVar.invalidate();
        }

        @Override // defpackage.xk5
        @ls5(name = "fy")
        public void setFy(o oVar, Dynamic dynamic) {
            oVar.getClass();
            oVar.y = ua6.b(dynamic);
            oVar.invalidate();
        }

        @Override // defpackage.xk5
        @ls5(name = "gradient")
        public void setGradient(o oVar, ReadableArray readableArray) {
            oVar.D = readableArray;
            oVar.invalidate();
        }

        @Override // defpackage.xk5
        @ls5(name = "gradientTransform")
        public void setGradientTransform(o oVar, ReadableArray readableArray) {
            if (readableArray != null) {
                float[] fArr = o.G;
                int iF = to.F(readableArray, fArr, oVar.mScale);
                if (iF == 6) {
                    if (oVar.F == null) {
                        oVar.F = new Matrix();
                    }
                    oVar.F.setValues(fArr);
                } else if (iF != -1) {
                    g12.s("ReactNative", "RNSVG: Transform matrices must be of size 6");
                }
            } else {
                oVar.F = null;
            }
            oVar.invalidate();
        }

        @Override // defpackage.xk5
        @ls5(name = "gradientUnits")
        public void setGradientUnits(o oVar, int i) {
            if (i == 0) {
                oVar.E = 1;
            } else if (i == 1) {
                oVar.E = 2;
            }
            oVar.invalidate();
        }

        @Override // defpackage.xk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.xk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.xk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.xk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.xk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.xk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.xk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        @Override // defpackage.xk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        @Override // defpackage.xk5
        @ls5(name = "rx")
        public void setRx(o oVar, Dynamic dynamic) {
            oVar.getClass();
            oVar.z = ua6.b(dynamic);
            oVar.invalidate();
        }

        @Override // defpackage.xk5
        @ls5(name = "ry")
        public void setRy(o oVar, Dynamic dynamic) {
            oVar.getClass();
            oVar.A = ua6.b(dynamic);
            oVar.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class RectViewManager extends RenderableViewManager<p> implements yk5 {
        public static final String REACT_CLASS = "RNSVGRect";

        public RectViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGRect);
            this.mDelegate = new bk5(this, 21);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.yk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.yk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.yk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.yk5
        @ls5(name = "height")
        public void setHeight(p pVar, Dynamic dynamic) {
            pVar.getClass();
            pVar.A = ua6.b(dynamic);
            pVar.invalidate();
        }

        @Override // defpackage.yk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.yk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.yk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.yk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.yk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.yk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.yk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.yk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        @Override // defpackage.yk5
        @ls5(name = "rx")
        public void setRx(p pVar, Dynamic dynamic) {
            pVar.getClass();
            pVar.B = ua6.b(dynamic);
            pVar.invalidate();
        }

        @Override // defpackage.yk5
        @ls5(name = "ry")
        public void setRy(p pVar, Dynamic dynamic) {
            pVar.getClass();
            pVar.C = ua6.b(dynamic);
            pVar.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.yk5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @Override // defpackage.yk5
        @ls5(name = "width")
        public void setWidth(p pVar, Dynamic dynamic) {
            pVar.getClass();
            pVar.z = ua6.b(dynamic);
            pVar.invalidate();
        }

        @Override // defpackage.yk5
        @ls5(name = "x")
        public void setX(p pVar, Dynamic dynamic) {
            pVar.getClass();
            pVar.x = ua6.b(dynamic);
            pVar.invalidate();
        }

        @Override // defpackage.yk5
        @ls5(name = "y")
        public void setY(p pVar, Dynamic dynamic) {
            pVar.getClass();
            pVar.y = ua6.b(dynamic);
            pVar.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class SymbolManager extends GroupViewManagerAbstract<x0> implements al5 {
        public static final String REACT_CLASS = "RNSVGSymbol";

        public SymbolManager() {
            super(VirtualViewManager.SVGClass.RNSVGSymbol);
            this.mDelegate = new bk5(this, 23);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @ls5(name = "align")
        public void setAlign(x0 x0Var, String str) {
            x0Var.G = str;
            x0Var.invalidate();
        }

        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((g) view, dynamic);
        }

        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @ls5(name = "meetOrSlice")
        public void setMeetOrSlice(x0 x0Var, int i) {
            x0Var.H = i;
            x0Var.invalidate();
        }

        @ls5(name = "minX")
        public void setMinX(x0 x0Var, float f) {
            x0Var.C = f;
            x0Var.invalidate();
        }

        @ls5(name = "minY")
        public void setMinY(x0 x0Var, float f) {
            x0Var.D = f;
            x0Var.invalidate();
        }

        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        @ls5(name = "vbHeight")
        public void setVbHeight(x0 x0Var, float f) {
            x0Var.F = f;
            x0Var.invalidate();
        }

        @ls5(name = "vbWidth")
        public void setVbWidth(x0 x0Var, float f) {
            x0Var.E = f;
            x0Var.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class TextViewManagerAbstract<K extends z0> extends GroupViewManagerAbstract<K> {
        public TextViewManagerAbstract(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        public void setAlignmentBaseline(K k, String str) {
            k.r(str);
        }

        @ls5(name = "baselineShift")
        public void setBaselineShift(K k, Dynamic dynamic) {
            k.getClass();
            k.E = ua6.c(dynamic);
            k.invalidate();
        }

        @ls5(name = "dx")
        public void setDx(K k, Dynamic dynamic) {
            k.getClass();
            k.K = ua6.a(dynamic);
            k.invalidate();
        }

        @ls5(name = "dy")
        public void setDy(K k, Dynamic dynamic) {
            k.getClass();
            k.L = ua6.a(dynamic);
            k.invalidate();
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract
        @ls5(name = "font")
        public void setFont(K k, Dynamic dynamic) {
            k.getClass();
            if (dynamic.getType() == ReadableType.Map) {
                k.x = dynamic.asMap();
            } else {
                k.x = null;
            }
            k.invalidate();
        }

        @ls5(name = "inlineSize")
        public void setInlineSize(K k, Dynamic dynamic) {
            k.getClass();
            k.C = ua6.b(dynamic);
            k.invalidate();
        }

        @ls5(name = "lengthAdjust")
        public void setLengthAdjust(K k, String str) {
            k.getClass();
            int i = 0;
            if (str == null) {
                of7.p("Name is null");
            } else if (str.equals("spacing")) {
                i = 1;
            } else if (str.equals("spacingAndGlyphs")) {
                i = 2;
            } else {
                p70.s("No enum constant com.horcrux.svg.TextProperties.TextLengthAdjust.".concat(str));
            }
            k.F = i;
            k.invalidate();
        }

        @ls5(name = "alignmentBaseline")
        public void setMethod(K k, String str) {
            k.r(str);
        }

        @ls5(name = "rotate")
        public void setRotate(K k, Dynamic dynamic) {
            k.getClass();
            k.J = ua6.a(dynamic);
            k.invalidate();
        }

        @ls5(name = "textLength")
        public void setTextLength(K k, Dynamic dynamic) {
            k.getClass();
            k.D = ua6.b(dynamic);
            k.invalidate();
        }

        @ls5(name = "verticalAlign")
        public void setVerticalAlign(K k, Dynamic dynamic) {
            k.getClass();
            String strC = ua6.c(dynamic);
            if (strC != null) {
                String strTrim = strC.trim();
                int iLastIndexOf = strTrim.lastIndexOf(32);
                try {
                    k.G = p97.a(strTrim.substring(iLastIndexOf));
                } catch (IllegalArgumentException unused) {
                    k.G = p97.y;
                }
                try {
                    k.E = strTrim.substring(0, iLastIndexOf);
                } catch (IndexOutOfBoundsException unused2) {
                    k.E = null;
                }
            } else {
                k.G = p97.y;
                k.E = null;
            }
            k.invalidate();
        }

        @ls5(name = "x")
        public void setX(K k, Dynamic dynamic) {
            k.getClass();
            k.H = ua6.a(dynamic);
            k.invalidate();
        }

        @ls5(name = "y")
        public void setY(K k, Dynamic dynamic) {
            k.getClass();
            k.I = ua6.a(dynamic);
            k.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class UseViewManager extends RenderableViewManager<a1> implements el5 {
        public static final String REACT_CLASS = "RNSVGUse";

        public UseViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGUse);
            this.mDelegate = new bk5(this, 27);
        }

        @Override // com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.el5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.el5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.el5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.el5
        @ls5(name = "height")
        public void setHeight(a1 a1Var, Dynamic dynamic) {
            a1Var.getClass();
            a1Var.B = ua6.b(dynamic);
            a1Var.invalidate();
        }

        @Override // defpackage.el5
        @ls5(name = "href")
        public void setHref(a1 a1Var, String str) {
            a1Var.x = str;
            a1Var.invalidate();
        }

        @Override // defpackage.el5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.el5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.el5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.el5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.el5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.el5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.el5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.el5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.el5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @Override // defpackage.el5
        @ls5(name = "width")
        public void setWidth(a1 a1Var, Dynamic dynamic) {
            a1Var.getClass();
            a1Var.A = ua6.b(dynamic);
            a1Var.invalidate();
        }

        @Override // defpackage.el5
        @ls5(name = "x")
        public void setX(a1 a1Var, Dynamic dynamic) {
            a1Var.getClass();
            a1Var.y = ua6.b(dynamic);
            a1Var.invalidate();
        }

        @Override // defpackage.el5
        @ls5(name = "y")
        public void setY(a1 a1Var, Dynamic dynamic) {
            a1Var.getClass();
            a1Var.z = ua6.b(dynamic);
            a1Var.invalidate();
        }
    }

    public RenderableViewManager(VirtualViewManager.SVGClass sVGClass) {
        super(sVGClass);
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        HashMap map = new HashMap();
        map.put(SvgOnLayoutEvent.EVENT_NAME, xq7.F("registrationName", "onSvgLayout"));
        return map;
    }

    @Override // com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @ls5(customType = "Color", name = "color")
    public void setColor(T t, Integer num) {
        t.setCurrentColor(num);
    }

    @ls5(name = "fill")
    public void setFill(T t, Dynamic dynamic) {
        t.setFill(dynamic);
    }

    @ls5(defaultFloat = 1.0f, name = "fillOpacity")
    public void setFillOpacity(T t, float f) {
        t.setFillOpacity(f);
    }

    @ls5(defaultInt = 1, name = "fillRule")
    public void setFillRule(T t, int i) {
        t.setFillRule(i);
    }

    @ls5(name = "filter")
    public void setFilter(T t, String str) {
        t.setFilter(str);
    }

    @ls5(name = "propList")
    public void setPropList(T t, ReadableArray readableArray) {
        t.setPropList(readableArray);
    }

    @ls5(name = "stroke")
    public void setStroke(T t, Dynamic dynamic) {
        t.setStroke(dynamic);
    }

    @ls5(name = "strokeDasharray")
    public void setStrokeDasharray(T t, Dynamic dynamic) {
        t.setStrokeDasharray(dynamic);
    }

    @ls5(name = "strokeDashoffset")
    public void setStrokeDashoffset(T t, float f) {
        t.setStrokeDashoffset(f);
    }

    @ls5(defaultInt = 1, name = "strokeLinecap")
    public void setStrokeLinecap(T t, int i) {
        t.setStrokeLinecap(i);
    }

    @ls5(defaultInt = 1, name = "strokeLinejoin")
    public void setStrokeLinejoin(T t, int i) {
        t.setStrokeLinejoin(i);
    }

    @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
    public void setStrokeMiterlimit(T t, float f) {
        t.setStrokeMiterlimit(f);
    }

    @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
    public void setStrokeOpacity(T t, float f) {
        t.setStrokeOpacity(f);
    }

    @ls5(name = "strokeWidth")
    public void setStrokeWidth(T t, Dynamic dynamic) {
        t.setStrokeWidth(dynamic);
    }

    @ls5(name = "vectorEffect")
    public void setVectorEffect(T t, int i) {
        t.setVectorEffect(i);
    }

    public void setFill(T t, ReadableMap readableMap) {
        t.setFill(readableMap);
    }

    public void setStroke(T t, ReadableMap readableMap) {
        t.setStroke(readableMap);
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class MaskManager extends GroupViewManagerAbstract<m> implements uk5 {
        public static final String REACT_CLASS = "RNSVGMask";

        public MaskManager() {
            super(VirtualViewManager.SVGClass.RNSVGMask);
            this.mDelegate = new bk5(this, 17);
        }

        @Override // com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.uk5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.uk5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.uk5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.uk5
        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((g) view, dynamic);
        }

        @Override // defpackage.uk5
        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @Override // defpackage.uk5
        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @Override // defpackage.uk5
        @ls5(name = "height")
        public void setHeight(m mVar, Dynamic dynamic) {
            mVar.getClass();
            mVar.F = ua6.b(dynamic);
            mVar.invalidate();
        }

        @Override // defpackage.uk5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.uk5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.uk5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.uk5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.uk5
        @ls5(name = "maskType")
        public void setMaskType(m mVar, int i) {
            if (i == 0) {
                mVar.H = 1;
            } else if (i == 1) {
                mVar.H = 2;
            }
            mVar.invalidate();
        }

        @Override // defpackage.uk5
        @ls5(name = "maskUnits")
        public void setMaskUnits(m mVar, int i) {
            if (i == 0) {
                mVar.G = 1;
            } else if (i == 1) {
                mVar.G = 2;
            }
            mVar.invalidate();
        }

        @Override // defpackage.uk5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.uk5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.uk5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.uk5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.uk5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @Override // defpackage.uk5
        @ls5(name = "width")
        public void setWidth(m mVar, Dynamic dynamic) {
            mVar.getClass();
            mVar.E = ua6.b(dynamic);
            mVar.invalidate();
        }

        @Override // defpackage.uk5
        @ls5(name = "x")
        public void setX(m mVar, Dynamic dynamic) {
            mVar.getClass();
            mVar.C = ua6.b(dynamic);
            mVar.invalidate();
        }

        @Override // defpackage.uk5
        @ls5(name = "y")
        public void setY(m mVar, Dynamic dynamic) {
            mVar.getClass();
            mVar.D = ua6.b(dynamic);
            mVar.invalidate();
        }

        @Override // defpackage.uk5
        @ls5(name = "maskContentUnits")
        public void setMaskContentUnits(m mVar, int i) {
            mVar.invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class TextPathViewManager extends TextViewManagerAbstract<o97> implements dl5 {
        public static final String REACT_CLASS = "RNSVGTextPath";

        public TextPathViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGTextPath);
            this.mDelegate = new bk5(this, 26);
        }

        @Override // com.horcrux.svg.RenderableViewManager.TextViewManagerAbstract, com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.dl5
        public /* bridge */ /* synthetic */ void setAlignmentBaseline(View view, String str) {
            super.setAlignmentBaseline((z0) view, str);
        }

        @Override // defpackage.dl5
        @ls5(name = "baselineShift")
        public /* bridge */ /* synthetic */ void setBaselineShift(View view, Dynamic dynamic) {
            super.setBaselineShift((z0) view, dynamic);
        }

        @Override // defpackage.dl5
        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @Override // defpackage.dl5
        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @Override // defpackage.dl5
        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        @Override // defpackage.dl5
        @ls5(name = "dx")
        public /* bridge */ /* synthetic */ void setDx(View view, Dynamic dynamic) {
            super.setDx((z0) view, dynamic);
        }

        @Override // defpackage.dl5
        @ls5(name = "dy")
        public /* bridge */ /* synthetic */ void setDy(View view, Dynamic dynamic) {
            super.setDy((z0) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @Override // defpackage.dl5
        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((z0) view, dynamic);
        }

        @Override // defpackage.dl5
        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @Override // defpackage.dl5
        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @Override // defpackage.dl5
        @ls5(name = "href")
        public void setHref(o97 o97Var, String str) {
            o97Var.N = str;
            o97Var.invalidate();
        }

        @Override // defpackage.dl5
        @ls5(name = "inlineSize")
        public /* bridge */ /* synthetic */ void setInlineSize(View view, Dynamic dynamic) {
            super.setInlineSize((z0) view, dynamic);
        }

        @Override // defpackage.dl5
        @ls5(name = "lengthAdjust")
        public /* bridge */ /* synthetic */ void setLengthAdjust(View view, String str) {
            super.setLengthAdjust((z0) view, str);
        }

        @Override // defpackage.dl5
        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @Override // defpackage.dl5
        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @Override // defpackage.dl5
        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @Override // defpackage.dl5
        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        @Override // defpackage.dl5
        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @Override // defpackage.dl5
        public void setMidLine(o97 o97Var, String str) {
            o97Var.getClass();
            o97Var.P = d37.r(str);
            o97Var.invalidate();
        }

        @Override // defpackage.dl5
        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @Override // defpackage.dl5
        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @Override // defpackage.dl5
        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        @Override // defpackage.dl5
        @ls5(name = "rotate")
        public /* bridge */ /* synthetic */ void setRotate(View view, Dynamic dynamic) {
            super.setRotate((z0) view, dynamic);
        }

        @ls5(name = "midLine")
        public void setSharp(o97 o97Var, String str) {
            o97Var.getClass();
            o97Var.P = d37.r(str);
            o97Var.invalidate();
        }

        @Override // defpackage.dl5
        @ls5(name = "side")
        public void setSide(o97 o97Var, String str) {
            o97Var.getClass();
            int i = 0;
            if (str == null) {
                of7.p("Name is null");
            } else if (str.equals("left")) {
                i = 1;
            } else if (str.equals("right")) {
                i = 2;
            } else {
                p70.s("No enum constant com.horcrux.svg.TextProperties.TextPathSide.".concat(str));
            }
            o97Var.O = i;
            o97Var.invalidate();
        }

        @Override // defpackage.dl5
        @ls5(name = "spacing")
        public void setSpacing(o97 o97Var, String str) {
            o97Var.getClass();
            if (str == null) {
                of7.p("Name is null");
            } else if (!str.equals("auto") && !str.equals("exact")) {
                p70.s("No enum constant com.horcrux.svg.TextProperties.TextPathSpacing.".concat(str));
            }
            o97Var.invalidate();
        }

        @Override // defpackage.dl5
        @ls5(name = "startOffset")
        public void setStartOffset(o97 o97Var, Dynamic dynamic) {
            o97Var.getClass();
            o97Var.Q = ua6.b(dynamic);
            o97Var.invalidate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        @Override // defpackage.dl5
        @ls5(name = "textLength")
        public /* bridge */ /* synthetic */ void setTextLength(View view, Dynamic dynamic) {
            super.setTextLength((z0) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dl5
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @Override // defpackage.dl5
        @ls5(name = "verticalAlign")
        public /* bridge */ /* synthetic */ void setVerticalAlign(View view, Dynamic dynamic) {
            super.setVerticalAlign((z0) view, dynamic);
        }

        @Override // defpackage.dl5
        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((z0) view, dynamic);
        }

        @Override // defpackage.dl5
        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((z0) view, dynamic);
        }

        @Override // com.horcrux.svg.RenderableViewManager.TextViewManagerAbstract
        @ls5(name = "method")
        public void setMethod(o97 o97Var, String str) {
            o97Var.r(str);
        }

        public TextPathViewManager(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
            this.mDelegate = new bk5(this, 26);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class TSpanViewManager extends TextViewManagerAbstract<y0> implements bl5 {
        public static final String REACT_CLASS = "RNSVGTSpan";

        public TSpanViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGTSpan);
            this.mDelegate = new bk5(this, 24);
        }

        @Override // com.horcrux.svg.RenderableViewManager.TextViewManagerAbstract, com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        public /* bridge */ /* synthetic */ void setAlignmentBaseline(View view, String str) {
            super.setAlignmentBaseline((z0) view, str);
        }

        @ls5(name = "baselineShift")
        public /* bridge */ /* synthetic */ void setBaselineShift(View view, Dynamic dynamic) {
            super.setBaselineShift((z0) view, dynamic);
        }

        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @ls5(name = "content")
        public void setContent(y0 y0Var, String str) {
            y0Var.O = str;
            y0Var.invalidate();
        }

        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        @ls5(name = "dx")
        public /* bridge */ /* synthetic */ void setDx(View view, Dynamic dynamic) {
            super.setDx((z0) view, dynamic);
        }

        @ls5(name = "dy")
        public /* bridge */ /* synthetic */ void setDy(View view, Dynamic dynamic) {
            super.setDy((z0) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((z0) view, dynamic);
        }

        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @ls5(name = "inlineSize")
        public /* bridge */ /* synthetic */ void setInlineSize(View view, Dynamic dynamic) {
            super.setInlineSize((z0) view, dynamic);
        }

        @ls5(name = "lengthAdjust")
        public /* bridge */ /* synthetic */ void setLengthAdjust(View view, String str) {
            super.setLengthAdjust((z0) view, str);
        }

        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        @ls5(name = "rotate")
        public /* bridge */ /* synthetic */ void setRotate(View view, Dynamic dynamic) {
            super.setRotate((z0) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        @ls5(name = "textLength")
        public /* bridge */ /* synthetic */ void setTextLength(View view, Dynamic dynamic) {
            super.setTextLength((z0) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @ls5(name = "verticalAlign")
        public /* bridge */ /* synthetic */ void setVerticalAlign(View view, Dynamic dynamic) {
            super.setVerticalAlign((z0) view, dynamic);
        }

        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((z0) view, dynamic);
        }

        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((z0) view, dynamic);
        }

        public TSpanViewManager(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
            this.mDelegate = new bk5(this, 24);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class TextViewManager extends TextViewManagerAbstract<z0> implements cl5 {
        public static final String REACT_CLASS = "RNSVGText";

        public TextViewManager() {
            super(VirtualViewManager.SVGClass.RNSVGText);
            this.mDelegate = new bk5(this, 25);
        }

        @Override // com.horcrux.svg.RenderableViewManager.TextViewManagerAbstract, com.horcrux.svg.RenderableViewManager.GroupViewManagerAbstract, com.horcrux.svg.RenderableViewManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        public /* bridge */ /* synthetic */ void setAlignmentBaseline(View view, String str) {
            super.setAlignmentBaseline((z0) view, str);
        }

        @ls5(name = "baselineShift")
        public /* bridge */ /* synthetic */ void setBaselineShift(View view, Dynamic dynamic) {
            super.setBaselineShift((z0) view, dynamic);
        }

        @ls5(name = "clipPath")
        public /* bridge */ /* synthetic */ void setClipPath(View view, String str) {
            super.setClipPath((VirtualView) view, str);
        }

        @ls5(name = "clipRule")
        public /* bridge */ /* synthetic */ void setClipRule(View view, int i) {
            super.setClipRule((VirtualView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(customType = "Color", name = "color")
        public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
            super.setColor((RenderableView) view, num);
        }

        @ls5(name = "display")
        public /* bridge */ /* synthetic */ void setDisplay(View view, String str) {
            super.setDisplay((VirtualView) view, str);
        }

        @ls5(name = "dx")
        public /* bridge */ /* synthetic */ void setDx(View view, Dynamic dynamic) {
            super.setDx((z0) view, dynamic);
        }

        @ls5(name = "dy")
        public /* bridge */ /* synthetic */ void setDy(View view, Dynamic dynamic) {
            super.setDy((z0) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "fill")
        public /* bridge */ /* synthetic */ void setFill(View view, Dynamic dynamic) {
            super.setFill((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "fillOpacity")
        public /* bridge */ /* synthetic */ void setFillOpacity(View view, float f) {
            super.setFillOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "fillRule")
        public /* bridge */ /* synthetic */ void setFillRule(View view, int i) {
            super.setFillRule((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "filter")
        public /* bridge */ /* synthetic */ void setFilter(View view, String str) {
            super.setFilter((RenderableView) view, str);
        }

        @ls5(name = "font")
        public /* bridge */ /* synthetic */ void setFont(View view, Dynamic dynamic) {
            super.setFont((z0) view, dynamic);
        }

        @ls5(name = "fontSize")
        public /* bridge */ /* synthetic */ void setFontSize(View view, Dynamic dynamic) {
            super.setFontSize((g) view, dynamic);
        }

        @ls5(name = "fontWeight")
        public /* bridge */ /* synthetic */ void setFontWeight(View view, Dynamic dynamic) {
            super.setFontWeight((g) view, dynamic);
        }

        @ls5(name = "inlineSize")
        public /* bridge */ /* synthetic */ void setInlineSize(View view, Dynamic dynamic) {
            super.setInlineSize((z0) view, dynamic);
        }

        @ls5(name = "lengthAdjust")
        public /* bridge */ /* synthetic */ void setLengthAdjust(View view, String str) {
            super.setLengthAdjust((z0) view, str);
        }

        @ls5(name = "markerEnd")
        public /* bridge */ /* synthetic */ void setMarkerEnd(View view, String str) {
            super.setMarkerEnd((VirtualView) view, str);
        }

        @ls5(name = "markerMid")
        public /* bridge */ /* synthetic */ void setMarkerMid(View view, String str) {
            super.setMarkerMid((VirtualView) view, str);
        }

        @ls5(name = "markerStart")
        public /* bridge */ /* synthetic */ void setMarkerStart(View view, String str) {
            super.setMarkerStart((VirtualView) view, str);
        }

        @ls5(name = "mask")
        public /* bridge */ /* synthetic */ void setMask(View view, String str) {
            super.setMask((VirtualView) view, str);
        }

        public /* bridge */ /* synthetic */ void setMatrix(View view, ReadableArray readableArray) {
            super.setMatrix((VirtualView) view, readableArray);
        }

        @ls5(name = RazorpayModuleImpl.MAP_KEY_WALLET_NAME)
        public /* bridge */ /* synthetic */ void setName(View view, String str) {
            super.setName((VirtualView) view, str);
        }

        @ls5(defaultFloat = 1.0f, name = "opacity")
        public /* bridge */ /* synthetic */ void setOpacity(View view, float f) {
            super.setOpacity((VirtualView) view, f);
        }

        @ls5(name = "pointerEvents")
        public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
            super.setPointerEvents((VirtualView) view, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "propList")
        public /* bridge */ /* synthetic */ void setPropList(View view, ReadableArray readableArray) {
            super.setPropList((RenderableView) view, readableArray);
        }

        @ls5(name = "responsible")
        public /* bridge */ /* synthetic */ void setResponsible(View view, boolean z) {
            super.setResponsible((VirtualView) view, z);
        }

        @ls5(name = "rotate")
        public /* bridge */ /* synthetic */ void setRotate(View view, Dynamic dynamic) {
            super.setRotate((z0) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "stroke")
        public /* bridge */ /* synthetic */ void setStroke(View view, Dynamic dynamic) {
            super.setStroke((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDasharray")
        public /* bridge */ /* synthetic */ void setStrokeDasharray(View view, Dynamic dynamic) {
            super.setStrokeDasharray((RenderableView) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeDashoffset")
        public /* bridge */ /* synthetic */ void setStrokeDashoffset(View view, float f) {
            super.setStrokeDashoffset((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinecap")
        public /* bridge */ /* synthetic */ void setStrokeLinecap(View view, int i) {
            super.setStrokeLinecap((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultInt = 1, name = "strokeLinejoin")
        public /* bridge */ /* synthetic */ void setStrokeLinejoin(View view, int i) {
            super.setStrokeLinejoin((RenderableView) view, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 4.0f, name = "strokeMiterlimit")
        public /* bridge */ /* synthetic */ void setStrokeMiterlimit(View view, float f) {
            super.setStrokeMiterlimit((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(defaultFloat = 1.0f, name = "strokeOpacity")
        public /* bridge */ /* synthetic */ void setStrokeOpacity(View view, float f) {
            super.setStrokeOpacity((RenderableView) view, f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "strokeWidth")
        public /* bridge */ /* synthetic */ void setStrokeWidth(View view, Dynamic dynamic) {
            super.setStrokeWidth((RenderableView) view, dynamic);
        }

        @ls5(name = "textLength")
        public /* bridge */ /* synthetic */ void setTextLength(View view, Dynamic dynamic) {
            super.setTextLength((z0) view, dynamic);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ls5(name = "vectorEffect")
        public /* bridge */ /* synthetic */ void setVectorEffect(View view, int i) {
            super.setVectorEffect((RenderableView) view, i);
        }

        @ls5(name = "verticalAlign")
        public /* bridge */ /* synthetic */ void setVerticalAlign(View view, Dynamic dynamic) {
            super.setVerticalAlign((z0) view, dynamic);
        }

        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((z0) view, dynamic);
        }

        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((z0) view, dynamic);
        }

        public TextViewManager(VirtualViewManager.SVGClass sVGClass) {
            super(sVGClass);
            this.mDelegate = new bk5(this, 25);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public static class FeFloodManager extends FilterPrimitiveManager<d> implements ik5 {
        public static final String REACT_CLASS = "RNSVGFeFlood";

        public FeFloodManager() {
            super(VirtualViewManager.SVGClass.RNSVGFeFlood);
            this.mDelegate = new bk5(this, 6);
        }

        @Override // com.horcrux.svg.RenderableViewManager.FilterPrimitiveManager, com.horcrux.svg.VirtualViewManager, com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
        public /* bridge */ /* synthetic */ void removeAllViews(View view) {
            super.removeAllViews(view);
        }

        @Override // defpackage.ik5
        @ls5(name = "floodColor")
        public void setFloodColor(d dVar, Dynamic dynamic) {
            if (dynamic != null) {
                dVar.getClass();
                if (!dynamic.isNull()) {
                    if (dynamic.getType().equals(ReadableType.Map)) {
                        dVar.k(dynamic.asMap());
                        return;
                    }
                    ReadableType type = dynamic.getType();
                    int i = 0;
                    if (type.equals(ReadableType.Number)) {
                        dVar.z = JavaOnlyArray.of(new Object[]{0, Integer.valueOf(dynamic.asInt())});
                    } else if (type.equals(ReadableType.Array)) {
                        dVar.z = dynamic.asArray();
                    } else {
                        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                        javaOnlyArray.pushInt(0);
                        Matcher matcher = d.B.matcher(dynamic.asString());
                        while (matcher.find()) {
                            double d = Double.parseDouble(matcher.group());
                            int i2 = i + 1;
                            if (i < 3) {
                                d /= 255.0d;
                            }
                            javaOnlyArray.pushDouble(d);
                            i = i2;
                        }
                        dVar.z = javaOnlyArray;
                    }
                    dVar.invalidate();
                    return;
                }
            }
            dVar.z = null;
            dVar.invalidate();
        }

        @Override // defpackage.ik5
        @ls5(defaultFloat = 1.0f, name = "floodOpacity")
        public void setFloodOpacity(d dVar, float f) {
            dVar.A = f;
            dVar.invalidate();
        }

        @Override // defpackage.ik5
        @ls5(name = "height")
        public /* bridge */ /* synthetic */ void setHeight(View view, Dynamic dynamic) {
            super.setHeight((o82) view, dynamic);
        }

        @Override // defpackage.ik5
        @ls5(name = "result")
        public /* bridge */ /* synthetic */ void setResult(View view, String str) {
            super.setResult((o82) view, str);
        }

        @Override // defpackage.ik5
        @ls5(name = "width")
        public /* bridge */ /* synthetic */ void setWidth(View view, Dynamic dynamic) {
            super.setWidth((o82) view, dynamic);
        }

        @Override // defpackage.ik5
        @ls5(name = "x")
        public /* bridge */ /* synthetic */ void setX(View view, Dynamic dynamic) {
            super.setX((o82) view, dynamic);
        }

        @Override // defpackage.ik5
        @ls5(name = "y")
        public /* bridge */ /* synthetic */ void setY(View view, Dynamic dynamic) {
            super.setY((o82) view, dynamic);
        }

        public void setFloodColor(d dVar, ReadableMap readableMap) {
            dVar.k(readableMap);
        }
    }
}
