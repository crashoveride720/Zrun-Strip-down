package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.android.mltcode.paycertification.utils.RandomUtil;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p475m6.C15914c;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ChatPictureRequestBody implements Parcelable {
    public static final Parcelable.Creator<ChatPictureRequestBody> CREATOR = new C2612a();
    public ChatOverseasPictureParams overseas;
    public ChatPictureParams params;
    public String tid;
    public String token;
    public String userId;

    /* JADX INFO: renamed from: com.artillery.ctc.base.ChatPictureRequestBody$a */
    public static final class C2612a implements Parcelable.Creator<ChatPictureRequestBody> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChatPictureRequestBody createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ChatPictureRequestBody(parcel.readInt() == 0 ? null : ChatOverseasPictureParams.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? ChatPictureParams.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatPictureRequestBody[] newArray(int i10) {
            return new ChatPictureRequestBody[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ChatPictureRequestBody(ChatOverseasPictureParams chatOverseasPictureParams, ChatPictureParams chatPictureParams, String str, String str2, String str3, int i10, C15509j c15509j) {
        chatOverseasPictureParams = (i10 & 1) != 0 ? null : chatOverseasPictureParams;
        chatPictureParams = (i10 & 2) != 0 ? null : chatPictureParams;
        if ((i10 & 4) != 0) {
            str = C15914c.m81357c(RandomUtil.BASE_CHAR, 5);
            str.getClass();
        }
        if ((i10 & 8) != 0) {
            str2 = C15914c.m81357c(RandomUtil.BASE_CHAR, 16);
            str2.getClass();
        }
        this(chatOverseasPictureParams, chatPictureParams, str, str2, (i10 & 16) != 0 ? "" : str3);
    }

    public static /* synthetic */ ChatPictureRequestBody copy$default(ChatPictureRequestBody chatPictureRequestBody, ChatOverseasPictureParams chatOverseasPictureParams, ChatPictureParams chatPictureParams, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            chatOverseasPictureParams = chatPictureRequestBody.overseas;
        }
        if ((i10 & 2) != 0) {
            chatPictureParams = chatPictureRequestBody.params;
        }
        if ((i10 & 4) != 0) {
            str = chatPictureRequestBody.userId;
        }
        if ((i10 & 8) != 0) {
            str2 = chatPictureRequestBody.token;
        }
        if ((i10 & 16) != 0) {
            str3 = chatPictureRequestBody.tid;
        }
        String str4 = str3;
        String str5 = str;
        return chatPictureRequestBody.copy(chatOverseasPictureParams, chatPictureParams, str5, str2, str4);
    }

    public final ChatOverseasPictureParams component1() {
        return this.overseas;
    }

    public final ChatPictureParams component2() {
        return this.params;
    }

    public final String component3() {
        return this.userId;
    }

    public final String component4() {
        return this.token;
    }

    public final String component5() {
        return this.tid;
    }

    public final ChatPictureRequestBody copy(ChatOverseasPictureParams chatOverseasPictureParams, ChatPictureParams chatPictureParams, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new ChatPictureRequestBody(chatOverseasPictureParams, chatPictureParams, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatPictureRequestBody)) {
            return false;
        }
        ChatPictureRequestBody chatPictureRequestBody = (ChatPictureRequestBody) obj;
        return C15526s.m79938b(this.overseas, chatPictureRequestBody.overseas) && C15526s.m79938b(this.params, chatPictureRequestBody.params) && C15526s.m79938b(this.userId, chatPictureRequestBody.userId) && C15526s.m79938b(this.token, chatPictureRequestBody.token) && C15526s.m79938b(this.tid, chatPictureRequestBody.tid);
    }

    public int hashCode() {
        ChatOverseasPictureParams chatOverseasPictureParams = this.overseas;
        int iHashCode = (chatOverseasPictureParams == null ? 0 : chatOverseasPictureParams.hashCode()) * 31;
        ChatPictureParams chatPictureParams = this.params;
        return ((((((iHashCode + (chatPictureParams != null ? chatPictureParams.hashCode() : 0)) * 31) + this.userId.hashCode()) * 31) + this.token.hashCode()) * 31) + this.tid.hashCode();
    }

    public String toString() {
        return "ChatPictureRequestBody(overseas=" + this.overseas + ", params=" + this.params + ", userId=" + this.userId + ", token=" + this.token + ", tid=" + this.tid + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        ChatOverseasPictureParams chatOverseasPictureParams = this.overseas;
        if (chatOverseasPictureParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            chatOverseasPictureParams.writeToParcel(parcel, i10);
        }
        ChatPictureParams chatPictureParams = this.params;
        if (chatPictureParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            chatPictureParams.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.userId);
        parcel.writeString(this.token);
        parcel.writeString(this.tid);
    }

    @Keep
    public static final class ChatPictureParams implements Parcelable {
        public static final Parcelable.Creator<ChatPictureParams> CREATOR = new C2611a();
        public int batchSize;
        public int height;
        public String query;
        public String style;
        public String tag;
        public int width;

        /* JADX INFO: renamed from: com.artillery.ctc.base.ChatPictureRequestBody$ChatPictureParams$a */
        public static final class C2611a implements Parcelable.Creator<ChatPictureParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ChatPictureParams createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new ChatPictureParams(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ChatPictureParams[] newArray(int i10) {
                return new ChatPictureParams[i10];
            }
        }

        public /* synthetic */ ChatPictureParams(String str, String str2, int i10, int i11, int i12, String str3, int i13, C15509j c15509j) {
            this((i13 & 1) != 0 ? "" : str, (i13 & 2) != 0 ? "101" : str2, (i13 & 4) != 0 ? 512 : i10, (i13 & 8) != 0 ? 512 : i11, (i13 & 16) != 0 ? 1 : i12, (i13 & 32) != 0 ? null : str3);
        }

        public static /* synthetic */ ChatPictureParams copy$default(ChatPictureParams chatPictureParams, String str, String str2, int i10, int i11, int i12, String str3, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                str = chatPictureParams.query;
            }
            if ((i13 & 2) != 0) {
                str2 = chatPictureParams.style;
            }
            if ((i13 & 4) != 0) {
                i10 = chatPictureParams.width;
            }
            if ((i13 & 8) != 0) {
                i11 = chatPictureParams.height;
            }
            if ((i13 & 16) != 0) {
                i12 = chatPictureParams.batchSize;
            }
            if ((i13 & 32) != 0) {
                str3 = chatPictureParams.tag;
            }
            int i14 = i12;
            String str4 = str3;
            return chatPictureParams.copy(str, str2, i10, i11, i14, str4);
        }

        public final String component1() {
            return this.query;
        }

        public final String component2() {
            return this.style;
        }

        public final int component3() {
            return this.width;
        }

        public final int component4() {
            return this.height;
        }

        public final int component5() {
            return this.batchSize;
        }

        public final String component6() {
            return this.tag;
        }

        public final ChatPictureParams copy(String str, String str2, int i10, int i11, int i12, String str3) {
            str.getClass();
            str2.getClass();
            return new ChatPictureParams(str, str2, i10, i11, i12, str3);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChatPictureParams)) {
                return false;
            }
            ChatPictureParams chatPictureParams = (ChatPictureParams) obj;
            return C15526s.m79938b(this.query, chatPictureParams.query) && C15526s.m79938b(this.style, chatPictureParams.style) && this.width == chatPictureParams.width && this.height == chatPictureParams.height && this.batchSize == chatPictureParams.batchSize && C15526s.m79938b(this.tag, chatPictureParams.tag);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.query.hashCode() * 31) + this.style.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.batchSize)) * 31;
            String str = this.tag;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ChatPictureParams(query=" + this.query + ", style=" + this.style + ", width=" + this.width + ", height=" + this.height + ", batchSize=" + this.batchSize + ", tag=" + this.tag + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.query);
            parcel.writeString(this.style);
            parcel.writeInt(this.width);
            parcel.writeInt(this.height);
            parcel.writeInt(this.batchSize);
            parcel.writeString(this.tag);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatPictureParams(String str) {
            this(str, null, 0, 0, 0, null, 62, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatPictureParams(String str, String str2) {
            this(str, str2, 0, 0, 0, null, 60, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatPictureParams(String str, String str2, int i10) {
            this(str, str2, i10, 0, 0, null, 56, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatPictureParams(String str, String str2, int i10, int i11) {
            this(str, str2, i10, i11, 0, null, 48, null);
            str.getClass();
            str2.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatPictureParams(String str, String str2, int i10, int i11, int i12) {
            this(str, str2, i10, i11, i12, null, 32, null);
            str.getClass();
            str2.getClass();
        }

        public ChatPictureParams(String str, String str2, int i10, int i11, int i12, String str3) {
            str.getClass();
            str2.getClass();
            this.query = str;
            this.style = str2;
            this.width = i10;
            this.height = i11;
            this.batchSize = i12;
            this.tag = str3;
        }

        public ChatPictureParams() {
            this(null, null, 0, 0, 0, null, 63, null);
        }
    }

    public ChatPictureRequestBody(ChatOverseasPictureParams chatOverseasPictureParams) {
        this(chatOverseasPictureParams, null, null, null, null, 30, null);
    }

    public ChatPictureRequestBody(ChatOverseasPictureParams chatOverseasPictureParams, ChatPictureParams chatPictureParams) {
        this(chatOverseasPictureParams, chatPictureParams, null, null, null, 28, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatPictureRequestBody(ChatOverseasPictureParams chatOverseasPictureParams, ChatPictureParams chatPictureParams, String str) {
        this(chatOverseasPictureParams, chatPictureParams, str, null, null, 24, null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatPictureRequestBody(ChatOverseasPictureParams chatOverseasPictureParams, ChatPictureParams chatPictureParams, String str, String str2) {
        this(chatOverseasPictureParams, chatPictureParams, str, str2, null, 16, null);
        str.getClass();
        str2.getClass();
    }

    public ChatPictureRequestBody(ChatOverseasPictureParams chatOverseasPictureParams, ChatPictureParams chatPictureParams, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.overseas = chatOverseasPictureParams;
        this.params = chatPictureParams;
        this.userId = str;
        this.token = str2;
        this.tid = str3;
    }

    public ChatPictureRequestBody() {
        this(null, null, null, null, null, 31, null);
    }

    @Keep
    public static final class ChatOverseasPictureParams implements Parcelable {
        public static final Parcelable.Creator<ChatOverseasPictureParams> CREATOR = new C2610a();
        public Integer change_degree;
        public Integer height;
        public String image;
        public Integer image_num;
        public String language;
        public Integer oversea;
        public String pdf_file;
        public String pdf_file_num;
        public String prompt;
        public Integer resizeHeight;
        public Integer resizeWidth;
        public String style;
        public String url;
        public Integer width;

        /* JADX INFO: renamed from: com.artillery.ctc.base.ChatPictureRequestBody$ChatOverseasPictureParams$a */
        public static final class C2610a implements Parcelable.Creator<ChatOverseasPictureParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ChatOverseasPictureParams createFromParcel(Parcel parcel) {
                parcel.getClass();
                String string = parcel.readString();
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Integer numValueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Integer numValueOf5 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string2 = parcel.readString();
                Integer num = numValueOf2;
                Integer num2 = numValueOf3;
                Integer num3 = numValueOf4;
                Integer num4 = numValueOf5;
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                Integer numValueOf6 = null;
                String string6 = parcel.readString();
                Integer numValueOf7 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string7 = parcel.readString();
                if (parcel.readInt() != 0) {
                    numValueOf6 = Integer.valueOf(parcel.readInt());
                }
                return new ChatOverseasPictureParams(string, numValueOf, num, num2, num3, num4, string2, string3, string4, string5, string6, numValueOf7, string7, numValueOf6);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ChatOverseasPictureParams[] newArray(int i10) {
                return new ChatOverseasPictureParams[i10];
            }
        }

        public /* synthetic */ ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2, String str3, String str4, String str5, String str6, Integer num6, String str7, Integer num7, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : num3, (i10 & 16) != 0 ? null : num4, (i10 & 32) != 0 ? null : num5, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? null : str4, (i10 & 512) != 0 ? null : str5, (i10 & 1024) != 0 ? null : str6, (i10 & 2048) != 0 ? null : num6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : num7);
        }

        public final String component1() {
            return this.prompt;
        }

        public final String component10() {
            return this.pdf_file;
        }

        public final String component11() {
            return this.pdf_file_num;
        }

        public final Integer component12() {
            return this.change_degree;
        }

        public final String component13() {
            return this.language;
        }

        public final Integer component14() {
            return this.oversea;
        }

        public final Integer component2() {
            return this.resizeWidth;
        }

        public final Integer component3() {
            return this.resizeHeight;
        }

        public final Integer component4() {
            return this.width;
        }

        public final Integer component5() {
            return this.height;
        }

        public final Integer component6() {
            return this.image_num;
        }

        public final String component7() {
            return this.image;
        }

        public final String component8() {
            return this.style;
        }

        public final String component9() {
            return this.url;
        }

        public final ChatOverseasPictureParams copy(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2, String str3, String str4, String str5, String str6, Integer num6, String str7, Integer num7) {
            str.getClass();
            return new ChatOverseasPictureParams(str, num, num2, num3, num4, num5, str2, str3, str4, str5, str6, num6, str7, num7);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChatOverseasPictureParams)) {
                return false;
            }
            ChatOverseasPictureParams chatOverseasPictureParams = (ChatOverseasPictureParams) obj;
            return C15526s.m79938b(this.prompt, chatOverseasPictureParams.prompt) && C15526s.m79938b(this.resizeWidth, chatOverseasPictureParams.resizeWidth) && C15526s.m79938b(this.resizeHeight, chatOverseasPictureParams.resizeHeight) && C15526s.m79938b(this.width, chatOverseasPictureParams.width) && C15526s.m79938b(this.height, chatOverseasPictureParams.height) && C15526s.m79938b(this.image_num, chatOverseasPictureParams.image_num) && C15526s.m79938b(this.image, chatOverseasPictureParams.image) && C15526s.m79938b(this.style, chatOverseasPictureParams.style) && C15526s.m79938b(this.url, chatOverseasPictureParams.url) && C15526s.m79938b(this.pdf_file, chatOverseasPictureParams.pdf_file) && C15526s.m79938b(this.pdf_file_num, chatOverseasPictureParams.pdf_file_num) && C15526s.m79938b(this.change_degree, chatOverseasPictureParams.change_degree) && C15526s.m79938b(this.language, chatOverseasPictureParams.language) && C15526s.m79938b(this.oversea, chatOverseasPictureParams.oversea);
        }

        public int hashCode() {
            int iHashCode = this.prompt.hashCode() * 31;
            Integer num = this.resizeWidth;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.resizeHeight;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.width;
            int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.height;
            int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
            Integer num5 = this.image_num;
            int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
            String str = this.image;
            int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.style;
            int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.url;
            int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.pdf_file;
            int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.pdf_file_num;
            int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Integer num6 = this.change_degree;
            int iHashCode12 = (iHashCode11 + (num6 == null ? 0 : num6.hashCode())) * 31;
            String str6 = this.language;
            int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Integer num7 = this.oversea;
            return iHashCode13 + (num7 != null ? num7.hashCode() : 0);
        }

        public String toString() {
            return "ChatOverseasPictureParams(prompt=" + this.prompt + ", resizeWidth=" + this.resizeWidth + ", resizeHeight=" + this.resizeHeight + ", width=" + this.width + ", height=" + this.height + ", image_num=" + this.image_num + ", image=" + this.image + ", style=" + this.style + ", url=" + this.url + ", pdf_file=" + this.pdf_file + ", pdf_file_num=" + this.pdf_file_num + ", change_degree=" + this.change_degree + ", language=" + this.language + ", oversea=" + this.oversea + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeString(this.prompt);
            Integer num = this.resizeWidth;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            Integer num2 = this.resizeHeight;
            if (num2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num2.intValue());
            }
            Integer num3 = this.width;
            if (num3 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num3.intValue());
            }
            Integer num4 = this.height;
            if (num4 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num4.intValue());
            }
            Integer num5 = this.image_num;
            if (num5 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num5.intValue());
            }
            parcel.writeString(this.image);
            parcel.writeString(this.style);
            parcel.writeString(this.url);
            parcel.writeString(this.pdf_file);
            parcel.writeString(this.pdf_file_num);
            Integer num6 = this.change_degree;
            if (num6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num6.intValue());
            }
            parcel.writeString(this.language);
            Integer num7 = this.oversea;
            if (num7 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num7.intValue());
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str) {
            this(str, null, null, null, null, null, null, null, null, null, null, null, null, null, 16382, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num) {
            this(str, num, null, null, null, null, null, null, null, null, null, null, null, null, 16380, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2) {
            this(str, num, num2, null, null, null, null, null, null, null, null, null, null, null, 16376, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3) {
            this(str, num, num2, num3, null, null, null, null, null, null, null, null, null, null, 16368, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4) {
            this(str, num, num2, num3, num4, null, null, null, null, null, null, null, null, null, 16352, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
            this(str, num, num2, num3, num4, num5, null, null, null, null, null, null, null, null, 16320, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2) {
            this(str, num, num2, num3, num4, num5, str2, null, null, null, null, null, null, null, 16256, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2, String str3) {
            this(str, num, num2, num3, num4, num5, str2, str3, null, null, null, null, null, null, 16128, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2, String str3, String str4) {
            this(str, num, num2, num3, num4, num5, str2, str3, str4, null, null, null, null, null, 15872, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2, String str3, String str4, String str5) {
            this(str, num, num2, num3, num4, num5, str2, str3, str4, str5, null, null, null, null, 15360, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2, String str3, String str4, String str5, String str6) {
            this(str, num, num2, num3, num4, num5, str2, str3, str4, str5, str6, null, null, null, 14336, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2, String str3, String str4, String str5, String str6, Integer num6) {
            this(str, num, num2, num3, num4, num5, str2, str3, str4, str5, str6, num6, null, null, 12288, null);
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2, String str3, String str4, String str5, String str6, Integer num6, String str7) {
            this(str, num, num2, num3, num4, num5, str2, str3, str4, str5, str6, num6, str7, null, 8192, null);
            str.getClass();
        }

        public ChatOverseasPictureParams(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str2, String str3, String str4, String str5, String str6, Integer num6, String str7, Integer num7) {
            str.getClass();
            this.prompt = str;
            this.resizeWidth = num;
            this.resizeHeight = num2;
            this.width = num3;
            this.height = num4;
            this.image_num = num5;
            this.image = str2;
            this.style = str3;
            this.url = str4;
            this.pdf_file = str5;
            this.pdf_file_num = str6;
            this.change_degree = num6;
            this.language = str7;
            this.oversea = num7;
        }

        public ChatOverseasPictureParams() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }
    }
}
