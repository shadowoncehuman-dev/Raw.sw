package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.media3.ui.PlayerView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.testranker.android.R;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.video.records.ButtonOptions;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.URI;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class qs5 {
    public static int a = 1;
    public static final ic3 b = new ic3("UNDEFINED", 1);
    public static final ic3 c = new ic3("REUSABLE_CLAIMED", 1);
    public static final long[] d = {-9187201950435737345L, -1};
    public static Context e;

    public static final String A(Throwable th) {
        th.getClass();
        String localizedMessage = th.getLocalizedMessage();
        Throwable cause = th.getCause();
        return gl0.H0(zk.c0(new String[]{localizedMessage, cause != null ? A(cause) : null}), ": ", null, null, null, 62);
    }

    public static final void B(ji4 ji4Var) {
        ya2.p.getClass();
        ts1 ts1Var = fa4.z;
        ArrayList arrayList = new ArrayList(il0.j0(ts1Var, 10));
        a3 a3Var = new a3(0, ts1Var);
        while (a3Var.hasNext()) {
            arrayList.add(((fa4) a3Var.next()).x);
        }
    }

    public static final void C(ji4 ji4Var) {
        ya2.e.getClass();
        ts1 ts1Var = ye4.z;
        ArrayList arrayList = new ArrayList(il0.j0(ts1Var, 10));
        a3 a3Var = new a3(0, ts1Var);
        while (a3Var.hasNext()) {
            arrayList.add(((ye4) a3Var.next()).x);
        }
    }

    public static JSONArray F(ReadableArray readableArray) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < readableArray.size(); i++) {
            switch (cd3.a[readableArray.getType(i).ordinal()]) {
                case 1:
                    jSONArray.put(JSONObject.NULL);
                    break;
                case 2:
                    jSONArray.put(readableArray.getBoolean(i));
                    break;
                case 3:
                    try {
                        jSONArray.put(readableArray.getInt(i));
                    } catch (Exception unused) {
                        jSONArray.put(readableArray.getDouble(i));
                    }
                    break;
                case 4:
                    jSONArray.put(readableArray.getString(i));
                    break;
                case 5:
                    jSONArray.put(G(readableArray.getMap(i)));
                    break;
                case 6:
                    jSONArray.put(F(readableArray.getArray(i)));
                    break;
            }
        }
        return jSONArray;
    }

    public static JSONObject G(ReadableMap readableMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (cd3.a[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    jSONObject.put(strNextKey, JSONObject.NULL);
                    break;
                case 2:
                    jSONObject.put(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    try {
                        jSONObject.put(strNextKey, readableMap.getInt(strNextKey));
                    } catch (Exception unused) {
                        jSONObject.put(strNextKey, readableMap.getDouble(strNextKey));
                    }
                    break;
                case 4:
                    jSONObject.put(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 5:
                    jSONObject.put(strNextKey, G(readableMap.getMap(strNextKey)));
                    break;
                case 6:
                    jSONObject.put(strNextKey, F(readableMap.getArray(strNextKey)));
                    break;
            }
        }
        return jSONObject;
    }

    public static int H(be0 be0Var, int i, int i2, int i3) {
        t78.g(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        ua1.d(ua1.d(i4, i5), 1 << i3);
        if (be0Var.b() < i) {
            return -1;
        }
        int i6 = be0Var.i(i);
        if (i6 == i4) {
            if (be0Var.b() < i2) {
                return -1;
            }
            int i7 = be0Var.i(i2);
            i6 += i7;
            if (i7 == i5) {
                if (be0Var.b() < i3) {
                    return -1;
                }
                return be0Var.i(i3) + i6;
            }
        }
        return i6;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    public static final Object I(String str, pj2 pj2Var, Function1 function1, Function1 function2, tt0 tt0Var) {
        vy0 vy0Var;
        Exception e2;
        long j;
        if (tt0Var instanceof vy0) {
            vy0Var = (vy0) tt0Var;
            int i = vy0Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                vy0Var.B = i - Integer.MIN_VALUE;
            } else {
                vy0Var = new vy0(tt0Var);
            }
        } else {
            vy0Var = new vy0(tt0Var);
        }
        Object objInvoke = vy0Var.A;
        int i2 = vy0Var.B;
        try {
            try {
                if (i2 == 0) {
                    tn2.C(objInvoke);
                    long jLongValue = ((Number) pj2Var.invoke()).longValue();
                    if (jLongValue < 0) {
                        return Unit.INSTANCE;
                    }
                    try {
                        vy0Var.x = str;
                        vy0Var.y = function1;
                        vy0Var.z = jLongValue;
                        vy0Var.B = 1;
                        objInvoke = function2.invoke(vy0Var);
                        ov0 ov0Var = ov0.x;
                        if (objInvoke == ov0Var) {
                            return ov0Var;
                        }
                        function2 = str;
                        j = jLongValue;
                    } catch (Exception e3) {
                        function2 = str;
                        e2 = e3;
                        Log.w("EasObserve", "Failed to read max " + function2 + " id while repairing cursor: " + e2.getMessage());
                        return Unit.INSTANCE;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = vy0Var.z;
                    function1 = vy0Var.y;
                    String str2 = vy0Var.x;
                    tn2.C(objInvoke);
                    function2 = str2;
                }
                Long l = (Long) objInvoke;
                long jLongValue2 = l != null ? l.longValue() : -1L;
                Object obj = l;
                if (j > jLongValue2) {
                    if (l == null) {
                        obj = "<empty>";
                    }
                    Log.i("EasObserve", "Resetting stale " + ((String) function2) + " dispatch cursor (was " + j + ", max id is " + obj + ")");
                    function1.invoke(new Long(-1L));
                }
                return Unit.INSTANCE;
            } catch (Exception e4) {
                e2 = e4;
            }
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    public static final void J(rt0 rt0Var, Object obj) throws kj1 {
        if (!(rt0Var instanceof tj1)) {
            rt0Var.resumeWith(obj);
            return;
        }
        tj1 tj1Var = (tj1) rt0Var;
        hv0 hv0Var = tj1Var.A;
        rt0 rt0Var2 = tj1Var.B;
        Throwable thA = a56.a(obj);
        Object fn0Var = thA == null ? obj : new fn0(thA, false);
        if (L(hv0Var, rt0Var2.getContext())) {
            tj1Var.C = fn0Var;
            ((vj1) tj1Var).z = 1;
            K(hv0Var, rt0Var2.getContext(), tj1Var);
            return;
        }
        yu1 yu1VarA = ea7.a();
        if (yu1VarA.x >= 4294967296L) {
            tj1Var.C = fn0Var;
            ((vj1) tj1Var).z = 1;
            yu1VarA.q0(tj1Var);
            return;
        }
        yu1VarA.u0(true);
        try {
            wb3 wb3Var = (wb3) rt0Var2.getContext().get(so4.G);
            if (wb3Var == null || wb3Var.e()) {
                Object obj2 = tj1Var.D;
                fv0 context = rt0Var2.getContext();
                Object objE = qj8.E(context, obj2);
                ll7 ll7VarM = objE != qj8.d ? t73.M(rt0Var2, context, objE) : null;
                try {
                    rt0Var2.resumeWith(obj);
                    if (ll7VarM == null || ll7VarM.j0()) {
                        qj8.x(context, objE);
                    }
                } catch (Throwable th) {
                    if (ll7VarM == null || ll7VarM.j0()) {
                        qj8.x(context, objE);
                    }
                    throw th;
                }
            } else {
                tj1Var.resumeWith(tn2.f(wb3Var.B()));
            }
            while (yu1VarA.D0()) {
            }
        } catch (Throwable th2) {
            try {
                tj1Var.g(th2);
            } finally {
                yu1VarA.o0(true);
            }
        }
    }

    public static final void K(hv0 hv0Var, fv0 fv0Var, Runnable runnable) throws kj1 {
        try {
            hv0Var.dispatch(fv0Var, runnable);
        } catch (Throwable th) {
            throw new kj1(th, hv0Var, fv0Var);
        }
    }

    public static final boolean L(hv0 hv0Var, fv0 fv0Var) throws kj1 {
        try {
            return hv0Var.isDispatchNeeded(fv0Var);
        } catch (Throwable th) {
            throw new kj1(th, hv0Var, fv0Var);
        }
    }

    public static final void M(PlayerView playerView, boolean z) {
        playerView.getClass();
        ob1 ob1Var = (ob1) playerView.findViewById(R.id.exo_progress);
        if (z) {
            if (ob1Var != null) {
                ob1Var.setScrubberColor(0);
            }
            if (ob1Var != null) {
                ob1Var.setEnabled(false);
                return;
            }
            return;
        }
        if (ob1Var != null) {
            ob1Var.setScrubberColor(-1);
        }
        if (ob1Var != null) {
            ob1Var.setEnabled(true);
        }
    }

    public static void N(be0 be0Var) {
        be0Var.t(3);
        be0Var.t(8);
        boolean zH = be0Var.h();
        boolean zH2 = be0Var.h();
        if (zH) {
            be0Var.t(5);
        }
        if (zH2) {
            be0Var.t(6);
        }
    }

    public static void O(be0 be0Var) {
        int i;
        int i2 = be0Var.i(2);
        if (i2 == 0) {
            be0Var.t(6);
            return;
        }
        int iH = H(be0Var, 5, 8, 16) + 1;
        if (i2 == 1) {
            be0Var.t(iH * 7);
            return;
        }
        if (i2 == 2) {
            boolean zH = be0Var.h();
            int i3 = zH ? 1 : 5;
            int i4 = zH ? 7 : 5;
            int i5 = zH ? 8 : 6;
            int i6 = 0;
            while (i6 < iH) {
                if (be0Var.h()) {
                    be0Var.t(7);
                    i = 0;
                } else {
                    if (be0Var.i(2) == 3 && be0Var.i(i4) * i3 != 0) {
                        be0Var.s();
                    }
                    i = be0Var.i(i5) * i3;
                    if (i != 0 && i != 180) {
                        be0Var.s();
                    }
                    be0Var.s();
                }
                if (i != 0 && i != 180 && be0Var.h()) {
                    i6++;
                }
                i6++;
            }
        }
    }

    public static final int P(int i) {
        if (i == 0) {
            throw null;
        }
        int iY = bv0.y(i);
        if (iY == 0) {
            return 0;
        }
        int i2 = 1;
        if (iY != 1) {
            i2 = 2;
            if (iY != 2) {
                i2 = 3;
                if (iY != 3) {
                    i2 = 4;
                    if (iY != 4) {
                        if (iY == 5) {
                            return 5;
                        }
                        c82.b();
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    public static final void Q(ji4 ji4Var) {
        ya2.d.getClass();
        ts1 ts1Var = yz7.z;
        ArrayList arrayList = new ArrayList(il0.j0(ts1Var, 10));
        a3 a3Var = new a3(0, ts1Var);
        while (a3Var.hasNext()) {
            arrayList.add(((yz7) a3Var.next()).x);
        }
    }

    public static g60 a(int i, c60 c60Var, int i2) {
        int i3 = i2 & 2;
        c60 c60Var2 = c60.x;
        if (i3 != 0) {
            c60Var = c60Var2;
        }
        if (i == -2) {
            if (c60Var != c60Var2) {
                return new jp0(1, c60Var);
            }
            re0.d.getClass();
            return new g60(qe0.b);
        }
        if (i == -1) {
            if (c60Var == c60Var2) {
                return new jp0(1, c60.y);
            }
            p70.s("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return c60Var == c60Var2 ? new g60(0) : new jp0(1, c60Var);
        }
        if (i != Integer.MAX_VALUE) {
            return c60Var == c60Var2 ? new g60(i) : new jp0(i, c60Var);
        }
        return new g60(Integer.MAX_VALUE);
    }

    public static final ArrayList b(Object obj, mh mhVar, List list, List list2) {
        Object kl7Var;
        Object objB;
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ExpectedType expectedType = (ExpectedType) pair.x;
            hh7 hh7Var = (hh7) pair.y;
            SingleType[] possibleTypes = expectedType.getPossibleTypes();
            int length = possibleTypes.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    kl7Var = a43.a;
                    break;
                }
                SingleType singleType = possibleTypes[i];
                if (z) {
                    kl7Var = new kl7(obj, hh7Var, mhVar);
                    break;
                }
                if (singleType.a.x.m(obj) || (obj instanceof Dynamic)) {
                    try {
                        objB = (!hh7Var.a() || (obj instanceof Dynamic)) ? hh7Var.b(obj, mhVar, true) : obj;
                    } catch (Throwable unused) {
                        objB = null;
                    }
                    if (objB != null) {
                        kl7Var = new xt0(objB);
                        break;
                    }
                }
                i++;
            }
            if (kl7Var instanceof xt0) {
                z = true;
            }
            arrayList.add(kl7Var);
        }
        if (z) {
            return arrayList;
        }
        throw new ah7("Cannot cast '" + obj + "' to 'Either<" + gl0.H0(list2, ", ", null, null, new ul(16), 30) + ">'");
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, Object obj, int i, int i2) {
        for (Object obj2 : spannableStringBuilder.getSpans(i, i2, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i && spannableStringBuilder.getSpanEnd(obj2) == i2 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i, i2, 33);
    }

    public static final void d(PlayerView playerView, ButtonOptions buttonOptions, boolean z) {
        playerView.getClass();
        buttonOptions.getClass();
        playerView.setShowFastForwardButton(!z && buttonOptions.getShowSeekForward());
        playerView.setShowRewindButton(!z && buttonOptions.getShowSeekBackward());
        playerView.setShowPreviousButton(!z && buttonOptions.getShowPrevious());
        playerView.setShowNextButton(!z && buttonOptions.getShowNext());
        boolean showSettings = buttonOptions.getShowSettings();
        ImageButton imageButton = (ImageButton) playerView.findViewById(R.id.exo_settings);
        if (imageButton != null) {
            imageButton.setVisibility(showSettings ? 0 : 8);
        }
        boolean showPlayPause = buttonOptions.getShowPlayPause();
        ImageButton imageButton2 = (ImageButton) playerView.findViewById(R.id.exo_play_pause);
        if (imageButton2 != null) {
            imageButton2.setVisibility(showPlayPause ? 0 : 8);
        }
        boolean showBottomBar = buttonOptions.getShowBottomBar();
        ViewGroup viewGroup = (ViewGroup) playerView.findViewById(R.id.exo_bottom_bar);
        if (viewGroup != null) {
            viewGroup.setVisibility(showBottomBar ? 0 : 8);
        }
        ob1 ob1Var = (ob1) playerView.findViewById(R.id.exo_progress);
        if (ob1Var != null) {
            ob1Var.setVisibility(showBottomBar ? 0 : 8);
        }
    }

    public static final LinkedHashSet e(byte[] bArr) throws IOException {
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i = objectInputStream.readInt();
                    for (int i2 = 0; i2 < i; i2++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z = objectInputStream.readBoolean();
                        uri.getClass();
                        linkedHashSet.add(new qr0(z, uri));
                    }
                    objectInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(objectInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            byteArrayInputStream.close();
            return linkedHashSet;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                qj8.f(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static final int i(j86 j86Var, String str) {
        j86Var.getClass();
        int columnCount = j86Var.getColumnCount();
        int i = 0;
        while (true) {
            if (i >= columnCount) {
                i = -1;
                break;
            }
            if (str.equals(j86Var.getColumnName(i))) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return i;
        }
        String strI = d37.i('`', "`", str);
        int columnCount2 = j86Var.getColumnCount();
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount2) {
                i2 = -1;
                break;
            }
            if (strI.equals(j86Var.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount3 = j86Var.getColumnCount();
            String strConcat = ".".concat(str);
            String strI2 = d37.i('`', ".", str);
            for (int i3 = 0; i3 < columnCount3; i3++) {
                String columnName = j86Var.getColumnName(i3);
                if (columnName.length() >= str.length() + 2 && (u17.a0(columnName, strConcat, false) || (columnName.charAt(0) == '`' && u17.a0(columnName, strI2, false)))) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public static boolean j(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = j(file2) && z;
        }
        return z;
    }

    public static final void k(a5 a5Var) {
        int i = pa2.y;
        if (a5Var.b == 1 && a5Var.c == 1) {
            return;
        }
        p70.q(bv0.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", a5Var, " was passed"));
    }

    public static final int n(j86 j86Var, String str) {
        j86Var.getClass();
        int i = i(j86Var, str);
        if (i >= 0) {
            return i;
        }
        int columnCount = j86Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(j86Var.getColumnName(i2));
        }
        c82.g(93, str, "' does not exist. Available columns: [", gl0.H0(arrayList, null, null, null, null, 63), "Column '");
        return 0;
    }

    public static aq1 o(JSONObject jSONObject, bo7 bo7Var) throws Exception {
        String string;
        Long lValueOf;
        JSONArray jSONArray;
        bo7Var.getClass();
        yp1 yp1Var = new yp1(10, jSONObject);
        if (String.class.equals(String.class)) {
            string = jSONObject.getString("id");
            if (string == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
        } else if (String.class.equals(Double.class)) {
            string = (String) Double.valueOf(jSONObject.getDouble("id"));
        } else if (String.class.equals(Integer.class)) {
            string = (String) Integer.valueOf(jSONObject.getInt("id"));
        } else if (String.class.equals(Long.class)) {
            string = (String) Long.valueOf(jSONObject.getLong("id"));
        } else if (String.class.equals(Boolean.class)) {
            string = (String) Boolean.valueOf(jSONObject.getBoolean("id"));
        } else if (String.class.equals(JSONArray.class)) {
            Object jSONArray2 = jSONObject.getJSONArray("id");
            if (jSONArray2 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string = (String) jSONArray2;
        } else if (String.class.equals(JSONObject.class)) {
            Object jSONObject2 = jSONObject.getJSONObject("id");
            if (jSONObject2 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string = (String) jSONObject2;
        } else {
            Object obj = jSONObject.get("id");
            if (obj == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string = (String) obj;
        }
        UUID uuidFromString = UUID.fromString(string);
        uuidFromString.getClass();
        String str = bo7Var.a;
        if (Long.class.equals(String.class)) {
            Object string2 = jSONObject.getString("commitTime");
            if (string2 == null) {
                of7.p("null cannot be cast to non-null type kotlin.Long");
                return null;
            }
            lValueOf = (Long) string2;
        } else if (Long.class.equals(Double.class)) {
            lValueOf = (Long) Double.valueOf(jSONObject.getDouble("commitTime"));
        } else if (Long.class.equals(Integer.class)) {
            lValueOf = (Long) Integer.valueOf(jSONObject.getInt("commitTime"));
        } else if (Long.class.equals(Long.class)) {
            lValueOf = Long.valueOf(jSONObject.getLong("commitTime"));
        } else if (Long.class.equals(Boolean.class)) {
            lValueOf = (Long) Boolean.valueOf(jSONObject.getBoolean("commitTime"));
        } else if (Long.class.equals(JSONArray.class)) {
            Object jSONArray3 = jSONObject.getJSONArray("commitTime");
            if (jSONArray3 == null) {
                of7.p("null cannot be cast to non-null type kotlin.Long");
                return null;
            }
            lValueOf = (Long) jSONArray3;
        } else if (Long.class.equals(JSONObject.class)) {
            Object jSONObject3 = jSONObject.getJSONObject("commitTime");
            if (jSONObject3 == null) {
                of7.p("null cannot be cast to non-null type kotlin.Long");
                return null;
            }
            lValueOf = (Long) jSONObject3;
        } else {
            Object obj2 = jSONObject.get("commitTime");
            if (obj2 == null) {
                of7.p("null cannot be cast to non-null type kotlin.Long");
                return null;
            }
            lValueOf = (Long) obj2;
        }
        Date date = new Date(lValueOf.longValue());
        String str2 = bo7Var.d;
        if (str2 == null || str2.length() == 0) {
            throw new Exception("No runtime version provided in configuration");
        }
        if (!jSONObject.has("assets")) {
            jSONArray = null;
        } else if (JSONArray.class.equals(String.class)) {
            Object string3 = jSONObject.getString("assets");
            if (string3 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONArray");
                return null;
            }
            jSONArray = (JSONArray) string3;
        } else if (JSONArray.class.equals(Double.class)) {
            jSONArray = (JSONArray) Double.valueOf(jSONObject.getDouble("assets"));
        } else if (JSONArray.class.equals(Integer.class)) {
            jSONArray = (JSONArray) Integer.valueOf(jSONObject.getInt("assets"));
        } else if (JSONArray.class.equals(Long.class)) {
            jSONArray = (JSONArray) Long.valueOf(jSONObject.getLong("assets"));
        } else if (JSONArray.class.equals(Boolean.class)) {
            jSONArray = (JSONArray) Boolean.valueOf(jSONObject.getBoolean("assets"));
        } else if (JSONArray.class.equals(JSONArray.class)) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("assets");
            if (jSONArray4 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONArray");
                return null;
            }
            jSONArray = jSONArray4;
        } else if (JSONArray.class.equals(JSONObject.class)) {
            Object jSONObject4 = jSONObject.getJSONObject("assets");
            if (jSONObject4 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONArray");
                return null;
            }
            jSONArray = (JSONArray) jSONObject4;
        } else {
            Object obj3 = jSONObject.get("assets");
            if (obj3 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONArray");
                return null;
            }
            jSONArray = (JSONArray) obj3;
        }
        return new aq1(yp1Var, uuidFromString, str, date, str2, jSONArray, bo7Var.c, bo7Var.j);
    }

    public static final synchronized int p() {
        int i;
        i = a;
        a = i + 10;
        return i;
    }

    public static i02 q(JSONObject jSONObject, q46 q46Var, JSONObject jSONObject2, bo7 bo7Var) throws Exception {
        JSONArray jSONArray;
        Date date;
        String string;
        JSONObject jSONObject3;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        String str;
        Integer num = q46Var.d;
        if (num == null) {
            throw new Exception("Legacy manifests are no longer supported");
        }
        if (num.intValue() != 0 && num.intValue() != 1) {
            throw new Exception("Unsupported expo-protocol-version: " + num);
        }
        String str2 = i02.o;
        Uri uri = bo7Var.b;
        JSONObject jSONObject4 = new JSONObject(jSONObject.toString());
        JSONObject jSONObject5 = jSONObject4.getJSONObject("launchAsset");
        String string2 = jSONObject5.getString("url");
        string2.getClass();
        try {
            String string3 = ve2.F(new URI(uri.toString())).resolve(string2).toString();
            string3.getClass();
            string2 = string3;
        } catch (Exception unused) {
        }
        jSONObject5.put("url", string2);
        String str3 = "assets";
        if (!jSONObject4.has("assets")) {
            jSONArray = null;
        } else if (JSONArray.class.equals(String.class)) {
            Object string4 = jSONObject4.getString("assets");
            if (string4 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONArray");
                return null;
            }
            jSONArray = (JSONArray) string4;
        } else if (JSONArray.class.equals(Double.class)) {
            jSONArray = (JSONArray) Double.valueOf(jSONObject4.getDouble("assets"));
        } else if (JSONArray.class.equals(Integer.class)) {
            jSONArray = (JSONArray) Integer.valueOf(jSONObject4.getInt("assets"));
        } else if (JSONArray.class.equals(Long.class)) {
            jSONArray = (JSONArray) Long.valueOf(jSONObject4.getLong("assets"));
        } else if (JSONArray.class.equals(Boolean.class)) {
            jSONArray = (JSONArray) Boolean.valueOf(jSONObject4.getBoolean("assets"));
        } else if (JSONArray.class.equals(JSONArray.class)) {
            jSONArray = jSONObject4.getJSONArray("assets");
            if (jSONArray == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONArray");
                return null;
            }
        } else if (JSONArray.class.equals(JSONObject.class)) {
            Object jSONObject6 = jSONObject4.getJSONObject("assets");
            if (jSONObject6 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONArray");
                return null;
            }
            jSONArray = (JSONArray) jSONObject6;
        } else {
            Object obj = jSONObject4.get("assets");
            if (obj == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONArray");
                return null;
            }
            jSONArray = (JSONArray) obj;
        }
        if (jSONArray != null) {
            int length = jSONArray.length();
            int i = 0;
            while (i < length) {
                int i2 = length;
                JSONObject jSONObject7 = jSONArray.getJSONObject(i);
                int i3 = i;
                String string5 = jSONObject7.getString("url");
                string5.getClass();
                JSONArray jSONArray4 = jSONArray;
                try {
                    str = str3;
                    try {
                        String string6 = ve2.F(new URI(uri.toString())).resolve(string5).toString();
                        string6.getClass();
                        string5 = string6;
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    str = str3;
                }
                jSONObject7.put("url", string5);
                i = i3 + 1;
                length = i2;
                jSONArray = jSONArray4;
                str3 = str;
            }
        }
        String str4 = str3;
        yp1 yp1Var = new yp1(10, jSONObject4);
        UUID uuidFromString = UUID.fromString(yp1Var.k1());
        uuidFromString.getClass();
        String str5 = bo7Var.a;
        try {
            z47 z47Var = tp7.a;
            date = tp7.f(yp1Var.h1());
        } catch (ParseException e2) {
            Log.e(i02.o, "Could not parse manifest createdAt string; falling back to current time", e2);
            date = new Date();
        }
        Date date2 = date;
        if (String.class.equals(String.class)) {
            string = jSONObject4.getString("runtimeVersion");
            if (string == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
        } else if (String.class.equals(Double.class)) {
            string = (String) Double.valueOf(jSONObject4.getDouble("runtimeVersion"));
        } else if (String.class.equals(Integer.class)) {
            string = (String) Integer.valueOf(jSONObject4.getInt("runtimeVersion"));
        } else if (String.class.equals(Long.class)) {
            string = (String) Long.valueOf(jSONObject4.getLong("runtimeVersion"));
        } else if (String.class.equals(Boolean.class)) {
            string = (String) Boolean.valueOf(jSONObject4.getBoolean("runtimeVersion"));
        } else if (String.class.equals(JSONArray.class)) {
            Object jSONArray5 = jSONObject4.getJSONArray("runtimeVersion");
            if (jSONArray5 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string = (String) jSONArray5;
        } else if (String.class.equals(JSONObject.class)) {
            Object jSONObject8 = jSONObject4.getJSONObject("runtimeVersion");
            if (jSONObject8 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string = (String) jSONObject8;
        } else {
            Object obj2 = jSONObject4.get("runtimeVersion");
            if (obj2 == null) {
                of7.p("null cannot be cast to non-null type kotlin.String");
                return null;
            }
            string = (String) obj2;
        }
        if (JSONObject.class.equals(String.class)) {
            Object string7 = jSONObject4.getString("launchAsset");
            if (string7 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject3 = (JSONObject) string7;
        } else if (JSONObject.class.equals(Double.class)) {
            jSONObject3 = (JSONObject) Double.valueOf(jSONObject4.getDouble("launchAsset"));
        } else if (JSONObject.class.equals(Integer.class)) {
            jSONObject3 = (JSONObject) Integer.valueOf(jSONObject4.getInt("launchAsset"));
        } else if (JSONObject.class.equals(Long.class)) {
            jSONObject3 = (JSONObject) Long.valueOf(jSONObject4.getLong("launchAsset"));
        } else if (JSONObject.class.equals(Boolean.class)) {
            jSONObject3 = (JSONObject) Boolean.valueOf(jSONObject4.getBoolean("launchAsset"));
        } else if (JSONObject.class.equals(JSONArray.class)) {
            Object jSONArray6 = jSONObject4.getJSONArray("launchAsset");
            if (jSONArray6 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject3 = (JSONObject) jSONArray6;
        } else if (JSONObject.class.equals(JSONObject.class)) {
            jSONObject3 = jSONObject4.getJSONObject("launchAsset");
            if (jSONObject3 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
        } else {
            Object obj3 = jSONObject4.get("launchAsset");
            if (obj3 == null) {
                of7.p("null cannot be cast to non-null type org.json.JSONObject");
                return null;
            }
            jSONObject3 = (JSONObject) obj3;
        }
        JSONObject jSONObject9 = jSONObject3;
        if (jSONObject4.has(str4)) {
            if (JSONArray.class.equals(String.class)) {
                Object string8 = jSONObject4.getString(str4);
                if (string8 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONArray");
                    return null;
                }
                jSONArray2 = (JSONArray) string8;
            } else if (JSONArray.class.equals(Double.class)) {
                jSONArray2 = (JSONArray) Double.valueOf(jSONObject4.getDouble(str4));
            } else if (JSONArray.class.equals(Integer.class)) {
                jSONArray2 = (JSONArray) Integer.valueOf(jSONObject4.getInt(str4));
            } else if (JSONArray.class.equals(Long.class)) {
                jSONArray2 = (JSONArray) Long.valueOf(jSONObject4.getLong(str4));
            } else if (JSONArray.class.equals(Boolean.class)) {
                jSONArray2 = (JSONArray) Boolean.valueOf(jSONObject4.getBoolean(str4));
            } else if (JSONArray.class.equals(JSONArray.class)) {
                jSONArray2 = jSONObject4.getJSONArray(str4);
                if (jSONArray2 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONArray");
                    return null;
                }
            } else if (JSONArray.class.equals(JSONObject.class)) {
                Object jSONObject10 = jSONObject4.getJSONObject(str4);
                if (jSONObject10 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONArray");
                    return null;
                }
                jSONArray2 = (JSONArray) jSONObject10;
            } else {
                Object obj4 = jSONObject4.get(str4);
                if (obj4 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONArray");
                    return null;
                }
                jSONArray2 = (JSONArray) obj4;
            }
            jSONArray3 = jSONArray2;
        } else {
            jSONArray3 = null;
        }
        i02 i02Var = new i02(yp1Var, uuidFromString, str5, date2, string, jSONObject9, jSONArray3, jSONObject2, bo7Var.b, bo7Var.i);
        Iterator it = i02Var.b().iterator();
        while (it.hasNext()) {
            String strA = tp7.a((ql) it.next());
            if (!tp7.d(strA)) {
                c82.l(dr0.k("Update ", yp1Var.k1(), " could not be loaded because the asset filename \"", strA, "\" is not a valid filename. Assets are stored under their key and file extension, so neither may contain a path separator. Check the server that produced this manifest."));
                return null;
            }
        }
        return i02Var;
    }

    public static final int r(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        p70.s(bv0.g("Could not convert ", i, " to BackoffPolicy"));
        return 0;
    }

    public static final int s(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return 6;
        }
        p70.s(bv0.g("Could not convert ", i, " to NetworkType"));
        return 0;
    }

    public static final int t(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        p70.s(bv0.g("Could not convert ", i, " to OutOfQuotaPolicy"));
        return 0;
    }

    public static final int u(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        p70.s(bv0.g("Could not convert ", i, " to State"));
        return 0;
    }

    public static final boolean v(int i, int i2, k36 k36Var) {
        if (k36Var == null) {
            return ((float) ((int) (((float) i) * 1.3333334f))) >= 2048.0f && ((int) (((float) i2) * 1.3333334f)) >= 2048;
        }
        return ((int) (((float) i) * 1.3333334f)) >= k36Var.a && ((int) (((float) i2) * 1.3333334f)) >= k36Var.b;
    }

    public static final boolean w(or1 or1Var, k36 k36Var) {
        if (or1Var == null) {
            return false;
        }
        or1Var.m0();
        int i = or1Var.z;
        if (i == 90 || i == 270) {
            or1Var.m0();
            int i2 = or1Var.C;
            or1Var.m0();
            return v(i2, or1Var.B, k36Var);
        }
        or1Var.m0();
        int i3 = or1Var.B;
        or1Var.m0();
        return v(i3, or1Var.C, k36Var);
    }

    public static boolean x(Context context) {
        context.getClass();
        return (context.getApplicationInfo().flags & 4194304) != 0 && (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_forceRTL", false) || u17.b0(System.getProperty("FORCE_RTL_FOR_TESTING", "false"), "true", true) || (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_allowRTL", true) && TextUtils.getLayoutDirectionFromLocale(context.getResources().getConfiguration().getLocales().get(0)) == 1));
    }

    public static WritableArray y(JSONArray jSONArray) throws JSONException {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if ((obj instanceof Float) || (obj instanceof Double)) {
                writableArrayCreateArray.pushDouble(jSONArray.getDouble(i));
            } else if (obj instanceof Number) {
                writableArrayCreateArray.pushInt(jSONArray.getInt(i));
            } else if (obj instanceof String) {
                writableArrayCreateArray.pushString(jSONArray.getString(i));
            } else if (obj instanceof JSONObject) {
                writableArrayCreateArray.pushMap(z(jSONArray.getJSONObject(i)));
            } else if (obj instanceof JSONArray) {
                writableArrayCreateArray.pushArray(y(jSONArray.getJSONArray(i)));
            } else if (obj == JSONObject.NULL) {
                writableArrayCreateArray.pushNull();
            }
        }
        return writableArrayCreateArray;
    }

    public static WritableMap z(JSONObject jSONObject) throws JSONException {
        WritableMap writableMapCreateMap = Arguments.createMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if ((obj instanceof Float) || (obj instanceof Double)) {
                writableMapCreateMap.putDouble(next, jSONObject.getDouble(next));
            } else if (obj instanceof Number) {
                writableMapCreateMap.putInt(next, jSONObject.getInt(next));
            } else if (obj instanceof String) {
                writableMapCreateMap.putString(next, jSONObject.getString(next));
            } else if (obj instanceof JSONObject) {
                writableMapCreateMap.putMap(next, z(jSONObject.getJSONObject(next)));
            } else if (obj instanceof JSONArray) {
                writableMapCreateMap.putArray(next, y(jSONObject.getJSONArray(next)));
            } else if (obj == JSONObject.NULL) {
                writableMapCreateMap.putNull(next);
            }
        }
        return writableMapCreateMap;
    }

    public abstract void D(q2 q2Var, q2 q2Var2);

    public abstract void E(q2 q2Var, Thread thread);

    public abstract boolean f(s2 s2Var, b2 b2Var, b2 b2Var2);

    public abstract boolean g(s2 s2Var, Object obj, Object obj2);

    public abstract boolean h(s2 s2Var, q2 q2Var, q2 q2Var2);

    public abstract b2 l(s2 s2Var);

    public abstract q2 m(s2 s2Var);
}
