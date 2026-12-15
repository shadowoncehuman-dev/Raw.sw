package defpackage;

import android.widget.ImageView;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class tj7 {
    public static final Map a;
    public static final Map b;
    public static final Map c;

    static {
        Pair pair = new Pair("topChange", y14.R(new Pair("phasedRegistrationNames", x14.U(new Pair[]{new Pair("bubbled", "onChange"), new Pair("captured", "onChangeCapture")}))));
        Pair pair2 = new Pair("topSelect", y14.R(new Pair("phasedRegistrationNames", x14.U(new Pair[]{new Pair("bubbled", "onSelect"), new Pair("captured", "onSelectCapture")}))));
        yc7.y.getClass();
        a = x14.U(new Pair[]{pair, pair2, new Pair("topTouchStart", y14.R(new Pair("phasedRegistrationNames", x14.U(new Pair[]{new Pair("bubbled", "onTouchStart"), new Pair("captured", "onTouchStartCapture")})))), new Pair("topTouchMove", y14.R(new Pair("phasedRegistrationNames", x14.U(new Pair[]{new Pair("bubbled", "onTouchMove"), new Pair("captured", "onTouchMoveCapture")})))), new Pair("topTouchEnd", y14.R(new Pair("phasedRegistrationNames", x14.U(new Pair[]{new Pair("bubbled", "onTouchEnd"), new Pair("captured", "onTouchEndCapture")})))), new Pair("topTouchCancel", y14.R(new Pair("phasedRegistrationNames", x14.U(new Pair[]{new Pair("bubbled", "onTouchCancel"), new Pair("captured", "onTouchCancelCapture")}))))});
        b = x14.U(new Pair[]{new Pair("topContentSizeChange", bv0.p("registrationName", "onContentSizeChange")), new Pair("topLayout", bv0.p("registrationName", "onLayout")), new Pair("topLoadingError", bv0.p("registrationName", "onLoadingError")), new Pair("topLoadingFinish", bv0.p("registrationName", "onLoadingFinish")), new Pair("topLoadingStart", bv0.p("registrationName", "onLoadingStart")), new Pair("topSelectionChange", bv0.p("registrationName", "onSelectionChange")), new Pair("topMessage", bv0.p("registrationName", "onMessage")), new Pair("topScrollBeginDrag", bv0.p("registrationName", "onScrollBeginDrag")), new Pair("topScrollEndDrag", bv0.p("registrationName", "onScrollEndDrag")), new Pair("topScroll", bv0.p("registrationName", "onScroll")), new Pair("topMomentumScrollBegin", bv0.p("registrationName", "onMomentumScrollBegin")), new Pair("topMomentumScrollEnd", bv0.p("registrationName", "onMomentumScrollEnd"))});
        c = x14.U(new Pair[]{new Pair("UIView", y14.R(new Pair("ContentMode", x14.U(new Pair[]{new Pair("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal())), new Pair("ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal())), new Pair("ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal()))})))), new Pair("StyleConstants", y14.R(new Pair("PointerEventsValues", x14.U(new Pair[]{new Pair("none", 0), new Pair("boxNone", 1), new Pair("boxOnly", 2), new Pair("unspecified", 3)})))), new Pair("AccessibilityEventTypes", x14.U(new Pair[]{new Pair("typeWindowStateChanged", 32), new Pair("typeViewFocused", 8), new Pair("typeViewClicked", 1)}))});
    }
}
