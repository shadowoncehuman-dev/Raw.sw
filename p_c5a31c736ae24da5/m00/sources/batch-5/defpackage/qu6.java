package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.updates.reloadscreen.SpinnerOptions;
import expo.modules.updates.reloadscreen.SpinnerSize;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qu6 implements dz4 {
    public static final zy4 a;

    static {
        qu6 qu6Var = new qu6();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.l;
        mz4 mz4Var = mz4.x;
        a = new zy4(SpinnerOptions.class, s58VarArr, new cz4[]{new cz4("enabled", mz4Var, s58VarArr2, fz4Var, 0, qu6Var), new cz4("color", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 1, qu6Var), new cz4("size", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.a(SpinnerSize.class, true, null), 2, qu6Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((SpinnerOptions) obj).getEnabled();
        }
        if (i == 1) {
            obj.getClass();
            return ((SpinnerOptions) obj).getColor();
        }
        if (i == 2) {
            obj.getClass();
            return ((SpinnerOptions) obj).getSize();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((SpinnerOptions) obj).enabled = (Boolean) obj2;
        } else if (i == 1) {
            ((SpinnerOptions) obj).color = (String) obj2;
        } else if (i != 2) {
            jf4.k(String.valueOf(i));
        } else {
            ((SpinnerOptions) obj).size = (SpinnerSize) obj2;
        }
    }
}
