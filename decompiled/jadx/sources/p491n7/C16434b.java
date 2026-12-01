package p491n7;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.C2552l0;
import com.airbnb.lottie.InterfaceC2533c;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.IOException;
import java.util.Map;
import p676v7.C19220e;
import p676v7.C19239x;

/* JADX INFO: renamed from: n7.b */
/* JADX INFO: loaded from: classes.dex */
public class C16434b {

    /* JADX INFO: renamed from: d */
    public static final Object f85827d = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f85828a;

    /* JADX INFO: renamed from: b */
    public final String f85829b;

    /* JADX INFO: renamed from: c */
    public final Map<String, C2552l0> f85830c;

    public C16434b(Drawable.Callback callback, String str, InterfaceC2533c interfaceC2533c, Map<String, C2552l0> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f85829b = str;
        } else {
            this.f85829b = str.concat(WatchConstant.FAT_FS_ROOT);
        }
        this.f85830c = map;
        m82688d(interfaceC2533c);
        if (callback instanceof View) {
            this.f85828a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f85828a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m82685a(String str) {
        C2552l0 c2552l0 = this.f85830c.get(str);
        if (c2552l0 == null) {
            return null;
        }
        Bitmap bitmapM10859b = c2552l0.m10859b();
        if (bitmapM10859b != null) {
            return bitmapM10859b;
        }
        Context context = this.f85828a;
        if (context == null) {
            return null;
        }
        String strM10860c = c2552l0.m10860c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM10860c.startsWith("data:") && strM10860c.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM10860c.substring(strM10860c.indexOf(44) + 1), 0);
                try {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    if (bitmapDecodeByteArray != null) {
                        return m82687c(str, C19239x.m92879m(bitmapDecodeByteArray, c2552l0.m10863f(), c2552l0.m10861d()));
                    }
                    C19220e.m92798c("Decoded image `" + str + "` is null.");
                    return null;
                } catch (IllegalArgumentException e10) {
                    C19220e.m92799d("Unable to decode image `" + str + "`.", e10);
                    return null;
                }
            } catch (IllegalArgumentException e11) {
                C19220e.m92799d("data URL did not have correct base64 format.", e11);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f85829b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f85829b + strM10860c), null, options);
                if (bitmapDecodeStream != null) {
                    return m82687c(str, C19239x.m92879m(bitmapDecodeStream, c2552l0.m10863f(), c2552l0.m10861d()));
                }
                C19220e.m92798c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e12) {
                C19220e.m92799d("Unable to decode image `" + str + "`.", e12);
                return null;
            }
        } catch (IOException e13) {
            C19220e.m92799d("Unable to open asset.", e13);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m82686b(Context context) {
        Context context2 = this.f85828a;
        if (context == null) {
            return context2 == null;
        }
        if (context2 instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f85828a;
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m82687c(String str, Bitmap bitmap) {
        synchronized (f85827d) {
            this.f85830c.get(str).m10864g(bitmap);
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: d */
    public void m82688d(InterfaceC2533c interfaceC2533c) {
    }
}
