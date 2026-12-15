package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.clipboard.GetStringOptions;
import expo.modules.font.RenderToImageOptions;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JavaCallback;
import expo.modules.kotlin.jni.PromiseImpl;
import expo.modules.kotlin.types.Either;
import expo.modules.video.player.VideoPlayer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nd2 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ hf4 y;

    public /* synthetic */ nd2(hf4 hf4Var, int i) {
        this.x = i;
        this.y = hf4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invoke(Object obj, Object obj2) throws vv1, UnexpectedException {
        float f;
        tn5 reactDelegate;
        NativeModulesProxy nativeModulesProxy;
        int i = this.x;
        hf4 hf4Var = this.y;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                cd5 cd5Var = (cd5) obj2;
                objArr.getClass();
                cd5Var.getClass();
                Object obj3 = objArr[0];
                RenderToImageOptions renderToImageOptions = (RenderToImageOptions) objArr[1];
                String str = (String) obj3;
                ko5 ko5Var = ko5.e;
                String fontFamily = renderToImageOptions.getFontFamily();
                od2 od2Var = (od2) hf4Var;
                ReactApplicationContext reactApplicationContextF = od2Var.getAppContext().b.f();
                if (reactApplicationContextF == null) {
                    of7.o();
                    return null;
                }
                AssetManager assets = reactApplicationContextF.getAssets();
                ko5Var.getClass();
                fontFamily.getClass();
                Typeface typefaceB = ko5Var.b(fontFamily, new jo5(0, -1), assets);
                ReactApplicationContext reactApplicationContextF2 = od2Var.getAppContext().b.f();
                if (reactApplicationContextF2 == null) {
                    of7.o();
                    return null;
                }
                float f2 = reactApplicationContextF2.getResources().getDisplayMetrics().density;
                float size = renderToImageOptions.getSize() * f2;
                Float lineHeight = renderToImageOptions.getLineHeight();
                Float fValueOf = lineHeight != null ? Float.valueOf(lineHeight.floatValue() * f2) : null;
                Paint paint = new Paint();
                paint.setTypeface(typefaceB);
                paint.setColor(renderToImageOptions.getColor());
                paint.setTextSize(size);
                paint.setAntiAlias(true);
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(paint.measureText(str)), (int) (fValueOf != null ? fValueOf.floatValue() : (float) Math.ceil(fontMetrics.descent - fontMetrics.ascent)), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                if (fValueOf != null) {
                    float fFloatValue = fValueOf.floatValue();
                    float f3 = fontMetrics.descent;
                    float f4 = fontMetrics.ascent;
                    f = ((fFloatValue - (f3 - f4)) / 2.0f) - f4;
                } else {
                    f = -fontMetrics.ascent;
                }
                canvas.drawText(str, 0.0f, f, paint);
                ReactApplicationContext reactApplicationContextF3 = od2Var.getAppContext().b.f();
                if (reactApplicationContextF3 == null) {
                    of7.o();
                    return null;
                }
                File file = new File(reactApplicationContextF3.getCacheDir(), UUID.randomUUID() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                        cd5Var.h(x14.U(new Pair[]{new Pair("uri", Uri.fromFile(file).toString()), new Pair("width", Float.valueOf(bitmapCreateBitmap.getWidth() / f2)), new Pair("height", Float.valueOf(bitmapCreateBitmap.getHeight() / f2)), new Pair("scale", Float.valueOf(f2))}));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            qj8.f(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException e) {
                    String absolutePath = file.getAbsolutePath();
                    absolutePath.getClass();
                    cd5Var.g(new xc6("Could not save image to '" + absolutePath + "'", e));
                }
                return Unit.INSTANCE;
            case 1:
                cd5 cd5Var2 = (cd5) obj2;
                ((Object[]) obj).getClass();
                cd5Var2.getClass();
                lj0 lj0Var = (lj0) hf4Var;
                ClipData.Item itemA = lj0.a(lj0Var, lj0Var.b());
                int i2 = hj0.a[((GetStringOptions) cd5Var2).getPreferredFormat().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        c82.b();
                        return null;
                    }
                    if (itemA != null) {
                        itemA.coerceToHtmlText(lj0Var.c());
                    }
                } else if (itemA != null) {
                    ReactApplicationContext reactApplicationContextC = lj0Var.c();
                    String str2 = mj0.a;
                    if (itemA.getText() != null || itemA.getHtmlText() == null) {
                        itemA.coerceToText(reactApplicationContextC).toString();
                    } else {
                        String htmlText = itemA.getHtmlText();
                        htmlText.getClass();
                        Spanned spannedFromHtml = Html.fromHtml(htmlText, 0);
                        spannedFromHtml.getClass();
                        char[] cArr = new char[spannedFromHtml.length()];
                        TextUtils.getChars(spannedFromHtml, 0, spannedFromHtml.length(), cArr, 0);
                        new String(cArr);
                    }
                }
                return Unit.INSTANCE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                cd5 cd5Var3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                cd5Var3.getClass();
                Activity activityI = ((wu0) hf4Var).getAppContext().i();
                qm5 qm5Var = activityI instanceof qm5 ? (qm5) activityI : null;
                if (qm5Var != null && (reactDelegate = qm5Var.W.getReactDelegate()) != null) {
                    reactDelegate.d();
                }
                return Unit.INSTANCE;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                cd5 cd5Var4 = (cd5) obj2;
                ((Object[]) obj).getClass();
                cd5Var4.getClass();
                ((bh1) hf4Var).a().getApplicationContext().getPackageManager().hasSystemFeature((String) cd5Var4);
                return Unit.INSTANCE;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                Object[] objArr2 = (Object[]) obj;
                cd5 cd5Var5 = (cd5) obj2;
                objArr2.getClass();
                cd5Var5.getClass();
                Object obj4 = objArr2[0];
                Object obj5 = objArr2[1];
                ReadableArray readableArray = (ReadableArray) objArr2[2];
                String str3 = (String) obj5;
                String str4 = (String) obj4;
                ed5 ed5Var = new ed5(cd5Var5 instanceof PromiseImpl ? new d70(1, ((PromiseImpl) cd5Var5).i(), JavaCallback.class, "invoke", "invoke(Ljava/lang/Object;)V", 0, 11) : new d70(1, cd5Var5, cd5.class, "resolve", "resolve(Ljava/lang/Object;)V", 0, 12), cd5Var5);
                WeakReference weakReference = ((ek4) hf4Var).getAppContext().k;
                if (weakReference == null || (nativeModulesProxy = (NativeModulesProxy) weakReference.get()) == null) {
                    throw new UnexpectedException("The legacy modules proxy holder has been lost", null);
                }
                nativeModulesProxy.callMethod(str4, str3, readableArray, ed5Var);
                return Unit.INSTANCE;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                Object[] objArr3 = (Object[]) obj;
                cd5 cd5Var6 = (cd5) obj2;
                objArr3.getClass();
                cd5Var6.getClass();
                Object obj6 = objArr3[0];
                String str5 = (String) objArr3[1];
                String str6 = (String) obj6;
                fq4 fq4Var = (fq4) hf4Var;
                ReactApplicationContext reactApplicationContextF4 = fq4Var.getAppContext().b.f();
                Context applicationContext = reactApplicationContextF4 != null ? reactApplicationContextF4.getApplicationContext() : null;
                if (applicationContext == null) {
                    cd5Var6.a(false);
                } else {
                    fq4Var.a.execute(new eq4(fq4Var, applicationContext, str6, str5, cd5Var6));
                }
                return Unit.INSTANCE;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                cd5 cd5Var7 = (cd5) obj2;
                ((Object[]) obj).getClass();
                cd5Var7.getClass();
                ku6 ku6Var = (ku6) hf4Var;
                int iOrdinal = ku6Var.c.ordinal();
                if (iOrdinal == 0) {
                    ku6Var.b.add(cd5Var7);
                    ku6Var.a();
                } else if (iOrdinal == 1) {
                    cd5Var7.f(ku6Var.b());
                } else {
                    if (iOrdinal != 2) {
                        c82.b();
                        return null;
                    }
                    cd5Var7.f(dr1.x);
                }
                return Unit.INSTANCE;
            default:
                Object[] objArr4 = (Object[]) obj;
                cd5 cd5Var8 = (cd5) obj2;
                objArr4.getClass();
                cd5Var8.getClass();
                ((su7) hf4Var).a((VideoPlayer) objArr4[0], (Either) objArr4[1], cd5Var8);
                return Unit.INSTANCE;
        }
    }
}
