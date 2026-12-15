package expo.modules.sqlite;

import android.net.Uri;
import android.util.Log;
import defpackage.f86;
import defpackage.g86;
import defpackage.gc;
import defpackage.gl0;
import defpackage.h86;
import defpackage.hl0;
import defpackage.i41;
import defpackage.i86;
import expo.modules.notifications.service.NotificationsService;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.args.TrampolineArguments;
import io.github.expo.modules.v2.async.PromiseHandle;
import io.github.expo.modules.v2.events.Event;
import io.github.expo.modules.v2.events.EventSupport;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.react.ReactContextExtensionsKt;
import io.github.expo.modules.v2.types.AnyType;
import io.github.expo.modules.v2.types.CommonDescriptors;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087@¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0087@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087@¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u000bJ)\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ0\u0010&\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020\u0006H\u0083@¢\u0006\u0004\b&\u0010'J/\u0010(\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020\u0006H\u0003¢\u0006\u0004\b(\u0010)R \u0010/\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b,\u0010-\u0012\u0004\b.\u0010\u0003R\u001a\u00103\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b2\u0010\u0003\u001a\u0004\b0\u00101R2\u00108\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000604048FX\u0087\u0004¢\u0006\f\u0012\u0004\b7\u0010\u0003\u001a\u0004\b5\u00106¨\u00069"},
    d2 = {"Lexpo/modules/sqlite/SQLiteModule;", "Lio/github/expo/modules/v2/Module;", "<init>", "()V", "", "onDestroy", "", "databasePath", "deleteDatabaseAsync", "(Ljava/lang/String;Lrt0;)Ljava/lang/Object;", "deleteDatabaseSync", "(Ljava/lang/String;)V", "assetDatabasePath", "", "forceOverwrite", "importAssetDatabaseAsync", "(Ljava/lang/String;Ljava/lang/String;ZLrt0;)Ljava/lang/Object;", "ensureDatabasePathExistsAsync", "ensureDatabasePathExistsSync", "Lexpo/modules/sqlite/b;", "options", "", "serializedData", "Li41;", "openConnection$expo_sqlite_release", "(Ljava/lang/String;Lexpo/modules/sqlite/b;[B)Li41;", "openConnection", "connection", "initDb$expo_sqlite_release", "(Li41;)V", "initDb", "closeDatabaseIfNeeded$expo_sqlite_release", "closeDatabaseIfNeeded", "Lxj4;", "destDatabase", "destDatabaseName", "sourceDatabase", "sourceDatabaseName", "backupDatabaseAsync", "(Lxj4;Ljava/lang/String;Lxj4;Ljava/lang/String;Lrt0;)Ljava/lang/Object;", "backupDatabaseSync", "(Lxj4;Ljava/lang/String;Lxj4;Ljava/lang/String;)V", "Lio/github/expo/modules/v2/events/Event;", "Lexpo/modules/sqlite/a;", "d", "Lio/github/expo/modules/v2/events/Event;", "getOnDatabaseChange$annotations", "onDatabaseChange", "getDefaultDatabaseDirectory", "()Ljava/lang/String;", "getDefaultDatabaseDirectory$annotations", "defaultDatabaseDirectory", "", "getBundledExtensions", "()Ljava/util/Map;", "getBundledExtensions$annotations", "bundledExtensions", "expo-sqlite_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class SQLiteModule extends Module {
    public static final TypeDescriptor.Parametrized e;
    public static final TypeDescriptor.Simple f;
    public static final TypeDescriptor.Simple g;
    public final ArrayList a = new ArrayList();
    public volatile boolean b;
    public final ExecutorService c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Event onDatabaseChange;

    static {
        TypeDescriptor.Simple simple = CommonDescriptors.STRING;
        e = new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, simple})});
        f = new TypeDescriptor.Simple(Unit.class, false);
        g = new TypeDescriptor.Simple(a.class, false);
    }

    public SQLiteModule() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new gc(2));
        executorServiceNewSingleThreadExecutor.getClass();
        this.c = executorServiceNewSingleThreadExecutor;
        this.onDatabaseChange = EventSupport.bind(event(new c86(this, 0), new c86(this, 1)), "onDatabaseChange", g, true);
    }

    public static void a(i41 i41Var) {
        i41Var.e.lock();
        try {
            synchronized (i41Var.f) {
                try {
                    i41Var.a();
                    if (i41Var.b.c) {
                        Iterator it = gl0.b1(i41Var.g).iterator();
                        Exception exc = null;
                        while (it.hasNext()) {
                            try {
                                ((uk4) it.next()).finalizeOn(i41Var);
                            } catch (SQLiteErrorException e2) {
                                Log.w("expo-sqlite", "Finalizing a statement during close failed", e2);
                            } catch (Exception e3) {
                                if (exc == null) {
                                    exc = e3;
                                }
                            }
                        }
                        if (exc != null) {
                            throw exc;
                        }
                    }
                    if (i41Var.c.sqlite3_close() != 0) {
                        throw new SQLiteErrorException(i41Var.c.convertSqlLiteErrorToString());
                    }
                    synchronized (i41Var) {
                        i41Var.d = true;
                        if (i41Var.d && i41Var.i == 0 && !i41Var.j) {
                            i41Var.j = true;
                            i41Var.c.close();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i41Var.e.unlock();
        } catch (Throwable th2) {
            i41Var.e.unlock();
            throw th2;
        }
    }

    public static final void access$backupDatabase(SQLiteModule sQLiteModule, i41 i41Var, String str, i41 i41Var2, String str2) {
        sQLiteModule.getClass();
        i41Var.a();
        i41Var2.a();
        int i = NativeDatabaseBinding.y;
        NativeDatabaseBinding.sqlite3_backup(i41Var.c, str, i41Var2.c, str2);
    }

    public static final /* synthetic */ String access$ensureDatabasePathExists(SQLiteModule sQLiteModule, String str) {
        sQLiteModule.getClass();
        return c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object backupDatabaseAsync(xj4 xj4Var, String str, xj4 xj4Var2, String str2, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new e86(this, xj4Var, str, xj4Var2, str2, null), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    private final void backupDatabaseSync(xj4 destDatabase, String destDatabaseName, xj4 sourceDatabase, String sourceDatabaseName) {
        i41 connection = destDatabase.getConnection();
        i41 connection2 = sourceDatabase.getConnection();
        connection.a();
        connection2.a();
        int i = NativeDatabaseBinding.y;
        NativeDatabaseBinding.sqlite3_backup(connection.c, destDatabaseName, connection2.c, sourceDatabaseName);
    }

    public static String c(String str) throws px4 {
        if (t73.d(str, ":memory:")) {
            return str;
        }
        try {
            String path = Uri.parse(str).getPath();
            if (path == null) {
                throw new IOException("Couldn't parse Uri - " + str);
            }
            File file = new File(path);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                hm5.N(parentFile);
                String canonicalPath = file.getCanonicalPath();
                canonicalPath.getClass();
                return canonicalPath;
            }
            throw new IOException("Parent directory is null for path '" + file + "'.");
        } catch (IOException e2) {
            throw new px4(str, e2.getMessage());
        }
    }

    public final void b(String str) throws nd1, md1, o41 {
        if (d(new tw0(str, 6)) != null) {
            str.getClass();
            throw new md1(dr0.j("Unable to delete database '", str, "' that is currently open. Close it prior to deletion."), null);
        }
        if (t73.d(str, ":memory:")) {
            return;
        }
        File file = new File(c(str));
        str.getClass();
        if (!file.exists()) {
            throw new o41(dr0.j("Database '", str, "' not found"), null);
        }
        if (!file.delete()) {
            throw new nd1(dr0.j("Unable to delete the database file for '", str, "' database"), null);
        }
        Iterator it = hl0.T("-journal", "-wal", "-shm").iterator();
        while (it.hasNext()) {
            File file2 = new File(dr0.t(file.getPath(), (String) it.next()));
            if (file2.exists()) {
                file2.delete();
            }
        }
    }

    public final void backupDatabaseAsync__trampoline$ExpoModulesV2(xj4 xj4Var, xj4 xj4Var2, int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        yx5 yx5Var2 = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextString();
            yx5Var2.x = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(f, false, new m13(this, xj4Var, yx5Var, xj4Var2, yx5Var2, null, 1));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void backupDatabaseSync__trampoline$ExpoModulesV2(xj4 xj4Var, xj4 xj4Var2, int i) {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            String strNextString = trampolineArgumentsArguments.nextString();
            String strNextString2 = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            xj4Var.getClass();
            xj4Var2.getClass();
            backupDatabaseSync(xj4Var, strNextString, xj4Var2, strNextString2);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final synchronized void closeDatabaseIfNeeded$expo_sqlite_release(i41 connection) {
        try {
            connection.getClass();
            connection.a();
            int iIndexOf = this.a.indexOf(connection);
            if (iIndexOf >= 0) {
                i41 i41Var = (i41) this.a.get(iIndexOf);
                if (i41Var.h.decrementAndGet() == 0) {
                    try {
                        a(i41Var);
                        this.a.remove(iIndexOf);
                    } catch (Exception e2) {
                        i41Var.h.incrementAndGet();
                        throw e2;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized i41 d(Function1 function1) {
        Object next;
        try {
            Iterator it = this.a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((Boolean) function1.invoke(next)).booleanValue());
        } catch (Throwable th) {
            throw th;
        }
        return (i41) next;
    }

    public final String define$ExpoModulesV2(ModuleBuilder moduleBuilder) {
        moduleBuilder.getClass();
        TypeDescriptor.Simple simple = CommonDescriptors.STRING;
        moduleBuilder.property("defaultDatabaseDirectory", new AnyType(simple, false), false, "defaultDatabaseDirectory", new AnyType(simple, false), true);
        moduleBuilder.property("bundledExtensions", new AnyType(new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, simple})}), true), false, "bundledExtensions__trampoline$ExpoModulesV2", new AnyType(new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, simple})}), true), true);
        moduleBuilder.event("onDatabaseChange", new AnyType(new TypeDescriptor.Simple(a.class, false), true));
        moduleBuilder.function("deleteDatabaseAsync", new AnyType[]{new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "deleteDatabaseAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "deleteDatabaseSync", new AnyType[]{new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "deleteDatabaseSync__trampoline$ExpoModulesV2", false, 16, null);
        moduleBuilder.function("importAssetDatabaseAsync", new AnyType[]{new AnyType(simple, true), new AnyType(simple, true), new AnyType(TypeDescriptor.Bool.INSTANCE, false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "importAssetDatabaseAsync__trampoline$ExpoModulesV2", true);
        moduleBuilder.function("ensureDatabasePathExistsAsync", new AnyType[]{new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "ensureDatabasePathExistsAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "ensureDatabasePathExistsSync", new AnyType[]{new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "ensureDatabasePathExistsSync__trampoline$ExpoModulesV2", false, 16, null);
        moduleBuilder.function("backupDatabaseAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(simple, true), new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "backupDatabaseAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "backupDatabaseSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(simple, true), new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "backupDatabaseSync__trampoline$ExpoModulesV2", false, 16, null);
        moduleBuilder.sharedClass("NativeDatabase", xj4.class, new AnyType[]{new AnyType(simple, true), new AnyType(new TypeDescriptor.Simple(b.class, false), true), new AnyType(new TypeDescriptor.ByteArray(true), false)}, "__construct$ExpoModulesV2");
        moduleBuilder.sharedClass("NativeStatement", uk4.class, new AnyType[0], "__construct$ExpoModulesV2");
        moduleBuilder.sharedClass("NativeSession", pk4.class, new AnyType[0], "__construct$ExpoModulesV2");
        return "ExpoSQLite";
    }

    public final Object deleteDatabaseAsync(String str, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new f86(null, this, str, 0), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void deleteDatabaseAsync__trampoline$ExpoModulesV2(int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(f, false, new g86(this, yx5Var, null, 0));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void deleteDatabaseSync(String databasePath) throws nd1, md1, o41 {
        databasePath.getClass();
        b(databasePath);
    }

    public final void deleteDatabaseSync__trampoline$ExpoModulesV2(int i) throws nd1, md1, o41 {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            String strNextString = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            deleteDatabaseSync(strNextString);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final Object ensureDatabasePathExistsAsync(String str, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new f86(null, this, str, 1), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void ensureDatabasePathExistsAsync__trampoline$ExpoModulesV2(int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(f, false, new g86(this, yx5Var, null, 1));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void ensureDatabasePathExistsSync(String databasePath) throws px4 {
        databasePath.getClass();
        c(databasePath);
    }

    public final void ensureDatabasePathExistsSync__trampoline$ExpoModulesV2(int i) throws px4 {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            String strNextString = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            ensureDatabasePathExistsSync(strNextString);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final Map<String, Map<String, String>> getBundledExtensions() {
        return new k14().b();
    }

    public final int getBundledExtensions__trampoline$ExpoModulesV2() {
        return Trampoline.writeResult(getBundledExtensions(), e);
    }

    public final String getDefaultDatabaseDirectory() {
        return bv0.i(ReactContextExtensionsKt.getAndroidContext(this).getFilesDir().getCanonicalPath(), File.separator, "SQLite");
    }

    public final Object importAssetDatabaseAsync(String str, String str2, boolean z, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new h86(null, this, str, z, str2), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void importAssetDatabaseAsync__trampoline$ExpoModulesV2(boolean z, int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        yx5 yx5Var2 = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextString();
            yx5Var2.x = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(f, false, new i86(this, yx5Var, yx5Var2, z, null));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void initDb$expo_sqlite_release(i41 connection) {
        connection.getClass();
        connection.a();
        if (connection.b.a) {
            connection.c.e(new d86(this, connection));
        }
    }

    public void onDestroy() {
        List listB1;
        synchronized (this) {
            listB1 = gl0.b1(this.a);
            this.a.clear();
        }
        Iterator it = listB1.iterator();
        while (it.hasNext()) {
            a((i41) it.next());
        }
        this.c.shutdown();
    }

    public final i41 openConnection$expo_sqlite_release(String databasePath, b options, byte[] serializedData) throws SQLiteErrorException, px4 {
        i41 i41Var;
        databasePath.getClass();
        options.getClass();
        if (serializedData != null) {
            i41Var = new i41(":memory:", options);
            NativeDatabaseBinding nativeDatabaseBinding = i41Var.c;
            if (nativeDatabaseBinding.sqlite3_open(":memory:") != 0) {
                throw new px4(":memory:", null);
            }
            if (nativeDatabaseBinding.sqlite3_deserialize("main", serializedData) != 0) {
                throw new SQLiteErrorException(nativeDatabaseBinding.convertSqlLiteErrorToString());
            }
        } else {
            i41 i41VarD = d(new sw0(databasePath, 7, options));
            if (i41VarD != null) {
                i41VarD.h.incrementAndGet();
                return i41VarD;
            }
            String strC = c(databasePath);
            i41 i41Var2 = new i41(databasePath, options);
            if (i41Var2.c.sqlite3_open(strC) != 0) {
                throw new px4(databasePath, null);
            }
            i41Var = i41Var2;
        }
        synchronized (this) {
            this.a.add(i41Var);
        }
        return i41Var;
    }

    public static /* synthetic */ void getBundledExtensions$annotations() {
    }

    public static /* synthetic */ void getDefaultDatabaseDirectory$annotations() {
    }

    private static /* synthetic */ void getOnDatabaseChange$annotations() {
    }
}
