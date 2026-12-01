package com.watchchat.whatsapp.sdk.poc;

/* JADX INFO: loaded from: classes5.dex */
public final class NativeWaPoc {
    static {
        System.loadLibrary("watchchat_wa_native_poc");
    }

    public static native String nativeAccountLifecycleProof(String str, String str2, String str3);

    public static native String nativeAuthorizationModeChallenge(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10);

    public static native String nativeAuthorizationModeInstall(String str, String str2);

    public static native String nativeCancelExistingSessionRestore(String str);

    public static native String nativeContactQr(String str, int i10);

    public static native String nativeExistingSessionCapabilities();

    public static native String nativeIndependentAdmissionApply(String str, String str2, String str3, String str4, String str5);

    public static native String nativeIndependentAdmissionChallenge(String str, String str2, String str3, String str4);

    public static native String nativeIndependentAdmissionIdentity(String str, String str2, String str3);

    public static native String nativeIndependentAdmissionProof(String str, String str2, String str3, String str4, String str5, String str6);

    public static native String nativeIndependentAdmissionRecoveryProof(String str, String str2, String str3, String str4, String str5);

    public static native String nativeInspectExistingSession(String str);

    public static native String nativeLicenseChallenge(String str, String str2, String str3);

    public static native String nativeLicenseChallengePolicy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9);

    public static native String nativeLicenseChallengeV3(String str, String str2, String str3, String str4, String str5, String str6);

    public static native String nativeLicenseChallengeV4(String str, String str2, String str3, String str4, String str5, String str6, String str7);

    public static native String nativeLicenseCheck(String str);

    public static native String nativeLicenseForget(String str);

    public static native String nativeLicenseInstall(String str, String str2);

    public static native String nativeLicenseInvalidate(String str);

    public static native String nativeLicenseReject(String str);

    public static native String nativeLicenseRestoreTest(String str, String str2, String str3, String str4, String str5);

    public static native String nativeLicenseStopProofV4(String str, String str2, String str3);

    public static native String nativeListContacts(String str, int i10, int i11);

    public static native String nativeListConversations(String str, int i10, int i11);

    public static native String nativeListGroups(String str, int i10, int i11);

    public static native String nativeListHistory(String str, String str2, int i10, int i11);

    public static native String nativeListLinkedDevices(String str, int i10, int i11);

    public static native String nativeLookupContact(String str, String str2);

    public static native String nativeMessageAction(String str, String str2, String str3, String str4, String str5);

    public static native String nativePasskeyConfirm(String str);

    public static native String nativePasskeyResponse(String str, String str2);

    public static native String nativePollEvent(String str);

    public static native String nativePrepareExistingSession(String str, String str2);

    public static native String nativeRelink(String str, String str2);

    public static native String nativeRestoreExistingSession(String str, String str2, String str3, long j10);

    public static native String nativeSendImage(String str, String str2, byte[] bArr, String str3);

    public static native String nativeSendMedia(String str, String str2, String str3, byte[] bArr, String str4, String str5, String str6, int i10);

    public static native String nativeSendText(String str, String str2, String str3);

    public static native String nativeSendTextQuoted(String str, String str2, String str3, String str4);

    public static native String nativeStart(String str, String str2, String str3);

    public static native String nativeStatus(String str);

    public static native String nativeStop(String str);

    public static native String nativeStopIndependentAuthorization(String str, String str2, String str3);

    public static native String nativeVerifyIndependentAdmission(String str, String str2, String str3, String str4);
}
