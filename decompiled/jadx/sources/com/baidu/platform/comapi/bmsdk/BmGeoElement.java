package com.baidu.platform.comapi.bmsdk;

import com.baidu.p057b.p058a.C3531m;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyleOption;
import com.baidu.platform.comapi.bmsdk.style.BmTrackStyle;
import com.baidu.platform.comapi.bmsdk.style.C7596a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BmGeoElement extends BmObject {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f36579a = true;

    /* JADX INFO: renamed from: b */
    private final int f36580b;

    /* JADX INFO: renamed from: c */
    private BmLineStyle f36581c;

    /* JADX INFO: renamed from: d */
    private BmTrackStyle f36582d;

    /* JADX INFO: renamed from: e */
    private List<C7591b> f36583e;

    /* JADX INFO: renamed from: f */
    private String f36584f;

    /* JADX INFO: renamed from: g */
    private int f36585g;

    public BmGeoElement() {
        super(70, nativeCreate(0));
        this.f36583e = new ArrayList();
        this.f36580b = 0;
    }

    private static native boolean nativeAddPoint(long j10, double d10, double d11, double d12);

    private static native boolean nativeAddStyleOption(long j10, long j11);

    private static native boolean nativeClearGradientColors(long j10);

    private static native long nativeCreate(int i10);

    private static native boolean nativeDelGradientColors(long j10, int i10);

    private static native boolean nativeRemoveStyleOption(long j10, long j11);

    private static native boolean nativeSetCoordChainHandle(long j10, long j11);

    private static native boolean nativeSetCoordChainType(long j10, int i10);

    private static native boolean nativeSetGradientColors(long j10, int i10, int[] iArr, int i11);

    private static native boolean nativeSetPoints(long j10, double[] dArr, int i10, int i11);

    private static native boolean nativeSetStyle(long j10, long j11);

    private static native boolean nativeSetTrackStyle(long j10, long j11);

    /* JADX INFO: renamed from: a */
    public boolean m40460a(List<C7591b> list) {
        double[] dArr;
        this.f36583e.clear();
        this.f36583e.addAll(list);
        int i10 = 0;
        if (list == null || list.size() <= 0) {
            dArr = null;
        } else {
            int size = list.size() * 2;
            dArr = new double[size];
            while (i10 < list.size()) {
                int i11 = i10 * 2;
                dArr[i11] = list.get(i10).f36627a;
                dArr[i11 + 1] = list.get(i10).f36628b;
                i10++;
            }
            i10 = size;
        }
        return nativeSetPoints(this.nativeInstance, dArr, i10, 2);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40461b(List<C7591b> list) {
        double[] dArr;
        this.f36583e.clear();
        this.f36583e.addAll(list);
        int i10 = 0;
        if (list == null || list.size() <= 0) {
            dArr = null;
        } else {
            int size = list.size() * 3;
            dArr = new double[size];
            for (int i11 = 0; i11 < list.size(); i11++) {
                int i12 = i11 * 3;
                dArr[i12] = list.get(i11).f36627a;
                dArr[i12 + 1] = list.get(i11).f36628b;
                dArr[i12 + 2] = list.get(i11).f36629c;
                if (list.get(i11).f36629c < 0.0d) {
                    return false;
                }
            }
            i10 = size;
        }
        if (f36579a || dArr != null) {
            return nativeSetPoints(this.nativeInstance, dArr, i10, 3);
        }
        C3531m.m15300a();
        return false;
    }

    public BmGeoElement(int i10) {
        super(70, nativeCreate(i10));
        this.f36583e = new ArrayList();
        this.f36580b = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40459a(BmTrackStyle bmTrackStyle) {
        this.f36582d = bmTrackStyle;
        return nativeSetTrackStyle(this.nativeInstance, bmTrackStyle.getNativeInstance());
    }

    /* JADX INFO: renamed from: a */
    public boolean m40458a(BmLineStyleOption bmLineStyleOption) {
        if (bmLineStyleOption == null) {
            return false;
        }
        return nativeAddStyleOption(this.nativeInstance, bmLineStyleOption.getNativeInstance());
    }

    /* JADX INFO: renamed from: a */
    public boolean m40457a(BmLineStyle bmLineStyle) {
        this.f36581c = bmLineStyle;
        return nativeSetStyle(this.nativeInstance, bmLineStyle.getNativeInstance());
    }

    /* JADX INFO: renamed from: a */
    public void m40455a(String str) {
        this.f36584f = str;
    }

    /* JADX INFO: renamed from: a */
    public void m40454a(int i10) {
        this.f36585g = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40456a(int i10, List<Integer> list) {
        int[] iArr;
        int i11 = 0;
        if (list == null || list.size() <= 0) {
            iArr = null;
        } else {
            iArr = new int[list.size()];
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iArr[i11] = C7596a.m40571a(it.next().intValue());
                i11++;
            }
        }
        return nativeSetGradientColors(this.nativeInstance, i10, iArr, i11);
    }
}
