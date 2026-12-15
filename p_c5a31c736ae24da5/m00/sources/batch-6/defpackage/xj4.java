package defpackage;

import expo.modules.sqlite.NativeDatabaseBinding;
import expo.modules.sqlite.NativeStatementBinding;
import expo.modules.sqlite.SQLiteErrorException;
import expo.modules.sqlite.SQLiteModule;
import expo.modules.sqlite.b;
import io.github.expo.modules.v2.SharedObject;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.args.TrampolineArguments;
import io.github.expo.modules.v2.async.PromiseHandle;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import io.github.expo.modules.v2.types.AnyType;
import io.github.expo.modules.v2.types.CommonDescriptors;
import io.github.expo.modules.v2.types.TypeDescriptor;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xj4 extends SharedObject {
    public static final TypeDescriptor.Simple c = new TypeDescriptor.Simple(Unit.class, false);
    public static final TypeDescriptor.ByteArray d = new TypeDescriptor.ByteArray(false);
    public static final TypeDescriptor.Simple e = new TypeDescriptor.Simple(b.class, false);
    public final SQLiteModule a;
    public final i41 b;

    static {
        register$ExpoModulesV2();
    }

    public xj4(String str, b bVar, byte[] bArr) {
        str.getClass();
        bVar.getClass();
        SQLiteModule sQLiteModule = (SQLiteModule) getContext().module(SQLiteModule.class);
        if (sQLiteModule == null) {
            a66.m("Cannot open the database because the ExpoSQLite module is not installed in this app. Rebuild the app after installing expo-sqlite.");
            throw null;
        }
        this.a = sQLiteModule;
        i41 i41VarOpenConnection$expo_sqlite_release = sQLiteModule.openConnection$expo_sqlite_release(str, bVar, bArr);
        synchronized (i41VarOpenConnection$expo_sqlite_release) {
            i41VarOpenConnection$expo_sqlite_release.i++;
        }
        this.b = i41VarOpenConnection$expo_sqlite_release;
    }

    public static final xj4 __construct$ExpoModulesV2(byte[] bArr, int i) {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            return new xj4(trampolineArgumentsArguments.nextString(), (b) trampolineArgumentsArguments.next(e), bArr);
        } finally {
            trampolineArgumentsArguments.finish();
        }
    }

    public static final void access$exec(xj4 xj4Var, String str) {
        i41 i41Var = xj4Var.b;
        i41Var.a();
        i41Var.c.sqlite3_exec(str);
    }

    public static final boolean access$isInTransaction(xj4 xj4Var) {
        i41 i41Var = xj4Var.b;
        i41Var.a();
        return i41Var.c.sqlite3_get_autocommit() == 0;
    }

    public static final byte[] access$serialize(xj4 xj4Var, String str) {
        i41 i41Var = xj4Var.b;
        i41Var.a();
        return i41Var.c.sqlite3_serialize(str);
    }

    public static final String define$ExpoModulesV2(ModuleBuilder moduleBuilder) {
        moduleBuilder.getClass();
        moduleBuilder.function("initAsync", new AnyType[0], new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "initAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "initSync", new AnyType[0], new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "initSync", false, 16, null);
        TypeDescriptor.Bool bool = TypeDescriptor.Bool.INSTANCE;
        moduleBuilder.function("isInTransactionAsync", new AnyType[0], new AnyType(bool, false), "isInTransactionAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "isInTransactionSync", new AnyType[0], new AnyType(bool, false), "isInTransactionSync", false, 16, null);
        moduleBuilder.function("closeAsync", new AnyType[0], new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "closeAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "interruptSync", new AnyType[0], new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "interruptSync", false, 16, null);
        ModuleBuilder.function$default(moduleBuilder, "closeSync", new AnyType[0], new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "closeSync", false, 16, null);
        TypeDescriptor.Simple simple = CommonDescriptors.STRING;
        moduleBuilder.function("execAsync", new AnyType[]{new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "execAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "execSync", new AnyType[]{new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "execSync__trampoline$ExpoModulesV2", false, 16, null);
        moduleBuilder.function("serializeAsync", new AnyType[]{new AnyType(simple, true)}, new AnyType(new TypeDescriptor.ByteArray(false), false), "serializeAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "serializeSync", new AnyType[]{new AnyType(simple, true)}, new AnyType(new TypeDescriptor.ByteArray(false), false), "serializeSync__trampoline$ExpoModulesV2", false, 16, null);
        moduleBuilder.function("prepareAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(uk4.class, false), false), new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "prepareAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "prepareSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(uk4.class, false), false), new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "prepareSync__trampoline$ExpoModulesV2", false, 16, null);
        moduleBuilder.function("createSessionAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(pk4.class, false), false), new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "createSessionAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "createSessionSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(pk4.class, false), false), new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "createSessionSync__trampoline$ExpoModulesV2", false, 16, null);
        AnyType anyType = new AnyType(simple, true);
        TypeDescriptor.Simple simple2 = CommonDescriptors.STRING_NULL;
        moduleBuilder.function("loadExtensionAsync", new AnyType[]{anyType, new AnyType(simple2, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "loadExtensionAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "loadExtensionSync", new AnyType[]{new AnyType(simple, true), new AnyType(simple2, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "loadExtensionSync__trampoline$ExpoModulesV2", false, 16, null);
        return "NativeDatabase";
    }

    private static final int register$ExpoModulesV2() {
        SharedObjectRegistry.reserve(xj4.class);
        ModuleBuilder moduleBuilder = new ModuleBuilder();
        define$ExpoModulesV2(moduleBuilder);
        return SharedObjectRegistry.register("NativeDatabase", xj4.class, moduleBuilder);
    }

    public final void a(String str, String str2) throws SQLiteErrorException {
        i41 i41Var = this.b;
        i41Var.a();
        i41Var.c.sqlite3_enable_load_extension(1);
        NativeDatabaseBinding nativeDatabaseBinding = i41Var.c;
        if (str2 == null) {
            str2 = "";
        }
        if (nativeDatabaseBinding.sqlite3_load_extension(str, str2) != 0) {
            throw new SQLiteErrorException(i41Var.c.convertSqlLiteErrorToString());
        }
    }

    public final void b(uk4 uk4Var, String str) {
        synchronized (this.b.f) {
            synchronized (uk4Var) {
                uk4Var.maybeThrowForFinalized();
                this.b.a();
                this.b.c.sqlite3_prepare_v2(str, (NativeStatementBinding) uk4Var.getRef());
                uk4Var.setPrepared(true);
                this.b.g.add(uk4Var);
            }
        }
    }

    public final Object closeAsync(rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new qj4(0, null, this), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void closeAsync__trampoline$ExpoModulesV2(PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(c, false, new rj4(0, null, this));
    }

    public final void closeSync() {
        this.a.closeDatabaseIfNeeded$expo_sqlite_release(this.b);
    }

    public final Object createSessionAsync(pk4 pk4Var, String str, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new sj4(null, pk4Var, this, str, 0), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void createSessionAsync__trampoline$ExpoModulesV2(pk4 pk4Var, int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(c, false, new tj4(this, pk4Var, yx5Var, null));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void createSessionSync(pk4 pk4Var, String str) {
        pk4Var.getClass();
        str.getClass();
        pk4Var.create(this.b, str);
    }

    public final void createSessionSync__trampoline$ExpoModulesV2(pk4 pk4Var, int i) {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            String strNextString = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            pk4Var.getClass();
            createSessionSync(pk4Var, strNextString);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final Object execAsync(String str, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new uj4(null, this, str, 0), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void execAsync__trampoline$ExpoModulesV2(int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(c, false, new vj4(this, yx5Var, null, 0));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void execSync(String str) {
        str.getClass();
        i41 i41Var = this.b;
        i41Var.a();
        i41Var.c.sqlite3_exec(str);
    }

    public final void execSync__trampoline$ExpoModulesV2(int i) {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            String strNextString = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            execSync(strNextString);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final i41 getConnection() {
        return this.b;
    }

    public final Object initAsync(rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new qj4(1, null, this), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void initAsync__trampoline$ExpoModulesV2(PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(c, false, new rj4(1, null, this));
    }

    public final void initSync() {
        this.a.initDb$expo_sqlite_release(this.b);
    }

    public final void interruptSync() throws g41 {
        i41 i41Var = this.b;
        if (!i41Var.e.tryLock()) {
            throw new g41("Cannot interrupt while the database is closing. Interrupt pending operations before closing.", null);
        }
        try {
            i41Var.a();
            i41Var.c.sqlite3_interrupt();
        } finally {
            i41Var.e.unlock();
        }
    }

    public final Object isInTransactionAsync(rt0<? super Boolean> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new qj4(2, null, this), rt0Var);
    }

    public final void isInTransactionAsync__trampoline$ExpoModulesV2(PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(TypeDescriptor.Bool.INSTANCE, false, new rj4(2, null, this));
    }

    public final boolean isInTransactionSync() {
        i41 i41Var = this.b;
        i41Var.a();
        return i41Var.c.sqlite3_get_autocommit() == 0;
    }

    public final Object loadExtensionAsync(String str, String str2, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new c10(null, this, str, str2, 4), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void loadExtensionAsync__trampoline$ExpoModulesV2(int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        yx5 yx5Var2 = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextString();
            yx5Var2.x = trampolineArgumentsArguments.nextStringOrNull();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(c, false, new wj4(this, yx5Var, yx5Var2, null, 0));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void loadExtensionSync(String str, String str2) throws SQLiteErrorException {
        str.getClass();
        a(str, str2);
    }

    public final void loadExtensionSync__trampoline$ExpoModulesV2(int i) throws SQLiteErrorException {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            String strNextString = trampolineArgumentsArguments.nextString();
            String strNextStringOrNull = trampolineArgumentsArguments.nextStringOrNull();
            trampolineArgumentsArguments.finish();
            loadExtensionSync(strNextString, strNextStringOrNull);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final Object prepareAsync(uk4 uk4Var, String str, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new c10(null, this, uk4Var, str, 5), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void prepareAsync__trampoline$ExpoModulesV2(uk4 uk4Var, int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(c, false, new wj4(this, uk4Var, yx5Var, null));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void prepareSync(uk4 uk4Var, String str) {
        uk4Var.getClass();
        str.getClass();
        b(uk4Var, str);
    }

    public final void prepareSync__trampoline$ExpoModulesV2(uk4 uk4Var, int i) {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            String strNextString = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            uk4Var.getClass();
            prepareSync(uk4Var, strNextString);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final Object serializeAsync(String str, rt0<? super byte[]> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new uj4(null, this, str, 1), rt0Var);
    }

    public final void serializeAsync__trampoline$ExpoModulesV2(int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextString();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(d, false, new vj4(this, yx5Var, null, 1));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final byte[] serializeSync(String str) {
        str.getClass();
        i41 i41Var = this.b;
        i41Var.a();
        return i41Var.c.sqlite3_serialize(str);
    }

    public final byte[] serializeSync__trampoline$ExpoModulesV2(int i) {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            return serializeSync(trampolineArgumentsArguments.nextString());
        } finally {
            trampolineArgumentsArguments.finish();
        }
    }

    public void sharedObjectDidRelease() {
        super.sharedObjectDidRelease();
        i41 i41Var = this.b;
        synchronized (i41Var) {
            i41Var.i--;
            if (i41Var.d && i41Var.i == 0 && !i41Var.j) {
                i41Var.j = true;
                i41Var.c.close();
            }
        }
    }
}
