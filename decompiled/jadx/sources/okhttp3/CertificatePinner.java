package okhttp3;

import com.baidu.p055ar.C2968b0;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.tls.CertificateChainCleaner;
import p490n6.C16412h0;
import p614rp.C18230i0;
import p614rp.C18241o;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p765yn.C20771a0;
import p765yn.C20796n;
import p765yn.C20803r;
import p765yn.C20804s;

/* JADX INFO: loaded from: classes5.dex */
public final class CertificatePinner {
    public static final Companion Companion = new Companion(null);
    public static final CertificatePinner DEFAULT = new Builder().build();
    private final CertificateChainCleaner certificateChainCleaner;
    private final Set<Pin> pins;

    public static final class Builder {
        private final List<Pin> pins = new ArrayList();

        public final Builder add(String str, String... strArr) {
            str.getClass();
            strArr.getClass();
            for (String str2 : strArr) {
                this.pins.add(new Pin(str, str2));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final CertificatePinner build() {
            return new CertificatePinner(C20771a0.m97519H0(this.pins), null, 2, 0 == true ? 1 : 0);
        }

        public final List<Pin> getPins() {
            return this.pins;
        }
    }

    public static final class Pin {
        private final C18241o hash;
        private final String hashAlgorithm;
        private final String pattern;

        /* JADX WARN: Code duplicated, block: B:16:0x004a  */
        /* JADX WARN: Code duplicated, block: B:18:0x0056  */
        /* JADX WARN: Code duplicated, block: B:20:0x0067  */
        /* JADX WARN: Code duplicated, block: B:22:0x006a  */
        /* JADX WARN: Code duplicated, block: B:24:0x0073  */
        /* JADX WARN: Code duplicated, block: B:26:0x007b  */
        /* JADX WARN: Code duplicated, block: B:28:0x008c  */
        /* JADX WARN: Code duplicated, block: B:30:0x008f  */
        /* JADX WARN: Code duplicated, block: B:32:0x0098  */
        /* JADX WARN: Code duplicated, block: B:34:0x009f  */
        public Pin(String str, String str2) {
            String str3;
            String canonicalHost;
            C18241o c18241oM88745a;
            C18241o c18241oM88745a2;
            str.getClass();
            str2.getClass();
            if (C19606c0.m93828U(str, "*.", false, 2, null)) {
                str3 = str;
                if (C19614g0.m93919m0(str3, "*", 1, false, 4, null) != -1) {
                }
                canonicalHost = HostnamesKt.toCanonicalHost(str3);
                if (canonicalHost != null) {
                    C2968b0.m13077a("Invalid pattern: ", str3);
                    throw null;
                }
                this.pattern = canonicalHost;
                if (C19606c0.m93828U(str2, "sha1/", false, 2, null)) {
                    this.hashAlgorithm = "sha1";
                    c18241oM88745a2 = C18241o.f93358d.m88745a(str2.substring(5));
                    if (c18241oM88745a2 != null) {
                        this.hash = c18241oM88745a2;
                        return;
                    } else {
                        C16412h0.m82600a("Invalid pin hash: ".concat(str2));
                        throw null;
                    }
                }
                if (C19606c0.m93828U(str2, "sha256/", false, 2, null)) {
                    C2968b0.m13077a("pins must start with 'sha256/' or 'sha1/': ", str2);
                    throw null;
                }
                this.hashAlgorithm = "sha256";
                c18241oM88745a = C18241o.f93358d.m88745a(str2.substring(7));
                if (c18241oM88745a != null) {
                    this.hash = c18241oM88745a;
                } else {
                    C16412h0.m82600a("Invalid pin hash: ".concat(str2));
                    throw null;
                }
            }
            str3 = str;
            if ((!C19606c0.m93828U(str3, "**.", false, 2, null) || C19614g0.m93919m0(str3, "*", 2, false, 4, null) != -1) && C19614g0.m93919m0(str3, "*", 0, false, 6, null) != -1) {
                C18230i0.m88597a("Unexpected pattern: ", str3);
                throw null;
            }
            canonicalHost = HostnamesKt.toCanonicalHost(str3);
            if (canonicalHost != null) {
                C2968b0.m13077a("Invalid pattern: ", str3);
                throw null;
            }
            this.pattern = canonicalHost;
            if (C19606c0.m93828U(str2, "sha1/", false, 2, null)) {
                this.hashAlgorithm = "sha1";
                c18241oM88745a2 = C18241o.f93358d.m88745a(str2.substring(5));
                if (c18241oM88745a2 != null) {
                    this.hash = c18241oM88745a2;
                    return;
                } else {
                    C16412h0.m82600a("Invalid pin hash: ".concat(str2));
                    throw null;
                }
            }
            if (C19606c0.m93828U(str2, "sha256/", false, 2, null)) {
                C2968b0.m13077a("pins must start with 'sha256/' or 'sha1/': ", str2);
                throw null;
            }
            this.hashAlgorithm = "sha256";
            c18241oM88745a = C18241o.f93358d.m88745a(str2.substring(7));
            if (c18241oM88745a != null) {
                this.hash = c18241oM88745a;
            } else {
                C16412h0.m82600a("Invalid pin hash: ".concat(str2));
                throw null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) obj;
            return C15526s.m79938b(this.pattern, pin.pattern) && C15526s.m79938b(this.hashAlgorithm, pin.hashAlgorithm) && C15526s.m79938b(this.hash, pin.hash);
        }

        public final C18241o getHash() {
            return this.hash;
        }

        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }

        public final String getPattern() {
            return this.pattern;
        }

        public int hashCode() {
            return (((this.pattern.hashCode() * 31) + this.hashAlgorithm.hashCode()) * 31) + this.hash.hashCode();
        }

        public final boolean matchesCertificate(X509Certificate x509Certificate) {
            x509Certificate.getClass();
            String str = this.hashAlgorithm;
            if (C15526s.m79938b(str, "sha256")) {
                return C15526s.m79938b(this.hash, CertificatePinner.Companion.sha256Hash(x509Certificate));
            }
            if (C15526s.m79938b(str, "sha1")) {
                return C15526s.m79938b(this.hash, CertificatePinner.Companion.sha1Hash(x509Certificate));
            }
            return false;
        }

        public final boolean matchesHostname(String str) {
            str.getClass();
            boolean zM93828U = C19606c0.m93828U(this.pattern, "**.", false, 2, null);
            String str2 = this.pattern;
            if (zM93828U) {
                int length = str2.length() - 3;
                int length2 = str.length() - length;
                return C19606c0.m93819L(str, str.length() - length, this.pattern, 3, length, false, 16, null) && (length2 == 0 || str.charAt(length2 - 1) == '.');
            }
            boolean zM93828U2 = C19606c0.m93828U(str2, "*.", false, 2, null);
            String str3 = this.pattern;
            if (!zM93828U2) {
                return C15526s.m79938b(str, str3);
            }
            int length3 = str3.length() - 1;
            return C19606c0.m93819L(str, str.length() - length3, this.pattern, 1, length3, false, 16, null) && C19614g0.m93927r0(str, '.', (str.length() - length3) + (-1), false, 4, null) == -1;
        }

        public String toString() {
            return this.hashAlgorithm + '/' + this.hash.mo88726a();
        }
    }

