package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C0456a();
    public static final int RATING_3_STARS = 3;
    public static final int RATING_4_STARS = 4;
    public static final int RATING_5_STARS = 5;
    public static final int RATING_HEART = 1;
    public static final int RATING_NONE = 0;
    private static final float RATING_NOT_RATED = -1.0f;
    public static final int RATING_PERCENTAGE = 6;
    public static final int RATING_THUMB_UP_DOWN = 2;
    private static final String TAG = "Rating";
    private Object mRatingObj;
    private final int mRatingStyle;
    private final float mRatingValue;

    /* JADX INFO: renamed from: android.support.v4.media.RatingCompat$a */
    public class C0456a implements Parcelable.Creator<RatingCompat> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RatingCompat[] newArray(int i10) {
            return new RatingCompat[i10];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.RatingCompat$b */
    public static class C0457b {
        /* JADX INFO: renamed from: a */
        public static float m1664a(Rating rating) {
            return rating.getPercentRating();
        }

        /* JADX INFO: renamed from: b */
        public static int m1665b(Rating rating) {
            return rating.getRatingStyle();
        }

        /* JADX INFO: renamed from: c */
        public static float m1666c(Rating rating) {
            return rating.getStarRating();
        }

        /* JADX INFO: renamed from: d */
        public static boolean m1667d(Rating rating) {
            return rating.hasHeart();
        }

        /* JADX INFO: renamed from: e */
        public static boolean m1668e(Rating rating) {
            return rating.isRated();
        }

        /* JADX INFO: renamed from: f */
        public static boolean m1669f(Rating rating) {
            return rating.isThumbUp();
        }

        /* JADX INFO: renamed from: g */
        public static Rating m1670g(boolean z10) {
            return Rating.newHeartRating(z10);
        }

        /* JADX INFO: renamed from: h */
        public static Rating m1671h(float f10) {
            return Rating.newPercentageRating(f10);
        }

        /* JADX INFO: renamed from: i */
        public static Rating m1672i(int i10, float f10) {
            return Rating.newStarRating(i10, f10);
        }

        /* JADX INFO: renamed from: j */
        public static Rating m1673j(boolean z10) {
            return Rating.newThumbRating(z10);
        }

        /* JADX INFO: renamed from: k */
        public static Rating m1674k(int i10) {
            return Rating.newUnratedRating(i10);
        }
    }

    public RatingCompat(int i10, float f10) {
        this.mRatingStyle = i10;
        this.mRatingValue = f10;
    }

    public static RatingCompat fromRating(Object obj) {
        RatingCompat ratingCompatNewUnratedRating = null;
        if (obj != null) {
            Rating rating = (Rating) obj;
            int iM1665b = C0457b.m1665b(rating);
            if (C0457b.m1668e(rating)) {
                switch (iM1665b) {
                    case 1:
                        ratingCompatNewUnratedRating = newHeartRating(C0457b.m1667d(rating));
                        break;
                    case 2:
                        ratingCompatNewUnratedRating = newThumbRating(C0457b.m1669f(rating));
                        break;
                    case 3:
                    case 4:
                    case 5:
                        ratingCompatNewUnratedRating = newStarRating(iM1665b, C0457b.m1666c(rating));
                        break;
                    case 6:
                        ratingCompatNewUnratedRating = newPercentageRating(C0457b.m1664a(rating));
                        break;
                    default:
                        return null;
                }
            } else {
                ratingCompatNewUnratedRating = newUnratedRating(iM1665b);
            }
            ratingCompatNewUnratedRating.mRatingObj = obj;
        }
        return ratingCompatNewUnratedRating;
    }

    public static RatingCompat newHeartRating(boolean z10) {
        return new RatingCompat(1, z10 ? 1.0f : LlmConfig.TEMPERATURE_MIN);
    }

    public static RatingCompat newPercentageRating(float f10) {
        if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= 100.0f) {
            return new RatingCompat(6, f10);
        }
        Log.e(TAG, "Invalid percentage-based rating value");
        return null;
    }

    public static RatingCompat newStarRating(int i10, float f10) {
        float f11;
        if (i10 == 3) {
            f11 = 3.0f;
        } else if (i10 == 4) {
            f11 = 4.0f;
        } else {
            if (i10 != 5) {
                Log.e(TAG, "Invalid rating style (" + i10 + ") for a star rating");
                return null;
            }
            f11 = 5.0f;
        }
        if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= f11) {
            return new RatingCompat(i10, f10);
        }
        Log.e(TAG, "Trying to set out of range star-based rating");
        return null;
    }

    public static RatingCompat newThumbRating(boolean z10) {
        return new RatingCompat(2, z10 ? 1.0f : LlmConfig.TEMPERATURE_MIN);
    }

    public static RatingCompat newUnratedRating(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return new RatingCompat(i10, RATING_NOT_RATED);
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return this.mRatingStyle;
    }

    public float getPercentRating() {
        return (this.mRatingStyle == 6 && isRated()) ? this.mRatingValue : RATING_NOT_RATED;
    }

    public Object getRating() {
        if (this.mRatingObj == null) {
            boolean zIsRated = isRated();
            int i10 = this.mRatingStyle;
            if (zIsRated) {
                switch (i10) {
                    case 1:
                        this.mRatingObj = C0457b.m1670g(hasHeart());
                        break;
                    case 2:
                        this.mRatingObj = C0457b.m1673j(isThumbUp());
                        break;
                    case 3:
                    case 4:
                    case 5:
                        this.mRatingObj = C0457b.m1672i(i10, getStarRating());
                        break;
                    case 6:
                        this.mRatingObj = C0457b.m1671h(getPercentRating());
                        break;
                    default:
                        return null;
                }
            } else {
                this.mRatingObj = C0457b.m1674k(i10);
            }
        }
        return this.mRatingObj;
    }

    public int getRatingStyle() {
        return this.mRatingStyle;
    }

    public float getStarRating() {
        int i10 = this.mRatingStyle;
        return ((i10 == 3 || i10 == 4 || i10 == 5) && isRated()) ? this.mRatingValue : RATING_NOT_RATED;
    }

    public boolean hasHeart() {
        return this.mRatingStyle == 1 && this.mRatingValue == 1.0f;
    }

    public boolean isRated() {
        return this.mRatingValue >= LlmConfig.TEMPERATURE_MIN;
    }

    public boolean isThumbUp() {
        return this.mRatingStyle == 2 && this.mRatingValue == 1.0f;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.mRatingStyle);
        sb2.append(" rating=");
        float f10 = this.mRatingValue;
        sb2.append(f10 < LlmConfig.TEMPERATURE_MIN ? "unrated" : String.valueOf(f10));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mRatingStyle);
        parcel.writeFloat(this.mRatingValue);
    }
}
