package defpackage;

import expo.modules.kotlin.records.Field;
import expo.modules.webbrowser.OpenBrowserOptions;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ox4 implements dz4 {
    public static final zy4 a;

    static {
        ox4 ox4Var = new ox4();
        er1 er1Var = er1.x;
        s58[] s58VarArr = {new s58(by4.class, 24, er1Var)};
        s58[] s58VarArr2 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var = kz4.b;
        mz4 mz4Var = mz4.x;
        cz4 cz4Var = new cz4("toolbarColor", mz4Var, s58VarArr2, fz4Var, 0, ox4Var);
        cz4 cz4Var2 = new cz4("secondaryToolbarColor", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var, 1, ox4Var);
        cz4 cz4Var3 = new cz4("browserPackage", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, kz4.j, 2, ox4Var);
        s58[] s58VarArr3 = {new s58(Field.class, 24, er1Var)};
        fz4 fz4Var2 = kz4.k;
        a = new zy4(OpenBrowserOptions.class, s58VarArr, new cz4[]{cz4Var, cz4Var2, cz4Var3, new cz4("showTitle", mz4Var, s58VarArr3, fz4Var2, 3, ox4Var), new cz4("enableDefaultShareMenuItem", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 4, ox4Var), new cz4("enableBarCollapsing", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 5, ox4Var), new cz4("showInRecents", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 6, ox4Var), new cz4("shouldCreateTask", mz4Var, new s58[]{new s58(Field.class, 24, x14.U(new Pair[]{new Pair("key", "createTask")}))}, fz4Var2, 7, ox4Var), new cz4("useProxyActivity", mz4Var, new s58[]{new s58(Field.class, 24, er1Var)}, fz4Var2, 8, ox4Var)}, new ta4[]{new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2), new ta4(2)});
    }

    public final Object __pika$PropertyGet(Object obj, int i) {
        switch (i) {
            case 0:
                obj.getClass();
                return ((OpenBrowserOptions) obj).getToolbarColor();
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                obj.getClass();
                return ((OpenBrowserOptions) obj).getSecondaryToolbarColor();
            case 2:
                obj.getClass();
                return ((OpenBrowserOptions) obj).getBrowserPackage();
            case 3:
                obj.getClass();
                return Boolean.valueOf(((OpenBrowserOptions) obj).getShowTitle());
            case 4:
                obj.getClass();
                return Boolean.valueOf(((OpenBrowserOptions) obj).getEnableDefaultShareMenuItem());
            case 5:
                obj.getClass();
                return Boolean.valueOf(((OpenBrowserOptions) obj).getEnableBarCollapsing());
            case 6:
                obj.getClass();
                return Boolean.valueOf(((OpenBrowserOptions) obj).getShowInRecents());
            case 7:
                obj.getClass();
                return Boolean.valueOf(((OpenBrowserOptions) obj).getShouldCreateTask());
            case 8:
                obj.getClass();
                return Boolean.valueOf(((OpenBrowserOptions) obj).getUseProxyActivity());
            default:
                jf4.k(String.valueOf(i));
                return null;
        }
    }

    public final void __pika$PropertySet(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                ((OpenBrowserOptions) obj).toolbarColor = (Integer) obj2;
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ((OpenBrowserOptions) obj).secondaryToolbarColor = (Integer) obj2;
                break;
            case 2:
                ((OpenBrowserOptions) obj).browserPackage = (String) obj2;
                break;
            case 3:
                obj2.getClass();
                ((OpenBrowserOptions) obj).showTitle = ((Boolean) obj2).booleanValue();
                break;
            case 4:
                obj2.getClass();
                ((OpenBrowserOptions) obj).enableDefaultShareMenuItem = ((Boolean) obj2).booleanValue();
                break;
            case 5:
                obj2.getClass();
                ((OpenBrowserOptions) obj).enableBarCollapsing = ((Boolean) obj2).booleanValue();
                break;
            case 6:
                obj2.getClass();
                ((OpenBrowserOptions) obj).showInRecents = ((Boolean) obj2).booleanValue();
                break;
            case 7:
                obj2.getClass();
                ((OpenBrowserOptions) obj).shouldCreateTask = ((Boolean) obj2).booleanValue();
                break;
            case 8:
                obj2.getClass();
                ((OpenBrowserOptions) obj).useProxyActivity = ((Boolean) obj2).booleanValue();
                break;
            default:
                jf4.k(String.valueOf(i));
                break;
        }
    }
}
