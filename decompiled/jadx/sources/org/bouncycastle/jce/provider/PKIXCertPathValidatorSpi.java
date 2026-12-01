package org.bouncycastle.jce.provider;

import com.baidu.p057b.p060c.p061a.C3554l;
import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.TBSCertificate;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.interfaces.BCX509Certificate;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.x509.C17361b;
import org.bouncycastle.x509.ExtendedPKIXParameters;

/* JADX INFO: loaded from: classes5.dex */
public class PKIXCertPathValidatorSpi extends CertPathValidatorSpi {
    private final JcaJceHelper helper;
    private final boolean isForCRLCheck;

    public PKIXCertPathValidatorSpi(boolean z10) {
        this.helper = new BCJcaJceHelper();
        this.isForCRLCheck = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void checkCertificate(X509Certificate x509Certificate) throws AnnotatedException {
        if (!(x509Certificate instanceof BCX509Certificate)) {
            try {
                TBSCertificate.getInstance(x509Certificate.getTBSCertificate());
                return;
            } catch (IllegalArgumentException e10) {
                throw new AnnotatedException(e10.getMessage());
            } catch (CertificateEncodingException e11) {
                C17361b.m84814a("unable to process TBSCertificate", e11);
                return;
            }
        }
        try {
            if (((BCX509Certificate) x509Certificate).getTBSCertificateNative() != null) {
                return;
            }
            e = null;
            C17361b.m84814a("unable to process TBSCertificate", e);
        } catch (RuntimeException e12) {
            e = e12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v6, types: [org.bouncycastle.asn1.x509.AlgorithmIdentifier] */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [boolean] */
    @Override // java.security.cert.CertPathValidatorSpi
    public CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
        PKIXExtendedParameters baseParameters;
        String str;
        X500Name ca2;
        PublicKey cAPublicKey;
        TrustAnchor trustAnchor;
        ProvCrlRevocationChecker provCrlRevocationChecker;
        HashSet hashSet;
        int i10;
        List list;
        int iPrepareNextCertI1;
        int iPrepareNextCertI2;
        int iPrepareNextCertM;
        HashSet hashSet2;
        X500Name subjectPrincipal;
        if (certPathParameters instanceof PKIXParameters) {
            PKIXExtendedParameters.Builder builder = new PKIXExtendedParameters.Builder((PKIXParameters) certPathParameters);
            if (certPathParameters instanceof ExtendedPKIXParameters) {
                ExtendedPKIXParameters extendedPKIXParameters = (ExtendedPKIXParameters) certPathParameters;
                builder.setUseDeltasEnabled(extendedPKIXParameters.isUseDeltasEnabled());
                builder.setValidityModel(extendedPKIXParameters.getValidityModel());
            }
            baseParameters = builder.build();
        } else if (certPathParameters instanceof PKIXExtendedBuilderParameters) {
            baseParameters = ((PKIXExtendedBuilderParameters) certPathParameters).getBaseParameters();
        } else {
            if (!(certPathParameters instanceof PKIXExtendedParameters)) {
                throw new InvalidAlgorithmParameterException("Parameters must be a " + PKIXParameters.class.getName() + " instance.");
            }
            baseParameters = (PKIXExtendedParameters) certPathParameters;
        }
        if (baseParameters.getTrustAnchors() == null) {
            C3554l.m15398a("trustAnchors is null, this is not allowed for certification path validation.");
            return null;
        }
        List<? extends Certificate> certificates = certPath.getCertificates();
        int size = certificates.size();
        ?? algorithmIdentifier = -1;
        ?? r10 = -1;
        if (certificates.isEmpty()) {
            throw new CertPathValidatorException("Certification path is empty.", null, certPath, -1);
        }
        Date validityDate = CertPathValidatorUtilities.getValidityDate(baseParameters, new Date());
        Set initialPolicies = baseParameters.getInitialPolicies();
        int i11 = 1;
        try {
            TrustAnchor trustAnchorFindTrustAnchor = CertPathValidatorUtilities.findTrustAnchor((X509Certificate) certificates.get(certificates.size() - 1), baseParameters.getTrustAnchors(), baseParameters.getSigProvider());
            if (trustAnchorFindTrustAnchor != null) {
                checkCertificate(trustAnchorFindTrustAnchor.getTrustedCert());
                PKIXExtendedParameters pKIXExtendedParametersBuild = new PKIXExtendedParameters.Builder(baseParameters).setTrustAnchor(trustAnchorFindTrustAnchor).build();
                int i12 = size + 1;
                ArrayList[] arrayListArr = new ArrayList[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    arrayListArr[i13] = new ArrayList();
                }
                HashSet hashSet3 = new HashSet();
                hashSet3.add(RFC3280CertPathUtilities.ANY_POLICY);
                PKIXPolicyNode pKIXPolicyNode = new PKIXPolicyNode(new ArrayList(), 0, hashSet3, null, new HashSet(), RFC3280CertPathUtilities.ANY_POLICY, false);
                arrayListArr[0].add(pKIXPolicyNode);
                PKIXNameConstraintValidator pKIXNameConstraintValidator = new PKIXNameConstraintValidator();
                HashSet hashSet4 = new HashSet();
                int i14 = pKIXExtendedParametersBuild.isExplicitPolicyRequired() ? 0 : i12;
                int i15 = pKIXExtendedParametersBuild.isAnyPolicyInhibited() ? 0 : i12;
                if (pKIXExtendedParametersBuild.isPolicyMappingInhibited()) {
                    i12 = 0;
                }
                X509Certificate trustedCert = trustAnchorFindTrustAnchor.getTrustedCert();
                try {
                    if (trustedCert != null) {
                        ca2 = PrincipalUtils.getSubjectPrincipal(trustedCert);
                        cAPublicKey = trustedCert.getPublicKey();
                    } else {
                        ca2 = PrincipalUtils.getCA(trustAnchorFindTrustAnchor);
                        cAPublicKey = trustAnchorFindTrustAnchor.getCAPublicKey();
                    }
                    try {
                        algorithmIdentifier = CertPathValidatorUtilities.getAlgorithmIdentifier(cAPublicKey);
                        algorithmIdentifier.getAlgorithm();
                        algorithmIdentifier.getParameters();
                        if (pKIXExtendedParametersBuild.getTargetConstraints() != null && !pKIXExtendedParametersBuild.getTargetConstraints().match((Certificate) certificates.get(0))) {
                            C17277d.m84782a("Target certificate in certification path does not match targetConstraints.", null, certPath, 0);
                            return null;
                        }
                        List certPathCheckers = pKIXExtendedParametersBuild.getCertPathCheckers();
                        Iterator it = certPathCheckers.iterator();
                        while (it.hasNext()) {
                            ((PKIXCertPathChecker) it.next()).init(false);
                        }
                        if (pKIXExtendedParametersBuild.isRevocationEnabled()) {
                            provCrlRevocationChecker = new ProvCrlRevocationChecker(this.helper);
                            trustAnchor = trustAnchorFindTrustAnchor;
                        } else {
                            trustAnchor = trustAnchorFindTrustAnchor;
                            provCrlRevocationChecker = null;
                        }
                        int i16 = i12;
                        int size2 = certificates.size() - 1;
                        int i17 = i14;
                        PKIXPolicyNode pKIXPolicyNode2 = pKIXPolicyNode;
                        int i18 = i17;
                        PKIXExtendedParameters pKIXExtendedParameters = pKIXExtendedParametersBuild;
                        X509Certificate x509Certificate = null;
                        int i19 = size;
                        while (size2 >= 0) {
                            int i20 = size - size2;
                            List<? extends Certificate> list2 = certificates;
                            X509Certificate x509Certificate2 = (X509Certificate) certificates.get(size2);
                            ?? r11 = size2 == list2.size() + (-1) ? i11 : 0;
                            try {
                                checkCertificate(x509Certificate2);
                                X509Certificate x509Certificate3 = trustedCert;
                                ArrayList[] arrayListArr2 = arrayListArr;
                                PublicKey publicKey = cAPublicKey;
                                int i21 = i19;
                                int i22 = i18;
                                X500Name x500Name = ca2;
                                List list3 = certPathCheckers;
                                PKIXNameConstraintValidator pKIXNameConstraintValidator2 = pKIXNameConstraintValidator;
                                TrustAnchor trustAnchor2 = trustAnchor;
                                Date date = validityDate;
                                PKIXExtendedParameters pKIXExtendedParameters2 = pKIXExtendedParameters;
                                RFC3280CertPathUtilities.processCertA(certPath, pKIXExtendedParameters2, date, provCrlRevocationChecker, size2, publicKey, r11, x500Name, x509Certificate3);
                                pKIXExtendedParameters = pKIXExtendedParameters2;
                                int i23 = size2;
                                ProvCrlRevocationChecker provCrlRevocationChecker2 = provCrlRevocationChecker;
                                RFC3280CertPathUtilities.processCertBC(certPath, i23, pKIXNameConstraintValidator2, this.isForCRLCheck);
                                HashSet hashSet5 = hashSet4;
                                int iPrepareNextCertJ = i15;
                                PKIXPolicyNode pKIXPolicyNodeProcessCertE = RFC3280CertPathUtilities.processCertE(certPath, i23, RFC3280CertPathUtilities.processCertD(certPath, i23, hashSet5, pKIXPolicyNode2, arrayListArr2, iPrepareNextCertJ, this.isForCRLCheck));
                                RFC3280CertPathUtilities.processCertF(certPath, i23, pKIXPolicyNodeProcessCertE, i22);
                                if (i20 != size) {
                                    try {
                                        if (x509Certificate2 != null) {
                                            hashSet4 = hashSet5;
                                            int i24 = i11;
                                            if (x509Certificate2.getVersion() == i24) {
                                                if (i20 != i24 || !x509Certificate2.equals(trustAnchor2.getTrustedCert())) {
                                                    throw new CertPathValidatorException("Version 1 certificates can't be used as CA ones.", null, certPath, i23);
                                                }
                                            }
                                            i15 = iPrepareNextCertJ;
                                            int i25 = i23 - 1;
                                            arrayListArr = arrayListArr2;
                                            validityDate = date;
                                            provCrlRevocationChecker = provCrlRevocationChecker2;
                                            i18 = i22;
                                            pKIXNameConstraintValidator = pKIXNameConstraintValidator2;
                                            i11 = 1;
                                            size2 = i25;
                                            certPathCheckers = list;
                                            i19 = i10;
                                            x509Certificate = x509Certificate2;
                                            trustAnchor = trustAnchor2;
                                            certificates = list2;
                                        } else {
                                            hashSet4 = hashSet5;
                                        }
                                        PublicKey nextWorkingKey = CertPathValidatorUtilities.getNextWorkingKey(certPath.getCertificates(), i23, this.helper);
                                        AlgorithmIdentifier algorithmIdentifier2 = CertPathValidatorUtilities.getAlgorithmIdentifier(nextWorkingKey);
                                        algorithmIdentifier2.getAlgorithm();
                                        algorithmIdentifier2.getParameters();
                                        cAPublicKey = nextWorkingKey;
                                        list = list3;
                                        trustedCert = x509Certificate2;
                                        ca2 = subjectPrincipal;
                                        i10 = iPrepareNextCertM;
                                        i22 = iPrepareNextCertI1;
                                        i16 = iPrepareNextCertI2;
                                        i15 = iPrepareNextCertJ;
                                        int i26 = i23 - 1;
                                        arrayListArr = arrayListArr2;
                                        validityDate = date;
                                        provCrlRevocationChecker = provCrlRevocationChecker2;
                                        i18 = i22;
                                        pKIXNameConstraintValidator = pKIXNameConstraintValidator2;
                                        i11 = 1;
                                        size2 = i26;
                                        certPathCheckers = list;
                                        i19 = i10;
                                        x509Certificate = x509Certificate2;
                                        trustAnchor = trustAnchor2;
                                        certificates = list2;
                                    } catch (CertPathValidatorException e10) {
                                        throw new CertPathValidatorException("Next working key could not be retrieved.", e10, certPath, i23);
                                    }
                                    RFC3280CertPathUtilities.prepareNextCertA(certPath, i23);
                                    PKIXPolicyNode pKIXPolicyNodePrepareCertB = RFC3280CertPathUtilities.prepareCertB(certPath, i23, arrayListArr2, pKIXPolicyNodeProcessCertE, i16);
                                    RFC3280CertPathUtilities.prepareNextCertG(certPath, i23, pKIXNameConstraintValidator2);
                                    int iPrepareNextCertH1 = RFC3280CertPathUtilities.prepareNextCertH1(certPath, i23, i22);
                                    int iPrepareNextCertH2 = RFC3280CertPathUtilities.prepareNextCertH2(certPath, i23, i16);
                                    int iPrepareNextCertH3 = RFC3280CertPathUtilities.prepareNextCertH3(certPath, i23, iPrepareNextCertJ);
                                    iPrepareNextCertI1 = RFC3280CertPathUtilities.prepareNextCertI1(certPath, i23, iPrepareNextCertH1);
                                    iPrepareNextCertI2 = RFC3280CertPathUtilities.prepareNextCertI2(certPath, i23, iPrepareNextCertH2);
                                    iPrepareNextCertJ = RFC3280CertPathUtilities.prepareNextCertJ(certPath, i23, iPrepareNextCertH3);
                                    RFC3280CertPathUtilities.prepareNextCertK(certPath, i23);
                                    iPrepareNextCertM = RFC3280CertPathUtilities.prepareNextCertM(certPath, i23, RFC3280CertPathUtilities.prepareNextCertL(certPath, i23, i21));
                                    RFC3280CertPathUtilities.prepareNextCertN(certPath, i23);
                                    Set<String> criticalExtensionOIDs = x509Certificate2.getCriticalExtensionOIDs();
                                    if (criticalExtensionOIDs != null) {
                                        hashSet2 = new HashSet(criticalExtensionOIDs);
                                        hashSet2.remove(RFC3280CertPathUtilities.KEY_USAGE);
                                        hashSet2.remove(RFC3280CertPathUtilities.CERTIFICATE_POLICIES);
                                        hashSet2.remove(RFC3280CertPathUtilities.POLICY_MAPPINGS);
                                        hashSet2.remove(RFC3280CertPathUtilities.INHIBIT_ANY_POLICY);
                                        hashSet2.remove(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT);
                                        hashSet2.remove(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
                                        hashSet2.remove(RFC3280CertPathUtilities.POLICY_CONSTRAINTS);
                                        hashSet2.remove(RFC3280CertPathUtilities.BASIC_CONSTRAINTS);
                                        hashSet2.remove(RFC3280CertPathUtilities.SUBJECT_ALTERNATIVE_NAME);
                                        hashSet2.remove(RFC3280CertPathUtilities.NAME_CONSTRAINTS);
                                    } else {
                                        hashSet2 = new HashSet();
                                    }
                                    RFC3280CertPathUtilities.prepareNextCertO(certPath, i23, hashSet2, list3);
                                    subjectPrincipal = PrincipalUtils.getSubjectPrincipal(x509Certificate2);
                                    pKIXPolicyNode2 = pKIXPolicyNodePrepareCertB;
                                } else {
                                    hashSet4 = hashSet5;
                                }
                                list = list3;
                                i10 = i21;
                                pKIXPolicyNode2 = pKIXPolicyNodeProcessCertE;
                                cAPublicKey = publicKey;
                                ca2 = x500Name;
                                trustedCert = x509Certificate3;
                                i15 = iPrepareNextCertJ;
                                int i27 = i23 - 1;
                                arrayListArr = arrayListArr2;
                                validityDate = date;
                                provCrlRevocationChecker = provCrlRevocationChecker2;
                                i18 = i22;
                                pKIXNameConstraintValidator = pKIXNameConstraintValidator2;
                                i11 = 1;
                                size2 = i27;
                                certPathCheckers = list;
                                i19 = i10;
                                x509Certificate = x509Certificate2;
                                trustAnchor = trustAnchor2;
                                certificates = list2;
                            } catch (AnnotatedException e11) {
                                throw new CertPathValidatorException(e11.getMessage(), e11.getUnderlyingException(), certPath, size2);
                            }
                        }
                        TrustAnchor trustAnchor3 = trustAnchor;
                        int i28 = size2;
                        ArrayList[] arrayListArr3 = arrayListArr;
                        List list4 = certPathCheckers;
                        int i29 = i28 + 1;
                        int iWrapupCertB = RFC3280CertPathUtilities.wrapupCertB(certPath, i29, RFC3280CertPathUtilities.wrapupCertA(i18, x509Certificate));
                        Set<String> criticalExtensionOIDs2 = x509Certificate.getCriticalExtensionOIDs();
                        if (criticalExtensionOIDs2 != null) {
                            hashSet = new HashSet(criticalExtensionOIDs2);
                            hashSet.remove(RFC3280CertPathUtilities.KEY_USAGE);
                            hashSet.remove(RFC3280CertPathUtilities.CERTIFICATE_POLICIES);
                            hashSet.remove(RFC3280CertPathUtilities.POLICY_MAPPINGS);
                            hashSet.remove(RFC3280CertPathUtilities.INHIBIT_ANY_POLICY);
                            hashSet.remove(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT);
                            hashSet.remove(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
                            hashSet.remove(RFC3280CertPathUtilities.POLICY_CONSTRAINTS);
                            hashSet.remove(RFC3280CertPathUtilities.BASIC_CONSTRAINTS);
                            hashSet.remove(RFC3280CertPathUtilities.SUBJECT_ALTERNATIVE_NAME);
                            hashSet.remove(RFC3280CertPathUtilities.NAME_CONSTRAINTS);
                            hashSet.remove(RFC3280CertPathUtilities.CRL_DISTRIBUTION_POINTS);
                            hashSet.remove(Extension.extendedKeyUsage.getId());
                        } else {
                            hashSet = new HashSet();
                        }
                        RFC3280CertPathUtilities.wrapupCertF(certPath, i29, list4, hashSet);
                        PKIXPolicyNode pKIXPolicyNodeWrapupCertG = RFC3280CertPathUtilities.wrapupCertG(certPath, pKIXExtendedParameters, initialPolicies, i29, arrayListArr3, pKIXPolicyNode2, hashSet4);
                        if (iWrapupCertB > 0 || pKIXPolicyNodeWrapupCertG != null) {
                            return new PKIXCertPathValidatorResult(trustAnchor3, pKIXPolicyNodeWrapupCertG, x509Certificate.getPublicKey());
                        }
                        throw new CertPathValidatorException("Path processing failed on policy.", null, certPath, i28);
                    } catch (CertPathValidatorException e12) {
                        e = e12;
                        str = "Algorithm identifier of public key of trust anchor could not be read.";
                        C17277d.m84782a(str, e, certPath, r10);
                        return null;
                    }
                } catch (RuntimeException e13) {
                    e = e13;
                    str = "Subject of trust anchor could not be (re)encoded.";
                    r10 = algorithmIdentifier;
                }
            } else {
                try {
                    throw new CertPathValidatorException("Trust anchor for certification path not found.", null, certPath, -1);
                } catch (AnnotatedException e14) {
                    e = e14;
                }
            }
        } catch (AnnotatedException e15) {
            e = e15;
        }
        throw new CertPathValidatorException(e.getMessage(), e.getUnderlyingException(), certPath, certificates.size() - 1);
    }

    public PKIXCertPathValidatorSpi() {
        this(false);
    }
}
