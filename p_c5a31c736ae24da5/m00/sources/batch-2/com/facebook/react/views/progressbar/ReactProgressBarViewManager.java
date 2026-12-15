package com.facebook.react.views.progressbar;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactProgressBarViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 D2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u001b\u0010\u0017J!\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0011J!\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u001d\u0010\u0011J\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030 H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0014¢\u0006\u0004\b+\u0010,J_\u0010;\u001a\u00020:2\u0006\u0010\n\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00100\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u00010.2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002022\u0006\u00107\u001a\u0002042\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b;\u0010<R2\u0010?\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120>0=8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b?\u0010@\u0012\u0004\bA\u0010\u0005R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"},
    d2 = {"Lcom/facebook/react/views/progressbar/ReactProgressBarViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lfc5;", "Loo3;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "context", "createViewInstance", "(Lz97;)Lfc5;", "view", "value", "", "setStyleAttr", "(Lfc5;Ljava/lang/String;)V", "", "setColor", "(Lfc5;Ljava/lang/Integer;)V", "", "setIndeterminate", "(Lfc5;Z)V", "", "setProgress", "(Lfc5;D)V", "setAnimating", "setTestID", "setTypeAttr", "createShadowNodeInstance", "()Loo3;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "root", "", "extraData", "updateExtraData", "(Lfc5;Ljava/lang/Object;)V", "onAfterUpdateTransaction", "(Lfc5;)V", "Lyw7;", "getDelegate", "()Lyw7;", "Landroid/content/Context;", "Lcom/facebook/react/bridge/ReadableMap;", "localData", "props", "state", "", "width", "Ll78;", "widthMode", "height", "heightMode", "", "attachmentsPositions", "", "measure", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLl78;FLl78;[F)J", "Ljava/util/WeakHashMap;", "Landroid/util/Pair;", "measuredStyles", "Ljava/util/WeakHashMap;", "getMeasuredStyles$annotations", "delegate", "Lyw7;", "Companion", "ks5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactProgressBarViewManager extends BaseViewManager<fc5, oo3> implements jx7 {
    public static final String DEFAULT_STYLE = "Normal";
    public static final String PROP_ANIMATING = "animating";
    public static final String PROP_ATTR = "typeAttr";
    public static final String PROP_INDETERMINATE = "indeterminate";
    public static final String PROP_PROGRESS = "progress";
    public static final String PROP_STYLE = "styleAttr";
    public static final String REACT_CLASS = "AndroidProgressBar";
    public static final ks5 Companion = new ks5();
    private static final Object progressBarCtorLock = new Object();
    private final WeakHashMap<Integer, Pair<Integer, Integer>> measuredStyles = new WeakHashMap<>();
    private final yw7 delegate = new ha(this, 1);

    public oo3 createShadowNodeInstance() {
        return new oo3();
    }

    public fc5 createViewInstance(z97 context) {
        context.getClass();
        fc5 fc5Var = new fc5(context);
        fc5Var.y = true;
        fc5Var.z = true;
        return fc5Var;
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public Class<oo3> getShadowNodeClass() {
        return oo3.class;
    }

    public long measure(Context context, ReadableMap localData, ReadableMap props, ReadableMap state, float width, l78 widthMode, float height, l78 heightMode, float[] attachmentsPositions) {
        ProgressBar progressBar;
        context.getClass();
        widthMode.getClass();
        heightMode.getClass();
        ks5 ks5Var = Companion;
        String string = props != null ? props.getString(PROP_STYLE) : null;
        ks5Var.getClass();
        int iA = ks5.a(string);
        WeakHashMap<Integer, Pair<Integer, Integer>> weakHashMap = this.measuredStyles;
        Integer numValueOf = Integer.valueOf(iA);
        Pair<Integer, Integer> pairCreate = weakHashMap.get(numValueOf);
        if (pairCreate == null) {
            synchronized (progressBarCtorLock) {
                progressBar = new ProgressBar(context, null, iA);
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            progressBar.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            pairCreate = Pair.create(Integer.valueOf(progressBar.getMeasuredWidth()), Integer.valueOf(progressBar.getMeasuredHeight()));
            weakHashMap.put(numValueOf, pairCreate);
        }
        Pair<Integer, Integer> pair = pairCreate;
        return ((long) Float.floatToRawIntBits(ak4.A(((Number) pair.second).intValue()))) | (((long) Float.floatToRawIntBits(ak4.A(((Number) pair.first).intValue()))) << 32);
    }

    public void onAfterUpdateTransaction(fc5 view) {
        view.getClass();
        view.a();
    }

    @ls5(name = PROP_ANIMATING)
    public void setAnimating(fc5 view, boolean value) {
        view.getClass();
        view.setAnimating$ReactAndroid(value);
    }

    @ls5(customType = "Color", name = "color")
    public void setColor(fc5 view, Integer value) {
        view.getClass();
        view.setColor$ReactAndroid(value);
    }

    @ls5(name = PROP_INDETERMINATE)
    public void setIndeterminate(fc5 view, boolean value) {
        view.getClass();
        view.setIndeterminate$ReactAndroid(value);
    }

    @ls5(name = PROP_PROGRESS)
    public void setProgress(fc5 view, double value) {
        view.getClass();
        view.setProgress$ReactAndroid(value);
    }

    @ls5(name = PROP_STYLE)
    public void setStyleAttr(fc5 view, String value) {
        view.getClass();
        view.setStyle$ReactAndroid(value);
    }

    public void setTestID(fc5 view, String value) {
        view.getClass();
        super.setTestId(view, value);
    }

    public /* bridge */ void setTypeAttr(View view, String str) {
        setTypeAttr((fc5) view, str);
    }

    public void updateExtraData(fc5 root, Object extraData) {
        root.getClass();
        extraData.getClass();
    }

    @ls5(name = PROP_ATTR)
    public void setTypeAttr(fc5 view, String value) {
        view.getClass();
    }

    public /* bridge */ void setAnimating(View view, boolean z) {
        setAnimating((fc5) view, z);
    }

    public /* bridge */ void setColor(View view, Integer num) {
        setColor((fc5) view, num);
    }

    public /* bridge */ void setIndeterminate(View view, boolean z) {
        setIndeterminate((fc5) view, z);
    }

    public /* bridge */ void setProgress(View view, double d) {
        setProgress((fc5) view, d);
    }

    public /* bridge */ void setStyleAttr(View view, String str) {
        setStyleAttr((fc5) view, str);
    }

    public /* bridge */ void setTestID(View view, String str) {
        setTestID((fc5) view, str);
    }

    private static /* synthetic */ void getMeasuredStyles$annotations() {
    }
}
