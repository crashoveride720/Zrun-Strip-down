package com.baidu.p055ar;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.baidu.ar.hk */
/* JADX INFO: loaded from: classes.dex */
public class C3186hk implements Parcelable {
    public static final Parcelable.Creator<C3186hk> CREATOR = new Parcelable.Creator<C3186hk>() { // from class: com.baidu.ar.hk.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public C3186hk[] newArray(int i10) {
            return new C3186hk[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3186hk createFromParcel(Parcel parcel) {
            C3186hk c3186hk = new C3186hk();
            c3186hk.f15084wg = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.arKey = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15083nV = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15085wh = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15086wi = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15087wj = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15088wk = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15089wl = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15090wm = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15091wn = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.tag = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15092wo = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15093wp = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15094wq = (String) parcel.readValue(String.class.getClassLoader());
            c3186hk.f15095wr = (String) parcel.readValue(String.class.getClassLoader());
            return c3186hk;
        }
    };
    private String arKey;

    /* JADX INFO: renamed from: nV */
    private String f15083nV;
    private String tag;

    /* JADX INFO: renamed from: wg */
    private String f15084wg;

    /* JADX INFO: renamed from: wh */
    private String f15085wh;

    /* JADX INFO: renamed from: wi */
    private String f15086wi;

    /* JADX INFO: renamed from: wj */
    private String f15087wj;

    /* JADX INFO: renamed from: wk */
    private String f15088wk;

    /* JADX INFO: renamed from: wl */
    private String f15089wl;

    /* JADX INFO: renamed from: wm */
    private String f15090wm;

    /* JADX INFO: renamed from: wn */
    private String f15091wn;

    /* JADX INFO: renamed from: wo */
    private String f15092wo;

    /* JADX INFO: renamed from: wp */
    private String f15093wp;

    /* JADX INFO: renamed from: wq */
    private String f15094wq;

    /* JADX INFO: renamed from: wr */
    private String f15095wr;

    /* JADX INFO: renamed from: U */
    public void m13962U(String str) {
        this.f15083nV = str;
    }

    /* JADX INFO: renamed from: be */
    public void m13963be(String str) {
        this.f15084wg = str;
    }

    /* JADX INFO: renamed from: bf */
    public void m13964bf(String str) {
        this.f15085wh = str;
    }

    /* JADX INFO: renamed from: bg */
    public void m13965bg(String str) {
        this.f15086wi = str;
    }

    /* JADX INFO: renamed from: bh */
    public void m13966bh(String str) {
        this.f15087wj = str;
    }

    /* JADX INFO: renamed from: bi */
    public void m13967bi(String str) {
        this.f15088wk = str;
    }

    /* JADX INFO: renamed from: bj */
    public void m13968bj(String str) {
        this.f15089wl = str;
    }

    /* JADX INFO: renamed from: bk */
    public void m13969bk(String str) {
        this.f15090wm = str;
    }

    /* JADX INFO: renamed from: bl */
    public void m13970bl(String str) {
        this.f15091wn = str;
    }

    /* JADX INFO: renamed from: bm */
    public void m13971bm(String str) {
        this.tag = str;
    }

    /* JADX INFO: renamed from: bn */
    public void m13972bn(String str) {
        this.f15092wo = str;
    }

    /* JADX INFO: renamed from: bo */
    public void m13973bo(String str) {
        this.f15093wp = str;
    }

    /* JADX INFO: renamed from: bp */
    public void m13974bp(String str) {
        this.f15094wq = str;
    }

    /* JADX INFO: renamed from: bq */
    public void m13975bq(String str) {
        this.f15095wr = str;
    }

    /* JADX INFO: renamed from: cJ */
    public String m13976cJ() {
        return this.f15083nV;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: fd */
    public String m13977fd() {
        return this.f15084wg;
    }

    public String getArKey() {
        return this.arKey;
    }

    public void setArKey(String str) {
        this.arKey = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.f15084wg);
        parcel.writeValue(this.arKey);
        parcel.writeValue(this.f15083nV);
        parcel.writeValue(this.f15085wh);
        parcel.writeValue(this.f15086wi);
        parcel.writeValue(this.f15087wj);
        parcel.writeValue(this.f15088wk);
        parcel.writeValue(this.f15089wl);
        parcel.writeValue(this.f15090wm);
        parcel.writeValue(this.f15091wn);
        parcel.writeValue(this.tag);
        parcel.writeValue(this.f15092wo);
        parcel.writeValue(this.f15093wp);
        parcel.writeValue(this.f15094wq);
        parcel.writeValue(this.f15095wr);
    }
}
