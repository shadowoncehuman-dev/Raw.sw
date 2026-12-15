package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fq1 {
    public static final Object j = new Object();
    public static volatile fq1 k;
    public final ReentrantReadWriteLock a;
    public final tk b;
    public volatile int c;
    public final Handler d;
    public final cq1 e;
    public final eq1 f;
    public final o71 g;
    public final int h;
    public final t81 i;

    public fq1(ad2 ad2Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        eq1 eq1Var = (eq1) ((kx) ad2Var).b;
        this.f = eq1Var;
        int i = ((kx) ad2Var).a;
        this.h = i;
        this.i = (t81) ((kx) ad2Var).c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new tk(0);
        this.g = new o71(23);
        cq1 cq1Var = new cq1(this);
        this.e = cq1Var;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                eq1Var.a(new bq1(cq1Var));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static fq1 a() {
        fq1 fq1Var;
        synchronized (j) {
            try {
                fq1Var = k;
                if (!(fq1Var != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fq1Var;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.h == 1)) {
            a66.m("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            cq1 cq1Var = this.e;
            fq1 fq1Var = cq1Var.a;
            try {
                fq1Var.f.a(new bq1(cq1Var));
            } catch (Throwable th) {
                fq1Var.d(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new rb0(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:? */
    /* JADX WARN: Code duplicated, block: B:86:0x0105 */
    public final CharSequence e(CharSequence charSequence, int i, int i2) throws Throwable {
        Throwable th;
        CharSequence charSequence2;
        Throwable th2;
        ej7[] ej7VarArr;
        mm7 mm7Var = null;
        if (!(b() == 1)) {
            a66.m("Not initialized yet");
            return null;
        }
        if (i < 0) {
            p70.s("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            p70.s("end cannot be negative");
            return null;
        }
        qj8.c("start should be <= than end", i <= i2);
        if (charSequence == null) {
            return null;
        }
        qj8.c("start should be < than charSequence length", i <= charSequence.length());
        qj8.c("end should be < than charSequence length", i2 <= charSequence.length());
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        t58 t58Var = this.e.b;
        t58Var.getClass();
        boolean z = charSequence instanceof nt6;
        if (z) {
            ((nt6) charSequence).a();
        }
        try {
            try {
                if (z || (charSequence instanceof Spannable)) {
                    mm7Var = new mm7((Spannable) charSequence);
                } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, ej7.class) <= i2) {
                    mm7Var = new mm7();
                    mm7Var.x = false;
                    mm7Var.y = new SpannableString(charSequence);
                }
                if (mm7Var != null && (ej7VarArr = (ej7[]) mm7Var.y.getSpans(i, i2, ej7.class)) != null && ej7VarArr.length > 0) {
                    for (ej7 ej7Var : ej7VarArr) {
                        int spanStart = mm7Var.y.getSpanStart(ej7Var);
                        int spanEnd = mm7Var.y.getSpanEnd(ej7Var);
                        if (spanStart != i2) {
                            mm7Var.removeSpan(ej7Var);
                        }
                        i = Math.min(spanStart, i);
                        i2 = Math.max(spanEnd, i2);
                    }
                }
                int i3 = i;
                int i4 = i2;
                if (i3 == i4 || i3 >= charSequence.length()) {
                    charSequence2 = charSequence;
                    if (!z) {
                        return charSequence2;
                    }
                } else {
                    try {
                        charSequence2 = charSequence;
                        try {
                            mm7 mm7Var2 = (mm7) t58Var.N(charSequence2, i3, i4, Integer.MAX_VALUE, false, new d68(mm7Var, 12, (o71) t58Var.y));
                            if (mm7Var2 != null) {
                                Spannable spannable = mm7Var2.y;
                                if (z) {
                                    ((nt6) charSequence2).b();
                                }
                                return spannable;
                            }
                            if (!z) {
                                return charSequence2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th2 = th;
                            if (z) {
                                throw th2;
                            }
                            ((nt6) charSequence2).b();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        charSequence2 = charSequence;
                        th2 = th4;
                        if (z) {
                            throw th2;
                        }
                        ((nt6) charSequence2).b();
                        throw th2;
                    }
                }
                ((nt6) charSequence2).b();
                return charSequence2;
            } catch (Throwable th5) {
                th2 = th5;
                charSequence2 = charSequence;
            }
        } catch (Throwable th6) {
            th = th6;
            charSequence2 = charSequence;
        }
    }

    public final void f(dq1 dq1Var) {
        qj8.e(dq1Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new rb0(Arrays.asList(dq1Var), this.c, null));
            } else {
                this.b.add(dq1Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
