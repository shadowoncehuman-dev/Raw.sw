package defpackage;

import expo.modules.sqlite.NativeStatementBinding;
import expo.modules.sqlite.SQLiteErrorException;
import expo.modules.sqlite.c;
import io.github.expo.modules.v2.SharedRef;
import io.github.expo.modules.v2.args.Bridge;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.args.TrampolineArguments;
import io.github.expo.modules.v2.async.PromiseHandle;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import io.github.expo.modules.v2.types.AnyType;
import io.github.expo.modules.v2.types.CommonDescriptors;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uk4 extends SharedRef {
    public static final TypeDescriptor.Parametrized d;
    public static final TypeDescriptor.Simple e;
    public static final TypeDescriptor.Parametrized f;
    public static final TypeDescriptor.Parametrized g;
    public static final TypeDescriptor.Simple h;
    public static final TypeDescriptor.Parametrized i;
    public boolean a;
    public boolean b;
    public boolean c;

    static {
        TypeDescriptor.Simple simple = CommonDescriptors.STRING;
        d = new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, new TypeDescriptor.ByteArray(false)});
        e = new TypeDescriptor.Simple(c.class, false);
        TypeDescriptor.Simple simple2 = CommonDescriptors.ANY_NULL;
        f = new TypeDescriptor.Parametrized(List.class, true, new TypeDescriptor.ObjectLike[]{simple2});
        g = new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{simple2})});
        h = new TypeDescriptor.Simple(Unit.class, false);
        i = new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{simple});
        register$ExpoModulesV2();
    }

    public uk4() {
        super(new NativeStatementBinding());
    }

    public static final uk4 __construct$ExpoModulesV2() {
        return new uk4();
    }

    public static final List access$columnNames(uk4 uk4Var) {
        ArrayList columnNames;
        synchronized (uk4Var) {
            uk4Var.maybeThrowForFinalized();
            columnNames = ((NativeStatementBinding) uk4Var.getRef()).getColumnNames();
        }
        return columnNames;
    }

    public static final String define$ExpoModulesV2(ModuleBuilder moduleBuilder) {
        moduleBuilder.getClass();
        AnyType anyType = new AnyType(new TypeDescriptor.Simple(xj4.class, false), false);
        TypeDescriptor.Simple simple = CommonDescriptors.STRING;
        TypeDescriptor.Simple simple2 = CommonDescriptors.ANY_NULL;
        AnyType anyType2 = new AnyType(new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, simple2}), false);
        AnyType anyType3 = new AnyType(new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, new TypeDescriptor.ByteArray(false)}), true);
        TypeDescriptor.Bool bool = TypeDescriptor.Bool.INSTANCE;
        moduleBuilder.function("runAsync", new AnyType[]{anyType, anyType2, anyType3, new AnyType(bool, false)}, new AnyType(new TypeDescriptor.Simple(c.class, false), false), "runAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "runSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false), new AnyType(new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, simple2}), false), new AnyType(new TypeDescriptor.Parametrized(Map.class, false, new TypeDescriptor.ObjectLike[]{simple, new TypeDescriptor.ByteArray(false)}), true), new AnyType(bool, false)}, new AnyType(new TypeDescriptor.Simple(c.class, false), false), "runSync__trampoline$ExpoModulesV2", false, 16, null);
        moduleBuilder.function("stepAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Parametrized(List.class, true, new TypeDescriptor.ObjectLike[]{simple2}), false), "stepAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "stepSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Parametrized(List.class, true, new TypeDescriptor.ObjectLike[]{simple2}), false), "stepSync", false, 16, null);
        moduleBuilder.function("getAllAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{simple2})}), false), "getAllAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "getAllSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{simple2})}), false), "getAllSync", false, 16, null);
        moduleBuilder.function("resetAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "resetAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "resetSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "resetSync", false, 16, null);
        moduleBuilder.function("getColumnNamesAsync", new AnyType[0], new AnyType(new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{simple}), true), "getColumnNamesAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "getColumnNamesSync", new AnyType[0], new AnyType(new TypeDescriptor.Parametrized(List.class, false, new TypeDescriptor.ObjectLike[]{simple}), true), "getColumnNamesSync__trampoline$ExpoModulesV2", false, 16, null);
        moduleBuilder.function("finalizeAsync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "finalizeAsync__trampoline$ExpoModulesV2", true);
        ModuleBuilder.function$default(moduleBuilder, "finalizeSync", new AnyType[]{new AnyType(new TypeDescriptor.Simple(xj4.class, false), false)}, new AnyType(new TypeDescriptor.Simple(Unit.class, false), false), "finalizeSync", false, 16, null);
        return "NativeStatement";
    }

    private static final int register$ExpoModulesV2() {
        SharedObjectRegistry.reserve(uk4.class);
        ModuleBuilder moduleBuilder = new ModuleBuilder();
        define$ExpoModulesV2(moduleBuilder);
        return SharedObjectRegistry.register("NativeStatement", uk4.class, moduleBuilder);
    }

    public final ArrayList a(i41 i41Var) {
        ArrayList arrayList;
        int iSqlite3_step;
        synchronized (this) {
            try {
                maybeThrowForFinalized();
                i41Var.a();
                arrayList = new ArrayList();
                while (true) {
                    iSqlite3_step = ((NativeStatementBinding) getRef()).sqlite3_step();
                    if (iSqlite3_step != 100) {
                        break;
                    }
                    arrayList.add(getTransformedColumnValues());
                }
                if (iSqlite3_step != 101) {
                    throw new SQLiteErrorException(((NativeStatementBinding) getRef()).getLastErrorMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final void b(i41 i41Var) {
        synchronized (this) {
            maybeThrowForFinalized();
            i41Var.a();
            if (((NativeStatementBinding) getRef()).sqlite3_reset() != 0) {
                throw new SQLiteErrorException(((NativeStatementBinding) getRef()).getLastErrorMessage());
            }
        }
    }

    public final c c(i41 i41Var, Map map, Map map2, boolean z) {
        c cVar;
        int iSqlite3_bind_parameter_index;
        int iSqlite3_bind_parameter_index2;
        synchronized (this) {
            try {
                maybeThrowForFinalized();
                i41Var.a();
                ((NativeStatementBinding) getRef()).sqlite3_reset();
                ((NativeStatementBinding) getRef()).sqlite3_clear_bindings();
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (z) {
                        Integer numY = t17.Y(str);
                        if (numY == null) {
                            throw new b83();
                        }
                        iSqlite3_bind_parameter_index2 = numY.intValue() + 1;
                    } else {
                        iSqlite3_bind_parameter_index2 = ((NativeStatementBinding) getRef()).sqlite3_bind_parameter_index(str);
                    }
                    if (iSqlite3_bind_parameter_index2 > 0) {
                        NativeStatementBinding nativeStatementBinding = (NativeStatementBinding) getRef();
                        if (value instanceof Double) {
                            Number number = (Number) value;
                            if (number.doubleValue() % 1.0d == 0.0d) {
                                value = Long.valueOf((long) number.doubleValue());
                            }
                        }
                        nativeStatementBinding.bindStatementParam(iSqlite3_bind_parameter_index2, value);
                    }
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    byte[] bArr = (byte[]) entry2.getValue();
                    if (z) {
                        Integer numY2 = t17.Y(str2);
                        if (numY2 == null) {
                            throw new b83();
                        }
                        iSqlite3_bind_parameter_index = numY2.intValue() + 1;
                    } else {
                        iSqlite3_bind_parameter_index = ((NativeStatementBinding) getRef()).sqlite3_bind_parameter_index(str2);
                    }
                    if (iSqlite3_bind_parameter_index > 0) {
                        ((NativeStatementBinding) getRef()).bindStatementParam(iSqlite3_bind_parameter_index, bArr);
                    }
                }
                int iSqlite3_step = ((NativeStatementBinding) getRef()).sqlite3_step();
                if (iSqlite3_step != 100 && iSqlite3_step != 101) {
                    throw new SQLiteErrorException(((NativeStatementBinding) getRef()).getLastErrorMessage());
                }
                cVar = new c(i41Var.c.sqlite3_changes(), i41Var.c.sqlite3_last_insert_rowid(), iSqlite3_step == 100 ? getTransformedColumnValues() : dr1.x);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public final List d(i41 i41Var) {
        synchronized (this) {
            maybeThrowForFinalized();
            i41Var.a();
            int iSqlite3_step = ((NativeStatementBinding) getRef()).sqlite3_step();
            if (iSqlite3_step == 100) {
                return getTransformedColumnValues();
            }
            if (iSqlite3_step == 101) {
                return null;
            }
            throw new SQLiteErrorException(((NativeStatementBinding) getRef()).getLastErrorMessage());
        }
    }

    public final Object finalizeAsync(xj4 xj4Var, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new qk4(0, null, xj4Var, this), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void finalizeAsync__trampoline$ExpoModulesV2(xj4 xj4Var, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(h, false, new rk4(0, null, xj4Var, this));
    }

    public final void finalizeOn(i41 i41Var) {
        i41Var.getClass();
        synchronized (i41Var.f) {
            synchronized (this) {
                try {
                    maybeThrowForFinalized();
                    i41Var.a();
                    String lastErrorMessage = ((NativeStatementBinding) getRef()).sqlite3_finalize() != 0 ? ((NativeStatementBinding) getRef()).getLastErrorMessage() : null;
                    this.a = true;
                    ml0.p0(i41Var.g, new i1(17, this));
                    if (this.c) {
                        ((NativeStatementBinding) getRef()).close();
                    }
                    if (lastErrorMessage != null) {
                        throw new SQLiteErrorException("ERR_INTERNAL_SQLITE_ERROR", lastErrorMessage, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void finalizeSync(xj4 xj4Var) {
        xj4Var.getClass();
        finalizeOn(xj4Var.getConnection());
    }

    public final Object getAllAsync(xj4 xj4Var, rt0<? super List<? extends List<? extends Object>>> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new qk4(1, null, xj4Var, this), rt0Var);
    }

    public final void getAllAsync__trampoline$ExpoModulesV2(xj4 xj4Var, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(g, false, new rk4(1, null, xj4Var, this));
    }

    public final List<List<Object>> getAllSync(xj4 xj4Var) {
        xj4Var.getClass();
        return a(xj4Var.getConnection());
    }

    public final Object getColumnNamesAsync(rt0<? super List<String>> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new aq(null, this), rt0Var);
    }

    public final void getColumnNamesAsync__trampoline$ExpoModulesV2(PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(i, true, new m21(3, null, this));
    }

    public final List<String> getColumnNamesSync() {
        ArrayList columnNames;
        synchronized (this) {
            maybeThrowForFinalized();
            columnNames = ((NativeStatementBinding) getRef()).getColumnNames();
        }
        return columnNames;
    }

    public final int getColumnNamesSync__trampoline$ExpoModulesV2() {
        return Trampoline.writeResult(getColumnNamesSync(), i);
    }

    public final boolean getReleasedByJavaScript() {
        return this.c;
    }

    public final List<Object> getTransformedColumnValues() {
        ArrayList columnValues = ((NativeStatementBinding) getRef()).getColumnValues();
        columnValues.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(columnValues, 10));
        for (Object objD : columnValues) {
            if (objD instanceof ByteBuffer) {
                objD = f66.D((ByteBuffer) objD);
            }
            arrayList.add(objD);
        }
        return arrayList;
    }

    public final boolean isFinalized() {
        return this.a;
    }

    public final boolean isPrepared() {
        return this.b;
    }

    public final void maybeThrowForFinalized() throws b5 {
        if (this.a) {
            throw new b5();
        }
    }

    public final Object resetAsync(xj4 xj4Var, rt0<? super Unit> rt0Var) {
        ra1 ra1Var = xj1.a;
        Object objF = qj8.F(m91.x, new qk4(2, null, xj4Var, this), rt0Var);
        return objF == ov0.x ? objF : Unit.INSTANCE;
    }

    public final void resetAsync__trampoline$ExpoModulesV2(xj4 xj4Var, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(h, false, new rk4(2, null, xj4Var, this));
    }

    public final void resetSync(xj4 xj4Var) {
        xj4Var.getClass();
        b(xj4Var.getConnection());
    }

    public final Object runAsync(xj4 xj4Var, Map<String, ? extends Object> map, Map<String, byte[]> map2, boolean z, rt0<? super c> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new sk4(null, this, xj4Var, map, map2, z), rt0Var);
    }

    public final void runAsync__trampoline$ExpoModulesV2(xj4 xj4Var, Map<String, ? extends Object> map, boolean z, int i2, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i2);
        yx5 yx5Var = new yx5();
        try {
            yx5Var.x = trampolineArgumentsArguments.next(d);
            trampolineArgumentsArguments.finish();
            promiseHandle.launch(e, false, new tk4(this, xj4Var, map, yx5Var, z, null));
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final c runSync(xj4 xj4Var, Map<String, ? extends Object> map, Map<String, byte[]> map2, boolean z) {
        xj4Var.getClass();
        map.getClass();
        map2.getClass();
        return c(xj4Var.getConnection(), map, map2, z);
    }

    public final Map<String, Object> runSync__trampoline$ExpoModulesV2(xj4 xj4Var, Map<String, ? extends Object> map, boolean z, int i2) {
        TrampolineArguments trampolineArgumentsArguments = Trampoline.arguments(i2);
        try {
            Map<String, byte[]> map2 = (Map) trampolineArgumentsArguments.next(d);
            trampolineArgumentsArguments.finish();
            xj4Var.getClass();
            map.getClass();
            return (Map) Bridge.toJni(runSync(xj4Var, map, map2, z), e);
        } catch (Throwable th) {
            trampolineArgumentsArguments.finish();
            throw th;
        }
    }

    public final void setFinalized(boolean z) {
        this.a = z;
    }

    public final void setPrepared(boolean z) {
        this.b = z;
    }

    public final void setReleasedByJavaScript(boolean z) {
        this.c = z;
    }

    public void sharedObjectDidRelease() {
        super.sharedObjectDidRelease();
        synchronized (this) {
            try {
                if (this.a || !this.b) {
                    ((NativeStatementBinding) getRef()).close();
                } else {
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object stepAsync(xj4 xj4Var, rt0<? super List<? extends Object>> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new qk4(3, null, xj4Var, this), rt0Var);
    }

    public final void stepAsync__trampoline$ExpoModulesV2(xj4 xj4Var, PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(f, false, new rk4(3, null, xj4Var, this));
    }

    public final List<Object> stepSync(xj4 xj4Var) {
        xj4Var.getClass();
        return d(xj4Var.getConnection());
    }
}
