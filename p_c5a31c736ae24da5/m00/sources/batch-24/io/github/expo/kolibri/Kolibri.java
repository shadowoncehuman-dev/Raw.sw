package io.github.expo.kolibri;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lio/github/expo/kolibri/Kolibri;", "", "<init>", "()V", "loaded", "", "loading", "isLoaded", "()Z", "load", "", "libraryName", "", "runtime"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class Kolibri {
    public static final Kolibri INSTANCE = new Kolibri();
    private static volatile boolean loaded;
    private static boolean loading;

    private Kolibri() {
    }

    public final boolean isLoaded() {
        return loaded;
    }

    public final void load(String libraryName) {
        libraryName.getClass();
        synchronized (this) {
            if (!loaded && !loading) {
                loading = true;
                try {
                    try {
                        System.loadLibrary(libraryName);
                        loading = false;
                        loaded = true;
                    } catch (UnsatisfiedLinkError e) {
                        throw new IllegalStateException("Kolibri's native library (" + libraryName + ") could not be loaded.", e);
                    }
                } catch (Throwable th) {
                    loading = false;
                    throw th;
                }
            }
        }
    }

    public final void load() {
        load("expo-kolibri");
    }
}
