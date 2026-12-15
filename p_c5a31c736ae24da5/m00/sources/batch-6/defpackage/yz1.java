package defpackage;

import expo.modules.ExpoModulesV2ModuleList;
import expo.modules.application.ApplicationModule;
import expo.modules.crypto.CryptoModule;
import expo.modules.haptics.HapticsModule;
import expo.modules.sqlite.SQLiteModule;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.react.ReactRuntime;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yz1 {
    public static final yz1 a = new yz1();
    public static ReactRuntime b;

    public static List a() throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Field field;
        Object objNewInstance;
        try {
            Object objNewInstance2 = ExpoModulesV2ModuleList.class.getConstructor(null).newInstance(null);
            objNewInstance2.getClass();
            List<Class> listT = hl0.T(new Class[]{ApplicationModule.class, CryptoModule.class, HapticsModule.class, SQLiteModule.class});
            ArrayList arrayList = new ArrayList(il0.j0(listT, 10));
            for (Class cls : listT) {
                Field[] declaredFields = cls.getDeclaredFields();
                declaredFields.getClass();
                int length = declaredFields.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        field = null;
                        break;
                    }
                    field = declaredFields[i];
                    if (t73.d(field.getName(), "INSTANCE") && Modifier.isStatic(field.getModifiers())) {
                        break;
                    }
                    i++;
                }
                if (field != null) {
                    field.setAccessible(true);
                    objNewInstance = field.get(null);
                    objNewInstance.getClass();
                } else {
                    Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    objNewInstance = declaredConstructor.newInstance(null);
                    objNewInstance.getClass();
                }
                arrayList.add((Module) objNewInstance);
            }
            return arrayList;
        } catch (ClassNotFoundException unused) {
            return dr1.x;
        }
    }
}
