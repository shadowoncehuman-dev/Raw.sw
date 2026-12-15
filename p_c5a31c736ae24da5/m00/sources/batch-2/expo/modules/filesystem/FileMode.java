package expo.modules.filesystem;

import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0013"}, d2 = {"Lexpo/modules/filesystem/FileMode;", "Lexpo/modules/kotlin/types/Enumerable;", "", "descriptor", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescriptor", "()Ljava/lang/String;", "READ", "WRITE", "APPEND", "TRUNCATE", "READ_WRITE", "rafMode", "getRafMode", "ensureCanRead", "", "ensureCanWrite", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum FileMode implements Enumerable {
    READ("r"),
    WRITE("w"),
    APPEND("wa"),
    TRUNCATE("wt"),
    READ_WRITE("rw");

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    private final String descriptor;

    FileMode(String str) {
        this.descriptor = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final void ensureCanRead() throws tv1 {
        int i = p42.a[ordinal()];
        if (i == 1 || i == 2) {
            return;
        }
        if (i == 3 || i == 4 || i == 5) {
            throw new tv1("Cannot read. File opened in write-only mode.", null);
        }
        c82.b();
    }

    public final void ensureCanWrite() throws tv1 {
        int i = p42.a[ordinal()];
        if (i == 1) {
            throw new tv1("Cannot write. File opened in read-only mode.", null);
        }
        if (i == 2 || i == 3 || i == 4 || i == 5) {
            return;
        }
        c82.b();
    }

    public final String getDescriptor() {
        return this.descriptor;
    }

    public final String getRafMode() {
        return this == READ ? "r" : "rw";
    }
}
