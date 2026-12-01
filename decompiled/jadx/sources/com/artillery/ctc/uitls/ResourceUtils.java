package com.artillery.ctc.uitls;

import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.List;
import p278d8.AbstractC13032i;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ResourceUtils {
    private static final int BUFFER_SIZE = 8192;

    private ResourceUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean copyFileFromAssets(String str, String str2) {
        try {
            String[] list = AbstractC13032i.m70189a().getAssets().list(str);
            if (list == null || list.length <= 0) {
                return FileIOUtils.writeFileFromIS(str2, AbstractC13032i.m70189a().getAssets().open(str));
            }
            boolean zCopyFileFromAssets = true;
            for (String str3 : list) {
                zCopyFileFromAssets &= copyFileFromAssets(str + WatchConstant.FAT_FS_ROOT + str3, str2 + WatchConstant.FAT_FS_ROOT + str3);
            }
            return zCopyFileFromAssets;
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static boolean copyFileFromRaw(int i10, String str) {
        return FileIOUtils.writeFileFromIS(str, AbstractC13032i.m70189a().getResources().openRawResource(i10));
    }

    public static int getAnimIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, "anim", AbstractC13032i.m70189a().getPackageName());
    }

    public static int getColorIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, "color", AbstractC13032i.m70189a().getPackageName());
    }

    public static int getDimenIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, "dimen", AbstractC13032i.m70189a().getPackageName());
    }

    public static Drawable getDrawable(int i10) {
        return C14715a.m76423d(AbstractC13032i.m70189a(), i10);
    }

    public static int getDrawableIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, "drawable", AbstractC13032i.m70189a().getPackageName());
    }

    public static int getIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, "id", AbstractC13032i.m70189a().getPackageName());
    }

    public static int getLayoutIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, "layout", AbstractC13032i.m70189a().getPackageName());
    }

    public static int getMenuIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, "menu", AbstractC13032i.m70189a().getPackageName());
    }

    public static int getMipmapIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, "mipmap", AbstractC13032i.m70189a().getPackageName());
    }

    public static int getStringIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, "string", AbstractC13032i.m70189a().getPackageName());
    }

    public static int getStyleIdByName(String str) {
        return AbstractC13032i.m70189a().getResources().getIdentifier(str, StyleAttr.NAME_STYLE, AbstractC13032i.m70189a().getPackageName());
    }

    public static List<String> readAssets2List(String str, String str2) {
        try {
            return ConvertUtils.inputStream2Lines(AbstractC13032i.m70189a().getResources().getAssets().open(str), str2);
        } catch (IOException e10) {
            e10.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }

    public static String readAssets2String(String str, String str2) {
        try {
            byte[] bArrInputStream2Bytes = ConvertUtils.inputStream2Bytes(AbstractC13032i.m70189a().getAssets().open(str));
            if (bArrInputStream2Bytes == null) {
                return "";
            }
            if (StringUtils.isSpace(str2)) {
                return new String(bArrInputStream2Bytes);
            }
            try {
                return new String(bArrInputStream2Bytes, str2);
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
                return "";
            }
        } catch (IOException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static List<String> readRaw2List(int i10, String str) {
        return ConvertUtils.inputStream2Lines(AbstractC13032i.m70189a().getResources().openRawResource(i10), str);
    }

    public static String readRaw2String(int i10, String str) {
        byte[] bArrInputStream2Bytes = ConvertUtils.inputStream2Bytes(AbstractC13032i.m70189a().getResources().openRawResource(i10));
        if (bArrInputStream2Bytes == null) {
            return null;
        }
        if (StringUtils.isSpace(str)) {
            return new String(bArrInputStream2Bytes);
        }
        try {
            return new String(bArrInputStream2Bytes, str);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static List<String> readRaw2List(int i10) {
        return readRaw2List(i10, "");
    }

    public static List<String> readAssets2List(String str) {
        return readAssets2List(str, "");
    }

    public static String readRaw2String(int i10) {
        return readRaw2String(i10, null);
    }

    public static String readAssets2String(String str) {
        return readAssets2String(str, null);
    }
}
