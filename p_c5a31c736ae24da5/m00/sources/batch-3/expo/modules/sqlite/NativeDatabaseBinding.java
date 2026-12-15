package expo.modules.sqlite;

import com.facebook.jni.HybridData;
import defpackage.i41;
import expo.modules.notifications.service.NotificationsService;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0086 ¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\fH\u0086 ¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nH\u0086 ¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\u000fH\u0086 ¢\u0006\u0004\b!\u0010\"J \u0010%\u001a\u00020\n2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0086 ¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\fH\u0086 ¢\u0006\u0004\b(\u0010\u001fJ \u0010+\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0086 ¢\u0006\u0004\b+\u0010,J\u0018\u0010.\u001a\u00020-2\u0006\u0010\r\u001a\u00020\fH\u0086 ¢\u0006\u0004\b.\u0010/J \u00101\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u00100\u001a\u00020-H\u0086 ¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\fH\u0086 ¢\u0006\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"},
    d2 = {"Lexpo/modules/sqlite/NativeDatabaseBinding;", "Ljava/io/Closeable;", "", "enabled", "", "sqlite3_update_hook", "(Z)V", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "", "action", "", "databaseName", "tableName", "", "rowId", "onUpdate", "(ILjava/lang/String;Ljava/lang/String;J)V", "sqlite3_changes", "()I", "sqlite3_close", "sqlite3_interrupt", "()V", "sqlite3_db_filename", "(Ljava/lang/String;)Ljava/lang/String;", "onoff", "sqlite3_enable_load_extension", "(I)I", "source", "sqlite3_exec", "(Ljava/lang/String;)I", "sqlite3_get_autocommit", "sqlite3_last_insert_rowid", "()J", "libPath", "entryPoint", "sqlite3_load_extension", "(Ljava/lang/String;Ljava/lang/String;)I", "dbPath", "sqlite3_open", "Lexpo/modules/sqlite/NativeStatementBinding;", "statement", "sqlite3_prepare_v2", "(Ljava/lang/String;Lexpo/modules/sqlite/NativeStatementBinding;)I", "", "sqlite3_serialize", "(Ljava/lang/String;)[B", "serializedData", "sqlite3_deserialize", "(Ljava/lang/String;[B)I", "convertSqlLiteErrorToString", "()Ljava/lang/String;", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-sqlite_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class NativeDatabaseBinding implements Closeable {
    public static final /* synthetic */ int y = 0;
    private final HybridData mHybridData = initHybrid();
    public d86 x;

    static {
        System.loadLibrary("expo-sqlite");
    }

    private final native HybridData initHybrid();

    private final void onUpdate(int action, String databaseName, String tableName, long rowId) {
        v76 v76Var;
        d86 d86Var = this.x;
        if (d86Var != null) {
            Integer numValueOf = Integer.valueOf(action);
            Long lValueOf = Long.valueOf(rowId);
            SQLiteModule sQLiteModule = d86Var.x;
            i41 i41Var = d86Var.y;
            int iIntValue = numValueOf.intValue();
            long jLongValue = lValueOf.longValue();
            TypeDescriptor.Parametrized parametrized = SQLiteModule.e;
            databaseName.getClass();
            tableName.getClass();
            if (sQLiteModule.b) {
                String strSqlite3_db_filename = i41Var.c.sqlite3_db_filename(databaseName);
                v76.y.getClass();
                if (iIntValue == 9) {
                    v76Var = v76.B;
                } else if (iIntValue != 18) {
                    v76Var = iIntValue != 23 ? v76.C : v76.A;
                } else {
                    v76Var = v76.z;
                }
                sQLiteModule.c.execute(new wp5(sQLiteModule, 7, new a(databaseName, strSqlite3_db_filename, tableName, jLongValue, v76Var)));
            }
        }
    }

    public static final native int sqlite3_backup(NativeDatabaseBinding nativeDatabaseBinding, String str, NativeDatabaseBinding nativeDatabaseBinding2, String str2);

    private final native void sqlite3_update_hook(boolean enabled);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.mHybridData.resetNative();
    }

    public final native String convertSqlLiteErrorToString();

    public final void e(d86 d86Var) {
        sqlite3_update_hook(true);
        this.x = d86Var;
    }

    public final native int sqlite3_changes();

    public final native int sqlite3_close();

    public final native String sqlite3_db_filename(String databaseName);

    public final native int sqlite3_deserialize(String databaseName, byte[] serializedData);

    public final native int sqlite3_enable_load_extension(int onoff);

    public final native int sqlite3_exec(String source);

    public final native int sqlite3_get_autocommit();

    public final native void sqlite3_interrupt();

    public final native long sqlite3_last_insert_rowid();

    public final native int sqlite3_load_extension(String libPath, String entryPoint);

    public final native int sqlite3_open(String dbPath);

    public final native int sqlite3_prepare_v2(String source, NativeStatementBinding statement);

    public final native byte[] sqlite3_serialize(String databaseName);
}
