package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pr6 implements fd4 {
    public final ArrayList a;

    public pr6(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((or6) arrayList.get(0)).b;
            for (int i = 1; i < arrayList.size(); i++) {
                if (((or6) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                }
                j = ((or6) arrayList.get(i)).b;
            }
        }
        t78.g(!z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pr6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((pr6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }
}
