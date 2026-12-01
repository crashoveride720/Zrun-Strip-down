package com.baidu.platform.comapi.walknavi.p196h;

import android.os.Bundle;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.h.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7753d implements InterfaceC7752c {

    /* JADX INFO: renamed from: a */
    private Bundle f37526a = new Bundle();

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: a */
    public void mo41465a(int i10, int i11, int i12, String str, String str2, String str3) {
        this.f37526a.putInt("start_x", i10);
        this.f37526a.putInt("start_y", i11);
        this.f37526a.putInt("start_cityid", i12);
        this.f37526a.putString("start_floor", str);
        this.f37526a.putString("start_building", str2);
        this.f37526a.putString("start_uid", str3);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: b */
    public void mo41470b(int i10) {
        this.f37526a.putInt("route_data_mode", i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: c */
    public void mo41472c(int i10) {
        this.f37526a.putInt("launched_from", i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: d */
    public void mo41474d(int i10) {
        this.f37526a.putInt("wnavi_extra_mode", i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: b */
    public int[] mo41471b(String str) {
        return this.f37526a.getIntArray(str);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: c */
    public byte[] mo41473c(String str) {
        return this.f37526a.getByteArray(str);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: a */
    public void mo41464a(int i10, int i11, int i12, String str) {
        this.f37526a.putInt("start_x", i10);
        this.f37526a.putInt("start_y", i11);
        this.f37526a.putInt("start_cityid", i12);
        this.f37526a.putString("start_uid", str);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: a */
    public void mo41467a(int[] iArr, int[] iArr2, int[] iArr3, String[] strArr) {
        this.f37526a.putIntArray("end_x", iArr);
        this.f37526a.putIntArray("end_y", iArr2);
        this.f37526a.putIntArray("end_cityid", iArr3);
        this.f37526a.putStringArray("end_uid", strArr);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: a */
    public void mo41468a(int[] iArr, int[] iArr2, int[] iArr3, String[] strArr, String[] strArr2, String[] strArr3) {
        this.f37526a.putIntArray("end_x", iArr);
        this.f37526a.putIntArray("end_y", iArr2);
        this.f37526a.putIntArray("end_cityid", iArr3);
        this.f37526a.putStringArray("end_floor", strArr);
        this.f37526a.putStringArray("end_building", strArr2);
        this.f37526a.putStringArray("end_uid", strArr3);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: a */
    public void mo41463a(int i10) {
        this.f37526a.putInt("wnavi_mode", i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: a */
    public void mo41466a(byte[] bArr) {
        this.f37526a.putByteArray("route_buff", bArr);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: a */
    public int mo41461a(String str, int i10) {
        return this.f37526a.getInt(str, i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: a */
    public String mo41462a(String str, String str2) {
        return this.f37526a.getString(str, str2);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c
    /* JADX INFO: renamed from: a */
    public String[] mo41469a(String str) {
        return this.f37526a.getStringArray(str);
    }
}
