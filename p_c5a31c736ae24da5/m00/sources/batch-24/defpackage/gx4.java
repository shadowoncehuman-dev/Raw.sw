package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.webview.OnRenderProcessGoneEvent;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gx4 implements dz4 {
    public static final zy4 a;

    static {
        gx4 gx4Var = new gx4();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.i;
        mz4 mz4Var = mz4.x;
        a = new zy4(OnRenderProcessGoneEvent.class, s58VarArr, new cz4[]{new cz4("url", mz4Var, s58VarArr2, fz4Var, 0, gx4Var), new cz4("title", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, gx4Var), new cz4("didCrash", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.k, 2, gx4Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    @Override // defpackage.dz4
    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((OnRenderProcessGoneEvent) obj).getUrl();
        }
        if (i == 1) {
            obj.getClass();
            return ((OnRenderProcessGoneEvent) obj).getTitle();
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((OnRenderProcessGoneEvent) obj).getDidCrash());
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    @Override // defpackage.dz4
    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((OnRenderProcessGoneEvent) obj).url = (String) obj2;
        } else if (i == 1) {
            obj2.getClass();
            ((OnRenderProcessGoneEvent) obj).title = (String) obj2;
        } else {
            if (i != 2) {
                jf4.k(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((OnRenderProcessGoneEvent) obj).didCrash = ((Boolean) obj2).booleanValue();
        }
    }
}
