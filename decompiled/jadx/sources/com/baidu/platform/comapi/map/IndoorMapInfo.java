package com.baidu.platform.comapi.map;

import android.text.TextUtils;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class IndoorMapInfo implements Serializable {

    /* JADX INFO: renamed from: a */
    private String f36800a;

    /* JADX INFO: renamed from: b */
    private String f36801b;

    /* JADX INFO: renamed from: c */
    private String[] f36802c;

    /* JADX INFO: renamed from: d */
    private int[] f36803d;

    /* JADX INFO: renamed from: e */
    private int f36804e;

    /* JADX INFO: renamed from: f */
    private int f36805f;

    /* JADX INFO: renamed from: g */
    private String f36806g;

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i10, int i11, String str3) {
        this.f36800a = str;
        this.f36801b = str2;
        this.f36804e = i10;
        this.f36805f = i11;
        if (strArr != null) {
            String[] strArr2 = (String[]) Array.newInstance((Class<?>) String.class, strArr.length);
            this.f36802c = strArr2;
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        }
        if (iArr != null) {
            int[] iArr2 = new int[iArr.length];
            this.f36803d = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        }
        this.f36806g = str3;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IndoorMapInfo)) {
            return false;
        }
        IndoorMapInfo indoorMapInfo = (IndoorMapInfo) obj;
        if (TextUtils.equals(this.f36800a, indoorMapInfo.f36800a) && TextUtils.equals(this.f36801b, indoorMapInfo.f36801b) && Arrays.equals(this.f36802c, indoorMapInfo.f36802c)) {
            return Arrays.equals(this.f36803d, indoorMapInfo.f36803d);
        }
        return false;
    }

    public String getBuildingId() {
        return this.f36800a;
    }

    public final int[] getFloorAttribute() {
        return this.f36803d;
    }

    public String getFloorId() {
        return this.f36801b;
    }

    public final String[] getFloorList() {
        return this.f36802c;
    }

    public String getIdrSearch() {
        return this.f36806g;
    }

    public int getIdrguide() {
        return this.f36805f;
    }

    public int getIndoorType() {
        return this.f36804e;
    }

    public String toString() {
        return "IndoorMapInfo:building_id:" + this.f36800a + ";floor_id:" + this.f36801b + ";indoor_type:" + this.f36804e + ";floor_list:" + Arrays.toString(this.f36802c) + ";floor_attribute:" + Arrays.toString(this.f36803d);
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i10) {
        this(str, str2, strArr, iArr, i10, 0, "");
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i10, int i11) {
        this(str, str2, strArr, iArr, i10, i11, "");
    }

    public IndoorMapInfo(String str, String str2) {
        this.f36800a = str;
        this.f36801b = str2;
    }
}
