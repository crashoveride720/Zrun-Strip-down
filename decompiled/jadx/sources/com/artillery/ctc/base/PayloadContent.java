package com.artillery.ctc.base;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class PayloadContent {
    private final AudioItemModel audioItem;
    private final String content;
    private final ImageInfo image;
    private final LinkInfo link;
    private final String title;
    private final String token;
    private final String type;

    public PayloadContent(String str, ImageInfo imageInfo, LinkInfo linkInfo, String str2, String str3, String str4, AudioItemModel audioItemModel) {
        imageInfo.getClass();
        linkInfo.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.content = str;
        this.image = imageInfo;
        this.link = linkInfo;
        this.title = str2;
        this.token = str3;
        this.type = str4;
        this.audioItem = audioItemModel;
    }

    public static /* synthetic */ PayloadContent copy$default(PayloadContent payloadContent, String str, ImageInfo imageInfo, LinkInfo linkInfo, String str2, String str3, String str4, AudioItemModel audioItemModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = payloadContent.content;
        }
        if ((i10 & 2) != 0) {
            imageInfo = payloadContent.image;
        }
        if ((i10 & 4) != 0) {
            linkInfo = payloadContent.link;
        }
        if ((i10 & 8) != 0) {
            str2 = payloadContent.title;
        }
        if ((i10 & 16) != 0) {
            str3 = payloadContent.token;
        }
        if ((i10 & 32) != 0) {
            str4 = payloadContent.type;
        }
        if ((i10 & 64) != 0) {
            audioItemModel = payloadContent.audioItem;
        }
        String str5 = str4;
        AudioItemModel audioItemModel2 = audioItemModel;
        String str6 = str3;
        LinkInfo linkInfo2 = linkInfo;
        return payloadContent.copy(str, imageInfo, linkInfo2, str2, str6, str5, audioItemModel2);
    }

    public final String component1() {
        return this.content;
    }

    public final ImageInfo component2() {
        return this.image;
    }

    public final LinkInfo component3() {
        return this.link;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.token;
    }

    public final String component6() {
        return this.type;
    }

    public final AudioItemModel component7() {
        return this.audioItem;
    }

    public final PayloadContent copy(String str, ImageInfo imageInfo, LinkInfo linkInfo, String str2, String str3, String str4, AudioItemModel audioItemModel) {
        imageInfo.getClass();
        linkInfo.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new PayloadContent(str, imageInfo, linkInfo, str2, str3, str4, audioItemModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayloadContent)) {
            return false;
        }
        PayloadContent payloadContent = (PayloadContent) obj;
        return C15526s.m79938b(this.content, payloadContent.content) && C15526s.m79938b(this.image, payloadContent.image) && C15526s.m79938b(this.link, payloadContent.link) && C15526s.m79938b(this.title, payloadContent.title) && C15526s.m79938b(this.token, payloadContent.token) && C15526s.m79938b(this.type, payloadContent.type) && C15526s.m79938b(this.audioItem, payloadContent.audioItem);
    }

    public final AudioItemModel getAudioItem() {
        return this.audioItem;
    }

    public final String getContent() {
        return this.content;
    }

    public final ImageInfo getImage() {
        return this.image;
    }

    public final LinkInfo getLink() {
        return this.link;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + this.image.hashCode()) * 31) + this.link.hashCode()) * 31) + this.title.hashCode()) * 31) + this.token.hashCode()) * 31) + this.type.hashCode()) * 31;
        AudioItemModel audioItemModel = this.audioItem;
        return iHashCode + (audioItemModel != null ? audioItemModel.hashCode() : 0);
    }

    public String toString() {
        return "PayloadContent(content=" + this.content + ", image=" + this.image + ", link=" + this.link + ", title=" + this.title + ", token=" + this.token + ", type=" + this.type + ", audioItem=" + this.audioItem + ')';
    }
}
