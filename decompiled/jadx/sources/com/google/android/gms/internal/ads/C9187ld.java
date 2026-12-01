package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ld */
/* JADX INFO: loaded from: classes4.dex */
public final class C9187ld extends AbstractC9299od {

    /* JADX INFO: renamed from: o */
    public static final byte[] f51940o = {79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_BIND_QR_CODE, 101, CommandCode.COMMAND_RET_BIND, 100};

    /* JADX INFO: renamed from: p */
    public static final byte[] f51941p = {79, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 117, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_RET_BIND, 103, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO};

    /* JADX INFO: renamed from: n */
    public boolean f51942n;

    /* JADX INFO: renamed from: j */
    public static boolean m52267j(rq2 rq2Var) {
        return m52268k(rq2Var, f51940o);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m52268k(rq2 rq2Var, byte[] bArr) {
        if (rq2Var.m55234C() < 8) {
            return false;
        }
        int iM55237F = rq2Var.m55237F();
        byte[] bArr2 = new byte[8];
        rq2Var.m55243L(bArr2, 0, 8);
        rq2Var.m55238G(iM55237F);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: a */
    public final void mo49187a(boolean z10) {
        super.mo49187a(z10);
        if (z10) {
            this.f51942n = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: b */
    public final long mo49188b(rq2 rq2Var) {
        return m53805h(nc4.m53388d(rq2Var.m55239H()));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9299od
    /* JADX INFO: renamed from: c */
    public final boolean mo49189c(rq2 rq2Var, long j10, C9224md c9224md) throws C8896dj {
        if (m52268k(rq2Var, f51940o)) {
            byte[] bArrCopyOf = Arrays.copyOf(rq2Var.m55239H(), rq2Var.m55235D());
            int i10 = bArrCopyOf[9] & 255;
            List listM53385a = nc4.m53385a(bArrCopyOf);
            if (c9224md.f52560a != null) {
                return true;
            }
            gt5 gt5Var = new gt5();
            gt5Var.m50020t0("audio/ogg");
            gt5Var.m50022u0("audio/opus");
            gt5Var.m49995h(i10);
            gt5Var.m49999j(48000);
            gt5Var.m50028x0(listM53385a);
            c9224md.f52560a = gt5Var.m50013q();
            return true;
        }
        if (!m52268k(rq2Var, f51941p)) {
            c9224md.f52560a.getClass();
            return false;
        }
        c9224md.f52560a.getClass();
        if (this.f51942n) {
            return true;
        }
        this.f51942n = true;
        rq2Var.m55241J(8);
        C9524ue c9524ueM54618b = C9368q7.m54618b(m94.m52743z(jm4.m51409b(rq2Var, false, false).f48385a));
        if (c9524ueM54618b == null) {
            return true;
        }
        gt5 gt5VarM52485a = c9224md.f52560a.m52485a();
        gt5VarM52485a.m50016r0(c9524ueM54618b.m56547f(c9224md.f52560a.f52277l));
        c9224md.f52560a = gt5VarM52485a.m50013q();
        return true;
    }
}
