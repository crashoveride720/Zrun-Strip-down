package com.baidu.platform.comapi.map;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class OverlayItem {
    public static final int ALIGN_BOTTON = 2;
    public static final int ALIGN_TOP = 3;
    public static final int ALING_CENTER = 1;

    /* JADX INFO: renamed from: b */
    private int f36971b;

    /* JADX INFO: renamed from: c */
    private int f36972c;

    /* JADX INFO: renamed from: d */
    protected GeoPoint f36973d;

    /* JADX INFO: renamed from: e */
    protected String f36974e;

    /* JADX INFO: renamed from: f */
    protected String f36975f;

    /* JADX INFO: renamed from: m */
    private Bundle f36982m;

    /* JADX INFO: renamed from: n */
    private Bundle f36983n;

    /* JADX INFO: renamed from: o */
    private float f36984o;

    /* JADX INFO: renamed from: p */
    private byte[] f36985p;

    /* JADX INFO: renamed from: q */
    private float f36986q;

    /* JADX INFO: renamed from: s */
    private int f36988s;

    /* JADX INFO: renamed from: i */
    private CoordType f36978i = CoordType.CoordType_BD09;

    /* JADX INFO: renamed from: g */
    private Drawable f36976g = null;

    /* JADX INFO: renamed from: r */
    private int f36987r = 0;

    /* JADX INFO: renamed from: a */
    private int f36970a = 2;

    /* JADX INFO: renamed from: h */
    private String f36977h = "";

    /* JADX INFO: renamed from: j */
    private float f36979j = 0.5f;

    /* JADX INFO: renamed from: k */
    private float f36980k = 1.0f;

    /* JADX INFO: renamed from: l */
    private ArrayList<Bundle> f36981l = new ArrayList<>();

    public enum AnimEffect {
        NONE,
        GROWTH,
        WAVE,
        SHRINK,
        FADE_OUT,
        FADE_IN,
        GROWTH_FADE_IN,
        SHRINK_FADE_OUT,
        GROWTH_REBOUND,
        ALPHA,
        ANCHOR_GROUTH,
        ROTATE
    }

    public enum AnimationSubType {
        NONE,
        RADAR
    }

    public enum CoordType {
        CoordType_BD09LL,
        CoordType_BD09
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.OverlayItem$a */
    public static /* synthetic */ class C7640a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f36989a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f36990b;

        static {
            int[] iArr = new int[AnimationSubType.values().length];
            f36990b = iArr;
            try {
                iArr[AnimationSubType.RADAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36990b[AnimationSubType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[AnimEffect.values().length];
            f36989a = iArr2;
            try {
                iArr2[AnimEffect.GROWTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36989a[AnimEffect.WAVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36989a[AnimEffect.SHRINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36989a[AnimEffect.FADE_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36989a[AnimEffect.FADE_IN.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36989a[AnimEffect.GROWTH_FADE_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f36989a[AnimEffect.SHRINK_FADE_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f36989a[AnimEffect.GROWTH_REBOUND.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f36989a[AnimEffect.ALPHA.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f36989a[AnimEffect.ANCHOR_GROUTH.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f36989a[AnimEffect.ROTATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f36989a[AnimEffect.NONE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public OverlayItem(GeoPoint geoPoint, String str, String str2) {
        this.f36973d = geoPoint;
        this.f36974e = str;
        this.f36975f = str2;
    }

    public void addClickRect(Bundle bundle) {
        if (this.f36981l == null) {
            this.f36981l = new ArrayList<>();
        }
        this.f36981l.add(bundle);
    }

    public float getAnchorX() {
        return this.f36979j;
    }

    public float getAnchorY() {
        return this.f36980k;
    }

    public Bundle getAnimate() {
        return this.f36982m;
    }

    public int getBound() {
        return this.f36970a;
    }

    public ArrayList<Bundle> getClickRect() {
        return this.f36981l;
    }

    public CoordType getCoordType() {
        return this.f36978i;
    }

    public Bundle getDelay() {
        return this.f36983n;
    }

    public float getGeoZ() {
        return this.f36984o;
    }

    public byte[] getGifData() {
        return this.f36985p;
    }

    public String getId() {
        return this.f36977h;
    }

    public int getIndoorPoi() {
        return this.f36988s;
    }

    public int getLevel() {
        return this.f36971b;
    }

    public final Drawable getMarker() {
        return this.f36976g;
    }

    public int getMask() {
        return this.f36972c;
    }

    public float getMultiplyDpi() {
        return this.f36987r;
    }

    public GeoPoint getPoint() {
        return this.f36973d;
    }

    public int getResId() {
        if (getMarker() == null) {
            return -1;
        }
        return getMarker().hashCode();
    }

    public float getScale() {
        return this.f36986q;
    }

    public String getSnippet() {
        return this.f36975f;
    }

    public String getTitle() {
        return this.f36974e;
    }

    public void setAnchor(int i10) {
        if (i10 == 1) {
            setAnchor(0.5f, 0.5f);
        } else if (i10 == 2) {
            setAnchor(0.5f, 1.0f);
        } else {
            if (i10 != 3) {
                return;
            }
            setAnchor(0.5f, LlmConfig.TEMPERATURE_MIN);
        }
    }

    public void setAnimate(Bundle bundle) {
        this.f36982m = bundle;
    }

    public void setAnimateDuration(int i10) {
        if (this.f36982m == null) {
            this.f36982m = new Bundle();
        }
        this.f36982m.putInt("dur", i10);
    }

    public void setAnimateEffect(AnimEffect animEffect) {
        if (this.f36982m == null) {
            this.f36982m = new Bundle();
        }
        switch (C7640a.f36989a[animEffect.ordinal()]) {
            case 1:
                this.f36982m.putInt("type", 1);
                break;
            case 2:
                this.f36982m.putInt("type", 2);
                break;
            case 3:
                this.f36982m.putInt("type", 3);
                break;
            case 4:
                this.f36982m.putInt("type", 4);
                break;
            case 5:
                this.f36982m.putInt("type", 5);
                break;
            case 6:
                this.f36982m.putInt("type", 6);
                break;
            case 7:
                this.f36982m.putInt("type", 7);
                break;
            case 8:
                this.f36982m.putInt("type", 8);
                break;
            case 9:
                this.f36982m.putInt("type", 9);
                break;
            case 10:
                this.f36982m.putInt("type", 10);
                break;
            case 11:
                this.f36982m.putInt("type", 11);
                break;
            default:
                this.f36982m.putInt("type", 0);
                break;
        }
    }

    public void setAnimateEndSize(int i10, int i11) {
        if (this.f36982m == null) {
            this.f36982m = new Bundle();
        }
        this.f36982m.putInt("en_w", i10);
        this.f36982m.putInt("en_h", i11);
    }

    public void setAnimateStartSize(int i10, int i11) {
        if (this.f36982m == null) {
            this.f36982m = new Bundle();
        }
        this.f36982m.putInt("st_w", i10);
        this.f36982m.putInt("st_h", i11);
    }

    public void setBound(int i10) {
        this.f36970a = i10;
    }

    public void setClickRect(ArrayList<Bundle> arrayList) {
        this.f36981l = arrayList;
    }

    public void setCoordType(CoordType coordType) {
        this.f36978i = coordType;
    }

    public void setDelay(Bundle bundle) {
        this.f36983n = bundle;
    }

    public void setGeoPoint(GeoPoint geoPoint) {
        this.f36973d = geoPoint;
    }

    public void setGeoZ(float f10) {
        this.f36984o = f10;
    }

    public void setGifData(byte[] bArr) {
        this.f36985p = bArr;
    }

    public void setId(String str) {
        this.f36977h = str;
    }

    public void setIndoorPoi(int i10) {
        this.f36988s = i10;
    }

    public void setLevel(int i10) {
        this.f36971b = i10;
    }

    public void setMarker(Drawable drawable) {
        this.f36976g = drawable;
    }

    public void setMask(int i10) {
        this.f36972c = i10;
    }

    public void setMultiplyDpi(int i10) {
        this.f36987r = i10;
    }

    public void setScale(float f10) {
        this.f36986q = f10;
    }

    public void setSnippet(String str) {
        this.f36975f = str;
    }

    public void setSubAnimateEffect(AnimationSubType animationSubType) {
        if (this.f36982m == null) {
            this.f36982m = new Bundle();
        }
        int i10 = C7640a.f36990b[animationSubType.ordinal()];
        Bundle bundle = this.f36982m;
        if (i10 != 1) {
            bundle.putInt("sub_type", 0);
        } else {
            bundle.putInt("sub_type", 1);
        }
    }

    public void setTitle(String str) {
        this.f36974e = str;
    }

    public void setAnchor(float f10, float f11) {
        this.f36979j = f10;
        this.f36980k = f11;
    }
}
