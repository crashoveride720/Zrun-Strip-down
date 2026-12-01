package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Text2ImageResult implements Parcelable {
    public static final Parcelable.Creator<Text2ImageResult> CREATOR = new C2696a();
    private final String message;
    private final RowResult rows;
    private final String status;

    @Keep
    public static final class ErrorData implements Parcelable {
        public static final Parcelable.Creator<ErrorData> CREATOR = new C2691a();
        private final Integer error_code;
        private final String error_msg;
        private final Long log_id;

        /* JADX INFO: renamed from: com.artillery.ctc.base.Text2ImageResult$ErrorData$a */
        public static final class C2691a implements Parcelable.Creator<ErrorData> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ErrorData createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new ErrorData(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ErrorData[] newArray(int i10) {
                return new ErrorData[i10];
            }
        }

        public ErrorData(Integer num, Long l10, String str) {
            this.error_code = num;
            this.log_id = l10;
            this.error_msg = str;
        }

        public static /* synthetic */ ErrorData copy$default(ErrorData errorData, Integer num, Long l10, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = errorData.error_code;
            }
            if ((i10 & 2) != 0) {
                l10 = errorData.log_id;
            }
            if ((i10 & 4) != 0) {
                str = errorData.error_msg;
            }
            return errorData.copy(num, l10, str);
        }

        public final Integer component1() {
            return this.error_code;
        }

        public final Long component2() {
            return this.log_id;
        }

        public final String component3() {
            return this.error_msg;
        }

        public final ErrorData copy(Integer num, Long l10, String str) {
            return new ErrorData(num, l10, str);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ErrorData)) {
                return false;
            }
            ErrorData errorData = (ErrorData) obj;
            return C15526s.m79938b(this.error_code, errorData.error_code) && C15526s.m79938b(this.log_id, errorData.log_id) && C15526s.m79938b(this.error_msg, errorData.error_msg);
        }

        public final Integer getError_code() {
            return this.error_code;
        }

        public final String getError_msg() {
            return this.error_msg;
        }

        public final Long getLog_id() {
            return this.log_id;
        }

        public int hashCode() {
            Integer num = this.error_code;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Long l10 = this.log_id;
            int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str = this.error_msg;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "ErrorData(error_code=" + this.error_code + ", log_id=" + this.log_id + ", error_msg=" + this.error_msg + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            Integer num = this.error_code;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            Long l10 = this.log_id;
            if (l10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeLong(l10.longValue());
            }
            parcel.writeString(this.error_msg);
        }
    }

    @Keep
    public static final class RowDataResult implements Parcelable {
        public static final Parcelable.Creator<RowDataResult> CREATOR = new C2692a();
        private final ErrorData data;
        private final String message;
        private final List<TaskResult> sub_task_result_list;
        private final int task_id;
        private final int task_progress;
        private final String task_status;

        /* JADX INFO: renamed from: com.artillery.ctc.base.Text2ImageResult$RowDataResult$a */
        public static final class C2692a implements Parcelable.Creator<RowDataResult> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RowDataResult createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                parcel.getClass();
                String string = parcel.readString();
                int i10 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i11 = parcel.readInt();
                    arrayList = new ArrayList(i11);
                    for (int i12 = 0; i12 != i11; i12++) {
                        arrayList.add(TaskResult.CREATOR.createFromParcel(parcel));
                    }
                }
                return new RowDataResult(string, i10, arrayList, parcel.readInt(), parcel.readString(), parcel.readInt() != 0 ? ErrorData.CREATOR.createFromParcel(parcel) : null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RowDataResult[] newArray(int i10) {
                return new RowDataResult[i10];
            }
        }

        public RowDataResult(String str, int i10, List<TaskResult> list, int i11, String str2, ErrorData errorData) {
            str.getClass();
            this.task_status = str;
            this.task_progress = i10;
            this.sub_task_result_list = list;
            this.task_id = i11;
            this.message = str2;
            this.data = errorData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RowDataResult copy$default(RowDataResult rowDataResult, String str, int i10, List list, int i11, String str2, ErrorData errorData, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = rowDataResult.task_status;
            }
            if ((i12 & 2) != 0) {
                i10 = rowDataResult.task_progress;
            }
            if ((i12 & 4) != 0) {
                list = rowDataResult.sub_task_result_list;
            }
            if ((i12 & 8) != 0) {
                i11 = rowDataResult.task_id;
            }
            if ((i12 & 16) != 0) {
                str2 = rowDataResult.message;
            }
            if ((i12 & 32) != 0) {
                errorData = rowDataResult.data;
            }
            String str3 = str2;
            ErrorData errorData2 = errorData;
            return rowDataResult.copy(str, i10, list, i11, str3, errorData2);
        }

        public final String component1() {
            return this.task_status;
        }

        public final int component2() {
            return this.task_progress;
        }

        public final List<TaskResult> component3() {
            return this.sub_task_result_list;
        }

        public final int component4() {
            return this.task_id;
        }

        public final String component5() {
            return this.message;
        }

        public final ErrorData component6() {
            return this.data;
        }

        public final RowDataResult copy(String str, int i10, List<TaskResult> list, int i11, String str2, ErrorData errorData) {
            str.getClass();
            return new RowDataResult(str, i10, list, i11, str2, errorData);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RowDataResult)) {
                return false;
            }
            RowDataResult rowDataResult = (RowDataResult) obj;
            return C15526s.m79938b(this.task_status, rowDataResult.task_status) && this.task_progress == rowDataResult.task_progress && C15526s.m79938b(this.sub_task_result_list, rowDataResult.sub_task_result_list) && this.task_id == rowDataResult.task_id && C15526s.m79938b(this.message, rowDataResult.message) && C15526s.m79938b(this.data, rowDataResult.data);
        }

        public final ErrorData getData() {
            return this.data;
        }

        public final String getErrorMsg() {
            ErrorData errorData = this.data;
            String error_msg = errorData != null ? errorData.getError_msg() : null;
            return error_msg == null ? "" : error_msg;
        }

        public final String getMessage() {
            return this.message;
        }

        public final List<TaskResult> getSub_task_result_list() {
            return this.sub_task_result_list;
        }

        public final int getTask_id() {
            return this.task_id;
        }

        public final int getTask_progress() {
            return this.task_progress;
        }

        public final String getTask_status() {
            return this.task_status;
        }

        public int hashCode() {
            int iHashCode = ((this.task_status.hashCode() * 31) + Integer.hashCode(this.task_progress)) * 31;
            List<TaskResult> list = this.sub_task_result_list;
            int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.task_id)) * 31;
            String str = this.message;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            ErrorData errorData = this.data;
            return iHashCode3 + (errorData != null ? errorData.hashCode() : 0);
        }

        public final boolean isErrorList() {
            ErrorData errorData = this.data;
            Integer error_code = errorData != null ? errorData.getError_code() : null;
            if (error_code != null && error_code.intValue() == 282000) {
                return true;
            }
            if (error_code != null && error_code.intValue() == 216303) {
                return true;
            }
            if (error_code != null && error_code.intValue() == 282004) {
                return true;
            }
            if (error_code != null && error_code.intValue() == 282003) {
                return true;
            }
            if (error_code != null && error_code.intValue() == 216630) {
                return true;
            }
            if (error_code != null && error_code.intValue() == 501) {
                return true;
            }
            if (error_code != null && error_code.intValue() == 503) {
                return true;
            }
            if (error_code != null && error_code.intValue() == 201) {
                return true;
            }
            if (error_code != null && error_code.intValue() == 216100) {
                return true;
            }
            return error_code != null && error_code.intValue() == 216201;
        }

        public final boolean isTaskSuccess() {
            return C15526s.m79938b(this.task_status, "SUCCESS");
        }

        public String toString() {
            return "RowDataResult(task_status=" + this.task_status + ", task_progress=" + this.task_progress + ", sub_task_result_list=" + this.sub_task_result_list + ", task_id=" + this.task_id + ", message=" + this.message + ", data=" + this.data + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.task_status);
            parcel.writeInt(this.task_progress);
            List<TaskResult> list = this.sub_task_result_list;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                Iterator<TaskResult> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(parcel, i10);
                }
            }
            parcel.writeInt(this.task_id);
            parcel.writeString(this.message);
            ErrorData errorData = this.data;
            if (errorData == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                errorData.writeToParcel(parcel, i10);
            }
        }
    }

    @Keep
    public static final class RowResult implements Parcelable {
        public static final Parcelable.Creator<RowResult> CREATOR = new C2693a();
        private final RowDataResult data;
        private final String log_id;
        private final String qid;

        /* JADX INFO: renamed from: com.artillery.ctc.base.Text2ImageResult$RowResult$a */
        public static final class C2693a implements Parcelable.Creator<RowResult> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RowResult createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new RowResult(parcel.readString(), parcel.readInt() == 0 ? null : RowDataResult.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RowResult[] newArray(int i10) {
                return new RowResult[i10];
            }
        }

        public RowResult(String str, RowDataResult rowDataResult, String str2) {
            str.getClass();
            str2.getClass();
            this.qid = str;
            this.data = rowDataResult;
            this.log_id = str2;
        }

        public static /* synthetic */ RowResult copy$default(RowResult rowResult, String str, RowDataResult rowDataResult, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = rowResult.qid;
            }
            if ((i10 & 2) != 0) {
                rowDataResult = rowResult.data;
            }
            if ((i10 & 4) != 0) {
                str2 = rowResult.log_id;
            }
            return rowResult.copy(str, rowDataResult, str2);
        }

        public final String component1() {
            return this.qid;
        }

        public final RowDataResult component2() {
            return this.data;
        }

        public final String component3() {
            return this.log_id;
        }

        public final RowResult copy(String str, RowDataResult rowDataResult, String str2) {
            str.getClass();
            str2.getClass();
            return new RowResult(str, rowDataResult, str2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RowResult)) {
                return false;
            }
            RowResult rowResult = (RowResult) obj;
            return C15526s.m79938b(this.qid, rowResult.qid) && C15526s.m79938b(this.data, rowResult.data) && C15526s.m79938b(this.log_id, rowResult.log_id);
        }

        public final RowDataResult getData() {
            return this.data;
        }

        public final String getLog_id() {
            return this.log_id;
        }

        public final String getQid() {
            return this.qid;
        }

        public int hashCode() {
            int iHashCode = this.qid.hashCode() * 31;
            RowDataResult rowDataResult = this.data;
            return ((iHashCode + (rowDataResult == null ? 0 : rowDataResult.hashCode())) * 31) + this.log_id.hashCode();
        }

        public String toString() {
            return "RowResult(qid=" + this.qid + ", data=" + this.data + ", log_id=" + this.log_id + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.qid);
            RowDataResult rowDataResult = this.data;
            if (rowDataResult == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                rowDataResult.writeToParcel(parcel, i10);
            }
            parcel.writeString(this.log_id);
        }
    }

    @Keep
    public static final class TaskImageResult implements Parcelable {
        public static final Parcelable.Creator<TaskImageResult> CREATOR = new C2694a();
        private final int height;
        private final String img_approve_conclusion;
        private final String img_url;
        private final String resizeUrl;
        private final int width;

        /* JADX INFO: renamed from: com.artillery.ctc.base.Text2ImageResult$TaskImageResult$a */
        public static final class C2694a implements Parcelable.Creator<TaskImageResult> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TaskImageResult createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new TaskImageResult(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TaskImageResult[] newArray(int i10) {
                return new TaskImageResult[i10];
            }
        }

        public TaskImageResult(int i10, int i11, String str, String str2, String str3) {
            str.getClass();
            str3.getClass();
            this.width = i10;
            this.height = i11;
            this.img_url = str;
            this.resizeUrl = str2;
            this.img_approve_conclusion = str3;
        }

        public static /* synthetic */ TaskImageResult copy$default(TaskImageResult taskImageResult, int i10, int i11, String str, String str2, String str3, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = taskImageResult.width;
            }
            if ((i12 & 2) != 0) {
                i11 = taskImageResult.height;
            }
            if ((i12 & 4) != 0) {
                str = taskImageResult.img_url;
            }
            if ((i12 & 8) != 0) {
                str2 = taskImageResult.resizeUrl;
            }
            if ((i12 & 16) != 0) {
                str3 = taskImageResult.img_approve_conclusion;
            }
            String str4 = str3;
            String str5 = str;
            return taskImageResult.copy(i10, i11, str5, str2, str4);
        }

        public final int component1() {
            return this.width;
        }

        public final int component2() {
            return this.height;
        }

        public final String component3() {
            return this.img_url;
        }

        public final String component4() {
            return this.resizeUrl;
        }

        public final String component5() {
            return this.img_approve_conclusion;
        }

        public final TaskImageResult copy(int i10, int i11, String str, String str2, String str3) {
            str.getClass();
            str3.getClass();
            return new TaskImageResult(i10, i11, str, str2, str3);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskImageResult)) {
                return false;
            }
            TaskImageResult taskImageResult = (TaskImageResult) obj;
            return this.width == taskImageResult.width && this.height == taskImageResult.height && C15526s.m79938b(this.img_url, taskImageResult.img_url) && C15526s.m79938b(this.resizeUrl, taskImageResult.resizeUrl) && C15526s.m79938b(this.img_approve_conclusion, taskImageResult.img_approve_conclusion);
        }

        public final int getHeight() {
            return this.height;
        }

        public final String getImg_approve_conclusion() {
            return this.img_approve_conclusion;
        }

        public final String getImg_url() {
            return this.img_url;
        }

        public final String getResizeUrl() {
            return this.resizeUrl;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + this.img_url.hashCode()) * 31;
            String str = this.resizeUrl;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.img_approve_conclusion.hashCode();
        }

        public String toString() {
            return "TaskImageResult(width=" + this.width + ", height=" + this.height + ", img_url=" + this.img_url + ", resizeUrl=" + this.resizeUrl + ", img_approve_conclusion=" + this.img_approve_conclusion + ')';
        }

        public final String valueKey() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.width);
            sb2.append('x');
            sb2.append(this.height);
            return sb2.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeInt(this.width);
            parcel.writeInt(this.height);
            parcel.writeString(this.img_url);
            parcel.writeString(this.resizeUrl);
            parcel.writeString(this.img_approve_conclusion);
        }
    }

    @Keep
    public static final class TaskResult implements Parcelable {
        public static final Parcelable.Creator<TaskResult> CREATOR = new C2695a();
        private final List<TaskImageResult> final_image_list;
        private final int sub_task_error_code;
        private final int sub_task_progress;
        private final String sub_task_status;

        /* JADX INFO: renamed from: com.artillery.ctc.base.Text2ImageResult$TaskResult$a */
        public static final class C2695a implements Parcelable.Creator<TaskResult> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TaskResult createFromParcel(Parcel parcel) {
                parcel.getClass();
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(TaskImageResult.CREATOR.createFromParcel(parcel));
                }
                return new TaskResult(arrayList, parcel.readInt(), parcel.readString(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TaskResult[] newArray(int i10) {
                return new TaskResult[i10];
            }
        }

        public TaskResult(List<TaskImageResult> list, int i10, String str, int i11) {
            list.getClass();
            str.getClass();
            this.final_image_list = list;
            this.sub_task_error_code = i10;
            this.sub_task_status = str;
            this.sub_task_progress = i11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TaskResult copy$default(TaskResult taskResult, List list, int i10, String str, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                list = taskResult.final_image_list;
            }
            if ((i12 & 2) != 0) {
                i10 = taskResult.sub_task_error_code;
            }
            if ((i12 & 4) != 0) {
                str = taskResult.sub_task_status;
            }
            if ((i12 & 8) != 0) {
                i11 = taskResult.sub_task_progress;
            }
            return taskResult.copy(list, i10, str, i11);
        }

        public final List<TaskImageResult> component1() {
            return this.final_image_list;
        }

        public final int component2() {
            return this.sub_task_error_code;
        }

        public final String component3() {
            return this.sub_task_status;
        }

        public final int component4() {
            return this.sub_task_progress;
        }

        public final TaskResult copy(List<TaskImageResult> list, int i10, String str, int i11) {
            list.getClass();
            str.getClass();
            return new TaskResult(list, i10, str, i11);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskResult)) {
                return false;
            }
            TaskResult taskResult = (TaskResult) obj;
            return C15526s.m79938b(this.final_image_list, taskResult.final_image_list) && this.sub_task_error_code == taskResult.sub_task_error_code && C15526s.m79938b(this.sub_task_status, taskResult.sub_task_status) && this.sub_task_progress == taskResult.sub_task_progress;
        }

        public final List<TaskImageResult> getFinal_image_list() {
            return this.final_image_list;
        }

        public final int getSub_task_error_code() {
            return this.sub_task_error_code;
        }

        public final int getSub_task_progress() {
            return this.sub_task_progress;
        }

        public final String getSub_task_status() {
            return this.sub_task_status;
        }

        public int hashCode() {
            return (((((this.final_image_list.hashCode() * 31) + Integer.hashCode(this.sub_task_error_code)) * 31) + this.sub_task_status.hashCode()) * 31) + Integer.hashCode(this.sub_task_progress);
        }

        public String toString() {
            return "TaskResult(final_image_list=" + this.final_image_list + ", sub_task_error_code=" + this.sub_task_error_code + ", sub_task_status=" + this.sub_task_status + ", sub_task_progress=" + this.sub_task_progress + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            List<TaskImageResult> list = this.final_image_list;
            parcel.writeInt(list.size());
            Iterator<TaskImageResult> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, i10);
            }
            parcel.writeInt(this.sub_task_error_code);
            parcel.writeString(this.sub_task_status);
            parcel.writeInt(this.sub_task_progress);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Text2ImageResult$a */
    public static final class C2696a implements Parcelable.Creator<Text2ImageResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Text2ImageResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Text2ImageResult(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : RowResult.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Text2ImageResult[] newArray(int i10) {
            return new Text2ImageResult[i10];
        }
    }

    public Text2ImageResult(String str, String str2, RowResult rowResult) {
        str.getClass();
        this.status = str;
        this.message = str2;
        this.rows = rowResult;
    }

    public static /* synthetic */ Text2ImageResult copy$default(Text2ImageResult text2ImageResult, String str, String str2, RowResult rowResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = text2ImageResult.status;
        }
        if ((i10 & 2) != 0) {
            str2 = text2ImageResult.message;
        }
        if ((i10 & 4) != 0) {
            rowResult = text2ImageResult.rows;
        }
        return text2ImageResult.copy(str, str2, rowResult);
    }

    public final String component1() {
        return this.status;
    }

    public final String component2() {
        return this.message;
    }

    public final RowResult component3() {
        return this.rows;
    }

    public final Text2ImageResult copy(String str, String str2, RowResult rowResult) {
        str.getClass();
        return new Text2ImageResult(str, str2, rowResult);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text2ImageResult)) {
            return false;
        }
        Text2ImageResult text2ImageResult = (Text2ImageResult) obj;
        return C15526s.m79938b(this.status, text2ImageResult.status) && C15526s.m79938b(this.message, text2ImageResult.message) && C15526s.m79938b(this.rows, text2ImageResult.rows);
    }

    public final int getErrorCode(int i10) {
        RowDataResult data;
        ErrorData data2;
        Integer error_code;
        RowResult rowResult = this.rows;
        return (rowResult == null || (data = rowResult.getData()) == null || (data2 = data.getData()) == null || (error_code = data2.getError_code()) == null) ? i10 : error_code.intValue();
    }

    public final String getErrorMsg() {
        RowDataResult data;
        RowResult rowResult = this.rows;
        String errorMsg = (rowResult == null || (data = rowResult.getData()) == null) ? null : data.getErrorMsg();
        return errorMsg == null ? "" : errorMsg;
    }

    public final String getMessage() {
        return this.message;
    }

    public final RowResult getRows() {
        return this.rows;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        RowResult rowResult = this.rows;
        return iHashCode2 + (rowResult != null ? rowResult.hashCode() : 0);
    }

    public final boolean isErrorList() {
        RowDataResult data;
        RowResult rowResult = this.rows;
        if (rowResult == null || (data = rowResult.getData()) == null) {
            return false;
        }
        return data.isErrorList();
    }

    public final boolean isSuccess() {
        RowDataResult data;
        if (C15526s.m79938b(this.status, "success")) {
            RowResult rowResult = this.rows;
            if ((rowResult == null || (data = rowResult.getData()) == null) ? false : data.isTaskSuccess()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "Text2ImageResult(status=" + this.status + ", message=" + this.message + ", rows=" + this.rows + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.status);
        parcel.writeString(this.message);
        RowResult rowResult = this.rows;
        if (rowResult == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            rowResult.writeToParcel(parcel, i10);
        }
    }

    public /* synthetic */ Text2ImageResult(String str, String str2, RowResult rowResult, int i10, C15509j c15509j) {
        this(str, str2, (i10 & 4) != 0 ? null : rowResult);
    }
}
