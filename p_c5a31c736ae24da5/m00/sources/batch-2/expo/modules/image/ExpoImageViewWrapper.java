package expo.modules.image;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bumptech.glide.a;
import defpackage.di2;
import defpackage.dr0;
import defpackage.dr1;
import defpackage.e9;
import defpackage.ec6;
import defpackage.eo2;
import defpackage.kl1;
import defpackage.l02;
import defpackage.q58;
import expo.modules.image.enums.ContentFit;
import expo.modules.image.enums.Priority;
import expo.modules.image.records.CachePolicy;
import expo.modules.image.records.ContentPosition;
import expo.modules.image.records.DecodeFormat;
import expo.modules.image.records.ImageTransition;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 æ\u00012\u00020\u0001:\u0002ç\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010!\u001a\u00020\nH\u0000¢\u0006\u0004\b \u0010\u001cJ\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u001cJ\u0015" +
    "\u0010#\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b#\u0010$J#\u0010)\u001a\u00020\n2\b\b\u0002\u0010%\u001a\u00020\b2\b\b\u0002\u0010&\u001a\u00020\bH\u0000¢\u0006\u0004\b'\u0010(J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020*2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010+J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020,2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010-J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\n2\u0006\u0010/\u001a\u0002022\u0006\u00103\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u00105J/\u00106\u001a\u00020\n2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u0004\u0018\u0001092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020908H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b>\u0010?J-\u0010D\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u0001092\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010C\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\nH\u0002¢\u0006\u0004\bI\u0010\u001cR\u001a\u0010O\u001a\u00020J8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010S\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010U\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010TR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR!\u0010b" +
    "\u001a\b\u0012\u0004\u0012\u00020\n0]8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR!\u0010f\u001a\b\u0012\u0004\u0012\u00020c0]8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bd\u0010_\u001a\u0004\be\u0010aR!\u0010j\u001a\b\u0012\u0004\u0012\u00020g0]8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bh\u0010_\u001a\u0004\bi\u0010aR!\u0010n\u001a\b\u0012\u0004\u0012\u00020k0]8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bl\u0010_\u001a\u0004\bm\u0010aR!\u0010q\u001a\b\u0012\u0004\u0012\u00020\n0]8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bo\u0010_\u001a\u0004\bp\u0010aR(\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b:\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR(\u0010w\u001a\b\u0012\u0004\u0012\u000209088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bw\u0010r\u001a\u0004\bx\u0010t\"\u0004\by\u0010vR.\u0010z\u001a\u0004\u0018\u00010\u00142\b\u00103\u001a\u0004\u0018\u00010\u00148\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR,\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R3\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0007\u00103\u001a\u00030\u0087\u00018\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R3\u0010\u008e\u0001\u001a\u00030\u0087\u00012\u0007\u00103\u001a\u00030\u0087\u00018\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u0089\u0001\u001a\u0006\b\u008f\u0001\u0010\u008b\u0001\"\u0006\b\u0090\u0001\u0010\u008d\u0001R3\u0010\u0092\u0001\u001a\u00030\u0091\u00012\u0007\u00103\u001a\u00030\u0091\u00018\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R2\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00142\b\u00103" +
    "\u001a\u0004\u0018\u00010\u00148\u0000@@X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010{\u001a\u0005\b\u0099\u0001\u0010}\"\u0005\b\u009a\u0001\u0010\u007fRS\u0010\u009d\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u009c\u0001\u0012\u0005\u0012\u00030\u009c\u0001\u0018\u00010\u009b\u00012\u0017\u00103\u001a\u0013\u0012\u0005\u0012\u00030\u009c\u0001\u0012\u0005\u0012\u00030\u009c\u0001\u0018\u00010\u009b\u00018\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R0\u0010£\u0001\u001a\u00020\b2\u0006\u00103\u001a\u00020\b8\u0000@@X\u0080\u000e¢\u0006\u0017\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0005\b§\u0001\u0010\fR0\u0010¨\u0001\u001a\u00020\b2\u0006\u00103\u001a\u00020\b8\u0000@@X\u0080\u000e¢\u0006\u0017\n\u0006\b¨\u0001\u0010¤\u0001\u001a\u0006\b©\u0001\u0010¦\u0001\"\u0005\bª\u0001\u0010\fR7\u0010«\u0001\u001a\u0005\u0018\u00010\u009c\u00012\t\u00103\u001a\u0005\u0018\u00010\u009c\u00018\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R7\u0010±\u0001\u001a\u0005\u0018\u00010\u009c\u00012\t\u00103\u001a\u0005\u0018\u00010\u009c\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010¬\u0001\u001a\u0006\b²\u0001\u0010®\u0001\"\u0006\b³\u0001\u0010°\u0001R0\u0010´\u0001\u001a\u00020\b2\u0006\u00103\u001a\u00020\b8\u0000@@X\u0080\u000e¢\u0006\u0017\n\u0006\b´\u0001\u0010¤\u0001\u001a\u0006\bµ\u0001\u0010¦\u0001\"\u0005\b¶\u0001\u0010\fR3\u0010¸\u0001\u001a\u00030·\u00012\u0007\u00103\u001a\u00030·\u00018\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R(\u0010¾\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¾\u0001\u0010¤\u0001\u001a\u0006\b¿\u0001\u0010¦\u0001\"\u0005\bÀ\u0001\u0010\fR(\u0010Á\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÁ\u0001\u0010¤\u0001\u001a\u0006\bÂ" +
    "\u0001\u0010¦\u0001\"\u0005\bÃ\u0001\u0010\fR*\u0010Å\u0001\u001a\u00030Ä\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R*\u0010Ì\u0001\u001a\u00030Ë\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÌ\u0001\u0010Í\u0001\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R(\u0010Ò\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÒ\u0001\u0010¤\u0001\u001a\u0006\bÓ\u0001\u0010¦\u0001\"\u0005\bÔ\u0001\u0010\fR\u001b\u0010Õ\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001b\u0010×\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ö\u0001R\u0019\u0010Ø\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010¤\u0001R\u0017\u0010I\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010¤\u0001R\u0019\u0010Ù\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010¤\u0001R\u0019\u0010Ú\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010¤\u0001R\u0018\u0010Þ\u0001\u001a\u00030Û\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÜ\u0001\u0010Ý\u0001R\u0017\u0010á\u0001\u001a\u00020.8BX\u0082\u0004¢\u0006\b\u001a\u0006\bß\u0001\u0010à\u0001R\u0018\u0010ã\u0001\u001a\u0004\u0018\u0001098BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b;\u0010â\u0001R\u0019\u0010å\u0001\u001a\u0004\u0018\u0001098BX\u0082\u0004¢\u0006\b\u001a\u0006\bä\u0001\u0010â\u0001¨\u0006è\u0001"}, d2 = {"Lexpo/modules/image/ExpoImageViewWrapper;", "Ll02;", "Landroid/content/Context;", "context", "Lmh;", "appContext", "<init>", "(Landroid/content/Context;Lmh;)V", "", "setAnimating", "", "setIsAnimating", "(Z)V", "Lr23;", "target", "Landroid/graphics/drawable/Drawable;", "resource", "isPlaceholder", "onResourceReady", "(Lr23;Landroid/graphics/drawable/Drawable;Z)Z", "", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "noteVisibilityOnBackground$expo_image_release",
    "()V", "noteVisibilityOnBackground", "releaseForMemoryIfOffscreen$expo_image_release", "releaseForMemoryIfOffscreen", "restoreAfterMemoryRelease$expo_image_release", "restoreAfterMemoryRelease", "onViewDestroys", "onTargetCleared", "(Lr23;)V", "shouldRerenderBecauseOfResize", "force", "rerenderIfNeeded$expo_image_release", "(ZZ)V", "rerenderIfNeeded", "Lan2;", "(Lan2;Z)V", "Landroid/graphics/drawable/Animatable;", "(Landroid/graphics/drawable/Animatable;Z)V", "Llz1;", "view", "copyProps", "(Llz1;)V", "Landroid/view/View;", "value", "setIsScreenReaderFocusable", "(Landroid/view/View;Z)V", "configureView", "(Llz1;Lr23;Landroid/graphics/drawable/Drawable;Z)V", "", "Lbt6;", "sources", "getBestSource", "(Ljava/util/List;)Lbt6;", "Lc36;", "createPropOptions", "()Lc36;", "newBestSource", "Lco2;", "newBestSourceModel", "newBestPlaceholderModel", "cleanIfNeeded", "(Lbt6;Lco2;Lco2;)Z", "Lkl1;", "createDownsampleStrategy", "(Lr23;)Lkl1;", "clearViewBeforeChangingSource", "Lz26;", "requestManager$1", "Lz26;", "getRequestManager$expo_image_release", "()Lz26;", "requestManager", "Lfw4;", "progressListener", "Lfw4;", "firstView", "Llz1;", "secondView", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "firstTarget", "Lr23;", "secondTarget", "foregroundTarget", "Lrw7;", "onLoadStart$delegate", "Lsw7;", "getOnLoadStart$expo_image_release", "()Lrw7;", "onLoadStart", "Lexpo/modules/image/records/ImageProgressEvent;", "onProgress$delegate", "getOnProgress$expo_image_release", "onProgress", "Lexpo/modules/image/records/ImageErrorEvent;", "onError$delegate", "getOnError$expo_image_release", "onError", "Lexpo/modules/image/records/ImageLoadEvent;", "onLoad$delegate", "getOnLoad$expo_image_release", "onLoad", "onDisplay$delegate", "getOnDisplay$expo_image_release", "onDisplay", "Ljava/util/List;", "getSources$expo_image_release", "()Ljava/util/List;", "setSources$expo_image_release", "(Ljava/util/List;)V", "placeholders", "getPlaceholders$expo_image_release", "setPlaceholders$expo_image_release", "blurRadius", "Ljava/lang/Integer;",
    "getBlurRadius$expo_image_release", "()Ljava/lang/Integer;", "setBlurRadius$expo_image_release", "(Ljava/lang/Integer;)V", "Lexpo/modules/image/records/ImageTransition;", "transition", "Lexpo/modules/image/records/ImageTransition;", "getTransition$expo_image_release", "()Lexpo/modules/image/records/ImageTransition;", "setTransition$expo_image_release", "(Lexpo/modules/image/records/ImageTransition;)V", "Lexpo/modules/image/enums/ContentFit;", "contentFit", "Lexpo/modules/image/enums/ContentFit;", "getContentFit$expo_image_release", "()Lexpo/modules/image/enums/ContentFit;", "setContentFit$expo_image_release", "(Lexpo/modules/image/enums/ContentFit;)V", "placeholderContentFit", "getPlaceholderContentFit$expo_image_release", "setPlaceholderContentFit$expo_image_release", "Lexpo/modules/image/records/ContentPosition;", "contentPosition", "Lexpo/modules/image/records/ContentPosition;", "getContentPosition$expo_image_release", "()Lexpo/modules/image/records/ContentPosition;", "setContentPosition$expo_image_release", "(Lexpo/modules/image/records/ContentPosition;)V", "tintColor", "getTintColor$expo_image_release", "setTintColor$expo_image_release", "", "", "svgVariables", "Ljava/util/Map;", "getSvgVariables$expo_image_release", "()Ljava/util/Map;", "setSvgVariables$expo_image_release", "(Ljava/util/Map;)V", "isFocusableProp", "Z", "isFocusableProp$expo_image_release", "()Z", "setFocusableProp$expo_image_release", "accessible", "getAccessible$expo_image_release", "setAccessible$expo_image_release", "accessibilityLabel", "Ljava/lang/String;", "getAccessibilityLabel$expo_image_release", "()Ljava/lang/String;", "setAccessibilityLabel$expo_image_release", "(Ljava/lang/String;)V", "recyclingKey", "getRecyclingKey", "setRecyclingKey", "allowDownscaling", "getAllowDownscaling$expo_image_release", "setAllowDownscaling$expo_image_release", "Lexpo/modules/image/records/DecodeFormat;", "decodeFormat", "Lexpo/modules/image/records/DecodeFormat;", "getDecodeFormat$expo_image_release", "()Lexpo/modules/image/records/DecodeFormat;",
    "setDecodeFormat$expo_image_release", "(Lexpo/modules/image/records/DecodeFormat;)V", "autoplay", "getAutoplay$expo_image_release", "setAutoplay$expo_image_release", "lockResource", "getLockResource$expo_image_release", "setLockResource$expo_image_release", "Lexpo/modules/image/enums/Priority;", "priority", "Lexpo/modules/image/enums/Priority;", "getPriority$expo_image_release", "()Lexpo/modules/image/enums/Priority;", "setPriority$expo_image_release", "(Lexpo/modules/image/enums/Priority;)V", "Lexpo/modules/image/records/CachePolicy;", "cachePolicy", "Lexpo/modules/image/records/CachePolicy;", "getCachePolicy$expo_image_release", "()Lexpo/modules/image/records/CachePolicy;", "setCachePolicy$expo_image_release", "(Lexpo/modules/image/records/CachePolicy;)V", "shouldRerender", "getShouldRerender$expo_image_release", "setShouldRerender$expo_image_release", "loadedSource", "Lco2;", "loadedPlaceholder", "transformationMatrixChanged", "releasedForMemory", "onScreenWhenBackgrounded", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "activity", "getActiveView", "()Llz1;", "activeView", "()Lbt6;", "bestSource", "getBestPlaceholder", "bestPlaceholder", "Companion", "mz1", "expo-image_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpoImageViewWrapper extends l02 {
    static final /* synthetic */ wj3[] $$delegatedProperties;
    public static final mz1 Companion;
    private static WeakReference<Activity> activityRef;
    private static WeakReference<mh> appContextRef;
    private static final Set<ExpoImageViewWrapper> liveWrappers;
    private static final Handler memoryHandler;
    private static final Runnable releaseRunnable;
    private static z26 requestManager;
    private String accessibilityLabel;
    private boolean accessible;
    private boolean allowDownscaling;
    private boolean autoplay;
    private Integer blurRadius;
    private CachePolicy cachePolicy;
    private boolean clearViewBeforeChangingSource;
    private ContentFit contentFit;
    private ContentPosition contentPosition;
    private DecodeFormat decodeFormat;
    private r23 firstTarget;
    private final lz1 firstView;
    private r23 foregroundTarget;
    private boolean isFocusableProp;
    private co2 loadedPlaceholder;
    private co2 loadedSource;
    private boolean lockResource;
    private final Handler mainHandler;

    /* JADX INFO: renamed from: onDisplay$delegate, reason: from kotlin metadata */
    private final sw7 onDisplay;

    /* JADX INFO: renamed from: onError$delegate, reason: from kotlin metadata */
    private final sw7 onError;

    /* JADX INFO: renamed from: onLoad$delegate, reason: from kotlin metadata */
    private final sw7 onLoad;

    /* JADX INFO: renamed from: onLoadStart$delegate, reason: from kotlin metadata */
    private final sw7 onLoadStart;

    /* JADX INFO: renamed from: onProgress$delegate, reason: from kotlin metadata */
    private final sw7 onProgress;
    private boolean onScreenWhenBackgrounded;
    private ContentFit placeholderContentFit;
    private List<? extends bt6> placeholders;
    private Priority priority;
    private final fw4 progressListener;
    private String recyclingKey;
    private boolean releasedForMemory;

    /* JADX INFO: renamed from: requestManager$1, reason: from kotlin metadata */
    private final z26 requestManager;
    private r23 secondTarget;
    private final lz1 secondView;
    private boolean shouldRerender;
    private List<? extends bt6> sources;
    private Map<String, String> svgVariables;
    private Integer tintColor;
    private boolean transformationMatrixChanged;
    private ImageTransition transition;

    static {
        vd5 vd5Var = new vd5(ExpoImageViewWrapper.class, "onLoadStart", "getOnLoadStart$expo_image_release()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0);
        jz5 jz5Var = iz5.a;
        $$delegatedProperties = new wj3[]{jz5Var.f(vd5Var), dr0.d(ExpoImageViewWrapper.class, "onProgress", "getOnProgress$expo_image_release()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0, jz5Var), dr0.d(ExpoImageViewWrapper.class, "onError", "getOnError$expo_image_release()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0, jz5Var), dr0.d(ExpoImageViewWrapper.class, "onLoad", "getOnLoad$expo_image_release()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0, jz5Var), dr0.d(ExpoImageViewWrapper.class, "onDisplay", "getOnDisplay$expo_image_release()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0, jz5Var)};
        Companion = new mz1();
        liveWrappers = Collections.newSetFromMap(new WeakHashMap());
        memoryHandler = new Handler(Looper.getMainLooper());
        releaseRunnable = new e9(4);
        appContextRef = new WeakReference<>(null);
        activityRef = new WeakReference<>(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpoImageViewWrapper(Context context, mh mhVar) {
        z26 z26VarC;
        super(context, mhVar);
        context.getClass();
        mhVar.getClass();
        mz1 mz1Var = Companion;
        Activity activity = getActivity();
        mz1Var.getClass();
        activity.getClass();
        synchronized (mz1Var) {
            z26VarC = requestManager;
            if (z26VarC == null) {
                z26VarC = a.c(activity.getApplicationContext());
                z26VarC.getClass();
                requestManager = z26VarC;
                appContextRef = new WeakReference(mhVar);
                activityRef = new WeakReference(activity);
            } else if (!t73.d(appContextRef.get(), mhVar) || !t73.d(activityRef.get(), activity)) {
                z26VarC = a.c(activity.getApplicationContext());
                z26VarC.getClass();
                requestManager = z26VarC;
                appContextRef = new WeakReference(mhVar);
                activityRef = new WeakReference(activity);
            }
        }
        this.requestManager = z26VarC;
        this.progressListener = new fw4(new WeakReference(this));
        lz1 lz1Var = new lz1(getActivity());
        this.firstView = lz1Var;
        lz1 lz1Var2 = new lz1(getActivity());
        this.secondView = lz1Var2;
        this.mainHandler = new Handler(context.getMainLooper());
        this.firstTarget = new r23(new WeakReference(this));
        this.secondTarget = new r23(new WeakReference(this));
        this.onLoadStart = new sw7(this);
        this.onProgress = new sw7(this);
        this.onError = new sw7(this);
        this.onLoad = new sw7(this);
        this.onDisplay = new sw7(this);
        dr1 dr1Var = dr1.x;
        this.sources = dr1Var;
        this.placeholders = dr1Var;
        this.contentFit = ContentFit.Cover;
        this.placeholderContentFit = ContentFit.ScaleDown;
        ContentPosition.Companion.getClass();
        this.contentPosition = ContentPosition.center;
        this.allowDownscaling = true;
        this.decodeFormat = DecodeFormat.ARGB_8888;
        this.autoplay = true;
        this.priority = Priority.NORMAL;
        this.cachePolicy = CachePolicy.DISK;
        liveWrappers.add(this);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        setLayoutParams(layoutParams);
        lz1Var.setVisibility(0);
        lz1Var2.setVisibility(0);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.addView(lz1Var, layoutParams);
        frameLayout.addView(lz1Var2, layoutParams);
        addView(frameLayout, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean cleanIfNeeded(bt6 newBestSource, co2 newBestSourceModel, co2 newBestPlaceholderModel) {
        if (getWidth() != 0 && getHeight() != 0 && ((newBestSource != null && newBestSourceModel != null) || newBestPlaceholderModel != null)) {
            return false;
        }
        this.firstView.e();
        this.secondView.e();
        this.requestManager.k(this.firstTarget);
        this.requestManager.k(this.secondTarget);
        this.shouldRerender = false;
        this.loadedSource = null;
        this.loadedPlaceholder = null;
        this.transformationMatrixChanged = false;
        this.clearViewBeforeChangingSource = false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearViewBeforeChangingSource() {
        if (this.clearViewBeforeChangingSource) {
            r23 r23VarE = (this.firstView.getDrawable() != null ? this.firstView : this.secondView).e();
            if (r23VarE != null) {
                z26 z26Var = this.requestManager;
                z26Var.getClass();
                r23VarE.I.a();
                z26Var.k(r23VarE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void configureView(lz1 view, r23 target, Drawable resource, boolean isPlaceholder) {
        view.setImageDrawable(resource);
        view.setPlaceholder(isPlaceholder);
        ContentFit contentFit = target.G;
        if (contentFit == null) {
            contentFit = ContentFit.ScaleDown;
        }
        view.setPlaceholderContentFit$expo_image_release(contentFit);
        copyProps(view);
        view.setVisibility(0);
        view.setCurrentTarget(target);
        view.layout(0, 0, getWidth(), getHeight());
        view.c();
        target.z = true;
        this.foregroundTarget = target;
        if (resource instanceof Animatable) {
            ((Animatable) resource).start();
        }
    }

    private final void copyProps(lz1 view) {
        view.setContentFit$expo_image_release(this.contentFit);
        view.setContentPosition$expo_image_release(this.contentPosition);
        view.setTintColor$expo_image_release(this.tintColor);
        view.setFocusable(this.isFocusableProp);
        view.setContentDescription(this.accessibilityLabel);
        setIsScreenReaderFocusable(view, this.accessible);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kl1 createDownsampleStrategy(r23 target) {
        if (!this.allowDownscaling) {
            return kl1.c;
        }
        ContentFit contentFit = this.contentFit;
        return (contentFit == ContentFit.Fill || contentFit == ContentFit.None) ? new ec6(this.decodeFormat) : new ns0(target, this.contentFit, this.decodeFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c36 createPropOptions() {
        qy qyVarK = new c36().k(this.priority.toGlidePriority$expo_image_release());
        qyVarK.getClass();
        c36 c36Var = (c36) qyVarK;
        CachePolicy cachePolicy = this.cachePolicy;
        if (cachePolicy != CachePolicy.MEMORY_AND_DISK && cachePolicy != CachePolicy.MEMORY) {
            qy qyVarO = c36Var.o(true);
            qyVarO.getClass();
            c36Var = (c36) qyVarO;
        }
        CachePolicy cachePolicy2 = this.cachePolicy;
        if (cachePolicy2 == CachePolicy.NONE || cachePolicy2 == CachePolicy.MEMORY) {
            qy qyVarD = c36Var.d(qi1.b);
            qyVarD.getClass();
            c36Var = (c36) qyVarD;
        }
        Integer num = this.blurRadius;
        if (num == null) {
            return c36Var;
        }
        qy qyVarQ = c36Var.q(new ns6(Math.min(num.intValue(), 25)), true);
        qyVarQ.getClass();
        return (c36) qyVarQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final lz1 getActiveView() {
        return this.secondView.getDrawable() != null ? this.secondView : this.firstView;
    }

    private final Activity getActivity() {
        return getAppContext().i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final bt6 getBestPlaceholder() {
        return getBestSource(this.placeholders);
    }

    private final bt6 getBestSource(List<? extends bt6> sources) {
        bt6 bt6Var = null;
        if (!sources.isEmpty()) {
            if (sources.size() == 1) {
                return (bt6) gl0.B0(sources);
            }
            int height = getHeight() * getWidth();
            if (height != 0) {
                double d = Double.MAX_VALUE;
                for (bt6 bt6Var2 : sources) {
                    double dAbs = Math.abs(1.0d - (bt6Var2.getPixelCount() / ((double) height)));
                    if (dAbs < d) {
                        bt6Var = bt6Var2;
                        d = dAbs;
                    }
                }
                return bt6Var;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00e6 */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onResourceReady$lambda$6(boolean z, r23 r23Var, ExpoImageViewWrapper expoImageViewWrapper, Drawable drawable) {
        long duration;
        Trace.beginSection(xq7.V("[ExpoImage] onResourceReady"));
        try {
            if (!z || !r23Var.y) {
                Pair pair = expoImageViewWrapper.firstView.getDrawable() == null ? new Pair(expoImageViewWrapper.firstView, expoImageViewWrapper.secondView) : new Pair(expoImageViewWrapper.secondView, expoImageViewWrapper.firstView);
                lz1 lz1Var = (lz1) pair.x;
                lz1 lz1Var2 = (lz1) pair.y;
                boolean z2 = lz1Var2.getDrawable() == null || lz1Var2.C;
                ImageTransition transition = expoImageViewWrapper.getTransition();
                if (transition == null) {
                    duration = 0;
                } else {
                    if (!transition.shouldPlay(r23Var.A, z2)) {
                        transition = null;
                    }
                    if (transition != null) {
                        duration = transition.getDuration();
                    } else {
                        duration = 0;
                    }
                }
                l4 l4Var = new l4(r23Var, 6, expoImageViewWrapper);
                expoImageViewWrapper.configureView(lz1Var, r23Var, drawable, z);
                if (r23Var.y) {
                    ((wq6) expoImageViewWrapper.getOnDisplay$expo_image_release()).d(Unit.INSTANCE);
                }
                if (duration <= 0) {
                    l4Var.invoke(lz1Var2.e());
                    lz1Var.setAlpha(1.0f);
                    lz1Var.bringToFront();
                } else {
                    lz1Var.bringToFront();
                    lz1Var2.setAlpha(1.0f);
                    lz1Var.setAlpha(0.0f);
                    r23 currentTarget = lz1Var2.getCurrentTarget();
                    long targetBindingId$expo_image_release = lz1Var2.getTargetBindingId$expo_image_release();
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = lz1Var2.animate();
                    viewPropertyAnimatorAnimate.setDuration(duration);
                    viewPropertyAnimatorAnimate.alpha(0.0f);
                    viewPropertyAnimatorAnimate.setListener(new nz1(l4Var, lz1Var2, currentTarget, targetBindingId$expo_image_release));
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2 = lz1Var.animate();
                    viewPropertyAnimatorAnimate2.setDuration(duration);
                    viewPropertyAnimatorAnimate2.alpha(1.0f);
                }
                if ((drawable instanceof Animatable) && !z && !expoImageViewWrapper.getAutoplay()) {
                    ((Animatable) drawable).stop();
                }
            } else if ((expoImageViewWrapper.firstView.getDrawable() == null || expoImageViewWrapper.firstView.C) && expoImageViewWrapper.secondView.getDrawable() == null) {
                r23 r23VarE = expoImageViewWrapper.firstView.e();
                if (r23VarE != null && r23VarE != r23Var) {
                    z26 requestManager2 = expoImageViewWrapper.getRequestManager();
                    requestManager2.getClass();
                    r23VarE.I.a();
                    requestManager2.k(r23VarE);
                }
                expoImageViewWrapper.configureView(expoImageViewWrapper.firstView, r23Var, drawable, z);
                ImageTransition transition2 = expoImageViewWrapper.getTransition();
                long duration2 = transition2 != null ? transition2.getDuration() : 0;
                if (duration2 > 0) {
                    expoImageViewWrapper.firstView.bringToFront();
                    expoImageViewWrapper.firstView.setAlpha(0.0f);
                    expoImageViewWrapper.secondView.setVisibility(8);
                    ViewPropertyAnimator viewPropertyAnimatorAnimate3 = expoImageViewWrapper.firstView.animate();
                    viewPropertyAnimatorAnimate3.setDuration(duration2);
                    viewPropertyAnimatorAnimate3.alpha(1.0f);
                }
                if (drawable instanceof Animatable) {
                    ((Animatable) drawable).stop();
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseRunnable$lambda$19() {
        Set<ExpoImageViewWrapper> set = liveWrappers;
        set.getClass();
        Iterator it = gl0.b1(set).iterator();
        while (it.hasNext()) {
            ((ExpoImageViewWrapper) it.next()).releaseForMemoryIfOffscreen$expo_image_release();
        }
    }

    public static /* synthetic */ void rerenderIfNeeded$expo_image_release$default(ExpoImageViewWrapper expoImageViewWrapper, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        expoImageViewWrapper.rerenderIfNeeded$expo_image_release(z, z2);
    }

    private final void setIsAnimating(an2 resource, boolean setAnimating) {
        if (!setAnimating) {
            gi2 gi2Var = ((ph2) resource).y;
            gi2Var.b.removeCallbacks(gi2Var.h);
            gi2Var.g.compareAndSet(false, true);
        } else {
            if (!((ph2) resource).y.g.get()) {
                resource.start();
                return;
            }
            gi2 gi2Var2 = ((ph2) resource).y;
            gi2Var2.g.compareAndSet(true, false);
            Handler handler = gi2Var2.b;
            di2 di2Var = gi2Var2.h;
            handler.removeCallbacks(di2Var);
            handler.post(di2Var);
        }
    }

    private final void setIsScreenReaderFocusable(View view, boolean value) {
        if (Build.VERSION.SDK_INT >= 28) {
            l5.o(view, value);
        } else {
            nw7.p(this, new oz1(value));
        }
    }

    /* JADX INFO: renamed from: getAccessibilityLabel$expo_image_release, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    /* JADX INFO: renamed from: getAccessible$expo_image_release, reason: from getter */
    public final boolean getAccessible() {
        return this.accessible;
    }

    /* JADX INFO: renamed from: getAllowDownscaling$expo_image_release, reason: from getter */
    public final boolean getAllowDownscaling() {
        return this.allowDownscaling;
    }

    /* JADX INFO: renamed from: getAutoplay$expo_image_release, reason: from getter */
    public final boolean getAutoplay() {
        return this.autoplay;
    }

    /* JADX INFO: renamed from: getBlurRadius$expo_image_release, reason: from getter */
    public final Integer getBlurRadius() {
        return this.blurRadius;
    }

    /* JADX INFO: renamed from: getCachePolicy$expo_image_release, reason: from getter */
    public final CachePolicy getCachePolicy() {
        return this.cachePolicy;
    }

    /* JADX INFO: renamed from: getContentFit$expo_image_release, reason: from getter */
    public final ContentFit getContentFit() {
        return this.contentFit;
    }

    /* JADX INFO: renamed from: getContentPosition$expo_image_release, reason: from getter */
    public final ContentPosition getContentPosition() {
        return this.contentPosition;
    }

    /* JADX INFO: renamed from: getDecodeFormat$expo_image_release, reason: from getter */
    public final DecodeFormat getDecodeFormat() {
        return this.decodeFormat;
    }

    /* JADX INFO: renamed from: getLockResource$expo_image_release, reason: from getter */
    public final boolean getLockResource() {
        return this.lockResource;
    }

    public final rw7 getOnDisplay$expo_image_release() {
        return this.onDisplay.a(this, $$delegatedProperties[4]);
    }

    public final rw7 getOnError$expo_image_release() {
        return this.onError.a(this, $$delegatedProperties[2]);
    }

    public final rw7 getOnLoad$expo_image_release() {
        return this.onLoad.a(this, $$delegatedProperties[3]);
    }

    public final rw7 getOnLoadStart$expo_image_release() {
        return this.onLoadStart.a(this, $$delegatedProperties[0]);
    }

    public final rw7 getOnProgress$expo_image_release() {
        return this.onProgress.a(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: renamed from: getPlaceholderContentFit$expo_image_release, reason: from getter */
    public final ContentFit getPlaceholderContentFit() {
        return this.placeholderContentFit;
    }

    public final List<bt6> getPlaceholders$expo_image_release() {
        return this.placeholders;
    }

    /* JADX INFO: renamed from: getPriority$expo_image_release, reason: from getter */
    public final Priority getPriority() {
        return this.priority;
    }

    public final String getRecyclingKey() {
        return this.recyclingKey;
    }

    /* JADX INFO: renamed from: getRequestManager$expo_image_release, reason: from getter */
    public final z26 getRequestManager() {
        return this.requestManager;
    }

    /* JADX INFO: renamed from: getShouldRerender$expo_image_release, reason: from getter */
    public final boolean getShouldRerender() {
        return this.shouldRerender;
    }

    public final List<bt6> getSources$expo_image_release() {
        return this.sources;
    }

    public final Map<String, String> getSvgVariables$expo_image_release() {
        return this.svgVariables;
    }

    /* JADX INFO: renamed from: getTintColor$expo_image_release, reason: from getter */
    public final Integer getTintColor() {
        return this.tintColor;
    }

    /* JADX INFO: renamed from: getTransition$expo_image_release, reason: from getter */
    public final ImageTransition getTransition() {
        return this.transition;
    }

    public final void noteVisibilityOnBackground$expo_image_release() {
        this.onScreenWhenBackgrounded = isAttachedToWindow() && isShown() && getGlobalVisibleRect(new Rect());
    }

    public final boolean onResourceReady(r23 target, Drawable resource, boolean isPlaceholder) {
        target.getClass();
        resource.getClass();
        return this.mainHandler.postAtFrontOfQueue(new qx1(isPlaceholder, target, this, resource));
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        ContentFit contentFit;
        super.onSizeChanged(w, h, oldw, oldh);
        rerenderIfNeeded$expo_image_release$default(this, (!this.allowDownscaling || (contentFit = this.contentFit) == ContentFit.Fill || contentFit == ContentFit.None) ? false : true, false, 2, null);
    }

    public final void onTargetCleared(r23 target) {
        target.getClass();
        if (this.foregroundTarget == target) {
            this.foregroundTarget = null;
        }
        if (this.firstView.getCurrentTarget() == target) {
            this.firstView.e();
        }
        if (this.secondView.getCurrentTarget() == target) {
            this.secondView.e();
        }
    }

    public final void onViewDestroys() {
        liveWrappers.remove(this);
        this.firstView.setImageDrawable(null);
        this.secondView.setImageDrawable(null);
        this.requestManager.k(this.firstTarget);
        this.requestManager.k(this.secondTarget);
    }

    public final void releaseForMemoryIfOffscreen$expo_image_release() {
        if (this.releasedForMemory || this.lockResource || this.loadedSource == null || this.onScreenWhenBackgrounded) {
            return;
        }
        this.firstView.e();
        this.secondView.e();
        this.requestManager.k(this.firstTarget);
        this.requestManager.k(this.secondTarget);
        this.loadedSource = null;
        this.loadedPlaceholder = null;
        this.releasedForMemory = true;
    }

    public final void rerenderIfNeeded$expo_image_release(boolean shouldRerenderBecauseOfResize, boolean force) {
        co2 co2VarCreateGlideModelProvider;
        co2 co2VarCreateGlideModelProvider2;
        c36 c36VarCreateGlideOptions;
        r23 r23Var;
        int i;
        o71 o71Var = o71.L;
        Trace.beginSection(xq7.V("[ExpoImage] ".concat("rerenderIfNeeded(shouldRerenderBecauseOfResize=" + shouldRerenderBecauseOfResize + ",force=" + force + ")")));
        try {
            if (!getLockResource() || force) {
                bt6 bestSource = getBestSource();
                bt6 bestPlaceholder = getBestPlaceholder();
                if (bestSource != null) {
                    Context context = getContext();
                    context.getClass();
                    co2VarCreateGlideModelProvider = bestSource.createGlideModelProvider(context);
                } else {
                    co2VarCreateGlideModelProvider = null;
                }
                if (bestPlaceholder != null) {
                    Context context2 = getContext();
                    context2.getClass();
                    co2VarCreateGlideModelProvider2 = bestPlaceholder.createGlideModelProvider(context2);
                } else {
                    co2VarCreateGlideModelProvider2 = null;
                }
                if (!cleanIfNeeded(bestSource, co2VarCreateGlideModelProvider, co2VarCreateGlideModelProvider2)) {
                    if (!t73.d(co2VarCreateGlideModelProvider, this.loadedSource) || !t73.d(co2VarCreateGlideModelProvider2, this.loadedPlaceholder) || getShouldRerender() || ((co2VarCreateGlideModelProvider == null && co2VarCreateGlideModelProvider2 != null) || shouldRerenderBecauseOfResize)) {
                        clearViewBeforeChangingSource();
                        setShouldRerender$expo_image_release(false);
                        this.loadedSource = co2VarCreateGlideModelProvider;
                        this.loadedPlaceholder = co2VarCreateGlideModelProvider2;
                        if (bestSource != null) {
                            Context context3 = getContext();
                            context3.getClass();
                            c36VarCreateGlideOptions = bestSource.createGlideOptions(context3);
                        } else {
                            c36VarCreateGlideOptions = null;
                        }
                        c36 c36VarCreatePropOptions = createPropOptions();
                        Object objA = co2VarCreateGlideModelProvider != null ? co2VarCreateGlideModelProvider.a() : null;
                        if (objA instanceof io2) {
                            ((io2) objA).b = this.progressListener;
                        }
                        ((wq6) getOnLoadStart$expo_image_release()).d(Unit.INSTANCE);
                        r23 r23Var2 = this.foregroundTarget;
                        if (t73.d(r23Var2, this.firstTarget)) {
                            r23Var = this.secondTarget;
                        } else {
                            r23Var = (t73.d(r23Var2, this.secondTarget) || this.secondTarget.z) ? this.firstTarget : this.secondTarget;
                        }
                        r23Var.y = co2VarCreateGlideModelProvider != null;
                        r23Var.A = gz2.z;
                        kl1 kl1VarCreateDownsampleStrategy = createDownsampleStrategy(r23Var);
                        n26 n26VarZ = getRequestManager().d(Drawable.class).z(objA);
                        n26VarZ.getClass();
                        if (bestPlaceholder != null && co2VarCreateGlideModelProvider2 != null) {
                            r23Var.G = !bestPlaceholder.usesPlaceholderContentFit() ? getContentFit() : getPlaceholderContentFit();
                            n26 n26Var = (n26) getRequestManager().d(Drawable.class).z(co2VarCreateGlideModelProvider2.a()).e(new f45(r23Var));
                            Context context4 = getContext();
                            context4.getClass();
                            n26VarZ = n26VarZ.B(n26Var.u(bestPlaceholder.createGlideOptions(context4)));
                            n26VarZ.getClass();
                        }
                        n26 n26VarT = ((n26) n26VarZ.e(kl1VarCreateDownsampleStrategy)).t(new eo2(new WeakReference(this)));
                        n26VarT.getClass();
                        n26 n26Var2 = (n26) n26VarT.m(f10.y, 100);
                        q51 glideFormat = getDecodeFormat().toGlideFormat();
                        n26Var2.getClass();
                        xq7.i(glideFormat);
                        n26 n26VarU = ((n26) n26Var2.m(ml1.f, glideFormat).m(ln2.a, glideFormat)).u(c36VarCreatePropOptions);
                        n26VarU.getClass();
                        if (c36VarCreateGlideOptions != null) {
                            n26VarU = n26VarU.u(c36VarCreateGlideOptions);
                            n26VarU.getClass();
                        }
                        Integer tintColor = getTintColor();
                        if (tintColor != null) {
                            n26VarU = n26VarU.u(new c36().m(ez0.a, Integer.valueOf(tintColor.intValue())));
                            n26VarU.getClass();
                        }
                        Map<String, String> svgVariables$expo_image_release = getSvgVariables$expo_image_release();
                        if (svgVariables$expo_image_release != null) {
                            n26VarU = n26VarU.u(new c36().m(ez0.b, svgVariables$expo_image_release));
                            n26VarU.getClass();
                        }
                        synchronized (o71Var) {
                            i = o71.M;
                            o71.M = i + 1;
                        }
                        xq7.e(i, "[ExpoImage] load new image");
                        r23Var.d();
                        synchronized (r23Var) {
                            r23Var.F = i;
                        }
                        n26VarU.x(r23Var, null, q58.a);
                        this.transformationMatrixChanged = false;
                        this.clearViewBeforeChangingSource = false;
                    } else {
                        if (this.transformationMatrixChanged) {
                            getActiveView().c();
                        }
                        this.transformationMatrixChanged = false;
                        this.clearViewBeforeChangingSource = false;
                    }
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void restoreAfterMemoryRelease$expo_image_release() {
        if (this.releasedForMemory) {
            this.releasedForMemory = false;
            rerenderIfNeeded$expo_image_release$default(this, false, false, 3, null);
        }
    }

    public final void setAccessibilityLabel$expo_image_release(String str) {
        this.accessibilityLabel = str;
        getActiveView().setContentDescription(this.accessibilityLabel);
    }

    public final void setAccessible$expo_image_release(boolean z) {
        this.accessible = z;
        setIsScreenReaderFocusable(getActiveView(), z);
    }

    public final void setAllowDownscaling$expo_image_release(boolean z) {
        this.allowDownscaling = z;
        this.shouldRerender = true;
    }

    public final void setAutoplay$expo_image_release(boolean z) {
        this.autoplay = z;
    }

    public final void setBlurRadius$expo_image_release(Integer num) {
        if (!t73.d(this.blurRadius, num)) {
            this.shouldRerender = true;
        }
        this.blurRadius = num;
    }

    public final void setCachePolicy$expo_image_release(CachePolicy cachePolicy) {
        cachePolicy.getClass();
        this.cachePolicy = cachePolicy;
    }

    public final void setContentFit$expo_image_release(ContentFit contentFit) {
        contentFit.getClass();
        this.contentFit = contentFit;
        getActiveView().setContentFit$expo_image_release(contentFit);
        this.transformationMatrixChanged = true;
    }

    public final void setContentPosition$expo_image_release(ContentPosition contentPosition) {
        contentPosition.getClass();
        this.contentPosition = contentPosition;
        getActiveView().setContentPosition$expo_image_release(contentPosition);
        this.transformationMatrixChanged = true;
    }

    public final void setDecodeFormat$expo_image_release(DecodeFormat decodeFormat) {
        decodeFormat.getClass();
        this.decodeFormat = decodeFormat;
        this.shouldRerender = true;
    }

    public final void setFocusableProp$expo_image_release(boolean z) {
        this.isFocusableProp = z;
        getActiveView().setFocusable(z);
    }

    public final void setLockResource$expo_image_release(boolean z) {
        this.lockResource = z;
    }

    public final void setPlaceholderContentFit$expo_image_release(ContentFit contentFit) {
        contentFit.getClass();
        this.placeholderContentFit = contentFit;
        getActiveView().setPlaceholderContentFit$expo_image_release(contentFit);
        this.transformationMatrixChanged = true;
    }

    public final void setPlaceholders$expo_image_release(List<? extends bt6> list) {
        list.getClass();
        this.placeholders = list;
    }

    public final void setPriority$expo_image_release(Priority priority) {
        priority.getClass();
        this.priority = priority;
    }

    public final void setRecyclingKey(String str) {
        String str2 = this.recyclingKey;
        this.clearViewBeforeChangingSource = (str2 == null || str == null || str.equals(str2)) ? false : true;
        this.recyclingKey = str;
    }

    public final void setShouldRerender$expo_image_release(boolean z) {
        this.shouldRerender = z;
    }

    public final void setSources$expo_image_release(List<? extends bt6> list) {
        list.getClass();
        this.sources = list;
    }

    public final void setSvgVariables$expo_image_release(Map<String, String> map) {
        if (t73.d(this.svgVariables, map)) {
            return;
        }
        this.svgVariables = map;
        this.shouldRerender = true;
    }

    public final void setTintColor$expo_image_release(Integer num) {
        this.tintColor = num;
        if (getActiveView().getDrawable() instanceof fb6) {
            this.shouldRerender = true;
        } else {
            getActiveView().setTintColor$expo_image_release(num);
        }
    }

    public final void setTransition$expo_image_release(ImageTransition imageTransition) {
        this.transition = imageTransition;
    }

    public final void setIsAnimating(boolean setAnimating) {
        Object drawable = getActiveView().getDrawable();
        if (drawable instanceof an2) {
            setIsAnimating((an2) drawable, setAnimating);
        } else if (drawable instanceof Animatable) {
            setIsAnimating((Animatable) drawable, setAnimating);
        }
    }

    private final void setIsAnimating(Animatable resource, boolean setAnimating) {
        if (setAnimating) {
            resource.start();
        } else {
            resource.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final bt6 getBestSource() {
        return getBestSource(this.sources);
    }
}
