package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import p456ld.C15681b0;
import p456ld.C15697j0;

/* JADX INFO: loaded from: classes3.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new C8579a();
    public final long playbackPositionUs;
    public final long ptsTime;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand$a */
    public class C8579a implements Parcelable.Creator<TimeSignalCommand> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand[] newArray(int i10) {
            return new TimeSignalCommand[i10];
        }
    }

    private TimeSignalCommand(long j10, long j11) {
        this.ptsTime = j10;
        this.playbackPositionUs = j11;
    }

    public static TimeSignalCommand parseFromSection(C15681b0 c15681b0, long j10, C15697j0 c15697j0) {
        long spliceTime = parseSpliceTime(c15681b0, j10);
        return new TimeSignalCommand(spliceTime, c15697j0.m80554b(spliceTime));
    }

    public static long parseSpliceTime(C15681b0 c15681b0, long j10) {
        long jM80422D = c15681b0.m80422D();
        if ((128 & jM80422D) != 0) {
            return 8589934591L & ((((jM80422D & 1) << 32) | c15681b0.m80424F()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.ptsTime);
        parcel.writeLong(this.playbackPositionUs);
    }

    public /* synthetic */ TimeSignalCommand(long j10, long j11, C8579a c8579a) {
        this(j10, j11);
    }
}
