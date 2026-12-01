package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public abstract class AsrLanguage implements Parcelable {
    private final int code;

    public static final class Cantonese extends AsrLanguage {
        public static final Cantonese INSTANCE = new Cantonese();
        public static final Parcelable.Creator<Cantonese> CREATOR = new C2595a();

        /* JADX INFO: renamed from: com.artillery.ctc.base.AsrLanguage$Cantonese$a */
        public static final class C2595a implements Parcelable.Creator<Cantonese> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Cantonese createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Cantonese.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Cantonese[] newArray(int i10) {
                return new Cantonese[i10];
            }
        }

        private Cantonese() {
            super(1637, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.AsrLanguage$EN */
    public static final class C2596EN extends AsrLanguage {
        public static final C2596EN INSTANCE = new C2596EN();
        public static final Parcelable.Creator<C2596EN> CREATOR = new a();

        /* JADX INFO: renamed from: com.artillery.ctc.base.AsrLanguage$EN$a */
        public static final class a implements Parcelable.Creator<C2596EN> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C2596EN createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return C2596EN.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final C2596EN[] newArray(int i10) {
                return new C2596EN[i10];
            }
        }

        private C2596EN() {
            super(1737, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    public static final class EnPlus extends AsrLanguage {
        public static final EnPlus INSTANCE = new EnPlus();
        public static final Parcelable.Creator<EnPlus> CREATOR = new C2597a();

        /* JADX INFO: renamed from: com.artillery.ctc.base.AsrLanguage$EnPlus$a */
        public static final class C2597a implements Parcelable.Creator<EnPlus> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EnPlus createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return EnPlus.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final EnPlus[] newArray(int i10) {
                return new EnPlus[i10];
            }
        }

        private EnPlus() {
            super(17372, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    public static final class Sichuan extends AsrLanguage {
        public static final Sichuan INSTANCE = new Sichuan();
        public static final Parcelable.Creator<Sichuan> CREATOR = new C2598a();

        /* JADX INFO: renamed from: com.artillery.ctc.base.AsrLanguage$Sichuan$a */
        public static final class C2598a implements Parcelable.Creator<Sichuan> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Sichuan createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Sichuan.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Sichuan[] newArray(int i10) {
                return new Sichuan[i10];
            }
        }

        private Sichuan() {
            super(1837, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.AsrLanguage$ZH */
    public static final class C2599ZH extends AsrLanguage {
        public static final C2599ZH INSTANCE = new C2599ZH();
        public static final Parcelable.Creator<C2599ZH> CREATOR = new a();

        /* JADX INFO: renamed from: com.artillery.ctc.base.AsrLanguage$ZH$a */
        public static final class a implements Parcelable.Creator<C2599ZH> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C2599ZH createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return C2599ZH.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final C2599ZH[] newArray(int i10) {
                return new C2599ZH[i10];
            }
        }

        private C2599ZH() {
            super(1537, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    public static final class ZhPlus extends AsrLanguage {
        public static final ZhPlus INSTANCE = new ZhPlus();
        public static final Parcelable.Creator<ZhPlus> CREATOR = new C2600a();

        /* JADX INFO: renamed from: com.artillery.ctc.base.AsrLanguage$ZhPlus$a */
        public static final class C2600a implements Parcelable.Creator<ZhPlus> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ZhPlus createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return ZhPlus.INSTANCE;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ZhPlus[] newArray(int i10) {
                return new ZhPlus[i10];
            }
        }

        private ZhPlus() {
            super(15372, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    private AsrLanguage(int i10) {
        this.code = i10;
    }

    public final int getCode() {
        return this.code;
    }

    public /* synthetic */ AsrLanguage(int i10, C15509j c15509j) {
        this(i10);
    }
}
