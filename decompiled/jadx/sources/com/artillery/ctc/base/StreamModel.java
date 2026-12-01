package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class StreamModel {
    private final String audioAlbumId;
    private final String expiryTime;
    private final int offsetInMilliseconds;
    private final ProgressReportModel progressReport;
    private final String streamFormat;
    private final String token;
    private final String url;

    public StreamModel(String str, String str2, int i10, ProgressReportModel progressReportModel, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        progressReportModel.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.audioAlbumId = str;
        this.expiryTime = str2;
        this.offsetInMilliseconds = i10;
        this.progressReport = progressReportModel;
        this.streamFormat = str3;
        this.token = str4;
        this.url = str5;
    }

    public static /* synthetic */ StreamModel copy$default(StreamModel streamModel, String str, String str2, int i10, ProgressReportModel progressReportModel, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = streamModel.audioAlbumId;
        }
        if ((i11 & 2) != 0) {
            str2 = streamModel.expiryTime;
        }
        if ((i11 & 4) != 0) {
            i10 = streamModel.offsetInMilliseconds;
        }
        if ((i11 & 8) != 0) {
            progressReportModel = streamModel.progressReport;
        }
        if ((i11 & 16) != 0) {
            str3 = streamModel.streamFormat;
        }
        if ((i11 & 32) != 0) {
            str4 = streamModel.token;
        }
        if ((i11 & 64) != 0) {
            str5 = streamModel.url;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        int i12 = i10;
        return streamModel.copy(str, str2, i12, progressReportModel, str8, str6, str7);
    }

    public final String component1() {
        return this.audioAlbumId;
    }

    public final String component2() {
        return this.expiryTime;
    }

    public final int component3() {
        return this.offsetInMilliseconds;
    }

    public final ProgressReportModel component4() {
        return this.progressReport;
    }

    public final String component5() {
        return this.streamFormat;
    }

    public final String component6() {
        return this.token;
    }

    public final String component7() {
        return this.url;
    }

    public final StreamModel copy(String str, String str2, int i10, ProgressReportModel progressReportModel, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        progressReportModel.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new StreamModel(str, str2, i10, progressReportModel, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamModel)) {
            return false;
        }
        StreamModel streamModel = (StreamModel) obj;
        return C15526s.m79938b(this.audioAlbumId, streamModel.audioAlbumId) && C15526s.m79938b(this.expiryTime, streamModel.expiryTime) && this.offsetInMilliseconds == streamModel.offsetInMilliseconds && C15526s.m79938b(this.progressReport, streamModel.progressReport) && C15526s.m79938b(this.streamFormat, streamModel.streamFormat) && C15526s.m79938b(this.token, streamModel.token) && C15526s.m79938b(this.url, streamModel.url);
    }

    public final String getAudioAlbumId() {
        return this.audioAlbumId;
    }

    public final String getExpiryTime() {
        return this.expiryTime;
    }

    public final int getOffsetInMilliseconds() {
        return this.offsetInMilliseconds;
    }

    public final ProgressReportModel getProgressReport() {
        return this.progressReport;
    }

    public final String getStreamFormat() {
        return this.streamFormat;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((((((this.audioAlbumId.hashCode() * 31) + this.expiryTime.hashCode()) * 31) + Integer.hashCode(this.offsetInMilliseconds)) * 31) + this.progressReport.hashCode()) * 31) + this.streamFormat.hashCode()) * 31) + this.token.hashCode()) * 31) + this.url.hashCode();
    }

    public String toString() {
        return "StreamModel(audioAlbumId=" + this.audioAlbumId + ", expiryTime=" + this.expiryTime + ", offsetInMilliseconds=" + this.offsetInMilliseconds + ", progressReport=" + this.progressReport + ", streamFormat=" + this.streamFormat + ", token=" + this.token + ", url=" + this.url + ')';
    }
}
