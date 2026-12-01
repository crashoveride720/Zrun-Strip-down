package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ChatBodyRequest implements Parcelable {
    public static final Parcelable.Creator<ChatBodyRequest> CREATOR = new C2607a();
    public boolean incercept;

    @Keep
    public final String isOpenIncercept;
    public Integer max_tokens;
    public List<Msg> messages;
    public boolean online;
    public String prompt;
    public String qid;
    public Boolean stream;
    public String type;
    public String userId;

    /* JADX INFO: renamed from: com.artillery.ctc.base.ChatBodyRequest$a */
    public static final class C2607a implements Parcelable.Creator<ChatBodyRequest> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChatBodyRequest createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            ArrayList arrayList = null;
            boolean z10 = true;
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                z10 = false;
            }
            if (parcel.readInt() != 0) {
                int i10 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(Msg.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ChatBodyRequest(string, string2, string3, string4, boolValueOf, numValueOf, z10, arrayList, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatBodyRequest[] newArray(int i10) {
            return new ChatBodyRequest[i10];
        }
    }

    public /* synthetic */ ChatBodyRequest(String str, String str2, String str3, String str4, Boolean bool, Integer num, boolean z10, List list, boolean z11, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? Boolean.TRUE : bool, (i10 & 32) != 0 ? 200 : num, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? null : list, (i10 & 256) != 0 ? false : z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatBodyRequest copy$default(ChatBodyRequest chatBodyRequest, String str, String str2, String str3, String str4, Boolean bool, Integer num, boolean z10, List list, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatBodyRequest.prompt;
        }
        if ((i10 & 2) != 0) {
            str2 = chatBodyRequest.type;
        }
        if ((i10 & 4) != 0) {
            str3 = chatBodyRequest.qid;
        }
        if ((i10 & 8) != 0) {
            str4 = chatBodyRequest.userId;
        }
        if ((i10 & 16) != 0) {
            bool = chatBodyRequest.stream;
        }
        if ((i10 & 32) != 0) {
            num = chatBodyRequest.max_tokens;
        }
        if ((i10 & 64) != 0) {
            z10 = chatBodyRequest.incercept;
        }
        if ((i10 & 128) != 0) {
            list = chatBodyRequest.messages;
        }
        if ((i10 & 256) != 0) {
            z11 = chatBodyRequest.online;
        }
        List list2 = list;
        boolean z12 = z11;
        Integer num2 = num;
        boolean z13 = z10;
        Boolean bool2 = bool;
        String str5 = str3;
        return chatBodyRequest.copy(str, str2, str5, str4, bool2, num2, z13, list2, z12);
    }

    public final String component1() {
        return this.prompt;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.qid;
    }

    public final String component4() {
        return this.userId;
    }

    public final Boolean component5() {
        return this.stream;
    }

    public final Integer component6() {
        return this.max_tokens;
    }

    public final boolean component7() {
        return this.incercept;
    }

    public final List<Msg> component8() {
        return this.messages;
    }

    public final boolean component9() {
        return this.online;
    }

    public final ChatBodyRequest copy(String str, String str2, String str3, String str4, Boolean bool, Integer num, boolean z10, List<Msg> list, boolean z11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new ChatBodyRequest(str, str2, str3, str4, bool, num, z10, list, z11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatBodyRequest)) {
            return false;
        }
        ChatBodyRequest chatBodyRequest = (ChatBodyRequest) obj;
        return C15526s.m79938b(this.prompt, chatBodyRequest.prompt) && C15526s.m79938b(this.type, chatBodyRequest.type) && C15526s.m79938b(this.qid, chatBodyRequest.qid) && C15526s.m79938b(this.userId, chatBodyRequest.userId) && C15526s.m79938b(this.stream, chatBodyRequest.stream) && C15526s.m79938b(this.max_tokens, chatBodyRequest.max_tokens) && this.incercept == chatBodyRequest.incercept && C15526s.m79938b(this.messages, chatBodyRequest.messages) && this.online == chatBodyRequest.online;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iHashCode = ((((((this.prompt.hashCode() * 31) + this.type.hashCode()) * 31) + this.qid.hashCode()) * 31) + this.userId.hashCode()) * 31;
        Boolean bool = this.stream;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.max_tokens;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z10 = this.incercept;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = (iHashCode3 + r10) * 31;
        List<Msg> list = this.messages;
        int iHashCode4 = (i10 + (list != null ? list.hashCode() : 0)) * 31;
        boolean z11 = this.online;
        return iHashCode4 + (z11 ? 1 : z11);
    }

    public String toString() {
        return "ChatBodyRequest(prompt=" + this.prompt + ", type=" + this.type + ", qid=" + this.qid + ", userId=" + this.userId + ", stream=" + this.stream + ", max_tokens=" + this.max_tokens + ", incercept=" + this.incercept + ", messages=" + this.messages + ", online=" + this.online + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.prompt);
        parcel.writeString(this.type);
        parcel.writeString(this.qid);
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
        parcel.writeInt(this.incercept ? 1 : 0);
        List<Msg> list = this.messages;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<Msg> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, i10);
            }
        }
        parcel.writeInt(this.online ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatBodyRequest(String str) {
        this(str, null, null, null, null, null, false, null, false, 510, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatBodyRequest(String str, String str2) {
        this(str, str2, null, null, null, null, false, null, false, 508, null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatBodyRequest(String str, String str2, String str3) {
        this(str, str2, str3, null, null, null, false, null, false, 504, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatBodyRequest(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, null, null, false, null, false, 496, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatBodyRequest(String str, String str2, String str3, String str4, Boolean bool) {
        this(str, str2, str3, str4, bool, null, false, null, false, 480, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatBodyRequest(String str, String str2, String str3, String str4, Boolean bool, Integer num) {
        this(str, str2, str3, str4, bool, num, false, null, false, 448, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatBodyRequest(String str, String str2, String str3, String str4, Boolean bool, Integer num, boolean z10) {
        this(str, str2, str3, str4, bool, num, z10, null, false, 384, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatBodyRequest(String str, String str2, String str3, String str4, Boolean bool, Integer num, boolean z10, List<Msg> list) {
        this(str, str2, str3, str4, bool, num, z10, list, false, 256, null);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
    }

    public ChatBodyRequest(String str, String str2, String str3, String str4, Boolean bool, Integer num, boolean z10, List<Msg> list, boolean z11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.prompt = str;
        this.type = str2;
        this.qid = str3;
        this.userId = str4;
        this.stream = bool;
        this.max_tokens = num;
        this.incercept = z10;
        this.messages = list;
        this.online = z11;
        this.isOpenIncercept = z10 ? null : NavigationLuaField.NAVI_LUA_NPC_CLOSE;
    }

    public ChatBodyRequest() {
        this(null, null, null, null, null, null, false, null, false, 511, null);
    }
}
