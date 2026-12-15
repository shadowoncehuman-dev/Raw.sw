package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class l74 {
    public static final vk6 B = new vk6(1);
    public static final j37 C = ua1.u(new x21(3));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final i74 c;
    public final h74 d;
    public final wo4 e;
    public final Context f;
    public final x84 g;
    public final x74 h;
    public final String i;
    public final bl6 j;
    public final t64 k;
    public final Handler l;
    public final n10 m;
    public final f74 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final e33 r;
    public i75 s;
    public p75 t;
    public j74 u;
    public boolean v;
    public final long w;
    public boolean x;
    public final e33 y;
    public final e33 z;

    public l74(t64 t64Var, Context context, String str, q55 q55Var, e33 e33Var, e33 e33Var2, e33 e33Var3, wo4 wo4Var, Bundle bundle, Bundle bundle2, n10 n10Var, boolean z, boolean z2) {
        q40.u("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.9.1] [" + sq7.a + "]");
        this.k = t64Var;
        this.f = context;
        this.i = str;
        this.y = e33Var;
        this.z = e33Var2;
        this.r = e33Var3;
        this.e = wo4Var;
        this.A = bundle2;
        this.m = n10Var;
        this.p = z;
        this.q = z2;
        x84 x84Var = new x84(this);
        this.g = x84Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper looperB0 = q55Var.B0();
        Handler handler = new Handler(looperB0);
        this.l = handler;
        this.s = i75.H;
        this.c = new i74(this, looperB0);
        this.d = new h74(this, looperB0);
        Uri uriBuild = new Uri.Builder().scheme(l74.class.getName()).appendPath(str).appendPath(String.valueOf(SystemClock.elapsedRealtime())).build();
        this.b = uriBuild;
        x74 x74Var = new x74(this, uriBuild, handler, bundle, z, e33Var, e33Var2, p64.e, p64.f, bundle2);
        this.h = x74Var;
        this.j = new bl6(Process.myUid(), context.getPackageName(), x84Var, bundle, ((y64) x74Var.k.y).c.y);
        p75 p75Var = new p75(q55Var);
        this.t = p75Var;
        sq7.S(handler, new j03(this, 11, p75Var));
        this.w = 3000L;
        this.n = new f74(this, 2);
        sq7.S(handler, new f74(this, 3));
    }

    public static void a(l74 l74Var) {
        synchronized (l74Var.a) {
            try {
                if (l74Var.v) {
                    return;
                }
                uk6 uk6VarU0 = l74Var.t.U0();
                if (!l74Var.c.hasMessages(1)) {
                    uk6 uk6Var = l74Var.s.c;
                    p55 p55Var = uk6VarU0.a;
                    int i = p55Var.b;
                    p55 p55Var2 = uk6Var.a;
                    if (i == p55Var2.b && p55Var.e == p55Var2.e && p55Var.h == p55Var2.h && p55Var.i == p55Var2.i) {
                        r57 r57Var = l74Var.g.h;
                        e33 e33VarT = r57Var.t();
                        for (int i2 = 0; i2 < e33VarT.size(); i2++) {
                            r64 r64Var = (r64) e33VarT.get(i2);
                            r57Var.B(r64Var);
                            l74Var.c(r64Var, new g74(uk6VarU0, r57Var.K(r64Var, 16), r57Var.K(r64Var, 17), r64Var));
                        }
                        try {
                            l74Var.h.i.j(0, uk6VarU0, true, true, 0);
                        } catch (RemoteException e) {
                            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                l74Var.t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean k(r64 r64Var) {
        return r64Var != null && Objects.equals(r64Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0049 */
    /* JADX WARN: Code duplicated, block: B:25:0x0050 */
    /* JADX WARN: Code duplicated, block: B:28:0x0065 */
    /* JADX WARN: Code duplicated, block: B:30:0x006d */
    /* JADX WARN: Code duplicated, block: B:31:0x0074 */
    public final boolean b(KeyEvent keyEvent, boolean z, boolean z2) {
        Runnable runnable;
        final r64 r64VarE = this.k.a.e();
        r64VarE.getClass();
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z) {
            keyCode = 87;
        }
        final int i = 1;
        if (keyCode == 79) {
            if (!this.t.m()) {
                final int i2 = 7;
                runnable = new Runnable(this) { // from class: kp0
                    public final /* synthetic */ l74 y;

                    {
                        this.y = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        r64 r64Var = r64VarE;
                        l74 l74Var = this.y;
                        switch (i3) {
                            case 0:
                                if (!l74Var.j()) {
                                    if (l74Var.x) {
                                        if (!l74.k(r64Var)) {
                                            if (l74Var.i(r64Var)) {
                                                l74Var.x = false;
                                            }
                                        }
                                    }
                                    l74Var.e.getClass();
                                    break;
                                }
                                break;
                            case 1:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                break;
                            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                                break;
                            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                                break;
                            case ma5.LONG_FIELD_NUMBER /* 4 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                                break;
                            case ma5.STRING_FIELD_NUMBER /* 5 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                                break;
                            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                                break;
                            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                break;
                            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                break;
                            default:
                                l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                break;
                        }
                    }
                };
            } else {
                final int i3 = 8;
                runnable = new Runnable(this) { // from class: kp0
                    public final /* synthetic */ l74 y;

                    {
                        this.y = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i3;
                        r64 r64Var = r64VarE;
                        l74 l74Var = this.y;
                        switch (i4) {
                            case 0:
                                if (!l74Var.j()) {
                                    if (l74Var.x) {
                                        if (!l74.k(r64Var)) {
                                            if (l74Var.i(r64Var)) {
                                                l74Var.x = false;
                                            }
                                        }
                                    }
                                    l74Var.e.getClass();
                                    break;
                                }
                                break;
                            case 1:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                break;
                            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                                break;
                            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                                break;
                            case ma5.LONG_FIELD_NUMBER /* 4 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                                break;
                            case ma5.STRING_FIELD_NUMBER /* 5 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                                break;
                            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                                break;
                            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                break;
                            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                break;
                            default:
                                l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                break;
                        }
                    }
                };
            }
        } else if (keyCode == 126) {
            final int i4 = 9;
            runnable = new Runnable(this) { // from class: kp0
                public final /* synthetic */ l74 y;

                {
                    this.y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i5 = i4;
                    r64 r64Var = r64VarE;
                    l74 l74Var = this.y;
                    switch (i5) {
                        case 0:
                            if (!l74Var.j()) {
                                if (l74Var.x) {
                                    if (!l74.k(r64Var)) {
                                        if (l74Var.i(r64Var)) {
                                            l74Var.x = false;
                                        }
                                    }
                                }
                                l74Var.e.getClass();
                                break;
                            }
                            break;
                        case 1:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                            break;
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                            break;
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                            l74Var.g.L(r64Var, Integer.MIN_VALUE);
                            break;
                        default:
                            l74Var.g.L(r64Var, Integer.MIN_VALUE);
                            break;
                    }
                }
            };
        } else if (keyCode == 127) {
            runnable = new Runnable(this) { // from class: kp0
                public final /* synthetic */ l74 y;

                {
                    this.y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i5 = i;
                    r64 r64Var = r64VarE;
                    l74 l74Var = this.y;
                    switch (i5) {
                        case 0:
                            if (!l74Var.j()) {
                                if (l74Var.x) {
                                    if (!l74.k(r64Var)) {
                                        if (l74Var.i(r64Var)) {
                                            l74Var.x = false;
                                        }
                                    }
                                }
                                l74Var.e.getClass();
                                break;
                            }
                            break;
                        case 1:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                            break;
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                            break;
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                            l74Var.g.L(r64Var, Integer.MIN_VALUE);
                            break;
                        default:
                            l74Var.g.L(r64Var, Integer.MIN_VALUE);
                            break;
                    }
                }
            };
        } else if (keyCode == 272) {
            final int i5 = 2;
            runnable = new Runnable(this) { // from class: kp0
                public final /* synthetic */ l74 y;

                {
                    this.y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i6 = i5;
                    r64 r64Var = r64VarE;
                    l74 l74Var = this.y;
                    switch (i6) {
                        case 0:
                            if (!l74Var.j()) {
                                if (l74Var.x) {
                                    if (!l74.k(r64Var)) {
                                        if (l74Var.i(r64Var)) {
                                            l74Var.x = false;
                                        }
                                    }
                                }
                                l74Var.e.getClass();
                                break;
                            }
                            break;
                        case 1:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                            break;
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                            break;
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                            l74Var.g.L(r64Var, Integer.MIN_VALUE);
                            break;
                        default:
                            l74Var.g.L(r64Var, Integer.MIN_VALUE);
                            break;
                    }
                }
            };
        } else if (keyCode != 273) {
            switch (keyCode) {
                case 85:
                    if (!this.t.m()) {
                        final int i6 = 8;
                        runnable = new Runnable(this) { // from class: kp0
                            public final /* synthetic */ l74 y;

                            {
                                this.y = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i7 = i6;
                                r64 r64Var = r64VarE;
                                l74 l74Var = this.y;
                                switch (i7) {
                                    case 0:
                                        if (!l74Var.j()) {
                                            if (l74Var.x) {
                                                if (!l74.k(r64Var)) {
                                                    if (l74Var.i(r64Var)) {
                                                        l74Var.x = false;
                                                    }
                                                }
                                            }
                                            l74Var.e.getClass();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                        break;
                                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                                        break;
                                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                                        break;
                                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                                        break;
                                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                                        break;
                                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                                        break;
                                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                        break;
                                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                        l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                        break;
                                    default:
                                        l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                        break;
                                }
                            }
                        };
                    } else {
                        final int i7 = 7;
                        runnable = new Runnable(this) { // from class: kp0
                            public final /* synthetic */ l74 y;

                            {
                                this.y = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i8 = i7;
                                r64 r64Var = r64VarE;
                                l74 l74Var = this.y;
                                switch (i8) {
                                    case 0:
                                        if (!l74Var.j()) {
                                            if (l74Var.x) {
                                                if (!l74.k(r64Var)) {
                                                    if (l74Var.i(r64Var)) {
                                                        l74Var.x = false;
                                                    }
                                                }
                                            }
                                            l74Var.e.getClass();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                        break;
                                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                                        break;
                                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                                        break;
                                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                                        break;
                                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                                        break;
                                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                                        break;
                                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                        l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                        break;
                                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                        l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                        break;
                                    default:
                                        l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                        break;
                                }
                            }
                        };
                    }
                    break;
                case 86:
                    final int i8 = 6;
                    runnable = new Runnable(this) { // from class: kp0
                        public final /* synthetic */ l74 y;

                        {
                            this.y = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i9 = i8;
                            r64 r64Var = r64VarE;
                            l74 l74Var = this.y;
                            switch (i9) {
                                case 0:
                                    if (!l74Var.j()) {
                                        if (l74Var.x) {
                                            if (!l74.k(r64Var)) {
                                                if (l74Var.i(r64Var)) {
                                                    l74Var.x = false;
                                                }
                                            }
                                        }
                                        l74Var.e.getClass();
                                        break;
                                    }
                                    break;
                                case 1:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                                    break;
                                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                                    break;
                                case ma5.LONG_FIELD_NUMBER /* 4 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                                    break;
                                case ma5.STRING_FIELD_NUMBER /* 5 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                                    break;
                                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                                    break;
                                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                                default:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                            }
                        }
                    };
                    break;
                case 87:
                    final int i9 = 2;
                    runnable = new Runnable(this) { // from class: kp0
                        public final /* synthetic */ l74 y;

                        {
                            this.y = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10 = i9;
                            r64 r64Var = r64VarE;
                            l74 l74Var = this.y;
                            switch (i10) {
                                case 0:
                                    if (!l74Var.j()) {
                                        if (l74Var.x) {
                                            if (!l74.k(r64Var)) {
                                                if (l74Var.i(r64Var)) {
                                                    l74Var.x = false;
                                                }
                                            }
                                        }
                                        l74Var.e.getClass();
                                        break;
                                    }
                                    break;
                                case 1:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                                    break;
                                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                                    break;
                                case ma5.LONG_FIELD_NUMBER /* 4 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                                    break;
                                case ma5.STRING_FIELD_NUMBER /* 5 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                                    break;
                                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                                    break;
                                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                                default:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                            }
                        }
                    };
                    break;
                case 88:
                    final int i10 = 3;
                    runnable = new Runnable(this) { // from class: kp0
                        public final /* synthetic */ l74 y;

                        {
                            this.y = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i11 = i10;
                            r64 r64Var = r64VarE;
                            l74 l74Var = this.y;
                            switch (i11) {
                                case 0:
                                    if (!l74Var.j()) {
                                        if (l74Var.x) {
                                            if (!l74.k(r64Var)) {
                                                if (l74Var.i(r64Var)) {
                                                    l74Var.x = false;
                                                }
                                            }
                                        }
                                        l74Var.e.getClass();
                                        break;
                                    }
                                    break;
                                case 1:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                                    break;
                                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                                    break;
                                case ma5.LONG_FIELD_NUMBER /* 4 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                                    break;
                                case ma5.STRING_FIELD_NUMBER /* 5 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                                    break;
                                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                                    break;
                                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                                default:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                            }
                        }
                    };
                    break;
                case 89:
                    final int i11 = 5;
                    runnable = new Runnable(this) { // from class: kp0
                        public final /* synthetic */ l74 y;

                        {
                            this.y = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i12 = i11;
                            r64 r64Var = r64VarE;
                            l74 l74Var = this.y;
                            switch (i12) {
                                case 0:
                                    if (!l74Var.j()) {
                                        if (l74Var.x) {
                                            if (!l74.k(r64Var)) {
                                                if (l74Var.i(r64Var)) {
                                                    l74Var.x = false;
                                                }
                                            }
                                        }
                                        l74Var.e.getClass();
                                        break;
                                    }
                                    break;
                                case 1:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                                    break;
                                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                                    break;
                                case ma5.LONG_FIELD_NUMBER /* 4 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                                    break;
                                case ma5.STRING_FIELD_NUMBER /* 5 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                                    break;
                                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                                    break;
                                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                                default:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                            }
                        }
                    };
                    break;
                case 90:
                    final int i12 = 4;
                    runnable = new Runnable(this) { // from class: kp0
                        public final /* synthetic */ l74 y;

                        {
                            this.y = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i13 = i12;
                            r64 r64Var = r64VarE;
                            l74 l74Var = this.y;
                            switch (i13) {
                                case 0:
                                    if (!l74Var.j()) {
                                        if (l74Var.x) {
                                            if (!l74.k(r64Var)) {
                                                if (l74Var.i(r64Var)) {
                                                    l74Var.x = false;
                                                }
                                            }
                                        }
                                        l74Var.e.getClass();
                                        break;
                                    }
                                    break;
                                case 1:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                                    break;
                                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                                    break;
                                case ma5.LONG_FIELD_NUMBER /* 4 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                                    break;
                                case ma5.STRING_FIELD_NUMBER /* 5 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                                    break;
                                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                                    break;
                                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                                    l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                                    break;
                                case ma5.BYTES_FIELD_NUMBER /* 8 */:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                                default:
                                    l74Var.g.L(r64Var, Integer.MIN_VALUE);
                                    break;
                            }
                        }
                    };
                    break;
                default:
                    return false;
            }
        } else {
            final int i13 = 3;
            runnable = new Runnable(this) { // from class: kp0
                public final /* synthetic */ l74 y;

                {
                    this.y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i14 = i13;
                    r64 r64Var = r64VarE;
                    l74 l74Var = this.y;
                    switch (i14) {
                        case 0:
                            if (!l74Var.j()) {
                                if (l74Var.x) {
                                    if (!l74.k(r64Var)) {
                                        if (l74Var.i(r64Var)) {
                                            l74Var.x = false;
                                        }
                                    }
                                }
                                l74Var.e.getClass();
                                break;
                            }
                            break;
                        case 1:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                            break;
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 9, x84.P(new g84(8)));
                            break;
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 7, x84.P(new g84(4)));
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 12, x84.P(new g84(7)));
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 11, x84.P(new g84(3)));
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 3, x84.P(new g84(14)));
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            l74Var.g.N(r64Var, Integer.MIN_VALUE, 1, x84.P(new du3(29)));
                            break;
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                            l74Var.g.L(r64Var, Integer.MIN_VALUE);
                            break;
                        default:
                            l74Var.g.L(r64Var, Integer.MIN_VALUE);
                            break;
                    }
                }
            };
        }
        sq7.S(this.l, new qx1(2, this, r64VarE, runnable, z2));
        return true;
    }

    public final void c(r64 r64Var, k74 k74Var) {
        int iD;
        x84 x84Var = this.g;
        try {
            f40 f40VarD = x84Var.h.D(r64Var);
            if (f40VarD != null) {
                iD = f40VarD.d();
            } else if (!h(r64Var)) {
                return;
            } else {
                iD = 0;
            }
            q64 q64Var = r64Var.d;
            if (q64Var != null) {
                k74Var.e(q64Var, iD);
            }
        } catch (DeadObjectException unused) {
            x84Var.h.Q(r64Var);
        } catch (RemoteException e) {
            q40.J("MediaSessionImpl", "Exception in " + r64Var, e);
        }
    }

    public final void d(k74 k74Var) {
        e33 e33VarT = this.g.h.t();
        for (int i = 0; i < e33VarT.size(); i++) {
            c((r64) e33VarT.get(i), k74Var);
        }
        try {
            k74Var.e(this.h.i, 0);
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final r64 e() {
        e33 e33VarT = this.g.h.t();
        for (int i = 0; i < e33VarT.size(); i++) {
            r64 r64Var = (r64) e33VarT.get(i);
            if (i(r64Var)) {
                return r64Var;
            }
        }
        return null;
    }

    public final void f(m55 m55Var) {
        this.c.a(false, false);
        d(new js(27, m55Var));
        try {
            gj1 gj1Var = this.h.i;
            vg1 vg1Var = this.s.s;
            gj1Var.l();
        } catch (RemoteException e) {
            q40.m("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void g(r64 r64Var, boolean z) {
        if (o()) {
            int i = 0;
            boolean z2 = this.t.m0(16) && this.t.o() != null;
            boolean z3 = this.t.m0(31) || this.t.m0(20);
            r64 r64VarS = s(r64Var);
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            t78.s(!false);
            sparseBooleanArray.append(1, true);
            t78.s(!false);
            new m55(new ua2(sparseBooleanArray));
            if (z2 || !z3) {
                if (!z2) {
                    q40.I("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                }
                sq7.G(this.t);
                if (z) {
                    p(r64VarS);
                    return;
                }
                return;
            }
            this.e.getClass();
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
            t23 t23Var = new t23();
            t23Var.l(unsupportedOperationException);
            wq6 wq6Var = new wq6();
            wq6Var.z = this;
            wq6Var.y = r64VarS;
            wq6Var.x = z;
            t23Var.h(new jl2(t23Var, i, wq6Var), new vx1(1, this));
        }
    }

    public final boolean h(r64 r64Var) {
        return this.g.h.J(r64Var) || this.h.f.J(r64Var);
    }

    public final boolean i(r64 r64Var) {
        return Objects.equals(r64Var.a.a.a, this.f.getPackageName()) && r64Var.b != 0 && new Bundle(r64Var.e).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean j() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final et3 l(r64 r64Var, List list) {
        s(r64Var);
        this.e.getClass();
        return wo4.w(list);
    }

    public final p64 m(r64 r64Var) {
        e33 e33VarK;
        boolean z = this.x;
        e33 e33VarK2 = null;
        x74 x74Var = this.h;
        if (z && k(r64Var)) {
            x74Var.getClass();
            kk6 kk6Var = p64.e;
            kk6 kk6Var2 = x74Var.u;
            kk6Var2.getClass();
            m55 m55Var = x74Var.v;
            m55Var.getClass();
            if (x74Var.t.isEmpty()) {
                e33 e33Var = x74Var.s;
                e33VarK2 = e33Var == null ? null : e33.k(e33Var);
                e33VarK = null;
            } else {
                e33 e33Var2 = x74Var.t;
                e33VarK = e33Var2 == null ? null : e33.k(e33Var2);
            }
            return new p64(kk6Var2, m55Var, e33VarK2, e33VarK);
        }
        this.e.getClass();
        m55 m55Var2 = p64.f;
        kk6 kk6Var3 = p64.e;
        p64 p64Var = new p64(kk6Var3, m55Var2, null, null);
        if (i(r64Var)) {
            this.x = true;
            t64 t64Var = this.k;
            e33 e33Var3 = t64Var.a.z;
            if (e33Var3.isEmpty()) {
                x74Var.s = t64Var.a.y;
            } else {
                x74Var.t = e33Var3;
                Bundle bundle = x74Var.r;
                boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
                boolean z3 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
                x74Var.L();
                if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) != z2 || bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) != z3) {
                    ((y64) x74Var.k.y).a.setExtras(bundle);
                }
            }
            Bundle bundle2 = x74Var.r;
            boolean z4 = x74Var.v.a(17) != m55Var2.a(17);
            x74Var.u = kk6Var3;
            x74Var.v = m55Var2;
            if (!x74Var.t.isEmpty()) {
                boolean z5 = bundle2.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
                boolean z6 = bundle2.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
                x74Var.L();
                if (bundle2.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) != z5 || bundle2.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) != z6) {
                    ((y64) x74Var.k.y).a.setExtras(bundle2);
                }
            }
            l74 l74Var = x74Var.g;
            if (z4) {
                sq7.S(l74Var.l, new p74(x74Var, l74Var.t, 0));
                return p64Var;
            }
            x74Var.M(l74Var.t);
        }
        return p64Var;
    }

    public final u23 n(r64 r64Var) {
        s(r64Var);
        this.e.getClass();
        return vv.w(new vk6(-6));
    }

    public final boolean o() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        nl6 nl6Var = new nl6();
        this.o.post(new j03(this, 10, nl6Var));
        try {
            return ((Boolean) nl6Var.get()).booleanValue();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    public final void p(r64 r64Var) {
        s(r64Var);
        this.e.getClass();
    }

    public final nl6 q(r64 r64Var, List list, int i, long j) {
        s(r64Var);
        this.e.getClass();
        return sq7.b0(wo4.w(list), new o64(i, j));
    }

    public final void r() {
        String str;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.9.1] [");
        sb.append(sq7.a);
        sb.append("] [");
        HashSet hashSet = z54.a;
        synchronized (z54.class) {
            str = z54.b;
        }
        sb.append(str);
        sb.append("]");
        q40.u("MediaSessionImpl", sb.toString());
        synchronized (this.a) {
            try {
                if (this.v) {
                    return;
                }
                this.v = true;
                h74 h74Var = this.d;
                cs csVar = h74Var.a;
                if (csVar != null) {
                    h74Var.removeCallbacks(csVar);
                    h74Var.a = null;
                }
                this.l.removeCallbacksAndMessages(null);
                try {
                    sq7.S(this.l, new f74(this, 0));
                } catch (Exception e) {
                    q40.J("MediaSessionImpl", "Exception thrown while closing", e);
                }
                x74 x74Var = this.h;
                ComponentName componentName = x74Var.m;
                l74 l74Var = x74Var.g;
                d74 d74Var = x74Var.k;
                int i = Build.VERSION.SDK_INT;
                if (i < 31) {
                    if (componentName == null) {
                        ((y64) d74Var.y).a.setMediaButtonReceiver(null);
                    } else {
                        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", l74Var.b);
                        intent.setComponent(componentName);
                        ((y64) d74Var.y).a.setMediaButtonReceiver(PendingIntent.getBroadcast(l74Var.f, 0, intent, x74.w));
                    }
                }
                mf mfVar = x74Var.l;
                if (mfVar != null) {
                    l74Var.f.unregisterReceiver(mfVar);
                }
                y64 y64Var = (y64) d74Var.y;
                MediaSession mediaSession = y64Var.a;
                y64Var.f.kill();
                if (i == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e2) {
                        q40.J("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e2);
                    }
                }
                mediaSession.setCallback(null);
                y64Var.b.g.clear();
                mediaSession.release();
                x84 x84Var = this.g;
                Set set = x84Var.i;
                r57 r57Var = x84Var.h;
                for (r64 r64Var : r57Var.t()) {
                    r57Var.Q(r64Var);
                    q64 q64Var = r64Var.d;
                    if (q64Var != null) {
                        q64Var.e();
                    }
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    q64 q64Var2 = ((r64) it.next()).d;
                    if (q64Var2 != null) {
                        q64Var2.e();
                    }
                }
                set.clear();
                x84Var.g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final r64 s(r64 r64Var) {
        if (!this.x || !k(r64Var)) {
            return r64Var;
        }
        r64 r64VarE = e();
        r64VarE.getClass();
        return r64VarE;
    }

    public final void t() {
        Handler handler = this.l;
        f74 f74Var = this.n;
        handler.removeCallbacks(f74Var);
        if (this.q) {
            long j = this.w;
            if (j > 0) {
                if (this.t.f0() || this.t.d()) {
                    handler.postDelayed(f74Var, j);
                }
            }
        }
    }

    public final void u() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        a66.m("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
