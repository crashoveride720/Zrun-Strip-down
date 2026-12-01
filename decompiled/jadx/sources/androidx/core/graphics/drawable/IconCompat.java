package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.C1207l0;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.C10591b;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import p490n6.C16412h0;
import p614rp.C18229i;
import p630t1.C18589c;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    public static final PorterDuff.Mode f3684k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f3685a;

    /* JADX INFO: renamed from: b */
    public Object f3686b;

    /* JADX INFO: renamed from: c */
    public byte[] f3687c;

    /* JADX INFO: renamed from: d */
    public Parcelable f3688d;

    /* JADX INFO: renamed from: e */
    public int f3689e;

    /* JADX INFO: renamed from: f */
    public int f3690f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f3691g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f3692h;

    /* JADX INFO: renamed from: i */
    public String f3693i;

    /* JADX INFO: renamed from: j */
    public String f3694j;

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$a */
    public static class C0746a {
        /* JADX INFO: renamed from: a */
        public static int m3792a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0748c.m3798a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            }
        }

        /* JADX INFO: renamed from: b */
        public static String m3793b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0748c.m3799b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        public static int m3794c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0748c.m3800c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e10);
                return -1;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e12);
                return -1;
            }
        }

        /* JADX INFO: renamed from: d */
        public static Uri m3795d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C0748c.m3801d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            }
        }

        /* JADX INFO: renamed from: e */
        public static Icon m3796e(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f3685a) {
                case -1:
                    return (Icon) iconCompat.f3686b;
                case 0:
                default:
                    C16412h0.m82600a("Unknown type");
                    return null;
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f3686b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.m3783g(), iconCompat.f3689e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f3686b, iconCompat.f3689e, iconCompat.f3690f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f3686b);
                    break;
                case 5:
                    iconCreateWithBitmap = C0747b.m3797a((Bitmap) iconCompat.f3686b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = C0749d.m3802a(iconCompat.m3785i());
                    } else {
                        if (context == null) {
                            C18229i.m88596a("Context is required to resolve the file uri of the icon: ", iconCompat.m3785i());
                            return null;
                        }
                        InputStream inputStreamM3786j = iconCompat.m3786j(context);
                        if (inputStreamM3786j == null) {
                            C1207l0.m6522a("Cannot load adaptive icon from uri: ", iconCompat.m3785i());
                            return null;
                        }
                        iconCreateWithBitmap = C0747b.m3797a(BitmapFactory.decodeStream(inputStreamM3786j));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f3691g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f3692h;
            if (mode != IconCompat.f3684k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$b */
    public static class C0747b {
        /* JADX INFO: renamed from: a */
        public static Icon m3797a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$c */
    public static class C0748c {
        /* JADX INFO: renamed from: a */
        public static int m3798a(Object obj) {
            return ((Icon) obj).getResId();
        }

        /* JADX INFO: renamed from: b */
        public static String m3799b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        /* JADX INFO: renamed from: c */
        public static int m3800c(Object obj) {
            return ((Icon) obj).getType();
        }

        /* JADX INFO: renamed from: d */
        public static Uri m3801d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$d */
    public static class C0749d {
        /* JADX INFO: renamed from: a */
        public static Icon m3802a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f3685a = -1;
        this.f3687c = null;
        this.f3688d = null;
        this.f3689e = 0;
        this.f3690f = 0;
        this.f3691g = null;
        this.f3692h = f3684k;
        this.f3693i = null;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m3776a(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, LlmConfig.TEMPERATURE_MIN, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static IconCompat m3777b(Bitmap bitmap) {
        C18589c.m89995c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f3686b = bitmap;
        return iconCompat;
    }

    /* JADX INFO: renamed from: c */
    public static IconCompat m3778c(Context context, int i10) {
        C18589c.m89995c(context);
        return m3779d(context.getResources(), context.getPackageName(), i10);
    }

    /* JADX INFO: renamed from: d */
    public static IconCompat m3779d(Resources resources, String str, int i10) {
        C18589c.m89995c(str);
        if (i10 == 0) {
            C16412h0.m82600a("Drawable resource ID must not be 0");
            return null;
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f3689e = i10;
        if (resources != null) {
            try {
                iconCompat.f3686b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                C16412h0.m82600a("Icon resource cannot be found");
                return null;
            }
        } else {
            iconCompat.f3686b = str;
        }
        iconCompat.f3694j = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: p */
    public static String m3780p(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: e */
    public Bitmap m3781e() {
        int i10 = this.f3685a;
        if (i10 == -1) {
            Object obj = this.f3686b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.f3686b;
        }
        if (i10 == 5) {
            return m3776a((Bitmap) this.f3686b, true);
        }
        C10591b.m61653a("called getBitmap() on ", this);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public int m3782f() {
        int i10 = this.f3685a;
        if (i10 == -1) {
            return C0746a.m3792a(this.f3686b);
        }
        if (i10 == 2) {
            return this.f3689e;
        }
        C10591b.m61653a("called getResId() on ", this);
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public String m3783g() {
        int i10 = this.f3685a;
        if (i10 == -1) {
            return C0746a.m3793b(this.f3686b);
        }
        if (i10 == 2) {
            String str = this.f3694j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f3686b).split(SystemInfoUtil.COLON, -1)[0] : this.f3694j;
        }
        C10591b.m61653a("called getResPackage() on ", this);
        return null;
    }

    /* JADX INFO: renamed from: h */
    public int m3784h() {
        int i10 = this.f3685a;
        return i10 == -1 ? C0746a.m3794c(this.f3686b) : i10;
    }

    /* JADX INFO: renamed from: i */
    public Uri m3785i() {
        int i10 = this.f3685a;
        if (i10 == -1) {
            return C0746a.m3795d(this.f3686b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f3686b);
        }
        C10591b.m61653a("called getUri() on ", this);
        return null;
    }

    /* JADX INFO: renamed from: j */
    public InputStream m3786j(Context context) {
        Uri uriM3785i = m3785i();
        String scheme = uriM3785i.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriM3785i);
            } catch (Exception e10) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriM3785i, e10);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f3686b));
        } catch (FileNotFoundException e11) {
            Log.w("IconCompat", "Unable to load image from path: " + uriM3785i, e11);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m3787k() {
        this.f3692h = PorterDuff.Mode.valueOf(this.f3693i);
        switch (this.f3685a) {
            case -1:
                Parcelable parcelable = this.f3688d;
                if (parcelable == null) {
                    C16412h0.m82600a("Invalid icon");
                } else {
                    this.f3686b = parcelable;
                }
                break;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f3688d;
                if (parcelable2 == null) {
                    byte[] bArr = this.f3687c;
                    this.f3686b = bArr;
                    this.f3685a = 3;
                    this.f3689e = 0;
                    this.f3690f = bArr.length;
                } else {
                    this.f3686b = parcelable2;
                }
                break;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f3687c, Charset.forName("UTF-16"));
                this.f3686b = str;
                if (this.f3685a == 2 && this.f3694j == null) {
                    this.f3694j = str.split(SystemInfoUtil.COLON, -1)[0];
                    break;
                }
                break;
            case 3:
                this.f3686b = this.f3687c;
                break;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m3788l(boolean z10) {
        this.f3693i = this.f3692h.name();
        switch (this.f3685a) {
            case -1:
                if (!z10) {
                    this.f3688d = (Parcelable) this.f3686b;
                } else {
                    C16412h0.m82600a("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                break;
            case 1:
            case 5:
                Object obj = this.f3686b;
                if (!z10) {
                    this.f3688d = (Parcelable) obj;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f3687c = byteArrayOutputStream.toByteArray();
                }
                break;
            case 2:
                this.f3687c = ((String) this.f3686b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                this.f3687c = (byte[]) this.f3686b;
                break;
            case 4:
            case 6:
                this.f3687c = this.f3686b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
    }

    /* JADX INFO: renamed from: m */
    public Bundle m3789m() {
        Bundle bundle = new Bundle();
        switch (this.f3685a) {
            case -1:
                bundle.putParcelable(MapBundleKey.MapObjKey.OBJ_SL_OBJ, (Parcelable) this.f3686b);
                break;
            case 0:
            default:
                C16412h0.m82600a("Invalid icon");
                return null;
            case 1:
            case 5:
                bundle.putParcelable(MapBundleKey.MapObjKey.OBJ_SL_OBJ, (Bitmap) this.f3686b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString(MapBundleKey.MapObjKey.OBJ_SL_OBJ, (String) this.f3686b);
                break;
            case 3:
                bundle.putByteArray(MapBundleKey.MapObjKey.OBJ_SL_OBJ, (byte[]) this.f3686b);
                break;
        }
        bundle.putInt("type", this.f3685a);
        bundle.putInt("int1", this.f3689e);
        bundle.putInt("int2", this.f3690f);
        bundle.putString("string1", this.f3694j);
        ColorStateList colorStateList = this.f3691g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f3692h;
        if (mode != f3684k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    @Deprecated
    /* JADX INFO: renamed from: n */
    public Icon m3790n() {
        return m3791o(null);
    }

    /* JADX INFO: renamed from: o */
    public Icon m3791o(Context context) {
        return C0746a.m3796e(this, context);
    }

    public String toString() {
        if (this.f3685a == -1) {
            return String.valueOf(this.f3686b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(m3780p(this.f3685a));
        switch (this.f3685a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f3686b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f3686b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f3694j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(m3782f())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f3689e);
                if (this.f3690f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f3690f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f3686b);
                break;
        }
        if (this.f3691g != null) {
            sb2.append(" tint=");
            sb2.append(this.f3691g);
        }
        if (this.f3692h != f3684k) {
            sb2.append(" mode=");
            sb2.append(this.f3692h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i10) {
        this.f3687c = null;
        this.f3688d = null;
        this.f3689e = 0;
        this.f3690f = 0;
        this.f3691g = null;
        this.f3692h = f3684k;
        this.f3693i = null;
        this.f3685a = i10;
    }
}
