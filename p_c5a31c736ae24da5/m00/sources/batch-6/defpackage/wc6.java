package defpackage;

import expo.modules.kotlin.traits.SavableTrait;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wc6 implements dz4 {
    public static final zy4 a;

    static {
        wc6 wc6Var = new wc6();
        a = new zy4(SavableTrait.Companion.SavableBitmapOptions.class, new s58[]{new s58(by4.class, 24, er1.x)}, new cz4[]{new cz4("compression", mz4.x, un2.b, kz4.a, 0, wc6Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return Integer.valueOf(((SavableTrait.Companion.SavableBitmapOptions) obj).getCompression());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i != 0) {
            jf4.k(String.valueOf(i));
            return;
        }
        obj2.getClass();
        ((SavableTrait.Companion.SavableBitmapOptions) obj).compression = ((Integer) obj2).intValue();
    }
}
