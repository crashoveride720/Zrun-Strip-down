package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.artillery.ctc.uitls.DeviceUtils;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.p259uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ChatRequestBody implements Parcelable {
    public static final Parcelable.Creator<ChatRequestBody> CREATOR = new C2617a();
    public Data data;
    public DcsData dcs_data;
    public Integer mode;
    public Oversea oversea;
    public String pid;
    public String qid;
    private final String tid;
    public String userId;

    @Keep
    public static final class Messages implements Parcelable {
        public static final Parcelable.Creator<Messages> CREATOR = new C2615a();
        public String content;
        public String role;

        /* JADX INFO: renamed from: com.artillery.ctc.base.ChatRequestBody$Messages$a */
        public static final class C2615a implements Parcelable.Creator<Messages> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Messages createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Messages(parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Messages[] newArray(int i10) {
                return new Messages[i10];
            }
        }

        public Messages(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.role = str;
            this.content = str2;
        }

        public static /* synthetic */ Messages copy$default(Messages messages, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = messages.role;
            }
            if ((i10 & 2) != 0) {
                str2 = messages.content;
            }
            return messages.copy(str, str2);
        }

        public final String component1() {
            return this.role;
        }

        public final String component2() {
            return this.content;
        }

        public final Messages copy(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new Messages(str, str2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Messages)) {
                return false;
            }
            Messages messages = (Messages) obj;
            return C15526s.m79938b(this.role, messages.role) && C15526s.m79938b(this.content, messages.content);
        }

        public int hashCode() {
            return (this.role.hashCode() * 31) + this.content.hashCode();
        }

        public String toString() {
            return "Messages(role=" + this.role + ", content=" + this.content + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.role);
            parcel.writeString(this.content);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.ChatRequestBody$a */
    public static final class C2617a implements Parcelable.Creator<ChatRequestBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChatRequestBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            Oversea overseaCreateFromParcel = parcel.readInt() == 0 ? null : Oversea.CREATOR.createFromParcel(parcel);
            Data dataCreateFromParcel = parcel.readInt() == 0 ? null : Data.CREATOR.createFromParcel(parcel);
            DcsData dcsDataCreateFromParcel = null;
            String string = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                dcsDataCreateFromParcel = DcsData.CREATOR.createFromParcel(parcel);
            }
            return new ChatRequestBody(overseaCreateFromParcel, dataCreateFromParcel, string, numValueOf, dcsDataCreateFromParcel, parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatRequestBody[] newArray(int i10) {
            return new ChatRequestBody[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ChatRequestBody(Oversea oversea, Data data, String str, Integer num, DcsData dcsData, String str2, String str3, String str4, int i10, C15509j c15509j) {
        String str5;
        oversea = (i10 & 1) != 0 ? null : oversea;
        data = (i10 & 2) != 0 ? new Data(null, false, 0, null, 15, null) : data;
        String str6 = (i10 & 4) != 0 ? "104" : str;
        Integer num2 = (i10 & 8) != 0 ? 0 : num;
        DcsData dcsData2 = (i10 & 16) != 0 ? new DcsData(null, null, null, null, 15, null) : dcsData;
        String uniqueDeviceId = (i10 & 32) != 0 ? DeviceUtils.getUniqueDeviceId() : str2;
        if ((i10 & 64) != 0) {
            str5 = System.currentTimeMillis() + "-chat";
        } else {
            str5 = str3;
        }
        this(oversea, data, str6, num2, dcsData2, uniqueDeviceId, str5, (i10 & 128) != 0 ? "" : str4);
    }

    public static /* synthetic */ ChatRequestBody copy$default(ChatRequestBody chatRequestBody, Oversea oversea, Data data, String str, Integer num, DcsData dcsData, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            oversea = chatRequestBody.oversea;
        }
        if ((i10 & 2) != 0) {
            data = chatRequestBody.data;
        }
        if ((i10 & 4) != 0) {
            str = chatRequestBody.pid;
        }
        if ((i10 & 8) != 0) {
            num = chatRequestBody.mode;
        }
        if ((i10 & 16) != 0) {
            dcsData = chatRequestBody.dcs_data;
        }
        if ((i10 & 32) != 0) {
            str2 = chatRequestBody.userId;
        }
        if ((i10 & 64) != 0) {
            str3 = chatRequestBody.qid;
        }
        if ((i10 & 128) != 0) {
            str4 = chatRequestBody.tid;
        }
        String str5 = str3;
        String str6 = str4;
        DcsData dcsData2 = dcsData;
        String str7 = str2;
        return chatRequestBody.copy(oversea, data, str, num, dcsData2, str7, str5, str6);
    }

    public final Oversea component1() {
        return this.oversea;
    }

    public final Data component2() {
        return this.data;
    }

    public final String component3() {
        return this.pid;
    }

    public final Integer component4() {
        return this.mode;
    }

    public final DcsData component5() {
        return this.dcs_data;
    }

    public final String component6() {
        return this.userId;
    }

    public final String component7() {
        return this.qid;
    }

    public final String component8() {
        return this.tid;
    }

    public final ChatRequestBody copy(Oversea oversea, Data data, String str, Integer num, DcsData dcsData, String str2, String str3, String str4) {
        str4.getClass();
        return new ChatRequestBody(oversea, data, str, num, dcsData, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatRequestBody)) {
            return false;
        }
        ChatRequestBody chatRequestBody = (ChatRequestBody) obj;
        return C15526s.m79938b(this.oversea, chatRequestBody.oversea) && C15526s.m79938b(this.data, chatRequestBody.data) && C15526s.m79938b(this.pid, chatRequestBody.pid) && C15526s.m79938b(this.mode, chatRequestBody.mode) && C15526s.m79938b(this.dcs_data, chatRequestBody.dcs_data) && C15526s.m79938b(this.userId, chatRequestBody.userId) && C15526s.m79938b(this.qid, chatRequestBody.qid) && C15526s.m79938b(this.tid, chatRequestBody.tid);
    }

    public final String getTid() {
        return this.tid;
    }

    public int hashCode() {
        Oversea oversea = this.oversea;
        int iHashCode = (oversea == null ? 0 : oversea.hashCode()) * 31;
        Data data = this.data;
        int iHashCode2 = (iHashCode + (data == null ? 0 : data.hashCode())) * 31;
        String str = this.pid;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.mode;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        DcsData dcsData = this.dcs_data;
        int iHashCode5 = (iHashCode4 + (dcsData == null ? 0 : dcsData.hashCode())) * 31;
        String str2 = this.userId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.qid;
        return ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "ChatRequestBody(oversea=" + this.oversea + ", data=" + this.data + ", pid=" + this.pid + ", mode=" + this.mode + ", dcs_data=" + this.dcs_data + ", userId=" + this.userId + ", qid=" + this.qid + ", tid=" + this.tid + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        Oversea oversea = this.oversea;
        if (oversea == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oversea.writeToParcel(parcel, i10);
        }
        Data data = this.data;
        if (data == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            data.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.pid);
        Integer num = this.mode;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        DcsData dcsData = this.dcs_data;
        if (dcsData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dcsData.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.userId);
        parcel.writeString(this.qid);
        parcel.writeString(this.tid);
    }

    @Keep
    public static final class Data implements Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new C2613a();
        public int max_tokens;
        public List<Messages> messages;
        public String prompt;
        public boolean stream;

        /* JADX INFO: renamed from: com.artillery.ctc.base.ChatRequestBody$Data$a */
        public static final class C2613a implements Parcelable.Creator<Data> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Data createFromParcel(Parcel parcel) {
                parcel.getClass();
                String string = parcel.readString();
                boolean z10 = parcel.readInt() != 0;
                int i10 = parcel.readInt();
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(Messages.CREATOR.createFromParcel(parcel));
                }
                return new Data(string, z10, i10, arrayList);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Data[] newArray(int i10) {
                return new Data[i10];
            }
        }

        public /* synthetic */ Data(String str, boolean z10, int i10, List list, int i11, C15509j c15509j) {
            this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? true : z10, (i11 & 4) != 0 ? 200 : i10, (i11 & 8) != 0 ? C20803r.m97725l() : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data data, String str, boolean z10, int i10, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = data.prompt;
            }
            if ((i11 & 2) != 0) {
                z10 = data.stream;
            }
            if ((i11 & 4) != 0) {
                i10 = data.max_tokens;
            }
            if ((i11 & 8) != 0) {
                list = data.messages;
            }
            return data.copy(str, z10, i10, list);
        }

        public final String component1() {
            return this.prompt;
        }

        public final boolean component2() {
            return this.stream;
        }

        public final int component3() {
            return this.max_tokens;
        }

        public final List<Messages> component4() {
            return this.messages;
        }

        public final Data copy(String str, boolean z10, int i10, List<Messages> list) {
            str.getClass();
            list.getClass();
            return new Data(str, z10, i10, list);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C15526s.m79938b(this.prompt, data.prompt) && this.stream == data.stream && this.max_tokens == data.max_tokens && C15526s.m79938b(this.messages, data.messages);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            int iHashCode = this.prompt.hashCode() * 31;
            boolean z10 = this.stream;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            return ((((iHashCode + r10) * 31) + Integer.hashCode(this.max_tokens)) * 31) + this.messages.hashCode();
        }

        public String toString() {
            return "Data(prompt=" + this.prompt + ", stream=" + this.stream + ", max_tokens=" + this.max_tokens + ", messages=" + this.messages + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.prompt);
            parcel.writeInt(this.stream ? 1 : 0);
            parcel.writeInt(this.max_tokens);
            List<Messages> list = this.messages;
            parcel.writeInt(list.size());
            Iterator<Messages> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, i10);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Data(String str) {
            this(str, false, 0, null, 14, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Data(String str, boolean z10) {
            this(str, z10, 0, null, 12, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Data(String str, boolean z10, int i10) {
            this(str, z10, i10, null, 8, null);
            str.getClass();
        }

        public Data(String str, boolean z10, int i10, List<Messages> list) {
            str.getClass();
            list.getClass();
            this.prompt = str;
            this.stream = z10;
            this.max_tokens = i10;
            this.messages = list;
        }

        public Data() {
            this(null, false, 0, null, 15, null);
        }
    }

    @Keep
    public static final class DcsData implements Parcelable {
        public static final Parcelable.Creator<DcsData> CREATOR = new C2614a();
        public String didp;
        public String events;

        /* JADX INFO: renamed from: sn */
        public String f12164sn;
        public String text;

        /* JADX INFO: renamed from: com.artillery.ctc.base.ChatRequestBody$DcsData$a */
        public static final class C2614a implements Parcelable.Creator<DcsData> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DcsData createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new DcsData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DcsData[] newArray(int i10) {
                return new DcsData[i10];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ DcsData(String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
            str = (i10 & 1) != 0 ? null : str;
            str2 = (i10 & 2) != 0 ? null : str2;
            str3 = (i10 & 4) != 0 ? "" : str3;
            if ((i10 & 8) != 0) {
                str4 = DeviceUtils.getUniqueDeviceId();
                str4.getClass();
            }
            this(str, str2, str3, str4);
        }

        public static /* synthetic */ DcsData copy$default(DcsData dcsData, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dcsData.text;
            }
            if ((i10 & 2) != 0) {
                str2 = dcsData.didp;
            }
            if ((i10 & 4) != 0) {
                str3 = dcsData.events;
            }
            if ((i10 & 8) != 0) {
                str4 = dcsData.f12164sn;
            }
            return dcsData.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.text;
        }

        public final String component2() {
            return this.didp;
        }

        public final String component3() {
            return this.events;
        }

        public final String component4() {
            return this.f12164sn;
        }

        public final DcsData copy(String str, String str2, String str3, String str4) {
            str3.getClass();
            str4.getClass();
            return new DcsData(str, str2, str3, str4);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DcsData)) {
                return false;
            }
            DcsData dcsData = (DcsData) obj;
            return C15526s.m79938b(this.text, dcsData.text) && C15526s.m79938b(this.didp, dcsData.didp) && C15526s.m79938b(this.events, dcsData.events) && C15526s.m79938b(this.f12164sn, dcsData.f12164sn);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.didp;
            return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.events.hashCode()) * 31) + this.f12164sn.hashCode();
        }

        public String toString() {
            return "DcsData(text=" + this.text + ", didp=" + this.didp + ", events=" + this.events + ", sn=" + this.f12164sn + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.text);
            parcel.writeString(this.didp);
            parcel.writeString(this.events);
            parcel.writeString(this.f12164sn);
        }

        public DcsData(String str) {
            this(str, null, null, null, 14, null);
        }

        public DcsData(String str, String str2) {
            this(str, str2, null, null, 12, null);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public DcsData(String str, String str2, String str3) {
            this(str, str2, str3, null, 8, null);
            str3.getClass();
        }

        public DcsData(String str, String str2, String str3, String str4) {
            str3.getClass();
            str4.getClass();
            this.text = str;
            this.didp = str2;
            this.events = str3;
            this.f12164sn = str4;
        }

        public DcsData() {
            this(null, null, null, null, 15, null);
        }
    }

    @Keep
    public static final class Oversea implements Parcelable {
        public static final Parcelable.Creator<Oversea> CREATOR = new C2616a();
        public Boolean enableContext;
        public Boolean enableSearch;
        public String language;
        public Integer max_tokens;
        public List<Messages> messages;
        public String prompt;
        public String qid;
        public Boolean stream;
        public String system;
        public String userId;

        /* JADX INFO: renamed from: com.artillery.ctc.base.ChatRequestBody$Oversea$a */
        public static final class C2616a implements Parcelable.Creator<Oversea> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Oversea createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i10 = parcel.readInt();
                    arrayList = new ArrayList(i10);
                    for (int i11 = 0; i11 != i10; i11++) {
                        arrayList.add(Messages.CREATOR.createFromParcel(parcel));
                    }
                }
                return new Oversea(string, string2, string3, boolValueOf, numValueOf, arrayList, parcel.readString(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Oversea[] newArray(int i10) {
                return new Oversea[i10];
            }
        }

        public /* synthetic */ Oversea(String str, String str2, String str3, Boolean bool, Integer num, List list, String str4, Boolean bool2, Boolean bool3, String str5, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? Boolean.TRUE : bool, (i10 & 16) != 0 ? 200 : num, (i10 & 32) != 0 ? null : list, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? Boolean.FALSE : bool2, (i10 & 256) != 0 ? Boolean.FALSE : bool3, (i10 & 512) != 0 ? null : str5);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Oversea copy$default(Oversea oversea, String str, String str2, String str3, Boolean bool, Integer num, List list, String str4, Boolean bool2, Boolean bool3, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = oversea.qid;
            }
            if ((i10 & 2) != 0) {
                str2 = oversea.prompt;
            }
            if ((i10 & 4) != 0) {
                str3 = oversea.userId;
            }
            if ((i10 & 8) != 0) {
                bool = oversea.stream;
            }
            if ((i10 & 16) != 0) {
                num = oversea.max_tokens;
            }
            if ((i10 & 32) != 0) {
                list = oversea.messages;
            }
            if ((i10 & 64) != 0) {
                str4 = oversea.language;
            }
            if ((i10 & 128) != 0) {
                bool2 = oversea.enableContext;
            }
            if ((i10 & 256) != 0) {
                bool3 = oversea.enableSearch;
            }
            if ((i10 & 512) != 0) {
                str5 = oversea.system;
            }
            Boolean bool4 = bool3;
            String str6 = str5;
            String str7 = str4;
            Boolean bool5 = bool2;
            Integer num2 = num;
            List list2 = list;
            return oversea.copy(str, str2, str3, bool, num2, list2, str7, bool5, bool4, str6);
        }

        public final String component1() {
            return this.qid;
        }

        public final String component10() {
            return this.system;
        }

        public final String component2() {
            return this.prompt;
        }

        public final String component3() {
            return this.userId;
        }

        public final Boolean component4() {
            return this.stream;
        }

        public final Integer component5() {
            return this.max_tokens;
        }

        public final List<Messages> component6() {
            return this.messages;
        }

        public final String component7() {
            return this.language;
        }

        public final Boolean component8() {
            return this.enableContext;
        }

        public final Boolean component9() {
            return this.enableSearch;
        }

        public final Oversea copy(String str, String str2, String str3, Boolean bool, Integer num, List<Messages> list, String str4, Boolean bool2, Boolean bool3, String str5) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new Oversea(str, str2, str3, bool, num, list, str4, bool2, bool3, str5);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Oversea)) {
                return false;
            }
            Oversea oversea = (Oversea) obj;
            return C15526s.m79938b(this.qid, oversea.qid) && C15526s.m79938b(this.prompt, oversea.prompt) && C15526s.m79938b(this.userId, oversea.userId) && C15526s.m79938b(this.stream, oversea.stream) && C15526s.m79938b(this.max_tokens, oversea.max_tokens) && C15526s.m79938b(this.messages, oversea.messages) && C15526s.m79938b(this.language, oversea.language) && C15526s.m79938b(this.enableContext, oversea.enableContext) && C15526s.m79938b(this.enableSearch, oversea.enableSearch) && C15526s.m79938b(this.system, oversea.system);
        }

        public int hashCode() {
            int iHashCode = ((((this.qid.hashCode() * 31) + this.prompt.hashCode()) * 31) + this.userId.hashCode()) * 31;
            Boolean bool = this.stream;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Integer num = this.max_tokens;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            List<Messages> list = this.messages;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.language;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool2 = this.enableContext;
            int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.enableSearch;
            int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            String str2 = this.system;
            return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Oversea(qid=" + this.qid + ", prompt=" + this.prompt + ", userId=" + this.userId + ", stream=" + this.stream + ", max_tokens=" + this.max_tokens + ", messages=" + this.messages + ", language=" + this.language + ", enableContext=" + this.enableContext + ", enableSearch=" + this.enableSearch + ", system=" + this.system + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.qid);
            parcel.writeString(this.prompt);
            parcel.writeString(this.userId);
            Boolean bool = this.stream;
            if (bool == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(bool.booleanValue() ? 1 : 0);
            }
            Integer num = this.max_tokens;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            List<Messages> list = this.messages;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                Iterator<Messages> it = list.iterator();
                while (it.hasNext()) {
                    it.next().writeToParcel(parcel, i10);
                }
            }
            parcel.writeString(this.language);
            Boolean bool2 = this.enableContext;
            if (bool2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(bool2.booleanValue() ? 1 : 0);
            }
            Boolean bool3 = this.enableSearch;
            if (bool3 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(bool3.booleanValue() ? 1 : 0);
            }
            parcel.writeString(this.system);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Oversea(String str) {
            this(str, null, null, null, null, null, null, null, null, null, 1022, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Oversea(String str, String str2) {
            this(str, str2, null, null, null, null, null, null, null, null, 1020, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Oversea(String str, String str2, String str3) {
            this(str, str2, str3, null, null, null, null, null, null, null, 1016, null);
            str.getClass();
            str2.getClass();
            str3.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Oversea(String str, String str2, String str3, Boolean bool) {
            this(str, str2, str3, bool, null, null, null, null, null, null, 1008, null);
            str.getClass();
            str2.getClass();
            str3.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Oversea(String str, String str2, String str3, Boolean bool, Integer num) {
            this(str, str2, str3, bool, num, null, null, null, null, null, BNDynamicOverlay.Key.ROUTE_EXPLAIN_BUBBLE, null);
            str.getClass();
            str2.getClass();
            str3.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Oversea(String str, String str2, String str3, Boolean bool, Integer num, List<Messages> list) {
            this(str, str2, str3, bool, num, list, null, null, null, null, 960, null);
            str.getClass();
            str2.getClass();
            str3.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Oversea(String str, String str2, String str3, Boolean bool, Integer num, List<Messages> list, String str4) {
            this(str, str2, str3, bool, num, list, str4, null, null, null, 896, null);
            str.getClass();
            str2.getClass();
            str3.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Oversea(String str, String str2, String str3, Boolean bool, Integer num, List<Messages> list, String str4, Boolean bool2) {
            this(str, str2, str3, bool, num, list, str4, bool2, null, null, LogType.UNEXP_OTHER, null);
            str.getClass();
            str2.getClass();
            str3.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Oversea(String str, String str2, String str3, Boolean bool, Integer num, List<Messages> list, String str4, Boolean bool2, Boolean bool3) {
            this(str, str2, str3, bool, num, list, str4, bool2, bool3, null, 512, null);
            str.getClass();
            str2.getClass();
            str3.getClass();
        }

        public Oversea(String str, String str2, String str3, Boolean bool, Integer num, List<Messages> list, String str4, Boolean bool2, Boolean bool3, String str5) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            this.qid = str;
            this.prompt = str2;
            this.userId = str3;
            this.stream = bool;
            this.max_tokens = num;
            this.messages = list;
            this.language = str4;
            this.enableContext = bool2;
            this.enableSearch = bool3;
            this.system = str5;
        }

        public Oversea() {
            this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }
    }

    public ChatRequestBody(Oversea oversea) {
        this(oversea, null, null, null, null, null, null, null, 254, null);
    }

    public ChatRequestBody(Oversea oversea, Data data) {
        this(oversea, data, null, null, null, null, null, null, 252, null);
    }

    public ChatRequestBody(Oversea oversea, Data data, String str) {
        this(oversea, data, str, null, null, null, null, null, 248, null);
    }

    public ChatRequestBody(Oversea oversea, Data data, String str, Integer num) {
        this(oversea, data, str, num, null, null, null, null, 240, null);
    }

    public ChatRequestBody(Oversea oversea, Data data, String str, Integer num, DcsData dcsData) {
        this(oversea, data, str, num, dcsData, null, null, null, 224, null);
    }

    public ChatRequestBody(Oversea oversea, Data data, String str, Integer num, DcsData dcsData, String str2) {
        this(oversea, data, str, num, dcsData, str2, null, null, 192, null);
    }

    public ChatRequestBody(Oversea oversea, Data data, String str, Integer num, DcsData dcsData, String str2, String str3) {
        this(oversea, data, str, num, dcsData, str2, str3, null, 128, null);
    }

    public ChatRequestBody(Oversea oversea, Data data, String str, Integer num, DcsData dcsData, String str2, String str3, String str4) {
        str4.getClass();
        this.oversea = oversea;
        this.data = data;
        this.pid = str;
        this.mode = num;
        this.dcs_data = dcsData;
        this.userId = str2;
        this.qid = str3;
        this.tid = str4;
    }

    public ChatRequestBody() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
