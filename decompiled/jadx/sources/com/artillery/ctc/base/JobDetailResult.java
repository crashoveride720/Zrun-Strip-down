package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class JobDetailResult {
    private final JobDetailData data;
    private final String logId;
    private final String msg;
    private final Integer status;

    public JobDetailResult(Integer num, String str, JobDetailData jobDetailData, String str2) {
        this.status = num;
        this.msg = str;
        this.data = jobDetailData;
        this.logId = str2;
    }

    public static /* synthetic */ JobDetailResult copy$default(JobDetailResult jobDetailResult, Integer num, String str, JobDetailData jobDetailData, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = jobDetailResult.status;
        }
        if ((i10 & 2) != 0) {
            str = jobDetailResult.msg;
        }
        if ((i10 & 4) != 0) {
            jobDetailData = jobDetailResult.data;
        }
        if ((i10 & 8) != 0) {
            str2 = jobDetailResult.logId;
        }
        return jobDetailResult.copy(num, str, jobDetailData, str2);
    }

    public final Integer component1() {
        return this.status;
    }

    public final String component2() {
        return this.msg;
    }

    public final JobDetailData component3() {
        return this.data;
    }

    public final String component4() {
        return this.logId;
    }

    public final JobDetailResult copy(Integer num, String str, JobDetailData jobDetailData, String str2) {
        return new JobDetailResult(num, str, jobDetailData, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JobDetailResult)) {
            return false;
        }
        JobDetailResult jobDetailResult = (JobDetailResult) obj;
        return C15526s.m79938b(this.status, jobDetailResult.status) && C15526s.m79938b(this.msg, jobDetailResult.msg) && C15526s.m79938b(this.data, jobDetailResult.data) && C15526s.m79938b(this.logId, jobDetailResult.logId);
    }

    public final JobDetailData getData() {
        return this.data;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.msg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JobDetailData jobDetailData = this.data;
        int iHashCode3 = (iHashCode2 + (jobDetailData == null ? 0 : jobDetailData.hashCode())) * 31;
        String str2 = this.logId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "JobDetailResult(status=" + this.status + ", msg=" + this.msg + ", data=" + this.data + ", logId=" + this.logId + ')';
    }
}
