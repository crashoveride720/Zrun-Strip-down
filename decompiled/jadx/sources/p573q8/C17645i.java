package p573q8;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: q8.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C17645i {

    /* JADX INFO: renamed from: a */
    public final int f90179a;

    /* JADX INFO: renamed from: b */
    public final int f90180b;

    /* JADX INFO: renamed from: c */
    public final Context f90181c;

    /* JADX INFO: renamed from: d */
    public final int f90182d;

    /* JADX INFO: renamed from: q8.i$a */
    public static final class a {

        /* JADX INFO: renamed from: i */
        public static final int f90183i = 1;

        /* JADX INFO: renamed from: a */
        public final Context f90184a;

        /* JADX INFO: renamed from: b */
        public ActivityManager f90185b;

        /* JADX INFO: renamed from: c */
        public c f90186c;

        /* JADX INFO: renamed from: e */
        public float f90188e;

        /* JADX INFO: renamed from: d */
        public float f90187d = 2.0f;

        /* JADX INFO: renamed from: f */
        public float f90189f = 0.4f;

        /* JADX INFO: renamed from: g */
        public float f90190g = 0.33f;

        /* JADX INFO: renamed from: h */
        public int f90191h = BmLocated.ALIGN_LEFT;

        public a(Context context) {
            this.f90188e = f90183i;
            this.f90184a = context;
            this.f90185b = (ActivityManager) context.getSystemService("activity");
            this.f90186c = new b(context.getResources().getDisplayMetrics());
            if (C17645i.m86156e(this.f90185b)) {
                this.f90188e = LlmConfig.TEMPERATURE_MIN;
            }
        }

        /* JADX INFO: renamed from: a */
        public C17645i m86161a() {
            return new C17645i(this);
        }
    }

    /* JADX INFO: renamed from: q8.i$b */
    public static final class b implements c {

        /* JADX INFO: renamed from: a */
        public final DisplayMetrics f90192a;

        public b(DisplayMetrics displayMetrics) {
            this.f90192a = displayMetrics;
        }

        @Override // p573q8.C17645i.c
        public int getHeightPixels() {
            return this.f90192a.heightPixels;
        }

        @Override // p573q8.C17645i.c
        public int getWidthPixels() {
            return this.f90192a.widthPixels;
        }
    }

    /* JADX INFO: renamed from: q8.i$c */
    public interface c {
        int getHeightPixels();

        int getWidthPixels();
    }

    public C17645i(a aVar) {
        this.f90181c = aVar.f90184a;
        boolean zM86156e = m86156e(aVar.f90185b);
        int i10 = aVar.f90191h;
        i10 = zM86156e ? i10 / 2 : i10;
        this.f90182d = i10;
        int iM86155c = m86155c(aVar.f90185b, aVar.f90189f, aVar.f90190g);
        float widthPixels = aVar.f90186c.getWidthPixels() * aVar.f90186c.getHeightPixels() * 4;
        int iRound = Math.round(aVar.f90188e * widthPixels);
        int iRound2 = Math.round(widthPixels * aVar.f90187d);
        int i11 = iM86155c - i10;
        int i12 = iRound2 + iRound;
        if (i12 <= i11) {
            this.f90180b = iRound2;
            this.f90179a = iRound;
        } else {
            float f10 = i11;
            float f11 = aVar.f90188e;
            float f12 = aVar.f90187d;
            float f13 = f10 / (f11 + f12);
            this.f90180b = Math.round(f12 * f13);
            this.f90179a = Math.round(f13 * aVar.f90188e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb2.append(m86160f(this.f90180b));
            sb2.append(", pool size: ");
            sb2.append(m86160f(this.f90179a));
            sb2.append(", byte array size: ");
            sb2.append(m86160f(i10));
            sb2.append(", memory class limited? ");
            sb2.append(i12 > iM86155c);
            sb2.append(", max size: ");
            sb2.append(m86160f(iM86155c));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f90185b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(m86156e(aVar.f90185b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m86155c(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (m86156e(activityManager)) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: e */
    public static boolean m86156e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    /* JADX INFO: renamed from: a */
    public int m86157a() {
        return this.f90182d;
    }

    /* JADX INFO: renamed from: b */
    public int m86158b() {
        return this.f90179a;
    }

    /* JADX INFO: renamed from: d */
    public int m86159d() {
        return this.f90180b;
    }

    /* JADX INFO: renamed from: f */
    public final String m86160f(int i10) {
        return Formatter.formatFileSize(this.f90181c, i10);
    }
}
