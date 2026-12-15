package defpackage;

import expo.modules.filesystem.legacy.RelocatingOptions;
import expo.modules.kotlin.records.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a16 implements dz4 {
    public static final zy4 a;

    static {
        a16 a16Var = new a16();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        a = new zy4(RelocatingOptions.class, s58VarArr, new cz4[]{new cz4("from", mz4Var, s58VarArr2, fz4Var, 0, a16Var), new cz4("to", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, a16Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((RelocatingOptions) obj).getFrom();
        }
        if (i == 1) {
            obj.getClass();
            return ((RelocatingOptions) obj).getTo();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((RelocatingOptions) obj).from = (String) obj2;
        } else {
            if (i != 1) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((RelocatingOptions) obj).to = (String) obj2;
        }
    }
}
