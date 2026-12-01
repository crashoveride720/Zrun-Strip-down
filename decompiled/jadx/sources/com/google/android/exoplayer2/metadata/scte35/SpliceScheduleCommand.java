package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p456ld.C15681b0;

/* JADX INFO: loaded from: classes3.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C8576a();
    public final List<C8578c> events;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$a */
    public class C8576a implements Parcelable.Creator<SpliceScheduleCommand> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int i10) {
            return new SpliceScheduleCommand[i10];
        }
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(C8578c.m45301d(parcel));
        }
        this.events = Collections.unmodifiableList(arrayList);
    }

    public static SpliceScheduleCommand parseFromSection(C15681b0 c15681b0) {
        int iM80422D = c15681b0.m80422D();
        ArrayList arrayList = new ArrayList(iM80422D);
        for (int i10 = 0; i10 < iM80422D; i10++) {
            arrayList.add(C8578c.m45302e(c15681b0));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int size = this.events.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.events.get(i11).m45303f(parcel);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$b */
    public static final class C8577b {

        /* JADX INFO: renamed from: a */
        public final int f41888a;

        /* JADX INFO: renamed from: b */
        public final long f41889b;

        public C8577b(int i10, long j10) {
            this.f41888a = i10;
            this.f41889b = j10;
        }

        /* JADX INFO: renamed from: c */
        public static C8577b m45296c(Parcel parcel) {
            return new C8577b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: renamed from: d */
        public final void m45297d(Parcel parcel) {
            parcel.writeInt(this.f41888a);
            parcel.writeLong(this.f41889b);
        }

        public /* synthetic */ C8577b(int i10, long j10, C8576a c8576a) {
            this(i10, j10);
        }
    }

    private SpliceScheduleCommand(List<C8578c> list) {
        this.events = Collections.unmodifiableList(list);
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, C8576a c8576a) {
        this(parcel);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$c */
    public static final class C8578c {

        /* JADX INFO: renamed from: a */
        public final long f41890a;

        /* JADX INFO: renamed from: b */
        public final boolean f41891b;

        /* JADX INFO: renamed from: c */
        public final boolean f41892c;

        /* JADX INFO: renamed from: d */
        public final boolean f41893d;

        /* JADX INFO: renamed from: e */
        public final long f41894e;

        /* JADX INFO: renamed from: f */
        public final List<C8577b> f41895f;

        /* JADX INFO: renamed from: g */
        public final boolean f41896g;

        /* JADX INFO: renamed from: h */
        public final long f41897h;

        /* JADX INFO: renamed from: i */
        public final int f41898i;

        /* JADX INFO: renamed from: j */
        public final int f41899j;

        /* JADX INFO: renamed from: k */
        public final int f41900k;

        public C8578c(Parcel parcel) {
            this.f41890a = parcel.readLong();
            this.f41891b = parcel.readByte() == 1;
            this.f41892c = parcel.readByte() == 1;
            this.f41893d = parcel.readByte() == 1;
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(C8577b.m45296c(parcel));
            }
            this.f41895f = Collections.unmodifiableList(arrayList);
            this.f41894e = parcel.readLong();
            this.f41896g = parcel.readByte() == 1;
            this.f41897h = parcel.readLong();
            this.f41898i = parcel.readInt();
            this.f41899j = parcel.readInt();
            this.f41900k = parcel.readInt();
        }

        /* JADX INFO: renamed from: d */
        public static C8578c m45301d(Parcel parcel) {
            return new C8578c(parcel);
        }

        /* JADX INFO: renamed from: e */
        public static C8578c m45302e(C15681b0 c15681b0) {
            ArrayList arrayList;
            boolean z10;
            boolean z11;
            long j10;
            boolean z12;
            long j11;
            int i10;
            int i11;
            int iM80422D;
            boolean z13;
            long jM80424F;
            long jM80424F2 = c15681b0.m80424F();
            boolean z14 = true;
            if ((c15681b0.m80422D() & 128) == 0) {
                z14 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z14) {
                arrayList = arrayList2;
                z10 = false;
                z11 = false;
                j10 = -9223372036854775807L;
                z12 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                iM80422D = 0;
            } else {
                int iM80422D2 = c15681b0.m80422D();
                boolean z15 = (iM80422D2 & 128) != 0;
                boolean z16 = (iM80422D2 & 64) != 0 ? z14 : false;
                boolean z17 = (iM80422D2 & 32) != 0 ? z14 : false;
                long jM80424F3 = z16 ? c15681b0.m80424F() : -9223372036854775807L;
                if (!z16) {
                    int iM80422D3 = c15681b0.m80422D();
                    ArrayList arrayList3 = new ArrayList(iM80422D3);
                    int i12 = 0;
                    while (i12 < iM80422D3) {
                        arrayList3.add(new C8577b(c15681b0.m80422D(), c15681b0.m80424F(), null));
                        i12++;
                        iM80422D3 = iM80422D3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long jM80422D = c15681b0.m80422D();
                    boolean z18 = (128 & jM80422D) != 0;
                    jM80424F = ((((jM80422D & 1) << 32) | c15681b0.m80424F()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    jM80424F = -9223372036854775807L;
                }
                int iM80428J = c15681b0.m80428J();
                int iM80422D4 = c15681b0.m80422D();
                boolean z19 = z15;
                z12 = z13;
                z10 = z19;
                iM80422D = c15681b0.m80422D();
                long j12 = jM80424F3;
                i10 = iM80428J;
                i11 = iM80422D4;
                long j13 = jM80424F;
                arrayList = arrayList2;
                z11 = z16;
                j10 = j12;
                j11 = j13;
            }
            return new C8578c(jM80424F2, z14, z10, z11, arrayList, j10, z12, j11, i10, i11, iM80422D);
        }

        /* JADX INFO: renamed from: f */
        public final void m45303f(Parcel parcel) {
            parcel.writeLong(this.f41890a);
            parcel.writeByte(this.f41891b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f41892c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f41893d ? (byte) 1 : (byte) 0);
            int size = this.f41895f.size();
            parcel.writeInt(size);
            for (int i10 = 0; i10 < size; i10++) {
                this.f41895f.get(i10).m45297d(parcel);
            }
            parcel.writeLong(this.f41894e);
            parcel.writeByte(this.f41896g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f41897h);
            parcel.writeInt(this.f41898i);
            parcel.writeInt(this.f41899j);
            parcel.writeInt(this.f41900k);
        }

        public C8578c(long j10, boolean z10, boolean z11, boolean z12, List<C8577b> list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f41890a = j10;
            this.f41891b = z10;
            this.f41892c = z11;
            this.f41893d = z12;
            this.f41895f = Collections.unmodifiableList(list);
            this.f41894e = j11;
            this.f41896g = z13;
            this.f41897h = j12;
            this.f41898i = i10;
            this.f41899j = i11;
            this.f41900k = i12;
        }
    }
}
