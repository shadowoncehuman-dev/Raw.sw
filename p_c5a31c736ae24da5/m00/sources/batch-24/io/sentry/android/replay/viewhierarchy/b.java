package io.sentry.android.replay.viewhierarchy;

import android.view.View;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.TextUnit;
import defpackage.fq3;
import io.sentry.ILogger;
import io.sentry.android.replay.c0;
import io.sentry.r5;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class b {
    public static final Lazy a = ej2.A(fq3.z, a.x);
    public static boolean b;
    public static WeakReference c;

    public static h a(LayoutNode layoutNode, h hVar, boolean z, vv6 vv6Var, ILogger iLogger) {
        TextLayoutInput layoutInput;
        TextStyle style;
        TextLayoutInput layoutInput2;
        TextStyle style2;
        AccessibilityAction accessibilityAction;
        Function1 function1;
        if (!layoutNode.isPlaced() || !layoutNode.isAttached()) {
            return null;
        }
        if (z) {
            c = new WeakReference(LayoutCoordinatesKt.findRootCoordinates(layoutNode.getCoordinates()));
        }
        LayoutCoordinates coordinates = layoutNode.getCoordinates();
        WeakReference weakReference = c;
        Rect rectA = io.sentry.android.replay.util.g.a(coordinates, weakReference != null ? (LayoutCoordinates) weakReference.get() : null);
        boolean z2 = false;
        try {
            SemanticsConfiguration semanticsConfigurationD = d(layoutNode);
            boolean z3 = !c.c(layoutNode) && (semanticsConfigurationD == null || !semanticsConfigurationD.contains(SemanticsProperties.INSTANCE.getInvisibleToUser())) && rectA.getBottom() - rectA.getTop() > 0.0f && rectA.getRight() - rectA.getLeft() > 0.0f;
            boolean z4 = (semanticsConfigurationD != null && semanticsConfigurationD.contains(SemanticsActions.INSTANCE.getSetText())) || (semanticsConfigurationD != null && semanticsConfigurationD.contains(SemanticsProperties.INSTANCE.getEditableText()));
            if ((semanticsConfigurationD != null && semanticsConfigurationD.contains(SemanticsProperties.INSTANCE.getText())) || z4) {
                boolean z5 = z3 && e(semanticsConfigurationD, false, vv6Var);
                ArrayList arrayList = new ArrayList();
                if (semanticsConfigurationD != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(semanticsConfigurationD, SemanticsActions.INSTANCE.getGetTextLayoutResult())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                }
                TextLayoutResult textLayoutResult = (TextLayoutResult) gl0.D0(arrayList);
                Color colorC = (textLayoutResult == null || (layoutInput2 = textLayoutResult.getLayoutInput()) == null || (style2 = layoutInput2.getStyle()) == null) ? null : Color.box-impl(style2.getColor-0d7_KjU());
                if (colorC != null && colorC.unbox-impl() == 16) {
                    colorC = io.sentry.android.replay.util.g.c(layoutNode);
                }
                TextUnit textUnit = (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null || (style = layoutInput.getStyle()) == null) ? null : TextUnit.box-impl(style.getFontSize-XSAIIZE());
                io.sentry.android.replay.util.b bVar = (textLayoutResult == null || z4 || (textUnit != null ? TextUnit.equals-impl0(textUnit.unbox-impl(), TextUnit.Companion.getUnspecified-XSAIIZE()) : false)) ? null : new io.sentry.android.replay.util.b(textLayoutResult);
                Integer numValueOf = colorC != null ? Integer.valueOf(ColorKt.toArgb-8_81llA(colorC.unbox-impl()) | (-16777216)) : null;
                rectA.getLeft();
                rectA.getTop();
                return new g(bVar, numValueOf, 0, 0, layoutNode.getWidth(), layoutNode.getHeight(), hVar.c, hVar, z5, z3, io.sentry.android.replay.util.g.d(rectA));
            }
            Painter painterB = io.sentry.android.replay.util.g.b(layoutNode);
            if (painterB == null) {
                if (z3 && e(semanticsConfigurationD, false, vv6Var)) {
                    z2 = true;
                }
                rectA.getLeft();
                rectA.getTop();
                return new d(layoutNode.getWidth(), layoutNode.getHeight(), hVar.c, hVar, z2, z3, io.sentry.android.replay.util.g.d(rectA));
            }
            boolean z6 = z3 && e(semanticsConfigurationD, true, vv6Var);
            rectA.getLeft();
            rectA.getTop();
            int width = layoutNode.getWidth();
            int height = layoutNode.getHeight();
            float f = hVar.c;
            if (z6) {
                String name = painterB.getClass().getName();
                if (!m17.j0(name, "Vector", false) && !m17.j0(name, "Color", false) && !m17.j0(name, "Brush", false)) {
                    z2 = true;
                }
            }
            return new e(width, height, f, hVar, z2, z3, io.sentry.android.replay.util.g.d(rectA));
        } catch (Throwable th) {
            if (!b) {
                b = true;
                iLogger.k(r5.ERROR, th, "Error retrieving semantics information from Compose tree. Most likely you're using\nan unsupported version of androidx.compose.ui:ui. The supported\nversion range is 1.5.0 - 1.10.2.\nIf you're using a newer version, please open a github issue with the version\nyou're using, so we can add support for it.", new Object[0]);
            }
            if ("true".equalsIgnoreCase(System.getProperty("io.sentry.replay.compose.fail-fast"))) {
                throw th;
            }
            rectA.getLeft();
            rectA.getTop();
            return new d(layoutNode.getWidth(), layoutNode.getHeight(), hVar.c, hVar, true, !c.c(layoutNode) && rectA.getBottom() - rectA.getTop() > 0.0f && rectA.getRight() - rectA.getLeft() > 0.0f, io.sentry.android.replay.util.g.d(rectA));
        }
    }

    public static boolean b(View view, h hVar, vv6 vv6Var, ILogger iLogger) {
        vv6Var.getClass();
        iLogger.getClass();
        m17.j0(view.getClass().getName(), "AndroidComposeView", false);
        return false;
    }

    public static String c(boolean z, SemanticsConfiguration semanticsConfiguration) {
        if (z) {
            return "android.widget.ImageView";
        }
        if (semanticsConfiguration != null) {
            return (semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getText()) || semanticsConfiguration.contains(SemanticsActions.INSTANCE.getSetText()) || semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getEditableText())) ? "android.widget.TextView" : "android.view.View";
        }
        return "android.view.View";
    }

    public static final SemanticsConfiguration d(LayoutNode layoutNode) {
        layoutNode.getClass();
        try {
            return layoutNode.getSemanticsConfiguration();
        } catch (Throwable th) {
            Lazy lazy = a;
            if (((Method) lazy.getValue()) == null) {
                throw th;
            }
            Method method = (Method) lazy.getValue();
            method.getClass();
            return (SemanticsConfiguration) method.invoke(layoutNode, null);
        }
    }

    public static boolean e(SemanticsConfiguration semanticsConfiguration, boolean z, vv6 vv6Var) {
        String str = semanticsConfiguration != null ? (String) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, c0.a) : null;
        if (t73.d(str, "unmask")) {
            vv6Var.p();
            return false;
        }
        if (t73.d(str, "mask")) {
            vv6Var.p();
            return true;
        }
        String strC = c(z, semanticsConfiguration);
        if (((CopyOnWriteArraySet) vv6Var.d).contains(strC)) {
            return false;
        }
        return ((CopyOnWriteArraySet) vv6Var.c).contains(strC);
    }

    public static void f(LayoutNode layoutNode, h hVar, boolean z, vv6 vv6Var, ILogger iLogger) throws IllegalAccessException, InvocationTargetException {
        List listA = c.a(layoutNode);
        if (listA.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(listA.size());
        int size = listA.size();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode2 = (LayoutNode) listA.get(i);
            h hVarA = a(layoutNode2, hVar, z, vv6Var, iLogger);
            if (hVarA != null) {
                arrayList.add(hVarA);
                f(layoutNode2, hVarA, false, vv6Var, iLogger);
            }
        }
        hVar.g = arrayList;
    }
}
