package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.view.View;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import expo.modules.kotlin.records.Record;
import java.io.ObjectStreamClass;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ko8 implements dw5, jc, fb, yw7, w68, mn3, nj8 {
    public final /* synthetic */ int x;
    public Object y;

    public ko8(int i) {
        this.x = i;
        switch (i) {
            case 7:
                X0(10240);
                break;
            case 11:
                break;
            case 12:
                this.y = new ArrayList();
                break;
            default:
                this.y = new ArrayDeque(20);
                break;
        }
    }

    public static gq6 I0(ReactApplicationContext reactApplicationContext, Uri uri) {
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        if (DocumentsContract.isDocumentUri(reactApplicationContext, uri)) {
            treeDocumentId = DocumentsContract.getDocumentId(uri);
        }
        if (treeDocumentId == null) {
            p70.s(d37.j(uri, "Could not get document ID from Uri: "));
            return null;
        }
        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, treeDocumentId);
        if (uriBuildDocumentUriUsingTree != null) {
            return new gq6(null, reactApplicationContext, uriBuildDocumentUriUsingTree);
        }
        of7.p(d37.j(uri, "Failed to build documentUri from a tree: "));
        return null;
    }

    public static /* synthetic */ void u0(int i) {
        String str = (i == 1 || i == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2) ? 2 : 3];
        if (i == 1 || i == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i == 1) {
            objArr[1] = "getType";
        } else if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 1 && i != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void v0(int i) {
        String str = i != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 1 ? 3 : 2];
        if (i != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i == 1) {
            throw new IllegalStateException(str2);
        }
    }

    public abstract Record A0(Map map, mh mhVar, boolean z);

    public abstract Record B0(ReadableMap readableMap, mh mhVar, boolean z);

    public abstract ko8 C0(String str);

    public abstract ko8 D0(String str, String str2);

    public abstract boolean E0();

    public abstract boolean F0();

    public l0 G0(n0 n0Var) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    public l0 H0(t01 t01Var) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    @Override // defpackage.mn3
    public void J(Object obj) {
        if (obj instanceof String) {
            ((ArrayList) this.y).add((String) obj);
        }
    }

    public abstract String J0();

    public l0 K0(lv lvVar, boolean z) {
        String str;
        n0 ivVar;
        l0 l0VarG0;
        e74.c(lvVar);
        int i = lvVar.x;
        y yVar = lvVar.A;
        if (z) {
            if (!lvVar.o()) {
                str = "object implicit - explicit expected.";
                a66.m(str);
                return null;
            }
            l0VarG0 = yVar.b();
            z0(l0VarG0);
            z0(l0VarG0);
            return l0VarG0;
        }
        if (1 == i) {
            str = "object explicit - implicit expected.";
            a66.m(str);
            return null;
        }
        l0 l0VarB = yVar.b();
        if (i == 3) {
            switch (lvVar.B) {
                case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                    ivVar = new iv(l0VarB);
                    break;
                case 1:
                    w01 w01Var = new w01(l0VarB, 0);
                    w01Var.z = -1;
                    ivVar = w01Var;
                    break;
                default:
                    w01 w01Var2 = new w01(l0VarB, 1);
                    w01Var2.z = -1;
                    ivVar = w01Var2;
                    break;
            }
            l0VarG0 = G0(ivVar);
        } else if (i != 4) {
            z0(l0VarB);
            l0VarG0 = l0VarB;
        } else {
            l0VarG0 = l0VarB instanceof n0 ? G0((n0) l0VarB) : H0((t01) l0VarB);
        }
        z0(l0VarG0);
        return l0VarG0;
    }

    @Override // defpackage.nj8
    public xe4 L() {
        throw null;
    }

    public abstract String L0();

    public k84 M0(nh3 nh3Var) {
        k84 k84Var;
        Object k84Var2;
        nh3Var.getClass();
        try {
            Constructor declaredConstructor = yh7.q(nh3Var).getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            k84Var = new k84(4, declaredConstructor);
        } catch (NoSuchMethodException unused) {
            k84Var = null;
        }
        if (k84Var != null) {
            return k84Var;
        }
        Iterator it = nh3Var.f().iterator();
        boolean z = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            List parameters = ((ki3) next).getParameters();
            if (parameters == null || !parameters.isEmpty()) {
                Iterator it2 = parameters.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!((hj3) it2.next()).g()) {
                        }
                    }
                }
            }
            if (!z) {
                z = true;
                obj = next;
            }
            obj = null;
            break;
        }
        ki3 ki3Var = (ki3) obj;
        k84 k84Var3 = ki3Var == null ? null : new k84(5, ki3Var);
        if (k84Var3 != null) {
            return k84Var3;
        }
        Class clsQ = yh7.q(nh3Var);
        try {
            Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, Object.class);
            objInvoke.getClass();
            int iIntValue = ((Integer) objInvoke).intValue();
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod2.setAccessible(true);
            k84Var2 = new w51(declaredMethod2, iIntValue, clsQ);
        } catch (Throwable unused2) {
            try {
                Class<?> cls = Class.forName("sun.misc.Unsafe");
                Field declaredField = cls.getDeclaredField("theUnsafe");
                declaredField.setAccessible(true);
                k84Var2 = new fm(cls.getMethod("allocateInstance", Class.class), declaredField.get(null), clsQ, 15);
            } catch (Throwable unused3) {
                k84Var2 = new k84(18, clsQ);
            }
        }
        return new k84(3, k84Var2);
    }

    public abstract String N0();

    public abstract Uri O0();

    public abstract boolean P0();

    public abstract boolean Q0();

    public boolean R0() {
        int i;
        ut6 ut6Var = (ut6) this.y;
        View view = ut6Var.c.e0;
        if (view != null) {
            i = 4;
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    i = 2;
                } else if (visibility != 4) {
                    if (visibility != 8) {
                        p70.s(pa3.g(visibility, "Unknown visibility "));
                        return false;
                    }
                    i = 3;
                }
            }
        } else {
            i = 0;
        }
        int i2 = ut6Var.a;
        if (i != i2) {
            return (i == 2 || i2 == 2) ? false : true;
        }
        return true;
    }

    public abstract long S0();

    public abstract long T0();

    public abstract ko8[] U0();

    public void V0(o85 o85Var) {
        ArrayDeque arrayDeque = (ArrayDeque) this.y;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(o85Var);
        }
    }

    public void W0(byte b) {
        ((ByteBuffer) this.y).put(b);
    }

    public void X0(int i) {
        ByteBuffer byteBuffer = (ByteBuffer) this.y;
        if (byteBuffer == null || i > byteBuffer.capacity()) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
            this.y = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        }
        ((ByteBuffer) this.y).clear();
    }

    public abstract void Y0(String[] strArr);

    public abstract void Z0(Object obj, long j, byte b);

    public abstract boolean a1(long j, Object obj);

    public abstract void b1(Object obj, long j, boolean z);

    public abstract float c1(long j, Object obj);

    @Override // defpackage.nj8
    public Context d0() {
        throw null;
    }

    public abstract void d1(Object obj, long j, float f);

    public abstract double e1(long j, Object obj);

    public boolean equals(Object obj) {
        switch (this.x) {
            case 1:
                return this == obj;
            default:
                return super.equals(obj);
        }
    }

    public void f1() {
        ii8 ii8Var = ((ni8) this.y).D;
        ni8.g(ii8Var);
        ii8Var.f1();
    }

    public abstract void g1(Object obj, long j, double d);

    public cd getAnnotations() {
        cd cdVar = (cd) this.y;
        if (cdVar != null) {
            return cdVar;
        }
        v0(1);
        throw null;
    }

    public vn3 getType() {
        vn3 vn3Var = (vn3) this.y;
        if (vn3Var != null) {
            return vn3Var;
        }
        u0(1);
        throw null;
    }

    @Override // defpackage.nj8
    public s9 h0() {
        throw null;
    }

    @Override // defpackage.mn3
    public void j() {
        Y0((String[]) ((ArrayList) this.y).toArray(new String[0]));
    }

    @Override // defpackage.mn3
    public ln3 m(uh0 uh0Var) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void o0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.y;
        view.getClass();
        str.getClass();
        switch (str.hashCode()) {
            case -2018402664:
                if (str.equals("mixBlendMode")) {
                    baseViewManager.setMixBlendMode(view, (String) obj);
                    break;
                }
                break;
            case -1898517556:
                if (str.equals("onPointerEnterCapture")) {
                    Boolean bool = (Boolean) obj;
                    baseViewManager.setPointerEnterCapture(view, bool != null ? bool.booleanValue() : false);
                    break;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    Double d = (Double) obj;
                    baseViewManager.setTranslateX(view, d != null ? (float) d.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    Double d2 = (Double) obj;
                    baseViewManager.setTranslateY(view, d2 != null ? (float) d2.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -1589741021:
                if (str.equals("shadowColor")) {
                    Context context = view.getContext();
                    context.getClass();
                    baseViewManager.setShadowColor(view, ColorPropConverter.getColor(obj, context, 0));
                    break;
                }
                break;
            case -1489432511:
                if (str.equals("outlineColor")) {
                    Context context2 = view.getContext();
                    context2.getClass();
                    baseViewManager.setOutlineColor(view, ColorPropConverter.getColor(obj, context2));
                    break;
                }
                break;
            case -1474494833:
                if (str.equals("outlineStyle")) {
                    baseViewManager.setOutlineStyle(view, (String) obj);
                    break;
                }
                break;
            case -1471148380:
                if (str.equals("outlineWidth")) {
                    Double d3 = (Double) obj;
                    baseViewManager.setOutlineWidth(view, d3 != null ? (float) d3.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case -1351902487:
                if (str.equals("onClick")) {
                    Boolean bool2 = (Boolean) obj;
                    baseViewManager.setClick(view, bool2 != null ? bool2.booleanValue() : false);
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    baseViewManager.setFilter(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    Double d4 = (Double) obj;
                    baseViewManager.setOpacity(view, d4 != null ? (float) d4.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -1247970794:
                if (str.equals("onPointerOutCapture")) {
                    Boolean bool3 = (Boolean) obj;
                    baseViewManager.setPointerOutCapture(view, bool3 != null ? bool3.booleanValue() : false);
                    break;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    Double d5 = (Double) obj;
                    baseViewManager.setBorderTopLeftRadius(view, d5 != null ? (float) d5.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case -1219666915:
                if (str.equals("onClickCapture")) {
                    Boolean bool4 = (Boolean) obj;
                    baseViewManager.setClickCapture(view, bool4 != null ? bool4.booleanValue() : false);
                    break;
                }
                break;
            case -1036769289:
                if (str.equals("onPointerMoveCapture")) {
                    Boolean bool5 = (Boolean) obj;
                    baseViewManager.setPointerMoveCapture(view, bool5 != null ? bool5.booleanValue() : false);
                    break;
                }
                break;
            case -994557277:
                if (str.equals("screenReaderFocusable")) {
                    Boolean bool6 = (Boolean) obj;
                    baseViewManager.setScreenReaderFocusable(view, bool6 != null ? bool6.booleanValue() : false);
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    Double d6 = (Double) obj;
                    baseViewManager.setScaleX(view, d6 != null ? (float) d6.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    Double d7 = (Double) obj;
                    baseViewManager.setScaleY(view, d7 != null ? (float) d7.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -877170387:
                if (str.equals("testID")) {
                    baseViewManager.setTestId(view, (String) obj);
                    break;
                }
                break;
            case -781597262:
                if (str.equals("transformOrigin")) {
                    baseViewManager.setTransformOrigin(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -731417480:
                if (str.equals("zIndex")) {
                    Double d8 = (Double) obj;
                    baseViewManager.setZIndex(view, d8 != null ? (float) d8.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -112141555:
                if (str.equals("onPointerLeaveCapture")) {
                    Boolean bool7 = (Boolean) obj;
                    baseViewManager.setPointerLeaveCapture(view, bool7 != null ? bool7.booleanValue() : false);
                    break;
                }
                break;
            case -101663499:
                if (str.equals("accessibilityHint")) {
                    baseViewManager.setAccessibilityHint(view, (String) obj);
                    break;
                }
                break;
            case -101359900:
                if (str.equals("accessibilityRole")) {
                    baseViewManager.setAccessibilityRole(view, (String) obj);
                    break;
                }
                break;
            case -80891667:
                if (str.equals("renderToHardwareTextureAndroid")) {
                    Boolean bool8 = (Boolean) obj;
                    baseViewManager.setRenderToHardwareTexture(view, bool8 != null ? bool8.booleanValue() : false);
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    Double d9 = (Double) obj;
                    baseViewManager.setRotation(view, d9 != null ? (float) d9.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    Double d10 = (Double) obj;
                    baseViewManager.setElevation(view, d10 != null ? (float) d10.doubleValue() : 0.0f);
                    break;
                }
                break;
            case 3506294:
                if (str.equals("role")) {
                    baseViewManager.setRole(view, (String) obj);
                    break;
                }
                break;
            case 17941018:
                if (str.equals("onPointerEnter")) {
                    Boolean bool9 = (Boolean) obj;
                    baseViewManager.setPointerEnter(view, bool9 != null ? bool9.booleanValue() : false);
                    break;
                }
                break;
            case 24119801:
                if (str.equals("onPointerLeave")) {
                    Boolean bool10 = (Boolean) obj;
                    baseViewManager.setPointerLeave(view, bool10 != null ? bool10.booleanValue() : false);
                    break;
                }
                break;
            case 36255470:
                if (str.equals("accessibilityLiveRegion")) {
                    baseViewManager.setAccessibilityLiveRegion(view, (String) obj);
                    break;
                }
                break;
            case 132353428:
                if (str.equals("onPointerOverCapture")) {
                    Boolean bool11 = (Boolean) obj;
                    baseViewManager.setPointerOverCapture(view, bool11 != null ? bool11.booleanValue() : false);
                    break;
                }
                break;
            case 317346576:
                if (str.equals("onPointerOut")) {
                    Boolean bool12 = (Boolean) obj;
                    baseViewManager.setPointerOut(view, bool12 != null ? bool12.booleanValue() : false);
                    break;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    Double d11 = (Double) obj;
                    baseViewManager.setBorderTopRightRadius(view, d11 != null ? (float) d11.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    Double d12 = (Double) obj;
                    baseViewManager.setBorderBottomLeftRadius(view, d12 != null ? (float) d12.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    Double d13 = (Double) obj;
                    baseViewManager.setBorderBottomRightRadius(view, d13 != null ? (float) d13.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 743055051:
                if (str.equals("boxShadow")) {
                    baseViewManager.setBoxShadow(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 746986311:
                if (str.equals("importantForAccessibility")) {
                    baseViewManager.setImportantForAccessibility(view, (String) obj);
                    break;
                }
                break;
            case 1052666732:
                if (str.equals("transform")) {
                    baseViewManager.setTransform(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1146842694:
                if (str.equals("accessibilityLabel")) {
                    baseViewManager.setAccessibilityLabel(view, (String) obj);
                    break;
                }
                break;
            case 1153872867:
                if (str.equals("accessibilityState")) {
                    baseViewManager.setViewState(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1156088003:
                if (str.equals("accessibilityValue")) {
                    baseViewManager.setAccessibilityValue(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1247744079:
                if (str.equals("onPointerMove")) {
                    Boolean bool13 = (Boolean) obj;
                    baseViewManager.setPointerMove(view, bool13 != null ? bool13.booleanValue() : false);
                    break;
                }
                break;
            case 1247809874:
                if (str.equals("onPointerOver")) {
                    Boolean bool14 = (Boolean) obj;
                    baseViewManager.setPointerOver(view, bool14 != null ? bool14.booleanValue() : false);
                    break;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    Context context3 = view.getContext();
                    context3.getClass();
                    baseViewManager.setBackgroundColor(view, ColorPropConverter.getColor(obj, context3, 0));
                    break;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    Double d14 = (Double) obj;
                    baseViewManager.setBorderRadius(view, d14 != null ? (float) d14.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 1407295349:
                if (str.equals("outlineOffset")) {
                    Double d15 = (Double) obj;
                    baseViewManager.setOutlineOffset(view, d15 != null ? (float) d15.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 1505602511:
                if (str.equals("accessibilityActions")) {
                    baseViewManager.setAccessibilityActions(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1761903244:
                if (str.equals("accessibilityCollection")) {
                    baseViewManager.setAccessibilityCollection(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1865277756:
                if (str.equals("accessibilityLabelledBy")) {
                    baseViewManager.setAccessibilityLabelledBy(view, new DynamicFromObject(obj));
                    break;
                }
                break;
            case 1993034687:
                if (str.equals("accessibilityCollectionItem")) {
                    baseViewManager.setAccessibilityCollectionItem(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 2045685618:
                if (str.equals("nativeID")) {
                    baseViewManager.setNativeId(view, (String) obj);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.nj8
    public yg8 q() {
        throw null;
    }

    @Override // defpackage.fb
    public List r0() {
        return (List) this.y;
    }

    @Override // defpackage.fb
    public boolean t0() {
        List list = (List) this.y;
        return list.isEmpty() || (list.size() == 1 && ((gl3) list.get(0)).c());
    }

    public String toString() {
        switch (this.x) {
            case 4:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.y;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            case 10:
                String string = ((JSONObject) this.y).toString();
                string.getClass();
                return string;
            default:
                return super.toString();
        }
    }

    public abstract void w0(wd7 wd7Var);

    public abstract boolean x0();

    @Override // defpackage.yw7
    /* JADX INFO: renamed from: y, reason: from bridge method before code generation */
    public void i0(View view, String str, ReadableArray readableArray) {
        view.getClass();
        str.getClass();
        readableArray.getClass();
    }

    public abstract boolean y0();

    @Override // defpackage.nj8
    public ii8 z() {
        throw null;
    }

    public void z0(l0 l0Var) {
        if (((Class) this.y).isInstance(l0Var)) {
            return;
        }
        a66.m("unexpected object: ".concat(l0Var.getClass().getName()));
    }

    @Override // defpackage.mn3
    public void q0(xh0 xh0Var) {
    }

    @Override // defpackage.mn3
    public void N(uh0 uh0Var, vi4 vi4Var) {
    }

    public ko8(ni8 ni8Var) {
        this.x = 17;
        lq7.l(ni8Var);
        this.y = ni8Var;
    }

    public /* synthetic */ ko8(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public ko8(cd cdVar) {
        this.x = 3;
        if (cdVar != null) {
            this.y = cdVar;
        } else {
            v0(0);
            throw null;
        }
    }

    public ko8(BaseViewManager baseViewManager) {
        this.x = 6;
        baseViewManager.getClass();
        this.y = baseViewManager;
    }

    public ko8(vn3 vn3Var) {
        this.x = 2;
        if (vn3Var != null) {
            this.y = vn3Var;
        } else {
            u0(0);
            throw null;
        }
    }

    public ko8(kh7 kh7Var, lh7 lh7Var) {
        this.x = 13;
        lh7Var.getClass();
        this.y = lh7Var;
    }

    public ko8(ut6 ut6Var) {
        this.x = 8;
        ut6Var.getClass();
        this.y = ut6Var;
    }
}
