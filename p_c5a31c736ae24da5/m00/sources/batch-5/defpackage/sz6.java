package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import com.testranker.android.R;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sz6 implements yl6 {
    public final int a;
    public final am6 b;
    public final int[][] c;
    public final am6[] d;
    public final rz6 e;
    public final rz6 f;
    public final rz6 g;
    public final rz6 h;

    public sz6(iv2 iv2Var) {
        this.a = iv2Var.b;
        this.b = (am6) iv2Var.d;
        this.c = (int[][]) iv2Var.e;
        this.d = (am6[]) iv2Var.f;
        this.e = (rz6) iv2Var.g;
        this.f = (rz6) iv2Var.h;
        this.g = (rz6) iv2Var.c;
        this.h = (rz6) iv2Var.i;
    }

    public static void e(iv2 iv2Var, Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = vh5.y;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                am6 am6VarA = am6.e(context, typedArrayObtainAttributes.getResourceId(0, 0), typedArrayObtainAttributes.getResourceId(1, 0)).a();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                iv2Var.a(StateSet.trimStateSet(iArr2, i), am6VarA);
            }
        }
    }

    public static sz6 f(Context context, TypedArray typedArray, int i) {
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0 || !Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return null;
        }
        iv2 iv2Var = new iv2(2);
        iv2Var.f();
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    e(iv2Var, context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                if (iv2Var.b == 0) {
                    return null;
                }
                return new sz6(iv2Var);
            } catch (Throwable th) {
                if (xml != null) {
                    try {
                        xml.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            iv2Var.f();
        }
    }

    public final am6 a(float f) {
        return g().a(f);
    }

    public final am6 b(int[] iArr) {
        int i;
        int i2;
        int[][] iArr2;
        int i3 = 0;
        while (true) {
            i = -1;
            i2 = this.a;
            iArr2 = this.c;
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                break;
            }
            i3++;
        }
        if (i3 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            for (int i4 = 0; i4 < i2; i4++) {
                if (StateSet.stateSetMatches(iArr2[i4], iArr3)) {
                    i = i4;
                    break;
                }
            }
            i3 = i;
        }
        am6[] am6VarArr = this.d;
        rz6 rz6Var = this.h;
        rz6 rz6Var2 = this.g;
        rz6 rz6Var3 = this.f;
        rz6 rz6Var4 = this.e;
        if (rz6Var4 == null && rz6Var3 == null && rz6Var2 == null && rz6Var == null) {
            return am6VarArr[i3];
        }
        zl6 zl6VarJ = am6VarArr[i3].j();
        if (rz6Var4 != null) {
            zl6VarJ.e = rz6Var4.c(iArr);
        }
        if (rz6Var3 != null) {
            zl6VarJ.f = rz6Var3.c(iArr);
        }
        if (rz6Var2 != null) {
            zl6VarJ.h = rz6Var2.c(iArr);
        }
        if (rz6Var != null) {
            zl6VarJ.g = rz6Var.c(iArr);
        }
        return zl6VarJ.a();
    }

    public final am6 c() {
        return g();
    }

    public final am6 d(o06 o06Var) {
        return g().d(o06Var);
    }

    public final am6 g() {
        am6 am6Var = this.b;
        rz6 rz6Var = this.h;
        rz6 rz6Var2 = this.g;
        rz6 rz6Var3 = this.f;
        rz6 rz6Var4 = this.e;
        if (rz6Var4 == null && rz6Var3 == null && rz6Var2 == null && rz6Var == null) {
            return am6Var;
        }
        zl6 zl6VarJ = am6Var.j();
        if (rz6Var4 != null) {
            zl6VarJ.e = rz6Var4.b;
        }
        if (rz6Var3 != null) {
            zl6VarJ.f = rz6Var3.b;
        }
        if (rz6Var2 != null) {
            zl6VarJ.h = rz6Var2.b;
        }
        if (rz6Var != null) {
            zl6VarJ.g = rz6Var.b;
        }
        return zl6VarJ.a();
    }

    public final boolean m() {
        rz6 rz6Var;
        rz6 rz6Var2;
        rz6 rz6Var3;
        rz6 rz6Var4;
        return this.a > 1 || ((rz6Var = this.e) != null && rz6Var.a > 1) || (((rz6Var2 = this.f) != null && rz6Var2.a > 1) || (((rz6Var3 = this.g) != null && rz6Var3.a > 1) || ((rz6Var4 = this.h) != null && rz6Var4.a > 1)));
    }
}
