package p438kd;

import com.baidu.mapapi.UIMsg;
import com.zijun.voicelib.common.VoiceErrorCode;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p416jg.C14880c;

/* JADX INFO: renamed from: kd.b0 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC15295b0 extends InterfaceC15317n {

    /* JADX INFO: renamed from: kd.b0$a */
    public static final class a extends c {
        public a(IOException iOException, C15321r c15321r) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, c15321r, UIMsg.m_AppUI.MSG_APP_VERSION_NAV_MODULE, 1);
        }
    }

    /* JADX INFO: renamed from: kd.b0$b */
    public interface b extends InterfaceC15317n.a {
        @Override // p438kd.InterfaceC15317n.a
        /* JADX INFO: renamed from: a */
        InterfaceC15295b0 mo79147a();
    }

    /* JADX INFO: renamed from: kd.b0$d */
    public static final class d extends c {

        /* JADX INFO: renamed from: d */
        public final String f82696d;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(String str, C15321r c15321r) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "Invalid content type: ".concat(strValueOf) : new String("Invalid content type: "), c15321r, VoiceErrorCode.ASR_RECOGNITION_FAILED, 1);
            this.f82696d = str;
        }
    }

    /* JADX INFO: renamed from: kd.b0$e */
    public static final class e extends c {

        /* JADX INFO: renamed from: d */
        public final int f82697d;

        /* JADX INFO: renamed from: e */
        public final String f82698e;

        /* JADX INFO: renamed from: f */
        public final Map<String, List<String>> f82699f;

        /* JADX INFO: renamed from: g */
        public final byte[] f82700g;

        public e(int i10, String str, IOException iOException, Map<String, List<String>> map, C15321r c15321r, byte[] bArr) {
            StringBuilder sb2 = new StringBuilder(26);
            sb2.append("Response code: ");
            sb2.append(i10);
            super(sb2.toString(), iOException, c15321r, 2004, 1);
            this.f82697d = i10;
            this.f82698e = str;
            this.f82699f = map;
            this.f82700g = bArr;
        }
    }

    /* JADX INFO: renamed from: kd.b0$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final Map<String, String> f82701a = new HashMap();

        /* JADX INFO: renamed from: b */
        public Map<String, String> f82702b;

        /* JADX INFO: renamed from: a */
        public synchronized Map<String, String> m79150a() {
            try {
                if (this.f82702b == null) {
                    this.f82702b = Collections.unmodifiableMap(new HashMap(this.f82701a));
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f82702b;
        }
    }

    /* JADX INFO: renamed from: kd.b0$c */
    public static class c extends C15318o {

        /* JADX INFO: renamed from: b */
        public final C15321r f82694b;

        /* JADX INFO: renamed from: c */
        public final int f82695c;

        public c(C15321r c15321r, int i10, int i11) {
            super(m79148b(i10, i11));
            this.f82694b = c15321r;
            this.f82695c = i11;
        }

        /* JADX INFO: renamed from: b */
        public static int m79148b(int i10, int i11) {
            if (i10 == 2000 && i11 == 1) {
                return 2001;
            }
            return i10;
        }

        /* JADX INFO: renamed from: c */
        public static c m79149c(IOException iOException, C15321r c15321r, int i10) {
            int i11;
            String message = iOException.getMessage();
            if (iOException instanceof SocketTimeoutException) {
                i11 = 2002;
            } else if (iOException instanceof InterruptedIOException) {
                i11 = 1004;
            } else {
                i11 = (message == null || !C14880c.m77251e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
            }
            return i11 == 2007 ? new a(iOException, c15321r) : new c(iOException, c15321r, i11, i10);
        }

        public c(String str, C15321r c15321r, int i10, int i11) {
            super(str, m79148b(i10, i11));
            this.f82694b = c15321r;
            this.f82695c = i11;
        }

        public c(IOException iOException, C15321r c15321r, int i10, int i11) {
            super(iOException, m79148b(i10, i11));
            this.f82694b = c15321r;
            this.f82695c = i11;
        }

        public c(String str, IOException iOException, C15321r c15321r, int i10, int i11) {
            super(str, iOException, m79148b(i10, i11));
            this.f82694b = c15321r;
            this.f82695c = i11;
        }
    }
}
