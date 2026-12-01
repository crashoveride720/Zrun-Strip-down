package com.baidu.platform.comapi.map;

import android.text.TextUtils;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7661f {

    /* JADX INFO: renamed from: a */
    protected C7681z f37137a;

    /* JADX INFO: renamed from: b */
    public boolean f37138b;

    /* JADX INFO: renamed from: c */
    public boolean f37139c;

    /* JADX INFO: renamed from: d */
    public boolean f37140d;

    /* JADX INFO: renamed from: e */
    public boolean f37141e;

    /* JADX INFO: renamed from: f */
    public boolean f37142f;

    /* JADX INFO: renamed from: g */
    public boolean f37143g;

    /* JADX INFO: renamed from: h */
    public boolean f37144h;

    /* JADX INFO: renamed from: i */
    public String f37145i;

    /* JADX INFO: renamed from: j */
    public boolean f37146j;

    /* JADX INFO: renamed from: o */
    protected double[] f37151o;

    /* JADX INFO: renamed from: p */
    protected double[] f37152p;

    /* JADX INFO: renamed from: q */
    protected int[] f37153q;

    /* JADX INFO: renamed from: u */
    protected JsonBuilder f37157u;

    /* JADX INFO: renamed from: k */
    public float f37147k = 5.0f;

    /* JADX INFO: renamed from: l */
    private boolean f37148l = false;

    /* JADX INFO: renamed from: m */
    private int f37149m = 0;

    /* JADX INFO: renamed from: n */
    private int f37150n = 0;

    /* JADX INFO: renamed from: r */
    protected GeoPoint f37154r = new GeoPoint(0, 0);

    /* JADX INFO: renamed from: s */
    protected GeoPoint f37155s = new GeoPoint(0, 0);

    /* JADX INFO: renamed from: t */
    protected boolean f37156t = true;

    /* JADX INFO: renamed from: v */
    protected int f37158v = -1;

    /* JADX INFO: renamed from: w */
    protected int f37159w = 0;

    public AbstractC7661f(C7681z c7681z) {
        this.f37137a = c7681z;
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo40894a();

    /* JADX INFO: renamed from: a */
    public String m40895a(int i10) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        this.f37157u = jsonBuilder;
        jsonBuilder.object();
        int i11 = 0;
        if (i10 == 0) {
            this.f37157u.key("path").arrayValue();
            if (this.f37151o != null) {
                int i12 = 0;
                while (true) {
                    double[] dArr = this.f37151o;
                    if (i12 >= dArr.length) {
                        break;
                    }
                    this.f37157u.value(dArr[i12]);
                    i12++;
                }
            }
            this.f37157u.endArrayValue();
            this.f37157u.key("arrColor").arrayValue();
            if (this.f37153q != null) {
                int i13 = 0;
                while (true) {
                    int[] iArr = this.f37153q;
                    if (i13 >= iArr.length) {
                        break;
                    }
                    this.f37157u.value(iArr[i13]);
                    i13++;
                }
            }
            this.f37157u.endArrayValue();
            this.f37157u.key("useColorArray").value(this.f37143g);
        } else if (i10 == 1) {
            this.f37157u.key("sgeo");
            this.f37157u.object();
            this.f37157u.key(BluetoothConstant.BOUND_FUNCTION).arrayValue();
            GeoPoint geoPoint = this.f37154r;
            if (geoPoint != null && this.f37155s != null) {
                this.f37157u.value(geoPoint.getLongitude());
                this.f37157u.value(this.f37154r.getLatitude());
                this.f37157u.value(this.f37155s.getLongitude());
                this.f37157u.value(this.f37155s.getLatitude());
            }
            this.f37157u.endArrayValue();
            int i14 = this.f37159w;
            JsonBuilder jsonBuilder2 = this.f37157u;
            if (i14 == 4) {
                jsonBuilder2.key("type").value(3);
            } else {
                jsonBuilder2.key("type").value(this.f37159w);
            }
            this.f37157u.key("elements").arrayValue();
            this.f37157u.object();
            this.f37157u.key("points").arrayValue();
            if (this.f37151o != null) {
                int i15 = 0;
                while (true) {
                    double[] dArr2 = this.f37151o;
                    if (i15 >= dArr2.length) {
                        break;
                    }
                    this.f37157u.value(dArr2[i15]);
                    i15++;
                }
            }
            this.f37157u.endArrayValue();
            this.f37157u.endObject();
            this.f37157u.endArrayValue();
            this.f37157u.endObject();
        }
        this.f37157u.key("ud").value(String.valueOf(hashCode()));
        this.f37157u.key(MapBundleKey.MapObjKey.OBJ_DIR).value(0);
        C7681z c7681z = this.f37137a;
        if (c7681z == null || c7681z.m40935c() == 0) {
            int i16 = this.f37159w;
            if (i16 == 3) {
                this.f37157u.key("ty").value(FeatureCodes.TRACK_3D);
            } else {
                JsonBuilder jsonBuilder3 = this.f37157u;
                if (i16 == 4) {
                    jsonBuilder3.key("ty").value(3200);
                } else {
                    jsonBuilder3.key("ty").value(-1);
                }
            }
        } else {
            this.f37157u.key(MapBundleKey.MapObjKey.OBJ_NORMALSTYTLE).value(this.f37137a.m40935c());
            this.f37157u.key(MapBundleKey.MapObjKey.OBJ_FOCUSSTYTLE).value(this.f37137a.m40935c());
            this.f37157u.key("ty").value(32);
        }
        this.f37157u.key(MapBundleKey.MapObjKey.OBJ_OFFSET).value(0);
        this.f37157u.key("in").value(0);
        this.f37157u.key("tx").value("");
        this.f37157u.key("dis").value(0);
        this.f37157u.key("align").value(0);
        if (this.f37138b) {
            this.f37157u.key("dash").value(1);
            this.f37157u.key("ty").value(this.f37159w);
        }
        if (this.f37139c) {
            this.f37157u.key("trackMove").object();
            this.f37157u.key("pointStyle").value(((C7642a0) this.f37137a).m40784e());
            this.f37157u.endObject();
        }
        boolean z10 = this.f37141e;
        JsonBuilder jsonBuilder4 = this.f37157u;
        if (z10) {
            jsonBuilder4.key("cancelDataReduction").value(1);
        } else {
            jsonBuilder4.key("cancelDataReduction").value(0);
        }
        boolean z11 = this.f37142f;
        JsonBuilder jsonBuilder5 = this.f37157u;
        if (z11) {
            jsonBuilder5.key("cancelSmooth").value(1);
        } else {
            jsonBuilder5.key("cancelSmooth").value(0);
        }
        boolean z12 = this.f37146j;
        JsonBuilder jsonBuilder6 = this.f37157u;
        if (z12) {
            jsonBuilder6.key("isTrackBloom").value(1);
            this.f37157u.key("bloomSpeed").value(this.f37147k);
        } else {
            jsonBuilder6.key("isTrackBloom").value(0);
        }
        if (this.f37140d) {
            this.f37157u.key("pointMove").object();
            boolean z13 = this.f37144h;
            JsonBuilder jsonBuilder7 = this.f37157u;
            if (z13) {
                jsonBuilder7.key("use3dPoint").value(1);
            } else {
                jsonBuilder7.key("use3dPoint").value(0);
            }
            boolean z14 = this.f37148l;
            JsonBuilder jsonBuilder8 = this.f37157u;
            if (z14) {
                jsonBuilder8.key("duration").value(this.f37149m);
                this.f37157u.key("easingCurve").value(this.f37150n);
                this.f37148l = false;
            } else {
                jsonBuilder8.key("duration").value(0);
                this.f37157u.key("easingCurve").value(0);
            }
            this.f37157u.key("pointArray").arrayValue();
            if (this.f37152p != null) {
                while (true) {
                    double[] dArr3 = this.f37152p;
                    if (i11 >= dArr3.length) {
                        break;
                    }
                    this.f37157u.value(dArr3[i11]);
                    i11++;
                }
            }
            this.f37157u.endArrayValue();
            if (!TextUtils.isEmpty(this.f37145i)) {
                this.f37157u.key("imagePath").value(this.f37145i);
            }
            this.f37157u.endObject();
        }
        this.f37157u.key(StyleAttr.NAME_STYLE).object();
        if (this.f37137a != null) {
            this.f37157u.key("width").value(this.f37137a.m40936d());
            this.f37157u.key("color").value(C7681z.m40930c(this.f37137a.m40931a()));
            int i17 = this.f37159w;
            if (i17 == 3 || i17 == 4) {
                this.f37157u.key("scolor").value(C7681z.m40930c(this.f37137a.m40933b()));
            }
        }
        this.f37157u.endObject();
        this.f37157u.endObject();
        return this.f37157u.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m40896a(boolean z10, int i10, int i11) {
        this.f37148l = z10;
        this.f37149m = i10;
        this.f37150n = i11;
    }
}
