package expo.modules.sqlite;

import com.facebook.jni.HybridData;
import expo.modules.notifications.service.NotificationsService;
import java.io.Closeable;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u0010\u0010\u000bJ\u0010\u0010\u0011\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u0011\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u0012\u0010\u000bJ\"\u0010\u0015\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0086 ¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\f\u0012\u0004\u0012\u00020\u00050\u0019j\u0002`\u001aH\u0086 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\f\u0012\u0004\u0012\u00020\u00130\u0019j\u0002`\u001dH\u0086 ¢\u0006\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lexpo/modules/sqlite/NativeStatementBinding;", "Ljava/io/Closeable;", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "", "name", "", "sqlite3_bind_parameter_index", "(Ljava/lang/String;)I", "sqlite3_clear_bindings", "()I", "sqlite3_column_count", "index", "sqlite3_column_name", "(I)Ljava/lang/String;", "sqlite3_finalize", "sqlite3_reset", "sqlite3_step", "", "param", "bindStatementParam", "(ILjava/lang/Object;)I", "getLastErrorMessage",
    "()Ljava/lang/String;", "Ljava/util/ArrayList;", "Lexpo/modules/sqlite/SQLiteColumnNames;", "getColumnNames", "()Ljava/util/ArrayList;", "Lexpo/modules/sqlite/SQLiteColumnValues;", "getColumnValues", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-sqlite_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class NativeStatementBinding implements Closeable {
    private final HybridData mHybridData = initHybrid();

    private final native HybridData initHybrid();

    public final native int bindStatementParam(int index, Object param);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.mHybridData.resetNative();
    }

    public final native ArrayList<String> getColumnNames();

    public final native ArrayList<Object> getColumnValues();

    public final native String getLastErrorMessage();

    public final native int sqlite3_bind_parameter_index(String name);

    public final native int sqlite3_clear_bindings();

    public final native int sqlite3_column_count();

    public final native String sqlite3_column_name(int index);

    public final native int sqlite3_finalize();

    public final native int sqlite3_reset();

    public final native int sqlite3_step();
}
