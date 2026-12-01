package ni;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.qix.library.command.CommandCode;
import java.io.File;

/* JADX INFO: renamed from: ni.a */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC16482a {
    SINGLE;


    /* JADX INFO: renamed from: a */
    public final byte[] f85961a = {-1, CommandCode.COMMAND_SET_GeoInfo, -1};

    EnumC16482a() {
    }

    /* JADX INFO: renamed from: b */
    public String m82816b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return ".jpg";
            }
            return str.startsWith("video") ? str.replace("video/", ".") : str.replace("image/", ".");
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    /* JADX INFO: renamed from: c */
    public String m82817c(InterfaceC16486e interfaceC16486e) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(interfaceC16486e.mo82823a(), null, options);
            return options.outMimeType.replace("image/", ".");
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m82818d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("image/heic") || str.startsWith("image/jpeg") || str.startsWith("image/jpg");
    }

    /* JADX INFO: renamed from: e */
    public boolean m82819e(int i10, String str) {
        if (i10 <= 0 || TextUtils.isEmpty(str)) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > ((long) (i10 << 10));
    }
}
