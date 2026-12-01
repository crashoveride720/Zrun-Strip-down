package p025b3;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.media3.common.DrmInitData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p692w2.InterfaceC19648b;
import p771z2.C20942a4;

/* JADX INFO: renamed from: b3.a0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1473a0 {

    /* JADX INFO: renamed from: b3.a0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final byte[] f6851a;

        /* JADX INFO: renamed from: b */
        public final String f6852b;

        /* JADX INFO: renamed from: c */
        public final int f6853c;

        public a(byte[] bArr, String str, int i10) {
            this.f6851a = bArr;
            this.f6852b = str;
            this.f6853c = i10;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m7828a() {
            return this.f6851a;
        }

        /* JADX INFO: renamed from: b */
        public String m7829b() {
            return this.f6852b;
        }
    }

    /* JADX INFO: renamed from: b3.a0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7830a(InterfaceC1473a0 interfaceC1473a0, byte[] bArr, int i10, int i11, byte[] bArr2);
    }

    /* JADX INFO: renamed from: b3.a0$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC1473a0 mo7831a(UUID uuid);
    }

    /* JADX INFO: renamed from: b3.a0$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final byte[] f6854a;

        /* JADX INFO: renamed from: b */
        public final String f6855b;

        public d(byte[] bArr, String str) {
            this.f6854a = bArr;
            this.f6855b = str;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m7832a() {
            return this.f6854a;
        }

        /* JADX INFO: renamed from: b */
        public String m7833b() {
            return this.f6855b;
        }
    }

    /* JADX INFO: renamed from: a */
    Map<String, String> mo7815a(byte[] bArr);

    /* JADX INFO: renamed from: b */
    d mo7816b();

    /* JADX INFO: renamed from: c */
    byte[] mo7817c() throws MediaDrmException;

    /* JADX INFO: renamed from: d */
    void mo7818d(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: e */
    void mo7819e(byte[] bArr) throws DeniedByServerException;

    /* JADX INFO: renamed from: f */
    int mo7820f();

    /* JADX INFO: renamed from: g */
    InterfaceC19648b mo7821g(byte[] bArr) throws MediaCryptoException;

    /* JADX INFO: renamed from: h */
    boolean mo7822h(byte[] bArr, String str);

    /* JADX INFO: renamed from: i */
    void mo7823i(byte[] bArr);

    /* JADX INFO: renamed from: j */
    byte[] mo7824j(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    /* JADX INFO: renamed from: k */
    a mo7825k(byte[] bArr, List<DrmInitData.SchemeData> list, int i10, HashMap<String, String> map) throws NotProvisionedException;

    /* JADX INFO: renamed from: l */
    void mo7826l(b bVar);

    /* JADX INFO: renamed from: m */
    default void mo7827m(byte[] bArr, C20942a4 c20942a4) {
    }

    void release();
}
