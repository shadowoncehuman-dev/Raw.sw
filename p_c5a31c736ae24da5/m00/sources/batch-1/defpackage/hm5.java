package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.security.identity.IdentityCredential;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.EditText;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider;
import expo.modules.video.records.VideoEventPayload;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class hm5 implements sr1, io0, ReactNativeFeatureFlagsProvider {
    public static final gz a = new gz();
    public static final ra4 b = new ra4(6);
    public static final ta4 c = new ta4(6);
    public static final de4 d = new de4(6);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void E(View view, ReadableArray readableArray, Boolean bool) {
        Paint paint;
        ColorMatrix colorMatrix;
        ColorMatrix colorMatrixF;
        if (Build.VERSION.SDK_INT >= 31) {
            ym.w(view);
        }
        int i = 0;
        if (readableArray == null) {
            paint = null;
        } else {
            if (readableArray.size() != 0) {
                int size = readableArray.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        ReadableMap map = readableArray.getMap(i2);
                        if (map == null) {
                            a66.m("Required value was null.");
                            return;
                        }
                        String key = map.getEntryIterator().next().getKey();
                        if (!t73.d(key, "blur") && !t73.d(key, "dropShadow")) {
                            i2++;
                        }
                    } else {
                        paint = new Paint();
                        ColorMatrix colorMatrix2 = new ColorMatrix();
                        int size2 = readableArray.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            ReadableMap map2 = readableArray.getMap(i3);
                            if (map2 == null) {
                                a66.m("Required value was null.");
                                return;
                            }
                            Map.Entry<String, Object> next = map2.getEntryIterator().next();
                            String key2 = next.getKey();
                            Object value = next.getValue();
                            value.getClass();
                            float fDoubleValue = (float) ((Double) value).doubleValue();
                            switch (key2.hashCode()) {
                                case -2114203985:
                                    if (key2.equals("saturate")) {
                                        colorMatrix = new ColorMatrix();
                                        colorMatrix.setSaturation(fDoubleValue);
                                        colorMatrixF = colorMatrix;
                                        colorMatrix2.preConcat(colorMatrixF);
                                    } else {
                                        p70.s("Invalid color matrix filter: ".concat(key2));
                                    }
                                    break;
                                case -1267206133:
                                    if (key2.equals("opacity")) {
                                        colorMatrix = new ColorMatrix();
                                        colorMatrix.setScale(1.0f, 1.0f, 1.0f, fDoubleValue);
                                        colorMatrixF = colorMatrix;
                                        colorMatrix2.preConcat(colorMatrixF);
                                    } else {
                                        p70.s("Invalid color matrix filter: ".concat(key2));
                                    }
                                    break;
                                case -1183703082:
                                    if (key2.equals("invert")) {
                                        colorMatrixF = yi.f(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixF);
                                    } else {
                                        p70.s("Invalid color matrix filter: ".concat(key2));
                                    }
                                    break;
                                case -905411385:
                                    if (key2.equals("grayscale")) {
                                        colorMatrixF = yi.d(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixF);
                                    } else {
                                        p70.s("Invalid color matrix filter: ".concat(key2));
                                    }
                                    break;
                                case -566947070:
                                    if (key2.equals("contrast")) {
                                        colorMatrixF = yi.c(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixF);
                                    } else {
                                        p70.s("Invalid color matrix filter: ".concat(key2));
                                    }
                                    break;
                                case 109324790:
                                    if (key2.equals("sepia")) {
                                        colorMatrixF = yi.g(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixF);
                                    } else {
                                        p70.s("Invalid color matrix filter: ".concat(key2));
                                    }
                                    break;
                                case 648162385:
                                    if (key2.equals("brightness")) {
                                        colorMatrix = new ColorMatrix();
                                        colorMatrix.setScale(fDoubleValue, fDoubleValue, fDoubleValue, 1.0f);
                                        colorMatrixF = colorMatrix;
                                        colorMatrix2.preConcat(colorMatrixF);
                                    } else {
                                        p70.s("Invalid color matrix filter: ".concat(key2));
                                    }
                                    break;
                                case 650888307:
                                    if (key2.equals("hueRotate")) {
                                        colorMatrixF = yi.e(fDoubleValue);
                                        colorMatrix2.preConcat(colorMatrixF);
                                    } else {
                                        p70.s("Invalid color matrix filter: ".concat(key2));
                                    }
                                    break;
                                default:
                                    p70.s("Invalid color matrix filter: ".concat(key2));
                                    break;
                            }
                            return;
                        }
                        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 31) {
                ym.x(view, yi.k(readableArray));
            }
            paint = null;
        }
        if (paint != null) {
            view.setLayerType(2, paint);
            return;
        }
        if (bool != null && bool.booleanValue()) {
            i = 2;
        }
        view.setLayerType(i, null);
    }

    public static void F(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        int i4;
        int i5;
        int i6;
        int[] iArr3 = new int[i3];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int i7 = 0;
        for (int i8 = 0; i8 < i3; i8++) {
            int i9 = iArr2[i8];
            iArr4[i9] = iArr4[i9] + 1;
        }
        iArr5[1] = 0;
        int i10 = 1;
        while (i10 < 15) {
            int i11 = i10 + 1;
            iArr5[i11] = iArr5[i10] + iArr4[i10];
            i10 = i11;
        }
        for (int i12 = 0; i12 < i3; i12++) {
            int i13 = iArr2[i12];
            if (i13 != 0) {
                int i14 = iArr5[i13];
                iArr5[i13] = i14 + 1;
                iArr3[i14] = i12;
            }
        }
        int i15 = 1 << i2;
        if (iArr5[15] == 1) {
            for (int i16 = 0; i16 < i15; i16++) {
                iArr[i + i16] = iArr3[0];
            }
            return;
        }
        int i17 = 2;
        int i18 = 2;
        int i19 = 0;
        int i20 = 1;
        while (i20 <= i2) {
            while (iArr4[i20] > 0) {
                int i21 = i + i7;
                int i22 = i19 + 1;
                int i23 = (i20 << 16) | iArr3[i19];
                int i24 = i15;
                do {
                    i24 -= i18;
                    iArr[i21 + i24] = i23;
                } while (i24 > 0);
                int i25 = 1 << (i20 - 1);
                while ((i7 & i25) != 0) {
                    i25 >>= 1;
                }
                i7 = (i7 & (i25 - 1)) + i25;
                iArr4[i20] = iArr4[i20] - 1;
                i19 = i22;
            }
            i20++;
            i18 <<= 1;
        }
        int i26 = i15 - 1;
        int i27 = i2 + 1;
        int i28 = -1;
        int i29 = i;
        while (i27 <= 15) {
            while (iArr4[i27] > 0) {
                int i30 = i7 & i26;
                if (i30 != i28) {
                    int i31 = i29 + i15;
                    int i32 = 1 << (i27 - i2);
                    int i33 = i27;
                    while (i33 < 15) {
                        int i34 = i32 - iArr4[i33];
                        if (i34 <= 0) {
                            break;
                        }
                        i33++;
                        i32 = i34 << 1;
                    }
                    int i35 = i33 - i2;
                    iArr[i + i30] = ((i35 + i2) << 16) | ((i31 - i) - i30);
                    i4 = i30;
                    i6 = i31;
                    i5 = 1 << i35;
                } else {
                    i4 = i28;
                    i5 = i15;
                    i6 = i29;
                }
                int i36 = i6 + (i7 >> i2);
                int i37 = i19 + 1;
                int i38 = ((i27 - i2) << 16) | iArr3[i19];
                int i39 = i5;
                do {
                    i39 -= i17;
                    iArr[i36 + i39] = i38;
                } while (i39 > 0);
                int i40 = 1 << (i27 - 1);
                while ((i7 & i40) != 0) {
                    i40 >>= 1;
                }
                i7 = (i7 & (i40 - 1)) + i40;
                iArr4[i27] = iArr4[i27] - 1;
                i15 = i5;
                i29 = i6;
                i28 = i4;
                i19 = i37;
            }
            i27++;
            i17 <<= 1;
        }
    }

    public static boolean G(or0 or0Var) {
        int[] iArr = or0Var.p0;
        int i = iArr[0];
        int i2 = iArr[1];
        or0 or0Var2 = or0Var.T;
        pr0 pr0Var = or0Var2 != null ? (pr0) or0Var2 : null;
        if (pr0Var != null) {
            int i3 = ((or0) pr0Var).p0[0];
        }
        if (pr0Var != null) {
            int i4 = ((or0) pr0Var).p0[1];
        }
        boolean z = i == 1 || or0Var.A() || i == 2 || (i == 3 && or0Var.r == 0 && or0Var.W == 0.0f && or0Var.t(0)) || (i == 3 && or0Var.r == 1 && or0Var.u(0, or0Var.q()));
        boolean z2 = i2 == 1 || or0Var.B() || i2 == 2 || (i2 == 3 && or0Var.s == 0 && or0Var.W == 0.0f && or0Var.t(1)) || (i2 == 3 && or0Var.s == 1 && or0Var.u(1, or0Var.k()));
        return (or0Var.W > 0.0f && (z || z2)) || (z && z2);
    }

    public static final yc6 H(ei4 ei4Var) {
        LinkedHashMap linkedHashMap = ei4Var.a;
        fd6 fd6Var = (fd6) linkedHashMap.get(b);
        Bundle bundle = null;
        if (fd6Var == null) {
            p70.s("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        zx7 zx7Var = (zx7) linkedHashMap.get(c);
        if (zx7Var == null) {
            p70.s("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) linkedHashMap.get(d);
        String str = (String) linkedHashMap.get(hl0.g);
        if (str == null) {
            p70.s("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        ed6 ed6VarS = fd6Var.h().S();
        bd6 bd6Var = ed6VarS instanceof bd6 ? (bd6) ed6VarS : null;
        if (bd6Var == null) {
            a66.m("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = W(zx7Var).b;
        yc6 yc6Var = (yc6) linkedHashMap2.get(str);
        if (yc6Var != null) {
            return yc6Var;
        }
        bd6Var.b();
        Bundle bundle3 = bd6Var.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = vv.d((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                bd6Var.c = null;
            }
            bundle = bundle4;
        }
        yc6 yc6VarR = lq7.r(bundle, bundle2);
        linkedHashMap2.put(str, yc6VarR);
        return yc6VarR;
    }

    public static void I(String str) {
        if (a0(3, "SoLoader")) {
            Log.d("SoLoader", str);
        }
    }

    public static LinkedHashMap J(String str) {
        Object z46Var;
        str.getClass();
        try {
            rc3 rc3Var = sc3.d;
            rc3Var.getClass();
            z46Var = (md3) rc3Var.b(qd3.a, str);
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (z46Var instanceof z46) {
            z46Var = null;
        }
        md3 md3Var = (md3) z46Var;
        if (md3Var != null) {
            ge3 ge3Var = md3Var instanceof ge3 ? (ge3) md3Var : null;
            if (ge3Var != null) {
                Map map = ge3Var.x;
                LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), O((md3) entry.getValue()));
                }
                return linkedHashMap;
            }
        }
        return null;
    }

    public static final void K(fd6 fd6Var) {
        vq3 vq3Var = fd6Var.j().d;
        if (vq3Var != vq3.y && vq3Var != vq3.z) {
            p70.s("Failed requirement.");
        } else if (fd6Var.h().S() == null) {
            bd6 bd6Var = new bd6(fd6Var.h(), (zx7) fd6Var);
            fd6Var.h().Z("androidx.lifecycle.internal.SavedStateHandlesProvider", bd6Var);
            fd6Var.j().a(new lw5(4, bd6Var));
        }
    }

    public static final void N(File file) throws IOException {
        if (file.isDirectory()) {
            return;
        }
        if (file.isFile()) {
            a66.j(file, "' points to a file, but must point to a directory.", "Path '");
            return;
        }
        if (file.mkdirs()) {
            return;
        }
        String str = file.exists() ? "Path already points to a non-normal file." : "";
        if (file.getParentFile() == null) {
            str = "Parent directory is null.";
        }
        throw new IOException("Couldn't create directory '" + file + "'. " + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Serializable O(md3 md3Var) {
        md3Var.getClass();
        if (md3Var instanceof ce3) {
            return null;
        }
        if (md3Var instanceof me3) {
            me3 me3Var = (me3) md3Var;
            if (me3Var.b()) {
                return me3Var.a();
            }
            x43 x43Var = od3.a;
            Serializable serializableB = e17.b(me3Var.a());
            return (serializableB == null && (serializableB = od3.f(me3Var)) == null && (serializableB = s17.W(me3Var.a())) == null) ? me3Var.a() : serializableB;
        }
        if (md3Var instanceof ge3) {
            Map map = (Map) md3Var;
            LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), O((md3) entry.getValue()));
            }
            return linkedHashMap;
        }
        if (!(md3Var instanceof vc3)) {
            c82.b();
            return null;
        }
        Iterable iterable = (Iterable) md3Var;
        ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(O((md3) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x025b */
    public static ko8 P(String str) throws JSONException {
        JSONObject jSONObject;
        kp6 kp6Var;
        String string;
        JSONObject jSONObject2;
        String string2;
        JSONObject jSONObject3;
        String string3;
        String string4;
        str.getClass();
        JSONObject jSONObject4 = new JSONObject(str);
        if (!jSONObject4.has("extra")) {
            jSONObject = null;
        } else if (JSONObject.class.equals(String.class)) {
            Object string5 = jSONObject4.getString("extra");
            if (string5 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject = (JSONObject) string5;
        } else if (JSONObject.class.equals(Double.class)) {
            jSONObject = (JSONObject) Double.valueOf(jSONObject4.getDouble("extra"));
        } else if (JSONObject.class.equals(Integer.class)) {
            jSONObject = (JSONObject) Integer.valueOf(jSONObject4.getInt("extra"));
        } else if (JSONObject.class.equals(Long.class)) {
            jSONObject = (JSONObject) Long.valueOf(jSONObject4.getLong("extra"));
        } else if (JSONObject.class.equals(Boolean.class)) {
            jSONObject = (JSONObject) Boolean.valueOf(jSONObject4.getBoolean("extra"));
        } else if (JSONObject.class.equals(JSONArray.class)) {
            Object jSONArray = jSONObject4.getJSONArray("extra");
            if (jSONArray == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject = (JSONObject) jSONArray;
        } else if (JSONObject.class.equals(JSONObject.class)) {
            jSONObject = jSONObject4.getJSONObject("extra");
            if (jSONObject == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
        } else {
            Object obj = jSONObject4.get("extra");
            if (obj == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject = (JSONObject) obj;
        }
        if (jSONObject == null) {
            kp6Var = null;
        } else {
            if (!jSONObject.has("signingInfo")) {
                jSONObject3 = null;
            } else if (JSONObject.class.equals(String.class)) {
                Object string6 = jSONObject.getString("signingInfo");
                if (string6 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                jSONObject3 = (JSONObject) string6;
            } else if (JSONObject.class.equals(Double.class)) {
                jSONObject3 = (JSONObject) Double.valueOf(jSONObject.getDouble("signingInfo"));
            } else if (JSONObject.class.equals(Integer.class)) {
                jSONObject3 = (JSONObject) Integer.valueOf(jSONObject.getInt("signingInfo"));
            } else if (JSONObject.class.equals(Long.class)) {
                jSONObject3 = (JSONObject) Long.valueOf(jSONObject.getLong("signingInfo"));
            } else if (JSONObject.class.equals(Boolean.class)) {
                jSONObject3 = (JSONObject) Boolean.valueOf(jSONObject.getBoolean("signingInfo"));
            } else if (JSONObject.class.equals(JSONArray.class)) {
                Object jSONArray2 = jSONObject.getJSONArray("signingInfo");
                if (jSONArray2 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                jSONObject3 = (JSONObject) jSONArray2;
            } else if (JSONObject.class.equals(JSONObject.class)) {
                jSONObject3 = jSONObject.getJSONObject("signingInfo");
                if (jSONObject3 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
            } else {
                Object obj2 = jSONObject.get("signingInfo");
                if (obj2 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                jSONObject3 = (JSONObject) obj2;
            }
            if (jSONObject3 != null) {
                if (String.class.equals(String.class)) {
                    string3 = jSONObject3.getString("projectId");
                    if (string3 == null) {
                        of7.p("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                } else if (String.class.equals(Double.class)) {
                    string3 = (String) Double.valueOf(jSONObject3.getDouble("projectId"));
                } else if (String.class.equals(Integer.class)) {
                    string3 = (String) Integer.valueOf(jSONObject3.getInt("projectId"));
                } else if (String.class.equals(Long.class)) {
                    string3 = (String) Long.valueOf(jSONObject3.getLong("projectId"));
                } else if (String.class.equals(Boolean.class)) {
                    string3 = (String) Boolean.valueOf(jSONObject3.getBoolean("projectId"));
                } else if (String.class.equals(JSONArray.class)) {
                    Object jSONArray3 = jSONObject3.getJSONArray("projectId");
                    if (jSONArray3 == null) {
                        of7.p("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    string3 = (String) jSONArray3;
                } else if (String.class.equals(JSONObject.class)) {
                    Object jSONObject5 = jSONObject3.getJSONObject("projectId");
                    if (jSONObject5 == null) {
                        of7.p("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    string3 = (String) jSONObject5;
                } else {
                    Object obj3 = jSONObject3.get("projectId");
                    if (obj3 == null) {
                        of7.p("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    string3 = (String) obj3;
                }
                if (String.class.equals(String.class)) {
                    string4 = jSONObject3.getString("scopeKey");
                    if (string4 == null) {
                        of7.p("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                } else if (String.class.equals(Double.class)) {
                    string4 = (String) Double.valueOf(jSONObject3.getDouble("scopeKey"));
                } else if (String.class.equals(Integer.class)) {
                    string4 = (String) Integer.valueOf(jSONObject3.getInt("scopeKey"));
                } else if (String.class.equals(Long.class)) {
                    string4 = (String) Long.valueOf(jSONObject3.getLong("scopeKey"));
                } else if (String.class.equals(Boolean.class)) {
                    string4 = (String) Boolean.valueOf(jSONObject3.getBoolean("scopeKey"));
                } else if (String.class.equals(JSONArray.class)) {
                    Object jSONArray4 = jSONObject3.getJSONArray("scopeKey");
                    if (jSONArray4 == null) {
                        of7.p("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    string4 = (String) jSONArray4;
                } else if (String.class.equals(JSONObject.class)) {
                    Object jSONObject6 = jSONObject3.getJSONObject("scopeKey");
                    if (jSONObject6 == null) {
                        of7.p("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    string4 = (String) jSONObject6;
                } else {
                    Object obj4 = jSONObject3.get("scopeKey");
                    if (obj4 == null) {
                        of7.p("null cannot be cast to non-null type kotlin.String");
                        return null;
                    }
                    string4 = (String) obj4;
                }
                kp6Var = new kp6(string3, string4);
            } else {
                kp6Var = null;
            }
        }
        if (String.class.equals(String.class)) {
            string = jSONObject4.getString("type");
            if (string == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
        } else if (String.class.equals(Double.class)) {
            string = (String) Double.valueOf(jSONObject4.getDouble("type"));
        } else if (String.class.equals(Integer.class)) {
            string = (String) Integer.valueOf(jSONObject4.getInt("type"));
        } else if (String.class.equals(Long.class)) {
            string = (String) Long.valueOf(jSONObject4.getLong("type"));
        } else if (String.class.equals(Boolean.class)) {
            string = (String) Boolean.valueOf(jSONObject4.getBoolean("type"));
        } else if (String.class.equals(JSONArray.class)) {
            Object jSONArray5 = jSONObject4.getJSONArray("type");
            if (jSONArray5 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string = (String) jSONArray5;
        } else if (String.class.equals(JSONObject.class)) {
            Object jSONObject7 = jSONObject4.getJSONObject("type");
            if (jSONObject7 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string = (String) jSONObject7;
        } else {
            Object obj5 = jSONObject4.get("type");
            if (obj5 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string = (String) obj5;
        }
        if (string.equals("noUpdateAvailable")) {
            return new pn7(15, kp6Var);
        }
        if (!string.equals("rollBackToEmbedded")) {
            throw new Error("Invalid message messageType: ".concat(string));
        }
        z47 z47Var = tp7.a;
        if (JSONObject.class.equals(String.class)) {
            Object string7 = jSONObject4.getString("parameters");
            if (string7 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject2 = (JSONObject) string7;
        } else if (JSONObject.class.equals(Double.class)) {
            jSONObject2 = (JSONObject) Double.valueOf(jSONObject4.getDouble("parameters"));
        } else if (JSONObject.class.equals(Integer.class)) {
            jSONObject2 = (JSONObject) Integer.valueOf(jSONObject4.getInt("parameters"));
        } else if (JSONObject.class.equals(Long.class)) {
            jSONObject2 = (JSONObject) Long.valueOf(jSONObject4.getLong("parameters"));
        } else if (JSONObject.class.equals(Boolean.class)) {
            jSONObject2 = (JSONObject) Boolean.valueOf(jSONObject4.getBoolean("parameters"));
        } else if (JSONObject.class.equals(JSONArray.class)) {
            Object jSONArray6 = jSONObject4.getJSONArray("parameters");
            if (jSONArray6 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject2 = (JSONObject) jSONArray6;
        } else if (JSONObject.class.equals(JSONObject.class)) {
            jSONObject2 = jSONObject4.getJSONObject("parameters");
            if (jSONObject2 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
        } else {
            Object obj6 = jSONObject4.get("parameters");
            if (obj6 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject2 = (JSONObject) obj6;
        }
        if (String.class.equals(String.class)) {
            string2 = jSONObject2.getString("commitTime");
            if (string2 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
        } else if (String.class.equals(Double.class)) {
            string2 = (String) Double.valueOf(jSONObject2.getDouble("commitTime"));
        } else if (String.class.equals(Integer.class)) {
            string2 = (String) Integer.valueOf(jSONObject2.getInt("commitTime"));
        } else if (String.class.equals(Long.class)) {
            string2 = (String) Long.valueOf(jSONObject2.getLong("commitTime"));
        } else if (String.class.equals(Boolean.class)) {
            string2 = (String) Boolean.valueOf(jSONObject2.getBoolean("commitTime"));
        } else if (String.class.equals(JSONArray.class)) {
            Object jSONArray7 = jSONObject2.getJSONArray("commitTime");
            if (jSONArray7 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string2 = (String) jSONArray7;
        } else if (String.class.equals(JSONObject.class)) {
            Object jSONObject8 = jSONObject2.getJSONObject("commitTime");
            if (jSONObject8 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string2 = (String) jSONObject8;
        } else {
            Object obj7 = jSONObject2.get("commitTime");
            if (obj7 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string2 = (String) obj7;
        }
        return new qn7(tp7.f(string2), kp6Var);
    }

    public static String Q(int i) {
        while (true) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(Long.valueOf(ThreadLocalRandom.current().nextLong()));
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((Number) it.next()).longValue() != 0) {
                        return gl0.H0(arrayList, "", null, null, new kj6(7), 30);
                    }
                }
            }
        }
    }

    public static final m58 R(y58 y58Var) {
        y58Var.getClass();
        return new m58(y58Var.a, y58Var.t);
    }

    public static float U(int i, String[] strArr) {
        float f = Float.parseFloat(strArr[i]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
    }

    public static final cd6 W(zx7 zx7Var) {
        ad6 ad6Var = new ad6();
        cx0 cx0VarD = zx7Var instanceof ar2 ? ((ar2) zx7Var).d() : bx0.b;
        cx0VarD.getClass();
        yx7 yx7VarE = zx7Var.e();
        yx7VarE.getClass();
        return (cd6) new fk6(yx7VarE, ad6Var, cx0VarD).E(iz5.a.b(cd6.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static void X(int i, or0 or0Var, yc5 yc5Var, boolean z) {
        sq0 sq0Var;
        sq0 sq0Var2;
        boolean z2;
        sq0 sq0Var3;
        sq0 sq0Var4;
        if (or0Var.m) {
            return;
        }
        if (!(or0Var instanceof pr0) && or0Var.z() && G(or0Var)) {
            pr0.V(or0Var, yc5Var, new gz());
        }
        sq0 sq0VarI = or0Var.i(2);
        sq0 sq0VarI2 = or0Var.i(4);
        int iD = sq0VarI.d();
        int iD2 = sq0VarI2.d();
        HashSet<sq0> hashSet = sq0VarI.a;
        if (hashSet != null && sq0VarI.c) {
            for (sq0 sq0Var5 : hashSet) {
                or0 or0Var2 = sq0Var5.d;
                int i2 = i + 1;
                boolean zG = G(or0Var2);
                sq0 sq0Var6 = or0Var2.I;
                sq0 sq0Var7 = or0Var2.K;
                if (or0Var2.z() && zG) {
                    z2 = true;
                    pr0.V(or0Var2, yc5Var, new gz());
                } else {
                    z2 = true;
                }
                boolean z3 = ((sq0Var5 == sq0Var6 && (sq0Var4 = sq0Var7.f) != null && sq0Var4.c) || (sq0Var5 == sq0Var7 && (sq0Var3 = sq0Var6.f) != null && sq0Var3.c)) ? z2 : false;
                int i3 = or0Var2.p0[0];
                if (i3 != 3 || zG) {
                    if (!or0Var2.z()) {
                        if (sq0Var5 == sq0Var6 && sq0Var7.f == null) {
                            int iE = sq0Var6.e() + iD;
                            or0Var2.J(iE, or0Var2.q() + iE);
                            X(i2, or0Var2, yc5Var, z);
                        } else if (sq0Var5 == sq0Var7 && sq0Var6.f == null) {
                            int iE2 = iD - sq0Var7.e();
                            or0Var2.J(iE2 - or0Var2.q(), iE2);
                            X(i2, or0Var2, yc5Var, z);
                        } else if (z3 && !or0Var2.x()) {
                            e0(i2, or0Var2, yc5Var, z);
                        }
                    }
                } else if (i3 == 3 && or0Var2.v >= 0 && or0Var2.u >= 0 && (or0Var2.g0 == 8 || (or0Var2.r == 0 && or0Var2.W == 0.0f))) {
                    if (!or0Var2.x() && !or0Var2.F && z3 && !or0Var2.x()) {
                        f0(i2, or0Var, yc5Var, or0Var2, z);
                    }
                }
            }
        }
        if (or0Var instanceof zp2) {
            return;
        }
        HashSet<sq0> hashSet2 = sq0VarI2.a;
        if (hashSet2 != null && sq0VarI2.c) {
            for (sq0 sq0Var8 : hashSet2) {
                or0 or0Var3 = sq0Var8.d;
                int i4 = i + 1;
                boolean zG2 = G(or0Var3);
                sq0 sq0Var9 = or0Var3.I;
                sq0 sq0Var10 = or0Var3.K;
                if (or0Var3.z() && zG2) {
                    pr0.V(or0Var3, yc5Var, new gz());
                }
                boolean z4 = (sq0Var8 == sq0Var9 && (sq0Var2 = sq0Var10.f) != null && sq0Var2.c) || (sq0Var8 == sq0Var10 && (sq0Var = sq0Var9.f) != null && sq0Var.c);
                int i5 = or0Var3.p0[0];
                if (i5 != 3 || zG2) {
                    if (!or0Var3.z()) {
                        if (sq0Var8 == sq0Var9 && sq0Var10.f == null) {
                            int iE3 = sq0Var9.e() + iD2;
                            or0Var3.J(iE3, or0Var3.q() + iE3);
                            X(i4, or0Var3, yc5Var, z);
                        } else if (sq0Var8 == sq0Var10 && sq0Var9.f == null) {
                            int iE4 = iD2 - sq0Var10.e();
                            or0Var3.J(iE4 - or0Var3.q(), iE4);
                            X(i4, or0Var3, yc5Var, z);
                        } else if (z4 && !or0Var3.x()) {
                            e0(i4, or0Var3, yc5Var, z);
                        }
                    }
                } else if (i5 == 3 && or0Var3.v >= 0 && or0Var3.u >= 0) {
                    if (or0Var3.g0 == 8 || (or0Var3.r == 0 && or0Var3.W == 0.0f)) {
                        if (!or0Var3.x() && !or0Var3.F && z4 && !or0Var3.x()) {
                            f0(i4, or0Var, yc5Var, or0Var3, z);
                        }
                    }
                }
            }
        }
        or0Var.m = true;
    }

    public static boolean Y(EditText editText) {
        return editText.getInputType() != 0;
    }

    public static boolean Z(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static boolean a0(int i, String str) {
        return (Build.VERSION.SDK_INT > 25 || str.length() <= 23) ? Log.isLoggable(str, i) : Log.isLoggable(str.substring(0, 23), i);
    }

    public static ba5 b0(y05 y05Var) {
        y05Var.O(1);
        int iD = y05Var.D();
        long j = ((long) y05Var.b) + ((long) iD);
        int i = iD / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long jU = y05Var.u();
            if (jU == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jU;
            jArrCopyOf2[i2] = y05Var.u();
            y05Var.O(2);
        }
        y05Var.O((int) (j - ((long) y05Var.b)));
        return new ba5(jArrCopyOf, jArrCopyOf2);
    }

    public static int c0(Context context, int i, int i2) {
        TypedValue typedValueZ = oc8.z(context, i);
        return (typedValueZ == null || typedValueZ.type != 16) ? i2 : typedValueZ.data;
    }

    public static TimeInterpolator d0(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            p70.s("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!Z(strValueOf, "cubic-bezier") && !Z(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (Z(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return new PathInterpolator(U(0, strArrSplit), U(1, strArrSplit), U(2, strArrSplit), U(3, strArrSplit));
            }
            c82.h(strArrSplit.length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
            return null;
        }
        if (!Z(strValueOf, "path")) {
            p70.s("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        try {
            v15.b(u53.j(strSubstring), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e) {
            a66.h("Error in parsing ".concat(strSubstring), e);
            return null;
        }
    }

    public static void e0(int i, or0 or0Var, yc5 yc5Var, boolean z) {
        float f = or0Var.d0;
        sq0 sq0Var = or0Var.I;
        int iD = sq0Var.f.d();
        sq0 sq0Var2 = or0Var.K;
        int iD2 = sq0Var2.f.d();
        int iE = sq0Var.e() + iD;
        int iE2 = iD2 - sq0Var2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iQ = or0Var.q();
        int i2 = (iD2 - iD) - iQ;
        if (iD > iD2) {
            i2 = (iD - iD2) - iQ;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + iD;
        int i4 = i3 + iQ;
        if (iD > iD2) {
            i4 = i3 - iQ;
        }
        or0Var.J(i3, i4);
        X(i + 1, or0Var, yc5Var, z);
    }

    public static void f0(int i, or0 or0Var, yc5 yc5Var, or0 or0Var2, boolean z) {
        float f = or0Var2.d0;
        sq0 sq0Var = or0Var2.I;
        int iE = sq0Var.e() + sq0Var.f.d();
        sq0 sq0Var2 = or0Var2.K;
        int iD = sq0Var2.f.d() - sq0Var2.e();
        if (iD >= iE) {
            int iQ = or0Var2.q();
            if (or0Var2.g0 != 8) {
                int i2 = or0Var2.r;
                if (i2 == 2) {
                    iQ = (int) (or0Var2.d0 * 0.5f * (or0Var instanceof pr0 ? or0Var.q() : or0Var.T.q()));
                } else if (i2 == 0) {
                    iQ = iD - iE;
                }
                iQ = Math.max(or0Var2.u, iQ);
                int i3 = or0Var2.v;
                if (i3 > 0) {
                    iQ = Math.min(i3, iQ);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iQ)) + 0.5f));
            or0Var2.J(i4, iQ + i4);
            X(i + 1, or0Var2, yc5Var, z);
        }
    }

    public static void g0(int i, or0 or0Var, yc5 yc5Var) {
        float f = or0Var.e0;
        sq0 sq0Var = or0Var.J;
        int iD = sq0Var.f.d();
        sq0 sq0Var2 = or0Var.L;
        int iD2 = sq0Var2.f.d();
        int iE = sq0Var.e() + iD;
        int iE2 = iD2 - sq0Var2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iK = or0Var.k();
        int i2 = (iD2 - iD) - iK;
        if (iD > iD2) {
            i2 = (iD - iD2) - iK;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = iD + i3;
        int i5 = i4 + iK;
        if (iD > iD2) {
            i4 = iD - i3;
            i5 = i4 - iK;
        }
        or0Var.K(i4, i5);
        l0(i + 1, or0Var, yc5Var);
    }

    public static void h0(int i, or0 or0Var, yc5 yc5Var, or0 or0Var2) {
        float f = or0Var2.e0;
        sq0 sq0Var = or0Var2.J;
        int iE = sq0Var.e() + sq0Var.f.d();
        sq0 sq0Var2 = or0Var2.L;
        int iD = sq0Var2.f.d() - sq0Var2.e();
        if (iD >= iE) {
            int iK = or0Var2.k();
            if (or0Var2.g0 != 8) {
                int i2 = or0Var2.s;
                if (i2 == 2) {
                    iK = (int) (f * 0.5f * (or0Var instanceof pr0 ? or0Var.k() : or0Var.T.k()));
                } else if (i2 == 0) {
                    iK = iD - iE;
                }
                iK = Math.max(or0Var2.x, iK);
                int i3 = or0Var2.y;
                if (i3 > 0) {
                    iK = Math.min(i3, iK);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iK)) + 0.5f));
            or0Var2.K(i4, iK + i4);
            l0(i + 1, or0Var2, yc5Var);
        }
    }

    public static Bitmap i0(byte[] bArr) {
        float f;
        float f2;
        o66 o66Var;
        float[] fArr;
        int i;
        int i2;
        int i3;
        float[] fArr2;
        int i4;
        boolean z;
        int i5 = 0;
        int i6 = (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
        int i7 = 3;
        int i8 = (bArr[3] & 255) | ((bArr[4] & 255) << 8);
        float f3 = (i6 & 63) / 63.0f;
        float f4 = 1.0f;
        float f5 = (((i6 >> 6) & 63) / 31.5f) - 1.0f;
        float f6 = (((i6 >> 12) & 63) / 31.5f) - 1.0f;
        float f7 = ((i6 >> 18) & 31) / 31.0f;
        boolean z2 = (i6 >> 23) != 0;
        float f8 = ((i8 >> 3) & 63) / 63.0f;
        float f9 = ((i8 >> 9) & 63) / 63.0f;
        boolean z3 = (i8 >> 15) != 0;
        int iMax = Math.max(3, z3 ? z2 ? 5 : 7 : i8 & 7);
        int iMax2 = Math.max(3, z3 ? i8 & 7 : z2 ? 5 : 7);
        if (z2) {
            f = 15.0f;
            f2 = (bArr[5] & 15) / 15.0f;
        } else {
            f = 15.0f;
            f2 = 1.0f;
        }
        float f10 = ((bArr[5] >> 4) & 15) / f;
        int i9 = z2 ? 6 : 5;
        int i10 = 0;
        while (i10 < iMax2) {
            float f11 = f4;
            for (int i11 = i10 > 0 ? 0 : 1; i11 * iMax2 < (iMax2 - i10) * iMax; i11++) {
                i5++;
            }
            i10++;
            f4 = f11;
        }
        float f12 = f4;
        float[] fArr3 = new float[i5];
        int i12 = 0;
        int i13 = 0;
        while (i12 < i7) {
            int i14 = i12 > 0 ? 0 : 1;
            while (true) {
                i4 = i7;
                z = z2;
                if (i14 * 3 < (3 - i12) * 3) {
                    i13++;
                    i14++;
                    i7 = i4;
                    z2 = z;
                }
            }
            i12++;
            i7 = i4;
            z2 = z;
        }
        boolean z4 = z2;
        float[] fArr4 = new float[i13];
        int i15 = i7;
        int i16 = 0;
        int i17 = 0;
        while (i16 < i15) {
            int i18 = i16 > 0 ? 0 : 1;
            while (true) {
                fArr2 = fArr3;
                if (i18 * 3 < (3 - i16) * 3) {
                    i17++;
                    i18++;
                    fArr3 = fArr2;
                    i15 = 3;
                }
            }
            i16++;
            fArr3 = fArr2;
            i15 = 3;
        }
        float[] fArr5 = fArr3;
        float[] fArr6 = new float[i17];
        int i19 = 0;
        int i20 = 0;
        while (i19 < i5) {
            fArr5[i19] = ((((bArr[i9 + (i20 >> 1)] >> ((i20 & 1) << 2)) & 15) / 7.5f) - f12) * f7;
            i20++;
            i19++;
            i5 = i5;
        }
        float f13 = f8 * 1.25f;
        for (int i21 = 0; i21 < i13; i21++) {
            fArr4[i21] = ((((bArr[i9 + (i20 >> 1)] >> ((i20 & 1) << 2)) & 15) / 7.5f) - f12) * f13;
            i20++;
        }
        float f14 = f9 * 1.25f;
        for (int i22 = 0; i22 < i17; i22++) {
            fArr6[i22] = ((((bArr[i9 + (i20 >> 1)] >> ((i20 & 1) << 2)) & 15) / 7.5f) - f12) * f14;
            i20++;
        }
        if (z4) {
            o66Var = new o66(3);
            int i23 = 0;
            int i24 = 0;
            while (i23 < 5) {
                for (int i25 = i23 > 0 ? 0 : 1; i25 * 5 < (5 - i23) * 5; i25++) {
                    i24++;
                }
                i23++;
            }
            float[] fArr7 = new float[i24];
            o66Var.y = fArr7;
            int length = fArr7.length;
            for (int i26 = 0; i26 < length; i26++) {
                fArr7[i26] = ((((bArr[i9 + (i20 >> 1)] >> ((i20 & 1) << 2)) & 15) / 7.5f) - f12) * f10;
                i20++;
            }
        } else {
            o66Var = null;
        }
        if (z4) {
            o66Var.getClass();
            fArr = (float[]) o66Var.y;
        } else {
            fArr = null;
        }
        byte b2 = bArr[3];
        boolean z5 = (bArr[2] & 128) != 0;
        boolean z6 = (bArr[4] & 128) != 0;
        float f15 = (z6 ? z5 ? 5 : 7 : b2 & 7) / (z6 ? b2 & 7 : z5 ? 5 : 7);
        int iRound = Math.round(f15 > f12 ? 32.0f : f15 * 32.0f);
        int iRound2 = Math.round(f15 > f12 ? 32.0f / f15 : 32.0f);
        int i27 = iRound * iRound2;
        int i28 = i27 * 4;
        byte[] bArr2 = new byte[i28];
        int iMax3 = Math.max(iMax, z4 ? 5 : 3);
        int iMax4 = Math.max(iMax2, z4 ? 5 : 3);
        float[] fArr8 = new float[iMax3];
        float[] fArr9 = fArr;
        float[] fArr10 = new float[iMax4];
        int i29 = 0;
        int i30 = 0;
        while (i29 < iRound2) {
            float[] fArr11 = fArr6;
            int i31 = 0;
            while (i31 < iRound) {
                int i32 = iMax;
                int i33 = 0;
                while (i33 < iMax3) {
                    fArr8[i33] = (float) Math.cos((3.141592653589793d / ((double) iRound)) * ((double) (i31 + 0.5f)) * ((double) i33));
                    i33++;
                    f3 = f3;
                    f2 = f2;
                }
                float f16 = f3;
                float f17 = f2;
                int i34 = 0;
                while (i34 < iMax4) {
                    fArr10[i34] = (float) Math.cos((3.141592653589793d / ((double) iRound2)) * ((double) (i29 + 0.5f)) * ((double) i34));
                    i34++;
                    i31 = i31;
                    i29 = i29;
                }
                int i35 = i29;
                int i36 = i31;
                float f18 = f16;
                int i37 = 0;
                int i38 = 0;
                while (i37 < iMax2) {
                    float f19 = fArr10[i37] * 2.0f;
                    int i39 = i37 > 0 ? 0 : 1;
                    int i40 = i37;
                    while (true) {
                        i3 = i38;
                        if (i39 * iMax2 < (iMax2 - i40) * i32) {
                            f18 += fArr5[i3] * fArr8[i39] * f19;
                            i39++;
                            i38 = i3 + 1;
                        }
                    }
                    i37 = i40 + 1;
                    i38 = i3;
                }
                float f20 = f5;
                float f21 = f6;
                int i41 = 0;
                int i42 = 0;
                while (i41 < 3) {
                    float f22 = fArr10[i41] * 2.0f;
                    int i43 = i41 > 0 ? 0 : 1;
                    while (true) {
                        i2 = i41;
                        if (i43 < 3 - i2) {
                            float f23 = fArr8[i43] * f22;
                            f20 = (fArr4[i42] * f23) + f20;
                            f21 = (fArr11[i42] * f23) + f21;
                            i43++;
                            i42++;
                            i41 = i2;
                        }
                    }
                    i41 = i2 + 1;
                }
                float f24 = f17;
                if (z4) {
                    int i44 = 0;
                    int i45 = 0;
                    while (i44 < 5) {
                        float f25 = fArr10[i44] * 2.0f;
                        int i46 = i44 > 0 ? 0 : 1;
                        while (true) {
                            i = i44;
                            if (i46 < 5 - i) {
                                fArr9.getClass();
                                f24 += fArr9[i45] * fArr8[i46] * f25;
                                i46++;
                                i45++;
                                i44 = i;
                            }
                        }
                        i44 = i + 1;
                    }
                }
                float f26 = f18 - (f20 * 0.6666667f);
                float f27 = (((f18 * 3.0f) - f26) + f21) / 2.0f;
                bArr2[i30] = (byte) Math.max(0, Math.round(Math.min(f12, f27) * 255.0f));
                bArr2[i30 + 1] = (byte) Math.max(0, Math.round(Math.min(1.0f, f27 - f21) * 255.0f));
                bArr2[i30 + 2] = (byte) Math.max(0, Math.round(Math.min(1.0f, f26) * 255.0f));
                bArr2[i30 + 3] = (byte) Math.max(0, Math.round(Math.min(1.0f, f24) * 255.0f));
                i31 = i36 + 1;
                i30 += 4;
                f12 = 1.0f;
                iMax = i32;
                f3 = f16;
                f2 = f17;
                i29 = i35;
            }
            i29++;
            fArr6 = fArr11;
            iMax = iMax;
        }
        int[] iArr = new int[i27];
        ArrayList arrayList = new ArrayList(i28);
        for (int i47 = 0; i47 < i28; i47++) {
            arrayList.add(Integer.valueOf(bArr2[i47] & 255));
        }
        int i48 = 0;
        int iT = vl8.t(0, arrayList.size() - 1, 4);
        if (iT >= 0) {
            while (true) {
                iArr[i48 / 4] = Color.argb(((Number) arrayList.get(i48 + 3)).intValue(), ((Number) arrayList.get(i48)).intValue(), ((Number) arrayList.get(i48 + 1)).intValue(), ((Number) arrayList.get(i48 + 2)).intValue());
                if (i48 == iT) {
                    break;
                }
                i48 += 4;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, iRound, iRound2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        return bitmapCreateBitmap;
    }

    public static md3 j0(Object obj) {
        if (obj == null) {
            return ce3.INSTANCE;
        }
        if (obj instanceof Boolean) {
            x43 x43Var = od3.a;
            return new zd3((Boolean) obj, false, null);
        }
        if (obj instanceof Integer) {
            return od3.a((Number) obj);
        }
        if (obj instanceof Long) {
            return od3.a((Number) obj);
        }
        if (obj instanceof Double) {
            Number number = (Number) obj;
            return Math.abs(number.doubleValue()) <= Double.MAX_VALUE ? od3.a(number) : ce3.INSTANCE;
        }
        if (obj instanceof Float) {
            Number number2 = (Number) obj;
            return Math.abs(number2.floatValue()) <= Float.MAX_VALUE ? od3.a(Double.valueOf(number2.floatValue())) : ce3.INSTANCE;
        }
        if (obj instanceof Number) {
            return od3.a(Double.valueOf(((Number) obj).doubleValue()));
        }
        if (obj instanceof String) {
            return od3.b((String) obj);
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof List) {
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(j0(it.next()));
                }
                return new vc3(arrayList);
            }
            if (!(obj instanceof Object[])) {
                return ce3.INSTANCE;
            }
            Object[] objArr = (Object[]) obj;
            ArrayList arrayList2 = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                arrayList2.add(j0(obj2));
            }
            return new vc3(arrayList2);
        }
        Set setEntrySet = ((Map) obj).entrySet();
        ArrayList<Map.Entry> arrayList3 = new ArrayList();
        for (Object obj3 : setEntrySet) {
            if (((Map.Entry) obj3).getKey() instanceof String) {
                arrayList3.add(obj3);
            }
        }
        int iQ = y14.Q(il0.j0(arrayList3, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Map.Entry entry : arrayList3) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            key.getClass();
            linkedHashMap.put((String) key, j0(value));
        }
        return new ge3(linkedHashMap);
    }

    public static void k0(String str, String str2) {
        if (a0(2, str)) {
            Log.v(str, str2);
        }
    }

    public static void l0(int i, or0 or0Var, yc5 yc5Var) {
        boolean z;
        sq0 sq0Var;
        sq0 sq0Var2;
        sq0 sq0Var3;
        sq0 sq0Var4;
        if (or0Var.n) {
            return;
        }
        if (!(or0Var instanceof pr0) && or0Var.z() && G(or0Var)) {
            pr0.V(or0Var, yc5Var, new gz());
        }
        sq0 sq0VarI = or0Var.i(3);
        sq0 sq0VarI2 = or0Var.i(5);
        int iD = sq0VarI.d();
        int iD2 = sq0VarI2.d();
        HashSet<sq0> hashSet = sq0VarI.a;
        if (hashSet != null && sq0VarI.c) {
            for (sq0 sq0Var5 : hashSet) {
                or0 or0Var2 = sq0Var5.d;
                int i2 = i + 1;
                boolean zG = G(or0Var2);
                sq0 sq0Var6 = or0Var2.J;
                sq0 sq0Var7 = or0Var2.L;
                if (or0Var2.z() && zG) {
                    pr0.V(or0Var2, yc5Var, new gz());
                }
                boolean z2 = (sq0Var5 == sq0Var6 && (sq0Var4 = sq0Var7.f) != null && sq0Var4.c) || (sq0Var5 == sq0Var7 && (sq0Var3 = sq0Var6.f) != null && sq0Var3.c);
                int i3 = or0Var2.p0[1];
                if (i3 != 3 || zG) {
                    if (!or0Var2.z()) {
                        if (sq0Var5 == sq0Var6 && sq0Var7.f == null) {
                            int iE = sq0Var6.e() + iD;
                            or0Var2.K(iE, or0Var2.k() + iE);
                            l0(i2, or0Var2, yc5Var);
                        } else if (sq0Var5 == sq0Var7 && sq0Var6.f == null) {
                            int iE2 = iD - sq0Var7.e();
                            or0Var2.K(iE2 - or0Var2.k(), iE2);
                            l0(i2, or0Var2, yc5Var);
                        } else if (z2 && !or0Var2.y()) {
                            g0(i2, or0Var2, yc5Var);
                        }
                    }
                } else if (i3 == 3 && or0Var2.y >= 0 && or0Var2.x >= 0 && (or0Var2.g0 == 8 || (or0Var2.s == 0 && or0Var2.W == 0.0f))) {
                    if (!or0Var2.y() && !or0Var2.F && z2 && !or0Var2.y()) {
                        h0(i2, or0Var, yc5Var, or0Var2);
                    }
                }
            }
        }
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (or0Var instanceof zp2) {
            return;
        }
        HashSet<sq0> hashSet2 = sq0VarI2.a;
        if (hashSet2 != null && sq0VarI2.c) {
            for (sq0 sq0Var8 : hashSet2) {
                or0 or0Var3 = sq0Var8.d;
                int i4 = i + 1;
                boolean zG2 = G(or0Var3);
                sq0 sq0Var9 = or0Var3.J;
                sq0 sq0Var10 = or0Var3.L;
                if (or0Var3.z() && zG2) {
                    pr0.V(or0Var3, yc5Var, new gz());
                }
                boolean z4 = (sq0Var8 == sq0Var9 && (sq0Var2 = sq0Var10.f) != null && sq0Var2.c) || (sq0Var8 == sq0Var10 && (sq0Var = sq0Var9.f) != null && sq0Var.c);
                int i5 = or0Var3.p0[1];
                if (i5 != 3 || zG2) {
                    if (!or0Var3.z()) {
                        if (sq0Var8 == sq0Var9 && sq0Var10.f == null) {
                            int iE3 = sq0Var9.e() + iD2;
                            or0Var3.K(iE3, or0Var3.k() + iE3);
                            l0(i4, or0Var3, yc5Var);
                        } else if (sq0Var8 == sq0Var10 && sq0Var9.f == null) {
                            int iE4 = iD2 - sq0Var10.e();
                            or0Var3.K(iE4 - or0Var3.k(), iE4);
                            l0(i4, or0Var3, yc5Var);
                        } else if (z4 && !or0Var3.y()) {
                            g0(i4, or0Var3, yc5Var);
                        }
                    }
                } else if (i5 == 3 && or0Var3.y >= 0 && or0Var3.x >= 0 && (or0Var3.g0 == 8 || (or0Var3.s == 0 && or0Var3.W == 0.0f))) {
                    if (!or0Var3.y() && !or0Var3.F && z4 && !or0Var3.y()) {
                        h0(i4, or0Var, yc5Var, or0Var3);
                    }
                }
            }
        }
        sq0 sq0VarI3 = or0Var.i(6);
        if (sq0VarI3.a != null && sq0VarI3.c) {
            int iD3 = sq0VarI3.d();
            for (sq0 sq0Var11 : sq0VarI3.a) {
                or0 or0Var4 = sq0Var11.d;
                int i6 = i + 1;
                boolean zG3 = G(or0Var4);
                sq0 sq0Var12 = or0Var4.M;
                if (or0Var4.z() && zG3) {
                    pr0.V(or0Var4, yc5Var, new gz());
                }
                if (or0Var4.p0[z3 ? 1 : 0] != 3 || zG3) {
                    if (!or0Var4.z()) {
                        if (sq0Var11 == sq0Var12) {
                            int iE5 = sq0Var11.e() + iD3;
                            if (or0Var4.E) {
                                int i7 = iE5 - or0Var4.a0;
                                int i8 = or0Var4.V + i7;
                                or0Var4.Z = i7;
                                or0Var4.J.l(i7);
                                or0Var4.L.l(i8);
                                sq0Var12.l(iE5);
                                z = z3 ? 1 : 0;
                                or0Var4.l = z;
                            } else {
                                z = z3 ? 1 : 0;
                            }
                            l0(i6, or0Var4, yc5Var);
                        }
                        z3 = z;
                    }
                }
                z = z3 ? 1 : 0;
                z3 = z;
            }
        }
        or0Var.n = z3;
    }

    public static final Object m0(fv0 fv0Var, Object obj, Object obj2, Function2 function2, rt0 rt0Var) {
        Object objInvoke;
        Object objE = qj8.E(fv0Var, obj2);
        try {
            iw6 iw6Var = new iw6(rt0Var, fv0Var);
            if (function2 == null) {
                objInvoke = ej2.P(function2, obj, iw6Var);
            } else {
                yh7.h(2, function2);
                objInvoke = function2.invoke(obj, iw6Var);
            }
            qj8.x(fv0Var, objE);
            if (objInvoke == ov0.x) {
                rt0Var.getClass();
            }
            return objInvoke;
        } catch (Throwable th) {
            qj8.x(fv0Var, objE);
            throw th;
        }
    }

    public static BiometricPrompt.CryptoObject n0(r57 r57Var) {
        IdentityCredential identityCredential;
        if (r57Var == null) {
            return null;
        }
        Cipher cipher = (Cipher) r57Var.z;
        if (cipher != null) {
            return hy0.b(cipher);
        }
        Signature signature = (Signature) r57Var.y;
        if (signature != null) {
            return hy0.a(signature);
        }
        Mac mac = (Mac) r57Var.A;
        if (mac != null) {
            return hy0.c(mac);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredential = (IdentityCredential) r57Var.B) == null) {
            return null;
        }
        return iy0.a(identityCredential);
    }

    public sr1 A(ya5 ya5Var, int i) {
        ya5Var.getClass();
        L(ya5Var, i);
        return l(ya5Var.g(i));
    }

    public void C(String str) {
        str.getClass();
        M(str);
    }

    public io0 D(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return b(pj6Var);
    }

    public void L(pj6 pj6Var, int i) {
        pj6Var.getClass();
    }

    public void M(Object obj) {
        obj.getClass();
        StringBuilder sb = new StringBuilder("Non-serializable ");
        Class<?> cls = obj.getClass();
        jz5 jz5Var = iz5.a;
        sb.append(jz5Var.b(cls));
        sb.append(" is not supported by ");
        sb.append(jz5Var.b(getClass()));
        sb.append(" encoder");
        throw new zj6(sb.toString());
    }

    public boolean S() {
        return true;
    }

    public VideoEventPayload T() {
        return null;
    }

    public abstract String V();

    public void a(pj6 pj6Var) {
        pj6Var.getClass();
    }

    public io0 b(pj6 pj6Var) {
        pj6Var.getClass();
        return this;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cdpInteractionMetricsEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean commonTestFlag() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cxxNativeAnimatedEnabled() {
        return false;
    }

    public void d() {
        throw new zj6("'null' is not supported by default");
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean defaultTextToOverflowHidden() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableEarlyViewCommandExecution() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableImageViewPreallocationAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableMountItemReorderingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableSubviewClippingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableTextLayoutManagerCacheAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableViewPreallocationAndroid() {
        return false;
    }

    public boolean e(pj6 pj6Var) {
        pj6Var.getClass();
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccessibilityOrder() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccumulatedUpdatesInRawPropsAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAndroidTextMeasurementOptimizations() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableBridgelessArchitecture() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableBufferedCallInvoker() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCppPropsIteratorSetter() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCustomFocusSearchOnClippedElementsAndroid() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDestroyShadowTreeRevisionAsync() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDoubleMeasurementFixAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableEagerRootViewAttachment() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableExclusivePropsUpdateAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFabricCommitBranching() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFabricLogs() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFlexboxAutoMinSizeInStrictMode() {
        return this instanceof ir5;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFontScaleChangesUpdatingLayout() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSCompressedTextFrameAdjustment() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSTextBaselineOffsetPerLine() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSViewClipToPaddingBox() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImagePrefetchingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImageTransparentTintColor() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImmediateUpdateModeForContentOffsetChanges() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImperativeEvents() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImperativeFocus() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableInteropViewManagerClassLookUpOptimizationIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIntersectionObserverByDefault() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableKeyEvents() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnIOS() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableModuleArgumentNSNullConversionIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMountingCoordinatorPullModelAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMutationObserverByDefault() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableNativeCSSParsing() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePreparedTextLayout() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePropsUpdateReconciliationAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableResizeObserverByDefault() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableSwiftUIBasedFilters() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewCulling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecycling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForImage() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForScrollView() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForText() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForView() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewContainerStateExperimental() {
        return false;
    }

    public void f(ek3 ek3Var, Object obj) {
        ek3Var.getClass();
        ek3Var.a(this, obj);
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixDifferentiatorParentTagForUnflattenCase() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixMappingOfEventPrioritiesBetweenFabricAndReact() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixYogaFlexBasisFitContentInMainAxis() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxAssertSingleHostState() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxEnabledRelease() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxFrameRecordingEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxScreenshotCaptureEnabled() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxWebSocketEventsEnabled() {
        return false;
    }

    public void g(double d2) {
        M(Double.valueOf(d2));
    }

    public void h(short s) {
        M(Short.valueOf(s));
    }

    public void i(pj6 pj6Var, int i, long j) {
        pj6Var.getClass();
        L(pj6Var, i);
        z(j);
    }

    public void j(byte b2) {
        M(Byte.valueOf(b2));
    }

    public void k(boolean z) {
        M(Boolean.valueOf(z));
    }

    public sr1 l(pj6 pj6Var) {
        pj6Var.getClass();
        return this;
    }

    public void m(pj6 pj6Var, int i, boolean z) {
        pj6Var.getClass();
        L(pj6Var, i);
        k(z);
    }

    public void n(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        pj6Var.getClass();
        ek3Var.getClass();
        L(pj6Var, i);
        f(ek3Var, obj);
    }

    public void o(float f) {
        M(Float.valueOf(f));
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean optimizedAnimatedPropUpdates() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean overrideBySynchronousMountPropsAtMountingAndroid() {
        return true;
    }

    public void p(pj6 pj6Var, int i, double d2) {
        pj6Var.getClass();
        L(pj6Var, i);
        g(d2);
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean perfIssuesEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean perfMonitorV2Enabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double preparedTextCacheSize() {
        return 200.0d;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean preventShadowTreeCommitExhaustion() {
        return this instanceof ir5;
    }

    public void q(ya5 ya5Var, int i, byte b2) {
        ya5Var.getClass();
        L(ya5Var, i);
        j(b2);
    }

    public void r(char c2) {
        M(Character.valueOf(c2));
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean redBoxV2Android() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean redBoxV2IOS() {
        return false;
    }

    public void s(ya5 ya5Var, int i, float f) {
        ya5Var.getClass();
        L(ya5Var, i);
        o(f);
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean shouldPressibilityUseW3CPointerEventsForHover() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean shouldTriggerResponderTransferOnScrollAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean skipActivityIdentityAssertionOnHostPause() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean syncAndroidClipBoundsWithOverflow() {
        return false;
    }

    public void t(ya5 ya5Var, int i, short s) {
        ya5Var.getClass();
        L(ya5Var, i);
        h(s);
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean traceTurboModulePromiseRejectionsOnAndroid() {
        return false;
    }

    public void u(int i, int i2, pj6 pj6Var) {
        pj6Var.getClass();
        L(pj6Var, i);
        x(i2);
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean updateRuntimeShadowNodeReferencesOnCommit() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean updateRuntimeShadowNodeReferencesOnCommitThread() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useAlwaysAvailableJSErrorHandling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useFabricInterop() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useNestedScrollViewAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useSharedAnimatedBackend() {
        return this instanceof ir5;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useTraitHiddenOnAndroid() {
        return false;
    }

    public void v(pj6 pj6Var, int i, String str) {
        pj6Var.getClass();
        str.getClass();
        L(pj6Var, i);
        C(str);
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double viewCullingOutsetRatio() {
        return 0.0d;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean viewTransitionEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean viewTransitionUseHardwareBitmapAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double virtualViewPrerenderRatio() {
        return 5.0d;
    }

    public void w(ya5 ya5Var, int i, char c2) {
        ya5Var.getClass();
        L(ya5Var, i);
        r(c2);
    }

    public void x(int i) {
        M(Integer.valueOf(i));
    }

    public void y(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        pj6Var.getClass();
        ek3Var.getClass();
        L(pj6Var, i);
        if (ek3Var.d().isNullable()) {
            f(ek3Var, obj);
        } else if (obj == null) {
            d();
        } else {
            f(ek3Var, obj);
        }
    }

    public void z(long j) {
        M(Long.valueOf(j));
    }
}
