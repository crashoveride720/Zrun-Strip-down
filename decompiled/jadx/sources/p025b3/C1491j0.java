package p025b3;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p345g4.C13842p;
import p567q2.C17562h;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p771z2.C20942a4;

/* JADX INFO: renamed from: b3.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1491j0 implements InterfaceC1473a0 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1473a0.c f6942d = new InterfaceC1473a0.c() { // from class: b3.d0
        @Override // p025b3.InterfaceC1473a0.c
        /* JADX INFO: renamed from: a */
        public final InterfaceC1473a0 mo7831a(UUID uuid) {
            return C1491j0.m7927n(uuid);
        }
    };

    /* JADX INFO: renamed from: a */
    public final UUID f6943a;

    /* JADX INFO: renamed from: b */
    public final MediaDrm f6944b;

    /* JADX INFO: renamed from: c */
    public int f6945c;

    /* JADX INFO: renamed from: b3.j0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m7941a(MediaDrm mediaDrm, String str, int i10) {
            return mediaDrm.requiresSecureDecoder(str, i10);
        }

        /* JADX INFO: renamed from: b */
        public static void m7942b(MediaDrm mediaDrm, byte[] bArr, C20942a4 c20942a4) {
            LogSessionId logSessionIdM98145a = c20942a4.m98145a();
            if (logSessionIdM98145a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            C1485g0.m7877a(C18598a.m90016e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdM98145a);
        }
    }

    public C1491j0(UUID uuid) throws UnsupportedSchemeException {
        C18598a.m90016e(uuid);
        C18598a.m90013b(!C17562h.f89472b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f6943a = uuid;
        MediaDrm mediaDrm = new MediaDrm(m7933u(uuid));
        this.f6944b = mediaDrm;
        this.f6945c = 1;
        if (C17562h.f89474d.equals(uuid) && m7925B()) {
            m7935x(mediaDrm);
        }
    }

    /* JADX INFO: renamed from: B */
    public static boolean m7925B() {
        return "ASUS_Z00AD".equals(Build.MODEL);
    }

    /* JADX INFO: renamed from: C */
    public static C1491j0 m7926C(UUID uuid) throws C1501o0 {
        try {
            return new C1491j0(uuid);
        } catch (UnsupportedSchemeException e10) {
            throw new C1501o0(1, e10);
        } catch (Exception e11) {
            throw new C1501o0(2, e11);
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ InterfaceC1473a0 m7927n(UUID uuid) {
        try {
            return m7926C(uuid);
        } catch (C1501o0 unused) {
            C18642w.m90339d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new C1512y();
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m7928o(C1491j0 c1491j0, InterfaceC1473a0.b bVar, MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
        c1491j0.getClass();
        bVar.mo7830a(c1491j0, bArr, i10, i11, bArr2);
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m7929p(byte[] bArr) {
        C18615i0 c18615i0 = new C18615i0(bArr);
        int iM90136y = c18615i0.m90136y();
        short sM90085A = c18615i0.m90085A();
        short sM90085A2 = c18615i0.m90085A();
        if (sM90085A != 1 || sM90085A2 != 1) {
            C18642w.m90342g("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sM90085A3 = c18615i0.m90085A();
        Charset charset = StandardCharsets.UTF_16LE;
        String strM90094J = c18615i0.m90094J(sM90085A3, charset);
        if (strM90094J.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strM90094J.indexOf("</DATA>");
        if (iIndexOf == -1) {
            C18642w.m90344i("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strM90094J.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM90094J.substring(iIndexOf);
        int i10 = iM90136y + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.putShort(sM90085A);
        byteBufferAllocate.putShort(sM90085A2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: r */
    public static byte[] m7930r(UUID uuid, byte[] bArr) {
        return C17562h.f89473c.equals(uuid) ? C1472a.m7811a(bArr) : bArr;
    }

    /* JADX INFO: renamed from: s */
    public static byte[] m7931s(UUID uuid, byte[] bArr) {
        byte[] bArrM73516e;
        C13842p.a aVarM73515d;
        UUID uuid2 = C17562h.f89475e;
        if (uuid2.equals(uuid)) {
            byte[] bArrM73516e2 = C13842p.m73516e(bArr, uuid);
            if (bArrM73516e2 != null) {
                bArr = bArrM73516e2;
            }
            bArr = C13842p.m73512a(uuid2, m7929p(bArr));
        }
        if (m7934v(uuid) && (aVarM73515d = C13842p.m73515d(bArr)) != null) {
            bArr = C13842p.m73513b(C17562h.f89472b, aVarM73515d.f76975d, aVarM73515d.f76974c);
        }
        if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if (("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) && (bArrM73516e = C13842p.m73516e(bArr, uuid)) != null) {
                return bArrM73516e;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: t */
    public static String m7932t(UUID uuid, String str) {
        return str;
    }

    /* JADX INFO: renamed from: u */
    public static UUID m7933u(UUID uuid) {
        return m7934v(uuid) ? C17562h.f89472b : uuid;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m7934v(UUID uuid) {
        return Build.VERSION.SDK_INT < 27 && Objects.equals(uuid, C17562h.f89473c);
    }

    /* JADX INFO: renamed from: x */
    public static void m7935x(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* JADX INFO: renamed from: z */
    public static DrmInitData.SchemeData m7936z(UUID uuid, List<DrmInitData.SchemeData> list) {
        if (!C17562h.f89474d.equals(uuid)) {
            return list.get(0);
        }
        if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = list.get(0);
            int i10 = 0;
            int length = 0;
            while (true) {
                if (i10 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i11 = 0;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        byte[] bArr2 = (byte[]) C18598a.m90016e(list.get(i12).data);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i11, length2);
                        i11 += length2;
                    }
                    return schemeData.copyWithData(bArr);
                }
                DrmInitData.SchemeData schemeData2 = list.get(i10);
                byte[] bArr3 = (byte[]) C18598a.m90016e(schemeData2.data);
                if (!Objects.equals(schemeData2.mimeType, schemeData.mimeType) || !Objects.equals(schemeData2.licenseServerUrl, schemeData.licenseServerUrl) || !C13842p.m73514c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i10++;
            }
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            DrmInitData.SchemeData schemeData3 = list.get(i13);
            if (C13842p.m73518g((byte[]) C18598a.m90016e(schemeData3.data)) == 1) {
                return schemeData3;
            }
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m7937A() {
        if (!this.f6943a.equals(C17562h.f89474d)) {
            return this.f6943a.equals(C17562h.f89473c);
        }
        String strM7940y = m7940y("version");
        return (strM7940y.startsWith("v5.") || strM7940y.startsWith("14.") || strM7940y.startsWith("15.") || strM7940y.startsWith("16.0")) ? false : true;
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo7815a(byte[] bArr) {
        return this.f6944b.queryKeyStatus(bArr);
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: b */
    public InterfaceC1473a0.d mo7816b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f6944b.getProvisionRequest();
        return new InterfaceC1473a0.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: c */
    public byte[] mo7817c() throws MediaDrmException {
        return this.f6944b.openSession();
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: d */
    public void mo7818d(byte[] bArr, byte[] bArr2) {
        this.f6944b.restoreKeys(bArr, bArr2);
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: e */
    public void mo7819e(byte[] bArr) throws DeniedByServerException {
        this.f6944b.provideProvisionResponse(bArr);
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: f */
    public int mo7820f() {
        return 2;
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: h */
    public boolean mo7822h(byte[] bArr, String str) throws Throwable {
        if (Build.VERSION.SDK_INT >= 31 && m7937A()) {
            MediaDrm mediaDrm = this.f6944b;
            return a.m7941a(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
        }
        MediaCrypto mediaCrypto = null;
        try {
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(m7933u(this.f6943a), bArr);
                try {
                    boolean zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                    return zRequiresSecureDecoderComponent;
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    boolean z10 = !this.f6943a.equals(C17562h.f89473c);
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    return z10;
                } catch (Throwable th2) {
                    th = th2;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (MediaCryptoException unused2) {
        }
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: i */
    public void mo7823i(byte[] bArr) {
        this.f6944b.closeSession(bArr);
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: j */
    public byte[] mo7824j(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (C17562h.f89473c.equals(this.f6943a)) {
            bArr2 = C1472a.m7812b(bArr2);
        }
        return this.f6944b.provideKeyResponse(bArr, bArr2);
    }

    @Override // p025b3.InterfaceC1473a0
    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: k */
    public InterfaceC1473a0.a mo7825k(byte[] bArr, List<DrmInitData.SchemeData> list, int i10, HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataM7936z;
        byte[] bArrM7931s;
        String strM7932t;
        if (list != null) {
            schemeDataM7936z = m7936z(this.f6943a, list);
            bArrM7931s = m7931s(this.f6943a, (byte[]) C18598a.m90016e(schemeDataM7936z.data));
            strM7932t = m7932t(this.f6943a, schemeDataM7936z.mimeType);
        } else {
            schemeDataM7936z = null;
            bArrM7931s = null;
            strM7932t = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f6944b.getKeyRequest(bArr, bArrM7931s, strM7932t, i10, map);
        byte[] bArrM7930r = m7930r(this.f6943a, keyRequest.getData());
        String strM7938q = m7938q(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strM7938q) && schemeDataM7936z != null && !TextUtils.isEmpty(schemeDataM7936z.licenseServerUrl)) {
            strM7938q = schemeDataM7936z.licenseServerUrl;
        }
        return new InterfaceC1473a0.a(bArrM7930r, strM7938q, keyRequest.getRequestType());
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: l */
    public void mo7826l(final InterfaceC1473a0.b bVar) {
        this.f6944b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: b3.e0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                C1491j0.m7928o(this.f6862a, bVar, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: m */
    public void mo7827m(byte[] bArr, C20942a4 c20942a4) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                a.m7942b(this.f6944b, bArr, c20942a4);
            } catch (UnsupportedOperationException unused) {
                C18642w.m90344i("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final String m7938q(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(str)) {
            String strM7940y = m7940y("version");
            if (Objects.equals(strM7940y, "1.2") || Objects.equals(strM7940y, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    @Override // p025b3.InterfaceC1473a0
    public synchronized void release() {
        int i10 = this.f6945c - 1;
        this.f6945c = i10;
        if (i10 == 0) {
            this.f6944b.release();
        }
    }

    @Override // p025b3.InterfaceC1473a0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public C1475b0 mo7821g(byte[] bArr) throws MediaCryptoException {
        return new C1475b0(m7933u(this.f6943a), bArr);
    }

    /* JADX INFO: renamed from: y */
    public String m7940y(String str) {
        return this.f6944b.getPropertyString(str);
    }
}
