package p789zl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.Log;
import com.baidu.p057b.p065d.C3573d;
import com.jieli.component.utils.SystemUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: zl.z */
/* JADX INFO: loaded from: classes5.dex */
public class C21329z {
    /* JADX INFO: renamed from: a */
    public static void m99423a(int i10, int i11, String str, String str2) {
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new FileInputStream(str));
            int width = bitmapDecodeStream.getWidth();
            int height = bitmapDecodeStream.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale(i10 / width, i11 / height);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, width, height, matrix, true);
            new File(str2).createNewFile();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.close();
        } catch (Exception e10) {
            StringWriter stringWriter = new StringWriter();
            e10.printStackTrace(new PrintWriter(stringWriter));
            Log.e("ImageCacheUtils", "zoomBitmap: 抛出异常 e: " + stringWriter.toString());
            Log.e("ImageCacheUtils", "SystemModel = " + SystemUtil.getSystemModel());
            C3573d.m15456a(e10);
        }
    }
}
