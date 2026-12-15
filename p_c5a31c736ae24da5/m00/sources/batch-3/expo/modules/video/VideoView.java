package expo.modules.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.util.Rational;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.CaptioningManager;
import android.widget.ImageButton;
import androidx.media3.ui.PlayerView;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import defpackage.gu7;
import defpackage.h35;
import defpackage.hl0;
import defpackage.hu7;
import defpackage.ml0;
import expo.modules.notifications.R;
import expo.modules.notifications.service.NotificationsService;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.enums.ContentFit;
import expo.modules.video.enums.PlayerStatus;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.AudioTrack;
import expo.modules.video.records.ButtonOptions;
import expo.modules.video.records.FullscreenOptions;
import expo.modules.video.records.PlaybackError;
import expo.modules.video.records.SubtitleTrack;
import expo.modules.video.records.TimeUpdate;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoTrack;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 Î\u00012\u00020\u00012\u00020\u0002:\u0002Ï\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004" +
    "\b\u001a\u0010\u0019J+\u0010 \u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!JU\u0010,\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u001d2\b\u0010$\u001a\u0004\u0018\u00010#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0%2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0%H\u0016¢\u0006\u0004\b,\u0010-J)\u00100\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\rJ7\u0010?\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u00072\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u00020:H\u0014¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u000bH\u0014¢\u0006\u0004\bA\u0010\rJ\u001f\u0010E\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020:H\u0014¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u000bH\u0014¢\u0006\u0004\bG\u0010\rJ\u0019\u0010J\u001a\u00020\u00072\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u00020\u00072\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bL\u0010KJ\u0017\u0010M\u001a\u00020:2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u000bH\u0002¢\u0006\u0004\bO\u0010\rJ\u000f\u0010P\u001a\u00020\u000bH\u0002¢\u0006\u0004\bP\u0010\rR\u0017\u0010R\u001a\u00020Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010W\u001a\u00020V8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR!\u0010`\u001a\b\u0012" +
    "\u0004\u0012\u00020\u000b0[8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R!\u0010c\u001a\b\u0012\u0004\u0012\u00020\u000b0[8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010]\u001a\u0004\bb\u0010_R!\u0010f\u001a\b\u0012\u0004\u0012\u00020\u000b0[8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u0010]\u001a\u0004\be\u0010_R!\u0010i\u001a\b\u0012\u0004\u0012\u00020\u000b0[8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010]\u001a\u0004\bh\u0010_R!\u0010l\u001a\b\u0012\u0004\u0012\u00020\u000b0[8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u0010]\u001a\u0004\bk\u0010_R\"\u0010m\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010t\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bt\u0010n\u001a\u0004\bt\u0010pR$\u0010u\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bu\u0010n\u001a\u0004\bv\u0010pR$\u0010w\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bw\u0010n\u001a\u0004\bx\u0010pR*\u0010y\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010n\u001a\u0004\bz\u0010p\"\u0004\b{\u0010rR-\u0010}\u001a\u00020|2\u0006\u0010s\u001a\u00020|8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R'\u0010\u0085\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00160\u0084\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008a\u0001\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X" +
    "\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R5\u0010 \u0001\u001a\u00030\u0098\u00012\b\u0010\u0099\u0001\u001a\u00030\u0098\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R&\u0010¡\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010n\u001a\u0005\b¢\u0001\u0010p\"\u0005\b£\u0001\u0010rR5\u0010¤\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010s\u001a\u0004\u0018\u00010\u00078\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R1\u0010\u00ad\u0001\u001a\u00020\u00072\u0007\u0010\u0099\u0001\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\bª\u0001\u0010\u009b\u0001\u001a\u0005\b«\u0001\u0010p\"\u0005\b¬\u0001\u0010rR3\u0010¯\u0001\u001a\u00030®\u00012\u0007\u0010s\u001a\u00030®\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R5\u0010¶\u0001\u001a\u0004\u0018\u00010\u001b2\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u001b8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0005\bº\u0001\u00107R.\u0010»\u0001\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b»\u0001\u0010n\u001a\u0005\b¼\u0001\u0010p\"\u0005\b½\u0001\u0010rR.\u0010¾\u0001\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b¾\u0001\u0010n\u001a\u0005\b¿\u0001\u0010p\"\u0005\bÀ\u0001\u0010rR.\u0010Á\u0001\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\bÁ\u0001\u0010n\u001a\u0005\bÂ" +
    "\u0001\u0010p\"\u0005\bÃ\u0001\u0010rR3\u0010Å\u0001\u001a\u00030Ä\u00012\u0007\u0010s\u001a\u00030Ä\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R\u0018\u0010Ì\u0001\u001a\u00030Ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001¨\u0006Ð\u0001"}, d2 = {"Lexpo/modules/video/VideoView;", "Ll02;", "Lcv7;", "Landroid/content/Context;", "context", "Lmh;", "appContext", "", "useTextureView", "<init>", "(Landroid/content/Context;Lmh;Z)V", "", "applySurfaceViewVisibility", "()V", "enterFullscreen", "attachPlayer", "exitFullscreen", "enterPictureInPicture", "pipCandidate", "onStartPictureInPicture", "(Lexpo/modules/video/VideoView;)V", "onStopPictureInPicture", "Lwv7;", "listener", "addVideoViewListener", "(Lwv7;)V", "removeVideoViewListener", "Lexpo/modules/video/player/VideoPlayer;", "player", "Lexpo/modules/video/records/VideoSource;", "source", "oldSource", "onSourceChanged", "(Lexpo/modules/video/player/VideoPlayer;Lexpo/modules/video/records/VideoSource;Lexpo/modules/video/records/VideoSource;)V", "videoSource", "", "duration", "", "Lexpo/modules/video/records/VideoTrack;", "availableVideoTracks", "Lexpo/modules/video/records/SubtitleTrack;", "availableSubtitleTracks", "Lexpo/modules/video/records/AudioTrack;", "availableAudioTracks", "onVideoSourceLoaded", "(Lexpo/modules/video/player/VideoPlayer;Lexpo/modules/video/records/VideoSource;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "isPlaying", "oldIsPlaying", "onIsPlayingChanged", "(Lexpo/modules/video/player/VideoPlayer;ZLjava/lang/Boolean;)V", "Lzd7;", "tracks", "onTracksChanged", "(Lexpo/modules/video/player/VideoPlayer;Lzd7;)V", "onRenderedFirstFrame", "(Lexpo/modules/video/player/VideoPlayer;)V", "requestLayout", "changed", "", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "onAttachedToWindow", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "onDetachedFromWindow", "Landroid/view/MotionEvent;",
    "event", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "onInterceptTouchEvent", "getPlayerViewLayoutId", "(Z)I", "setupCaptioningChangeListener", "applyButtonSettings", "", "videoViewId", "Ljava/lang/String;", "getVideoViewId", "()Ljava/lang/String;", "Landroidx/media3/ui/PlayerView;", "playerView", "Landroidx/media3/ui/PlayerView;", "getPlayerView", "()Landroidx/media3/ui/PlayerView;", "Lrw7;", "onPictureInPictureStart$delegate", "Lsw7;", "getOnPictureInPictureStart", "()Lrw7;", "onPictureInPictureStart", "onPictureInPictureStop$delegate", "getOnPictureInPictureStop", "onPictureInPictureStop", "onFullscreenEnter$delegate", "getOnFullscreenEnter", "onFullscreenEnter", "onFullscreenExit$delegate", "getOnFullscreenExit", "onFullscreenExit", "onFirstFrameRender$delegate", "getOnFirstFrameRender", "onFirstFrameRender", "wasAutoPaused", "Z", "getWasAutoPaused", "()Z", "setWasAutoPaused", "(Z)V", "value", "isInFullscreen", "currentTrackHasSubtitles", "getCurrentTrackHasSubtitles", "showsAudioTracksButton", "getShowsAudioTracksButton", "requiresLinearPlayback", "getRequiresLinearPlayback", "setRequiresLinearPlayback", "Lexpo/modules/video/records/ButtonOptions;", "buttonOptions", "Lexpo/modules/video/records/ButtonOptions;", "getButtonOptions", "()Lexpo/modules/video/records/ButtonOptions;", "setButtonOptions", "(Lexpo/modules/video/records/ButtonOptions;)V", "", "Ljava/lang/ref/WeakReference;", "listeners", "Ljava/util/List;", "Landroid/app/Activity;", "currentActivity", "Landroid/app/Activity;", "decorView", "Landroid/view/View;", "Lxc7;", "touchEventCoalescingKeyHelper", "Lxc7;", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "reactNativeEventDispatcher", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;", "captioningChangeListener", "Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;", "Landroid/view/View$OnFocusChangeListener;", "windowFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;",
    "Ll35;", "<set-?>", "pipParams$delegate", "Lwy2;", "getPipParams", "()Ll35;", "setPipParams", "(Ll35;)V", "pipParams", "shouldHideSurfaceView", "getShouldHideSurfaceView", "setShouldHideSurfaceView", "useExoShutter", "Ljava/lang/Boolean;", "getUseExoShutter", "()Ljava/lang/Boolean;", "setUseExoShutter", "(Ljava/lang/Boolean;)V", "autoEnterPiP$delegate", "getAutoEnterPiP", "setAutoEnterPiP", "autoEnterPiP", "Lexpo/modules/video/enums/ContentFit;", "contentFit", "Lexpo/modules/video/enums/ContentFit;", "getContentFit", "()Lexpo/modules/video/enums/ContentFit;", "setContentFit", "(Lexpo/modules/video/enums/ContentFit;)V", "newPlayer", "videoPlayer", "Lexpo/modules/video/player/VideoPlayer;", "getVideoPlayer", "()Lexpo/modules/video/player/VideoPlayer;", "setVideoPlayer", "useNativeControls", "getUseNativeControls", "setUseNativeControls", "controllerAutoShow", "getControllerAutoShow", "setControllerAutoShow", "allowsFullscreen", "getAllowsFullscreen", "setAllowsFullscreen", "Lexpo/modules/video/records/FullscreenOptions;", "fullscreenOptions", "Lexpo/modules/video/records/FullscreenOptions;", "getFullscreenOptions", "()Lexpo/modules/video/records/FullscreenOptions;", "setFullscreenOptions", "(Lexpo/modules/video/records/FullscreenOptions;)V", "Ljava/lang/Runnable;", "mLayoutRunnable", "Ljava/lang/Runnable;", "Companion", "vv7", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public abstract class VideoView extends l02 implements cv7 {
    static final /* synthetic */ wj3[] $$delegatedProperties;
    public static final vv7 Companion;
    private boolean allowsFullscreen;

    /* JADX INFO: renamed from: autoEnterPiP$delegate, reason: from kotlin metadata */
    private final wy2 autoEnterPiP;
    private ButtonOptions buttonOptions;
    private CaptioningManager.CaptioningChangeListener captioningChangeListener;
    private ContentFit contentFit;
    private boolean controllerAutoShow;
    private final Activity currentActivity;
    private boolean currentTrackHasSubtitles;
    private final View decorView;
    private FullscreenOptions fullscreenOptions;
    private boolean isInFullscreen;
    private List<WeakReference<wv7>> listeners;
    private final Runnable mLayoutRunnable;

    /* JADX INFO: renamed from: onFirstFrameRender$delegate, reason: from kotlin metadata */
    private final sw7 onFirstFrameRender;

    /* JADX INFO: renamed from: onFullscreenEnter$delegate, reason: from kotlin metadata */
    private final sw7 onFullscreenEnter;

    /* JADX INFO: renamed from: onFullscreenExit$delegate, reason: from kotlin metadata */
    private final sw7 onFullscreenExit;

    /* JADX INFO: renamed from: onPictureInPictureStart$delegate, reason: from kotlin metadata */
    private final sw7 onPictureInPictureStart;

    /* JADX INFO: renamed from: onPictureInPictureStop$delegate, reason: from kotlin metadata */
    private final sw7 onPictureInPictureStop;

    /* JADX INFO: renamed from: pipParams$delegate, reason: from kotlin metadata */
    private final wy2 pipParams;
    private final PlayerView playerView;
    private EventDispatcher reactNativeEventDispatcher;
    private boolean requiresLinearPlayback;
    private boolean shouldHideSurfaceView;
    private boolean showsAudioTracksButton;
    private final xc7 touchEventCoalescingKeyHelper;
    private Boolean useExoShutter;
    private boolean useNativeControls;
    private VideoPlayer videoPlayer;
    private final String videoViewId;
    private boolean wasAutoPaused;
    private final View.OnFocusChangeListener windowFocusChangeListener;

    static {
        vd5 vd5Var = new vd5(VideoView.class, "onPictureInPictureStart", "getOnPictureInPictureStart()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0);
        jz5 jz5Var = iz5.a;
        $$delegatedProperties = new wj3[]{jz5Var.f(vd5Var), dr0.d(VideoView.class, "onPictureInPictureStop", "getOnPictureInPictureStop()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0, jz5Var), dr0.d(VideoView.class, "onFullscreenEnter", "getOnFullscreenEnter()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0, jz5Var), dr0.d(VideoView.class, "onFullscreenExit", "getOnFullscreenExit()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0, jz5Var), dr0.d(VideoView.class, "onFirstFrameRender", "getOnFirstFrameRender()Lexpo/modules/kotlin/viewevent/ViewEventCallback;", 0, jz5Var), pa3.e(VideoView.class, "pipParams", "getPipParams()Lexpo/modules/video/records/PiPParams;", 0, jz5Var), pa3.e(VideoView.class, "autoEnterPiP", "getAutoEnterPiP()Z", 0, jz5Var)};
        Companion = new vv7();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoView(Context context, mh mhVar, boolean z) {
        super(context, mhVar);
        context.getClass();
        mhVar.getClass();
        this.videoViewId = dr0.e();
        View viewInflate = LayoutInflater.from(context.getApplicationContext()).inflate(getPlayerViewLayoutId(z), (ViewGroup) null);
        viewInflate.getClass();
        this.playerView = (PlayerView) viewInflate;
        this.onPictureInPictureStart = new sw7(this);
        this.onPictureInPictureStop = new sw7(this);
        this.onFullscreenEnter = new sw7(this);
        this.onFullscreenExit = new sw7(this);
        this.onFirstFrameRender = new sw7(this);
        this.buttonOptions = new ButtonOptions(false, false, false, false, null, false, false, false, 255, null);
        this.listeners = new ArrayList();
        Activity activityI = mhVar.i();
        this.currentActivity = activityI;
        View decorView = activityI.getWindow().getDecorView();
        decorView.getClass();
        this.decorView = decorView;
        this.touchEventCoalescingKeyHelper = new xc7();
        this.windowFocusChangeListener = new au5(this, 1, context);
        this.pipParams = new wy2(new l35(false, false, false, false, new Rational(16, 9), new Rect(0, 0, 0, 0)), new uv7(this, 0));
        this.shouldHideSurfaceView = true;
        this.autoEnterPiP = new wy2(Boolean.FALSE, new uv7(this, 1));
        this.contentFit = ContentFit.CONTAIN;
        this.useNativeControls = true;
        this.controllerAutoShow = true;
        this.allowsFullscreen = true;
        this.fullscreenOptions = new FullscreenOptions(false, null, false, 7, null);
        this.mLayoutRunnable = new h35(29, this);
        LinkedHashMap linkedHashMap = gu7.d;
        linkedHashMap.put(getVideoViewId(), this);
        Iterator it = gu7.j.iterator();
        while (it.hasNext()) {
            hu7 hu7Var = (hu7) ((WeakReference) it.next()).get();
            if (hu7Var != null) {
                hu7Var.g(this, linkedHashMap.values());
            }
        }
        this.playerView.setFullscreenButtonClickListener(new tv7(this, 1));
        this.playerView.setUseController(false);
        this.playerView.setShutterBackgroundColor(0);
        View videoSurfaceView = this.playerView.getVideoSurfaceView();
        if (videoSurfaceView != null) {
            videoSurfaceView.setAlpha(0.0f);
        }
        q40.i(this.playerView, context);
        addView(this.playerView, new ViewGroup.LayoutParams(-1, -1));
        ReactApplicationContext reactApplicationContextF = mhVar.b.f();
        reactApplicationContextF.getClass();
        getId();
        this.reactNativeEventDispatcher = t73.n(reactApplicationContextF);
    }

    private final void applyButtonSettings() {
        Boolean showSubtitles = this.buttonOptions.getShowSubtitles();
        boolean zBooleanValue = showSubtitles != null ? showSubtitles.booleanValue() : this.currentTrackHasSubtitles;
        qs5.d(this.playerView, this.buttonOptions, this.requiresLinearPlayback);
        this.playerView.setShowSubtitleButton(zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit autoEnterPiP_delegate$lambda$3(VideoView videoView, boolean z, boolean z2) {
        videoView.setPipParams(l35.a(videoView.getPipParams(), z, false, false, false, null, null, 62));
        return Unit.INSTANCE;
    }

    private final int getPlayerViewLayoutId(boolean useTextureView) {
        return useTextureView ? R.layout.texture_player_view : R.layout.surface_player_view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mLayoutRunnable$lambda$8(VideoView videoView) {
        videoView.measure(View.MeasureSpec.makeMeasureSpec(videoView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(videoView.getHeight(), 1073741824));
        videoView.layout(videoView.getLeft(), videoView.getTop(), videoView.getRight(), videoView.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pipParams_delegate$lambda$2(VideoView videoView, l35 l35Var, l35 l35Var2) {
        l35Var.getClass();
        l35Var2.getClass();
        Iterator<T> it = videoView.listeners.iterator();
        while (it.hasNext()) {
            wv7 wv7Var = (wv7) ((WeakReference) it.next()).get();
            if (wv7Var != null) {
                w35 w35Var = (w35) wv7Var;
                boolean z = (l35Var2.f.equals(l35Var.f) && t73.d(l35Var2.e, l35Var.e)) ? false : true;
                if (l35Var2.a != l35Var.a || l35Var2.b != l35Var.b || l35Var2.d != l35Var.d) {
                    w35Var.b();
                } else if (videoView.equals(w35Var.B.get()) && z) {
                    w35Var.a(videoView);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeVideoViewListener$lambda$11(wv7 wv7Var, WeakReference weakReference) {
        weakReference.getClass();
        return !t73.d(weakReference.get(), wv7Var);
    }

    private final void setPipParams(l35 l35Var) {
        this.pipParams.a($$delegatedProperties[5], l35Var);
    }

    private final void setupCaptioningChangeListener() {
        Object systemService = getContext().getSystemService("captioning");
        CaptioningManager captioningManager = systemService instanceof CaptioningManager ? (CaptioningManager) systemService : null;
        PlayerView playerView = this.playerView;
        Context context = getContext();
        context.getClass();
        playerView.getClass();
        z27 z27Var = new z27(playerView, context);
        this.captioningChangeListener = z27Var;
        if (captioningManager != null) {
            captioningManager.addCaptioningChangeListener(z27Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void windowFocusChangeListener$lambda$0(VideoView videoView, Context context, View view, boolean z) {
        if (z) {
            q40.i(videoView.playerView, context);
        }
    }

    public final void addVideoViewListener(wv7 listener) {
        listener.getClass();
        List<WeakReference<wv7>> list = this.listeners;
        if (list == null || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (t73.d(((WeakReference) it.next()).get(), listener)) {
                    return;
                }
            }
        }
        this.listeners.add(new WeakReference<>(listener));
    }

    public final void applySurfaceViewVisibility() {
        if (t73.d(this.useExoShutter, Boolean.TRUE) || !this.shouldHideSurfaceView) {
            View videoSurfaceView = this.playerView.getVideoSurfaceView();
            if (videoSurfaceView != null) {
                videoSurfaceView.setAlpha(1.0f);
                return;
            }
            return;
        }
        View videoSurfaceView2 = this.playerView.getVideoSurfaceView();
        if (videoSurfaceView2 != null) {
            videoSurfaceView2.setAlpha(0.0f);
        }
    }

    public final void attachPlayer() {
        VideoPlayer videoPlayer = this.videoPlayer;
        if (videoPlayer != null) {
            wx1 wx1Var = videoPlayer.F;
            VideoView videoViewJ0 = videoPlayer.J0();
            PlayerView playerView = videoViewJ0 != null ? videoViewJ0.getPlayerView() : null;
            PlayerView playerView2 = getPlayerView();
            int i = PlayerView.h0;
            if (playerView != playerView2) {
                if (playerView2 != null) {
                    playerView2.setPlayer(wx1Var);
                }
                if (playerView != null) {
                    playerView.setPlayer(null);
                }
            }
            videoPlayer.R0(this);
        }
    }

    public final void enterFullscreen() {
        Intent intent = new Intent(getContext(), (Class<?>) FullscreenPlayerActivity.class);
        intent.putExtra("player_uuid", this.videoViewId);
        intent.putExtra("fullscreen_options", this.fullscreenOptions);
        this.isInFullscreen = true;
        this.currentActivity.startActivity(intent);
        int i = Build.VERSION.SDK_INT;
        Activity activity = this.currentActivity;
        if (i >= 34) {
            a44.h(activity);
        } else {
            activity.overridePendingTransition(0, 0);
        }
        ((wq6) getOnFullscreenEnter()).d(Unit.INSTANCE);
        setPipParams(l35.a(getPipParams(), false, false, false, true, null, null, 55));
    }

    public final void enterPictureInPicture() throws t35, y35 {
        vv7 vv7Var = Companion;
        Activity activity = this.currentActivity;
        vv7Var.getClass();
        if (!vv7.a(activity)) {
            throw new y35("Picture in Picture mode is not supported on this device", null);
        }
        if (this.playerView.getPlayer() == null) {
            throw new t35("Failed to enter Picture in Picture mode".concat(". ".concat("No player attached to the VideoView")), null);
        }
        setPipParams(l35.a(getPipParams(), false, false, true, false, null, null, 59));
        gu7 gu7Var = gu7.a;
        w35 w35Var = gu7.c;
        if (w35Var == null) {
            t73.J("pictureInPicture");
            throw null;
        }
        Activity activity2 = (Activity) w35Var.y.get();
        if (activity2 == null) {
            return;
        }
        w35Var.B = new WeakReference(this);
        w35Var.a(this);
        if (Build.VERSION.SDK_INT >= 26) {
            lo4.p(activity2, lo4.g(lo4.e()));
        } else {
            activity2.enterPictureInPictureMode();
        }
    }

    public final void exitFullscreen() {
        View viewFindViewById = this.playerView.findViewById(R.id.exo_fullscreen);
        viewFindViewById.getClass();
        ((ImageButton) viewFindViewById).setImageResource(2131231073);
        attachPlayer();
        ((wq6) getOnFullscreenExit()).d(Unit.INSTANCE);
        this.isInFullscreen = false;
        setPipParams(l35.a(getPipParams(), false, false, false, false, null, null, 55));
    }

    public final boolean getAllowsFullscreen() {
        return this.allowsFullscreen;
    }

    public final boolean getAutoEnterPiP() {
        wy2 wy2Var = this.autoEnterPiP;
        wj3 wj3Var = $$delegatedProperties[6];
        wy2Var.getClass();
        wj3Var.getClass();
        return ((Boolean) wy2Var.a).booleanValue();
    }

    public final ButtonOptions getButtonOptions() {
        return this.buttonOptions;
    }

    public final ContentFit getContentFit() {
        return this.contentFit;
    }

    public final boolean getControllerAutoShow() {
        return this.controllerAutoShow;
    }

    public final boolean getCurrentTrackHasSubtitles() {
        return this.currentTrackHasSubtitles;
    }

    public final FullscreenOptions getFullscreenOptions() {
        return this.fullscreenOptions;
    }

    public final rw7 getOnFirstFrameRender() {
        return this.onFirstFrameRender.a(this, $$delegatedProperties[4]);
    }

    public final rw7 getOnFullscreenEnter() {
        return this.onFullscreenEnter.a(this, $$delegatedProperties[2]);
    }

    public final rw7 getOnFullscreenExit() {
        return this.onFullscreenExit.a(this, $$delegatedProperties[3]);
    }

    public final rw7 getOnPictureInPictureStart() {
        return this.onPictureInPictureStart.a(this, $$delegatedProperties[0]);
    }

    public final rw7 getOnPictureInPictureStop() {
        return this.onPictureInPictureStop.a(this, $$delegatedProperties[1]);
    }

    public final l35 getPipParams() {
        wy2 wy2Var = this.pipParams;
        wj3 wj3Var = $$delegatedProperties[5];
        wy2Var.getClass();
        wj3Var.getClass();
        return (l35) wy2Var.a;
    }

    public final PlayerView getPlayerView() {
        return this.playerView;
    }

    public final boolean getRequiresLinearPlayback() {
        return this.requiresLinearPlayback;
    }

    public final boolean getShouldHideSurfaceView() {
        return this.shouldHideSurfaceView;
    }

    public final boolean getShowsAudioTracksButton() {
        return this.showsAudioTracksButton;
    }

    public final Boolean getUseExoShutter() {
        return this.useExoShutter;
    }

    public final boolean getUseNativeControls() {
        return this.useNativeControls;
    }

    public final VideoPlayer getVideoPlayer() {
        return this.videoPlayer;
    }

    public final String getVideoViewId() {
        return this.videoViewId;
    }

    public final boolean getWasAutoPaused() {
        return this.wasAutoPaused;
    }

    /* JADX INFO: renamed from: isInFullscreen, reason: from getter */
    public final boolean getIsInFullscreen() {
        return this.isInFullscreen;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setupCaptioningChangeListener();
        PlayerView playerView = this.playerView;
        Context context = getContext();
        context.getClass();
        q40.i(playerView, context);
        this.decorView.setOnFocusChangeListener(this.windowFocusChangeListener);
        setPipParams(l35.a(getPipParams(), false, true, false, false, null, null, 61));
    }

    public void onAudioMixingModeChanged(VideoPlayer videoPlayer, AudioMixingMode audioMixingMode, AudioMixingMode audioMixingMode2) {
        videoPlayer.getClass();
        audioMixingMode.getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CaptioningManager.CaptioningChangeListener captioningChangeListener = this.captioningChangeListener;
        if (captioningChangeListener != null) {
            Object systemService = getContext().getSystemService("captioning");
            CaptioningManager captioningManager = systemService instanceof CaptioningManager ? (CaptioningManager) systemService : null;
            if (captioningManager != null) {
                captioningManager.removeCaptioningChangeListener(captioningChangeListener);
            }
            this.captioningChangeListener = null;
        }
        this.decorView.setOnFocusChangeListener(null);
        setPipParams(l35.a(getPipParams(), false, false, false, false, null, null, 61));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (this.useNativeControls && event != null) {
            this.touchEventCoalescingKeyHelper.a.put((int) event.getEventTime(), 0);
            EventDispatcher eventDispatcher = this.reactNativeEventDispatcher;
            if (eventDispatcher != null) {
                vj8.h(eventDispatcher, this, MotionEvent.obtainNoHistory(event), this.touchEventCoalescingKeyHelper);
            }
        }
        return false;
    }

    public void onIsPlayingChanged(VideoPlayer player, boolean isPlaying, Boolean oldIsPlaying) {
        player.getClass();
        if (player == this.videoPlayer && isPlaying) {
            this.wasAutoPaused = false;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        setPipParams(l35.a(getPipParams(), false, false, false, false, null, zj4.i(this.playerView), 31));
        PlayerView playerView = this.playerView;
        VideoPlayer videoPlayer = this.videoPlayer;
        qs5.M(playerView, videoPlayer != null ? videoPlayer.P : true);
    }

    public void onMutedChanged(VideoPlayer videoPlayer, boolean z, Boolean bool) {
        videoPlayer.getClass();
    }

    public void onPlaybackRateChanged(VideoPlayer videoPlayer, float f, Float f2) {
        videoPlayer.getClass();
    }

    public void onPlayedToEnd(VideoPlayer videoPlayer) {
        videoPlayer.getClass();
    }

    public void onRenderedFirstFrame(VideoPlayer player) {
        player.getClass();
        if (t73.d(player.J0(), this)) {
            this.shouldHideSurfaceView = false;
            applySurfaceViewVisibility();
            ((wq6) getOnFirstFrameRender()).d(Unit.INSTANCE);
        }
    }

    public void onSourceChanged(VideoPlayer player, VideoSource source, VideoSource oldSource) {
        player.getClass();
        if (player == this.videoPlayer && oldSource != null) {
            this.shouldHideSurfaceView = true;
            applySurfaceViewVisibility();
        }
    }

    public final void onStartPictureInPicture(VideoView pipCandidate) {
        ((wq6) getOnPictureInPictureStart()).d(Unit.INSTANCE);
    }

    public void onStatusChanged(VideoPlayer videoPlayer, PlayerStatus playerStatus, PlayerStatus playerStatus2, PlaybackError playbackError) {
        videoPlayer.getClass();
        playerStatus.getClass();
    }

    public final void onStopPictureInPicture(VideoView pipCandidate) {
        setPipParams(l35.a(getPipParams(), false, false, false, false, null, null, 59));
        ((wq6) getOnPictureInPictureStop()).d(Unit.INSTANCE);
    }

    public void onTargetViewChanged(VideoPlayer videoPlayer, VideoView videoView, VideoView videoView2) {
        videoPlayer.getClass();
    }

    public void onTimeUpdate(VideoPlayer videoPlayer, TimeUpdate timeUpdate) {
        videoPlayer.getClass();
        timeUpdate.getClass();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.useNativeControls && event != null) {
            this.touchEventCoalescingKeyHelper.a.put((int) event.getEventTime(), 0);
            EventDispatcher eventDispatcher = this.reactNativeEventDispatcher;
            if (eventDispatcher != null) {
                vj8.h(eventDispatcher, this, event, this.touchEventCoalescingKeyHelper);
            }
        }
        if (event != null && event.getActionMasked() == 1) {
            performClick();
        }
        return true;
    }

    public void onTrackSelectionParametersChanged(VideoPlayer videoPlayer, vd7 vd7Var) {
        videoPlayer.getClass();
        vd7Var.getClass();
    }

    public void onTracksChanged(VideoPlayer player, zd7 tracks) {
        player.getClass();
        tracks.getClass();
        this.currentTrackHasSubtitles = !player.D.C.isEmpty();
        this.showsAudioTracksButton = player.E.C.size() > 1;
        PlayerView playerView = this.playerView;
        Boolean showSubtitles = this.buttonOptions.getShowSubtitles();
        playerView.setShowSubtitleButton(showSubtitles != null ? showSubtitles.booleanValue() : this.currentTrackHasSubtitles);
    }

    public void onVideoSourceLoaded(VideoPlayer player, VideoSource videoSource, Double duration, List<VideoTrack> availableVideoTracks, List<SubtitleTrack> availableSubtitleTracks, List<AudioTrack> availableAudioTracks) {
        Rational rationalH;
        wx1 wx1Var;
        player.getClass();
        availableVideoTracks.getClass();
        availableSubtitleTracks.getClass();
        availableAudioTracks.getClass();
        l35 pipParams = getPipParams();
        VideoPlayer videoPlayer = getVideoPlayer();
        if (videoPlayer == null || (wx1Var = videoPlayer.F) == null) {
            rationalH = null;
        } else {
            wx1Var.z1();
            nv7 nv7Var = wx1Var.o0;
            nv7Var.getClass();
            rationalH = zj4.h(nv7Var, getWidth(), getHeight(), getContentFit());
        }
        setPipParams(l35.a(pipParams, false, false, false, false, rationalH, null, 47));
        super.onVideoSourceLoaded(player, videoSource, duration, availableVideoTracks, availableSubtitleTracks, availableAudioTracks);
    }

    public void onVideoTrackChanged(VideoPlayer videoPlayer, VideoTrack videoTrack, VideoTrack videoTrack2) {
        videoPlayer.getClass();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int visibility) {
        changedView.getClass();
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0) {
            PlayerView playerView = this.playerView;
            Context context = getContext();
            context.getClass();
            q40.i(playerView, context);
        }
    }

    public void onVolumeChanged(VideoPlayer videoPlayer, float f, Float f2) {
        videoPlayer.getClass();
    }

    public final void removeVideoViewListener(wv7 listener) {
        listener.getClass();
        List<WeakReference<wv7>> list = this.listeners;
        ow6 ow6Var = new ow6(7, listener);
        list.getClass();
        ml0.o0(list, ow6Var, false);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        post(this.mLayoutRunnable);
    }

    public final void setAllowsFullscreen(boolean z) {
        PlayerView playerView = this.playerView;
        if (z) {
            playerView.setFullscreenButtonClickListener(new tv7(this, 0));
        } else {
            playerView.setFullscreenButtonClickListener(null);
            PlayerView playerView2 = this.playerView;
            playerView2.getClass();
            ImageButton imageButton = (ImageButton) playerView2.findViewById(R.id.exo_fullscreen);
            if (imageButton != null) {
                imageButton.setVisibility(8);
            }
        }
        this.allowsFullscreen = z;
    }

    public final void setAutoEnterPiP(boolean z) {
        this.autoEnterPiP.a($$delegatedProperties[6], Boolean.valueOf(z));
    }

    public final void setButtonOptions(ButtonOptions buttonOptions) {
        buttonOptions.getClass();
        this.buttonOptions = buttonOptions;
        applyButtonSettings();
    }

    public final void setContentFit(ContentFit contentFit) {
        contentFit.getClass();
        this.playerView.setResizeMode(contentFit.toResizeMode());
        this.contentFit = contentFit;
    }

    public final void setControllerAutoShow(boolean z) {
        this.playerView.setControllerAutoShow(z);
        this.controllerAutoShow = z;
    }

    public final void setFullscreenOptions(FullscreenOptions fullscreenOptions) {
        fullscreenOptions.getClass();
        this.fullscreenOptions = fullscreenOptions;
        boolean enable = fullscreenOptions.getEnable();
        PlayerView playerView = this.playerView;
        if (enable) {
            playerView.setFullscreenButtonClickListener(new tv7(this, 2));
            return;
        }
        playerView.setFullscreenButtonClickListener(null);
        PlayerView playerView2 = this.playerView;
        playerView2.getClass();
        ImageButton imageButton = (ImageButton) playerView2.findViewById(R.id.exo_fullscreen);
        if (imageButton != null) {
            imageButton.setVisibility(8);
        }
    }

    public final void setRequiresLinearPlayback(boolean z) {
        this.requiresLinearPlayback = z;
        VideoPlayer videoPlayer = this.videoPlayer;
        if (videoPlayer != null) {
            videoPlayer.P = z;
        }
        PlayerView playerView = this.playerView;
        playerView.getClass();
        boolean z2 = !z;
        playerView.setShowFastForwardButton(z2);
        playerView.setShowRewindButton(z2);
        playerView.setShowPreviousButton(z2);
        playerView.setShowNextButton(z2);
        qs5.M(playerView, z);
        applyButtonSettings();
    }

    public final void setShouldHideSurfaceView(boolean z) {
        this.shouldHideSurfaceView = z;
    }

    public final void setUseExoShutter(Boolean bool) {
        boolean zD = t73.d(bool, Boolean.TRUE);
        PlayerView playerView = this.playerView;
        if (zD) {
            playerView.setShutterBackgroundColor(-16777216);
        } else {
            playerView.setShutterBackgroundColor(0);
        }
        applySurfaceViewVisibility();
        this.useExoShutter = bool;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015 */
    public final void setUseNativeControls(boolean z) {
        boolean z2;
        if (z) {
            Boolean showSubtitles = this.buttonOptions.getShowSubtitles();
            if (showSubtitles != null ? showSubtitles.booleanValue() : this.currentTrackHasSubtitles) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.playerView.setUseController(z);
        this.playerView.setShowSubtitleButton(z2);
        this.useNativeControls = z;
    }

    public final void setVideoPlayer(VideoPlayer videoPlayer) {
        z92 z92Var;
        List list;
        VideoPlayer videoPlayer2 = this.videoPlayer;
        if (videoPlayer2 != null) {
            LinkedHashMap linkedHashMap = gu7.f;
            List list2 = (List) linkedHashMap.get(videoPlayer2);
            if (list2 != null) {
                list2.remove(this);
            }
            if (linkedHashMap.get(videoPlayer2) == null || ((list = (List) linkedHashMap.get(videoPlayer2)) != null && list.size() == 0)) {
                videoPlayer2.H.getClass();
            }
        }
        VideoPlayer videoPlayer3 = this.videoPlayer;
        boolean z = (videoPlayer == null || (z92Var = videoPlayer.G) == null) ? false : z92Var.B;
        if (videoPlayer3 != null) {
            videoPlayer3.P0(this);
        }
        if (videoPlayer != null) {
            videoPlayer.F0(this);
        }
        this.videoPlayer = videoPlayer;
        this.shouldHideSurfaceView = !z;
        applySurfaceViewVisibility();
        attachPlayer();
        if (videoPlayer != null) {
            LinkedHashMap linkedHashMap2 = gu7.f;
            List list3 = (List) linkedHashMap2.get(videoPlayer);
            if (list3 == null || !list3.contains(this)) {
                List list4 = (List) linkedHashMap2.get(videoPlayer);
                if (list4 != null) {
                    list4.add(this);
                } else {
                    linkedHashMap2.put(videoPlayer, hl0.f(this));
                }
                List list5 = (List) linkedHashMap2.get(videoPlayer);
                if (list5 != null && list5.size() == 1) {
                    videoPlayer.H.getClass();
                }
            }
        }
        if (t73.d(videoPlayer3, videoPlayer) || videoPlayer3 == null) {
            return;
        }
        videoPlayer3.N0();
    }

    public final void setWasAutoPaused(boolean z) {
        this.wasAutoPaused = z;
    }

    public /* synthetic */ VideoView(Context context, mh mhVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mhVar, (i & 4) != 0 ? false : z);
    }
}
