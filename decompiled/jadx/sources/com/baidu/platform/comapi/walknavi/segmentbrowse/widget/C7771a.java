package com.baidu.platform.comapi.walknavi.segmentbrowse.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.TextView;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.segmentbrowse.widget.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7771a extends TextView {

    /* JADX INFO: renamed from: a */
    private Context f37790a;

    /* JADX INFO: renamed from: b */
    private ArrayList<String> f37791b;

    /* JADX INFO: renamed from: c */
    private int f37792c;

    public C7771a(Context context, ArrayList<String> arrayList, int i10) {
        super(context);
        this.f37790a = context;
        this.f37791b = arrayList;
        this.f37792c = i10;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        C7799a.m42019c("AutoTextView.onDraw", " canvas" + canvas);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setTextSize(C7772b.m41764a(this.f37790a, 22.0f));
        if (this.f37792c != -1) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(C7865a.m42388e(), this.f37792c);
            RectF rectF = new RectF(C7772b.m41764a(this.f37790a, 27.0f), C7772b.m41764a(this.f37790a, 21.0f), C7772b.m41764a(this.f37790a, 80.0f), C7772b.m41764a(this.f37790a, 74.0f));
            if (bitmapDecodeResource != null) {
                try {
                    canvas.drawBitmap(bitmapDecodeResource, new Rect(0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight()), rectF, (Paint) null);
                } catch (Exception unused) {
                }
            }
        }
        ArrayList<String> arrayList = this.f37791b;
        if (arrayList != null) {
            if (arrayList.size() == 1) {
                canvas.drawText(this.f37791b.get(0), C7772b.m41764a(this.f37790a, 100.0f), C7772b.m41764a(this.f37790a, 51.0f), paint);
            } else if (this.f37791b.size() == 2) {
                int iM41764a = C7772b.m41764a(this.f37790a, 40.0f);
                float fM41764a = C7772b.m41764a(this.f37790a, 100.0f);
                canvas.drawText(this.f37791b.get(0), fM41764a, iM41764a, paint);
                paint.setTextSize(C7772b.m41764a(this.f37790a, 18.0f));
                canvas.drawText(this.f37791b.get(1), fM41764a, iM41764a + C7772b.m41764a(this.f37790a, 30.0f), paint);
            }
        }
    }
}
