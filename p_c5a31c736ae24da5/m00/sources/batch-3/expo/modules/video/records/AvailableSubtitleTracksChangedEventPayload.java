package expo.modules.video.records;

import expo.modules.kotlin.records.Field;
import expo.modules.notifications.service.NotificationsService;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lexpo/modules/video/records/AvailableSubtitleTracksChangedEventPayload;", "Lexpo/modules/video/records/VideoEventPayload;", "availableSubtitleTracks", "", "Lexpo/modules/video/records/SubtitleTrack;", "oldAvailableSubtitleTracks", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getAvailableSubtitleTracks$annotations", "()V", "getAvailableSubtitleTracks", "()Ljava/util/List;", "getOldAvailableSubtitleTracks$annotations", "getOldAvailableSubtitleTracks", "expo-video_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class AvailableSubtitleTracksChangedEventPayload implements VideoEventPayload {
    private final List<SubtitleTrack> availableSubtitleTracks;
    private final List<SubtitleTrack> oldAvailableSubtitleTracks;

    public AvailableSubtitleTracksChangedEventPayload(List<SubtitleTrack> list, List<SubtitleTrack> list2) {
        list.getClass();
        list2.getClass();
        this.availableSubtitleTracks = list;
        this.oldAvailableSubtitleTracks = list2;
    }

    public final List<SubtitleTrack> getAvailableSubtitleTracks() {
        return this.availableSubtitleTracks;
    }

    public final List<SubtitleTrack> getOldAvailableSubtitleTracks() {
        return this.oldAvailableSubtitleTracks;
    }

    @Field
    public static /* synthetic */ void getAvailableSubtitleTracks$annotations() {
    }

    @Field
    public static /* synthetic */ void getOldAvailableSubtitleTracks$annotations() {
    }
}
