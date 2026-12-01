package com.baidu.platform.comapi.walknavi.segmentbrowse.widget;

import com.baidu.platform.comapi.wnplatform.p209d.C7799a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.segmentbrowse.widget.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7773c {

    /* JADX INFO: renamed from: a */
    public int[] f37793a;

    /* JADX INFO: renamed from: b */
    public int[] f37794b;

    /* JADX INFO: renamed from: c */
    public char[] f37795c;

    /* JADX INFO: renamed from: d */
    public int[] f37796d;

    public C7773c(char[] cArr, int[] iArr) {
        this.f37795c = cArr;
        this.f37796d = iArr;
        this.f37793a = new int[cArr.length];
        this.f37794b = new int[cArr.length];
    }

    /* JADX INFO: renamed from: a */
    public static C7773c m41766a(C7773c c7773c, C7773c c7773c2) {
        int[] iArr = c7773c.f37793a;
        int length = iArr.length;
        int[] iArr2 = c7773c2.f37793a;
        int[] iArr3 = new int[length + iArr2.length];
        int[] iArr4 = new int[iArr.length + iArr2.length];
        char[] cArr = new char[iArr.length + iArr2.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr5 = c7773c.f37793a;
            if (i11 >= iArr5.length) {
                break;
            }
            iArr3[i11] = iArr5[i11];
            iArr4[i11] = c7773c.f37794b[i11];
            cArr[i11] = c7773c.f37795c[i11];
            i11++;
        }
        while (true) {
            int[] iArr6 = c7773c2.f37793a;
            if (i10 >= iArr6.length) {
                return new C7773c(cArr, iArr3, iArr4);
            }
            int[] iArr7 = c7773c.f37793a;
            iArr3[iArr7.length + i10] = iArr6[i10];
            iArr4[iArr7.length + i10] = c7773c2.f37794b[i10];
            cArr[iArr7.length + i10] = c7773c2.f37795c[i10];
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C7773c m41767b(C7773c c7773c, int i10) {
        int length = c7773c.f37795c.length - i10;
        C7799a.m42015a("yang11", "getTail originLen:" + c7773c.f37795c.length);
        C7799a.m42015a("yang11", "getTail tailLen:" + length);
        int[] iArr = new int[length];
        int[] iArr2 = new int[length];
        char[] cArr = new char[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i10 + i11;
            iArr[i11] = c7773c.f37793a[i12];
            iArr2[i11] = c7773c.f37794b[i12];
            cArr[i11] = c7773c.f37795c[i12];
        }
        return new C7773c(cArr, iArr, iArr2);
    }

    public C7773c(char[] cArr, int[] iArr, int[] iArr2) {
        this.f37793a = iArr;
        this.f37794b = iArr2;
        this.f37795c = cArr;
        this.f37796d = new int[cArr.length];
    }

    /* JADX INFO: renamed from: a */
    public C7773c m41768a() throws CloneNotSupportedException {
        int[] iArr = this.f37793a;
        int[] iArr2 = new int[iArr.length];
        int[] iArr3 = new int[iArr.length];
        char[] cArr = new char[iArr.length];
        int[] iArr4 = new int[this.f37795c.length];
        int[] iArr5 = (int[]) iArr.clone();
        int[] iArr6 = (int[]) this.f37794b.clone();
        char[] cArr2 = (char[]) this.f37795c.clone();
        this.f37796d.clone();
        return new C7773c(cArr2, iArr5, iArr6);
    }

    /* JADX INFO: renamed from: a */
    public static C7773c m41765a(C7773c c7773c, int i10) {
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        char[] cArr = new char[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = c7773c.f37793a[i11];
            iArr2[i11] = c7773c.f37794b[i11];
            cArr[i11] = c7773c.f37795c[i11];
        }
        return new C7773c(cArr, iArr, iArr2);
    }
}
