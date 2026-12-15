package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class t73 {
    public static final int[] a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 4, 0, 0, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8, 12, 16, 12, 12, 20, 12, 16, 24, 28, 12, 12, 32, 12, 36, 12, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 32, 32, 24, 40, 28, 12, 12, 48, 52, 52, 52, 48, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 48, 52, 52, 52, 52, 52, 24, 12, 28, 12, 12, 12, 56, 60, 60, 60, 56, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 56, 60, 60, 60, 60, 60, 24, 12, 28, 12, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 2, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 0, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 
    40, 40, 40, 40, 40, 40, 40, 40, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 56, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 10, 10, 10, 10, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 18, 18, 18, 18, 19, 19, 19, 19, 20, 20, 20, 20, 21, 21, 21, 21, 22, 22, 22, 22, 23, 23, 23, 23, 24, 24, 24, 24, 25, 25, 25, 25, 26, 26, 26, 26, 27, 27, 27, 27, 28, 28, 28, 28, 29, 29, 29, 29, 30, 30, 30, 30, 31, 31, 31, 31, 32, 32, 32, 32, 33, 33, 33, 33, 34, 34, 34, 34, 35, 35, 35, 35, 36, 36, 36, 36, 37, 37, 37, 37, 38, 38, 38, 38, 39, 39, 39, 39, 40, 40, 40, 40, 41, 41, 41, 41, 42, 42, 42, 42, 43, 43, 43, 43, 44, 44, 44, 44, 45, 45, 45, 45, 46, 46, 46, 46, 47, 47, 47, 47, 48, 48, 48, 48, 49, 49, 49, 49, 50, 50, 50, 50, 51, 51, 51, 51, 52, 52, 52, 52, 53, 53, 53, 53, 54, 54, 54, 54, 55, 55, 55, 55, 56, 56, 56, 56, 57, 57, 57, 57, 58, 58, 58, 58, 59, 59, 59, 59, 60, 60, 60, 60, 61, 61, 61, 61, 62, 62, 62, 62, 63, 63, 63, 63, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static final int[] b = {1024, 1536, 1280, 1536, 0, 256, 768, 512};
    public static final de4 c = new de4(3);

    public static qd4 E(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            c82.l("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    qd4 qd4Var = new qd4();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    ((j14) qd4Var).A = byteBufferDuplicate;
                    ((j14) qd4Var).x = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    ((j14) qd4Var).y = i6;
                    ((j14) qd4Var).z = ((ByteBuffer) ((j14) qd4Var).A).getShort(i6);
                    return qd4Var;
                }
            }
        }
        c82.l("Cannot read metadata.");
        return null;
    }

    public static void F() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e */
    public static final vn3 G(vn3 vn3Var, ArrayList arrayList) {
        xy6 xy6Var;
        vn3Var.z().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            xg7 xg7Var = (xg7) it.next();
            xg7Var.getClass();
            vn3 vn3Var2 = xg7Var.c;
            vn3 vn3Var3 = xg7Var.b;
            ai7 ai7Var = xg7Var.a;
            xn3.a.b(vn3Var3, vn3Var2);
            if (d(vn3Var3, vn3Var2)) {
                xy6Var = new xy6(vn3Var3);
            } else {
                fs7 fs7VarC = ai7Var.C();
                fs7 fs7Var = fs7.A;
                if (fs7VarC == fs7Var) {
                    xy6Var = new xy6(vn3Var3);
                } else {
                    boolean zF = gn3.F(vn3Var3);
                    fs7 fs7Var2 = fs7.B;
                    fs7 fs7Var3 = fs7.z;
                    if (zF && ai7Var.C() != fs7Var) {
                        if (fs7Var2 == ai7Var.C()) {
                            fs7Var2 = fs7Var3;
                        }
                        xy6Var = new xy6(vn3Var2, fs7Var2);
                    } else {
                        if (vn3Var2 == null) {
                            gn3.a(140);
                            throw null;
                        }
                        if (gn3.y(vn3Var2) && vn3Var2.N()) {
                            if (fs7Var == ai7Var.C()) {
                                fs7Var = fs7Var3;
                            }
                            xy6Var = new xy6(vn3Var3, fs7Var);
                        } else {
                            if (fs7Var2 == ai7Var.C()) {
                                fs7Var2 = fs7Var3;
                            }
                            xy6Var = new xy6(vn3Var2, fs7Var2);
                        }
                    }
                }
            }
            arrayList2.add(xy6Var);
        }
        return bj2.t(vn3Var, arrayList2, null, 6);
    }

    public static void H(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static boolean I(q81 q81Var, boolean z) {
        int i;
        y05 y05Var = new y05(16);
        boolean z2 = true;
        while (true) {
            y05Var.K(8);
            if (!q81Var.h(y05Var.a, 0, 8, true)) {
                break;
            }
            long jC = y05Var.C();
            int iM = y05Var.m();
            if (jC != 1) {
                i = 8;
            } else {
                if (!q81Var.h(y05Var.a, 8, 8, true)) {
                    break;
                }
                jC = y05Var.G();
                i = 16;
            }
            long j = i;
            if (jC < j) {
                break;
            }
            int i2 = (int) (jC - j);
            if (z2) {
                if (iM != 1718909296 || i2 < 8) {
                    break;
                }
                y05Var.K(4);
                q81Var.h(y05Var.a, 0, 4, false);
                if (y05Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    return true;
                }
                q81Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (iM == 1836086884) {
                    return true;
                }
                if (i2 != 0) {
                    q81Var.a(i2, false);
                }
            }
        }
        return false;
    }

    public static void J(String str) {
        rl7 rl7Var = new rl7(dr0.j("lateinit property ", str, " has not been initialized"));
        H(rl7Var, t73.class.getName());
        throw rl7Var;
    }

    public static final Bitmap K(Drawable drawable, int i, int i2) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (i == bitmapDrawable.getBitmap().getWidth() && i2 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), i, i2, true);
            }
            p70.s("bitmap is null");
            return null;
        }
        Rect bounds = drawable.getBounds();
        int i3 = bounds.left;
        int i4 = bounds.top;
        int i5 = bounds.right;
        int i6 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i3, i4, i5, i6);
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap L(Drawable drawable, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = drawable.getIntrinsicWidth();
        }
        if ((i3 & 2) != 0) {
            i2 = drawable.getIntrinsicHeight();
        }
        return K(drawable, i, i2);
    }

    public static final ll7 M(rt0 rt0Var, fv0 fv0Var, Object obj) {
        ll7 ll7Var = null;
        if ((rt0Var instanceof pv0) && fv0Var.get(g66.z) != null) {
            pv0 callerFrame = (pv0) rt0Var;
            while (!(callerFrame instanceof uj1) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof ll7) {
                    ll7Var = (ll7) callerFrame;
                    break;
                }
            }
            if (ll7Var != null) {
                ll7Var.l0(fv0Var, obj);
            }
        }
        return ll7Var;
    }

    public static void N(File file, u72 u72Var) {
        u72Var.e(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    N(file2, u72Var);
                } else {
                    u72Var.d(file2);
                }
            }
        }
        u72Var.f(file);
    }

    public static final Object O(rt0 rt0Var, e66 e66Var, Function1 function1) {
        c01 c01Var = new c01(function1, null);
        ae7 ae7Var = (ae7) rt0Var.getContext().get(ae7.y);
        hv0 hv0Var = ae7Var != null ? ae7Var.x : null;
        if (hv0Var != null) {
            return qj8.F(hv0Var, c01Var, rt0Var);
        }
        xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
        xc0Var.u();
        try {
            tj6 tj6Var = e66Var.d;
            if (tj6Var != null) {
                tj6Var.execute(new cr0(xc0Var, e66Var, c01Var, 8));
                return xc0Var.s();
            }
            J("internalTransactionExecutor");
            throw null;
        } catch (RejectedExecutionException e) {
            xc0Var.n(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x018c */
    /* JADX WARN: Code duplicated, block: B:114:0x019b */
    /* JADX WARN: Code duplicated, block: B:115:0x019d */
    /* JADX WARN: Code duplicated, block: B:122:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:132:0x01d6 */
    /* JADX WARN: Code duplicated, block: B:141:0x01e7 */
    /* JADX WARN: Code duplicated, block: B:152:0x0204 */
    /* JADX WARN: Code duplicated, block: B:156:0x020c */
    /* JADX WARN: Code duplicated, block: B:157:0x0210 */
    /* JADX WARN: Code duplicated, block: B:166:0x0230 */
    /* JADX WARN: Code duplicated, block: B:169:0x023a */
    /* JADX WARN: Code duplicated, block: B:235:0x02bf */
    /* JADX WARN: Code duplicated, block: B:239:0x02c9 */
    /* JADX WARN: Code duplicated, block: B:246:0x02d7 */
    /* JADX WARN: Code duplicated, block: B:266:0x022a */
    /* JADX WARN: Code duplicated, block: B:272:0x0105 */
    /* JADX WARN: Code duplicated, block: B:280:0x0168 */
    /* JADX WARN: Code duplicated, block: B:296:0x0214 */
    /* JADX WARN: Code duplicated, block: B:297:0x01c5 */
    /* JADX WARN: Code duplicated, block: B:300:0x023f */
    /* JADX WARN: Code duplicated, block: B:37:0x00dd */
    /* JADX WARN: Code duplicated, block: B:55:0x010f */
    /* JADX WARN: Code duplicated, block: B:66:0x0129 */
    /* JADX WARN: Code duplicated, block: B:96:0x0174 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v27, types: [int] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v17 */
    public static void P(Context context, Executor executor, ac5 ac5Var, boolean z) {
        boolean z2;
        ?? A;
        dh1[] dh1VarArrN;
        dh1[] dh1VarArr;
        ac5 ac5Var2;
        dh1[] dh1VarArr2;
        byte[] bArr;
        ?? r7;
        byte[] bArr2;
        IOException e;
        FileNotFoundException e2;
        ?? r8;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        Throwable th2;
        FileOutputStream fileOutputStream;
        Throwable th3;
        Throwable th4;
        FileChannel channel;
        Throwable th5;
        FileLock fileLockTryLock;
        Throwable th6;
        byte[] bArr3;
        int i;
        ?? r9;
        boolean z4;
        ?? byteArrayOutputStream;
        ?? r10;
        ch1 ch1Var;
        ?? r11;
        FileInputStream fileInputStreamA;
        ?? r12;
        ?? r13;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j == packageInfo.lastUpdateTime;
                            if (z5) {
                                ac5Var.g(2, null);
                            }
                        } catch (Throwable th7) {
                            try {
                                dataInputStream.close();
                                throw th7;
                            } catch (Throwable th8) {
                                th7.addSuppressed(th8);
                                throw th7;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    dc5.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            byte[] bArr4 = j93.f;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            ch1 ch1Var2 = new ch1(assets, executor, ac5Var, name, file2);
            byte[] bArr5 = ch1Var2.c;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            ch1Var2.f = true;
                            try {
                                A = ch1Var2.a(assets, "dexopt/baseline.prof");
                            } catch (FileNotFoundException e3) {
                                ac5Var.g(6, e3);
                                A = 0;
                            } catch (IOException e4) {
                                ac5Var.g(7, e4);
                                A = 0;
                            }
                            try {
                                if (A != 0) {
                                    try {
                                        try {
                                            if (Arrays.equals(bArr4, eo7.y(A, 4))) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            dh1VarArrN = j93.N(A, eo7.y(A, 4), ch1Var2.e);
                                            try {
                                                A.close();
                                            } catch (IOException e5) {
                                                ac5Var.g(7, e5);
                                            }
                                            ch1Var2.g = dh1VarArrN;
                                        } catch (IllegalStateException e6) {
                                            ac5Var.g(8, e6);
                                            try {
                                                A.close();
                                            } catch (IOException e7) {
                                                ac5Var.g(7, e7);
                                            }
                                            dh1VarArrN = null;
                                        }
                                    } catch (IOException e8) {
                                        ac5Var.g(7, e8);
                                        try {
                                            A.close();
                                        } catch (IOException e9) {
                                            ac5Var.g(7, e9);
                                        }
                                        dh1VarArrN = null;
                                    }
                                }
                                dh1VarArr = ch1Var2.g;
                                if (dh1VarArr != null) {
                                    try {
                                        A = "dexopt/baseline.profm";
                                        fileInputStreamA = ch1Var2.a(assets, "dexopt/baseline.profm");
                                        r11 = A;
                                        if (fileInputStreamA != null) {
                                            try {
                                                if (Arrays.equals(j93.g, eo7.y(fileInputStreamA, 4))) {
                                                    throw new IllegalStateException("Invalid magic");
                                                }
                                                byte[] bArrY = eo7.y(fileInputStreamA, 4);
                                                ch1Var2.g = j93.K(fileInputStreamA, bArrY, bArr5, dh1VarArr);
                                                fileInputStreamA.close();
                                                ch1Var = ch1Var2;
                                                A = bArrY;
                                            } catch (Throwable th9) {
                                                try {
                                                    fileInputStreamA.close();
                                                    throw th9;
                                                } catch (Throwable th10) {
                                                    th9.addSuppressed(th10);
                                                    throw th9;
                                                }
                                            }
                                        } else {
                                            if (fileInputStreamA != null) {
                                                fileInputStreamA.close();
                                                r11 = A;
                                            }
                                            ch1Var = null;
                                            A = r11;
                                        }
                                    } catch (FileNotFoundException e10) {
                                        ac5Var.g(9, e10);
                                        r11 = A;
                                        ch1Var = null;
                                        A = r11;
                                    } catch (IOException e11) {
                                        ac5Var.g(7, e11);
                                        r11 = A;
                                        ch1Var = null;
                                        A = r11;
                                    } catch (IllegalStateException e12) {
                                        ch1Var2.g = null;
                                        ac5Var.g(8, e12);
                                        r11 = A;
                                        ch1Var = null;
                                        A = r11;
                                    }
                                    if (ch1Var != null) {
                                        ch1Var2 = ch1Var;
                                    }
                                }
                                ac5Var2 = ch1Var2.b;
                                dh1VarArr2 = ch1Var2.g;
                                bArr = ch1Var2.c;
                                r7 = A;
                                r7 = A;
                                if (dh1VarArr2 != null) {
                                    byteArrayOutputStream = ch1Var2.f;
                                    if (byteArrayOutputStream != 0) {
                                        a66.m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        return;
                                    }
                                    try {
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            byteArrayOutputStream.write(bArr4);
                                            byteArrayOutputStream.write(bArr);
                                            if (j93.X(byteArrayOutputStream, bArr, dh1VarArr2)) {
                                                ch1Var2.h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                r10 = byteArrayOutputStream;
                                                ch1Var2.g = null;
                                                r7 = r10;
                                            } else {
                                                ac5Var2.g(5, null);
                                                ch1Var2.g = null;
                                                byteArrayOutputStream.close();
                                                r7 = byteArrayOutputStream;
                                            }
                                        } catch (Throwable th11) {
                                            try {
                                                byteArrayOutputStream.close();
                                                throw th11;
                                            } catch (Throwable th12) {
                                                th11.addSuppressed(th12);
                                                throw th11;
                                            }
                                        }
                                    } catch (IOException e13) {
                                        ac5Var2.g(7, e13);
                                        r10 = byteArrayOutputStream;
                                    } catch (IllegalStateException e14) {
                                        ac5Var2.g(8, e14);
                                        r10 = byteArrayOutputStream;
                                    }
                                }
                                bArr2 = ch1Var2.h;
                                if (bArr2 == null) {
                                    z3 = false;
                                    r9 = 1;
                                } else {
                                    try {
                                        if (ch1Var2.f) {
                                            a66.m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            return;
                                        }
                                        try {
                                            try {
                                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                                try {
                                                    try {
                                                        fileOutputStream = new FileOutputStream(ch1Var2.d);
                                                        try {
                                                            try {
                                                                channel = fileOutputStream.getChannel();
                                                                try {
                                                                    fileLockTryLock = channel.tryLock();
                                                                    try {
                                                                        try {
                                                                            if (fileLockTryLock != null) {
                                                                                try {
                                                                                    if (fileLockTryLock.isValid()) {
                                                                                        bArr3 = new byte[512];
                                                                                        while (true) {
                                                                                            i = byteArrayInputStream.read(bArr3);
                                                                                            if (i > 0) {
                                                                                                break;
                                                                                                break;
                                                                                            }
                                                                                            fileOutputStream.write(bArr3, 0, i);
                                                                                        }
                                                                                        r9 = 1;
                                                                                        ch1Var2.b(1, null);
                                                                                        fileLockTryLock.close();
                                                                                        channel.close();
                                                                                        fileOutputStream.close();
                                                                                        byteArrayInputStream.close();
                                                                                        ch1Var2.h = null;
                                                                                        ch1Var2.g = null;
                                                                                        z3 = true;
                                                                                    }
                                                                                } catch (Throwable th13) {
                                                                                    th6 = th13;
                                                                                    Throwable th14 = th6;
                                                                                    if (fileLockTryLock == null) {
                                                                                        throw th14;
                                                                                    }
                                                                                    try {
                                                                                        fileLockTryLock.close();
                                                                                        throw th14;
                                                                                    } catch (Throwable th15) {
                                                                                        th14.addSuppressed(th15);
                                                                                        throw th14;
                                                                                    }
                                                                                }
                                                                            }
                                                                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                        } catch (Throwable th16) {
                                                                            th5 = th16;
                                                                            Throwable th17 = th5;
                                                                            if (channel == null) {
                                                                                throw th17;
                                                                            }
                                                                            try {
                                                                                channel.close();
                                                                                throw th17;
                                                                            } catch (Throwable th18) {
                                                                                th17.addSuppressed(th18);
                                                                                throw th17;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th19) {
                                                                        th6 = th19;
                                                                    }
                                                                } catch (Throwable th20) {
                                                                    th5 = th20;
                                                                }
                                                            } catch (Throwable th21) {
                                                                th3 = th21;
                                                                th4 = th3;
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th4;
                                                                } catch (Throwable th22) {
                                                                    th4.addSuppressed(th22);
                                                                    throw th4;
                                                                }
                                                            }
                                                        } catch (Throwable th23) {
                                                            th3 = th23;
                                                            th4 = th3;
                                                            try {
                                                                fileOutputStream.close();
                                                                throw th4;
                                                            } catch (Throwable th24) {
                                                                th4.addSuppressed(th24);
                                                                throw th4;
                                                            }
                                                        }
                                                    } catch (Throwable th25) {
                                                        th = th25;
                                                        th2 = th;
                                                        try {
                                                            byteArrayInputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th26) {
                                                            th2.addSuppressed(th26);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th27) {
                                                    th = th27;
                                                    th2 = th;
                                                    try {
                                                        byteArrayInputStream.close();
                                                        throw th2;
                                                    } catch (Throwable th28) {
                                                        th2.addSuppressed(th28);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (FileNotFoundException e15) {
                                                e2 = e15;
                                                ch1Var2.b(6, e2);
                                                r8 = r7;
                                                ch1Var2.h = null;
                                                ch1Var2.g = null;
                                                z3 = false;
                                                r9 = r8;
                                            } catch (IOException e16) {
                                                e = e16;
                                                ch1Var2.b(7, e);
                                                r8 = r7;
                                                ch1Var2.h = null;
                                                ch1Var2.g = null;
                                                z3 = false;
                                                r9 = r8;
                                            }
                                        } catch (FileNotFoundException e17) {
                                            e2 = e17;
                                            r7 = 1;
                                            ch1Var2.b(6, e2);
                                            r8 = r7;
                                            ch1Var2.h = null;
                                            ch1Var2.g = null;
                                            z3 = false;
                                            r9 = r8;
                                        } catch (IOException e18) {
                                            e = e18;
                                            r7 = 1;
                                            ch1Var2.b(7, e);
                                            r8 = r7;
                                            ch1Var2.h = null;
                                            ch1Var2.g = null;
                                            z3 = false;
                                            r9 = r8;
                                        }
                                    } catch (Throwable th29) {
                                        ch1Var2.h = null;
                                        ch1Var2.g = null;
                                        throw th29;
                                    }
                                }
                                if (z3) {
                                    x(packageInfo, filesDir);
                                }
                                z4 = z3;
                                r12 = r9;
                            } catch (Throwable th30) {
                                try {
                                    A.close();
                                    throw th30;
                                } catch (IOException e19) {
                                    ac5Var.g(7, e19);
                                    throw th30;
                                }
                            }
                        } else {
                            ch1Var2.b(4, null);
                        }
                    } catch (IOException unused2) {
                        z2 = true;
                        ch1Var2.b(4, null);
                    }
                } else if (file2.canWrite()) {
                    ch1Var2.f = true;
                    try {
                        A = ch1Var2.a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e20) {
                        ac5Var.g(6, e20);
                        A = 0;
                    } catch (IOException e21) {
                        ac5Var.g(7, e21);
                        A = 0;
                    }
                    try {
                        if (A != 0) {
                            try {
                                try {
                                    if (Arrays.equals(bArr4, eo7.y(A, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    dh1VarArrN = j93.N(A, eo7.y(A, 4), ch1Var2.e);
                                    try {
                                        A.close();
                                    } catch (IOException e22) {
                                        ac5Var.g(7, e22);
                                    }
                                    ch1Var2.g = dh1VarArrN;
                                } catch (IllegalStateException e23) {
                                    ac5Var.g(8, e23);
                                    try {
                                        A.close();
                                    } catch (IOException e24) {
                                        ac5Var.g(7, e24);
                                    }
                                    dh1VarArrN = null;
                                }
                            } catch (IOException e25) {
                                ac5Var.g(7, e25);
                                try {
                                    A.close();
                                } catch (IOException e26) {
                                    ac5Var.g(7, e26);
                                }
                                dh1VarArrN = null;
                            }
                        }
                        dh1VarArr = ch1Var2.g;
                        if (dh1VarArr != null && ((A = Build.VERSION.SDK_INT) >= 31 || A == 24 || A == 25)) {
                            try {
                                A = "dexopt/baseline.profm";
                                fileInputStreamA = ch1Var2.a(assets, "dexopt/baseline.profm");
                                r11 = A;
                                if (fileInputStreamA != null) {
                                    try {
                                        if (Arrays.equals(j93.g, eo7.y(fileInputStreamA, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        byte[] bArrY2 = eo7.y(fileInputStreamA, 4);
                                        ch1Var2.g = j93.K(fileInputStreamA, bArrY2, bArr5, dh1VarArr);
                                        fileInputStreamA.close();
                                        ch1Var = ch1Var2;
                                        A = bArrY2;
                                    } catch (Throwable th31) {
                                        try {
                                            fileInputStreamA.close();
                                            throw th31;
                                        } catch (Throwable th110) {
                                            th31.addSuppressed(th110);
                                            throw th31;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamA != null) {
                                        fileInputStreamA.close();
                                        r11 = A;
                                    }
                                    ch1Var = null;
                                    A = r11;
                                }
                            } catch (FileNotFoundException e110) {
                                ac5Var.g(9, e110);
                                r11 = A;
                                ch1Var = null;
                                A = r11;
                            } catch (IOException e111) {
                                ac5Var.g(7, e111);
                                r11 = A;
                                ch1Var = null;
                                A = r11;
                            } catch (IllegalStateException e112) {
                                ch1Var2.g = null;
                                ac5Var.g(8, e112);
                                r11 = A;
                                ch1Var = null;
                                A = r11;
                            }
                            if (ch1Var != null) {
                                ch1Var2 = ch1Var;
                            }
                        }
                        ac5Var2 = ch1Var2.b;
                        dh1VarArr2 = ch1Var2.g;
                        bArr = ch1Var2.c;
                        r7 = A;
                        r7 = A;
                        if (dh1VarArr2 != null && bArr != null) {
                            byteArrayOutputStream = ch1Var2.f;
                            if (byteArrayOutputStream != 0) {
                                a66.m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr4);
                                    byteArrayOutputStream.write(bArr);
                                    if (j93.X(byteArrayOutputStream, bArr, dh1VarArr2)) {
                                        ac5Var2.g(5, null);
                                        ch1Var2.g = null;
                                        byteArrayOutputStream.close();
                                        r7 = byteArrayOutputStream;
                                    } else {
                                        ch1Var2.h = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        r10 = byteArrayOutputStream;
                                        ch1Var2.g = null;
                                        r7 = r10;
                                    }
                                } catch (Throwable th111) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th111;
                                    } catch (Throwable th112) {
                                        th111.addSuppressed(th112);
                                        throw th111;
                                    }
                                }
                            } catch (IOException e113) {
                                ac5Var2.g(7, e113);
                                r10 = byteArrayOutputStream;
                            } catch (IllegalStateException e114) {
                                ac5Var2.g(8, e114);
                                r10 = byteArrayOutputStream;
                            }
                        }
                        bArr2 = ch1Var2.h;
                        if (bArr2 == null) {
                            z3 = false;
                            r9 = 1;
                        } else {
                            try {
                                if (ch1Var2.f) {
                                    a66.m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                try {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        try {
                                            try {
                                                fileOutputStream = new FileOutputStream(ch1Var2.d);
                                                try {
                                                    try {
                                                        channel = fileOutputStream.getChannel();
                                                        try {
                                                            fileLockTryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (fileLockTryLock != null) {
                                                                        try {
                                                                            if (fileLockTryLock.isValid()) {
                                                                                bArr3 = new byte[512];
                                                                                while (true) {
                                                                                    i = byteArrayInputStream.read(bArr3);
                                                                                    if (i > 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr3, 0, i);
                                                                                    }
                                                                                }
                                                                                r9 = 1;
                                                                                ch1Var2.b(1, null);
                                                                                fileLockTryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                ch1Var2.h = null;
                                                                                ch1Var2.g = null;
                                                                                z3 = true;
                                                                            }
                                                                        } catch (Throwable th113) {
                                                                            th6 = th113;
                                                                            Throwable th114 = th6;
                                                                            if (fileLockTryLock == null) {
                                                                                throw th114;
                                                                            }
                                                                            try {
                                                                                fileLockTryLock.close();
                                                                                throw th114;
                                                                            } catch (Throwable th115) {
                                                                                th114.addSuppressed(th115);
                                                                                throw th114;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th116) {
                                                                    th5 = th116;
                                                                    Throwable th117 = th5;
                                                                    if (channel == null) {
                                                                        throw th117;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th117;
                                                                    } catch (Throwable th118) {
                                                                        th117.addSuppressed(th118);
                                                                        throw th117;
                                                                    }
                                                                }
                                                            } catch (Throwable th119) {
                                                                th6 = th119;
                                                            }
                                                        } catch (Throwable th210) {
                                                            th5 = th210;
                                                        }
                                                    } catch (Throwable th211) {
                                                        th3 = th211;
                                                        th4 = th3;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th4;
                                                        } catch (Throwable th212) {
                                                            th4.addSuppressed(th212);
                                                            throw th4;
                                                        }
                                                    }
                                                } catch (Throwable th213) {
                                                    th3 = th213;
                                                    th4 = th3;
                                                    try {
                                                        fileOutputStream.close();
                                                        throw th4;
                                                    } catch (Throwable th214) {
                                                        th4.addSuppressed(th214);
                                                        throw th4;
                                                    }
                                                }
                                            } catch (Throwable th215) {
                                                th = th215;
                                                th2 = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th2;
                                                } catch (Throwable th216) {
                                                    th2.addSuppressed(th216);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th217) {
                                            th = th217;
                                            th2 = th;
                                            try {
                                                byteArrayInputStream.close();
                                                throw th2;
                                            } catch (Throwable th218) {
                                                th2.addSuppressed(th218);
                                                throw th2;
                                            }
                                        }
                                    } catch (FileNotFoundException e115) {
                                        e2 = e115;
                                        ch1Var2.b(6, e2);
                                        r8 = r7;
                                        ch1Var2.h = null;
                                        ch1Var2.g = null;
                                        z3 = false;
                                        r9 = r8;
                                    } catch (IOException e116) {
                                        e = e116;
                                        ch1Var2.b(7, e);
                                        r8 = r7;
                                        ch1Var2.h = null;
                                        ch1Var2.g = null;
                                        z3 = false;
                                        r9 = r8;
                                    }
                                } catch (FileNotFoundException e117) {
                                    e2 = e117;
                                    r7 = 1;
                                    ch1Var2.b(6, e2);
                                    r8 = r7;
                                    ch1Var2.h = null;
                                    ch1Var2.g = null;
                                    z3 = false;
                                    r9 = r8;
                                } catch (IOException e118) {
                                    e = e118;
                                    r7 = 1;
                                    ch1Var2.b(7, e);
                                    r8 = r7;
                                    ch1Var2.h = null;
                                    ch1Var2.g = null;
                                    z3 = false;
                                    r9 = r8;
                                }
                            } catch (Throwable th219) {
                                ch1Var2.h = null;
                                ch1Var2.g = null;
                                throw th219;
                            }
                        }
                        if (z3) {
                            x(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r12 = r9;
                    } catch (Throwable th32) {
                        try {
                            A.close();
                            throw th32;
                        } catch (IOException e119) {
                            ac5Var.g(7, e119);
                            throw th32;
                        }
                    }
                } else {
                    ch1Var2.b(4, null);
                }
                if (z4 || !z) {
                    r13 = 0;
                } else {
                    r13 = r12;
                }
                dc5.c(context, r13);
            }
            ch1Var2.b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = true;
            z4 = false;
            r12 = z2;
            if (z4) {
                r13 = 0;
            } else {
                r13 = 0;
            }
            dc5.c(context, r13);
        } catch (PackageManager.NameNotFoundException e27) {
            ac5Var.g(7, e27);
            dc5.c(context, false);
        }
    }

    public static final vj a(vn3 vn3Var) {
        xg7 xg7Var;
        xg7 xg7Var2;
        vn3Var.getClass();
        if (vn3Var.d0() instanceof ab2) {
            vj vjVarA = a(f66.v(vn3Var));
            vj vjVarA2 = a(f66.E(vn3Var));
            return new vj(sn2.r(l70.k(f66.v((vn3) vjVarA.a), f66.E((vn3) vjVarA2.a)), vn3Var), sn2.r(l70.k(f66.v((vn3) vjVarA.b), f66.E((vn3) vjVarA2.b)), vn3Var));
        }
        eh7 eh7VarL = vn3Var.L();
        boolean z = true;
        if (vn3Var.L() instanceof hd0) {
            eh7VarL.getClass();
            ei7 ei7VarD = ((hd0) eh7VarL).d();
            vn3 vn3VarB = ei7VarD.b();
            vn3VarB.getClass();
            vn3 vn3VarI = oi7.i(vn3VarB, vn3Var.N());
            int iOrdinal = ei7VarD.a().ordinal();
            if (iOrdinal == 1) {
                return new vj(vn3VarI, ml6.r(vn3Var).p());
            }
            if (iOrdinal == 2) {
                return new vj(oi7.i(ml6.r(vn3Var).o(), vn3Var.N()), vn3VarI);
            }
            q80.h(ei7VarD, "Only nontrivial projections should have been captured, not: ");
            return null;
        }
        if (vn3Var.z().isEmpty() || vn3Var.z().size() != eh7VarL.getParameters().size()) {
            return new vj(vn3Var, vn3Var);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listZ = vn3Var.z();
        List parameters = eh7VarL.getParameters();
        parameters.getClass();
        for (Pair pair : gl0.h1(listZ, parameters)) {
            ei7 ei7Var = (ei7) pair.x;
            ai7 ai7Var = (ai7) pair.y;
            ai7Var.getClass();
            fs7 fs7VarC = ai7Var.C();
            if (fs7VarC == null) {
                ji7.a(35);
                throw null;
            }
            if (ei7Var == null) {
                ji7.a(36);
                throw null;
            }
            ji7 ji7Var = ji7.b;
            int iOrdinal2 = (ei7Var.c() ? fs7.B : ji7.b(fs7VarC, ei7Var.a())).ordinal();
            if (iOrdinal2 == 0) {
                vn3 vn3VarB2 = ei7Var.b();
                vn3VarB2.getClass();
                vn3 vn3VarB3 = ei7Var.b();
                vn3VarB3.getClass();
                xg7Var2 = new xg7(ai7Var, vn3VarB2, vn3VarB3);
            } else if (iOrdinal2 == 1) {
                vn3 vn3VarB4 = ei7Var.b();
                vn3VarB4.getClass();
                bq6 bq6VarP = af1.e(ai7Var).p();
                bq6VarP.getClass();
                xg7Var2 = new xg7(ai7Var, vn3VarB4, bq6VarP);
            } else {
                if (iOrdinal2 != 2) {
                    c82.b();
                    return null;
                }
                bq6 bq6VarO = af1.e(ai7Var).o();
                vn3 vn3VarB5 = ei7Var.b();
                vn3VarB5.getClass();
                xg7Var2 = new xg7(ai7Var, bq6VarO, vn3VarB5);
            }
            if (ei7Var.c()) {
                arrayList.add(xg7Var2);
                arrayList2.add(xg7Var2);
            } else {
                vj vjVarA3 = a(xg7Var2.b);
                vn3 vn3Var2 = (vn3) vjVarA3.a;
                vn3 vn3Var3 = (vn3) vjVarA3.b;
                vj vjVarA4 = a(xg7Var2.c);
                vn3 vn3Var4 = (vn3) vjVarA4.a;
                vn3 vn3Var5 = (vn3) vjVarA4.b;
                ai7 ai7Var2 = xg7Var2.a;
                xg7 xg7Var3 = new xg7(ai7Var2, vn3Var3, vn3Var4);
                xg7 xg7Var4 = new xg7(ai7Var2, vn3Var2, vn3Var5);
                arrayList.add(xg7Var3);
                arrayList2.add(xg7Var4);
            }
        }
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            xg7Var = (xg7) it.next();
            xg7Var.getClass();
        } while (xn3.a.b(xg7Var.b, xg7Var.c));
        return new vj(z ? ml6.r(vn3Var).o() : G(vn3Var, arrayList), G(vn3Var, arrayList2));
    }

    public static boolean b(float f, Float f2) {
        return f2 != null && f2.floatValue() == f;
    }

    public static boolean c(Float f, Float f2) {
        if (f == null) {
            return f2 == null;
        }
        return f2 != null && f.floatValue() == f2.floatValue();
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static void e(w37 w37Var, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                w37Var.k(i);
            } else if (obj instanceof byte[]) {
                w37Var.X((byte[]) obj, i);
            } else if (obj instanceof Float) {
                w37Var.C(i, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                w37Var.C(i, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                w37Var.h(i, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                w37Var.h(i, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                w37Var.h(i, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                w37Var.h(i, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                w37Var.u(i, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                w37Var.h(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static final long f(mv5 mv5Var, x80 x80Var, int i, long j) {
        x80 x80Var2;
        v50 v50Var = mv5Var.y;
        x80Var.getClass();
        long j2 = i;
        vv.g(x80Var.c(), 0L, j2);
        long jMax = 0;
        if (mv5Var.z) {
            a66.m("closed");
            return 0L;
        }
        x80 x80Var3 = x80Var;
        while (true) {
            long j3 = jMax;
            long jA = g.a(v50Var, x80Var3, j3, j, i);
            if (jA != -1) {
                return jA;
            }
            long j4 = v50Var.y;
            long j5 = (j4 - j2) + 1;
            if (j5 < j) {
                if (j4 < j) {
                    x80Var2 = x80Var;
                } else {
                    int iMax = (int) Math.max(1L, (j4 - j) + 1);
                    int iMin = ((int) Math.min(j2, (v50Var.y - j3) + 1)) - 1;
                    if (iMax <= iMin) {
                        while (true) {
                            x80Var2 = x80Var;
                            if (v50Var.J(v50Var.y - ((long) iMin), x80Var2, iMin)) {
                                break;
                            }
                            if (iMin != iMax) {
                                iMin--;
                            }
                        }
                    }
                }
                if (mv5Var.x.read(v50Var, 8192L) != -1) {
                    jMax = Math.max(j3, j5);
                    x80Var3 = x80Var2;
                    continue;
                }
            }
            return -1L;
        }
    }

    public static int g(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int h(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static final Object i(rt0 rt0Var, e66 e66Var, Function1 function1) {
        if (e66Var.p() && e66Var.s() && e66Var.q()) {
            return function1.invoke(rt0Var);
        }
        return rt0Var.getContext().get(g66.y) == null ? function1.invoke(rt0Var) : O(rt0Var, e66Var, function1);
    }

    public static boolean j(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                j(file2);
            }
        }
        return file.delete();
    }

    public static final fv0 k(fv0 fv0Var, fv0 fv0Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) fv0Var.fold(bool, new im0(2))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) fv0Var2.fold(bool, new im0(2))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return fv0Var.plus(fv0Var2);
        }
        im0 im0Var = new im0(3);
        ar1 ar1Var = ar1.x;
        fv0 fv0Var3 = (fv0) fv0Var.fold(ar1Var, im0Var);
        Object objFold = fv0Var2;
        if (zBooleanValue2) {
            objFold = fv0Var2.fold(ar1Var, new im0(4));
        }
        return fv0Var3.plus((fv0) objFold);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x012c */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static q87 l(g14 g14Var) {
        List listS;
        List listX0;
        r87 r87Var;
        u97 u97Var;
        g14Var.getClass();
        q87 q87Var = new q87();
        q87Var.a = Float.NaN;
        q87Var.c = true;
        q87Var.d = Float.NaN;
        q87Var.f = Float.NaN;
        q87Var.g = -1;
        q87Var.h = -1.0f;
        q87Var.i = -1.0f;
        q87Var.j = Float.NaN;
        u97 u97Var2 = u97.y;
        q87Var.k = u97Var2;
        r87 r87Var2 = r87.y;
        q87Var.o = r87Var2;
        dr1 dr1Var = dr1.x;
        q87Var.r = dr1Var;
        q87Var.s = -1;
        q87Var.t = -1;
        q87Var.y = 0;
        q87Var.C = 1426063360;
        Iterator it = g14Var.iterator();
        while (it.hasNext()) {
            fv5 fv5Var = (fv5) it.next();
            ReadableMapBuffer readableMapBuffer = fv5Var.b;
            int i = fv5Var.a;
            String str = null;
            switch (readableMapBuffer.x.getShort(i) & 65535) {
                case 0:
                    Integer numValueOf = Integer.valueOf(fv5Var.c());
                    q87Var.b = true;
                    q87Var.x = numValueOf;
                    break;
                case 1:
                    Integer numValueOf2 = Integer.valueOf(fv5Var.c());
                    q87Var.e = true;
                    q87Var.y = numValueOf2;
                    break;
                case 2:
                    q87Var.f = (float) fv5Var.b();
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    q87Var.u = fv5Var.e();
                    break;
                case 4:
                    q87Var.b((float) fv5Var.b());
                    break;
                case 6:
                    q87Var.t = yh7.E(fv5Var.e());
                    break;
                case 7:
                    String strE = fv5Var.e();
                    q87Var.s = d(strE, "italic") ? 2 : d(strE, "normal") ? 0 : -1;
                    break;
                case 8:
                    ReadableMapBuffer readableMapBuffer2 = (ReadableMapBuffer) fv5Var.d();
                    if (readableMapBuffer2.z == 0) {
                        q87Var.v = null;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        int i2 = readableMapBuffer2.z - 1;
                        int i3 = 0;
                        while (true) {
                            if (!(i3 <= i2)) {
                                q87Var.v = gl0.H0(arrayList, ", ", null, null, null, 62);
                            } else {
                                int i4 = i3 + 1;
                                f14[] f14VarArr = ReadableMapBuffer.A;
                                String strE2 = new fv5(readableMapBuffer2, readableMapBuffer2.c(i3)).e();
                                switch (strE2.hashCode()) {
                                    case -1983120972:
                                        if (strE2.equals("stylistic-thirteen")) {
                                            arrayList.add("'ss13'");
                                        }
                                        break;
                                    case -1933522176:
                                        if (strE2.equals("stylistic-fifteen")) {
                                            arrayList.add("'ss15'");
                                        }
                                        break;
                                    case -1534462052:
                                        if (strE2.equals("stylistic-eighteen")) {
                                            arrayList.add("'ss18'");
                                        }
                                        break;
                                    case -1195362251:
                                        if (strE2.equals("proportional-nums")) {
                                            arrayList.add("'pnum'");
                                        }
                                        break;
                                    case -1061392823:
                                        if (strE2.equals("lining-nums")) {
                                            arrayList.add("'lnum'");
                                        }
                                        break;
                                    case -771984547:
                                        if (strE2.equals("tabular-nums")) {
                                            arrayList.add("'tnum'");
                                        }
                                        break;
                                    case -659678800:
                                        if (strE2.equals("oldstyle-nums")) {
                                            arrayList.add("'onum'");
                                        }
                                        break;
                                    case 296506098:
                                        if (strE2.equals("stylistic-eight")) {
                                            arrayList.add("'ss08'");
                                        }
                                        break;
                                    case 309330544:
                                        if (strE2.equals("stylistic-seven")) {
                                            arrayList.add("'ss07'");
                                        }
                                        break;
                                    case 310339585:
                                        if (strE2.equals("stylistic-three")) {
                                            arrayList.add("'ss03'");
                                        }
                                        break;
                                    case 604478526:
                                        if (strE2.equals("stylistic-eleven")) {
                                            arrayList.add("'ss11'");
                                        }
                                        break;
                                    case 979426287:
                                        if (strE2.equals("stylistic-five")) {
                                            arrayList.add("'ss05'");
                                        }
                                        break;
                                    case 979432035:
                                        if (strE2.equals("stylistic-four")) {
                                            arrayList.add("'ss04'");
                                        }
                                        break;
                                    case 979664367:
                                        if (strE2.equals("stylistic-nine")) {
                                            arrayList.add("'ss09'");
                                        }
                                        break;
                                    case 1001434505:
                                        if (strE2.equals("stylistic-one")) {
                                            arrayList.add("'ss01'");
                                        }
                                        break;
                                    case 1001438213:
                                        if (strE2.equals("stylistic-six")) {
                                            arrayList.add("'ss06'");
                                        }
                                        break;
                                    case 1001439040:
                                        if (strE2.equals("stylistic-ten")) {
                                            arrayList.add("'ss10'");
                                        }
                                        break;
                                    case 1001439599:
                                        if (strE2.equals("stylistic-two")) {
                                            arrayList.add("'ss02'");
                                        }
                                        break;
                                    case 1030714463:
                                        if (strE2.equals("stylistic-sixteen")) {
                                            arrayList.add("'ss16'");
                                        }
                                        break;
                                    case 1044065430:
                                        if (strE2.equals("stylistic-twelve")) {
                                            arrayList.add("'ss12'");
                                        }
                                        break;
                                    case 1044067310:
                                        if (strE2.equals("stylistic-twenty")) {
                                            arrayList.add("'ss20'");
                                        }
                                        break;
                                    case 1183323111:
                                        if (strE2.equals("small-caps")) {
                                            arrayList.add("'smcp'");
                                        }
                                        break;
                                    case 1463562569:
                                        if (strE2.equals("stylistic-nineteen")) {
                                            arrayList.add("'ss19'");
                                        }
                                        break;
                                    case 1648446397:
                                        if (strE2.equals("stylistic-fourteen")) {
                                            arrayList.add("'ss14'");
                                        }
                                        break;
                                    case 2097122634:
                                        if (strE2.equals("stylistic-seventeen")) {
                                            arrayList.add("'ss17'");
                                        }
                                        break;
                                }
                                i3 = i4;
                            }
                        }
                    }
                    break;
                case 9:
                    fv5Var.a(f14.x);
                    ReadableMapBuffer readableMapBuffer3 = fv5Var.b;
                    f14[] f14VarArr2 = ReadableMapBuffer.A;
                    boolean z = readableMapBuffer3.x.getInt(i + 4) == 1;
                    if (z != q87Var.c) {
                        q87Var.c = z;
                        q87Var.b(q87Var.h);
                        q87Var.c(q87Var.i);
                    }
                    break;
                case 10:
                    q87Var.j = (float) fv5Var.b();
                    break;
                case 11:
                    q87Var.c((float) fv5Var.b());
                    break;
                case 14:
                    q87Var.n = fv5Var.c();
                    break;
                case 15:
                    String strE3 = fv5Var.e();
                    q87Var.l = false;
                    q87Var.m = false;
                    Pattern patternCompile = Pattern.compile("-");
                    patternCompile.getClass();
                    m17.B0(0);
                    Matcher matcher = patternCompile.matcher(strE3);
                    if (matcher.find()) {
                        ArrayList arrayList2 = new ArrayList(10);
                        int iEnd = 0;
                        do {
                            arrayList2.add(strE3.subSequence(iEnd, matcher.start()).toString());
                            iEnd = matcher.end();
                        } while (matcher.find());
                        arrayList2.add(strE3.subSequence(iEnd, strE3.length()).toString());
                        listS = arrayList2;
                    } else {
                        listS = hl0.S(strE3.toString());
                    }
                    if (listS.isEmpty()) {
                        listX0 = dr1Var;
                    } else {
                        ListIterator listIterator = listS.listIterator(listS.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                listX0 = dr1Var;
                            } else if (((String) listIterator.previous()).length() != 0) {
                                listX0 = gl0.X0(listIterator.nextIndex() + 1, listS);
                            }
                        }
                    }
                    for (String str2 : (String[]) listX0.toArray(new String[0])) {
                        if ("underline".equals(str2)) {
                            q87Var.l = true;
                        } else if ("strikethrough".equals(str2)) {
                            q87Var.m = true;
                        }
                    }
                    break;
                case 16:
                    String strE4 = fv5Var.e();
                    r87.x.getClass();
                    switch (strE4) {
                        case "dashed":
                            r87Var = r87.B;
                            break;
                        case "dotted":
                            r87Var = r87.A;
                            break;
                        case "double":
                            r87Var = r87.z;
                            break;
                        case "wavy":
                            r87Var = r87.C;
                            break;
                        default:
                            r87Var = r87Var2;
                            break;
                    }
                    q87Var.o = r87Var;
                    break;
                case 18:
                    float fB = (float) fv5Var.b();
                    if (fB != q87Var.B) {
                        q87Var.B = fB;
                    }
                    break;
                case 19:
                    int iC = fv5Var.c();
                    if (iC != q87Var.C) {
                        q87Var.C = iC;
                    }
                    break;
                case 20:
                    q87Var.z = ak4.E((float) fv5Var.b());
                    break;
                case 21:
                    q87Var.A = ak4.E((float) fv5Var.b());
                    break;
                case 23:
                    String strE5 = fv5Var.e();
                    int iHashCode = strE5.hashCode();
                    if (iHashCode != -1038130864) {
                        if (iHashCode != 107498) {
                            if (iHashCode != 113258 || !strE5.equals("rtl")) {
                                g12.s("ReactNative", "Invalid layoutDirection: ".concat(strE5));
                            }
                        } else if (!strE5.equals("ltr")) {
                            g12.s("ReactNative", "Invalid layoutDirection: ".concat(strE5));
                        }
                    } else if (!strE5.equals("undefined")) {
                        g12.s("ReactNative", "Invalid layoutDirection: ".concat(strE5));
                    }
                    break;
                case 24:
                    String strE6 = fv5Var.e();
                    lm5.x.getClass();
                    q87Var.p = de4.m(strE6);
                    break;
                case 26:
                    q87Var.q = (mm5) mm5.A.get(fv5Var.c());
                    break;
                case 27:
                    String strE7 = fv5Var.e();
                    switch (strE7) {
                        case "capitalize":
                            u97Var = u97.B;
                            break;
                        case "lowercase":
                            u97Var = u97.A;
                            break;
                        case "none":
                            g12.s("ReactNative", "Invalid textTransform: ".concat(strE7));
                            u97Var = u97Var2;
                            break;
                        case "uppercase":
                            u97Var = u97.z;
                            break;
                        default:
                            g12.s("ReactNative", "Invalid textTransform: ".concat(strE7));
                            u97Var = u97Var2;
                            break;
                    }
                    q87Var.k = u97Var;
                    break;
                case 29:
                    float fB2 = (float) fv5Var.b();
                    if (fB2 != q87Var.d) {
                        q87Var.d = fB2;
                        q87Var.b(q87Var.h);
                        q87Var.c(q87Var.i);
                    }
                    break;
                case 30:
                    g14 g14VarD = fv5Var.d();
                    ArrayList arrayList3 = new ArrayList();
                    ReadableMapBuffer readableMapBuffer4 = (ReadableMapBuffer) g14VarD;
                    int i5 = readableMapBuffer4.z;
                    for (int i6 = 0; i6 < i5; i6++) {
                        ReadableMapBuffer readableMapBufferA = readableMapBuffer4.a(readableMapBuffer4.x.getInt(readableMapBuffer4.d(i6, f14.B)) + readableMapBuffer4.c(readableMapBuffer4.z));
                        arrayList3.add(new p87(readableMapBufferA.getString(0), readableMapBufferA.e(1) ? readableMapBufferA.getString(1) : null));
                    }
                    q87Var.r = arrayList3;
                    break;
                case 31:
                    String strE8 = fv5Var.e();
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (strE8.length() == 0) {
                            str = strE8;
                        } else if (u17.b0(m17.O0(strE8).toString(), "normal", true)) {
                            str = "";
                        } else {
                            try {
                                gu5.y(strE8);
                                str = strE8;
                            } catch (IllegalArgumentException unused) {
                                g12.s("ReactNative", "Invalid fontVariationSettings: ".concat(strE8));
                            }
                        }
                    }
                    q87Var.w = str;
                    break;
            }
        }
        return q87Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042 */
    /* JADX WARN: Code duplicated, block: B:31:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public static String m(ReactApplicationContext reactApplicationContext, Uri uri, String str, String[] strArr) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        ?? r7 = 0;
        string = null;
        String string = null;
        try {
            try {
                cursorQuery = reactApplicationContext.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        }
                    } catch (Exception e) {
                        exc = e;
                        exc.printStackTrace();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return string;
            } catch (Throwable th2) {
                th = th2;
                r7 = reactApplicationContext;
                if (r7 != 0) {
                    throw th;
                }
                r7.close();
                throw th;
            }
        } catch (Exception e2) {
            exc = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r7 != 0) {
                throw th;
            }
            r7.close();
            throw th;
        }
    }

    public static final EventDispatcher n(ReactContext reactContext) {
        reactContext.getClass();
        if (reactContext instanceof z97) {
            reactContext = ((z97) reactContext).a;
        }
        reactContext.getClass();
        ReactInstance reactInstance = ((k50) reactContext).a.j;
        if (reactInstance == null) {
            return to4.z;
        }
        EventDispatcher eventDispatcher = reactInstance.f.getEventDispatcher();
        eventDispatcher.getClass();
        return eventDispatcher;
    }

    public static final EventDispatcher o(ReactContext reactContext) {
        reactContext.getClass();
        return n(reactContext);
    }

    public static final Object p(ii4 ii4Var, da5 da5Var, Serializable serializable) {
        ii4Var.getClass();
        da5Var.getClass();
        Object objCopyOf = ii4Var.a.get(da5Var);
        if (objCopyOf instanceof byte[]) {
            byte[] bArr = (byte[]) objCopyOf;
            objCopyOf = Arrays.copyOf(bArr, bArr.length);
        }
        return objCopyOf == null ? serializable : objCopyOf;
    }

    public static final ReactContext q(View view) {
        Context context = view.getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        context.getClass();
        return (ReactContext) context;
    }

    public static final int r(Context context) {
        if (context instanceof z97) {
            return ((z97) context).b;
        }
        return -1;
    }

    public static final int s(View view) {
        view.getClass();
        if (view instanceof ps5) {
            return ((ps5) view).getRootViewTag();
        }
        Context context = view.getContext();
        if (!(context instanceof z97) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        int iR = r(context);
        if (iR == -1) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException(bv0.g("Fabric View [", view.getId(), "] does not have SurfaceId associated with it")));
        }
        return iR;
    }

    public static final UIManager t(ReactContext reactContext) {
        reactContext.getClass();
        if (!reactContext.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain an active React instance."));
            return null;
        }
        UIManager fabricUIManager = reactContext.getFabricUIManager();
        if (fabricUIManager == null) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the instance hasn't been initialized yet."));
        }
        return fabricUIManager;
    }

    public static boolean u(int i) {
        return (i & 32768) != 0;
    }

    public static boolean v(int i) {
        if (i == 15 || i == 255) {
            return true;
        }
        if (i == 32768) {
            return Build.VERSION.SDK_INT >= 30;
        }
        if (i != 32783) {
            return i == 33023 || i == 0;
        }
        int i2 = Build.VERSION.SDK_INT;
        return i2 < 28 || i2 > 29;
    }

    public static final fv0 w(nv0 nv0Var, fv0 fv0Var) {
        fv0 fv0VarK = k(nv0Var.a(), fv0Var, true);
        ra1 ra1Var = xj1.a;
        return (fv0VarK == ra1Var || fv0VarK.get(uo4.A) != null) ? fv0VarK : fv0VarK.plus(ra1Var);
    }

    public static void x(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public abstract void A(bw5 bw5Var, Exception exc);

    public void B(bw5 bw5Var, x80 x80Var) {
        bw5Var.getClass();
    }

    public abstract void C(bw5 bw5Var, String str);

    public abstract void D(bw5 bw5Var, m46 m46Var);

    public abstract void y(bw5 bw5Var, int i, String str);

    public void z(bw5 bw5Var, int i, String str) {
        bw5Var.getClass();
    }
}
