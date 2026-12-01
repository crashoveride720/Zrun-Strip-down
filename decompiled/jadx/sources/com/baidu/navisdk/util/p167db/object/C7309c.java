package com.baidu.navisdk.util.p167db.object;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.util.db.object.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C7309c implements InterfaceC7307a, Parcelable {
    public static final a CREATOR = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f34868a;

    /* JADX INFO: renamed from: b */
    private final String f34869b;

    /* JADX INFO: renamed from: c */
    private final String f34870c;

    /* JADX INFO: renamed from: d */
    private final String f34871d;

    /* JADX INFO: renamed from: e */
    private final long f34872e;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7309c(Parcel parcel) {
        parcel.getClass();
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this(str, str2, str3, string4 == null ? "" : string4, parcel.readLong());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C7309c m38374a(C7309c c7309c, String str, String str2, String str3, String str4, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c7309c.f34868a;
        }
        if ((i10 & 2) != 0) {
            str2 = c7309c.f34869b;
        }
        if ((i10 & 4) != 0) {
            str3 = c7309c.f34870c;
        }
        if ((i10 & 8) != 0) {
            str4 = c7309c.f34871d;
        }
        if ((i10 & 16) != 0) {
            j10 = c7309c.f34872e;
        }
        long j11 = j10;
        return c7309c.m38375a(str, str2, str3, str4, j11);
    }

    /* JADX INFO: renamed from: b */
    public final String m38377b() {
        return this.f34871d;
    }

    /* JADX INFO: renamed from: c */
    public final String m38378c() {
        return this.f34870c;
    }

    /* JADX INFO: renamed from: d */
    public final String m38379d() {
        return this.f34869b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final long m38380e() {
        return this.f34872e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7309c)) {
            return false;
        }
        C7309c c7309c = (C7309c) obj;
        return C15526s.m79938b(this.f34868a, c7309c.f34868a) && C15526s.m79938b(this.f34869b, c7309c.f34869b) && C15526s.m79938b(this.f34870c, c7309c.f34870c) && C15526s.m79938b(this.f34871d, c7309c.f34871d) && this.f34872e == c7309c.f34872e;
    }

    public int hashCode() {
        return (((((((this.f34868a.hashCode() * 31) + this.f34869b.hashCode()) * 31) + this.f34870c.hashCode()) * 31) + this.f34871d.hashCode()) * 31) + Long.hashCode(this.f34872e);
    }

    public String toString() {
        return "UgcInquiryEventsDBObject(cuid=" + this.f34868a + ", eventType=" + this.f34869b + ", eventSubType=" + this.f34870c + ", eventId=" + this.f34871d + ", lastInquiryTimeMs=" + this.f34872e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.f34868a);
        parcel.writeString(this.f34869b);
        parcel.writeString(this.f34870c);
        parcel.writeString(this.f34871d);
        parcel.writeLong(this.f34872e);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.db.object.c$a */
    public static final class a implements Parcelable.Creator<C7309c> {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C7309c createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new C7309c(parcel);
        }

        private a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C7309c[] newArray(int i10) {
            return new C7309c[i10];
        }
    }

    /* JADX INFO: renamed from: a */
    public final C7309c m38375a(String str, String str2, String str3, String str4, long j10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new C7309c(str, str2, str3, str4, j10);
    }

    @Override // com.baidu.navisdk.util.p167db.object.InterfaceC7307a
    /* JADX INFO: renamed from: a */
    public void mo38367a(String str) {
    }

    /* JADX INFO: renamed from: a */
    public final String m38376a() {
        return this.f34868a;
    }

    public C7309c(String str, String str2, String str3, String str4, long j10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f34868a = str;
        this.f34869b = str2;
        this.f34870c = str3;
        this.f34871d = str4;
        this.f34872e = j10;
    }
}
