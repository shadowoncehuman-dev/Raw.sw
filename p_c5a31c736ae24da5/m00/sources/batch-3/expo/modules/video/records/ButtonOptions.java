package expo.modules.video.records;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001:BY\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0012Jb\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u0012R \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010'\u0012\u0004\b,\u0010*\u001a\u0004\b+\u0010\u0012R \u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010'\u0012\u0004\b.\u0010*\u001a\u0004\b-\u0010\u0012R \u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010'\u0012\u0004\b0\u0010*\u001a\u0004\b/\u0010\u0012R\"\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00101\u0012\u0004\b3\u0010*\u001a\u0004\b2\u0010\u0017R \u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010'\u0012\u0004\b5\u0010*\u001a\u0004\b4\u0010\u0012R \u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010'\u0012\u0004\b7\u0010*\u001a\u0004\b6\u0010\u0012R \u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010'\u0012\u0004\b9\u0010*\u001a\u0004\b8\u0010\u0012¨\u0006;"},
    d2 = {"Lexpo/modules/video/records/ButtonOptions;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "showNext", "showPrevious", "showSeekForward", "showSeekBackward", "showSubtitles", "showSettings", "showPlayPause", "showBottomBar", "<init>", "(ZZZZLjava/lang/Boolean;ZZZ)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Z", "component2", "component3", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "component8", "copy", "(ZZZZLjava/lang/Boolean;ZZZ)Lexpo/modules/video/records/ButtonOptions;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getShowNext", "getShowNext$annotations", "()V", "getShowPrevious", "getShowPrevious$annotations", "getShowSeekForward", "getShowSeekForward$annotations", "getShowSeekBackward", "getShowSeekBackward$annotations", "Ljava/lang/Boolean;", "getShowSubtitles", "getShowSubtitles$annotations", "getShowSettings", "getShowSettings$annotations", "getShowPlayPause", "getShowPlayPause$annotations", "getShowBottomBar", "getShowBottomBar$annotations", "r70", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final /* data */ class ButtonOptions implements Record, az4 {
    public boolean showBottomBar;
    public boolean showNext;
    public boolean showPlayPause;
    public boolean showPrevious;
    public boolean showSeekBackward;
    public boolean showSeekForward;
    public boolean showSettings;
    public Boolean showSubtitles;

    public /* synthetic */ ButtonOptions(boolean z, boolean z2, boolean z3, boolean z4, Boolean bool, boolean z5, boolean z6, boolean z7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? true : z4, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? true : z5, (i & 64) != 0 ? true : z6, (i & 128) != 0 ? true : z7);
    }

    public static /* synthetic */ ButtonOptions copy$default(ButtonOptions buttonOptions, boolean z, boolean z2, boolean z3, boolean z4, Boolean bool, boolean z5, boolean z6, boolean z7, int i, Object obj) {
        if ((i & 1) != 0) {
            z = buttonOptions.showNext;
        }
        if ((i & 2) != 0) {
            z2 = buttonOptions.showPrevious;
        }
        if ((i & 4) != 0) {
            z3 = buttonOptions.showSeekForward;
        }
        if ((i & 8) != 0) {
            z4 = buttonOptions.showSeekBackward;
        }
        if ((i & 16) != 0) {
            bool = buttonOptions.showSubtitles;
        }
        if ((i & 32) != 0) {
            z5 = buttonOptions.showSettings;
        }
        if ((i & 64) != 0) {
            z6 = buttonOptions.showPlayPause;
        }
        if ((i & 128) != 0) {
            z7 = buttonOptions.showBottomBar;
        }
        boolean z8 = z6;
        boolean z9 = z7;
        Boolean bool2 = bool;
        boolean z10 = z5;
        return buttonOptions.copy(z, z2, z3, z4, bool2, z10, z8, z9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowNext() {
        return this.showNext;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowPrevious() {
        return this.showPrevious;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowSeekForward() {
        return this.showSeekForward;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowSeekBackward() {
        return this.showSeekBackward;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getShowSubtitles() {
        return this.showSubtitles;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowSettings() {
        return this.showSettings;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowPlayPause() {
        return this.showPlayPause;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowBottomBar() {
        return this.showBottomBar;
    }

    public final ButtonOptions copy(boolean showNext, boolean showPrevious, boolean showSeekForward, boolean showSeekBackward, Boolean showSubtitles, boolean showSettings, boolean showPlayPause, boolean showBottomBar) {
        return new ButtonOptions(showNext, showPrevious, showSeekForward, showSeekBackward, showSubtitles, showSettings, showPlayPause, showBottomBar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonOptions)) {
            return false;
        }
        ButtonOptions buttonOptions = (ButtonOptions) other;
        return this.showNext == buttonOptions.showNext && this.showPrevious == buttonOptions.showPrevious && this.showSeekForward == buttonOptions.showSeekForward && this.showSeekBackward == buttonOptions.showSeekBackward && t73.d(this.showSubtitles, buttonOptions.showSubtitles) && this.showSettings == buttonOptions.showSettings && this.showPlayPause == buttonOptions.showPlayPause && this.showBottomBar == buttonOptions.showBottomBar;
    }

    public zy4 getIntrospectionData() {
        return r70.a;
    }

    public final boolean getShowBottomBar() {
        return this.showBottomBar;
    }

    public final boolean getShowNext() {
        return this.showNext;
    }

    public final boolean getShowPlayPause() {
        return this.showPlayPause;
    }

    public final boolean getShowPrevious() {
        return this.showPrevious;
    }

    public final boolean getShowSeekBackward() {
        return this.showSeekBackward;
    }

    public final boolean getShowSeekForward() {
        return this.showSeekForward;
    }

    public final boolean getShowSettings() {
        return this.showSettings;
    }

    public final Boolean getShowSubtitles() {
        return this.showSubtitles;
    }

    public int hashCode() {
        int iC = bv0.c(bv0.c(bv0.c(Boolean.hashCode(this.showNext) * 31, 31, this.showPrevious), 31, this.showSeekForward), 31, this.showSeekBackward);
        Boolean bool = this.showSubtitles;
        return Boolean.hashCode(this.showBottomBar) + bv0.c(bv0.c((iC + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.showSettings), 31, this.showPlayPause);
    }

    public String toString() {
        return "ButtonOptions(showNext=" + this.showNext + ", showPrevious=" + this.showPrevious + ", showSeekForward=" + this.showSeekForward + ", showSeekBackward=" + this.showSeekBackward + ", showSubtitles=" + this.showSubtitles + ", showSettings=" + this.showSettings + ", showPlayPause=" + this.showPlayPause + ", showBottomBar=" + this.showBottomBar + ")";
    }

    @Field
    public static /* synthetic */ void getShowBottomBar$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowNext$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowPlayPause$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowPrevious$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowSeekBackward$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowSeekForward$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowSettings$annotations() {
    }

    @Field
    public static /* synthetic */ void getShowSubtitles$annotations() {
    }

    public ButtonOptions(boolean z, boolean z2, boolean z3, boolean z4, Boolean bool, boolean z5, boolean z6, boolean z7) {
        this.showNext = z;
        this.showPrevious = z2;
        this.showSeekForward = z3;
        this.showSeekBackward = z4;
        this.showSubtitles = bool;
        this.showSettings = z5;
        this.showPlayPause = z6;
        this.showBottomBar = z7;
    }

    public ButtonOptions() {
        this(false, false, false, false, null, false, false, false, 255, null);
    }
}
