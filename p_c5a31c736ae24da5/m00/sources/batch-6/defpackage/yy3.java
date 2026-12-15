package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yy3 {
    public final WeakReference a;
    public boolean b;
    public String c;
    public ImageView.ScaleType d;
    public String e;
    public Boolean f;
    public Boolean g;
    public Boolean h;
    public ReadableArray i;
    public ReadableArray j;
    public k16 k;
    public Integer l;
    public String m;
    public String n;
    public String o;
    public Float p;
    public Boolean q;
    public Boolean r;
    public Float s;

    public yy3(ry3 ry3Var) {
        ry3Var.getClass();
        this.a = new WeakReference(ry3Var);
        ry3Var.setFontAssetDelegate(new xy3(ry3Var));
    }

    public final void a() {
        int iIntValue;
        List listS;
        Collection collectionX0;
        Object z46Var;
        ry3 ry3Var = (ry3) this.a.get();
        if (ry3Var == null) {
            return;
        }
        oz3 oz3Var = ry3Var.E;
        ReadableArray readableArray = this.j;
        if (readableArray != null && readableArray.size() > 0) {
            t87 t87Var = new t87(ry3Var);
            int size = readableArray.size();
            for (int i = 0; i < size; i++) {
                ReadableMap map = readableArray.getMap(i);
                if (map != null) {
                    t87Var.a.put(map.getString("find"), map.getString("replace"));
                    ry3 ry3Var2 = t87Var.b;
                    if (ry3Var2 != null) {
                        ry3Var2.invalidate();
                    }
                }
            }
            ry3Var.setTextDelegate(t87Var);
        }
        String str = this.m;
        if (str != null) {
            ry3Var.f(new ByteArrayInputStream(str.getBytes()), String.valueOf(str.hashCode()));
            this.m = null;
        }
        String str2 = this.n;
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                ry3Var.f(new FileInputStream(file), String.valueOf(str2.hashCode()));
            } else {
                ry3Var.h(str2, String.valueOf(str2.hashCode()));
            }
            this.n = null;
        }
        String str3 = this.o;
        if (str3 != null) {
            File file2 = new File(str3);
            if (file2.exists()) {
                ry3Var.g(new ZipInputStream(new FileInputStream(file2)), String.valueOf(str3.hashCode()));
                this.o = null;
                return;
            }
            try {
                z46Var = Uri.parse(str3).getScheme();
            } catch (Throwable th) {
                z46Var = new z46(th);
            }
            if (z46Var instanceof z46) {
                z46Var = null;
            }
            String str4 = (String) z46Var;
            if (str4 != null) {
                if (str4.equals("file")) {
                    String path = Uri.parse(str3).getPath();
                    if (path != null) {
                        ry3Var.g(new ZipInputStream(new FileInputStream(new File(path))), String.valueOf(str3.hashCode()));
                    } else {
                        Log.w("lottie-react-native", "URI path is null for asset: ".concat(str3));
                    }
                } else {
                    ry3Var.setAnimationFromUrl(str3);
                }
                this.o = null;
                return;
            }
            int identifier = ry3Var.getResources().getIdentifier(str3, "raw", ry3Var.getContext().getPackageName());
            if (identifier == 0) {
                g12.g("ReactNative", "Animation for " + str3 + " was not found in raw resources");
                return;
            }
            ry3Var.setAnimation(identifier);
            this.b = false;
            this.o = null;
        }
        if (this.b) {
            ry3Var.setAnimation(this.c);
            this.b = false;
        }
        Float f = this.p;
        if (f != null) {
            ry3Var.setProgress(f.floatValue());
            this.p = null;
        }
        Boolean bool = this.q;
        if (bool != null) {
            ry3Var.setRepeatCount(bool.booleanValue() ? -1 : 0);
            this.q = null;
        }
        Boolean bool2 = this.r;
        if (bool2 != null && bool2.booleanValue() && !oz3Var.j()) {
            ry3Var.e();
        }
        Float f2 = this.s;
        if (f2 != null) {
            ry3Var.setSpeed(f2.floatValue());
            this.s = null;
        }
        ImageView.ScaleType scaleType = this.d;
        if (scaleType != null) {
            ry3Var.setScaleType(scaleType);
            this.d = null;
        }
        k16 k16Var = this.k;
        if (k16Var != null) {
            ry3Var.setRenderMode(k16Var);
            this.k = null;
        }
        Integer num = this.l;
        if (num != null) {
            ry3Var.setLayerType(num.intValue(), null);
        }
        String str5 = this.e;
        if (str5 != null) {
            ry3Var.setImageAssetsFolder(str5);
            this.e = null;
        }
        Boolean bool3 = this.f;
        if (bool3 != null) {
            ry3Var.d(bool3.booleanValue());
            this.f = null;
        }
        Boolean bool4 = this.g;
        if (bool4 != null) {
            ry3Var.setApplyingOpacityToLayersEnabled(bool4.booleanValue());
            this.g = null;
        }
        Boolean bool5 = this.h;
        if (bool5 != null) {
            ry3Var.setSafeMode(bool5.booleanValue());
            this.h = null;
        }
        ReadableArray readableArray2 = this.i;
        if (readableArray2 == null || readableArray2.size() <= 0) {
            return;
        }
        int size2 = readableArray2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ReadableMap map2 = readableArray2.getMap(i2);
            if (map2 != null) {
                if (map2.getType("color") == ReadableType.Map) {
                    ReadableMap map3 = map2.getMap("color");
                    Context context = ry3Var.getContext();
                    context.getClass();
                    Integer color = ColorPropConverter.getColor(map3, context);
                    iIntValue = color != null ? color.intValue() : 0;
                } else {
                    iIntValue = map2.getInt("color");
                }
                String strT = dr0.t(map2.getString("keypath"), ".**");
                String strQuote = Pattern.quote(".");
                strQuote.getClass();
                Pattern patternCompile = Pattern.compile(strQuote);
                patternCompile.getClass();
                m17.B0(0);
                Matcher matcher = patternCompile.matcher(strT);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    int iEnd = 0;
                    do {
                        arrayList.add(strT.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(strT.subSequence(iEnd, strT.length()).toString());
                    listS = arrayList;
                } else {
                    listS = hl0.S(strT.toString());
                }
                if (listS.isEmpty()) {
                    collectionX0 = dr1.x;
                    break;
                }
                ListIterator listIterator = listS.listIterator(listS.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (((String) listIterator.previous()).length() != 0) {
                            collectionX0 = gl0.X0(listIterator.nextIndex() + 1, listS);
                            break;
                        }
                    } else {
                        collectionX0 = dr1.x;
                        break;
                    }
                }
                String[] strArr = (String[]) collectionX0.toArray(new String[0]);
                oz3Var.a(new xk3((String[]) Arrays.copyOf(strArr, strArr.length)), uz3.I, new s58(new sp6(iIntValue)));
            }
        }
    }
}
