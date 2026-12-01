package com.qix.library.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class AIFunctionReturn implements Parcelable {
    public static final Parcelable.Creator<AIFunctionReturn> CREATOR = new Parcelable.Creator<AIFunctionReturn>() { // from class: com.qix.library.bean.AIFunctionReturn.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIFunctionReturn createFromParcel(Parcel parcel) {
            return new AIFunctionReturn(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIFunctionReturn[] newArray(int i10) {
            return new AIFunctionReturn[i10];
        }
    };
    private boolean isSupportAIChat;
    private boolean isSupportAIRecord;
    private boolean isSupportChatgpt;
    private boolean isSupportDeepSeek;
    private boolean isSupportDoubao;
    private boolean isSupportInterpretation;
    private boolean isSupportNewAIRecord;
    private boolean isSupportQwen;
    private boolean isSupportSchedule;
    private int provider;

    public AIFunctionReturn(Parcel parcel) {
        this.provider = parcel.readInt();
        this.isSupportAIChat = parcel.readByte() != 0;
        this.isSupportAIRecord = parcel.readByte() != 0;
        this.isSupportInterpretation = parcel.readByte() != 0;
        this.isSupportChatgpt = parcel.readByte() != 0;
        this.isSupportDeepSeek = parcel.readByte() != 0;
        this.isSupportDoubao = parcel.readByte() != 0;
        this.isSupportSchedule = parcel.readByte() != 0;
        this.isSupportQwen = parcel.readByte() != 0;
        this.isSupportNewAIRecord = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getProvider() {
        return this.provider;
    }

    public boolean isSupportAIChat() {
        return this.isSupportAIChat;
    }

    public boolean isSupportAIRecord() {
        return this.isSupportAIRecord;
    }

    public boolean isSupportChatgpt() {
        return this.isSupportChatgpt;
    }

    public boolean isSupportDeepSeek() {
        return this.isSupportDeepSeek;
    }

    public boolean isSupportDoubao() {
        return this.isSupportDoubao;
    }

    public boolean isSupportInterpretation() {
        return this.isSupportInterpretation;
    }

    public boolean isSupportNewAIRecord() {
        return this.isSupportNewAIRecord;
    }

    public boolean isSupportQwen() {
        return this.isSupportQwen;
    }

    public boolean isSupportSchedule() {
        return this.isSupportSchedule;
    }

    public void setProvider(int i10) {
        this.provider = i10;
    }

    public void setSupportAIChat(boolean z10) {
        this.isSupportAIChat = z10;
    }

    public void setSupportAIRecord(boolean z10) {
        this.isSupportAIRecord = z10;
    }

    public void setSupportChatgpt(boolean z10) {
        this.isSupportChatgpt = z10;
    }

    public void setSupportDeepSeek(boolean z10) {
        this.isSupportDeepSeek = z10;
    }

    public void setSupportDoubao(boolean z10) {
        this.isSupportDoubao = z10;
    }

    public void setSupportInterpretation(boolean z10) {
        this.isSupportInterpretation = z10;
    }

    public void setSupportNewAIRecord(boolean z10) {
        this.isSupportNewAIRecord = z10;
    }

    public void setSupportQwen(boolean z10) {
        this.isSupportQwen = z10;
    }

    public void setSupportSchedule(boolean z10) {
        this.isSupportSchedule = z10;
    }

    public String toString() {
        return "AIFunctionReturn{provider=" + this.provider + ", isSupportAIChat=" + this.isSupportAIChat + ", isSupportAIRecord=" + this.isSupportAIRecord + ", isSupportInterpretation=" + this.isSupportInterpretation + ", isSupportChatgpt=" + this.isSupportChatgpt + ", isSupportDeepSeek=" + this.isSupportDeepSeek + ", isSupportDoubao=" + this.isSupportDoubao + ", isSupportSchedule=" + this.isSupportSchedule + ", isSupportQwen=" + this.isSupportQwen + ", isSupportNewAIRecord=" + this.isSupportNewAIRecord + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.provider);
        parcel.writeByte(this.isSupportAIChat ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportAIRecord ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportInterpretation ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportChatgpt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportDeepSeek ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportDoubao ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportSchedule ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportQwen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSupportNewAIRecord ? (byte) 1 : (byte) 0);
    }

    public AIFunctionReturn(int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.provider = i10;
        this.isSupportAIChat = z10;
        this.isSupportAIRecord = z11;
        this.isSupportInterpretation = z12;
        this.isSupportChatgpt = z13;
        this.isSupportDeepSeek = z14;
        this.isSupportDoubao = z15;
        this.isSupportSchedule = z16;
        this.isSupportQwen = z17;
        this.isSupportNewAIRecord = z18;
    }
}
