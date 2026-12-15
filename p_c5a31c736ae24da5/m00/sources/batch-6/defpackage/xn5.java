package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class xn5 {
    public static final TypedValue a = new TypedValue();

    /* JADX WARN: Code duplicated, block: B:35:0x00c1 */
    public static final Drawable a(Context context, ReadableMap readableMap) {
        Object objValueOf;
        Integer color;
        int color2;
        int identifier;
        String string = readableMap.getString("type");
        boolean zEquals = "ThemeAttrAndroid".equals(string);
        TypedValue typedValue = a;
        if (zEquals) {
            String string2 = readableMap.getString("attribute");
            if (string2 == null) {
                jf4.p("JS description missing 'attribute' field");
                return null;
            }
            if ("selectableItemBackground".equals(string2)) {
                identifier = R.attr.selectableItemBackground;
            } else {
                identifier = "selectableItemBackgroundBorderless".equals(string2) ? R.attr.selectableItemBackgroundBorderless : context.getResources().getIdentifier(string2, "attr", "android");
            }
            if (context.getTheme().resolveAttribute(identifier, typedValue, true)) {
                Drawable drawable = context.getResources().getDrawable(typedValue.resourceId, context.getTheme());
                if (readableMap.hasKey("rippleRadius") && (drawable instanceof RippleDrawable)) {
                    ((RippleDrawable) drawable).setRadius((int) ak4.E((float) readableMap.getDouble("rippleRadius")));
                }
                return drawable;
            }
            throw new JSApplicationIllegalArgumentException("Attribute " + string2 + " with id " + identifier + " couldn't be resolved into a drawable");
        }
        if (!"RippleAndroid".equals(string)) {
            jf4.p(dr0.i("Invalid type for android drawable: ", string));
            return null;
        }
        if (!readableMap.hasKey("color") || readableMap.isNull("color")) {
            objValueOf = null;
        } else {
            int i = wn5.a[readableMap.getType("color").ordinal()];
            if (i == 1) {
                objValueOf = Double.valueOf(readableMap.getDouble("color"));
            } else if (i != 2) {
                objValueOf = null;
            } else {
                objValueOf = readableMap.getMap("color");
            }
        }
        try {
            color = ColorPropConverter.getColor(objValueOf, context);
        } catch (JSApplicationCausedNativeException e) {
            g12.v(e, "android_ripple: color resource not found, using colorControlHighlight", new Object[0]);
            color = null;
        }
        if (color != null) {
            color2 = color.intValue();
        } else {
            if (!context.getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
                jf4.p("Attribute colorControlHighlight couldn't be resolved into a drawable");
                return null;
            }
            color2 = context.getResources().getColor(typedValue.resourceId, context.getTheme());
        }
        if (color != null && readableMap.hasKey("alpha") && !readableMap.isNull("alpha")) {
            color2 = Color.argb(vl8.J(((double) Color.alpha(color2)) * j93.f(readableMap.getDouble("alpha"))), Color.red(color2), Color.green(color2), Color.blue(color2));
        }
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{color2}), null, (readableMap.hasKey("borderless") && !readableMap.isNull("borderless") && readableMap.getBoolean("borderless")) ? null : new ColorDrawable(-1));
        if (readableMap.hasKey("rippleRadius")) {
            rippleDrawable.setRadius((int) ak4.E((float) readableMap.getDouble("rippleRadius")));
        }
        return rippleDrawable;
    }
}
