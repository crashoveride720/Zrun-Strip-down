package p447l1;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.baidu.platform.comapi.UIMsg;
import java.io.IOException;
import java.util.List;
import p426k1.C15179e;
import p592r1.C17971g;

/* JADX INFO: renamed from: l1.o */
/* JADX INFO: loaded from: classes.dex */
public class C15620o extends C15621p {
    /* JADX INFO: renamed from: i */
    public static FontFamily m80196i(CancellationSignal cancellationSignal, C17971g.b[] bVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (C17971g.b bVar : bVarArr) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(bVar.m87621d(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(bVar.m87622e()).setSlant(bVar.m87623f() ? 1 : 0).setTtcIndex(bVar.m87620c()).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th2) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (IOException e10) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: j */
    public static int m80197j(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p447l1.C15621p
    /* JADX INFO: renamed from: a */
    public Typeface mo80178a(Context context, C15179e.c cVar, Resources resources, int i10) {
        try {
            FontFamily.Builder builder = null;
            for (C15179e.d dVar : cVar.m78377a()) {
                try {
                    Font fontBuild = new Font.Builder(resources, dVar.m78379b()).setWeight(dVar.m78382e()).setSlant(dVar.m78383f() ? 1 : 0).setTtcIndex(dVar.m78380c()).setFontVariationSettings(dVar.m78381d()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m80198h(fontFamilyBuild, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // p447l1.C15621p
    /* JADX INFO: renamed from: b */
    public Typeface mo80179b(Context context, CancellationSignal cancellationSignal, C17971g.b[] bVarArr, int i10) {
        try {
            FontFamily fontFamilyM80196i = m80196i(cancellationSignal, bVarArr, context.getContentResolver());
            if (fontFamilyM80196i == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyM80196i).setStyle(m80198h(fontFamilyM80196i, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // p447l1.C15621p
    /* JADX INFO: renamed from: c */
    public Typeface mo80180c(Context context, CancellationSignal cancellationSignal, List<C17971g.b[]> list, int i10) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyM80196i = m80196i(cancellationSignal, list.get(0), contentResolver);
            if (fontFamilyM80196i == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyM80196i);
            for (int i11 = 1; i11 < list.size(); i11++) {
                FontFamily fontFamilyM80196i2 = m80196i(cancellationSignal, list.get(i11), contentResolver);
                if (fontFamilyM80196i2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyM80196i2);
                }
            }
            return customFallbackBuilder.setStyle(m80198h(fontFamilyM80196i, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // p447l1.C15621p
    /* JADX INFO: renamed from: d */
    public Typeface mo80181d(Context context, Resources resources, int i10, String str, int i11) {
        try {
            Font fontBuild = new Font.Builder(resources, i10).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final Font m80198h(FontFamily fontFamily, int i10) {
        FontStyle fontStyle = new FontStyle((i10 & 1) != 0 ? 700 : UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, (i10 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM80197j = m80197j(fontStyle, font.getStyle());
        for (int i11 = 1; i11 < fontFamily.getSize(); i11++) {
            Font font2 = fontFamily.getFont(i11);
            int iM80197j2 = m80197j(fontStyle, font2.getStyle());
            if (iM80197j2 < iM80197j) {
                font = font2;
                iM80197j = iM80197j2;
            }
        }
        return font;
    }
}
