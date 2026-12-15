package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.testranker.android.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kw {
    public final jw a;
    public final jw b = new jw();
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final int k;
    public int l;

    public kw(Context context, jw jwVar) {
        AttributeSet attributeSetAsAttributeSet;
        int styleAttribute;
        int next;
        jwVar = jwVar == null ? new jw() : jwVar;
        int i = jwVar.x;
        if (i != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSetAsAttributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayW = oc8.w(context, attributeSetAsAttributeSet, vh5.c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.c = typedArrayW.getDimensionPixelSize(5, -1);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayW.getDimensionPixelSize(15, -1);
        this.e = typedArrayW.getDimension(13, resources.getDimension(R.dimen.m3_badge_size));
        this.g = typedArrayW.getDimension(18, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f = typedArrayW.getDimension(4, resources.getDimension(R.dimen.m3_badge_size));
        this.h = typedArrayW.getDimension(14, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.k = typedArrayW.getInt(25, 1);
        this.l = typedArrayW.getInt(2, 0);
        jw jwVar2 = this.b;
        int i2 = jwVar.F;
        jwVar2.F = i2 == -2 ? 255 : i2;
        int i3 = jwVar.H;
        if (i3 != -2) {
            jwVar2.H = i3;
        } else {
            boolean zHasValue = typedArrayW.hasValue(24);
            jw jwVar3 = this.b;
            if (zHasValue) {
                jwVar3.H = typedArrayW.getInt(24, 0);
            } else {
                jwVar3.H = -1;
            }
        }
        String str = jwVar.G;
        if (str != null) {
            this.b.G = str;
        } else if (typedArrayW.hasValue(8)) {
            this.b.G = typedArrayW.getString(8);
        }
        jw jwVar4 = this.b;
        jwVar4.L = jwVar.L;
        CharSequence charSequence = jwVar.M;
        jwVar4.M = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        jw jwVar5 = this.b;
        int i4 = jwVar.N;
        jwVar5.N = i4 == 0 ? R.plurals.mtrl_badge_content_description : i4;
        int i5 = jwVar.O;
        jwVar5.O = i5 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i5;
        Boolean bool = jwVar.Q;
        jwVar5.Q = Boolean.valueOf(bool == null || bool.booleanValue());
        jw jwVar6 = this.b;
        int i6 = jwVar.I;
        jwVar6.I = i6 == -2 ? typedArrayW.getInt(22, -2) : i6;
        jw jwVar7 = this.b;
        int i7 = jwVar.J;
        jwVar7.J = i7 == -2 ? typedArrayW.getInt(23, -2) : i7;
        jw jwVar8 = this.b;
        Integer num = jwVar.B;
        jwVar8.B = Integer.valueOf(num == null ? typedArrayW.getResourceId(6, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        jw jwVar9 = this.b;
        Integer num2 = jwVar.C;
        jwVar9.C = Integer.valueOf(num2 == null ? typedArrayW.getResourceId(7, 0) : num2.intValue());
        jw jwVar10 = this.b;
        Integer num3 = jwVar.D;
        jwVar10.D = Integer.valueOf(num3 == null ? typedArrayW.getResourceId(16, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        jw jwVar11 = this.b;
        Integer num4 = jwVar.E;
        jwVar11.E = Integer.valueOf(num4 == null ? typedArrayW.getResourceId(17, 0) : num4.intValue());
        jw jwVar12 = this.b;
        Integer num5 = jwVar.y;
        jwVar12.y = Integer.valueOf(num5 == null ? vj8.j(context, typedArrayW, 1).getDefaultColor() : num5.intValue());
        jw jwVar13 = this.b;
        Integer num6 = jwVar.A;
        jwVar13.A = Integer.valueOf(num6 == null ? typedArrayW.getResourceId(9, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = jwVar.z;
        if (num7 != null) {
            this.b.z = num7;
        } else {
            boolean zHasValue2 = typedArrayW.hasValue(10);
            jw jwVar14 = this.b;
            if (zHasValue2) {
                jwVar14.z = Integer.valueOf(vj8.j(context, typedArrayW, 10).getDefaultColor());
            } else {
                this.b.z = Integer.valueOf(new o87(context, jwVar14.A.intValue()).k.getDefaultColor());
            }
        }
        jw jwVar15 = this.b;
        Integer num8 = jwVar.P;
        jwVar15.P = Integer.valueOf(num8 == null ? typedArrayW.getInt(3, 8388661) : num8.intValue());
        jw jwVar16 = this.b;
        Integer num9 = jwVar.R;
        jwVar16.R = Integer.valueOf(num9 == null ? typedArrayW.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        jw jwVar17 = this.b;
        Integer num10 = jwVar.S;
        jwVar17.S = Integer.valueOf(num10 == null ? typedArrayW.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        jw jwVar18 = this.b;
        Integer num11 = jwVar.T;
        jwVar18.T = Integer.valueOf(num11 == null ? typedArrayW.getDimensionPixelOffset(19, 0) : num11.intValue());
        jw jwVar19 = this.b;
        Integer num12 = jwVar.U;
        jwVar19.U = Integer.valueOf(num12 == null ? typedArrayW.getDimensionPixelOffset(26, 0) : num12.intValue());
        jw jwVar20 = this.b;
        Integer num13 = jwVar.V;
        jwVar20.V = Integer.valueOf(num13 == null ? typedArrayW.getDimensionPixelOffset(20, jwVar20.T.intValue()) : num13.intValue());
        jw jwVar21 = this.b;
        Integer num14 = jwVar.W;
        jwVar21.W = Integer.valueOf(num14 == null ? typedArrayW.getDimensionPixelOffset(27, jwVar21.U.intValue()) : num14.intValue());
        jw jwVar22 = this.b;
        Integer num15 = jwVar.Z;
        jwVar22.Z = Integer.valueOf(num15 == null ? typedArrayW.getDimensionPixelOffset(21, 0) : num15.intValue());
        jw jwVar23 = this.b;
        Integer num16 = jwVar.X;
        jwVar23.X = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        jw jwVar24 = this.b;
        Integer num17 = jwVar.Y;
        jwVar24.Y = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        jw jwVar25 = this.b;
        Boolean bool2 = jwVar.a0;
        jwVar25.a0 = Boolean.valueOf(bool2 == null ? typedArrayW.getBoolean(0, false) : bool2.booleanValue());
        typedArrayW.recycle();
        Locale locale = jwVar.K;
        jw jwVar26 = this.b;
        if (locale == null) {
            jwVar26.K = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            jwVar26.K = locale;
        }
        this.a = jwVar;
    }

    public final boolean a() {
        return this.b.G != null;
    }
}
