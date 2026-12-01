package p360h4;

import androidx.media3.common.C1072a;
import com.qix.library.command.CommandCode;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import p472m3.C15874h0;
import p472m3.C15894r0;
import p567q2.C17555d0;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: h4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C14151h extends AbstractC14152i {

    /* JADX INFO: renamed from: o */
    public static final byte[] f78162o = {79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_BIND_QR_CODE, 101, CommandCode.COMMAND_RET_BIND, 100};

    /* JADX INFO: renamed from: p */
    public static final byte[] f78163p = {79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_RET_BIND, 103, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO};

    /* JADX INFO: renamed from: n */
    public boolean f78164n;

    /* JADX INFO: renamed from: n */
    public static boolean m74524n(C18615i0 c18615i0, byte[] bArr) {
        if (c18615i0.m90111a() < bArr.length) {
            return false;
        }
        int iM90120g = c18615i0.m90120g();
        byte[] bArr2 = new byte[bArr.length];
        c18615i0.m90128q(bArr2, 0, bArr.length);
        c18615i0.m90112a0(iM90120g);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m74525o(C18615i0 c18615i0) {
        return m74524n(c18615i0, f78162o);
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: f */
    public long mo74506f(C18615i0 c18615i0) {
        return m74528c(C15874h0.m81207e(c18615i0.m90119f()));
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: i */
    public boolean mo74507i(C18615i0 c18615i0, long j10, AbstractC14152i.b bVar) throws C17555d0 {
        if (m74524n(c18615i0, f78162o)) {
            byte[] bArrCopyOf = Arrays.copyOf(c18615i0.m90119f(), c18615i0.m90121j());
            int iM81205c = C15874h0.m81205c(bArrCopyOf);
            List<byte[]> listM81203a = C15874h0.m81203a(bArrCopyOf);
            if (bVar.f78178a != null) {
                return true;
            }
            bVar.f78178a = new C1072a.b().m5461W("audio/ogg").m5489y0("audio/opus").m5458T(iM81205c).m5490z0(48000).m5475k0(listM81203a).m5454P();
            return true;
        }
        byte[] bArr = f78163p;
        if (!m74524n(c18615i0, bArr)) {
            C18598a.m90020i(bVar.f78178a);
            return false;
        }
        C18598a.m90020i(bVar.f78178a);
        if (this.f78164n) {
            return true;
        }
        this.f78164n = true;
        c18615i0.m90114b0(bArr.length);
        C17593z c17593zM81282d = C15894r0.m81282d(AbstractC15407z.m79737y(C15894r0.m81289k(c18615i0, false, false).f84335b));
        if (c17593zM81282d == null) {
            return true;
        }
        bVar.f78178a = bVar.f78178a.m5405b().m5482r0(c17593zM81282d.m85984b(bVar.f78178a.f4701l)).m5454P();
        return true;
    }

    @Override // p360h4.AbstractC14152i
    /* JADX INFO: renamed from: l */
    public void mo74508l(boolean z10) {
        super.mo74508l(z10);
        if (z10) {
            this.f78164n = false;
        }
    }
}
