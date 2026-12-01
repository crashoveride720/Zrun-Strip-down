package com.jieli.jl_rcsp.task.contacts;

import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceContacts {

    /* JADX INFO: renamed from: a */
    public short f65182a;

    /* JADX INFO: renamed from: b */
    public String f65183b;

    /* JADX INFO: renamed from: c */
    public String f65184c;

    public DeviceContacts(short s10, String str, String str2) {
        this.f65182a = s10;
        this.f65183b = str;
        this.f65184c = str2;
    }

    public static List<DeviceContacts> fromData(short s10, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length >= 40) {
            for (int i10 = 0; i10 <= bArr.length - 40; i10 += 40) {
                byte[] bArr2 = new byte[20];
                byte[] bArr3 = new byte[20];
                System.arraycopy(bArr, i10, bArr2, 0, 20);
                System.arraycopy(bArr, i10 + 20, bArr3, 0, 20);
                arrayList.add(new DeviceContacts(s10, new String(bArr2).trim(), new String(bArr3).trim()));
            }
        }
        return arrayList;
    }

    public static byte[] getTextData(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        byte[] bytes = str.getBytes();
        while (bytes.length > 20) {
            str = str.substring(0, str.length() - 1);
            bytes = str.getBytes();
        }
        return bytes;
    }

    public static String toString(List<DeviceContacts> list) {
        if (list == null || list.size() < 1) {
            return "no contacts";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<DeviceContacts> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
        }
        return sb2.toString();
    }

    public short getFileId() {
        return this.f65182a;
    }

    public String getMobile() {
        return this.f65184c;
    }

    public String getName() {
        return this.f65183b;
    }

    public void setMobile(String str) {
        this.f65184c = str;
    }

    public void setName(String str) {
        this.f65183b = str;
    }

    public byte[] toData() {
        byte[] textData = getTextData(this.f65183b);
        byte[] textData2 = getTextData(this.f65184c);
        return ByteBuffer.allocate(40).put(textData).put(new byte[20 - textData.length]).put(textData2).put(new byte[20 - textData2.length]).array();
    }

    public String toString() {
        return "DeviceContacts{fileId=" + ((int) this.f65182a) + ", name='" + this.f65183b + "', mobile='" + this.f65184c + "'}";
    }

    public static byte[] toData(List<DeviceContacts> list) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(list.size() * 40);
        Iterator<DeviceContacts> it = list.iterator();
        while (it.hasNext()) {
            byteBufferAllocate.put(it.next().toData());
        }
        return byteBufferAllocate.array();
    }
}
