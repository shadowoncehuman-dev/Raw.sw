package defpackage;

import expo.modules.clipboard.GetStringOptions;
import expo.modules.clipboard.StringFormat;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ym2 implements dz4 {
    public static final zy4 a;

    static {
        ym2 ym2Var = new ym2();
        er1 er1Var = er1.x;
        a = new zy4(GetStringOptions.class, new s58[]{new s58(by4.class, 24, er1Var)}, new cz4[]{new cz4("preferredFormat", mz4.x, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(StringFormat.class, false, null), 0, ym2Var)}, un2.c);
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((GetStringOptions) obj).getPreferredFormat();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i != 0) {
            jf4.k(String.valueOf(i));
        } else {
            obj2.getClass();
            ((GetStringOptions) obj).setPreferredFormat((StringFormat) obj2);
        }
    }
}
