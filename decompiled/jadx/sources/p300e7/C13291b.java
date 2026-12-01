package p300e7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import bo.InterfaceC2014e;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15512k0;
import p045c7.C2144i;
import p045c7.C2145j;
import p045c7.EnumC2141f;
import p045c7.InterfaceC2136a;
import p348g7.C13873b;
import p348g7.C13894q;
import p490n6.C16412h0;
import p508o6.C16668i;
import p562po.C17519b;

/* JADX INFO: renamed from: e7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13291b extends AbstractC13292c {

    /* JADX INFO: renamed from: a */
    public final float f74902a;

    /* JADX INFO: renamed from: b */
    public final float f74903b;

    /* JADX INFO: renamed from: c */
    public final float f74904c;

    /* JADX INFO: renamed from: d */
    public final float f74905d;

    /* JADX INFO: renamed from: e */
    public final String f74906e;

    public C13291b(float f10, float f11, float f12, float f13) {
        this.f74902a = f10;
        this.f74903b = f11;
        this.f74904c = f12;
        this.f74905d = f13;
        if (f10 < LlmConfig.TEMPERATURE_MIN || f11 < LlmConfig.TEMPERATURE_MIN || f12 < LlmConfig.TEMPERATURE_MIN || f13 < LlmConfig.TEMPERATURE_MIN) {
            C16412h0.m82600a("All radii must be >= 0.");
            throw null;
        }
        this.f74906e = C15512k0.m79893b(C13291b.class).mo79883g() + '-' + f10 + ',' + f11 + ',' + f12 + ',' + f13;
    }

    @Override // p300e7.AbstractC13292c
    /* JADX INFO: renamed from: a */
    public String mo71556a() {
        return this.f74906e;
    }

    @Override // p300e7.AbstractC13292c
    /* JADX INFO: renamed from: b */
    public Object mo71557b(Bitmap bitmap, C2144i c2144i, InterfaceC2014e<? super Bitmap> interfaceC2014e) {
        long jM71558c = m71558c(bitmap, c2144i);
        int iM73677c = C13894q.m73677c(jM71558c);
        int iM73678d = C13894q.m73678d(jM71558c);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM73677c, iM73678d, C13873b.m73615c(bitmap));
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paintM71559a = C13293d.m71559a(bitmap, iM73677c, iM73678d);
        float f10 = this.f74902a;
        float f11 = this.f74903b;
        if (f10 == f11) {
            float f12 = this.f74904c;
            if (f11 == f12 && f12 == this.f74905d) {
                canvas.drawRoundRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, iM73677c, iM73678d, f10, f10, paintM71559a);
                return bitmapCreateBitmap;
            }
        }
        float f13 = this.f74905d;
        float f14 = this.f74904c;
        float[] fArr = {f10, f10, f11, f11, f13, f13, f14, f14};
        RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, iM73677c, iM73678d);
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paintM71559a);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: c */
    public final long m71558c(Bitmap bitmap, C2144i c2144i) {
        if (C2145j.m9135b(c2144i)) {
            return C13894q.m73675a(bitmap.getWidth(), bitmap.getHeight());
        }
        InterfaceC2136a interfaceC2136aM9130a = c2144i.m9130a();
        InterfaceC2136a interfaceC2136aM9131b = c2144i.m9131b();
        if ((interfaceC2136aM9130a instanceof InterfaceC2136a.a) && (interfaceC2136aM9131b instanceof InterfaceC2136a.a)) {
            return C13894q.m73675a(((InterfaceC2136a.a) interfaceC2136aM9130a).m9123f(), ((InterfaceC2136a.a) interfaceC2136aM9131b).m9123f());
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        InterfaceC2136a interfaceC2136aM9133d = c2144i.m9133d();
        int iM9123f = interfaceC2136aM9133d instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9133d).m9123f() : Integer.MIN_VALUE;
        InterfaceC2136a interfaceC2136aM9132c = c2144i.m9132c();
        double dM83509d = C16668i.m83509d(width, height, iM9123f, interfaceC2136aM9132c instanceof InterfaceC2136a.a ? ((InterfaceC2136a.a) interfaceC2136aM9132c).m9123f() : Integer.MIN_VALUE, EnumC2141f.FILL);
        return C13894q.m73675a(C17519b.m85530a(((double) bitmap.getWidth()) * dM83509d), C17519b.m85530a(dM83509d * ((double) bitmap.getHeight())));
    }

    public C13291b(float f10) {
        this(f10, f10, f10, f10);
    }
}
