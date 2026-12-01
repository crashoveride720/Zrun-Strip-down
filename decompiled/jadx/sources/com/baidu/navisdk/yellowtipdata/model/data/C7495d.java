package com.baidu.navisdk.yellowtipdata.model.data;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C7495d implements Parcelable {
    public static final a CREATOR = new a(null);

    /* JADX INFO: renamed from: a */
    private int f35966a;

    /* JADX INFO: renamed from: b */
    private int f35967b;

    /* JADX INFO: renamed from: c */
    private boolean f35968c;

    /* JADX INFO: renamed from: d */
    private boolean f35969d;

    /* JADX INFO: renamed from: e */
    private boolean f35970e;

    /* JADX INFO: renamed from: f */
    private boolean f35971f;

    /* JADX INFO: renamed from: g */
    private boolean f35972g;

    /* JADX INFO: renamed from: h */
    private boolean f35973h;

    /* JADX INFO: renamed from: i */
    private boolean f35974i;

    /* JADX INFO: renamed from: j */
    private int f35975j;

    /* JADX INFO: renamed from: k */
    private boolean f35976k;

    /* JADX INFO: renamed from: l */
    private String f35977l;

    /* JADX INFO: renamed from: m */
    private String f35978m;

    /* JADX INFO: renamed from: n */
    private int f35979n;

    /* JADX INFO: renamed from: o */
    private int f35980o;

    /* JADX INFO: renamed from: p */
    private int f35981p;

    /* JADX INFO: renamed from: q */
    private int f35982q;

    /* JADX INFO: renamed from: r */
    private C7498g f35983r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7495d(Parcel parcel) {
        this();
        parcel.getClass();
        this.f35966a = parcel.readInt();
        this.f35967b = parcel.readInt();
        this.f35968c = parcel.readByte() != 0;
        this.f35969d = parcel.readByte() != 0;
        this.f35970e = parcel.readByte() != 0;
        this.f35971f = parcel.readByte() != 0;
        this.f35972g = parcel.readByte() != 0;
        this.f35973h = parcel.readByte() != 0;
        this.f35974i = parcel.readByte() != 0;
        this.f35975j = parcel.readInt();
        this.f35976k = parcel.readByte() != 0;
        this.f35977l = parcel.readString();
        this.f35978m = parcel.readString();
        this.f35979n = parcel.readInt();
        this.f35980o = parcel.readInt();
        this.f35981p = parcel.readInt();
        this.f35982q = parcel.readInt();
    }

    /* JADX INFO: renamed from: a */
    public final int m39654a() {
        return this.f35966a;
    }

    /* JADX INFO: renamed from: b */
    public final int m39659b() {
        return this.f35967b;
    }

    /* JADX INFO: renamed from: c */
    public final void m39664c(int i10) {
        this.f35966a = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m39667d(boolean z10) {
        this.f35971f = z10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m39671e() {
        return this.f35968c;
    }

    /* JADX INFO: renamed from: f */
    public final void m39672f(int i10) {
        this.f35967b = i10;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m39676g() {
        return this.f35972g;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m39678h() {
        return this.f35973h;
    }

    public String toString() {
        return "RouteCarYBannerModel{tipType=" + this.f35966a + ", priority=" + this.f35967b + ", isGlobal=" + this.f35968c + ", isClickable=" + this.f35969d + ", isHasCloseView=" + this.f35970e + ", isHasAnimation=" + this.f35971f + ", isShowInToolBoxAfterDismiss=" + this.f35972g + ", isTriggerHalfway=" + this.f35973h + ", isCalComplete=" + this.f35974i + ", clickAction=" + this.f35975j + ", isSpeedy=" + this.f35976k + ", conformText='" + this.f35977l + "', cancelText='" + this.f35978m + "', groupId=" + this.f35979n + ", previewClickAction=" + this.f35980o + ", routeCarYBannerInfo=" + this.f35983r + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeInt(this.f35966a);
        parcel.writeInt(this.f35967b);
        parcel.writeByte(this.f35968c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f35969d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f35970e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f35971f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f35972g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f35973h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f35974i ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f35975j);
        parcel.writeByte(this.f35976k ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f35977l);
        parcel.writeString(this.f35978m);
        parcel.writeInt(this.f35979n);
        parcel.writeInt(this.f35980o);
        parcel.writeInt(this.f35981p);
        parcel.writeInt(this.f35982q);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.d$a */
    public static final class a implements Parcelable.Creator<C7495d> {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C7495d createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new C7495d(parcel);
        }

        private a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C7495d[] newArray(int i10) {
            return new C7495d[i10];
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m39658a(boolean z10) {
        this.f35974i = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m39661b(String str) {
        this.f35977l = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m39665c(boolean z10) {
        this.f35968c = z10;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m39668d() {
        return this.f35974i;
    }

    /* JADX INFO: renamed from: e */
    public final void m39670e(boolean z10) {
        this.f35970e = z10;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m39674f() {
        return this.f35971f;
    }

    /* JADX INFO: renamed from: g */
    public final void m39675g(boolean z10) {
        this.f35976k = z10;
    }

    /* JADX INFO: renamed from: h */
    public final void m39677h(boolean z10) {
        this.f35973h = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m39655a(int i10) {
        this.f35975j = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m39660b(int i10) {
        this.f35979n = i10;
    }

    /* JADX INFO: renamed from: c */
    public final C7498g m39663c() {
        return this.f35983r;
    }

    /* JADX INFO: renamed from: d */
    public final void m39666d(int i10) {
        this.f35982q = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m39669e(int i10) {
        this.f35980o = i10;
    }

    /* JADX INFO: renamed from: f */
    public final void m39673f(boolean z10) {
        this.f35972g = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m39657a(String str) {
        this.f35978m = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m39662b(boolean z10) {
        this.f35969d = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m39656a(C7498g c7498g) {
        this.f35983r = c7498g;
    }

    public C7495d() {
        this.f35979n = -1;
    }
}
