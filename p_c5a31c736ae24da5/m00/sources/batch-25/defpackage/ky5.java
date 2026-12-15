package defpackage;

import java.lang.reflect.Field;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class ky5 extends yk2 implements Function1 {
    public static final ky5 x = new ky5(1, sy5.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);

    public final Object invoke(Object obj) {
        Field field = (Field) obj;
        field.getClass();
        return new sy5(field);
    }
}
