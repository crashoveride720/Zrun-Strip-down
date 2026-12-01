package p351gc;

import com.google.android.exoplayer2.metadata.Metadata;
import com.qix.library.command.CommandCode;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import p456ld.C15678a;
import p456ld.C15681b0;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19295f0;
import p754yb.C20583b0;

/* JADX INFO: renamed from: gc.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C13938h extends AbstractC13939i {

    /* JADX INFO: renamed from: n */
    public static final byte[] f77310n = {79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_BIND_QR_CODE, 101, CommandCode.COMMAND_RET_BIND, 100};

    /* JADX INFO: renamed from: o */
    public static final byte[] f77311o = {79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_RET_BIND, 103, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO};

    /* JADX INFO: renamed from: o */
    public static boolean m73742o(C15681b0 c15681b0, byte[] bArr) {
        if (c15681b0.m80436a() < bArr.length) {
            return false;
        }
        int iM80440e = c15681b0.m80440e();
        byte[] bArr2 = new byte[bArr.length];
        c15681b0.m80445j(bArr2, 0, bArr.length);
        c15681b0.m80434P(iM80440e);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m73743p(C15681b0 c15681b0) {
        return m73742o(c15681b0, f77310n);
    }

    @Override // p351gc.AbstractC13939i
    /* JADX INFO: renamed from: f */
    public long mo73724f(C15681b0 c15681b0) {
        return m73747c(m73744n(c15681b0.m80439d()));
    }

    @Override // p351gc.AbstractC13939i
    /* JADX INFO: renamed from: h */
    public boolean mo73725h(C15681b0 c15681b0, long j10, AbstractC13939i.b bVar) throws C18798j2 {
        if (m73742o(c15681b0, f77310n)) {
            byte[] bArrCopyOf = Arrays.copyOf(c15681b0.m80439d(), c15681b0.m80441f());
            int iM93233c = C19295f0.m93233c(bArrCopyOf);
            List<byte[]> listM93231a = C19295f0.m93231a(bArrCopyOf);
            C15678a.m80394f(bVar.f77325a == null);
            bVar.f77325a = new C18822o1.b().m91474e0("audio/opus").m91451H(iM93233c).m91475f0(48000).m91463T(listM93231a).m91448E();
            return true;
        }
        byte[] bArr = f77311o;
        if (!m73742o(c15681b0, bArr)) {
            C15678a.m80396h(bVar.f77325a);
            return false;
        }
        C15678a.m80396h(bVar.f77325a);
        c15681b0.m80435Q(bArr.length);
        Metadata metadataM97073c = C20583b0.m97073c(AbstractC15407z.m79737y(C20583b0.m97080j(c15681b0, false, false).f101287b));
        if (metadataM97073c == null) {
            return true;
        }
        bVar.f77325a = bVar.f77325a.m91414b().m91467X(metadataM97073c.copyWithAppendedEntriesFrom(bVar.f77325a.f95612j)).m91448E();
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final long m73744n(byte[] bArr) {
        int i10;
        int i11;
        byte b10 = bArr[0];
        int i12 = b10 & 255;
        int i13 = b10 & 3;
        if (i13 != 0) {
            i10 = 2;
            if (i13 != 1 && i13 != 2) {
                i10 = bArr[1] & 63;
            }
        } else {
            i10 = 1;
        }
        int i14 = i12 >> 3;
        int i15 = i14 & 3;
        if (i14 >= 16) {
            i11 = 2500 << i15;
        } else if (i14 >= 12) {
            i11 = 10000 << (i14 & 1);
        } else {
            i11 = i15 == 3 ? 60000 : 10000 << i15;
        }
        return ((long) i10) * ((long) i11);
    }
}
