package com.baidu.platform.comapi.walknavi.segmentbrowse.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.TextView;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p197i.C7754a;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;
import com.baidu.platform.comapi.walknavi.p197i.EnumC7755b;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7764c;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.p223p.C7857h;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.segmentbrowse.widget.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7774d extends TextView {

    /* JADX INFO: renamed from: a */
    private static final String f37797a = "d";

    /* JADX INFO: renamed from: b */
    private Context f37798b;

    /* JADX INFO: renamed from: c */
    private C7754a f37799c;

    /* JADX INFO: renamed from: d */
    private String f37800d;

    /* JADX INFO: renamed from: e */
    protected int f37801e;

    /* JADX INFO: renamed from: f */
    protected int f37802f;

    public C7774d(Context context, C7754a c7754a, int i10) {
        super(context);
        this.f37798b = context;
        if (this.f37799c == null) {
            this.f37799c = new C7754a();
        }
        this.f37799c = c7754a;
        m41774a(-4, -3);
    }

    /* JADX INFO: renamed from: a */
    public void m41775a(Context context, int i10, Paint paint, boolean z10, int i11) {
        if (i10 == 1) {
            if (i11 == 1) {
                paint.setTextSize(C7772b.m41764a(context, 35.0f));
            } else {
                paint.setTextSize(C7772b.m41764a(context, 24.0f));
            }
            paint.setColor(Color.parseColor("#ffffff"));
            return;
        }
        if (!z10) {
            paint.setTextSize(C7772b.m41764a(context, 21.0f));
            if (i11 == 5 || i11 == 3 || i11 == 4 || i11 == 6 || i11 == 7) {
                paint.setColor(Color.parseColor("#ffffff"));
                return;
            } else {
                paint.setColor(Color.parseColor("#999999"));
                return;
            }
        }
        if (i11 == 1) {
            paint.setTextSize(C7772b.m41764a(context, 35.0f));
            paint.setColor(Color.parseColor("#ffffff"));
            return;
        }
        paint.setTextSize(C7772b.m41764a(context, 18.0f));
        if (i11 == 5 || i11 == 3 || i11 == 4 || i11 == 6 || i11 == 7) {
            paint.setColor(Color.parseColor("#ffffff"));
        } else {
            paint.setColor(Color.parseColor("#999999"));
        }
    }

    /* JADX INFO: renamed from: b */
    public RectF m41778b(Context context) {
        return new RectF(C7772b.m41764a(context, this.f37801e + 27), C7772b.m41764a(context, this.f37802f + 16), C7772b.m41764a(context, this.f37801e + 88), C7772b.m41764a(context, this.f37802f + 77));
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x014d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0165  */
    /* JADX WARN: Code duplicated, block: B:61:0x017b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0187  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ab A[LOOP:1: B:57:0x0160->B:66:0x01ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c1 A[SYNTHETIC] */
    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) throws CloneNotSupportedException {
        int iM41769a;
        ArrayList<C7773c> arrayListM41490e;
        boolean zM41777a;
        int size;
        int iM41773a;
        int i10;
        C7773c c7773cM41768a;
        float fM41771a;
        int i11;
        C7774d c7774d;
        boolean z10;
        int i12;
        Canvas canvas2;
        char[] cArr;
        float f10;
        int i13;
        Bitmap bitmapDecodeResource;
        C7774d c7774d2 = this;
        Canvas canvas3 = canvas;
        if (canvas3 != null && c7774d2.f37798b != null && c7774d2.f37799c != null) {
            canvas3.save();
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setTextSize(C7772b.m41764a(c7774d2.f37798b, 22.0f));
            if (TextUtils.isEmpty(c7774d2.f37799c.m41492f()) || C7764c.m41672c(c7774d2.f37799c.m41492f()) == 0) {
                iM41769a = c7774d2.m41769a(c7774d2.f37799c);
                if (c7774d2.f37799c.m41490e() != null && c7774d2.f37799c.m41490e().size() != 0) {
                    arrayListM41490e = c7774d2.f37799c.m41490e();
                    zM41777a = c7774d2.m41777a(arrayListM41490e);
                    int iM41772a = c7774d2.m41772a(c7774d2.f37798b, iM41769a, zM41777a);
                    size = arrayListM41490e.size();
                    if (c7774d2.f37799c.m41495h() == C7756c.m41512g() || C7756c.m41524r() == EnumC7755b.REFRESH_SEGMENTBROWSE || C7756c.m41524r() == EnumC7755b.GUIDING_TO_SEGMENTBROWSE || C7699b.m41013m().m41118t() == 4) {
                        c7774d2.m41770a(paint, -6710887);
                    } else {
                        c7774d2.m41770a(paint, -1);
                    }
                    iM41773a = iM41772a;
                    i10 = 0;
                    while (i10 < size) {
                        c7773cM41768a = arrayListM41490e.get(i10).m41768a();
                        fM41771a = c7774d2.m41771a(c7774d2.f37798b);
                        i11 = 0;
                        while (true) {
                            if (i11 < c7773cM41768a.f37795c.length) {
                                c7774d = c7774d2;
                                z10 = zM41777a;
                                i12 = size;
                                canvas2 = canvas3;
                                break;
                            }
                            int i14 = size;
                            c7774d2.m41775a(c7774d2.f37798b, i14, paint, zM41777a, c7773cM41768a.f37796d[i11]);
                            c7774d = c7774d2;
                            i12 = i14;
                            z10 = zM41777a;
                            cArr = c7773cM41768a.f37795c;
                            if (cArr != null) {
                                Paint paint2 = paint;
                                canvas2 = canvas;
                                f10 = fM41771a;
                                i13 = i11;
                                canvas2.drawText(cArr, i13, 1, f10, iM41773a, paint2);
                                paint = paint2;
                            } else {
                                canvas2 = canvas3;
                                f10 = fM41771a;
                                i13 = i11;
                            }
                            if (f10 > C7857h.m42335c(c7774d.f37798b) - C7857h.m42333a(c7774d.f37798b, 90)) {
                                canvas2.drawText(" ...", f10 + paint.measureText(" ..."), iM41773a, paint);
                                break;
                            }
                            fM41771a = f10 + paint.measureText(String.valueOf(c7773cM41768a.f37795c[i13]));
                            i11 = i13 + 1;
                            canvas3 = canvas2;
                            c7774d2 = c7774d;
                            zM41777a = z10;
                            size = i12;
                        }
                        iM41773a += c7774d.m41773a(c7774d.f37798b, z10);
                        i10++;
                        canvas3 = canvas2;
                        c7774d2 = c7774d;
                        zM41777a = z10;
                        size = i12;
                    }
                    canvas3.restore();
                }
            } else {
                if (WorkModeConfig.m41893b().m41900d()) {
                    bitmapDecodeResource = BitmapFactory.decodeResource(c7774d2.getResources(), C7764c.m41672c(c7774d2.f37799c.m41492f()));
                } else if (c7774d2.f37799c.m41495h() != C7756c.m41512g()) {
                    bitmapDecodeResource = BitmapFactory.decodeResource(c7774d2.getResources(), C7764c.m41671b(c7774d2.f37799c.m41492f()));
                } else if (C7756c.m41524r() != null) {
                    bitmapDecodeResource = (C7756c.m41524r() == EnumC7755b.REFRESH_SEGMENTBROWSE || C7756c.m41524r() == EnumC7755b.GUIDING_TO_SEGMENTBROWSE || C7699b.m41013m().m41118t() == 4) ? BitmapFactory.decodeResource(c7774d2.getResources(), C7764c.m41671b(c7774d2.f37799c.m41492f())) : BitmapFactory.decodeResource(c7774d2.getResources(), C7764c.m41672c(c7774d2.f37799c.m41492f()));
                }
                RectF rectFM41778b = c7774d2.m41778b(c7774d2.f37798b);
                if (bitmapDecodeResource != null && rectFM41778b != null) {
                    try {
                        canvas3.drawBitmap(bitmapDecodeResource, new Rect(0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight()), rectFM41778b, (Paint) null);
                    } catch (Exception unused) {
                    }
                    iM41769a = c7774d2.m41769a(c7774d2.f37799c);
                    if (c7774d2.f37799c.m41490e() != null) {
                        arrayListM41490e = c7774d2.f37799c.m41490e();
                        zM41777a = c7774d2.m41777a(arrayListM41490e);
                        int iM41772a2 = c7774d2.m41772a(c7774d2.f37798b, iM41769a, zM41777a);
                        size = arrayListM41490e.size();
                        if (c7774d2.f37799c.m41495h() == C7756c.m41512g()) {
                            c7774d2.m41770a(paint, -6710887);
                        } else {
                            c7774d2.m41770a(paint, -6710887);
                        }
                        iM41773a = iM41772a2;
                        i10 = 0;
                        while (i10 < size) {
                            c7773cM41768a = arrayListM41490e.get(i10).m41768a();
                            fM41771a = c7774d2.m41771a(c7774d2.f37798b);
                            i11 = 0;
                            while (true) {
                                if (i11 < c7773cM41768a.f37795c.length) {
                                    c7774d = c7774d2;
                                    z10 = zM41777a;
                                    i12 = size;
                                    canvas2 = canvas3;
                                    break;
                                    break;
                                }
                                int i15 = size;
                                c7774d2.m41775a(c7774d2.f37798b, i15, paint, zM41777a, c7773cM41768a.f37796d[i11]);
                                c7774d = c7774d2;
                                i12 = i15;
                                z10 = zM41777a;
                                cArr = c7773cM41768a.f37795c;
                                if (cArr != null) {
                                    Paint paint3 = paint;
                                    canvas2 = canvas;
                                    f10 = fM41771a;
                                    i13 = i11;
                                    canvas2.drawText(cArr, i13, 1, f10, iM41773a, paint3);
                                    paint = paint3;
                                } else {
                                    canvas2 = canvas3;
                                    f10 = fM41771a;
                                    i13 = i11;
                                }
                                if (f10 > C7857h.m42335c(c7774d.f37798b) - C7857h.m42333a(c7774d.f37798b, 90)) {
                                    canvas2.drawText(" ...", f10 + paint.measureText(" ..."), iM41773a, paint);
                                    break;
                                    break;
                                }
                                fM41771a = f10 + paint.measureText(String.valueOf(c7773cM41768a.f37795c[i13]));
                                i11 = i13 + 1;
                                canvas3 = canvas2;
                                c7774d2 = c7774d;
                                zM41777a = z10;
                                size = i12;
                            }
                            iM41773a += c7774d.m41773a(c7774d.f37798b, z10);
                            i10++;
                            canvas3 = canvas2;
                            c7774d2 = c7774d;
                            zM41777a = z10;
                            size = i12;
                        }
                        canvas3.restore();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41776a(C7754a c7754a, String str) {
        if (this.f37799c == null) {
            this.f37799c = new C7754a();
        }
        this.f37799c = c7754a;
        if (WorkModeConfig.m41893b().m41902f()) {
            this.f37800d = str;
        } else {
            this.f37800d = "";
        }
        postInvalidate();
    }

    /* JADX INFO: renamed from: a */
    private void m41770a(Paint paint, int i10) {
        paint.setColor(i10);
    }

    /* JADX INFO: renamed from: a */
    private int m41769a(C7754a c7754a) {
        if (c7754a == null || c7754a.m41490e() == null) {
            return 0;
        }
        return c7754a.m41490e().size();
    }

    /* JADX INFO: renamed from: a */
    public int m41772a(Context context, int i10, boolean z10) {
        if (i10 == 1) {
            return C7772b.m41764a(context, this.f37802f + 54);
        }
        if (i10 != 2) {
            return 0;
        }
        int i11 = this.f37802f;
        if (z10) {
            return C7772b.m41764a(context, i11 + 44);
        }
        return C7772b.m41764a(context, i11 + 40);
    }

    /* JADX INFO: renamed from: a */
    public int m41771a(Context context) {
        return C7772b.m41764a(context, this.f37801e + 100);
    }

    /* JADX INFO: renamed from: a */
    public int m41773a(Context context, boolean z10) {
        return C7772b.m41764a(context, 31.0f);
    }

    /* JADX INFO: renamed from: a */
    public boolean m41777a(ArrayList<C7773c> arrayList) {
        boolean z10 = false;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C7773c c7773c = arrayList.get(i10);
            for (int i11 = 0; i11 < c7773c.f37795c.length; i11++) {
                if (c7773c.f37796d[i11] == 1) {
                    z10 = true;
                    break;
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public void m41774a(int i10, int i11) {
        this.f37801e = i10;
        this.f37802f = i11;
    }
}
