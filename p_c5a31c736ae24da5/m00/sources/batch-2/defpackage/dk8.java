package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Binder;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Process;
import android.os.Trace;
import android.os.UserManager;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dk8 implements g44, wn3 {
    public static dk8 B;
    public Object A;
    public final /* synthetic */ int x;
    public boolean y;
    public Object z;

    public dk8(int i) {
        this.x = i;
        switch (i) {
            case 4:
                break;
            case 5:
            default:
                this.y = false;
                this.z = null;
                this.A = null;
                break;
            case 6:
                this.z = Collections.newSetFromMap(new WeakHashMap());
                this.A = new HashSet();
                break;
            case 7:
                this.z = new Object();
                break;
        }
    }

    public static dk8 c(Context context) {
        dk8 dk8Var;
        synchronized (dk8.class) {
            try {
                if (B == null) {
                    B = e74.d(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new dk8(context) : new dk8(0);
                }
                dk8 dk8Var2 = B;
                if (dk8Var2 != null && ((ck8) dk8Var2.A) != null && !dk8Var2.y) {
                    try {
                        context.getContentResolver().registerContentObserver(oj8.a, true, (ck8) B.A);
                        dk8 dk8Var3 = B;
                        dk8Var3.getClass();
                        dk8Var3.y = true;
                    } catch (SecurityException e) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e);
                    }
                }
                dk8Var = B;
                dk8Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return dk8Var;
    }

    public boolean a(h26 h26Var) {
        boolean z = true;
        if (h26Var == null) {
            return true;
        }
        boolean zRemove = ((Set) this.z).remove(h26Var);
        if (!((HashSet) this.A).remove(h26Var) && !zRemove) {
            z = false;
        }
        if (z) {
            h26Var.clear();
        }
        return z;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public bn l(sa6 sa6Var) throws Exception {
        Exception e;
        MediaCodec mediaCodecCreateByCodecName;
        j44 dnVar;
        int i;
        String str = ((l44) sa6Var.y).a;
        bn bnVar = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (!this.y || Build.VERSION.SDK_INT < 36) {
                    dnVar = new dn(mediaCodecCreateByCodecName, (HandlerThread) ((an) this.A).get());
                    i = 0;
                } else {
                    dnVar = new jv6(mediaCodecCreateByCodecName);
                    i = 4;
                }
                bn bnVar2 = new bn(mediaCodecCreateByCodecName, (HandlerThread) ((an) this.z).get(), dnVar, (n21) sa6Var.D);
                try {
                    Trace.endSection();
                    Surface surface = (Surface) sa6Var.B;
                    if (surface == null && ((l44) sa6Var.y).h && Build.VERSION.SDK_INT >= 35) {
                        i |= 8;
                    }
                    bn.f(bnVar2, (MediaFormat) sa6Var.z, surface, (MediaCrypto) sa6Var.C, i);
                    return bnVar2;
                } catch (Exception e2) {
                    e = e2;
                    bnVar = bnVar2;
                    if (bnVar != null) {
                        bnVar.a();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            mediaCodecCreateByCodecName = null;
        }
    }

    @Override // defpackage.wn3
    public boolean d(eh7 eh7Var, eh7 eh7Var2) {
        boolean z = this.y;
        db0 db0Var = (db0) this.z;
        db0 db0Var2 = (db0) this.A;
        eh7Var.getClass();
        eh7Var2.getClass();
        if (eh7Var.equals(eh7Var2)) {
            return true;
        }
        li0 li0VarA = eh7Var.a();
        li0 li0VarA2 = eh7Var2.a();
        if ((li0VarA instanceof ai7) && (li0VarA2 instanceof ai7)) {
            return o71.B.l((ai7) li0VarA, (ai7) li0VarA2, z, new r90(db0Var, 1, db0Var2));
        }
        return false;
    }

    public void e(bq8 bq8Var) {
        synchronized (this.z) {
            try {
                if (((ArrayDeque) this.A) == null) {
                    this.A = new ArrayDeque();
                }
                ((ArrayDeque) this.A).add(bq8Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0053 */
    public String f(String str) {
        Throwable e;
        Object objB;
        Context context = (Context) this.z;
        if (context != null) {
            boolean z = true;
            if (!vj8.b) {
                synchronized (vj8.class) {
                    try {
                        if (!vj8.b) {
                            int i = 1;
                            while (true) {
                                boolean z2 = false;
                                if (i <= 2) {
                                    if (vj8.a == null) {
                                        vj8.a = (UserManager) context.getSystemService(UserManager.class);
                                    }
                                    UserManager userManager = vj8.a;
                                    if (userManager == null) {
                                        z2 = true;
                                    } else {
                                        try {
                                            if (userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle())) {
                                                z2 = true;
                                            }
                                            if (z2) {
                                                vj8.a = null;
                                            }
                                        } catch (NullPointerException e2) {
                                            Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e2);
                                            vj8.a = null;
                                            i++;
                                        }
                                    }
                                } else if (z2) {
                                    vj8.a = null;
                                }
                                if (z2) {
                                    vj8.b = true;
                                }
                                z = z2;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z) {
                try {
                    try {
                        hv7 hv7Var = new hv7(this, str);
                        try {
                            objB = hv7Var.b();
                        } catch (SecurityException unused) {
                            long jClearCallingIdentity = Binder.clearCallingIdentity();
                            try {
                                objB = hv7Var.b();
                            } finally {
                                Binder.restoreCallingIdentity(jClearCallingIdentity);
                            }
                        }
                        return (String) objB;
                    } catch (SecurityException e3) {
                        e = e3;
                        Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e);
                        return null;
                    }
                } catch (IllegalStateException e4) {
                    e = e4;
                    Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e);
                    return null;
                } catch (NullPointerException e5) {
                    e = e5;
                    Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e);
                    return null;
                }
            }
        }
        return null;
    }

    public void g(p77 p77Var) {
        bq8 bq8Var;
        synchronized (this.z) {
            if (((ArrayDeque) this.A) != null && !this.y) {
                this.y = true;
                while (true) {
                    synchronized (this.z) {
                        try {
                            bq8Var = (bq8) ((ArrayDeque) this.A).poll();
                            if (bq8Var == null) {
                                this.y = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    bq8Var.b(p77Var);
                }
            }
        }
    }

    public String toString() {
        switch (this.x) {
            case 5:
                return "JavaTypeEnhancementState(jsr305=" + ((ef3) this.z) + ", getReportLevelForAnnotation=" + ((c1) this.A) + ')';
            case 6:
                StringBuilder sb = new StringBuilder();
                sb.append(super.toString());
                sb.append("{numRequests=");
                sb.append(((Set) this.z).size());
                sb.append(", isPaused=");
                return bv0.k(sb, this.y, "}");
            default:
                return super.toString();
        }
    }

    public dk8(db0 db0Var, db0 db0Var2, boolean z) {
        this.x = 3;
        this.y = z;
        this.z = db0Var;
        this.A = db0Var2;
    }

    public dk8(Context context) {
        this.x = 0;
        this.y = false;
        this.z = context;
        this.A = new ck8(null);
    }

    public dk8(ef3 ef3Var, c1 c1Var) {
        this.x = 5;
        this.z = ef3Var;
        this.A = c1Var;
        this.y = ef3Var.d || c1Var.invoke(ra3.a) == d26.y;
    }

    public dk8(an anVar, an anVar2) {
        this.x = 1;
        this.z = anVar;
        this.A = anVar2;
        this.y = true;
    }

    public dk8(String str, String str2, boolean z) {
        this.x = 2;
        this.z = str;
        this.A = str2;
        this.y = z;
    }
}
