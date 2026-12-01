package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import com.google.android.exoplayer2.drm.C8545k;
import com.google.android.exoplayer2.drm.InterfaceC8544j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p025b3.C1485g0;
import p330fc.C13649l;
import p416jg.C14882e;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p640tb.C18795j;
import p655ub.C19027o1;
import p727xb.C20108a;
import p727xb.C20125r;
import p727xb.C20131x;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C8545k implements InterfaceC8544j {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC8544j.c f41857d = new InterfaceC8544j.c() { // from class: xb.s
        @Override // com.google.android.exoplayer2.drm.InterfaceC8544j.c
        /* JADX INFO: renamed from: a */
        public final InterfaceC8544j mo45202a(UUID uuid) {
            return C8545k.m45205n(uuid);
        }
    };

    /* JADX INFO: renamed from: a */
    public final UUID f41858a;

    /* JADX INFO: renamed from: b */
    public final MediaDrm f41859b;

    /* JADX INFO: renamed from: c */
    public int f41860c;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.k$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m45218a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        /* JADX INFO: renamed from: b */
        public static void m45219b(MediaDrm mediaDrm, byte[] bArr, C19027o1 c19027o1) {
            LogSessionId logSessionIdM92395a = c19027o1.m92395a();
            if (logSessionIdM92395a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            C1485g0.m7877a(C15678a.m80393e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdM92395a);
        }
    }

    public C8545k(UUID uuid) throws UnsupportedSchemeException {
        C15678a.m80393e(uuid);
        C15678a.m80390b(!C18795j.f95410b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f41858a = uuid;
        MediaDrm mediaDrm = new MediaDrm(m45211t(uuid));
        this.f41859b = mediaDrm;
        this.f41860c = 1;
        if (C18795j.f95412d.equals(uuid) && m45214y()) {
            m45212v(mediaDrm);
        }
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ InterfaceC8544j m45205n(UUID uuid) {
        try {
            return m45215z(uuid);
        } catch (C20131x unused) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 53);
            sb2.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb2.append(strValueOf);
            sb2.append(".");
            C15710s.m80711c("FrameworkMediaDrm", sb2.toString());
            return new C8542h();
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m45206o(C8545k c8545k, InterfaceC8544j.b bVar, MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
        c8545k.getClass();
        bVar.mo45149a(c8545k, bArr, i10, i11, bArr2);
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m45207p(byte[] bArr) {
        C15681b0 c15681b0 = new C15681b0(bArr);
        int iM80452q = c15681b0.m80452q();
        short sM80454s = c15681b0.m80454s();
        short sM80454s2 = c15681b0.m80454s();
        if (sM80454s != 1 || sM80454s2 != 1) {
            C15710s.m80714f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sM80454s3 = c15681b0.m80454s();
        Charset charset = C14882e.f81052e;
        String strM80420B = c15681b0.m80420B(sM80454s3, charset);
        if (strM80420B.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strM80420B.indexOf("</DATA>");
        if (iIndexOf == -1) {
            C15710s.m80717i("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String strSubstring = strM80420B.substring(0, iIndexOf);
        String strSubstring2 = strM80420B.substring(iIndexOf);
        StringBuilder sb2 = new StringBuilder(strSubstring.length() + 26 + strSubstring2.length());
        sb2.append(strSubstring);
        sb2.append("<LA_URL>https://x</LA_URL>");
        sb2.append(strSubstring2);
        String string = sb2.toString();
        int i10 = iM80452q + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.putShort(sM80454s);
        byteBufferAllocate.putShort(sM80454s2);
        byteBufferAllocate.putShort((short) (string.length() * 2));
        byteBufferAllocate.put(string.getBytes(charset));
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: q */
    public static byte[] m45208q(UUID uuid, byte[] bArr) {
        return C18795j.f95411c.equals(uuid) ? C20108a.m95330a(bArr) : bArr;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    /* JADX INFO: renamed from: r */
    public static byte[] m45209r(UUID uuid, byte[] bArr) {
        byte[] bArrM72847e;
        UUID uuid2 = C18795j.f95413e;
        if (uuid2.equals(uuid)) {
            byte[] bArrM72847e2 = C13649l.m72847e(bArr, uuid);
            if (bArrM72847e2 != null) {
                bArr = bArrM72847e2;
            }
            bArr = C13649l.m72843a(uuid2, m45207p(bArr));
        }
        if (C15703m0.f83822a < 23 && C18795j.f95412d.equals(uuid)) {
            bArrM72847e = C13649l.m72847e(bArr, uuid);
            if (bArrM72847e != null) {
                return bArrM72847e;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(C15703m0.f83824c)) {
            String str = C15703m0.f83825d;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrM72847e = C13649l.m72847e(bArr, uuid);
                if (bArrM72847e != null) {
                    return bArrM72847e;
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: s */
    public static String m45210s(UUID uuid, String str) {
        return (C15703m0.f83822a < 26 && C18795j.f95411c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    /* JADX INFO: renamed from: t */
    public static UUID m45211t(UUID uuid) {
        return (C15703m0.f83822a >= 27 || !C18795j.f95411c.equals(uuid)) ? uuid : C18795j.f95410b;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: v */
    public static void m45212v(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* JADX INFO: renamed from: x */
    public static DrmInitData.SchemeData m45213x(UUID uuid, List<DrmInitData.SchemeData> list) {
        if (!C18795j.f95412d.equals(uuid)) {
            return list.get(0);
        }
        if (C15703m0.f83822a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = list.get(0);
            int i10 = 0;
            int length = 0;
            while (true) {
                if (i10 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i11 = 0;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        byte[] bArr2 = (byte[]) C15678a.m80393e(list.get(i12).data);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i11, length2);
                        i11 += length2;
                    }
                    return schemeData.copyWithData(bArr);
                }
                DrmInitData.SchemeData schemeData2 = list.get(i10);
                byte[] bArr3 = (byte[]) C15678a.m80393e(schemeData2.data);
                if (!C15703m0.m80620c(schemeData2.mimeType, schemeData.mimeType) || !C15703m0.m80620c(schemeData2.licenseServerUrl, schemeData.licenseServerUrl) || !C13649l.m72845c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i10++;
            }
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            DrmInitData.SchemeData schemeData3 = list.get(i13);
            int iM72849g = C13649l.m72849g((byte[]) C15678a.m80393e(schemeData3.data));
            int i14 = C15703m0.f83822a;
            if ((i14 < 23 && iM72849g == 0) || (i14 >= 23 && iM72849g == 1)) {
                return schemeData3;
            }
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m45214y() {
        return "ASUS_Z00AD".equals(C15703m0.f83825d);
    }

    /* JADX INFO: renamed from: z */
    public static C8545k m45215z(UUID uuid) throws C20131x {
        try {
            return new C8545k(uuid);
        } catch (UnsupportedSchemeException e10) {
            throw new C20131x(1, e10);
        } catch (Exception e11) {
            throw new C20131x(2, e11);
        }
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo45187a(byte[] bArr) {
        return this.f41859b.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: b */
    public InterfaceC8544j.d mo45188b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f41859b.getProvisionRequest();
        return new InterfaceC8544j.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: c */
    public byte[] mo45189c() throws MediaDrmException {
        return this.f41859b.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: d */
    public void mo45190d(byte[] bArr, byte[] bArr2) {
        this.f41859b.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: e */
    public void mo45191e(byte[] bArr) throws DeniedByServerException {
        this.f41859b.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: f */
    public int mo45192f() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: h */
    public boolean mo45194h(byte[] bArr, String str) {
        if (C15703m0.f83822a >= 31) {
            return a.m45218a(this.f41859b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f41858a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: i */
    public void mo45195i(byte[] bArr) {
        this.f41859b.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: j */
    public byte[] mo45196j(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (C18795j.f95411c.equals(this.f41858a)) {
            bArr2 = C20108a.m95331b(bArr2);
        }
        return this.f41859b.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: k */
    public InterfaceC8544j.a mo45197k(byte[] bArr, List<DrmInitData.SchemeData> list, int i10, HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataM45213x;
        byte[] bArrM45209r;
        String strM45210s;
        if (list != null) {
            schemeDataM45213x = m45213x(this.f41858a, list);
            bArrM45209r = m45209r(this.f41858a, (byte[]) C15678a.m80393e(schemeDataM45213x.data));
            strM45210s = m45210s(this.f41858a, schemeDataM45213x.mimeType);
        } else {
            schemeDataM45213x = null;
            bArrM45209r = null;
            strM45210s = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f41859b.getKeyRequest(bArr, bArrM45209r, strM45210s, i10, map);
        byte[] bArrM45208q = m45208q(this.f41858a, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && schemeDataM45213x != null && !TextUtils.isEmpty(schemeDataM45213x.licenseServerUrl)) {
            defaultUrl = schemeDataM45213x.licenseServerUrl;
        }
        return new InterfaceC8544j.a(bArrM45208q, defaultUrl, C15703m0.f83822a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: l */
    public void mo45198l(final InterfaceC8544j.b bVar) {
        this.f41859b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: xb.t
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                C8545k.m45206o(this.f99744a, bVar, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: m */
    public void mo45199m(byte[] bArr, C19027o1 c19027o1) {
        if (C15703m0.f83822a >= 31) {
            a.m45219b(this.f41859b, bArr, c19027o1);
        }
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    public synchronized void release() {
        int i10 = this.f41860c - 1;
        this.f41860c = i10;
        if (i10 == 0) {
            this.f41859b.release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public C20125r mo45193g(byte[] bArr) throws MediaCryptoException {
        return new C20125r(m45211t(this.f41858a), bArr, C15703m0.f83822a < 21 && C18795j.f95412d.equals(this.f41858a) && "L3".equals(m45217w("securityLevel")));
    }

    /* JADX INFO: renamed from: w */
    public String m45217w(String str) {
        return this.f41859b.getPropertyString(str);
    }
}
