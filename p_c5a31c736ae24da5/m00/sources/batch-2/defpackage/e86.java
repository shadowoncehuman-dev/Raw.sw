package defpackage;

import expo.modules.sqlite.SQLiteModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e86 extends i47 implements Function2 {
    public final /* synthetic */ xj4 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ SQLiteModule x;
    public final /* synthetic */ xj4 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e86(SQLiteModule sQLiteModule, xj4 xj4Var, String str, xj4 xj4Var2, String str2, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = sQLiteModule;
        this.y = xj4Var;
        this.z = str;
        this.A = xj4Var2;
        this.B = str2;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new e86(this.x, this.y, this.z, this.A, this.B, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((e86) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        tn2.C(obj);
        SQLiteModule.access$backupDatabase(this.x, this.y.getConnection(), this.z, this.A.getConnection(), this.B);
        return Unit.INSTANCE;
    }
}
