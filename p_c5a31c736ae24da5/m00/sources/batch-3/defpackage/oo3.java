package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class oo3 extends lt5 {
    public final ea0 c;

    public oo3() {
        ea0 ea0Var = new ea0();
        ea0Var.y = p78.y;
        this.c = ea0Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "alignContent")
    public void setAlignContent(String str) {
        g78 g78Var = g78.FLEX_START;
        if (str == null) {
            a(g78Var);
            return;
        }
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    a(g78.STRETCH);
                    return;
                }
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    a(g78.BASELINE);
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    a(g78.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    a(g78Var);
                    return;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    a(g78.AUTO);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    a(g78.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    a(g78.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    a(g78.SPACE_AROUND);
                    return;
                }
                break;
            case 2055030478:
                if (str.equals("space-evenly")) {
                    a(g78.SPACE_EVENLY);
                    return;
                }
                break;
        }
        g12.s("ReactNative", "invalid value for alignContent: ".concat(str));
        a(g78Var);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "alignItems")
    public void setAlignItems(String str) {
        g78 g78Var = g78.STRETCH;
        if (str == null) {
            b(g78Var);
            return;
        }
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    b(g78Var);
                    return;
                }
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    b(g78.BASELINE);
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    b(g78.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    b(g78.FLEX_START);
                    return;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    b(g78.AUTO);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    b(g78.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    b(g78.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    b(g78.SPACE_AROUND);
                    return;
                }
                break;
        }
        g12.s("ReactNative", "invalid value for alignItems: ".concat(str));
        b(g78Var);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "alignSelf")
    public void setAlignSelf(String str) {
        g78 g78Var = g78.AUTO;
        if (str == null) {
            c(g78Var);
            return;
        }
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    c(g78.STRETCH);
                    return;
                }
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    c(g78.BASELINE);
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c(g78.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    c(g78.FLEX_START);
                    return;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    c(g78Var);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    c(g78.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    c(g78.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    c(g78.SPACE_AROUND);
                    return;
                }
                break;
        }
        g12.s("ReactNative", "invalid value for alignSelf: ".concat(str));
        c(g78Var);
    }

    @ls5(defaultFloat = Float.NaN, name = "aspectRatio")
    public void setAspectRatio(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(((YogaNodeJNIBase) this.a).y, f);
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderWidth", "borderStartWidth", "borderEndWidth", "borderTopWidth", "borderBottomWidth", "borderLeftWidth", "borderRightWidth"})
    public void setBorderWidths(int i, float f) {
        int i2 = ey7.a[i];
        sn2.c(null);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027 */
    @ls5(name = "columnGap")
    public void setColumnGap(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetGapJNI(((YogaNodeJNIBase) m78Var).y, 0, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetGapPercentJNI(((YogaNodeJNIBase) m78Var).y, 0, ea0Var.x);
        } else if (iOrdinal == 3) {
            YogaNative.jni_YGNodeStyleSetGapJNI(((YogaNodeJNIBase) m78Var).y, 0, ea0Var.x);
        }
        dynamic.recycle();
    }

    @ls5(name = "display")
    public void setDisplay(String str) {
        h78 h78Var = h78.FLEX;
        if (str == null) {
            d(h78Var);
            return;
        }
        if (str.equals("flex")) {
            d(h78Var);
        } else if (str.equals("none")) {
            d(h78.NONE);
        } else {
            g12.s("ReactNative", "invalid value for display: ".concat(str));
            d(h78Var);
        }
    }

    @ls5(defaultFloat = 0.0f, name = "flex")
    public void setFlex(float f) {
        YogaNative.jni_YGNodeStyleSetFlexJNI(((YogaNodeJNIBase) this.a).y, f);
    }

    @ls5(name = "flexBasis")
    public void setFlexBasis(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetFlexBasisJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 3) {
            YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(((YogaNodeJNIBase) m78Var).y);
        }
        dynamic.recycle();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "flexDirection")
    public void setFlexDirection(String str) {
        i78 i78Var = i78.COLUMN;
        if (str == null) {
            e(i78Var);
            return;
        }
        switch (str.hashCode()) {
            case -1448970769:
                if (str.equals("row-reverse")) {
                    e(i78.ROW_REVERSE);
                    return;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    e(i78Var);
                    return;
                }
                break;
            case 113114:
                if (str.equals("row")) {
                    e(i78.ROW);
                    return;
                }
                break;
            case 1272730475:
                if (str.equals("column-reverse")) {
                    e(i78.COLUMN_REVERSE);
                    return;
                }
                break;
        }
        g12.s("ReactNative", "invalid value for flexDirection: ".concat(str));
        e(i78Var);
    }

    @ls5(defaultFloat = 0.0f, name = "flexGrow")
    public void setFlexGrow(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(((YogaNodeJNIBase) this.a).y, f);
    }

    @ls5(defaultFloat = 0.0f, name = "flexShrink")
    public void setFlexShrink(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(((YogaNodeJNIBase) this.a).y, f);
    }

    @ls5(name = "flexWrap")
    public void setFlexWrap(String str) {
        q78 q78Var = q78.y;
        if (str == null) {
            f(q78Var);
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1039592053) {
            if (iHashCode != -749527969) {
                if (iHashCode == 3657802 && str.equals("wrap")) {
                    f(q78.z);
                    return;
                }
            } else if (str.equals("wrap-reverse")) {
                f(q78.A);
                return;
            }
        } else if (str.equals("nowrap")) {
            f(q78Var);
            return;
        }
        g12.s("ReactNative", "invalid value for flexWrap: ".concat(str));
        f(q78Var);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026 */
    @ls5(name = "gap")
    public void setGap(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetGapJNI(((YogaNodeJNIBase) m78Var).y, 2, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetGapJNI(((YogaNodeJNIBase) m78Var).y, 2, ea0Var.x);
        } else if (iOrdinal == 3) {
            YogaNative.jni_YGNodeStyleSetGapJNI(((YogaNodeJNIBase) m78Var).y, 2, ea0Var.x);
        }
        dynamic.recycle();
    }

    @ls5(name = "height")
    public void setHeight(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetHeightJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetHeightPercentJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 3) {
            YogaNative.jni_YGNodeStyleSetHeightAutoJNI(((YogaNodeJNIBase) m78Var).y);
        }
        dynamic.recycle();
    }

    @ls5(name = "inset")
    public void setInset(Dynamic dynamic) {
        dynamic.getClass();
    }

    @ms5(names = {"insetBlock", "insetBlockEnd", "insetBlockStart"})
    public void setInsetBlock(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ms5(names = {"insetInline", "insetInlineEnd", "insetInlineStart"})
    public void setInsetInline(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "justifyContent")
    public void setJustifyContent(String str) {
        j78 j78Var = j78.y;
        if (str == null) {
            g(j78Var);
            return;
        }
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    g(j78.z);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    g(j78Var);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    g(j78.B);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    g(j78.A);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    g(j78.C);
                    return;
                }
                break;
            case 2055030478:
                if (str.equals("space-evenly")) {
                    g(j78.D);
                    return;
                }
                break;
        }
        g12.s("ReactNative", "invalid value for justifyContent: ".concat(str));
        g(j78Var);
    }

    @ms5(names = {"marginBlock", "marginBlockEnd", "marginBlockStart"})
    public void setMarginBlock(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ms5(names = {"marginInline", "marginInlineEnd", "marginInlineStart"})
    public void setMarginInline(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ms5(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i, Dynamic dynamic) {
        dynamic.getClass();
        int i2 = ey7.b[i];
        sn2.c(null);
        throw null;
    }

    @ls5(name = "maxHeight")
    public void setMaxHeight(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetMaxHeightJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        }
        dynamic.recycle();
    }

    @ls5(name = "maxWidth")
    public void setMaxWidth(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetMaxWidthJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        }
        dynamic.recycle();
    }

    @ls5(name = "minHeight")
    public void setMinHeight(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetMinHeightJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        }
        dynamic.recycle();
    }

    @ls5(name = "minWidth")
    public void setMinWidth(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetMinWidthJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        }
        dynamic.recycle();
    }

    @ls5(name = "overflow")
    public void setOverflow(String str) {
        n78 n78Var = n78.y;
        if (str == null) {
            h(n78Var);
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1217487446) {
            if (iHashCode != -907680051) {
                if (iHashCode == 466743410 && str.equals("visible")) {
                    h(n78Var);
                    return;
                }
            } else if (str.equals("scroll")) {
                h(n78.A);
                return;
            }
        } else if (str.equals("hidden")) {
            h(n78.z);
            return;
        }
        g12.s("ReactNative", "invalid value for overflow: ".concat(str));
        h(n78Var);
    }

    @ms5(names = {"paddingBlock", "paddingBlockEnd", "paddingBlockStart"})
    public void setPaddingBlock(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ms5(names = {"paddingInline", "paddingInlineEnd", "paddingInlineStart"})
    public void setPaddingInline(int i, Dynamic dynamic) {
        dynamic.getClass();
    }

    @ms5(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i, Dynamic dynamic) {
        dynamic.getClass();
        int i2 = ey7.b[i];
        sn2.c(null);
        throw null;
    }

    @ls5(name = "position")
    public void setPosition(String str) {
        o78 o78Var = o78.y;
        if (str == null) {
            i(o78Var);
            return;
        }
        if (str.equals("relative")) {
            i(o78Var);
        } else if (str.equals("absolute")) {
            i(o78.z);
        } else {
            g12.s("ReactNative", "invalid value for position: ".concat(str));
            i(o78Var);
        }
    }

    @ms5(names = {"start", "end", "left", "right", "top", "bottom"})
    public void setPositionValues(int i, Dynamic dynamic) {
        dynamic.getClass();
        int i2 = new int[]{4, 5, 0, 2, 1, 3}[i];
        sn2.c(null);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026 */
    @ls5(name = "rowGap")
    public void setRowGap(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetGapJNI(((YogaNodeJNIBase) m78Var).y, 1, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetGapPercentJNI(((YogaNodeJNIBase) m78Var).y, 1, ea0Var.x);
        } else if (iOrdinal == 3) {
            YogaNative.jni_YGNodeStyleSetGapJNI(((YogaNodeJNIBase) m78Var).y, 1, ea0Var.x);
        }
        dynamic.recycle();
    }

    @ls5(name = "width")
    public void setWidth(Dynamic dynamic) {
        dynamic.getClass();
        ea0 ea0Var = this.c;
        ea0Var.a(dynamic);
        int iOrdinal = ((p78) ea0Var.y).ordinal();
        m78 m78Var = this.a;
        if (iOrdinal == 0 || iOrdinal == 1) {
            YogaNative.jni_YGNodeStyleSetWidthJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 2) {
            YogaNative.jni_YGNodeStyleSetWidthPercentJNI(((YogaNodeJNIBase) m78Var).y, ea0Var.x);
        } else if (iOrdinal == 3) {
            YogaNative.jni_YGNodeStyleSetWidthAutoJNI(((YogaNodeJNIBase) m78Var).y);
        }
        dynamic.recycle();
    }

    @ls5(name = "collapsable")
    public void setCollapsable(boolean z) {
    }

    @ls5(name = "collapsableChildren")
    public void setCollapsableChildren(boolean z) {
    }

    @ls5(name = "onLayout")
    public void setShouldNotifyOnLayout(boolean z) {
    }

    @ls5(name = "onPointerEnter")
    public void setShouldNotifyPointerEnter(boolean z) {
    }

    @ls5(name = "onPointerLeave")
    public void setShouldNotifyPointerLeave(boolean z) {
    }

    @ls5(name = "onPointerMove")
    public void setShouldNotifyPointerMove(boolean z) {
    }
}
