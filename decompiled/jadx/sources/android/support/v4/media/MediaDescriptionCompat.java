package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final long BT_FOLDER_TYPE_ALBUMS = 2;
    public static final long BT_FOLDER_TYPE_ARTISTS = 3;
    public static final long BT_FOLDER_TYPE_GENRES = 4;
    public static final long BT_FOLDER_TYPE_MIXED = 0;
    public static final long BT_FOLDER_TYPE_PLAYLISTS = 5;
    public static final long BT_FOLDER_TYPE_TITLES = 1;
    public static final long BT_FOLDER_TYPE_YEARS = 6;
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C0451a();
    public static final String DESCRIPTION_KEY_MEDIA_URI = "android.support.v4.media.description.MEDIA_URI";
    public static final String DESCRIPTION_KEY_NULL_BUNDLE_FLAG = "android.support.v4.media.description.NULL_BUNDLE_FLAG";
    public static final String EXTRA_BT_FOLDER_TYPE = "android.media.extra.BT_FOLDER_TYPE";
    public static final String EXTRA_DOWNLOAD_STATUS = "android.media.extra.DOWNLOAD_STATUS";
    public static final long STATUS_DOWNLOADED = 2;
    public static final long STATUS_DOWNLOADING = 1;
    public static final long STATUS_NOT_DOWNLOADED = 0;
    private static final String TAG = "MediaDescriptionCompat";
    private final CharSequence mDescription;
    private MediaDescription mDescriptionFwk;
    private final Bundle mExtras;
    private final Bitmap mIcon;
    private final Uri mIconUri;
    private final String mMediaId;
    private final Uri mMediaUri;
    private final CharSequence mSubtitle;
    private final CharSequence mTitle;

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    public class C0451a implements Parcelable.Creator<MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.fromMediaDescription(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$b */
    public static class C0452b {
        /* JADX INFO: renamed from: a */
        public static MediaDescription m1633a(MediaDescription.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: b */
        public static MediaDescription.Builder m1634b() {
            return new MediaDescription.Builder();
        }

        /* JADX INFO: renamed from: c */
        public static CharSequence m1635c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        /* JADX INFO: renamed from: d */
        public static Bundle m1636d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        /* JADX INFO: renamed from: e */
        public static Bitmap m1637e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        /* JADX INFO: renamed from: f */
        public static Uri m1638f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        /* JADX INFO: renamed from: g */
        public static String m1639g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        /* JADX INFO: renamed from: h */
        public static CharSequence m1640h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        /* JADX INFO: renamed from: i */
        public static CharSequence m1641i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        /* JADX INFO: renamed from: j */
        public static void m1642j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        /* JADX INFO: renamed from: k */
        public static void m1643k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        /* JADX INFO: renamed from: l */
        public static void m1644l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        /* JADX INFO: renamed from: m */
        public static void m1645m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        /* JADX INFO: renamed from: n */
        public static void m1646n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        /* JADX INFO: renamed from: o */
        public static void m1647o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        /* JADX INFO: renamed from: p */
        public static void m1648p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$c */
    public static class C0453c {
        /* JADX INFO: renamed from: a */
        public static Uri m1649a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        /* JADX INFO: renamed from: b */
        public static void m1650b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$d */
    public static final class C0454d {

        /* JADX INFO: renamed from: a */
        public String f1649a;

        /* JADX INFO: renamed from: b */
        public CharSequence f1650b;

        /* JADX INFO: renamed from: c */
        public CharSequence f1651c;

        /* JADX INFO: renamed from: d */
        public CharSequence f1652d;

        /* JADX INFO: renamed from: e */
        public Bitmap f1653e;

        /* JADX INFO: renamed from: f */
        public Uri f1654f;

        /* JADX INFO: renamed from: g */
        public Bundle f1655g;

        /* JADX INFO: renamed from: h */
        public Uri f1656h;

        /* JADX INFO: renamed from: a */
        public MediaDescriptionCompat m1651a() {
            return new MediaDescriptionCompat(this.f1649a, this.f1650b, this.f1651c, this.f1652d, this.f1653e, this.f1654f, this.f1655g, this.f1656h);
        }

        /* JADX INFO: renamed from: b */
        public C0454d m1652b(CharSequence charSequence) {
            this.f1652d = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C0454d m1653c(Bundle bundle) {
            this.f1655g = bundle;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public C0454d m1654d(Bitmap bitmap) {
            this.f1653e = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public C0454d m1655e(Uri uri) {
            this.f1654f = uri;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public C0454d m1656f(String str) {
            this.f1649a = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public C0454d m1657g(Uri uri) {
            this.f1656h = uri;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public C0454d m1658h(CharSequence charSequence) {
            this.f1651c = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C0454d m1659i(CharSequence charSequence) {
            this.f1650b = charSequence;
            return this;
        }
    }

    public MediaDescriptionCompat(Parcel parcel) {
        this.mMediaId = parcel.readString();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.mTitle = (CharSequence) creator.createFromParcel(parcel);
        this.mSubtitle = (CharSequence) creator.createFromParcel(parcel);
        this.mDescription = (CharSequence) creator.createFromParcel(parcel);
        ClassLoader classLoader = MediaDescriptionCompat.class.getClassLoader();
        this.mIcon = (Bitmap) parcel.readParcelable(classLoader);
        this.mIconUri = (Uri) parcel.readParcelable(classLoader);
        this.mExtras = parcel.readBundle(classLoader);
        this.mMediaUri = (Uri) parcel.readParcelable(classLoader);
    }

    public static MediaDescriptionCompat fromMediaDescription(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        C0454d c0454d = new C0454d();
        MediaDescription mediaDescription = (MediaDescription) obj;
        c0454d.m1656f(C0452b.m1639g(mediaDescription));
        c0454d.m1659i(C0452b.m1641i(mediaDescription));
        c0454d.m1658h(C0452b.m1640h(mediaDescription));
        c0454d.m1652b(C0452b.m1635c(mediaDescription));
        c0454d.m1654d(C0452b.m1637e(mediaDescription));
        c0454d.m1655e(C0452b.m1638f(mediaDescription));
        Bundle bundleM1636d = C0452b.m1636d(mediaDescription);
        if (bundleM1636d != null) {
            bundleM1636d = MediaSessionCompat.m1685b(bundleM1636d);
        }
        Uri uri = bundleM1636d != null ? (Uri) bundleM1636d.getParcelable(DESCRIPTION_KEY_MEDIA_URI) : null;
        if (uri == null) {
            bundle = bundleM1636d;
        } else if (!bundleM1636d.containsKey(DESCRIPTION_KEY_NULL_BUNDLE_FLAG) || bundleM1636d.size() != 2) {
            bundleM1636d.remove(DESCRIPTION_KEY_MEDIA_URI);
            bundleM1636d.remove(DESCRIPTION_KEY_NULL_BUNDLE_FLAG);
            bundle = bundleM1636d;
        }
        c0454d.m1653c(bundle);
        if (uri != null) {
            c0454d.m1657g(uri);
        } else {
            c0454d.m1657g(C0453c.m1649a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatM1651a = c0454d.m1651a();
        mediaDescriptionCompatM1651a.mDescriptionFwk = mediaDescription;
        return mediaDescriptionCompatM1651a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CharSequence getDescription() {
        return this.mDescription;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public Bitmap getIconBitmap() {
        return this.mIcon;
    }

    public Uri getIconUri() {
        return this.mIconUri;
    }

    public Object getMediaDescription() {
        MediaDescription mediaDescription = this.mDescriptionFwk;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderM1634b = C0452b.m1634b();
        C0452b.m1646n(builderM1634b, this.mMediaId);
        C0452b.m1648p(builderM1634b, this.mTitle);
        C0452b.m1647o(builderM1634b, this.mSubtitle);
        C0452b.m1642j(builderM1634b, this.mDescription);
        C0452b.m1644l(builderM1634b, this.mIcon);
        C0452b.m1645m(builderM1634b, this.mIconUri);
        C0452b.m1643k(builderM1634b, this.mExtras);
        C0453c.m1650b(builderM1634b, this.mMediaUri);
        MediaDescription mediaDescriptionM1633a = C0452b.m1633a(builderM1634b);
        this.mDescriptionFwk = mediaDescriptionM1633a;
        return mediaDescriptionM1633a;
    }

    public String getMediaId() {
        return this.mMediaId;
    }

    public Uri getMediaUri() {
        return this.mMediaUri;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public String toString() {
        return ((Object) this.mTitle) + ", " + ((Object) this.mSubtitle) + ", " + ((Object) this.mDescription);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ((MediaDescription) getMediaDescription()).writeToParcel(parcel, i10);
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.mMediaId = str;
        this.mTitle = charSequence;
        this.mSubtitle = charSequence2;
        this.mDescription = charSequence3;
        this.mIcon = bitmap;
        this.mIconUri = uri;
        this.mExtras = bundle;
        this.mMediaUri = uri2;
    }
}
