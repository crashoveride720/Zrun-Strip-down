package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class IntentSenderRequest implements Parcelable {
    private final Intent fillInIntent;
    private final int flagsMask;
    private final int flagsValues;
    private final IntentSender intentSender;
    public static final C0481c Companion = new C0481c(null);
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new C0480b();

    /* JADX INFO: renamed from: androidx.activity.result.IntentSenderRequest$a */
    public static final class C0479a {

        /* JADX INFO: renamed from: a */
        public final IntentSender f1681a;

        /* JADX INFO: renamed from: b */
        public Intent f1682b;

        /* JADX INFO: renamed from: c */
        public int f1683c;

        /* JADX INFO: renamed from: d */
        public int f1684d;

        public C0479a(IntentSender intentSender) {
            intentSender.getClass();
            this.f1681a = intentSender;
        }

        /* JADX INFO: renamed from: a */
        public final IntentSenderRequest m1755a() {
            return new IntentSenderRequest(this.f1681a, this.f1682b, this.f1683c, this.f1684d);
        }

        /* JADX INFO: renamed from: b */
        public final C0479a m1756b(Intent intent) {
            this.f1682b = intent;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final C0479a m1757c(int i10, int i11) {
            this.f1684d = i10;
            this.f1683c = i11;
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.IntentSenderRequest$b */
    public static final class C0480b implements Parcelable.Creator<IntentSenderRequest> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new IntentSenderRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IntentSenderRequest[] newArray(int i10) {
            return new IntentSenderRequest[i10];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IntentSenderRequest(Parcel parcel) {
        parcel.getClass();
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        parcelable.getClass();
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Intent getFillInIntent() {
        return this.fillInIntent;
    }

    public final int getFlagsMask() {
        return this.flagsMask;
    }

    public final int getFlagsValues() {
        return this.flagsValues;
    }

    public final IntentSender getIntentSender() {
        return this.intentSender;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeParcelable(this.intentSender, i10);
        parcel.writeParcelable(this.fillInIntent, i10);
        parcel.writeInt(this.flagsMask);
        parcel.writeInt(this.flagsValues);
    }

    /* JADX INFO: renamed from: androidx.activity.result.IntentSenderRequest$c */
    public static final class C0481c {
        public /* synthetic */ C0481c(C15509j c15509j) {
            this();
        }

        public C0481c() {
        }
    }

    public /* synthetic */ IntentSenderRequest(IntentSender intentSender, Intent intent, int i10, int i11, int i12, C15509j c15509j) {
        this(intentSender, (i12 & 2) != 0 ? null : intent, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i10, int i11) {
        intentSender.getClass();
        this.intentSender = intentSender;
        this.fillInIntent = intent;
        this.flagsMask = i10;
        this.flagsValues = i11;
    }
}
