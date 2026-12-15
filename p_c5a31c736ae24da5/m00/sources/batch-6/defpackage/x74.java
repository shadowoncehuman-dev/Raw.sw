package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x74 extends w64 {
    public static final int w;
    public final r57 f;
    public final l74 g;
    public final jm4 h;
    public final gj1 i;
    public final j9 j;
    public final d74 k;
    public final mf l;
    public final ComponentName m;
    public final boolean n;
    public volatile long o;
    public gj1 p;
    public int q;
    public final Bundle r;
    public e33 s;
    public e33 t;
    public kk6 u;
    public m55 v;

    static {
        w = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    public x74(l74 l74Var, Uri uri, Handler handler, Bundle bundle, boolean z, e33 e33Var, e33 e33Var2, kk6 kk6Var, m55 m55Var, Bundle bundle2) {
        ComponentName componentName;
        ComponentName componentNameI;
        boolean z2;
        PendingIntent pendingIntentD;
        this.g = l74Var;
        this.n = z;
        this.s = e33Var;
        this.t = e33Var2;
        this.u = kk6Var;
        this.v = m55Var;
        this.r = new Bundle(bundle2);
        Context context = l74Var.f;
        this.h = jm4.m(context);
        gj1 gj1Var = new gj1();
        gj1Var.B = this;
        gj1Var.y = d64.K;
        gj1Var.z = "";
        gj1Var.x = -9223372036854775807L;
        this.i = gj1Var;
        r57 r57Var = new r57(l74Var);
        this.f = r57Var;
        this.o = 300000L;
        this.j = new j9(l74Var.l.getLooper(), r57Var);
        if (!e33Var2.isEmpty()) {
            L();
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            if (!listQueryBroadcastReceivers.isEmpty()) {
                du3.b(listQueryBroadcastReceivers.size(), "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found ");
                throw null;
            }
            componentName = null;
        }
        this.m = componentName;
        if (componentName == null || Build.VERSION.SDK_INT < 31) {
            componentNameI = I(context, "androidx.media3.session.MediaLibraryService");
            componentNameI = componentNameI == null ? I(context, "androidx.media3.session.MediaSessionService") : componentNameI;
            z2 = (componentNameI == null || componentNameI.equals(componentName)) ? false : true;
        } else {
            componentNameI = componentName;
        }
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (componentNameI == null) {
            mf mfVar = new mf(3, this);
            this.l = mfVar;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            String scheme = uri.getScheme();
            String str = sq7.a;
            intentFilter.addDataScheme(scheme);
            if (Build.VERSION.SDK_INT < 33) {
                context.registerReceiver(mfVar, intentFilter);
            } else {
                gu5.b(context, mfVar, intentFilter);
            }
            intent2.setPackage(context.getPackageName());
            pendingIntentD = PendingIntent.getBroadcast(context, 0, intent2, w);
            componentNameI = new ComponentName(context, context.getClass());
        } else {
            intent2.setComponent(componentNameI);
            pendingIntentD = z2 ? Build.VERSION.SDK_INT >= 26 ? b02.d(context, intent2, w) : PendingIntent.getService(context, 0, intent2, w) : PendingIntent.getBroadcast(context, 0, intent2, w);
            this.l = null;
        }
        String strJoin = TextUtils.join(".", new String[]{"androidx.media3.session.id", l74Var.i});
        int i = Build.VERSION.SDK_INT;
        d74 d74Var = new d74(context, strJoin, i >= 31 ? null : componentNameI, i < 31 ? pendingIntentD : null, bundle);
        this.k = d74Var;
        if (i >= 31 && componentName != null) {
            try {
                MediaSession mediaSession = ((y64) d74Var.y).a;
                mediaSession.getClass();
                h64.v(mediaSession, componentName);
            } catch (IllegalArgumentException e) {
                if (!Build.MANUFACTURER.equals("motorola")) {
                    throw e;
                }
                q40.m("MediaSessionLegacyStub", "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e);
            }
        }
        this.k.d0(this, handler);
    }

    public static void C(d74 d74Var, ArrayList arrayList) {
        if (arrayList != null) {
            d74Var.getClass();
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long j = ((b74) it.next()).y;
                if (hashSet.contains(Long.valueOf(j))) {
                    q40.m("MediaSessionCompat", dr0.g(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        y64 y64Var = (y64) d74Var.y;
        MediaSession mediaSession = y64Var.a;
        y64Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            b74 b74Var = (b74) it2.next();
            MediaSession.QueueItem queueItem = b74Var.z;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(b74Var.x.a(), b74Var.y);
                b74Var.z = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public static void D(d74 d74Var, e64 e64Var) {
        y64 y64Var = (y64) d74Var.y;
        y64Var.i = e64Var;
        MediaSession mediaSession = y64Var.a;
        Bundle bundle = e64Var.x;
        if (e64Var.y == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            for (String str : bundle.keySet()) {
                Integer num = (Integer) e64.z.get(str);
                if (num == null) {
                    num = -1;
                }
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    builder.putLong(str, bundle.getLong(str));
                } else if (iIntValue == 1) {
                    builder.putText(str, bundle.getCharSequence(str));
                } else if (iIntValue == 2) {
                    builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                } else if (iIntValue != 3) {
                    Object obj = bundle.get(str);
                    if (obj == null || (obj instanceof CharSequence)) {
                        builder.putText(str, (CharSequence) obj);
                    } else if (obj instanceof Long) {
                        builder.putLong(str, ((Long) obj).longValue());
                    }
                } else {
                    builder.putRating(str, (Rating) bundle.getParcelable(str));
                }
            }
            e64Var.y = builder.build();
        }
        mediaSession.setMetadata(e64Var.y);
    }

    public static y54 E(String str, Uri uri, String str2, Bundle bundle) {
        o54 o54Var = new o54();
        c33 c33Var = e33.y;
        g06 g06Var = g06.B;
        List list = Collections.EMPTY_LIST;
        g06 g06Var2 = g06.B;
        s54 s54Var = new s54();
        v54 v54Var = v54.d;
        if (str == null) {
            str = "";
        }
        String str3 = str;
        n21 n21Var = new n21();
        n21Var.x = uri;
        n21Var.z = str2;
        n21Var.y = bundle;
        return new y54(str3, new q54(o54Var), null, new t54(s54Var), d64.K, new v54(n21Var));
    }

    public static ComponentName I(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // defpackage.w64
    public final void A(long j) {
        if (j < 0) {
            return;
        }
        G(10, new n74(this, j, 0), ((y64) this.k.y).b(), true);
    }

    @Override // defpackage.w64
    public final void B() {
        G(3, new o74(this, 7), ((y64) this.k.y).b(), true);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0054 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r24v4 */
    public final f55 F(p75 p75Var) {
        int i;
        int i2;
        long j;
        ?? message;
        int i3;
        int i4;
        int i5;
        f55 f55Var;
        long j2;
        u45 u45VarR = p75Var.R();
        boolean z = p75Var.m0(16) && !p75Var.S0();
        boolean z2 = u45VarR != null || sq7.Y(p75Var, this.n);
        f55 f55Var2 = null;
        if (u45VarR != null) {
            i2 = 7;
        } else {
            int i6 = kq3.a;
            if (p75Var.R() != null) {
                i = 7;
            } else {
                int iB0 = p75Var.b0();
                if (iB0 == 1) {
                    i = 0;
                } else if (iB0 != 2) {
                    if (iB0 != 3) {
                        if (iB0 != 4) {
                            p70.s(pa3.g(iB0, "Unrecognized State: "));
                            return null;
                        }
                        i = 1;
                    } else if (z2) {
                        i = 2;
                    } else {
                        i = 3;
                    }
                } else if (z2) {
                    i = 2;
                } else {
                    i = 6;
                }
            }
            i2 = i;
        }
        m55 m55VarB = ml6.B(this.v, p75Var.k());
        long j3 = 128;
        int i7 = 0;
        while (i7 < m55VarB.a.a.size()) {
            int iB = m55VarB.a.b(i7);
            if (iB == 1) {
                f55Var = f55Var2;
                j2 = z2 ? 516L : 514L;
            } else if (iB == 2) {
                f55Var = f55Var2;
                j2 = 16384;
            } else if (iB != 3) {
                f55Var = f55Var2;
                if (iB != 31) {
                    switch (iB) {
                        case 5:
                            j2 = 256;
                            break;
                        case 6:
                        case 7:
                            j2 = 16;
                            break;
                        case 8:
                        case 9:
                            j2 = 32;
                            break;
                        case 10:
                            j2 = 4096;
                            break;
                        case 11:
                            j2 = 8;
                            break;
                        case 12:
                            j2 = 64;
                            break;
                        case 13:
                            j2 = 4194304;
                            break;
                        case 14:
                            j2 = 2621440;
                            break;
                        case 15:
                            j2 = 262144;
                            break;
                        default:
                            j2 = 0;
                            break;
                    }
                } else {
                    j2 = 240640;
                }
            } else {
                f55Var = f55Var2;
                j2 = 1;
            }
            j3 |= j2;
            i7++;
            f55Var2 = f55Var;
        }
        f55 f55Var3 = f55Var2;
        if (!this.t.isEmpty() && lm0.c(2, this.s)) {
            j3 &= -17;
        }
        if (!this.t.isEmpty() && lm0.c(3, this.s)) {
            j3 &= -33;
        }
        if (!z) {
            j3 &= -257;
        }
        long j4 = j3;
        if (p75Var.m0(17)) {
            int iL0 = p75Var.l0();
            int i8 = kq3.a;
            j = iL0 == -1 ? -1L : iL0;
        } else {
            j = -1;
        }
        float f = p75Var.e().a;
        float f2 = (p75Var.f0() && z) ? f : 0.0f;
        Bundle bundle = u45VarR != null ? new Bundle(u45VarR.z) : new Bundle();
        bundle.putAll(this.r);
        bundle.putFloat("EXO_SPEED", f);
        y54 y54VarV0 = p75Var.V0();
        if (y54VarV0 != null) {
            String str = y54VarV0.a;
            if (!"".equals(str)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str);
            }
        }
        long jQ0 = z ? p75Var.Q0() : -1L;
        long jY = z ? p75Var.Y() : -1L;
        ArrayList arrayList = new ArrayList();
        long j5 = jY;
        long j6 = jQ0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.s.size(); i9++) {
            lm0 lm0Var = (lm0) this.s.get(i9);
            jk6 jk6Var = lm0Var.a;
            Bundle bundle2 = lm0Var.d;
            if (jk6Var != null) {
                Bundle bundle3 = jk6Var.c;
                String str2 = jk6Var.b;
                if (lm0Var.f && jk6Var.a == 0) {
                    kk6 kk6Var = this.u;
                    if ((jk6Var != null && kk6Var.a.contains(jk6Var)) || (((i5 = lm0Var.b) != -1 && m55VarB.a(i5)) || lm0.j(str2))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        int i10 = lm0Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            p70.s("You must specify an action to build a CustomAction");
                            return f55Var3;
                        }
                        if (TextUtils.isEmpty("")) {
                            p70.s("You must specify a name to build a CustomAction");
                            return f55Var3;
                        }
                        if (i10 == 0) {
                            p70.s("You must specify an icon resource id to build a CustomAction");
                            return f55Var3;
                        }
                        arrayList.add(new e55(str2, bundle3, i10));
                    }
                }
            }
        }
        if (u45VarR != null) {
            int i11 = kq3.a;
            int i12 = u45VarR.x;
            if (i12 == -110) {
                i4 = 8;
            } else if (i12 == -109) {
                i4 = 11;
            } else if (i12 == -6) {
                i4 = 2;
            } else if (i12 == -2) {
                i4 = 1;
            } else if (i12 != 1) {
                switch (i12) {
                    case -107:
                        i4 = 9;
                        break;
                    case -106:
                        i4 = 7;
                        break;
                    case -105:
                        i4 = 6;
                        break;
                    case -104:
                        i4 = 5;
                        break;
                    case -103:
                        i4 = 4;
                        break;
                    case -102:
                        i4 = 3;
                        break;
                    default:
                        i4 = 0;
                        break;
                }
            } else {
                i4 = 10;
            }
            i3 = i4;
            message = u45VarR.getMessage();
        } else {
            message = f55Var3;
            i3 = 0;
        }
        return new f55(i2, j6, j5, f2, j4, i3, message, jElapsedRealtime, arrayList, j, bundle);
    }

    public final void G(int i, w74 w74Var, y74 y74Var, boolean z) {
        l74 l74Var = this.g;
        if (l74Var.j()) {
            return;
        }
        if (y74Var != null) {
            sq7.S(l74Var.l, new r74(this, i, y74Var, w74Var, z));
            return;
        }
        q40.j("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    public final void H(jk6 jk6Var, int i, w74 w74Var, y74 y74Var) {
        if (y74Var != null) {
            sq7.S(this.g.l, new s74(this, jk6Var, i, y74Var, w74Var));
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object objValueOf = jk6Var;
        if (jk6Var == null) {
            objValueOf = Integer.valueOf(i);
        }
        sb.append(objValueOf);
        q40.j("MediaSessionLegacyStub", sb.toString());
    }

    public final void J(y54 y54Var, boolean z, boolean z2) {
        G(31, new g74(this, y54Var, z, z2), ((y64) this.k.y).b(), false);
    }

    public final r64 K(y74 y74Var) {
        r64 r64VarU = this.f.u(y74Var);
        if (r64VarU == null) {
            r64 r64Var = new r64(y74Var, 0, 0, this.h.o(y74Var), new v74(y74Var), Bundle.EMPTY);
            p64 p64VarM = this.g.m(r64Var);
            this.f.d(y74Var, r64Var, p64VarM.a, p64VarM.b);
            l74 l74Var = this.g;
            if (!l74Var.x || !l74.k(r64Var)) {
                l74Var.e.getClass();
            }
            r64VarU = r64Var;
        }
        j9 j9Var = this.j;
        long j = this.o;
        j9Var.removeMessages(1001, r64VarU);
        j9Var.sendMessageDelayed(j9Var.obtainMessage(1001, r64VarU), j);
        return r64VarU;
    }

    public final void L() {
        int i;
        e33 e33Var = this.t;
        kk6 kk6Var = this.u;
        m55 m55Var = this.v;
        String str = lm0.h;
        b33 b33Var = new b33(4);
        for (int i2 = 0; i2 < e33Var.size(); i2++) {
            lm0 lm0Var = (lm0) e33Var.get(i2);
            jk6 jk6Var = lm0Var.a;
            if ((jk6Var == null || !kk6Var.a.contains(jk6Var)) && ((i = lm0Var.b) == -1 || !m55Var.a(i))) {
                if (lm0Var.f) {
                    lm0Var = new lm0(lm0Var.a, lm0Var.b, lm0Var.c, new Bundle(lm0Var.d), false, lm0Var.e, lm0Var.g);
                }
                b33Var.c(lm0Var);
            } else {
                b33Var.c(lm0Var);
            }
        }
        g06 g06VarG = lm0.g(b33Var.g());
        this.s = g06VarG;
        boolean z = (g06VarG.isEmpty() || lm0.c(2, this.s)) ? false : true;
        Bundle bundle = this.r;
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", z);
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
    }

    public final void M(p75 p75Var) {
        sq7.S(this.g.l, new p74(this, p75Var, 1));
    }

    @Override // defpackage.w64
    public final void b(g54 g54Var) {
        if (g54Var != null) {
            G(20, new w51(this, -1, g54Var), ((y64) this.k.y).b(), false);
        }
    }

    @Override // defpackage.w64
    public final void c(g54 g54Var, int i) {
        if (g54Var != null) {
            if (i == -1 || i >= 0) {
                G(20, new w51(this, i, g54Var), ((y64) this.k.y).b(), false);
            }
        }
    }

    @Override // defpackage.w64
    public final void d(String str, Bundle bundle, ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            jk6 jk6Var = new jk6(str, Bundle.EMPTY);
            H(jk6Var, 0, new fm(this, jk6Var, bundle, resultReceiver), ((y64) this.k.y).b());
            return;
        }
        bl6 bl6Var = this.g.j;
        bl6Var.getClass();
        String str2 = bl6.b;
        Bundle bundle2 = new Bundle();
        cl6 cl6Var = bl6Var.a;
        if (cl6Var != null) {
            bundle2.putInt(str2, 0);
        } else {
            bundle2.putInt(str2, 1);
        }
        String str3 = bl6.c;
        cl6Var.getClass();
        Bundle bundle3 = new Bundle();
        bundle3.putInt(cl6.f, cl6Var.a);
        bundle3.putInt(cl6.g, 0);
        bundle3.putInt(cl6.h, 1009001300);
        bundle3.putString(cl6.i, cl6Var.b);
        bundle3.putString(cl6.j, "");
        bundle3.putBinder(cl6.l, cl6Var.c);
        bundle3.putParcelable(cl6.k, null);
        bundle3.putBundle(cl6.m, cl6Var.d);
        bundle3.putInt(cl6.n, 8);
        MediaSession.Token token = cl6Var.e;
        if (token != null) {
            bundle3.putParcelable(cl6.o, token);
        }
        bundle2.putBundle(str3, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063 */
    @Override // defpackage.w64
    public final void e(String str, Bundle bundle) {
        boolean zBooleanValue;
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        jk6 jk6Var = new jk6(str, bundle);
        boolean zJ = lm0.j(str);
        d74 d74Var = this.k;
        if (!zJ) {
            H(jk6Var, 0, new o74(this, jk6Var, bundle), ((y64) d74Var.y).b());
            return;
        }
        try {
            lm0 lm0VarD = lm0.d(jk6Var);
            int i = lm0VarD.b;
            Object obj = lm0VarD.g;
            if (!lm0VarD.b()) {
                q40.I("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            jk6 jk6Var2 = lm0VarD.a;
            if (jk6Var2 != null) {
                t78.s(jk6Var2.a == 40010);
                obj.getClass();
                H(null, 40010, new o74(this, (sl5) obj), ((y64) d74Var.y).b());
                return;
            }
            p75 p75Var = this.g.t;
            if (i != 1) {
                zBooleanValue = false;
            } else if (obj != null) {
                zBooleanValue = ((Boolean) obj).booleanValue();
            } else if (p75Var.m()) {
                zBooleanValue = false;
            } else {
                zBooleanValue = true;
            }
            if (zBooleanValue) {
                G(1, new o74(this, 5), ((y64) d74Var.y).b(), false);
            } else if (i != 31) {
                G(i, new m60(this, 9, lm0VarD), ((y64) d74Var.y).b(), true);
            } else {
                obj.getClass();
                J((y54) obj, false, false);
            }
        } catch (RuntimeException e) {
            q40.J("MediaSessionLegacyStub", "Failed to convert predefined custom command: " + jk6Var.b, e);
        }
    }

    @Override // defpackage.w64
    public final void f() {
        G(12, new o74(this, 9), ((y64) this.k.y).b(), true);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00eb */
    /* JADX WARN: Code duplicated, block: B:61:0x00f5 */
    @Override // defpackage.w64
    public final boolean g(Intent intent) {
        boolean z;
        y74 y74VarB = ((y64) this.k.y).b();
        y74VarB.getClass();
        cs csVar = null;
        r64 r64Var = new r64(y74VarB, 0, 0, false, null, Bundle.EMPTY);
        l74 l74Var = this.g;
        x74 x74Var = l74Var.h;
        Context context = l74Var.f;
        h74 h74Var = l74Var.d;
        Bundle extras = intent.getExtras();
        KeyEvent keyEvent = (extras == null || !extras.containsKey("android.intent.extra.KEY_EVENT")) ? null : (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && keyEvent != null)) {
            l74Var.u();
            l74Var.e.getClass();
            if (keyEvent.getAction() != 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 272 && keyCode != 273) {
                    switch (keyCode) {
                    }
                }
                return true;
            }
            int keyCode2 = keyEvent.getKeyCode();
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.software.leanback");
            if (keyCode2 == 79 || keyCode2 == 85) {
                if (zHasSystemFeature || keyEvent.getRepeatCount() != 0) {
                    cs csVar2 = h74Var.a;
                    if (csVar2 != null) {
                        h74Var.removeCallbacks(csVar2);
                        cs csVar3 = h74Var.a;
                        h74Var.a = null;
                        csVar = csVar3;
                    }
                    if (csVar != null) {
                        sq7.S(h74Var, csVar);
                    }
                } else {
                    cs csVar4 = h74Var.a;
                    if (csVar4 == null) {
                        cs csVar5 = new cs(h74Var, r64Var, keyEvent, 14);
                        h74Var.a = csVar5;
                        h74Var.postDelayed(csVar5, ViewConfiguration.getDoubleTapTimeout());
                        return true;
                    }
                    if (csVar4 != null) {
                        h74Var.removeCallbacks(csVar4);
                        h74Var.a = null;
                    }
                    z = true;
                }
                if (!l74Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (keyEvent.getRepeatCount() <= 0 || l74Var.b(keyEvent, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 != 85 || keyCode2 == 79) && z) {
                    x74Var.y();
                    return true;
                }
            } else {
                cs csVar6 = h74Var.a;
                if (csVar6 != null) {
                    h74Var.removeCallbacks(csVar6);
                    cs csVar7 = h74Var.a;
                    h74Var.a = null;
                    csVar = csVar7;
                }
                if (csVar != null) {
                    sq7.S(h74Var, csVar);
                }
            }
            z = false;
            if (!l74Var.x) {
                boolean booleanExtra2 = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                if (keyEvent.getRepeatCount() <= 0) {
                }
                return true;
            }
            if (keyCode2 != 85) {
                x74Var.y();
                return true;
            }
            x74Var.y();
            return true;
        }
        return false;
    }

    @Override // defpackage.w64
    public final void h() {
        G(1, new o74(this, 12), ((y64) this.k.y).b(), true);
    }

    @Override // defpackage.w64
    public final void i() {
        G(1, new o74(this, 5), ((y64) this.k.y).b(), false);
    }

    @Override // defpackage.w64
    public final void j(String str, Bundle bundle) {
        J(E(str, null, null, bundle), true, true);
    }

    @Override // defpackage.w64
    public final void k(String str, Bundle bundle) {
        J(E(null, null, str, bundle), true, true);
    }

    @Override // defpackage.w64
    public final void l(Uri uri, Bundle bundle) {
        J(E(null, uri, null, bundle), true, true);
    }

    @Override // defpackage.w64
    public final void m() {
        G(2, new o74(this, 6), ((y64) this.k.y).b(), true);
    }

    @Override // defpackage.w64
    public final void n(String str, Bundle bundle) {
        J(E(str, null, null, bundle), true, false);
    }

    @Override // defpackage.w64
    public final void o(String str, Bundle bundle) {
        J(E(null, null, str, bundle), true, false);
    }

    @Override // defpackage.w64
    public final void p(Uri uri, Bundle bundle) {
        J(E(null, uri, null, bundle), true, false);
    }

    @Override // defpackage.w64
    public final void q(g54 g54Var) {
        if (g54Var == null) {
            return;
        }
        G(20, new m60(this, 10, g54Var), ((y64) this.k.y).b(), true);
    }

    @Override // defpackage.w64
    public final void r() {
        G(11, new o74(this, 4), ((y64) this.k.y).b(), true);
    }

    @Override // defpackage.w64
    public final void s(long j) {
        G(5, new n74(this, j, 1), ((y64) this.k.y).b(), true);
    }

    @Override // defpackage.w64
    public final void t(float f) {
        if (f <= 0.0f) {
            return;
        }
        G(13, new m74(this, f), ((y64) this.k.y).b(), true);
    }

    @Override // defpackage.w64
    public final void u(tl5 tl5Var) {
        v(tl5Var);
    }

    @Override // defpackage.w64
    public final void v(tl5 tl5Var) {
        sl5 sl5VarC = kq3.c(tl5Var);
        if (sl5VarC != null) {
            H(null, 40010, new o74(this, sl5VarC), ((y64) this.k.y).b());
            return;
        }
        q40.I("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + tl5Var);
    }

    @Override // defpackage.w64
    public final void w(int i) {
        G(15, new q74(this, i, 0), ((y64) this.k.y).b(), true);
    }

    @Override // defpackage.w64
    public final void x(int i) {
        G(14, new q74(this, i, 1), ((y64) this.k.y).b(), true);
    }

    @Override // defpackage.w64
    public final void y() {
        boolean zM0 = this.g.t.m0(9);
        d74 d74Var = this.k;
        if (zM0) {
            G(9, new o74(this, 10), ((y64) d74Var.y).b(), true);
        } else {
            G(8, new o74(this, 11), ((y64) d74Var.y).b(), true);
        }
    }

    @Override // defpackage.w64
    public final void z() {
        boolean zM0 = this.g.t.m0(7);
        d74 d74Var = this.k;
        if (zM0) {
            G(7, new o74(this, 2), ((y64) d74Var.y).b(), true);
        } else {
            G(6, new o74(this, 3), ((y64) d74Var.y).b(), true);
        }
    }
}
