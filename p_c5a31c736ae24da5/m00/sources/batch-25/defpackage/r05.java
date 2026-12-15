package defpackage;

import java.lang.reflect.Type;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class r05 extends yk2 implements Function1 {
    public static final r05 x = new r05(1, hj7.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);

    public final Object invoke(Object obj) {
        Type type = (Type) obj;
        type.getClass();
        return hj7.b(type);
    }
}
