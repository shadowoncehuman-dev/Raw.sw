package defpackage;

import expo.modules.sqlite.NativeDatabaseBinding;
import expo.modules.sqlite.NativeSessionBinding;
import expo.modules.sqlite.SQLiteErrorException;
import io.github.expo.modules.v2.SharedRef;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.args.TrampolineArguments;
import io.github.expo.modules.v2.async.PromiseHandle;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import io.github.expo.modules.v2.types.AnyType;
import io.github.expo.modules.v2.types.CommonDescriptors;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.nio.ByteBuffer;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pk4 extends SharedRef {
    public static final TypeDescriptor.Simple a = new TypeDescriptor.Simple(Unit.class, false);
    public static final TypeDescriptor.ByteArray b = new TypeDescriptor.ByteArray(false);

    static {
        register$ExpoModulesV2();
    }

    public pk4() {
        super(new NativeSessionBinding());
    }

    public static final pk4 __construct$ExpoModulesV2() {
        return new pk4();
    }

    public static final void access$applyChangeset(pk4 pk4Var, i41 i41Var, byte[] bArr) throws SQLiteErrorException {
        pk4Var.getClass();
        i41Var.a();
        NativeSessionBinding nativeSessionBinding = (NativeSessionBinding) pk4Var.getRef();
        NativeDatabaseBinding nativeDatabaseBinding = i41Var.c;
        bArr.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        byteBufferAllocateDirect.flip();
        if (nativeSessionBinding.sqlite3changeset_apply(nativeDatabaseBinding, byteBufferAllocateDirect) != 0) {
            throw new SQLiteErrorException(nativeDatabaseBinding.convertSqlLiteErrorToString());
        }
    }

    public static final void access$attach(pk4 pk4Var, i41 i41Var, String str) throws SQLiteErrorException {
        pk4Var.getClass();
        i41Var.a();
        if (((NativeSessionBinding) pk4Var.getRef()).sqlite3session_attach(str) != 0) {
            throw new SQLiteErrorException(i41Var.c.convertSqlLiteErrorToString());
        }
    }

    public static final void access$close(pk4 pk4Var, i41 i41Var) {
        pk4Var.getClass();
        i41Var.a();
        ((NativeSessionBinding) pk4Var.getRef()).sqlite3session_delete();
    }

    public static final byte[] access$createChangeset(pk4 pk4Var, i41 i41Var) throws SQLiteErrorException {
        pk4Var.getClass();
        i41Var.a();
        ByteBuffer byteBufferSqlite3session_changeset = ((NativeSessionBinding) pk4Var.getRef()).sqlite3session_changeset();
        if (byteBufferSqlite3session_changeset != null) {
            return f66.D(byteBufferSqlite3session_changeset);
        }
        throw new SQLiteErrorException(i41Var.c.convertSqlLiteErrorToString());
    }

    public static final byte[] access$createInvertedChangeset(pk4 pk4Var, i41 i41Var) throws SQLiteErrorException {
        pk4Var.getClass();
        i41Var.a();
        ByteBuffer byteBufferSqlite3session_changeset_inverted = ((NativeSessionBinding) pk4Var.getRef()).sqlite3session_changeset_inverted();
        if (byteBufferSqlite3session_changeset_inverted != null) {
            return f66.D(byteBufferSqlite3session_changeset_inverted);
        }
        throw new SQLiteErrorException(i41Var.c.convertSqlLiteErrorToString());
    }

    public static final void access$enable(pk4 pk4Var, i41 i41Var, boolean z) {
        pk4Var.getClass();
        i41Var.a();
        ((NativeSessionBinding) pk4Var.getRef()).sqlite3session_enable(z);
    }

    public static final String define$ExpoModulesV2(ModuleBuilder moduleBuilder) {
        moduleBuilder.getClass();
        AnyType anyType = new AnyType(new TypeDescriptor.Simple(xj4.class, false), false);
        TypeDescriptor.Simple simple = CommonDescriptors.STRING_NULL;
        moduleBuilder.function("attachAsync", new AnyType[]{anyType, new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "attachAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "attachSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(simple, true)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "attachSync__trampoline$ExpoModulesV2", false, 16, null);
        AnyType anyType2 = new AnyType(new TypeDescriptor.Simple(xj4.class, false), false);
        TypeDescriptor.Bool bool = TypeDescriptor.Bool.INSTANCE;
        moduleBuilder.function("enableAsync", new AnyType[]{anyType2, new AnyType(bool, false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "enableAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "enableSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(bool, false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "enableSync", false, 16, null);
        moduleBuilder.function("closeAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "closeAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "closeSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "closeSync", false, 16, null);
        moduleBuilder.function("createChangesetAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.ByteArray(false), false), "createChangesetAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "createChangesetSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.ByteArray(false), false), "createChangesetSync", false, 16, null);
        moduleBuilder.function("createInvertedChangesetAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.ByteArray(false), false), "createInvertedChangesetAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "createInvertedChangesetSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.ByteArray(false), false), "createInvertedChangesetSync", false, 16, null);
        moduleBuilder.function("applyChangesetAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(new TypeDescriptor.ByteArray(false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "applyChangesetAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "applyChangesetSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(new TypeDescriptor.ByteArray(false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "applyChangesetSync", false, 16, null);
        moduleBuilder.function("invertChangesetAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(new TypeDescriptor.ByteArray(false), false)}, new AnyType(new TypeDescriptor.ByteArray(false), false), "invertChangesetAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "invertChangesetSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(new TypeDescriptor.ByteArray(false), false)}, new AnyType(new TypeDescriptor.ByteArray(false), false), "invertChangesetSync", false, 16, null);
        return "NativeSession";
    }

    private static final int register$ExpoModulesV2() {
        SharedObjectRegistry.reserve(pk4.class);
        ModuleBuilder moduleBuilder = new ModuleBuilder();
        define$ExpoModulesV2(moduleBuilder);
        return SharedObjectRegistry.register("NativeSession", pk4.class, moduleBuilder);
    }

    public final byte[] a(i41 i41Var, byte[] bArr) throws SQLiteErrorException {
        i41Var.a();
        NativeSessionBinding nativeSessionBinding = (NativeSessionBinding) getRef();
        bArr.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        byteBufferAllocateDirect.flip();
        ByteBuffer byteBufferSqlite3changeset_invert = nativeSessionBinding.sqlite3changeset_invert(byteBufferAllocateDirect);
        if (byteBufferSqlite3changeset_invert != null) {
            return f66.D(byteBufferSqlite3changeset_invert);
        }
        throw new SQLiteErrorException(i41Var.c.convertSqlLiteErrorToString());
    }

    public final Object applyChangesetAsync(xj4 xj4Var, byte[] bArr, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new kk4(0, null, xj4Var, this, bArr), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void applyChangesetAsync__trampoline$ExpoModulesV2(xj4 xj4Var, byte[] bArr, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(a, false, new lk4(0, null, xj4Var, this, bArr));
    }

    public final void applyChangesetSync(xj4 xj4Var, byte[] bArr) throws SQLiteErrorException {
        xj4Var.getClass();
        bArr.getClass();
        i41 connection = xj4Var.getConnection();
        connection.a();
        NativeSessionBinding nativeSessionBinding = (NativeSessionBinding) getRef();
        NativeDatabaseBinding nativeDatabaseBinding = connection.c;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        byteBufferAllocateDirect.flip();
        if (nativeSessionBinding.sqlite3changeset_apply(nativeDatabaseBinding, byteBufferAllocateDirect) != 0) {
            throw new SQLiteErrorException(nativeDatabaseBinding.convertSqlLiteErrorToString());
        }
    }

    public final Object attachAsync(xj4 xj4Var, String str, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new sj4(null, this, xj4Var, str, 1), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void attachAsync__trampoline$ExpoModulesV2(xj4 xj4Var, int i, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.nextStringOrNull();
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(a, false, new tj4(this, xj4Var, yx5Var, (rt0) null));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void attachSync(xj4 xj4Var, String str) throws SQLiteErrorException {
        xj4Var.getClass();
        i41 connection = xj4Var.getConnection();
        connection.a();
        if (((NativeSessionBinding) getRef()).sqlite3session_attach(str) != 0) {
            throw new SQLiteErrorException(connection.c.convertSqlLiteErrorToString());
        }
    }

    public final void attachSync__trampoline$ExpoModulesV2(xj4 xj4Var, int i) throws SQLiteErrorException {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i);
        try {
            String strNextStringOrNull = trampolineArgumentsArguments.nextStringOrNull();
            trampolineArgumentsArguments.finish();
            xj4Var.getClass();
            attachSync(xj4Var, strNextStringOrNull);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final Object closeAsync(xj4 xj4Var, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new mk4(0, null, xj4Var, this), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void closeAsync__trampoline$ExpoModulesV2(xj4 xj4Var, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(a, false, new nk4(0, null, xj4Var, this));
    }

    public final void closeSync(xj4 xj4Var) {
        xj4Var.getClass();
        xj4Var.getConnection().a();
        ((NativeSessionBinding) getRef()).sqlite3session_delete();
    }

    public final void create(i41 i41Var, String str) throws SQLiteErrorException {
        i41Var.getClass();
        str.getClass();
        i41Var.a();
        NativeSessionBinding nativeSessionBinding = (NativeSessionBinding) getRef();
        NativeDatabaseBinding nativeDatabaseBinding = i41Var.c;
        if (nativeSessionBinding.sqlite3session_create(nativeDatabaseBinding, str) != 0) {
            throw new SQLiteErrorException(nativeDatabaseBinding.convertSqlLiteErrorToString());
        }
    }

    public final Object createChangesetAsync(xj4 xj4Var, rt0<? super byte[]> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new mk4(1, null, xj4Var, this), rt0Var);
    }

    public final void createChangesetAsync__trampoline$ExpoModulesV2(xj4 xj4Var, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(b, false, new nk4(1, null, xj4Var, this));
    }

    public final byte[] createChangesetSync(xj4 xj4Var) throws SQLiteErrorException {
        xj4Var.getClass();
        i41 connection = xj4Var.getConnection();
        connection.a();
        ByteBuffer byteBufferSqlite3session_changeset = ((NativeSessionBinding) getRef()).sqlite3session_changeset();
        if (byteBufferSqlite3session_changeset != null) {
            return f66.D(byteBufferSqlite3session_changeset);
        }
        throw new SQLiteErrorException(connection.c.convertSqlLiteErrorToString());
    }

    public final Object createInvertedChangesetAsync(xj4 xj4Var, rt0<? super byte[]> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new mk4(2, null, xj4Var, this), rt0Var);
    }

    public final void createInvertedChangesetAsync__trampoline$ExpoModulesV2(xj4 xj4Var, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(b, false, new nk4(2, null, xj4Var, this));
    }

    public final byte[] createInvertedChangesetSync(xj4 xj4Var) throws SQLiteErrorException {
        xj4Var.getClass();
        i41 connection = xj4Var.getConnection();
        connection.a();
        ByteBuffer byteBufferSqlite3session_changeset_inverted = ((NativeSessionBinding) getRef()).sqlite3session_changeset_inverted();
        if (byteBufferSqlite3session_changeset_inverted != null) {
            return f66.D(byteBufferSqlite3session_changeset_inverted);
        }
        throw new SQLiteErrorException(connection.c.convertSqlLiteErrorToString());
    }

    public final Object enableAsync(xj4 xj4Var, boolean z, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new cz1(null, xj4Var, this, z), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void enableAsync__trampoline$ExpoModulesV2(xj4 xj4Var, boolean z, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(a, false, new ok4(null, xj4Var, this, z));
    }

    public final void enableSync(xj4 xj4Var, boolean z) {
        xj4Var.getClass();
        xj4Var.getConnection().a();
        ((NativeSessionBinding) getRef()).sqlite3session_enable(z);
    }

    public final Object invertChangesetAsync(xj4 xj4Var, byte[] bArr, rt0<? super byte[]> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new kk4(1, null, xj4Var, this, bArr), rt0Var);
    }

    public final void invertChangesetAsync__trampoline$ExpoModulesV2(xj4 xj4Var, byte[] bArr, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(b, false, new lk4(1, null, xj4Var, this, bArr));
    }

    public final byte[] invertChangesetSync(xj4 xj4Var, byte[] bArr) {
        xj4Var.getClass();
        bArr.getClass();
        return a(xj4Var.getConnection(), bArr);
    }

    public void sharedObjectDidRelease() {
        super.sharedObjectDidRelease();
        ((NativeSessionBinding) getRef()).close();
    }
}
