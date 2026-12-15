package defpackage;

import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.security.PrivilegedAction;
import java.security.Security;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jd5 implements PrivilegedAction {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ jd5(int i, Serializable serializable) {
        this.a = i;
        this.b = serializable;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        int i = this.a;
        Serializable serializable = this.b;
        switch (i) {
            case 0:
                return Security.getProperty((String) serializable);
            case 1:
                return System.getProperty((String) serializable);
            default:
                Field[] declaredFields = ((Class) serializable).getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
        }
    }
}
