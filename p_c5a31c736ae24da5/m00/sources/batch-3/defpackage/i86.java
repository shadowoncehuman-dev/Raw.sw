package defpackage;

import expo.modules.sqlite.SQLiteModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i86 extends i47 implements Function1 {
    public final /* synthetic */ yx5 A;
    public final /* synthetic */ boolean B;
    public int x;
    public final /* synthetic */ SQLiteModule y;
    public final /* synthetic */ yx5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i86(SQLiteModule sQLiteModule, yx5 yx5Var, yx5 yx5Var2, boolean z, rt0 rt0Var) {
        super(1, rt0Var);
        this.y = sQLiteModule;
        this.z = yx5Var;
        this.A = yx5Var2;
        this.B = z;
    }

    public final rt0 create(rt0 rt0Var) {
        return new i86(this.y, this.z, this.A, this.B, rt0Var);
    }

    public final Object invoke(Object obj) {
        return ((i86) create((rt0) obj)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        if (i == 0) {
            tn2.C(obj);
            String str = (String) this.z.x;
            String str2 = (String) this.A.x;
            this.x = 1;
            Object objImportAssetDatabaseAsync = this.y.importAssetDatabaseAsync(str, str2, this.B, this);
            ov0 ov0Var = ov0.x;
            if (objImportAssetDatabaseAsync == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(obj);
        }
        return Unit.INSTANCE;
    }
}
