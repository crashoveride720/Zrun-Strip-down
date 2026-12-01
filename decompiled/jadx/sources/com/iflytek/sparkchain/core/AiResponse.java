package com.iflytek.sparkchain.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class AiResponse {
    private String key;
    private int len;
    private int status;
    private EnumC10778c type;
    private byte[] value;
    private VarType varType;

    private byte[] cut(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public static AiResponse gen(String str, byte[] bArr, EnumC10778c enumC10778c, VarType varType) {
        AiResponse aiResponse = new AiResponse();
        aiResponse.setKey(str);
        aiResponse.setValue(bArr);
        aiResponse.setLen(bArr.length);
        aiResponse.setType(enumC10778c);
        aiResponse.setVarType(varType);
        return aiResponse;
    }

    public String getKey() {
        return this.key;
    }

    public int getLen() {
        return this.len;
    }

    public int getStatus() {
        return this.status;
    }

    public EnumC10778c getType() {
        return this.type;
    }

    public byte[] getValue() {
        return this.value;
    }

    public VarType getVarType() {
        return this.varType;
    }

    public void setKey(byte[] bArr, int i10, int i11) {
        this.key = new String(cut(bArr, i10, i11));
    }

    public void setLen(int i10) {
        this.len = i10;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }

    public void setType(int i10) {
        this.type = EnumC10778c.m61756a(i10);
    }

    public void setValue(byte[] bArr, int i10, int i11) {
        this.value = cut(bArr, i10, i11);
    }

    public void setVarType(VarType varType) {
        this.varType = varType;
    }

    public String toString() {
        return "AiOutput{key='" + this.key + "', value=" + Arrays.toString(this.value) + ", len=" + this.len + ", type=" + this.type + ", status=" + this.status + ", varType=" + this.varType + '}';
    }

    public void setType(EnumC10778c enumC10778c) {
        this.type = enumC10778c;
    }

    public void setValue(byte[] bArr) {
        this.value = bArr;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public static AiResponse gen(String str, String str2) {
        return gen(str, str2.getBytes(), EnumC10778c.TEXT, VarType.STRING);
    }
}