    /* JADX INFO: renamed from: okhttp3.CertificatePinner$check$1 */
    public static final class C168751 extends AbstractC15528u implements InterfaceC16556a<List<? extends X509Certificate>> {
        final /* synthetic */ String $hostname;
        final /* synthetic */ List<Certificate> $peerCertificates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C168751(List<? extends Certificate> list, String str) {
            super(0);
            this.$peerCertificates = list;
            this.$hostname = str;
        }

        @Override // no.InterfaceC16556a
        public final List<? extends X509Certificate> invoke() {
            List<Certificate> listClean;
            CertificateChainCleaner certificateChainCleaner$okhttp = CertificatePinner.this.getCertificateChainCleaner$okhttp();
            if (certificateChainCleaner$okhttp == null || (listClean = certificateChainCleaner$okhttp.clean(this.$peerCertificates, this.$hostname)) == null) {
                listClean = this.$peerCertificates;
            }
            List<Certificate> list = listClean;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
            for (Certificate certificate : list) {
                certificate.getClass();
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public CertificatePinner(Set<Pin> set, CertificateChainCleaner certificateChainCleaner) {
        set.getClass();
        this.pins = set;
        this.certificateChainCleaner = certificateChainCleaner;
    }

    public static final String pin(Certificate certificate) {
        return Companion.pin(certificate);
    }

    public static final C18241o sha1Hash(X509Certificate x509Certificate) {
        return Companion.sha1Hash(x509Certificate);
    }

    public static final C18241o sha256Hash(X509Certificate x509Certificate) {
        return Companion.sha256Hash(x509Certificate);
    }

    public final void check(String str, List<? extends Certificate> list) throws SSLPeerUnverifiedException {
        str.getClass();
        list.getClass();
        check$okhttp(str, new C168751(list, str));
    }

    public final void check$okhttp(String str, InterfaceC16556a<? extends List<? extends X509Certificate>> interfaceC16556a) throws SSLPeerUnverifiedException {
        str.getClass();
        interfaceC16556a.getClass();
        List<Pin> listFindMatchingPins = findMatchingPins(str);
        if (listFindMatchingPins.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> listInvoke = interfaceC16556a.invoke();
        for (X509Certificate x509Certificate : listInvoke) {
            C18241o c18241oSha256Hash = null;
            C18241o c18241oSha1Hash = null;
            for (Pin pin : listFindMatchingPins) {
                String hashAlgorithm = pin.getHashAlgorithm();
                if (C15526s.m79938b(hashAlgorithm, "sha256")) {
                    if (c18241oSha256Hash == null) {
                        c18241oSha256Hash = Companion.sha256Hash(x509Certificate);
                    }
                    if (C15526s.m79938b(pin.getHash(), c18241oSha256Hash)) {
                        return;
                    }
                } else {
                    if (!C15526s.m79938b(hashAlgorithm, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + pin.getHashAlgorithm());
                    }
                    if (c18241oSha1Hash == null) {
                        c18241oSha1Hash = Companion.sha1Hash(x509Certificate);
                    }
                    if (C15526s.m79938b(pin.getHash(), c18241oSha1Hash)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : listInvoke) {
            sb2.append("\n    ");
            sb2.append(Companion.pin(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(str);
        sb2.append(SystemInfoUtil.COLON);
        for (Pin pin2 : listFindMatchingPins) {
            sb2.append("\n    ");
            sb2.append(pin2);
        }
        throw new SSLPeerUnverifiedException(sb2.toString());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CertificatePinner)) {
            return false;
        }
        CertificatePinner certificatePinner = (CertificatePinner) obj;
        return C15526s.m79938b(certificatePinner.pins, this.pins) && C15526s.m79938b(certificatePinner.certificateChainCleaner, this.certificateChainCleaner);
    }

    public final List<Pin> findMatchingPins(String str) {
        str.getClass();
        Set<Pin> set = this.pins;
        List<Pin> listM97725l = C20803r.m97725l();
        for (Object obj : set) {
            if (((Pin) obj).matchesHostname(str)) {
                if (listM97725l.isEmpty()) {
                    listM97725l = new ArrayList<>();
                }
                C15520o0.m79914c(listM97725l).add(obj);
            }
        }
        return listM97725l;
    }

    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    public final Set<Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        int iHashCode = (1517 + this.pins.hashCode()) * 41;
        CertificateChainCleaner certificateChainCleaner = this.certificateChainCleaner;
        return iHashCode + (certificateChainCleaner != null ? certificateChainCleaner.hashCode() : 0);
    }

    public final CertificatePinner withCertificateChainCleaner$okhttp(CertificateChainCleaner certificateChainCleaner) {
        certificateChainCleaner.getClass();
        return C15526s.m79938b(this.certificateChainCleaner, certificateChainCleaner) ? this : new CertificatePinner(this.pins, certificateChainCleaner);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final String pin(Certificate certificate) {
            certificate.getClass();
            if (!(certificate instanceof X509Certificate)) {
                C16412h0.m82600a("Certificate pinning requires X509 certificates");
                return null;
            }
            return "sha256/" + sha256Hash((X509Certificate) certificate).mo88726a();
        }

        public final C18241o sha1Hash(X509Certificate x509Certificate) {
            x509Certificate.getClass();
            C18241o.a aVar = C18241o.f93358d;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            encoded.getClass();
            return C18241o.a.m88744f(aVar, encoded, 0, 0, 3, null).m88717D();
        }

        public final C18241o sha256Hash(X509Certificate x509Certificate) {
            x509Certificate.getClass();
            C18241o.a aVar = C18241o.f93358d;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            encoded.getClass();
            return C18241o.a.m88744f(aVar, encoded, 0, 0, 3, null).m88718E();
        }

        private Companion() {
        }
    }

    public /* synthetic */ CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner, int i10, C15509j c15509j) {
        this(set, (i10 & 2) != 0 ? null : certificateChainCleaner);
    }

    public final void check(String str, Certificate... certificateArr) throws SSLPeerUnverifiedException {
        str.getClass();
        certificateArr.getClass();
        check(str, C20796n.m97695k0(certificateArr));
    }
}
