package p025b3;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Build;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.platform.comapi.map.NodeType;
import java.util.List;
import java.util.Map;
import p459lg.C15726a;
import p614rp.C18246q0;
import p631t2.C18643w0;
import p671v2.C19187k;
import p671v2.C19189m;
import p671v2.C19198v;
import p671v2.C19202z;
import p671v2.InterfaceC19182f;

/* JADX INFO: renamed from: b3.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1511x {

    /* JADX INFO: renamed from: b3.x$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m7978a(Throwable th2) {
            return th2 instanceof MediaDrmResetException;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m7973a(InterfaceC19182f interfaceC19182f, String str, byte[] bArr, Map<String, String> map) throws C1499n0 {
        C19202z c19202z = new C19202z(interfaceC19182f);
        C19189m c19189mM92691a = new C19189m.b().m92699i(str).m92695e(map).m92694d(2).m92693c(bArr).m92692b(1).m92691a();
        int i10 = 0;
        C19189m c19189mM92691a2 = c19189mM92691a;
        while (true) {
            try {
                C19187k c19187k = new C19187k(c19202z, c19189mM92691a2);
                try {
                    byte[] bArrM80781d = C15726a.m80781d(c19187k);
                    C18643w0.m90432l(c19187k);
                    return bArrM80781d;
                } catch (C19198v e10) {
                    try {
                        String strM7975c = m7975c(e10, i10);
                        if (strM7975c == null) {
                            throw e10;
                        }
                        i10++;
                        c19189mM92691a2 = c19189mM92691a2.m92688a().m92699i(strM7975c).m92691a();
                        C18643w0.m90432l(c19187k);
                    } catch (Throwable th2) {
                        C18643w0.m90432l(c19187k);
                        throw th2;
                    }
                }
            } catch (Exception e11) {
                throw new C1499n0(c19189mM92691a, c19202z.m92736p(), c19202z.mo72530c(), c19202z.m92735o(), e11);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m7974b(Throwable th2, int i10) {
        if (th2 instanceof MediaDrm.MediaDrmStateException) {
            return C18643w0.m90390U(C18643w0.m90392V(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo()));
        }
        if (a.m7978a(th2)) {
            return 6006;
        }
        if ((th2 instanceof NotProvisionedException) || m7976d(th2)) {
            return NodeType.E_TRAFFIC_UGC;
        }
        if (th2 instanceof DeniedByServerException) {
            return 6007;
        }
        if (th2 instanceof C1501o0) {
            return ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS;
        }
        if (th2 instanceof C1486h.e) {
            return 6003;
        }
        if (th2 instanceof C1495l0) {
            return 6008;
        }
        if (i10 == 1) {
            return 6006;
        }
        if (i10 == 2) {
            return 6004;
        }
        if (i10 == 3) {
            return NodeType.E_TRAFFIC_UGC;
        }
        C18246q0.m88765a();
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m7975c(C19198v c19198v, int i10) {
        Map<String, List<String>> map;
        List<String> list;
        int i11 = c19198v.f97090d;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = c19198v.f97092f) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m7976d(Throwable th2) {
        return Build.VERSION.SDK_INT == 34 && (th2 instanceof NoSuchMethodError) && th2.getMessage() != null && th2.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m7977e(Throwable th2) {
        return Build.VERSION.SDK_INT == 34 && (th2 instanceof NoSuchMethodError) && th2.getMessage() != null && th2.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
