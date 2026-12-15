package defpackage;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class jh {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};
    public static final int[] d = {R.attr.accessibilityHeading};
    public static final int[] e = {R.attr.accessibilityPaneTitle};
    public static final int[] f = {R.attr.screenReaderFocusable};
    public static final String[] g = {"android.widget.", "android.view.", "android.webkit."};
    public static final np6 h = new np6(0);
    public final Object[] a = new Object[2];

    public te a(Context context, AttributeSet attributeSet) {
        return new te(context, attributeSet, com.testranker.android.R.attr.autoCompleteTextViewStyle);
    }

    public ue b(Context context, AttributeSet attributeSet) {
        return new ue(context, attributeSet, com.testranker.android.R.attr.buttonStyle);
    }

    public we c(Context context, AttributeSet attributeSet) {
        return new we(context, attributeSet, com.testranker.android.R.attr.checkboxStyle);
    }

    public bg d(Context context, AttributeSet attributeSet) {
        return new bg(context, attributeSet);
    }

    public bh e(Context context, AttributeSet attributeSet) {
        return new bh(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        np6 np6Var = h;
        Constructor constructor = (Constructor) np6Var.get(str);
        try {
            if (constructor == null) {
                constructor = Class.forName(str2 != null ? str2.concat(str) : str, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
                np6Var.put(str, constructor);
            }
            constructor.setAccessible(true);
            return (View) constructor.newInstance(this.a);
        } catch (Exception unused) {
            return null;
        }
    }
}
