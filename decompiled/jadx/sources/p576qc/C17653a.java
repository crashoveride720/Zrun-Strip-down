package p576qc;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import java.nio.ByteBuffer;
import p437kc.AbstractC15291e;
import p437kc.C15289c;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p456ld.C15697j0;

/* JADX INFO: renamed from: qc.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C17653a extends AbstractC15291e {

    /* JADX INFO: renamed from: a */
    public final C15681b0 f90254a = new C15681b0();

    /* JADX INFO: renamed from: b */
    public final C15679a0 f90255b = new C15679a0();

    /* JADX INFO: renamed from: c */
    public C15697j0 f90256c;

    @Override // p437kc.AbstractC15291e
    /* JADX INFO: renamed from: b */
    public Metadata mo79136b(C15289c c15289c, ByteBuffer byteBuffer) {
        Metadata.Entry spliceNullCommand;
        C15697j0 c15697j0 = this.f90256c;
        if (c15697j0 == null || c15289c.f82687i != c15697j0.m80557e()) {
            C15697j0 c15697j1 = new C15697j0(c15289c.f98373e);
            this.f90256c = c15697j1;
            c15697j1.m80553a(c15289c.f98373e - c15289c.f82687i);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f90254a.m80432N(bArrArray, iLimit);
        this.f90255b.m80412o(bArrArray, iLimit);
        this.f90255b.m80415r(39);
        long jM80405h = (((long) this.f90255b.m80405h(1)) << 32) | ((long) this.f90255b.m80405h(32));
        this.f90255b.m80415r(20);
        int iM80405h = this.f90255b.m80405h(12);
        int iM80405h2 = this.f90255b.m80405h(8);
        this.f90254a.m80435Q(14);
        if (iM80405h2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iM80405h2 == 255) {
            spliceNullCommand = PrivateCommand.parseFromSection(this.f90254a, iM80405h, jM80405h);
        } else if (iM80405h2 == 4) {
            spliceNullCommand = SpliceScheduleCommand.parseFromSection(this.f90254a);
        } else if (iM80405h2 != 5) {
            spliceNullCommand = iM80405h2 != 6 ? null : TimeSignalCommand.parseFromSection(this.f90254a, jM80405h, this.f90256c);
        } else {
            spliceNullCommand = SpliceInsertCommand.parseFromSection(this.f90254a, jM80405h, this.f90256c);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
