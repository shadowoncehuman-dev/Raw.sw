package io.github.expo.modules.v2.loader;

import defpackage.a56;
import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007¨\u0006\b"}, d2 = {"Lio/github/expo/modules/v2/loader/ExpoClassLoader;", "", "<init>", "()V", "loadAndInitializeClass", "", "clazz", "Ljava/lang/Class;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ExpoClassLoader {
    public static final ExpoClassLoader INSTANCE = new ExpoClassLoader();

    private ExpoClassLoader() {
    }

    public final boolean loadAndInitializeClass(Class<?> clazz) {
        Object z46Var;
        clazz.getClass();
        try {
            z46Var = Class.forName(clazz.getName(), true, clazz.getClassLoader());
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        return a56.a(z46Var) == null;
    }
}
