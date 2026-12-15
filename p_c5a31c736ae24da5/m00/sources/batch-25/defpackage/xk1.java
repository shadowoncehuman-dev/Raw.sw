package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.webview.DomWebViewSource;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xk1 implements dz4 {
    public static final zy4 a;

    static {
        xk1 xk1Var = new xk1();
        er1 er1Var = er1.x;
        a = new zy4(DomWebViewSource.class, new s58[]{new s58(by4.class, 24, er1Var)}, new cz4[]{new cz4("uri", mz4.x, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 0, xk1Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        if (i == 0) {
            obj.getClass();
            return ((DomWebViewSource) obj).getUri();
        }
        jf4.k(String.valueOf(i));
        return null;
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        if (i != 0) {
            jf4.k(String.valueOf(i));
        } else {
            ((DomWebViewSource) obj).uri = (String) obj2;
        }
    }
}
