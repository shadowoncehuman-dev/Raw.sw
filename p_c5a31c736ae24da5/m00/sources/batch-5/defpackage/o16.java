package defpackage;

import expo.modules.font.RenderToImageOptions;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o16 implements dz4 {
    public static final zy4 a;

    static {
        o16 o16Var = new o16();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        a = new zy4(RenderToImageOptions.class, s58VarArr, new cz4[]{new cz4("fontFamily", mz4Var, s58VarArr2, fz4Var, 0, o16Var), new cz4("size", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.e, 1, o16Var), new cz4("lineHeight", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.f, 2, o16Var), new cz4("color", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a, 3, o16Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((RenderToImageOptions) obj).getFontFamily();
        }
        if (i == 1) {
            obj.getClass();
            return Float.valueOf(((RenderToImageOptions) obj).getSize());
        }
        if (i == 2) {
            obj.getClass();
            return ((RenderToImageOptions) obj).getLineHeight();
        }
        if (i == 3) {
            obj.getClass();
            return Integer.valueOf(((RenderToImageOptions) obj).getColor());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((RenderToImageOptions) obj).fontFamily = (String) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((RenderToImageOptions) obj).size = ((Float) obj2).floatValue();
        } else if (i == 2) {
            ((RenderToImageOptions) obj).lineHeight = (Float) obj2;
        } else {
            if (i != 3) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((RenderToImageOptions) obj).color = ((Integer) obj2).intValue();
        }
    }
}
