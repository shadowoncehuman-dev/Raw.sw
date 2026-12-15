package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.view.Surface;
import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import io.sentry.android.replay.util.j;
import io.sentry.android.replay.util.l;
import io.sentry.android.replay.video.a;
import io.sentry.android.replay.video.b;
import io.sentry.android.replay.video.c;
import io.sentry.r5;
import io.sentry.r6;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.concurrent.Semaphore;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l85 {
    public final Object a;
    public final Object b;
    public final Lazy c;
    public final Object d;
    public final Lazy e;
    public final Object f;
    public final Object g;
    public Object h;

    public l85(j85 j85Var) {
        this.a = j85Var;
        final int i = 0;
        this.b = new z47(new pj2(this) { // from class: k85
            public final /* synthetic */ l85 y;

            {
                this.y = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Object invoke() {
                int i2 = i;
                l85 l85Var = this.y;
                switch (i2) {
                    case 0:
                        j85 j85Var2 = (j85) l85Var.a;
                        String str = j85Var2.i;
                        m85 m85Var = j85Var2.a;
                        wo4 wo4Var = j85Var2.b;
                        vo4 vo4Var = j85Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new r50(vo4Var, new m85(m71.a), wo4Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new r50(vo4Var, m85Var, wo4Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new d04(j85Var2.j, wo4.s());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new wn1();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new vn1();
                                }
                                break;
                        }
                        return new r50(vo4Var, m85Var, wo4Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var3 = (j85) l85Var.a;
                            Object objNewInstance = constructor.newInstance(j85Var3.d, j85Var3.e, j85Var3.f);
                            objNewInstance.getClass();
                            return (qa4) objNewInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        j85 j85Var4 = (j85) l85Var.a;
                        return new j18(j85Var4.d, j85Var4.c);
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var5 = (j85) l85Var.a;
                            Object objNewInstance2 = constructor2.newInstance(j85Var5.d, j85Var5.e, j85Var5.f);
                            objNewInstance2.getClass();
                            return (qa4) objNewInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var6 = (j85) l85Var.a;
                            Object objNewInstance3 = constructor3.newInstance(j85Var6.d, j85Var6.e, j85Var6.f);
                            objNewInstance3.getClass();
                            return (qa4) objNewInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        return new s85((cm2) ((z47) l85Var.g).getValue());
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        j85 j85Var7 = (j85) l85Var.a;
                        vo4 vo4Var2 = j85Var7.d;
                        m85 m85Var2 = j85Var7.c;
                        kl4 kl4Var = new kl4(6);
                        vo4Var2.getClass();
                        q58.s(Boolean.valueOf(m85Var2.b > 0));
                        q58.s(Boolean.valueOf(m85Var2.c >= m85Var2.b));
                        new Semaphore(1);
                        return kl4Var;
                    default:
                        j85 j85Var8 = (j85) l85Var.a;
                        return new cm2(j85Var8.d, j85Var8.g, j85Var8.h);
                }
            }
        });
        final int i2 = 1;
        this.c = new z47(new pj2(this) { // from class: k85
            public final /* synthetic */ l85 y;

            {
                this.y = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Object invoke() {
                int i3 = i2;
                l85 l85Var = this.y;
                switch (i3) {
                    case 0:
                        j85 j85Var2 = (j85) l85Var.a;
                        String str = j85Var2.i;
                        m85 m85Var = j85Var2.a;
                        wo4 wo4Var = j85Var2.b;
                        vo4 vo4Var = j85Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new r50(vo4Var, new m85(m71.a), wo4Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new r50(vo4Var, m85Var, wo4Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new d04(j85Var2.j, wo4.s());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new wn1();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new vn1();
                                }
                                break;
                        }
                        return new r50(vo4Var, m85Var, wo4Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var3 = (j85) l85Var.a;
                            Object objNewInstance = constructor.newInstance(j85Var3.d, j85Var3.e, j85Var3.f);
                            objNewInstance.getClass();
                            return (qa4) objNewInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        j85 j85Var4 = (j85) l85Var.a;
                        return new j18(j85Var4.d, j85Var4.c);
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var5 = (j85) l85Var.a;
                            Object objNewInstance2 = constructor2.newInstance(j85Var5.d, j85Var5.e, j85Var5.f);
                            objNewInstance2.getClass();
                            return (qa4) objNewInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var6 = (j85) l85Var.a;
                            Object objNewInstance3 = constructor3.newInstance(j85Var6.d, j85Var6.e, j85Var6.f);
                            objNewInstance3.getClass();
                            return (qa4) objNewInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        return new s85((cm2) ((z47) l85Var.g).getValue());
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        j85 j85Var7 = (j85) l85Var.a;
                        vo4 vo4Var2 = j85Var7.d;
                        m85 m85Var2 = j85Var7.c;
                        kl4 kl4Var = new kl4(6);
                        vo4Var2.getClass();
                        q58.s(Boolean.valueOf(m85Var2.b > 0));
                        q58.s(Boolean.valueOf(m85Var2.c >= m85Var2.b));
                        new Semaphore(1);
                        return kl4Var;
                    default:
                        j85 j85Var8 = (j85) l85Var.a;
                        return new cm2(j85Var8.d, j85Var8.g, j85Var8.h);
                }
            }
        });
        final int i3 = 2;
        new z47(new pj2(this) { // from class: k85
            public final /* synthetic */ l85 y;

            {
                this.y = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Object invoke() {
                int i4 = i3;
                l85 l85Var = this.y;
                switch (i4) {
                    case 0:
                        j85 j85Var2 = (j85) l85Var.a;
                        String str = j85Var2.i;
                        m85 m85Var = j85Var2.a;
                        wo4 wo4Var = j85Var2.b;
                        vo4 vo4Var = j85Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new r50(vo4Var, new m85(m71.a), wo4Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new r50(vo4Var, m85Var, wo4Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new d04(j85Var2.j, wo4.s());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new wn1();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new vn1();
                                }
                                break;
                        }
                        return new r50(vo4Var, m85Var, wo4Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var3 = (j85) l85Var.a;
                            Object objNewInstance = constructor.newInstance(j85Var3.d, j85Var3.e, j85Var3.f);
                            objNewInstance.getClass();
                            return (qa4) objNewInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        j85 j85Var4 = (j85) l85Var.a;
                        return new j18(j85Var4.d, j85Var4.c);
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var5 = (j85) l85Var.a;
                            Object objNewInstance2 = constructor2.newInstance(j85Var5.d, j85Var5.e, j85Var5.f);
                            objNewInstance2.getClass();
                            return (qa4) objNewInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var6 = (j85) l85Var.a;
                            Object objNewInstance3 = constructor3.newInstance(j85Var6.d, j85Var6.e, j85Var6.f);
                            objNewInstance3.getClass();
                            return (qa4) objNewInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        return new s85((cm2) ((z47) l85Var.g).getValue());
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        j85 j85Var7 = (j85) l85Var.a;
                        vo4 vo4Var2 = j85Var7.d;
                        m85 m85Var2 = j85Var7.c;
                        kl4 kl4Var = new kl4(6);
                        vo4Var2.getClass();
                        q58.s(Boolean.valueOf(m85Var2.b > 0));
                        q58.s(Boolean.valueOf(m85Var2.c >= m85Var2.b));
                        new Semaphore(1);
                        return kl4Var;
                    default:
                        j85 j85Var8 = (j85) l85Var.a;
                        return new cm2(j85Var8.d, j85Var8.g, j85Var8.h);
                }
            }
        });
        final int i4 = 3;
        this.d = new z47(new pj2(this) { // from class: k85
            public final /* synthetic */ l85 y;

            {
                this.y = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Object invoke() {
                int i5 = i4;
                l85 l85Var = this.y;
                switch (i5) {
                    case 0:
                        j85 j85Var2 = (j85) l85Var.a;
                        String str = j85Var2.i;
                        m85 m85Var = j85Var2.a;
                        wo4 wo4Var = j85Var2.b;
                        vo4 vo4Var = j85Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new r50(vo4Var, new m85(m71.a), wo4Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new r50(vo4Var, m85Var, wo4Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new d04(j85Var2.j, wo4.s());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new wn1();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new vn1();
                                }
                                break;
                        }
                        return new r50(vo4Var, m85Var, wo4Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var3 = (j85) l85Var.a;
                            Object objNewInstance = constructor.newInstance(j85Var3.d, j85Var3.e, j85Var3.f);
                            objNewInstance.getClass();
                            return (qa4) objNewInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        j85 j85Var4 = (j85) l85Var.a;
                        return new j18(j85Var4.d, j85Var4.c);
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var5 = (j85) l85Var.a;
                            Object objNewInstance2 = constructor2.newInstance(j85Var5.d, j85Var5.e, j85Var5.f);
                            objNewInstance2.getClass();
                            return (qa4) objNewInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var6 = (j85) l85Var.a;
                            Object objNewInstance3 = constructor3.newInstance(j85Var6.d, j85Var6.e, j85Var6.f);
                            objNewInstance3.getClass();
                            return (qa4) objNewInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        return new s85((cm2) ((z47) l85Var.g).getValue());
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        j85 j85Var7 = (j85) l85Var.a;
                        vo4 vo4Var2 = j85Var7.d;
                        m85 m85Var2 = j85Var7.c;
                        kl4 kl4Var = new kl4(6);
                        vo4Var2.getClass();
                        q58.s(Boolean.valueOf(m85Var2.b > 0));
                        q58.s(Boolean.valueOf(m85Var2.c >= m85Var2.b));
                        new Semaphore(1);
                        return kl4Var;
                    default:
                        j85 j85Var8 = (j85) l85Var.a;
                        return new cm2(j85Var8.d, j85Var8.g, j85Var8.h);
                }
            }
        });
        final int i5 = 4;
        this.e = new z47(new pj2(this) { // from class: k85
            public final /* synthetic */ l85 y;

            {
                this.y = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Object invoke() {
                int i6 = i5;
                l85 l85Var = this.y;
                switch (i6) {
                    case 0:
                        j85 j85Var2 = (j85) l85Var.a;
                        String str = j85Var2.i;
                        m85 m85Var = j85Var2.a;
                        wo4 wo4Var = j85Var2.b;
                        vo4 vo4Var = j85Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new r50(vo4Var, new m85(m71.a), wo4Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new r50(vo4Var, m85Var, wo4Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new d04(j85Var2.j, wo4.s());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new wn1();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new vn1();
                                }
                                break;
                        }
                        return new r50(vo4Var, m85Var, wo4Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var3 = (j85) l85Var.a;
                            Object objNewInstance = constructor.newInstance(j85Var3.d, j85Var3.e, j85Var3.f);
                            objNewInstance.getClass();
                            return (qa4) objNewInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        j85 j85Var4 = (j85) l85Var.a;
                        return new j18(j85Var4.d, j85Var4.c);
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var5 = (j85) l85Var.a;
                            Object objNewInstance2 = constructor2.newInstance(j85Var5.d, j85Var5.e, j85Var5.f);
                            objNewInstance2.getClass();
                            return (qa4) objNewInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var6 = (j85) l85Var.a;
                            Object objNewInstance3 = constructor3.newInstance(j85Var6.d, j85Var6.e, j85Var6.f);
                            objNewInstance3.getClass();
                            return (qa4) objNewInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        return new s85((cm2) ((z47) l85Var.g).getValue());
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        j85 j85Var7 = (j85) l85Var.a;
                        vo4 vo4Var2 = j85Var7.d;
                        m85 m85Var2 = j85Var7.c;
                        kl4 kl4Var = new kl4(6);
                        vo4Var2.getClass();
                        q58.s(Boolean.valueOf(m85Var2.b > 0));
                        q58.s(Boolean.valueOf(m85Var2.c >= m85Var2.b));
                        new Semaphore(1);
                        return kl4Var;
                    default:
                        j85 j85Var8 = (j85) l85Var.a;
                        return new cm2(j85Var8.d, j85Var8.g, j85Var8.h);
                }
            }
        });
        final int i6 = 5;
        this.f = new z47(new pj2(this) { // from class: k85
            public final /* synthetic */ l85 y;

            {
                this.y = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Object invoke() {
                int i7 = i6;
                l85 l85Var = this.y;
                switch (i7) {
                    case 0:
                        j85 j85Var2 = (j85) l85Var.a;
                        String str = j85Var2.i;
                        m85 m85Var = j85Var2.a;
                        wo4 wo4Var = j85Var2.b;
                        vo4 vo4Var = j85Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new r50(vo4Var, new m85(m71.a), wo4Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new r50(vo4Var, m85Var, wo4Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new d04(j85Var2.j, wo4.s());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new wn1();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new vn1();
                                }
                                break;
                        }
                        return new r50(vo4Var, m85Var, wo4Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var3 = (j85) l85Var.a;
                            Object objNewInstance = constructor.newInstance(j85Var3.d, j85Var3.e, j85Var3.f);
                            objNewInstance.getClass();
                            return (qa4) objNewInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        j85 j85Var4 = (j85) l85Var.a;
                        return new j18(j85Var4.d, j85Var4.c);
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var5 = (j85) l85Var.a;
                            Object objNewInstance2 = constructor2.newInstance(j85Var5.d, j85Var5.e, j85Var5.f);
                            objNewInstance2.getClass();
                            return (qa4) objNewInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var6 = (j85) l85Var.a;
                            Object objNewInstance3 = constructor3.newInstance(j85Var6.d, j85Var6.e, j85Var6.f);
                            objNewInstance3.getClass();
                            return (qa4) objNewInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        return new s85((cm2) ((z47) l85Var.g).getValue());
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        j85 j85Var7 = (j85) l85Var.a;
                        vo4 vo4Var2 = j85Var7.d;
                        m85 m85Var2 = j85Var7.c;
                        kl4 kl4Var = new kl4(6);
                        vo4Var2.getClass();
                        q58.s(Boolean.valueOf(m85Var2.b > 0));
                        q58.s(Boolean.valueOf(m85Var2.c >= m85Var2.b));
                        new Semaphore(1);
                        return kl4Var;
                    default:
                        j85 j85Var8 = (j85) l85Var.a;
                        return new cm2(j85Var8.d, j85Var8.g, j85Var8.h);
                }
            }
        });
        final int i7 = 6;
        new z47(new pj2(this) { // from class: k85
            public final /* synthetic */ l85 y;

            {
                this.y = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Object invoke() {
                int i8 = i7;
                l85 l85Var = this.y;
                switch (i8) {
                    case 0:
                        j85 j85Var2 = (j85) l85Var.a;
                        String str = j85Var2.i;
                        m85 m85Var = j85Var2.a;
                        wo4 wo4Var = j85Var2.b;
                        vo4 vo4Var = j85Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new r50(vo4Var, new m85(m71.a), wo4Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new r50(vo4Var, m85Var, wo4Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new d04(j85Var2.j, wo4.s());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new wn1();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new vn1();
                                }
                                break;
                        }
                        return new r50(vo4Var, m85Var, wo4Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var3 = (j85) l85Var.a;
                            Object objNewInstance = constructor.newInstance(j85Var3.d, j85Var3.e, j85Var3.f);
                            objNewInstance.getClass();
                            return (qa4) objNewInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        j85 j85Var4 = (j85) l85Var.a;
                        return new j18(j85Var4.d, j85Var4.c);
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var5 = (j85) l85Var.a;
                            Object objNewInstance2 = constructor2.newInstance(j85Var5.d, j85Var5.e, j85Var5.f);
                            objNewInstance2.getClass();
                            return (qa4) objNewInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var6 = (j85) l85Var.a;
                            Object objNewInstance3 = constructor3.newInstance(j85Var6.d, j85Var6.e, j85Var6.f);
                            objNewInstance3.getClass();
                            return (qa4) objNewInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        return new s85((cm2) ((z47) l85Var.g).getValue());
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        j85 j85Var7 = (j85) l85Var.a;
                        vo4 vo4Var2 = j85Var7.d;
                        m85 m85Var2 = j85Var7.c;
                        kl4 kl4Var = new kl4(6);
                        vo4Var2.getClass();
                        q58.s(Boolean.valueOf(m85Var2.b > 0));
                        q58.s(Boolean.valueOf(m85Var2.c >= m85Var2.b));
                        new Semaphore(1);
                        return kl4Var;
                    default:
                        j85 j85Var8 = (j85) l85Var.a;
                        return new cm2(j85Var8.d, j85Var8.g, j85Var8.h);
                }
            }
        });
        final int i8 = 7;
        this.g = new z47(new pj2(this) { // from class: k85
            public final /* synthetic */ l85 y;

            {
                this.y = this;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public final Object invoke() {
                int i9 = i8;
                l85 l85Var = this.y;
                switch (i9) {
                    case 0:
                        j85 j85Var2 = (j85) l85Var.a;
                        String str = j85Var2.i;
                        m85 m85Var = j85Var2.a;
                        wo4 wo4Var = j85Var2.b;
                        vo4 vo4Var = j85Var2.d;
                        switch (str.hashCode()) {
                            case -1868884870:
                                if (str.equals("legacy_default_params")) {
                                    return new r50(vo4Var, new m85(m71.a), wo4Var);
                                }
                                break;
                            case -1106578487:
                                if (str.equals("legacy")) {
                                    return new r50(vo4Var, m85Var, wo4Var);
                                }
                                break;
                            case -404562712:
                                if (str.equals("experimental")) {
                                    return new d04(j85Var2.j, wo4.s());
                                }
                                break;
                            case -402149703:
                                if (str.equals("dummy_with_tracking")) {
                                    return new wn1();
                                }
                                break;
                            case 95945896:
                                if (str.equals("dummy")) {
                                    return new vn1();
                                }
                                break;
                        }
                        return new r50(vo4Var, m85Var, wo4Var);
                    case 1:
                        try {
                            Constructor constructor = BufferMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var3 = (j85) l85Var.a;
                            Object objNewInstance = constructor.newInstance(j85Var3.d, j85Var3.e, j85Var3.f);
                            objNewInstance.getClass();
                            return (qa4) objNewInstance;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                            return null;
                        }
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        j85 j85Var4 = (j85) l85Var.a;
                        return new j18(j85Var4.d, j85Var4.c);
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        try {
                            Constructor constructor2 = NativeMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var5 = (j85) l85Var.a;
                            Object objNewInstance2 = constructor2.newInstance(j85Var5.d, j85Var5.e, j85Var5.f);
                            objNewInstance2.getClass();
                            return (qa4) objNewInstance2;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused2) {
                            return null;
                        }
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                        try {
                            Constructor constructor3 = AshmemMemoryChunkPool.class.getConstructor(cb4.class, m85.class, n85.class);
                            j85 j85Var6 = (j85) l85Var.a;
                            Object objNewInstance3 = constructor3.newInstance(j85Var6.d, j85Var6.e, j85Var6.f);
                            objNewInstance3.getClass();
                            return (qa4) objNewInstance3;
                        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused3) {
                            return null;
                        }
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                        return new s85((cm2) ((z47) l85Var.g).getValue());
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        j85 j85Var7 = (j85) l85Var.a;
                        vo4 vo4Var2 = j85Var7.d;
                        m85 m85Var2 = j85Var7.c;
                        kl4 kl4Var = new kl4(6);
                        vo4Var2.getClass();
                        q58.s(Boolean.valueOf(m85Var2.b > 0));
                        q58.s(Boolean.valueOf(m85Var2.c >= m85Var2.b));
                        new Semaphore(1);
                        return kl4Var;
                    default:
                        j85 j85Var8 = (j85) l85Var.a;
                        return new cm2(j85Var8.d, j85Var8.g, j85Var8.h);
                }
            }
        });
    }

    public void a(boolean z) {
        ByteBuffer byteBuffer;
        b bVar = (b) this.g;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) this.f;
        MediaCodec mediaCodec = (MediaCodec) this.d;
        r6 r6Var = (r6) this.a;
        if (r6Var.getSessionReplay().o) {
            r6Var.getLogger().t(r5.DEBUG, "[Encoder]: drainCodec(" + z + ')', new Object[0]);
        }
        if (z) {
            if (r6Var.getSessionReplay().o) {
                r6Var.getLogger().t(r5.DEBUG, "[Encoder]: sending EOS to encoder", new Object[0]);
            }
            mediaCodec.signalEndOfInputStream();
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        int i = 0;
        do {
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 100000L);
            if (iDequeueOutputBuffer != -1) {
                if (iDequeueOutputBuffer == -3) {
                    outputBuffers = mediaCodec.getOutputBuffers();
                } else if (iDequeueOutputBuffer == -2) {
                    if (bVar.c) {
                        of7.n("format changed twice");
                        return;
                    }
                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                    outputFormat.getClass();
                    if (r6Var.getSessionReplay().o) {
                        r6Var.getLogger().t(r5.DEBUG, "[Encoder]: encoder output format changed: " + outputFormat, new Object[0]);
                    }
                    MediaMuxer mediaMuxer = bVar.b;
                    bVar.d = mediaMuxer.addTrack(outputFormat);
                    mediaMuxer.start();
                    bVar.c = true;
                } else if (iDequeueOutputBuffer < 0) {
                    if (r6Var.getSessionReplay().o) {
                        r6Var.getLogger().t(r5.DEBUG, pa3.g(iDequeueOutputBuffer, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: "), new Object[0]);
                    }
                    i++;
                } else {
                    if (outputBuffers == null || (byteBuffer = outputBuffers[iDequeueOutputBuffer]) == null) {
                        of7.n(bv0.g("encoderOutputBuffer ", iDequeueOutputBuffer, " was null"));
                        return;
                    }
                    if ((bufferInfo.flags & 2) != 0) {
                        if (r6Var.getSessionReplay().o) {
                            r6Var.getLogger().t(r5.DEBUG, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG", new Object[0]);
                        }
                        bufferInfo.size = 0;
                    }
                    if (bufferInfo.size != 0) {
                        if (!bVar.c) {
                            of7.n("muxer hasn't started");
                            return;
                        }
                        long j = bVar.a;
                        int i2 = bVar.e;
                        bVar.e = i2 + 1;
                        long j2 = j * ((long) i2);
                        bVar.f = j2;
                        bufferInfo.presentationTimeUs = j2;
                        bVar.b.writeSampleData(bVar.d, byteBuffer, bufferInfo);
                        if (r6Var.getSessionReplay().o) {
                            r6Var.getLogger().t(r5.DEBUG, dr0.l(new StringBuilder("[Encoder]: sent "), bufferInfo.size, " bytes to muxer"), new Object[0]);
                        }
                    }
                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    if ((bufferInfo.flags & 4) != 0) {
                        if (r6Var.getSessionReplay().o) {
                            if (z) {
                                r6Var.getLogger().t(r5.DEBUG, "[Encoder]: end of stream reached", new Object[0]);
                                return;
                            } else {
                                r6Var.getLogger().t(r5.DEBUG, "[Encoder]: reached end of stream unexpectedly", new Object[0]);
                                return;
                            }
                        }
                        return;
                    }
                }
                i = 0;
            } else {
                if (!z) {
                    return;
                }
                i++;
                if (r6Var.getSessionReplay().o) {
                    r6Var.getLogger().t(r5.DEBUG, "[Encoder]: no output available, spinning to await EOS", new Object[0]);
                }
            }
        } while (i < 10);
        r6Var.getLogger().t(r5.WARNING, bv0.g("[Encoder]: encoder made no progress for ", i, " iterations, dropping the remaining frames"), new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d */
    /* JADX WARN: Code duplicated, block: B:15:0x003f */
    /* JADX WARN: Code duplicated, block: B:17:0x0045 */
    public void b(Bitmap bitmap) {
        Surface surface;
        Canvas canvasLockCanvas;
        String str = Build.MANUFACTURER;
        str.getClass();
        if (m17.j0(str, "xiaomi", true) || m17.j0(str, "motorola", true)) {
            surface = (Surface) this.h;
            if (surface != null) {
                canvasLockCanvas = surface.lockCanvas(null);
            } else {
                canvasLockCanvas = null;
            }
        } else {
            j jVar = j.SOC_MANUFACTURER;
            if (l.a(jVar).equalsIgnoreCase("spreadtrum") || l.a(jVar).equalsIgnoreCase("unisoc")) {
                surface = (Surface) this.h;
                if (surface != null) {
                    canvasLockCanvas = surface.lockCanvas(null);
                } else {
                    canvasLockCanvas = null;
                }
            } else {
                Surface surface2 = (Surface) this.h;
                if (surface2 != null) {
                    canvasLockCanvas = surface2.lockHardwareCanvas();
                } else {
                    canvasLockCanvas = null;
                }
            }
        }
        if (canvasLockCanvas != null) {
            canvasLockCanvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        Surface surface3 = (Surface) this.h;
        if (surface3 != null) {
            surface3.unlockCanvasAndPost(canvasLockCanvas);
        }
        a(false);
    }

    public w10 c() {
        return (w10) ((z47) this.b).getValue();
    }

    public be1 d(int i) {
        qa4 qa4Var;
        be1 be1Var = (be1) this.h;
        if (be1Var != null) {
            return be1Var;
        }
        if (i == 0) {
            qa4Var = (qa4) ((z47) this.d).getValue();
        } else if (i == 1) {
            qa4Var = (qa4) ((z47) this.c).getValue();
        } else {
            if (i != 2) {
                p70.s("Invalid MemoryChunkType");
                return null;
            }
            qa4Var = (qa4) ((z47) this.e).getValue();
        }
        if (qa4Var == null) {
            p70.q(pa3.g(i, "failed to get pool for chunk type: "));
            return null;
        }
        be1 be1Var2 = new be1(qa4Var, (s85) ((z47) this.f).getValue());
        this.h = be1Var2;
        return be1Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public void e() {
        b logger = (b) this.g;
        String str = "Failed to release Surface";
        String str2 = "Failed to release MediaCodec";
        MediaCodec mediaCodec = (MediaCodec) this.d;
        r6 r6Var = (r6) this.a;
        try {
            a(true);
            mediaCodec.stop();
        } catch (RuntimeException e) {
            r6Var.getLogger().m(r5.DEBUG, "Failed to properly release video encoder", e);
        } finally {
            try {
                mediaCodec.release();
            } catch (RuntimeException e2) {
                r6Var.getLogger().m(r5.DEBUG, str2, e2);
            }
            try {
                Surface surface = (Surface) this.h;
                if (surface != null) {
                    surface.release();
                }
            } catch (RuntimeException e3) {
                r6Var.getLogger().m(r5.DEBUG, str, e3);
            }
            try {
                logger.a();
            } catch (RuntimeException e4) {
                r6Var.getLogger().m(r5.DEBUG, "Failed to release MediaMuxer", e4);
            }
        }
    }

    public l85(r6 r6Var, a aVar) throws IOException {
        MediaCodec mediaCodecCreateEncoderByType;
        r6Var.getClass();
        this.a = r6Var;
        this.b = aVar;
        c cVar = c.x;
        fq3 fq3Var = fq3.z;
        Lazy lazyA = ej2.A(fq3Var, cVar);
        this.c = lazyA;
        if (((Boolean) lazyA.getValue()).booleanValue()) {
            mediaCodecCreateEncoderByType = MediaCodec.createByCodecName("c2.android.avc.encoder");
        } else {
            mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(aVar.f);
        }
        mediaCodecCreateEncoderByType.getClass();
        this.d = mediaCodecCreateEncoderByType;
        this.e = ej2.A(fq3Var, new h52(7, this));
        this.f = new MediaCodec.BufferInfo();
        String absolutePath = aVar.a.getAbsolutePath();
        absolutePath.getClass();
        this.g = new b(absolutePath, aVar.d);
    }
}
