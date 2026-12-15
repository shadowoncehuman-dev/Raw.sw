package expo.modules.sqlite;

import com.facebook.jni.HybridData;
import expo.modules.notifications.service.NotificationsService;
import java.io.Closeable;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0086 ¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086 ¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0086 ¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0086 ¢\u0006\u0004\b\u0019\u0010\u0018J \u0010\u001b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lexpo/modules/sqlite/NativeSessionBinding;", "Ljava/io/Closeable;", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "Lexpo/modules/sqlite/NativeDatabaseBinding;", "db", "", "dbName", "", "sqlite3session_create", "(Lexpo/modules/sqlite/NativeDatabaseBinding;Ljava/lang/String;)I", "tableName", "sqlite3session_attach", "(Ljava/lang/String;)I", "", "enabled", "sqlite3session_enable", "(Z)I", "", "sqlite3session_delete", "()V", "Ljava/nio/ByteBuffer;", "sqlite3session_changeset", "()Ljava/nio/ByteBuffer;", "sqlite3session_changeset_inverted", "changeset", "sqlite3changeset_apply", "(Lexpo/modules/sqlite/NativeDatabaseBinding;Ljava/nio/ByteBuffer;)I",
    "sqlite3changeset_invert", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-sqlite_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class NativeSessionBinding implements Closeable {
    private final HybridData mHybridData = initHybrid();

    private final native HybridData initHybrid();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.mHybridData.resetNative();
    }

    public final native int sqlite3changeset_apply(NativeDatabaseBinding db, ByteBuffer changeset);

    public final native ByteBuffer sqlite3changeset_invert(ByteBuffer changeset);

    public final native int sqlite3session_attach(String tableName);

    public final native ByteBuffer sqlite3session_changeset();

    public final native ByteBuffer sqlite3session_changeset_inverted();

    public final native int sqlite3session_create(NativeDatabaseBinding db, String dbName);

    public final native void sqlite3session_delete();

    public final native int sqlite3session_enable(boolean enabled);
}
