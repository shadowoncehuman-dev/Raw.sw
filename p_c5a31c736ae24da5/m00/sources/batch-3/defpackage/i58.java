package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i58 {
    public static final String h = fa2.r("WorkContinuationImpl");
    public final o58 a;
    public final String b;
    public final List c;
    public final ArrayList d;
    public final ArrayList e = new ArrayList();
    public boolean f;
    public d68 g;

    public i58(o58 o58Var, String str, List list) {
        this.a = o58Var;
        this.b = str;
        this.c = list;
        this.d = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            String string = ((nx4) list.get(i)).a.toString();
            string.getClass();
            this.d.add(string);
            this.e.add(string);
        }
    }

    public static HashSet b(i58 i58Var) {
        HashSet hashSet = new HashSet();
        i58Var.getClass();
        return hashSet;
    }

    public final d68 a() {
        if (this.f) {
            fa2.m().s(h, "Already enqueued work ids (" + TextUtils.join(", ", this.d) + ")");
        } else {
            qs1 qs1Var = new qs1(this);
            this.a.d.w(qs1Var);
            this.g = qs1Var.y;
        }
        return this.g;
    }
}
