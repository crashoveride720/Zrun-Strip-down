package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Log;
import com.jieli.component.utils.SystemUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p382i1.C14443i;
import p490n6.C16412h0;
import p566q1.C17531a;
import p634t5.C18690a;
import p634t5.InterfaceC18693d;

/* JADX INFO: loaded from: classes.dex */
public class MediaSessionCompat {

    /* JADX INFO: renamed from: a */
    public static final int f1662a;

    @SuppressLint({"BanParcelableUsage"})
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new C0462a();

        /* JADX INFO: renamed from: a */
        public ResultReceiver f1663a;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a */
        public class C0462a implements Parcelable.Creator<ResultReceiverWrapper> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper[] newArray(int i10) {
                return new ResultReceiverWrapper[i10];
            }
        }

        public ResultReceiverWrapper(Parcel parcel) {
            this.f1663a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f1663a.writeToParcel(parcel, i10);
        }
    }

    static {
        f1662a = C17531a.m85563b() ? SystemUtil.FLAG_MUTABLE : 0;
    }

    /* JADX INFO: renamed from: a */
    public static void m1684a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m1685b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        m1684a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new C0463a();
        private InterfaceC0470b mExtraBinder;
        private final Object mInner;
        private final Object mLock;
        private InterfaceC18693d mSession2Token;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$Token$a */
        public class C0463a implements Parcelable.Creator<Token> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Token[] newArray(int i10) {
                return new Token[i10];
            }
        }

        public Token(Object obj, InterfaceC0470b interfaceC0470b, InterfaceC18693d interfaceC18693d) {
            this.mLock = new Object();
            this.mInner = obj;
            this.mExtraBinder = interfaceC0470b;
            this.mSession2Token = interfaceC18693d;
        }

        public static Token fromBundle(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            bundle.setClassLoader(Token.class.getClassLoader());
            InterfaceC0470b interfaceC0470bM1733P = InterfaceC0470b.a.m1733P(C14443i.m75416a(bundle, "android.support.v4.media.session.EXTRA_BINDER"));
            InterfaceC18693d interfaceC18693dM90716b = C18690a.m90716b(bundle, "android.support.v4.media.session.SESSION_TOKEN2");
            Token token = (Token) bundle.getParcelable("android.support.v4.media.session.TOKEN");
            if (token == null) {
                return null;
            }
            return new Token(token.mInner, interfaceC0470bM1733P, interfaceC18693dM90716b);
        }

        public static Token fromToken(Object obj, InterfaceC0470b interfaceC0470b) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof MediaSession.Token) {
                return new Token(obj, interfaceC0470b);
            }
            C16412h0.m82600a("token is not a valid MediaSession.Token object");
            return null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Object obj2 = this.mInner;
            Object obj3 = ((Token) obj).mInner;
            if (obj2 == null) {
                return obj3 == null;
            }
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public InterfaceC0470b getExtraBinder() {
            InterfaceC0470b interfaceC0470b;
            synchronized (this.mLock) {
                interfaceC0470b = this.mExtraBinder;
            }
            return interfaceC0470b;
        }

        public InterfaceC18693d getSession2Token() {
            InterfaceC18693d interfaceC18693d;
            synchronized (this.mLock) {
                interfaceC18693d = this.mSession2Token;
            }
            return interfaceC18693d;
        }

        public Object getToken() {
            return this.mInner;
        }

        public int hashCode() {
            Object obj = this.mInner;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public void setExtraBinder(InterfaceC0470b interfaceC0470b) {
            synchronized (this.mLock) {
                this.mExtraBinder = interfaceC0470b;
            }
        }

        public void setSession2Token(InterfaceC18693d interfaceC18693d) {
            synchronized (this.mLock) {
                this.mSession2Token = interfaceC18693d;
            }
        }

        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.v4.media.session.TOKEN", this);
            synchronized (this.mLock) {
                try {
                    InterfaceC0470b interfaceC0470b = this.mExtraBinder;
                    if (interfaceC0470b != null) {
                        C14443i.m75417b(bundle, "android.support.v4.media.session.EXTRA_BINDER", interfaceC0470b.asBinder());
                    }
                    InterfaceC18693d interfaceC18693d = this.mSession2Token;
                    if (interfaceC18693d != null) {
                        C18690a.m90717c(bundle, "android.support.v4.media.session.SESSION_TOKEN2", interfaceC18693d);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return bundle;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable((Parcelable) this.mInner, i10);
        }

        public Token(Object obj, InterfaceC0470b interfaceC0470b) {
            this(obj, interfaceC0470b, null);
        }

        public Token(Object obj) {
            this(obj, null, null);
        }

        public static Token fromToken(Object obj) {
            return fromToken(obj, null);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new C0460a();
        public static final int UNKNOWN_ID = -1;
        private final MediaDescriptionCompat mDescription;
        private final long mId;
        private MediaSession.QueueItem mItemFwk;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$a */
        public class C0460a implements Parcelable.Creator<QueueItem> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public QueueItem[] newArray(int i10) {
                return new QueueItem[i10];
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$b */
        public static class C0461b {
            /* JADX INFO: renamed from: a */
            public static MediaSession.QueueItem m1688a(MediaDescription mediaDescription, long j10) {
                return new MediaSession.QueueItem(mediaDescription, j10);
            }

            /* JADX INFO: renamed from: b */
            public static MediaDescription m1689b(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            /* JADX INFO: renamed from: c */
            public static long m1690c(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }
        }

        private QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j10) {
            if (mediaDescriptionCompat == null) {
                C16412h0.m82600a("Description cannot be null");
                throw null;
            }
            if (j10 == -1) {
                C16412h0.m82600a("Id cannot be QueueItem.UNKNOWN_ID");
                throw null;
            }
            this.mDescription = mediaDescriptionCompat;
            this.mId = j10;
            this.mItemFwk = queueItem;
        }

        public static QueueItem fromQueueItem(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new QueueItem(queueItem, MediaDescriptionCompat.fromMediaDescription(C0461b.m1689b(queueItem)), C0461b.m1690c(queueItem));
        }

        public static List<QueueItem> fromQueueItemList(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(fromQueueItem(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public MediaDescriptionCompat getDescription() {
            return this.mDescription;
        }

        public long getQueueId() {
            return this.mId;
        }

        public Object getQueueItem() {
            MediaSession.QueueItem queueItem = this.mItemFwk;
            if (queueItem != null) {
                return queueItem;
            }
            MediaSession.QueueItem queueItemM1688a = C0461b.m1688a((MediaDescription) this.mDescription.getMediaDescription(), this.mId);
            this.mItemFwk = queueItemM1688a;
            return queueItemM1688a;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.mDescription + ", Id=" + this.mId + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.mDescription.writeToParcel(parcel, i10);
            parcel.writeLong(this.mId);
        }

        public QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j10) {
            this(null, mediaDescriptionCompat, j10);
        }

        public QueueItem(Parcel parcel) {
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.mId = parcel.readLong();
        }
    }
}
