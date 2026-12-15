package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ch1 {
    public final Executor a;
    public final ac5 b;
    public final byte[] c;
    public final File d;
    public final String e;
    public boolean f = false;
    public dh1[] g;
    public byte[] h;

    public ch1(AssetManager assetManager, Executor executor, ac5 ac5Var, String str, File file) {
        byte[] bArr;
        this.a = executor;
        this.b = ac5Var;
        this.e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 24:
                case 25:
                    bArr = e74.f;
                    break;
                case 26:
                    bArr = e74.e;
                    break;
                case 27:
                    bArr = e74.d;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = e74.c;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = e74.b;
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.b.f();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        this.a.execute(new th(this, i, serializable, 3));
    }
}
