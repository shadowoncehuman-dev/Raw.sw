package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m65 implements Handler.Callback {
    public o11 C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final r9 x;
    public final jm4 y;
    public final TreeMap B = new TreeMap();
    public final Handler A = sq7.p(this);
    public final ci z = new ci(1);

    public m65(o11 o11Var, jm4 jm4Var, r9 r9Var) {
        this.C = o11Var;
        this.y = jm4Var;
        this.x = r9Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.F) {
            if (message.what != 1) {
                return false;
            }
            k65 k65Var = (k65) message.obj;
            long j = k65Var.a;
            long j2 = k65Var.b;
            Long lValueOf = Long.valueOf(j2);
            TreeMap treeMap = this.B;
            Long l = (Long) treeMap.get(lValueOf);
            if (l == null) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
                return true;
            }
            if (l.longValue() > j) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
            }
        }
        return true;
    }
}
