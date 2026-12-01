package com.baidu.platform.comapi.walknavi.p196h;

import android.os.Bundle;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.h.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7751b implements InterfaceC7750a {

    /* JADX INFO: renamed from: a */
    private Bundle f37525a = new Bundle();

    /* JADX INFO: renamed from: a */
    public void m41456a(int i10, int i11, int i12, String str, String str2, String str3) {
        this.f37525a.putInt("start_x", i10);
        this.f37525a.putInt("start_y", i11);
        this.f37525a.putInt("start_cityid", i12);
        this.f37525a.putString("start_floor", str);
        this.f37525a.putString("start_building", str2);
        this.f37525a.putString("start_uid", str3);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: b */
    public void mo41451b(int i10) {
        this.f37525a.putInt("route_data_mode", i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: c */
    public void mo41453c(int i10) {
        this.f37525a.putInt("vehicle", i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: d */
    public void mo41455d(String str) {
        this.f37525a.putString("road_prefer", str);
    }

    /* JADX INFO: renamed from: e */
    public void m41460e(int i10) {
        this.f37525a.putInt("wnavi_extra_mode", i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: b */
    public int[] mo41452b(String str) {
        return this.f37525a.getIntArray(str);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: c */
    public byte[] mo41454c(String str) {
        return this.f37525a.getByteArray(str);
    }

    /* JADX INFO: renamed from: d */
    public void m41459d(int i10) {
        this.f37525a.putInt("launched_from", i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: a */
    public void mo41448a(int i10, int i11, int i12, String str) {
        this.f37525a.putInt("start_x", i10);
        this.f37525a.putInt("start_y", i11);
        this.f37525a.putInt("start_cityid", i12);
        this.f37525a.putString("start_uid", str);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: a */
    public void mo41449a(int[] iArr, int[] iArr2, int[] iArr3, String[] strArr) {
        this.f37525a.putIntArray("end_x", iArr);
        this.f37525a.putIntArray("end_y", iArr2);
        this.f37525a.putIntArray("end_cityid", iArr3);
        this.f37525a.putStringArray("end_uid", strArr);
    }

    /* JADX INFO: renamed from: a */
    public void m41458a(int[] iArr, int[] iArr2, int[] iArr3, String[] strArr, String[] strArr2, String[] strArr3) {
        this.f37525a.putIntArray("end_x", iArr);
        this.f37525a.putIntArray("end_y", iArr2);
        this.f37525a.putIntArray("end_cityid", iArr3);
        this.f37525a.putStringArray("end_floor", strArr);
        this.f37525a.putStringArray("end_building", strArr2);
        this.f37525a.putStringArray("end_uid", strArr3);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: a */
    public void mo41447a(int i10) {
        this.f37525a.putInt("wnavi_mode", i10);
    }

    /* JADX INFO: renamed from: a */
    public void m41457a(byte[] bArr) {
        this.f37525a.putByteArray("route_buff", bArr);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: a */
    public int mo41445a(String str, int i10) {
        return this.f37525a.getInt(str, i10);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: a */
    public String mo41446a(String str, String str2) {
        return this.f37525a.getString(str, str2);
    }

    @Override // com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a
    /* JADX INFO: renamed from: a */
    public String[] mo41450a(String str) {
        return this.f37525a.getStringArray(str);
    }
}
