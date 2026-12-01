package p756yd;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.google.android.gms.ads.internal.zzl;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Objects;
import p657ud.C19070s;
import p781zd.AbstractC21138b0;
import p781zd.C21148d2;

/* JADX INFO: renamed from: yd.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C20652u extends AbstractC21138b0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC20655x f101502c;

    public /* synthetic */ C20652u(BinderC20655x binderC20655x, byte[] bArr) {
        Objects.requireNonNull(binderC20655x);
        this.f101502c = binderC20655x;
    }

    @Override // p781zd.AbstractC21138b0
    /* JADX INFO: renamed from: a */
    public final void mo54001a() {
        final BitmapDrawable bitmapDrawable;
        BinderC20655x binderC20655x = this.f101502c;
        Bitmap bitmapM98972a = C19070s.m92433C().m98972a(Integer.valueOf(binderC20655x.f101505b.zzo.zzf));
        if (bitmapM98972a != null) {
            C19070s.m92441g();
            zzl zzlVar = binderC20655x.f101505b.zzo;
            boolean z10 = zzlVar.zzd;
            float f10 = zzlVar.zze;
            Activity activity = binderC20655x.f101504a;
            if (!z10 || f10 <= LlmConfig.TEMPERATURE_MIN || f10 > 25.0f) {
                bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmapM98972a);
            } else {
                try {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapM98972a, bitmapM98972a.getWidth(), bitmapM98972a.getHeight(), false);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
                    RenderScript renderScriptCreate = RenderScript.create(activity);
                    ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                    Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
                    Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                    scriptIntrinsicBlurCreate.setRadius(f10);
                    scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                    scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                    allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
                    bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmapCreateBitmap);
                } catch (RuntimeException unused) {
                    bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmapM98972a);
                }
            }
            C21148d2.f102776l.post(new Runnable() { // from class: yd.t
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f101500a.f101502c.f101504a.getWindow().setBackgroundDrawable(bitmapDrawable);
                }
            });
        }
    }
}
