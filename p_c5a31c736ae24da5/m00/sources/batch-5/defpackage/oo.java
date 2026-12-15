package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oo {
    public final j37 a;
    public final Handler b;
    public ey1 c;
    public yn d;
    public int f;
    public ro h;
    public float g = 1.0f;
    public int e = 0;

    public oo(Context context, Looper looper, ey1 ey1Var) {
        this.a = ua1.u(new io(context, 0));
        this.c = ey1Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        int i = this.e;
        if (i == 1 || i == 0 || this.h == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.a.get();
        ro roVar = this.h;
        if (Build.VERSION.SDK_INT < 26) {
            audioManager.abandonAudioFocus(roVar.b);
            return;
        }
        Object obj = roVar.f;
        obj.getClass();
        jm.b(audioManager, jm.l(obj));
    }

    public final void b(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        ey1 ey1Var = this.c;
        if (ey1Var != null) {
            ey1Var.E.e(34);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008b */
    public final int c(int i, boolean z) {
        int i2;
        int iRequestAudioFocus;
        z zVar;
        int i3 = 0;
        if (i == 1 || (i2 = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        int i4 = this.e;
        if (z) {
            if (i4 != 2) {
                ro roVar = this.h;
                if (roVar == null) {
                    if (roVar == null) {
                        zVar = new z();
                        zVar.c = yn.i;
                        zVar.a = i2;
                    } else {
                        z zVar2 = new z();
                        zVar2.a = roVar.a;
                        zVar2.c = roVar.d;
                        zVar2.b = roVar.e;
                        zVar = zVar2;
                    }
                    yn ynVar = this.d;
                    boolean z2 = ynVar != null && ynVar.a == 1;
                    ynVar.getClass();
                    zVar.c = ynVar;
                    zVar.b = z2;
                    ho hoVar = new ho(0, this);
                    Handler handler = this.b;
                    handler.getClass();
                    this.h = new ro(zVar.a, hoVar, handler, (yn) zVar.c, zVar.b);
                }
                AudioManager audioManager = (AudioManager) this.a.get();
                ro roVar2 = this.h;
                if (Build.VERSION.SDK_INT >= 26) {
                    Object obj = roVar2.f;
                    obj.getClass();
                    iRequestAudioFocus = jm.z(audioManager, jm.l(obj));
                } else {
                    AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = roVar2.b;
                    yn ynVar2 = roVar2.d;
                    if ((ynVar2.b & 1) != 1) {
                        switch (ynVar2.c) {
                            case 2:
                                break;
                            case 3:
                                i3 = 8;
                                break;
                            case 4:
                                i3 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i3 = 5;
                                break;
                            case 6:
                                i3 = 2;
                                break;
                            case 11:
                                i3 = 10;
                                break;
                            case 12:
                            default:
                                i3 = 3;
                                break;
                            case 13:
                                i3 = 1;
                                break;
                        }
                    } else {
                        i3 = 1;
                    }
                    iRequestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListener, i3, roVar2.a);
                }
                if (iRequestAudioFocus == 1) {
                    b(2);
                    return 1;
                }
                b(1);
                return -1;
            }
        } else {
            if (i4 == 1) {
                return -1;
            }
            if (i4 == 3) {
                return 0;
            }
        }
        return 1;
    }
}
