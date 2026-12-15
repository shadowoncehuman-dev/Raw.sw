package defpackage;

import android.net.Uri;
import expo.modules.sqlite.SQLiteModule;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h86 extends i47 implements Function2 {
    public final /* synthetic */ String A;
    public final /* synthetic */ SQLiteModule x;
    public final /* synthetic */ String y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h86(rt0 rt0Var, SQLiteModule sQLiteModule, String str, boolean z, String str2) {
        super(2, rt0Var);
        this.x = sQLiteModule;
        this.y = str;
        this.z = z;
        this.A = str2;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new h86(rt0Var, this.x, this.y, this.z, this.A);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((h86) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws px4 {
        tn2.C(obj);
        File file = new File(SQLiteModule.access$ensureDatabasePathExists(this.x, this.y));
        boolean zExists = file.exists();
        boolean z = this.z;
        if (!zExists || z) {
            String str = this.A;
            File fileQ = hj7.Q(Uri.parse(str));
            if (!fileQ.isFile()) {
                throw new px4(str, null);
            }
            k82.J(fileQ, file, z, 4);
        }
        return Unit.INSTANCE;
    }
}
