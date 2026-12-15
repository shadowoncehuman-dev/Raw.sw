package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.provider.MediaStore;
import android.util.SparseArray;
import com.canhub.cropper.CropImageActivity;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import com.testranker.android.R;
import io.sentry.a2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k71 implements ln3 {
    public static final byte[] D = {-1, -39};
    public Object A;
    public Object B;
    public Object C;
    public final /* synthetic */ int x;
    public Object y;
    public Object z;

    public k71(CropImageActivity cropImageActivity, jm4 jm4Var) {
        this.x = 3;
        this.y = jm4Var;
        String string = cropImageActivity.getString(R.string.pick_image_chooser_title);
        string.getClass();
        this.z = string;
        this.A = hl0.T(new String[]{"com.google.android.apps.photos", "com.google.android.apps.photosgo", "com.sec.android.gallery3d", "com.oneplus.gallery", "com.miui.gallery"});
        this.C = cropImageActivity.n(new js(6, this), new k7(3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
    
        if (r10.m(r0) == r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.k71 r10, wz6 r11, tt0 r12) throws java.lang.Throwable {
        /*
            boolean r0 = r12 instanceof xz6
            if (r0 == 0) goto L13
            r0 = r12
            xz6 r0 = (xz6) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            xz6 r0 = new xz6
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.y
            int r1 = r0.A
            r2 = 2
            r3 = 1
            r4 = 0
            ov0 r5 = ov0.x
            if (r1 == 0) goto L37
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.tn2.C(r12)
            goto L7a
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r10)
            return r4
        L31:
            wz6 r11 = r0.x
            defpackage.tn2.C(r12)
            goto L6d
        L37:
            defpackage.tn2.C(r12)
            java.lang.Object r12 = r10.y
            ax5 r12 = (ax5) r12
            t78 r1 = r11.a
            java.lang.String r1 = r1.y()
            java.lang.Object r6 = r12.x
            lx3 r6 = (defpackage.lx3) r6
            tw0 r7 = new tw0
            r7.<init>(r12, r1)
            r6.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            i62 r12 = new i62
            r12.<init>(r8, r6, r7)
            t78 r1 = r11.a
            cj2 r6 = new cj2
            r7 = 12
            r6.<init>(r12, r11, r10, r7)
            r0.x = r11
            r0.A = r3
            java.lang.Object r10 = r1.O(r6, r0)
            if (r10 != r5) goto L6d
            goto L79
        L6d:
            zm0 r10 = r11.b
            r0.x = r4
            r0.A = r2
            java.lang.Object r10 = r10.m(r0)
            if (r10 != r5) goto L7a
        L79:
            return r5
        L7a:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k71.a(k71, wz6, tt0):java.lang.Object");
    }

    public mn3 A(vi4 vi4Var) {
        return ((bo0) this.y).A(vi4Var);
    }

    public void E(vi4 vi4Var, uh0 uh0Var, vi4 vi4Var2) {
        ((bo0) this.y).E(vi4Var, uh0Var, vi4Var2);
    }

    public ln3 M(uh0 uh0Var, vi4 vi4Var) {
        return ((bo0) this.y).M(uh0Var, vi4Var);
    }

    public BitmapFactory.Options b(int i, InputStream inputStream, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i;
        options.inJustDecodeBounds = true;
        ((dk4) this.z).getClass();
        options.inDither = true;
        boolean z = Build.VERSION.SDK_INT >= 26 && config == b02.e();
        if (!z) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        if (z) {
            options.inMutable = false;
        }
        if (inputStream != null) {
            BitmapFactory.decodeStream(inputStream, null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                a66.i();
                return null;
            }
        }
        if (z) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059 */
    /* JADX WARN: Code duplicated, block: B:19:0x005b */
    /* JADX WARN: Code duplicated, block: B:23:0x0070 */
    public Bitmap c(InputStream inputStream, BitmapFactory.Options options, ColorSpace colorSpace) {
        Bitmap bitmap;
        ByteBuffer byteBufferAllocate;
        Bitmap bitmapDecodeStream;
        PreverificationHelper preverificationHelper;
        c95 c95Var = (c95) this.y;
        w10 w10Var = (w10) this.A;
        int i = options.outWidth;
        int i2 = options.outHeight;
        ((dk4) this.z).getClass();
        int i3 = Build.VERSION.SDK_INT;
        try {
            try {
                if (i3 < 26 || (preverificationHelper = (PreverificationHelper) this.C) == null || !preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig)) {
                    if (w10Var != null) {
                        bitmap = (Bitmap) w10Var.get(((Number) ((dk2) this.B).g(Integer.valueOf(i), Integer.valueOf(i2), options)).intValue());
                        if (bitmap == null) {
                            of7.p("BitmapPool.get returned null");
                            return null;
                        }
                    }
                    options.inBitmap = bitmap;
                    if (i3 >= 26) {
                        if (colorSpace == null) {
                            ColorSpace.Named unused = ColorSpace.Named.SRGB;
                            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                            colorSpace.getClass();
                        }
                        yx.y(options, colorSpace);
                    }
                    try {
                        byteBufferAllocate = (ByteBuffer) c95Var.f();
                        if (byteBufferAllocate == null) {
                            r41 r41Var = n51.x;
                            byteBufferAllocate = ByteBuffer.allocate(16384);
                        }
                        try {
                            options.inTempStorage = byteBufferAllocate.array();
                            bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                            c95Var.c(byteBufferAllocate);
                            if (bitmap != null || bitmap == bitmapDecodeStream) {
                                return bitmapDecodeStream;
                            }
                            if (w10Var != null) {
                                w10Var.c(bitmap);
                            }
                            if (bitmapDecodeStream != null) {
                                bitmapDecodeStream.recycle();
                            }
                            a2.f();
                            return null;
                        } catch (Throwable th) {
                            byteBufferAllocate.getClass();
                            c95Var.c(byteBufferAllocate);
                            throw th;
                        }
                    } catch (Error e) {
                        if (bitmap != null && w10Var != null) {
                            w10Var.c(bitmap);
                        }
                        throw e;
                    } catch (IllegalArgumentException e2) {
                        if (bitmap != null && w10Var != null) {
                            w10Var.c(bitmap);
                        }
                        try {
                            inputStream.reset();
                            Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStream);
                            if (bitmapDecodeStream2 != null) {
                                return bitmapDecodeStream2;
                            }
                            throw e2;
                        } catch (IOException unused2) {
                            throw e2;
                        }
                    } catch (RuntimeException e3) {
                        if (bitmap != null && w10Var != null) {
                            w10Var.c(bitmap);
                        }
                        throw e3;
                    }
                }
                options.inMutable = false;
                options.inTempStorage = byteBufferAllocate.array();
                bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                c95Var.c(byteBufferAllocate);
                if (bitmap != null) {
                }
                return bitmapDecodeStream;
            } catch (Throwable th2) {
                byteBufferAllocate.getClass();
                c95Var.c(byteBufferAllocate);
                throw th2;
            }
            byteBufferAllocate = (ByteBuffer) c95Var.f();
            if (byteBufferAllocate == null) {
                r41 r41Var2 = n51.x;
                byteBufferAllocate = ByteBuffer.allocate(16384);
            }
        } catch (Error e4) {
            if (bitmap != null && w10Var != null) {
                w10Var.c(bitmap);
            }
            throw e4;
        } catch (IllegalArgumentException e5) {
            if (bitmap != null && w10Var != null) {
                w10Var.c(bitmap);
            }
            try {
                inputStream.reset();
                Bitmap bitmapDecodeStream3 = BitmapFactory.decodeStream(inputStream);
                if (bitmapDecodeStream3 != null) {
                    return bitmapDecodeStream3;
                }
                throw e5;
            } catch (IOException unused3) {
                throw e5;
            }
        } catch (RuntimeException e6) {
            if (bitmap != null && w10Var != null) {
                w10Var.c(bitmap);
            }
            throw e6;
        }
        bitmap = null;
        options.inBitmap = bitmap;
        if (i3 >= 26) {
            if (colorSpace == null) {
                ColorSpace.Named unused4 = ColorSpace.Named.SRGB;
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                colorSpace.getClass();
            }
            yx.y(options, colorSpace);
        }
    }

    public ArrayList d(PackageManager packageManager, String str) {
        Object next;
        ArrayList arrayList = new ArrayList();
        Intent intent = str.equals("android.intent.action.GET_CONTENT") ? new Intent(str) : new Intent(str, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        List<ResolveInfo> listT = Build.VERSION.SDK_INT >= 33 ? o5.t(packageManager, intent, o5.h()) : packageManager.queryIntentActivities(intent, 0);
        listT.getClass();
        for (ResolveInfo resolveInfo : listT) {
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            arrayList.add(intent2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : (List) this.A) {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!t73.d(((Intent) next).getPackage(), str2));
            Intent intent3 = (Intent) next;
            if (intent3 != null) {
                arrayList.remove(intent3);
                arrayList2.add(intent3);
            }
        }
        arrayList.addAll(0, arrayList2);
        return arrayList;
    }

    public void e(Object obj, String str) {
        ic3 ic3Var = sn2.b;
        str.getClass();
        ((LinkedHashMap) this.y).put(str, obj);
        pz6 pz6Var = (pz6) ((LinkedHashMap) this.A).get(str);
        if (pz6Var != null) {
            pz6Var.i(null, obj == null ? ic3Var : obj);
        }
        pz6 pz6Var2 = (pz6) ((LinkedHashMap) this.B).get(str);
        if (pz6Var2 != null) {
            if (obj == null) {
                obj = ic3Var;
            }
            pz6Var2.i(null, obj);
        }
    }

    public void j() {
        ((bo0) this.z).j();
        bo0 bo0Var = (bo0) this.A;
        ((HashMap) bo0Var.x).put((vi4) this.B, new ad((rc) gl0.R0((ArrayList) this.C)));
    }

    public void k(vi4 vi4Var, Object obj) {
        ((bo0) this.y).k(vi4Var, obj);
    }

    public String toString() {
        String str;
        switch (this.x) {
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                String str2 = (String) this.C;
                StringBuilder sb = new StringBuilder("since ");
                sb.append((dt7) this.y);
                sb.append(' ');
                sb.append((ge1) this.A);
                Integer num = (Integer) this.B;
                if (num != null) {
                    str = " error " + num;
                } else {
                    str = "";
                }
                sb.append(str);
                sb.append(str2 != null ? ": ".concat(str2) : "");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void w(vi4 vi4Var, xh0 xh0Var) {
        ((bo0) this.y).w(vi4Var, xh0Var);
    }

    public k71(xa xaVar, ya yaVar, ya yaVar2, ya yaVar3, ya yaVar4) {
        this.x = 4;
        this.y = xaVar;
        this.z = yaVar;
        this.A = yaVar2;
        this.B = yaVar3;
        this.C = yaVar4;
    }

    public /* synthetic */ k71() {
        this.x = 5;
    }

    public k71(ax5 ax5Var, d66 d66Var, nt0 nt0Var) {
        this.x = 7;
        this.y = ax5Var;
        this.z = d66Var;
        this.A = nt0Var;
        this.B = qs5.a(Integer.MAX_VALUE, null, 6);
        this.C = new ni4();
        qj8.q(nt0Var, null, null, new mp6(2, null, this), 3);
    }

    public k71(dt7 dt7Var, dg5 dg5Var, ge1 ge1Var, Integer num, String str) {
        this.x = 8;
        dg5Var.getClass();
        this.y = dt7Var;
        this.z = dg5Var;
        this.A = ge1Var;
        this.B = num;
        this.C = str;
    }

    public k71(k45 k45Var, hb hbVar, Bitmap.Config config, uj6 uj6Var) {
        this.x = 0;
        config.getClass();
        this.y = k45Var;
        this.z = hbVar;
        this.A = config;
        this.B = uj6Var;
        this.C = new SparseArray();
    }

    public k71(Map map) {
        this.x = 6;
        map.getClass();
        this.y = new LinkedHashMap(map);
        this.z = new LinkedHashMap();
        this.A = new LinkedHashMap();
        this.B = new LinkedHashMap();
        this.C = new cg2(1, this);
    }

    public k71(c95 c95Var, dk4 dk4Var, w10 w10Var, dk2 dk2Var) {
        this.x = 1;
        dk4Var.getClass();
        this.y = c95Var;
        this.z = dk4Var;
        this.A = w10Var;
        this.B = dk2Var;
        this.C = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
    }

    public k71(bo0 bo0Var, bo0 bo0Var2, vi4 vi4Var, ArrayList arrayList) {
        this.x = 2;
        this.z = bo0Var;
        this.A = bo0Var2;
        this.B = vi4Var;
        this.C = arrayList;
        this.y = bo0Var;
    }
}
