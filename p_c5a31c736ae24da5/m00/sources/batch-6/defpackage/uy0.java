package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class uy0 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Context y;

    public /* synthetic */ uy0(Context context, int i) {
        this.x = i;
        this.y = context;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        Context context = this.y;
        long jLongValue = ((Long) obj).longValue();
        switch (i) {
            case 0:
                SharedPreferences sharedPreferences = context.getSharedPreferences("dev.expo.observe", 0);
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong("lastDispatchedMetricId", jLongValue);
                editorEdit.commit();
                break;
            default:
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("dev.expo.observe", 0);
                sharedPreferences2.getClass();
                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                editorEdit2.putLong("lastDispatchedLogId", jLongValue);
                editorEdit2.commit();
                break;
        }
        return Unit.INSTANCE;
    }
}
