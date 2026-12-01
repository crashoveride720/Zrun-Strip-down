package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p456ld.C15681b0;
import p456ld.C15697j0;

/* JADX INFO: loaded from: classes3.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new C8573a();
    public final boolean autoReturn;
    public final int availNum;
    public final int availsExpected;
    public final long breakDurationUs;
    public final List<C8574b> componentSpliceList;
    public final boolean outOfNetworkIndicator;
    public final boolean programSpliceFlag;
    public final long programSplicePlaybackPositionUs;
    public final long programSplicePts;
    public final boolean spliceEventCancelIndicator;
    public final long spliceEventId;
    public final boolean spliceImmediateFlag;
    public final int uniqueProgramId;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$a */
    public class C8573a implements Parcelable.Creator<SpliceInsertCommand> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand[] newArray(int i10) {
            return new SpliceInsertCommand[i10];
        }
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.spliceEventId = parcel.readLong();
        this.spliceEventCancelIndicator = parcel.readByte() == 1;
        this.outOfNetworkIndicator = parcel.readByte() == 1;
        this.programSpliceFlag = parcel.readByte() == 1;
        this.spliceImmediateFlag = parcel.readByte() == 1;
        this.programSplicePts = parcel.readLong();
        this.programSplicePlaybackPositionUs = parcel.readLong();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(C8574b.m45288a(parcel));
        }
        this.componentSpliceList = Collections.unmodifiableList(arrayList);
        this.autoReturn = parcel.readByte() == 1;
        this.breakDurationUs = parcel.readLong();
        this.uniqueProgramId = parcel.readInt();
        this.availNum = parcel.readInt();
        this.availsExpected = parcel.readInt();
    }

    public static SpliceInsertCommand parseFromSection(C15681b0 c15681b0, long j10, C15697j0 c15697j0) {
        List list;
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int iM80422D;
        int iM80422D2;
        boolean z14;
        long jM80424F = c15681b0.m80424F();
        boolean z15 = (c15681b0.m80422D() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jM80424F2 = -9223372036854775807L;
        if (z15) {
            list = list2;
            j11 = -9223372036854775807L;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            i10 = 0;
            iM80422D = 0;
            iM80422D2 = 0;
        } else {
            int iM80422D3 = c15681b0.m80422D();
            boolean z16 = (iM80422D3 & 128) != 0;
            boolean z17 = (iM80422D3 & 64) != 0;
            boolean z18 = (iM80422D3 & 32) != 0;
            boolean z19 = (iM80422D3 & 16) != 0;
            long spliceTime = (!z17 || z19) ? -9223372036854775807L : TimeSignalCommand.parseSpliceTime(c15681b0, j10);
            if (!z17) {
                int iM80422D4 = c15681b0.m80422D();
                ArrayList arrayList = new ArrayList(iM80422D4);
                int i11 = 0;
                while (i11 < iM80422D4) {
                    int iM80422D5 = c15681b0.m80422D();
                    long spliceTime2 = !z19 ? TimeSignalCommand.parseSpliceTime(c15681b0, j10) : -9223372036854775807L;
                    arrayList.add(new C8574b(iM80422D5, spliceTime2, c15697j0.m80554b(spliceTime2), null));
                    i11++;
                    iM80422D4 = iM80422D4;
                }
                list2 = arrayList;
            }
            if (z18) {
                long jM80422D = c15681b0.m80422D();
                boolean z20 = (128 & jM80422D) != 0;
                jM80424F2 = ((((jM80422D & 1) << 32) | c15681b0.m80424F()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
            }
            int iM80428J = c15681b0.m80428J();
            long j12 = spliceTime;
            j11 = jM80424F2;
            jM80424F2 = j12;
            iM80422D = c15681b0.m80422D();
            iM80422D2 = c15681b0.m80422D();
            i10 = iM80428J;
            z13 = z14;
            z10 = z16;
            z11 = z17;
            list = list2;
            z12 = z19;
        }
        return new SpliceInsertCommand(jM80424F, z15, z10, z11, z12, jM80424F2, c15697j0.m80554b(jM80424F2), list, z13, j11, i10, iM80422D, iM80422D2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.spliceEventId);
        parcel.writeByte(this.spliceEventCancelIndicator ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.outOfNetworkIndicator ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.programSpliceFlag ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.spliceImmediateFlag ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.programSplicePts);
        parcel.writeLong(this.programSplicePlaybackPositionUs);
        int size = this.componentSpliceList.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.componentSpliceList.get(i11).m45289b(parcel);
        }
        parcel.writeByte(this.autoReturn ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.breakDurationUs);
        parcel.writeInt(this.uniqueProgramId);
        parcel.writeInt(this.availNum);
        parcel.writeInt(this.availsExpected);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$b */
    public static final class C8574b {

        /* JADX INFO: renamed from: a */
        public final int f41885a;

        /* JADX INFO: renamed from: b */
        public final long f41886b;

        /* JADX INFO: renamed from: c */
        public final long f41887c;

        public C8574b(int i10, long j10, long j11) {
            this.f41885a = i10;
            this.f41886b = j10;
            this.f41887c = j11;
        }

        /* JADX INFO: renamed from: a */
        public static C8574b m45288a(Parcel parcel) {
            return new C8574b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* JADX INFO: renamed from: b */
        public void m45289b(Parcel parcel) {
            parcel.writeInt(this.f41885a);
            parcel.writeLong(this.f41886b);
            parcel.writeLong(this.f41887c);
        }

        public /* synthetic */ C8574b(int i10, long j10, long j11, C8573a c8573a) {
            this(i10, j10, j11);
        }
    }

    private SpliceInsertCommand(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List<C8574b> list, boolean z14, long j13, int i10, int i11, int i12) {
        this.spliceEventId = j10;
        this.spliceEventCancelIndicator = z10;
        this.outOfNetworkIndicator = z11;
        this.programSpliceFlag = z12;
        this.spliceImmediateFlag = z13;
        this.programSplicePts = j11;
        this.programSplicePlaybackPositionUs = j12;
        this.componentSpliceList = Collections.unmodifiableList(list);
        this.autoReturn = z14;
        this.breakDurationUs = j13;
        this.uniqueProgramId = i10;
        this.availNum = i11;
        this.availsExpected = i12;
    }

    public /* synthetic */ SpliceInsertCommand(Parcel parcel, C8573a c8573a) {
        this(parcel);
    }
}
