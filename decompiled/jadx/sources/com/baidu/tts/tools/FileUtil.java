package com.baidu.tts.tools;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes3.dex */
public class FileUtil {
    /* JADX INFO: renamed from: a */
    public static void m43034a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static boolean checkDirExists(String str) {
        return new File(str).exists();
    }

    public static boolean createDir(String str) {
        File file = new File(str);
        if (file.exists()) {
            Log.i("FileUtil", "创建目录失败，目标目录已存在！");
            return false;
        }
        str.endsWith(File.separator);
        if (file.mkdirs()) {
            Log.i("FileUtil", "创建成功！");
            return true;
        }
        Log.e("FileUtil", "创建目录失败！");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x003c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:11:0x003c */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.Closeable] */
    public static String getOfflineResource(String str) throws Throwable {
        Throwable th2;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        IOException e10;
        Throwable e11;
        Closeable closeable;
        LoggerProxy.m42870d("FileUtil", "resourcePath = " + ((String) str));
        StringBuilder sb2 = new StringBuilder();
        Closeable closeable2 = null;
        try {
            try {
                str = new FileInputStream(new File((String) str, ConfigTool.OFFLINE_SPEAKER_RESOURCE_NAME));
                try {
                    inputStreamReader = new InputStreamReader((InputStream) str, "UTF-8");
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb2.append(line);
                            } catch (FileNotFoundException e12) {
                                e11 = e12;
                                e11.printStackTrace();
                            } catch (UnsupportedEncodingException e13) {
                                e11 = e13;
                                e11.printStackTrace();
                            } catch (IOException e14) {
                                e10 = e14;
                                e10.printStackTrace();
                            }
                        }
                    } catch (FileNotFoundException e15) {
                        e = e15;
                        Throwable th3 = e;
                        bufferedReader = null;
                        e11 = th3;
                        e11.printStackTrace();
                        m43034a(str);
                        m43034a(inputStreamReader);
                        m43034a(bufferedReader);
                        String string = sb2.toString();
                        LoggerProxy.m42870d("FileUtil", "offline resource = ".concat(string));
                        return string;
                    } catch (UnsupportedEncodingException e16) {
                        e = e16;
                        Throwable th4 = e;
                        bufferedReader = null;
                        e11 = th4;
                        e11.printStackTrace();
                        m43034a(str);
                        m43034a(inputStreamReader);
                        m43034a(bufferedReader);
                        String string2 = sb2.toString();
                        LoggerProxy.m42870d("FileUtil", "offline resource = ".concat(string2));
                        return string2;
                    } catch (IOException e17) {
                        bufferedReader = null;
                        e10 = e17;
                    } catch (Throwable th5) {
                        th2 = th5;
                        m43034a(str);
                        m43034a(inputStreamReader);
                        m43034a(closeable2);
                        throw th2;
                    }
                } catch (FileNotFoundException e18) {
                    e = e18;
                    bufferedReader = null;
                    e11 = e;
                    inputStreamReader = null;
                    e11.printStackTrace();
                    m43034a(str);
                    m43034a(inputStreamReader);
                    m43034a(bufferedReader);
                    String string3 = sb2.toString();
                    LoggerProxy.m42870d("FileUtil", "offline resource = ".concat(string3));
                    return string3;
                } catch (UnsupportedEncodingException e19) {
                    e = e19;
                    bufferedReader = null;
                    e11 = e;
                    inputStreamReader = null;
                    e11.printStackTrace();
                    m43034a(str);
                    m43034a(inputStreamReader);
                    m43034a(bufferedReader);
                    String string4 = sb2.toString();
                    LoggerProxy.m42870d("FileUtil", "offline resource = ".concat(string4));
                    return string4;
                } catch (IOException e20) {
                    bufferedReader = null;
                    e10 = e20;
                    inputStreamReader = null;
                } catch (Throwable th6) {
                    th2 = th6;
                    inputStreamReader = null;
                }
            } catch (Throwable th7) {
                th2 = th7;
                closeable2 = closeable;
            }
        } catch (FileNotFoundException e21) {
            e = e21;
            inputStreamReader = null;
            bufferedReader = null;
            e11 = e;
            str = 0;
            e11.printStackTrace();
            m43034a(str);
            m43034a(inputStreamReader);
            m43034a(bufferedReader);
            String string5 = sb2.toString();
            LoggerProxy.m42870d("FileUtil", "offline resource = ".concat(string5));
            return string5;
        } catch (UnsupportedEncodingException e22) {
            e = e22;
            inputStreamReader = null;
            bufferedReader = null;
            e11 = e;
            str = 0;
            e11.printStackTrace();
            m43034a(str);
            m43034a(inputStreamReader);
            m43034a(bufferedReader);
            String string6 = sb2.toString();
            LoggerProxy.m42870d("FileUtil", "offline resource = ".concat(string6));
            return string6;
        } catch (IOException e23) {
            inputStreamReader = null;
            bufferedReader = null;
            e10 = e23;
            str = 0;
        } catch (Throwable th8) {
            th2 = th8;
            str = 0;
            inputStreamReader = null;
        }
        m43034a(str);
        m43034a(inputStreamReader);
        m43034a(bufferedReader);
        String string7 = sb2.toString();
        LoggerProxy.m42870d("FileUtil", "offline resource = ".concat(string7));
        return string7;
    }

    public static int getOriginalAudSeq(Context context) throws Throwable {
        BufferedReader bufferedReader;
        if (context == null) {
            return -1;
        }
        File file = new File(context.getFilesDir(), "originalAudSeq.txt");
        BufferedReader bufferedReader2 = null;
        BufferedReader bufferedReader3 = null;
        try {
            try {
                if (!file.exists()) {
                    m43034a(null);
                    return -1;
                }
                BufferedReader bufferedReader4 = new BufferedReader(new FileReader(file));
                try {
                    String line = bufferedReader4.readLine();
                    if (!TextUtils.isEmpty(line)) {
                        int i10 = Integer.parseInt(line);
                        m43034a(bufferedReader4);
                        return i10;
                    }
                    bufferedReader4.close();
                    bufferedReader = bufferedReader4;
                    bufferedReader2 = line;
                    m43034a(bufferedReader);
                    return -1;
                } catch (Exception e10) {
                    e = e10;
                    bufferedReader3 = bufferedReader4;
                    Log.e("FileUtil", "Exception in upload() combine");
                    e.printStackTrace();
                    bufferedReader = bufferedReader3;
                    bufferedReader2 = bufferedReader3;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader4;
                    m43034a(bufferedReader2);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
        Log.e("FileUtil", "Exception in upload() combine");
        e.printStackTrace();
        bufferedReader = bufferedReader3;
        bufferedReader2 = bufferedReader3;
        m43034a(bufferedReader);
        return -1;
    }

    public static int getOriginalAudSeqServer(Context context) throws Throwable {
        BufferedReader bufferedReader;
        if (context == null) {
            return -1;
        }
        File file = new File(context.getFilesDir(), "originalAudSeqServer.txt");
        BufferedReader bufferedReader2 = null;
        BufferedReader bufferedReader3 = null;
        try {
            try {
                if (!file.exists()) {
                    m43034a(null);
                    return -1;
                }
                BufferedReader bufferedReader4 = new BufferedReader(new FileReader(file));
                try {
                    String line = bufferedReader4.readLine();
                    if (!TextUtils.isEmpty(line)) {
                        int i10 = Integer.parseInt(line);
                        m43034a(bufferedReader4);
                        return i10;
                    }
                    bufferedReader4.close();
                    bufferedReader = bufferedReader4;
                    bufferedReader2 = line;
                    m43034a(bufferedReader);
                    return -1;
                } catch (Exception e10) {
                    e = e10;
                    bufferedReader3 = bufferedReader4;
                    Log.e("FileUtil", "Exception in upload() combine");
                    e.printStackTrace();
                    bufferedReader = bufferedReader3;
                    bufferedReader2 = bufferedReader3;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader4;
                    m43034a(bufferedReader2);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
        Log.e("FileUtil", "Exception in upload() combine");
        e.printStackTrace();
        bufferedReader = bufferedReader3;
        bufferedReader2 = bufferedReader3;
        m43034a(bufferedReader);
        return -1;
    }

    public static boolean mkdirs(String str) {
        if (checkDirExists(str)) {
            return true;
        }
        return new File(str).mkdirs();
    }

    public static void saveOutFile(byte[] bArr, String str, boolean z10) throws Throwable {
        if (bArr == null) {
            return;
        }
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, z10);
                try {
                    fileOutputStream2.write(bArr);
                    m43034a(fileOutputStream2);
                } catch (IOException e10) {
                    e = e10;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    m43034a(fileOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    m43034a(fileOutputStream);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:49:0x0072 */
    /* JADX WARN: Code duplicated, block: B:52:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.OutputStream] */
    public static int setOriginalAudSeq(Context context, int i10) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        IOException e10;
        if (context == null) {
            return -1;
        }
        Object obj = "originalAudSeq.txt";
        File file = new File(context.getFilesDir(), "originalAudSeq.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (file.equals("")) {
            return 1;
        }
        ?? r10 = 0;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(String.valueOf(i10).getBytes());
                        Log.d("FileUtil", "OriginalAudUpload, OriginalAudSeq=" + i10);
                        fileOutputStream.close();
                        obj = fileOutputStream;
                    } catch (IOException e12) {
                        e10 = e12;
                        e10.printStackTrace();
                        obj = fileOutputStream;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                            obj = fileOutputStream;
                        }
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    r10 = obj;
                    if (r10 != 0) {
                        try {
                            r10.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th2;
                }
            } catch (IOException e14) {
                fileOutputStream = null;
                e10 = e14;
            } catch (Throwable th4) {
                th2 = th4;
                if (r10 != 0) {
                    r10.close();
                }
                throw th2;
            }
        } catch (IOException e15) {
            e15.printStackTrace();
            obj = obj;
        }
        return 1;
    }

    public static void saveOutFile(byte[] bArr, String str) throws Throwable {
        Log.d("FileUtil", "write path = " + str);
        saveOutFile(bArr, str, false);
    }
}
