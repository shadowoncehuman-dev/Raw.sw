package defpackage;

import android.content.Context;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hx1 {
    public final boolean A;
    public boolean B;
    public final String C;
    public final boolean D;
    public final Context a;
    public final j57 b;
    public final j37 c;
    public j37 d;
    public final io e;
    public j37 f;
    public final io g;
    public final x61 h;
    public Looper i;
    public final int j;
    public yn k;
    public boolean l;
    public final int m;
    public final boolean n;
    public final ai6 o;
    public final qg6 p;
    public long q;
    public long r;
    public final long s;
    public final w91 t;
    public final long u;
    public final long v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public hx1(Context context, j37 j37Var, j37 j37Var2) {
        io ioVar = new io(context, 2);
        x21 x21Var = new x21(2);
        io ioVar2 = new io(context, 3);
        x61 x61Var = new x61(22);
        this.a = context;
        this.c = j37Var;
        this.d = j37Var2;
        this.e = ioVar;
        this.f = x21Var;
        this.g = ioVar2;
        this.h = x61Var;
        String str = sq7.a;
        Looper looperMyLooper = Looper.myLooper();
        this.i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.k = yn.i;
        this.m = 1;
        this.n = true;
        this.o = ai6.d;
        this.q = 5000L;
        this.r = 15000L;
        this.s = 3000L;
        this.p = qg6.g;
        this.t = new w91(sq7.O(20L), sq7.O(500L));
        this.b = j57.a;
        this.u = 500L;
        this.v = 2000L;
        this.w = 600000;
        this.x = ExoPlayer.a;
        this.y = 60000;
        this.z = 600000;
        this.A = true;
        this.C = "";
        this.j = -1000;
        new lp1();
        this.D = true;
    }

    public final wx1 a() {
        t78.s(!this.B);
        this.B = true;
        return new wx1(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hx1(final ReactApplicationContext reactApplicationContext) {
        final int i = 0;
        final int i2 = 1;
        this(reactApplicationContext, new j37() { // from class: gx1
            public final Object get() {
                int i3 = i;
                ReactApplicationContext reactApplicationContext2 = reactApplicationContext;
                switch (i3) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        return new pa1(reactApplicationContext2);
                    default:
                        return new ga1(reactApplicationContext2, new r81());
                }
            }
        }, new j37() { // from class: gx1
            public final Object get() {
                int i3 = i2;
                ReactApplicationContext reactApplicationContext2 = reactApplicationContext;
                switch (i3) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        return new pa1(reactApplicationContext2);
                    default:
                        return new ga1(reactApplicationContext2, new r81());
                }
            }
        });
    }
}
