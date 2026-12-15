package io.github.expo.modules.v2;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\tR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/github/expo/modules/v2/SharedRef;", "T", "", "Lio/github/expo/modules/v2/SharedObject;", "ref", "<init>", "(Ljava/lang/Object;)V", "context", "Lio/github/expo/modules/v2/ExpoContext;", "(Lio/github/expo/modules/v2/ExpoContext;Ljava/lang/Object;)V", "getRef", "()Ljava/lang/Object;", "Ljava/lang/Object;", "nativeRefType", "", "getNativeRefType", "()Ljava/lang/String;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public abstract class SharedRef<T> extends SharedObject {
    private final T ref;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedRef(ExpoContext expoContext, T t) {
        super(expoContext);
        expoContext.getClass();
        t.getClass();
        this.ref = t;
    }

    public String getNativeRefType() {
        return this.ref.getClass().getSimpleName();
    }

    public final T getRef() {
        return this.ref;
    }

    public SharedRef(T t) {
        t.getClass();
        this.ref = t;
    }
}
