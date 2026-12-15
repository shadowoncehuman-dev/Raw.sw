package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class lr0 {
    public final fk6 a;
    public final Context b;
    public final Object c;
    public final LinkedHashSet d;
    public Object e;

    public lr0(Context context, fk6 fk6Var) {
        this.a = fk6Var;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
        this.c = new Object();
        this.d = new LinkedHashSet();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.e = obj;
                ((h30) this.a.A).execute(new e(gl0.b1(this.d), 14, this));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
