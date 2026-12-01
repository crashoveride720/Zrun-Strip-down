package com.iflytek.sparkchain.media.speech;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.iflytek.sparkchain.utils.log.LogUtil;
import p665un.C19113a;

/* JADX INFO: loaded from: classes4.dex */
public class SpeechError extends Exception {
    protected static final int TIP_ENGINE_NOT_INSTALLED = 29;
    public static final int TIP_ERROR_ALREADY_EXIST = 66;
    protected static final int TIP_ERROR_AUDIO_RECORD = 9;
    public static final int TIP_ERROR_AUTHID_NOT_AVAILABLE = 71;
    protected static final int TIP_ERROR_BROWSER_NOT_INSTALLED = 26;
    protected static final int TIP_ERROR_CLIENT = 8;
    protected static final int TIP_ERROR_EMPTY_UTTERANCE = 13;
    protected static final int TIP_ERROR_ENGINE_INIT_FAIL = 28;
    protected static final int TIP_ERROR_EXIST_UNLISTED_WORD = 42;
    protected static final int TIP_ERROR_FACE_IMAGE_FULL_LEFT = 44;
    protected static final int TIP_ERROR_FACE_IMAGE_FULL_RIGHT = 45;
    protected static final int TIP_ERROR_FACE_INVALID_MODEL = 51;
    protected static final int TIP_ERROR_FACE_OCCULTATION = 50;
    protected static final int TIP_ERROR_FILE_ACCESS = 14;
    protected static final int TIP_ERROR_FUSION_ENOUGH_DATA = 54;
    protected static final int TIP_ERROR_FUSION_INVALID_INPUT_TYPE = 52;
    protected static final int TIP_ERROR_FUSION_NO_ENOUGH_DATA = 53;
    public static final int TIP_ERROR_GROUP_EMPTY = 68;
    protected static final int TIP_ERROR_ILLUMINATION = 49;
    protected static final int TIP_ERROR_IMAGE_CLOCKWISE_WHIRL = 46;
    protected static final int TIP_ERROR_IMAGE_COUNTET_CLOCKWISE_WHIRL = 47;
    protected static final int TIP_ERROR_INSUFFICIENT_PERMISSIONS = 4;
    protected static final int TIP_ERROR_INTERRUPT = 27;
    protected static final int TIP_ERROR_INVALID_DATA = 20;
    protected static final int TIP_ERROR_INVALID_ENCODING = 12;
    protected static final int TIP_ERROR_INVALID_GRAMMAR = 21;
    protected static final int TIP_ERROR_INVALID_LOCAL_RESOURCE = 22;
    protected static final int TIP_ERROR_INVALID_PARAM = 7;
    protected static final int TIP_ERROR_INVALID_RESULT = 5;
    protected static final int TIP_ERROR_IN_USE = 19;
    public static final int TIP_ERROR_IVP_EXTRA_RGN_SOPPORT = 56;
    public static final int TIP_ERROR_IVP_GENERAL = 55;
    public static final int TIP_ERROR_IVP_MUCH_NOISE = 58;
    public static final int TIP_ERROR_IVP_NO_ENOUGH_AUDIO = 63;
    public static final int TIP_ERROR_IVP_TEXT_NOT_MATCH = 62;
    public static final int TIP_ERROR_IVP_TOO_LOW = 59;
    public static final int TIP_ERROR_IVP_TRUNCATED = 57;
    public static final int TIP_ERROR_IVP_UTTER_TOO_SHORT = 61;
    public static final int TIP_ERROR_IVP_ZERO_AUDIO = 60;
    protected static final int TIP_ERROR_LOGIN = 18;
    protected static final int TIP_ERROR_LOGIN_INVALID_PWD = 24;
    protected static final int TIP_ERROR_LOGIN_INVALID_USER = 23;
    protected static final int TIP_ERROR_MEMORY_WRANING = 16;
    public static final int TIP_ERROR_MODEL_IS_CREATING = 65;
    public static final int TIP_ERROR_MODEL_NOT_FOUND = 64;
    protected static final int TIP_ERROR_NET_EXPECTION = 3;
    protected static final int TIP_ERROR_NOISY_OR_SHORT_AUDIO = 36;
    protected static final int TIP_ERROR_NOT_FACE_IMAGE = 43;
    protected static final int TIP_ERROR_NOT_PAPER_DATA = 37;
    protected static final int TIP_ERROR_NO_CONTENT = 34;
    public static final int TIP_ERROR_NO_GROUP = 67;
    protected static final int TIP_ERROR_NO_MATCH = 10;
    protected static final int TIP_ERROR_NO_PICTURE = 33;
    public static final int TIP_ERROR_NO_USER = 69;
    protected static final int TIP_ERROR_OTHER_DATA_EXCEPTION = 40;
    public static final int TIP_ERROR_OVERFLOW_IN_GROUP = 70;
    protected static final int TIP_ERROR_PERMISSION_DENIED = 25;
    protected static final int TIP_ERROR_PLAY_MEDIA = 15;
    protected static final int TIP_ERROR_SERVER_CONNECT = 6;
    protected static final int TIP_ERROR_SILENT_OR_LOW_VOLUME = 35;
    protected static final int TIP_ERROR_SPEECH_TIMEOUT = 11;
    protected static final int TIP_ERROR_TEXT_OVERFLOW = 17;
    protected static final int TIP_ERROR_VALID_IMAGE_SIZE = 48;
    protected static final int TIP_ERROR_WRONG_AUDIO_FORMAT = 39;
    protected static final int TIP_ERROR_WRONG_PAPER_CONTENT = 38;
    protected static final int TIP_ERROR_WRONG_PAPER_FORMAT = 41;
    protected static final int TIP_INVALID_AUTHORIZATION = 32;
    protected static final int TIP_LOCAL_ENGINE_ERROR = 30;
    protected static final int TIP_NO_NETWORK = 1;
    protected static final int TIP_RESULT_TIMEOUT = 2;
    protected static final int TIP_SCRIPT_ERROR = 31;
    private static final long serialVersionUID = 4434424251478985596L;
    private String mDescription;
    private int mErrorCode;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:113:0x0112  */
    /* JADX WARN: Code duplicated, block: B:128:0x014d  */
    /* JADX WARN: Code duplicated, block: B:143:0x016e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0188  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0117, code lost:
    
        if (r7 == 11503) goto L116;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SpeechError(int i10) {
        this.mDescription = "";
        this.mErrorCode = i10;
        int i11 = 7;
        int i12 = 64;
        int i13 = 3;
        if (i10 < 20001) {
            if (i10 == 10118) {
                i11 = 11;
            } else if (10106 == i10 || 10107 == i10 || 10124 == i10) {
                LogUtil.m61787d("sdk errorcode", this.mErrorCode + "");
            } else if (i10 == 10110) {
                i11 = 32;
            } else if (i10 == 10111) {
                i11 = 28;
            } else if (i10 >= 10200 && i10 < 10300) {
                i11 = 3;
            } else if (i10 == 10117 || i10 == 10101) {
                i11 = 16;
            } else if (i10 == 10113) {
                i11 = 17;
            } else if (i10 == 10116) {
                i11 = 64;
            } else if (i10 == 10121) {
                i11 = 66;
            } else if (i10 >= 10400 && i10 <= 10407) {
                i11 = 18;
            } else if (i10 < 11000 || i10 >= 11099) {
                if (i10 == 10129) {
                    i11 = 19;
                } else if (i10 == 10109) {
                    i11 = 20;
                } else if (i10 == 10702) {
                    i11 = 21;
                } else if (i10 >= 10500 && i10 < 10600) {
                    i11 = 22;
                } else if (i10 >= 11200 && i10 <= 11250) {
                    i11 = 25;
                } else if ((i10 >= 14000 && i10 <= 14006) || (i10 >= 16000 && i10 <= 16006)) {
                    i11 = 31;
                } else if (11401 == i10) {
                    i11 = 35;
                } else if (11402 == i10) {
                    i11 = 36;
                } else if (11403 == i10) {
                    i11 = 37;
                } else if (11404 == i10) {
                    i11 = 38;
                } else if (11405 == i10) {
                    i11 = 39;
                } else if (11406 == i10) {
                    i11 = 40;
                } else if (11407 == i10) {
                    i11 = 41;
                } else if (11408 == i10) {
                    i11 = 42;
                } else if (i10 == 11501) {
                    i11 = 65;
                } else if (i10 == 11502) {
                    i11 = 64;
                }
            } else if (i10 == 11005) {
                i11 = 23;
            } else if (i10 == 11006) {
                i11 = 24;
            } else {
                i11 = 18;
            }
            i13 = i11;
        } else if (i10 < 30000) {
            if (i10 == 20001) {
                i11 = 1;
            } else if (i10 == 20002) {
                i11 = 2;
            } else if (i10 == 20003) {
                i11 = 3;
            } else if (i10 == 20004) {
                i11 = 5;
            } else if (i10 == 20005) {
                i11 = 10;
            } else if (i10 == 20006) {
                i11 = 9;
            } else if (i10 == 20007) {
                i11 = 12;
            } else if (i10 == 20008) {
                i11 = 11;
            } else if (i10 == 20009) {
                i11 = 13;
            } else if (i10 == 20010) {
                i11 = 14;
            } else if (i10 != 20012) {
                if (i10 == 21003) {
                    i11 = 28;
                } else {
                    i11 = (i10 == 21002 || i10 == 21001) ? 29 : i10 == 26001 ? 71 : 30;
                }
            }
            i13 = i11;
        }
        int i14 = this.mErrorCode;
        if (i14 != 10031) {
            if (i14 != 11610) {
                switch (i14) {
                    case ErrorCode.MSP_ERROR_GROUP_EMPTY /* 10141 */:
                        i12 = 68;
                        break;
                    case ErrorCode.MSP_ERROR_NO_USER /* 10142 */:
                        i12 = 69;
                        break;
                    case ErrorCode.MSP_ERROR_NO_GROUP /* 10143 */:
                        i12 = 67;
                        break;
                    case ErrorCode.MSP_ERROR_OVERFLOW_IN_GROUP /* 10144 */:
                        i12 = 70;
                        break;
                    default:
                        switch (i14) {
                            case ErrorCode.MSP_ERROR_IVP_GENERAL /* 11600 */:
                                i12 = 55;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_EXTRA_RGN_SOPPORT /* 11601 */:
                                i12 = 56;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_TRUNCATED /* 11602 */:
                                i12 = 57;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_MUCH_NOISE /* 11603 */:
                                i12 = 58;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_TOO_LOW /* 11604 */:
                                i12 = 59;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_ZERO_AUDIO /* 11605 */:
                                i12 = 60;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_UTTER_TOO_SHORT /* 11606 */:
                                i12 = 61;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_TEXT_NOT_MATCH /* 11607 */:
                                i12 = 62;
                                break;
                            case ErrorCode.MSP_ERROR_IVP_NO_ENOUGH_AUDIO /* 11608 */:
                                i12 = 63;
                                break;
                            default:
                                switch (i14) {
                                    case ErrorCode.MSP_ERROR_IFR_NOT_FACE_IMAGE /* 11700 */:
                                        i12 = 43;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_IMAGE_FULL_LEFT /* 11701 */:
                                        i12 = 44;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_IMAGE_FULL_RIGHT /* 11702 */:
                                        i12 = 45;
                                        break;
                                    case ErrorCode.MSP_ERROR_IMAGE_CLOCKWISE_WHIRL /* 11703 */:
                                        i12 = 46;
                                        break;
                                    case ErrorCode.MSP_ERROR_IMAGE_COUNTET_CLOCKWISE_WHIRL /* 11704 */:
                                        i12 = 47;
                                        break;
                                    case ErrorCode.MSP_ERROR_VALID_IMAGE_SIZE /* 11705 */:
                                        i12 = 48;
                                        break;
                                    case ErrorCode.MSP_ERROR_ILLUMINATION /* 11706 */:
                                        i12 = 49;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_OCCULTATION /* 11707 */:
                                        i12 = 50;
                                        break;
                                    case ErrorCode.MSP_ERROR_FACE_INVALID_MODEL /* 11708 */:
                                        i12 = 51;
                                        break;
                                    case ErrorCode.MSP_ERROR_FUSION_INVALID_INPUT_TYPE /* 11709 */:
                                        i12 = 52;
                                        break;
                                    case ErrorCode.MSP_ERROR_FUSION_NO_ENOUGH_DATA /* 11710 */:
                                        i12 = 53;
                                        break;
                                    case ErrorCode.MSP_ERROR_FUSION_ENOUGH_DATA /* 11711 */:
                                        i12 = 54;
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            this.mDescription = C19113a.m92547a(i13);
        }
        i12 = 65;
        i13 = i12;
        this.mDescription = C19113a.m92547a(i13);
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getErrorDescription() {
        return this.mDescription;
    }

    public String getHtmlDescription(boolean z10) {
        String str = this.mDescription + "...";
        if (!z10) {
            return str;
        }
        return (str.concat("<br>(") + C19113a.m92548b(0) + SystemInfoUtil.COLON) + this.mErrorCode + ")";
    }

    public String getPlainDescription(boolean z10) {
        String str = this.mDescription;
        if (!z10) {
            return str;
        }
        return ((str + ".") + "(" + C19113a.m92548b(0) + SystemInfoUtil.COLON) + this.mErrorCode + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getPlainDescription(true);
    }

    public SpeechError(int i10, String str) {
        this(i10);
    }

    public SpeechError(Exception exc) {
        this.mDescription = "";
        this.mErrorCode = ErrorCode.ERROR_UNKNOWN;
        this.mDescription = exc.toString();
    }

    public SpeechError(Throwable th2, int i10) {
        this(i10);
        initCause(th2);
    }
}
