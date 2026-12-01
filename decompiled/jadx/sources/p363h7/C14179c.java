package p363h7;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import bo.InterfaceC2014e;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import jo.C15099c;
import p029b7.C1527h;
import p029b7.C1530k;
import p029b7.C1536q;
import p045c7.C2144i;
import p045c7.C2145j;
import p045c7.EnumC2138c;
import p045c7.InterfaceC2136a;
import p272d2.C12946b;
import p348g7.C13894q;
import p388i7.C14510a;
import p388i7.C14518i;
import p490n6.C16416j0;
import p490n6.C16427u;
import p490n6.InterfaceC16424r;
import p508o6.C16652a;
import p508o6.C16660e;
import p508o6.C16664g;
import p508o6.C16668i;
import p508o6.C16688v;
import p508o6.InterfaceC16670j;
import p508o6.InterfaceC16686t;
import p562po.C17519b;
import p571q6.C17615q;
import p614rp.AbstractC18249s;
import p687vo.C19604b0;
import p687vo.C19606c0;
import p739xn.C20221e0;
import to.C18912h;

/* JADX INFO: renamed from: h7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C14179c implements InterfaceC16670j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16686t f78287a;

    /* JADX INFO: renamed from: b */
    public final C1536q f78288b;

    /* JADX INFO: renamed from: h7.c$a */
    public static final class a implements InterfaceC16670j.a {
        @Override // p508o6.InterfaceC16670j.a
        /* JADX INFO: renamed from: a */
        public InterfaceC16670j mo74618a(C17615q c17615q, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            if (m74619b(c17615q.m86024b())) {
                return new C14179c(c17615q.m86025c(), c1536q);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m74619b(String str) {
            return str != null && C19606c0.m93828U(str, "video/", false, 2, null);
        }
    }

    public C14179c(InterfaceC16686t interfaceC16686t, C1536q c1536q) {
        this.f78287a = interfaceC16686t;
        this.f78288b = c1536q;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[PHI: r3
      0x0056: PHI (r3v11 int) = (r3v8 int), (r3v8 int), (r3v32 int), (r3v32 int) binds: [B:35:0x0070, B:37:0x0076, B:22:0x0049, B:24:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p508o6.InterfaceC16670j
    /* JADX INFO: renamed from: a */
    public Object mo74612a(InterfaceC2014e<? super C16664g> interfaceC2014e) throws Exception {
        int iIntValue;
        Integer numM93802v;
        int iIntValue2;
        Integer numM93802v2;
        C2144i c2144iM9134a;
        int i10;
        Bitmap bitmapM75864b;
        Integer numM93802v3;
        Integer numM93802v4;
        Integer numM93802v5;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            m74617f(mediaMetadataRetriever, this.f78287a);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
            int iIntValue3 = (strExtractMetadata == null || (numM93802v5 = C19604b0.m93802v(strExtractMetadata)) == null) ? 0 : numM93802v5.intValue();
            if (iIntValue3 == 90 || iIntValue3 == 270) {
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                iIntValue = (strExtractMetadata2 == null || (numM93802v2 = C19604b0.m93802v(strExtractMetadata2)) == null) ? 0 : numM93802v2.intValue();
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(18);
                if (strExtractMetadata3 == null || (numM93802v = C19604b0.m93802v(strExtractMetadata3)) == null) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = numM93802v.intValue();
                }
            } else {
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(18);
                iIntValue = (strExtractMetadata4 == null || (numM93802v4 = C19604b0.m93802v(strExtractMetadata4)) == null) ? 0 : numM93802v4.intValue();
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(19);
                if (strExtractMetadata5 == null || (numM93802v3 = C19604b0.m93802v(strExtractMetadata5)) == null) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = numM93802v3.intValue();
                }
            }
            int width = iIntValue;
            int height = iIntValue2;
            if (width <= 0 || height <= 0) {
                c2144iM9134a = C2144i.f9784d;
            } else {
                long jM83507b = C16668i.m83507b(width, height, this.f78288b.m8129k(), this.f78288b.m8128j(), C1527h.m8093f(this.f78288b));
                double dM83509d = C16668i.m83509d(width, height, C13894q.m73677c(jM83507b), C13894q.m73678d(jM83507b), this.f78288b.m8128j());
                if (this.f78288b.m8127i() == EnumC2138c.INEXACT) {
                    dM83509d = C18912h.m91894f(dM83509d, 1.0d);
                }
                c2144iM9134a = C2145j.m9134a(C17519b.m85530a(((double) width) * dM83509d), C17519b.m85530a(dM83509d * ((double) height)));
            }
            C2144i c2144i = c2144iM9134a;
            long jM74613b = m74613b(mediaMetadataRetriever);
            InterfaceC2136a interfaceC2136aM9130a = c2144i.m9130a();
            InterfaceC2136a interfaceC2136aM9131b = c2144i.m9131b();
            int i11 = Build.VERSION.SDK_INT;
            Bitmap bitmapM75865c = null;
            if (i11 < 28 || C14177a.m74602a(this.f78288b) < 0) {
                if (i11 >= 27 && (interfaceC2136aM9130a instanceof InterfaceC2136a.a) && (interfaceC2136aM9131b instanceof InterfaceC2136a.a)) {
                    i10 = i11;
                    bitmapM75865c = C14518i.m75865c(mediaMetadataRetriever, jM74613b, C14177a.m74604c(this.f78288b), ((InterfaceC2136a.a) interfaceC2136aM9130a).m9123f(), ((InterfaceC2136a.a) interfaceC2136aM9131b).m9123f(), C1530k.m8106j(this.f78288b));
                } else {
                    i10 = i11;
                    bitmapM75864b = C14518i.m75864b(mediaMetadataRetriever, jM74613b, C14177a.m74604c(this.f78288b), C1530k.m8106j(this.f78288b));
                    if (bitmapM75864b != null) {
                        width = bitmapM75864b.getWidth();
                        height = bitmapM75864b.getHeight();
                    }
                }
                bitmapM75864b = bitmapM75865c;
            } else {
                bitmapM75864b = C14518i.m75863a(mediaMetadataRetriever, C14177a.m74602a(this.f78288b), C1530k.m8106j(this.f78288b));
                if (bitmapM75864b != null) {
                    width = bitmapM75864b.getWidth();
                    height = bitmapM75864b.getHeight();
                    i10 = i11;
                } else {
                    i10 = i11;
                    bitmapM75864b = bitmapM75865c;
                }
            }
            if (bitmapM75864b == null) {
                throw new IllegalStateException(("Failed to decode frame at " + jM74613b + " microseconds.").toString());
            }
            Bitmap bitmapM74616e = m74616e(bitmapM75864b, c2144i);
            boolean z10 = true;
            if (width > 0 && height > 0 && C16668i.m83509d(width, height, bitmapM74616e.getWidth(), bitmapM74616e.getHeight(), this.f78288b.m8128j()) >= 1.0d) {
                z10 = false;
            }
            C16664g c16664g = new C16664g(C16427u.m82656c(new BitmapDrawable(this.f78288b.m8121c().getResources(), bitmapM74616e)), z10);
            if (i10 >= 29) {
                C12946b.m69853a(mediaMetadataRetriever);
                return c16664g;
            }
            mediaMetadataRetriever.release();
            return c16664g;
        } catch (Throwable th2) {
            if (Build.VERSION.SDK_INT >= 29) {
                C12946b.m69853a(mediaMetadataRetriever);
            } else {
                mediaMetadataRetriever.release();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m74613b(MediaMetadataRetriever mediaMetadataRetriever) {
        Long lM93804x;
        long jM74603b = C14177a.m74603b(this.f78288b);
        long jLongValue = 0;
        if (jM74603b >= 0) {
            return jM74603b;
        }
        double dM74605d = C14177a.m74605d(this.f78288b);
        if (dM74605d < 0.0d) {
            return 0L;
        }
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
        if (strExtractMetadata != null && (lM93804x = C19604b0.m93804x(strExtractMetadata)) != null) {
            jLongValue = lM93804x.longValue();
        }
        return ((long) 1000) * C17519b.m85532c(dM74605d * jLongValue);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m74614c(Bitmap bitmap, C1536q c1536q) {
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        return config != config2 || C1530k.m8106j(c1536q) == config2;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m74615d(Bitmap bitmap, C1536q c1536q, C2144i c2144i) {
        if (c1536q.m8127i() == EnumC2138c.INEXACT) {
            return true;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        InterfaceC2136a interfaceC2136aM9133d = c2144i.m9133d();
        int iM9123f = interfaceC2136aM9133d instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9133d).m9123f() : bitmap.getWidth();
        InterfaceC2136a interfaceC2136aM9132c = c2144i.m9132c();
        return C16668i.m83509d(width, height, iM9123f, interfaceC2136aM9132c instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9132c).m9123f() : bitmap.getHeight(), c1536q.m8128j()) == 1.0d;
    }

    /* JADX INFO: renamed from: e */
    public final Bitmap m74616e(Bitmap bitmap, C2144i c2144i) {
        if (m74614c(bitmap, this.f78288b) && m74615d(bitmap, this.f78288b, c2144i)) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        InterfaceC2136a interfaceC2136aM9133d = c2144i.m9133d();
        int iM9123f = interfaceC2136aM9133d instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9133d).m9123f() : bitmap.getWidth();
        InterfaceC2136a interfaceC2136aM9132c = c2144i.m9132c();
        float fM83509d = (float) C16668i.m83509d(width, height, iM9123f, interfaceC2136aM9132c instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9132c).m9123f() : bitmap.getHeight(), this.f78288b.m8128j());
        int iM85531b = C17519b.m85531b(bitmap.getWidth() * fM83509d);
        int iM85531b2 = C17519b.m85531b(bitmap.getHeight() * fM83509d);
        Bitmap.Config configM8106j = C1530k.m8106j(this.f78288b) == Bitmap.Config.HARDWARE ? Bitmap.Config.ARGB_8888 : C1530k.m8106j(this.f78288b);
        Paint paint = new Paint(3);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM85531b, iM85531b2, configM8106j);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(fM83509d, fM83509d);
        canvas.drawBitmap(bitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, paint);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: f */
    public final void m74617f(MediaMetadataRetriever mediaMetadataRetriever, InterfaceC16686t interfaceC16686t) throws IllegalAccessException, IOException, InvocationTargetException {
        InterfaceC16686t.a aVarMo83533r = interfaceC16686t.mo83533r();
        if (aVarMo83533r instanceof C14178b.c) {
            mediaMetadataRetriever.setDataSource(((C14178b.c) aVarMo83533r).m74611a());
            return;
        }
        if (aVarMo83533r instanceof C16652a) {
            AssetFileDescriptor assetFileDescriptorOpenFd = this.f78288b.m8121c().getAssets().openFd(((C16652a) aVarMo83533r).m83482a());
            try {
                mediaMetadataRetriever.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(assetFileDescriptorOpenFd, null);
                return;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(assetFileDescriptorOpenFd, th2);
                    throw th3;
                }
            }
        }
        if (aVarMo83533r instanceof C16660e) {
            mediaMetadataRetriever.setDataSource(this.f78288b.m8121c(), C16416j0.m82628a(((C16660e) aVarMo83533r).m83494b()));
            return;
        }
        if (!(aVarMo83533r instanceof C16688v)) {
            if (interfaceC16686t.getFileSystem() == AbstractC18249s.f93389b) {
                mediaMetadataRetriever.setDataSource(interfaceC16686t.mo83529T0().toFile().getPath());
                return;
            } else {
                mediaMetadataRetriever.setDataSource(new C14510a(interfaceC16686t.getFileSystem().mo88543Z(interfaceC16686t.mo83529T0())));
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder("android.resource://");
        C16688v c16688v = (C16688v) aVarMo83533r;
        sb2.append(c16688v.m83538a());
        sb2.append('/');
        sb2.append(c16688v.m83539b());
        mediaMetadataRetriever.setDataSource(sb2.toString());
    }
}
