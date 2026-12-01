package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class JobDetailData {
    private final Integer jobErrCode;
    private final String jobErrMsg;
    private final String jobId;
    private final CrateJobData jobResult;
    private final Integer jobStatus;
    private final String sdJobId;
    private final String token;
    private final Integer waitTime;

    public JobDetailData(String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, CrateJobData crateJobData) {
        this.sdJobId = str;
        this.jobId = str2;
        this.waitTime = num;
        this.jobStatus = num2;
        this.jobErrCode = num3;
        this.jobErrMsg = str3;
        this.token = str4;
        this.jobResult = crateJobData;
    }

    public static /* synthetic */ JobDetailData copy$default(JobDetailData jobDetailData, String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, CrateJobData crateJobData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jobDetailData.sdJobId;
        }
        if ((i10 & 2) != 0) {
            str2 = jobDetailData.jobId;
        }
        if ((i10 & 4) != 0) {
            num = jobDetailData.waitTime;
        }
        if ((i10 & 8) != 0) {
            num2 = jobDetailData.jobStatus;
        }
        if ((i10 & 16) != 0) {
            num3 = jobDetailData.jobErrCode;
        }
        if ((i10 & 32) != 0) {
            str3 = jobDetailData.jobErrMsg;
        }
        if ((i10 & 64) != 0) {
            str4 = jobDetailData.token;
        }
        if ((i10 & 128) != 0) {
            crateJobData = jobDetailData.jobResult;
        }
        String str5 = str4;
        CrateJobData crateJobData2 = crateJobData;
        Integer num4 = num3;
        String str6 = str3;
        return jobDetailData.copy(str, str2, num, num2, num4, str6, str5, crateJobData2);
    }

    public final String component1() {
        return this.sdJobId;
    }

    public final String component2() {
        return this.jobId;
    }

    public final Integer component3() {
        return this.waitTime;
    }

    public final Integer component4() {
        return this.jobStatus;
    }

    public final Integer component5() {
        return this.jobErrCode;
    }

    public final String component6() {
        return this.jobErrMsg;
    }

    public final String component7() {
        return this.token;
    }

    public final CrateJobData component8() {
        return this.jobResult;
    }

    public final JobDetailData copy(String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, CrateJobData crateJobData) {
        return new JobDetailData(str, str2, num, num2, num3, str3, str4, crateJobData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JobDetailData)) {
            return false;
        }
        JobDetailData jobDetailData = (JobDetailData) obj;
        return C15526s.m79938b(this.sdJobId, jobDetailData.sdJobId) && C15526s.m79938b(this.jobId, jobDetailData.jobId) && C15526s.m79938b(this.waitTime, jobDetailData.waitTime) && C15526s.m79938b(this.jobStatus, jobDetailData.jobStatus) && C15526s.m79938b(this.jobErrCode, jobDetailData.jobErrCode) && C15526s.m79938b(this.jobErrMsg, jobDetailData.jobErrMsg) && C15526s.m79938b(this.token, jobDetailData.token) && C15526s.m79938b(this.jobResult, jobDetailData.jobResult);
    }

    public final Integer getJobErrCode() {
        return this.jobErrCode;
    }

    public final String getJobErrMsg() {
        return this.jobErrMsg;
    }

    public final String getJobId() {
        return this.jobId;
    }

    public final CrateJobData getJobResult() {
        return this.jobResult;
    }

    public final Integer getJobStatus() {
        return this.jobStatus;
    }

    public final String getSdJobId() {
        return this.sdJobId;
    }

    public final String getToken() {
        return this.token;
    }

    public final Integer getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        String str = this.sdJobId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.jobId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.waitTime;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.jobStatus;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.jobErrCode;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.jobErrMsg;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.token;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CrateJobData crateJobData = this.jobResult;
        return iHashCode7 + (crateJobData != null ? crateJobData.hashCode() : 0);
    }

    public String toString() {
        return "JobDetailData(sdJobId=" + this.sdJobId + ", jobId=" + this.jobId + ", waitTime=" + this.waitTime + ", jobStatus=" + this.jobStatus + ", jobErrCode=" + this.jobErrCode + ", jobErrMsg=" + this.jobErrMsg + ", token=" + this.token + ", jobResult=" + this.jobResult + ')';
    }
}
