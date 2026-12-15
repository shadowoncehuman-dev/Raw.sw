package defpackage;

import com.facebook.imageutils.JfifUtil;
import expo.modules.sqlite.SQLiteModule;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class c86 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ SQLiteModule y;

    public /* synthetic */ c86(SQLiteModule sQLiteModule, int i) {
        this.x = i;
        this.y = sQLiteModule;
    }

    public final Object invoke() {
        int i = this.x;
        SQLiteModule sQLiteModule = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                sQLiteModule.b = true;
                break;
            default:
                sQLiteModule.b = false;
                break;
        }
        return Unit.INSTANCE;
    }
}
