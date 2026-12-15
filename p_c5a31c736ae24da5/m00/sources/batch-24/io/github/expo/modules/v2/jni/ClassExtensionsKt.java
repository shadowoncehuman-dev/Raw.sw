package io.github.expo.modules.v2.jni;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"%\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jniDescriptor", "", "T", "", "Ljava/lang/Class;", "getJniDescriptor", "(Ljava/lang/Class;)Ljava/lang/String;", "react_release"}, k = BinaryTag.INT, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ClassExtensionsKt {
    public static final <T> String getJniDescriptor(Class<T> cls) {
        cls.getClass();
        String strReplace = cls.getName().replace('.', '/');
        strReplace.getClass();
        return dr0.j("L", strReplace, ";");
    }
}
