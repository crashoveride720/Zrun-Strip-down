package com.baidu.mapsdkplatform.comapi.commonutils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class AssetsLoadUtil {

    /* JADX INFO: renamed from: a */
    private static final boolean f20300a = true;

    /* JADX INFO: renamed from: a */
    private static String m17510a(String str, String str2, Context context) throws Throwable {
        File file;
        File file2;
        StringBuilder sb2 = new StringBuilder(context.getFilesDir().getAbsolutePath());
        ZipFile zipFile = null;
        try {
            try {
                try {
                    ZipFile zipFile2 = new ZipFile(f20300a ? context.getPackageCodePath() : "");
                    try {
                        int iLastIndexOf = str2.lastIndexOf(WatchConstant.FAT_FS_ROOT);
                        if (iLastIndexOf > 0) {
                            file = new File(context.getFilesDir().getAbsolutePath());
                            String strSubstring = str2.substring(0, iLastIndexOf);
                            file2 = new File(file.getAbsolutePath() + WatchConstant.FAT_FS_ROOT + strSubstring, str2.substring(iLastIndexOf + 1, str2.length()));
                        } else {
                            file = new File(context.getFilesDir(), "assets");
                            file2 = new File(file.getAbsolutePath(), str2);
                        }
                        file.mkdirs();
                        ZipEntry entry = zipFile2.getEntry(str);
                        if (entry == null) {
                            try {
                                zipFile2.close();
                            } catch (IOException unused) {
                            }
                            return null;
                        }
                        m17511a(zipFile2.getInputStream(entry), new FileOutputStream(file2));
                        sb2.append(WatchConstant.FAT_FS_ROOT);
                        sb2.append(str);
                        zipFile2.close();
                    } catch (Exception e10) {
                        e = e10;
                        zipFile = zipFile2;
                        Log.e(AssetsLoadUtil.class.getSimpleName(), "copyAssetsError", e);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return sb2.toString();
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                return sb2.toString();
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0095 A[Catch: IOException -> 0x0091, TRY_LEAVE, TryCatch #6 {IOException -> 0x0091, blocks: (B:36:0x008d, B:40:0x0095), top: B:52:0x008d }] */
    public static void copyFileFromAsset(String str, String str2, Context context) throws Throwable {
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open(str);
                if (inputStreamOpen != null) {
                    try {
                        byte[] bArr = new byte[inputStreamOpen.available()];
                        inputStreamOpen.read(bArr);
                        File file = new File(context.getFilesDir().getAbsolutePath() + WatchConstant.FAT_FS_ROOT + str2);
                        if (file.exists()) {
                            file.delete();
                        }
                        file.createNewFile();
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            fileOutputStream2.write(bArr);
                            fileOutputStream2.close();
                            fileOutputStream = fileOutputStream2;
                        } catch (Exception unused) {
                            fileOutputStream = fileOutputStream2;
                            m17510a("assets/" + str, str2, context);
                            if (inputStreamOpen != null) {
                                try {
                                    inputStreamOpen.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                    return;
                                }
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            if (inputStreamOpen != null) {
                                try {
                                    inputStreamOpen.close();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                    throw th;
                                }
                            } else if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Exception unused2) {
                    }
                }
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        return;
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused3) {
            inputStreamOpen = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpen = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0075 A[Catch: IOException -> 0x0071, TRY_LEAVE, TryCatch #4 {IOException -> 0x0071, blocks: (B:31:0x006d, B:35:0x0075), top: B:53:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0099 A[Catch: IOException -> 0x0095, TRY_LEAVE, TryCatch #1 {IOException -> 0x0095, blocks: (B:41:0x0091, B:45:0x0099), top: B:49:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String getAssetsFilePath(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        String absolutePath;
        FileOutputStream fileOutputStream;
        IOException e10;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open(str);
                try {
                    try {
                        byte[] bArr = new byte[inputStreamOpen.available()];
                        inputStreamOpen.read(bArr);
                        absolutePath = context.getFilesDir().getAbsolutePath();
                        try {
                            File file = new File(absolutePath + WatchConstant.FAT_FS_ROOT + str);
                            if (file.exists()) {
                                file.delete();
                            }
                            file.createNewFile();
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                fileOutputStream.write(bArr);
                                try {
                                    inputStreamOpen.close();
                                    fileOutputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            } catch (IOException e12) {
                                e10 = e12;
                                e10.printStackTrace();
                                if (inputStreamOpen != null) {
                                    try {
                                        inputStreamOpen.close();
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                } else if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            }
                        } catch (IOException e14) {
                            e = e14;
                            fileOutputStream = null;
                            e10 = e;
                            e10.printStackTrace();
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } else if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return absolutePath + WatchConstant.FAT_FS_ROOT + str;
                        }
                    } catch (IOException e15) {
                        e = e15;
                        absolutePath = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                        } catch (IOException e16) {
                            e16.printStackTrace();
                            throw th;
                        }
                    } else if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
            }
        } catch (IOException e17) {
            e = e17;
            absolutePath = null;
            inputStreamOpen = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpen = null;
        }
        return absolutePath + WatchConstant.FAT_FS_ROOT + str;
    }

    public static Bitmap loadAssetsFile(String str, Context context) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen != null) {
                return BitmapFactory.decodeStream(inputStreamOpen);
            }
            return null;
        } catch (Exception unused) {
            return BitmapFactory.decodeFile(m17510a("assets/" + str, str, context));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17511a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
                try {
                    fileOutputStream.close();
                    throw th2;
                } catch (IOException unused2) {
                    throw th2;
                }
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException unused3) {
        }
        try {
            fileOutputStream.close();
        } catch (IOException unused4) {
        }
    }
}
