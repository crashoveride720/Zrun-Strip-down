package com.baidu.platform.comapi.walknavi.p186g.p187i.p195k;

import android.os.Environment;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C7745f {

    /* JADX INFO: renamed from: a */
    private static String f37522a;

    /* JADX WARN: Code duplicated, block: B:31:0x006b A[Catch: IOException -> 0x0073, TryCatch #5 {IOException -> 0x0073, blocks: (B:29:0x0066, B:31:0x006b, B:33:0x0070), top: B:61:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0070 A[Catch: IOException -> 0x0073, TRY_LEAVE, TryCatch #5 {IOException -> 0x0073, blocks: (B:29:0x0066, B:31:0x006b, B:33:0x0070), top: B:61:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x007e A[Catch: IOException -> 0x0086, TryCatch #12 {IOException -> 0x0086, blocks: (B:37:0x0079, B:39:0x007e, B:41:0x0083), top: B:63:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0083 A[Catch: IOException -> 0x0086, TRY_LEAVE, TryCatch #12 {IOException -> 0x0086, blocks: (B:37:0x0079, B:39:0x007e, B:41:0x0083), top: B:63:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0091 A[Catch: IOException -> 0x0099, TryCatch #0 {IOException -> 0x0099, blocks: (B:45:0x008c, B:47:0x0091, B:49:0x0096), top: B:57:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0096 A[Catch: IOException -> 0x0099, TRY_LEAVE, TryCatch #0 {IOException -> 0x0099, blocks: (B:45:0x008c, B:47:0x0091, B:49:0x0096), top: B:57:0x008c }] */
    /* JADX INFO: renamed from: a */
    private static HashSet<String> m41424a(String str) throws Throwable {
        Throwable th2;
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        HashSet<String> hashSet = new HashSet<>();
        BufferedReader bufferedReader2 = null;
        if (!new File(str).exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(str);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream, "UTF-8");
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                hashSet.add(line);
                            } else {
                                try {
                                    break;
                                } catch (IOException unused) {
                                }
                            }
                        } catch (FileNotFoundException unused2) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                } catch (IOException unused3) {
                                    return null;
                                }
                            } else {
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                            }
                            return null;
                        } catch (IOException unused4) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                } catch (IOException unused5) {
                                    return null;
                                }
                            } else {
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                            }
                            return null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            bufferedReader2 = bufferedReader;
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                } catch (IOException unused6) {
                                    throw th2;
                                }
                            } else {
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                            }
                            throw th2;
                        }
                    }
                    bufferedReader.close();
                    inputStreamReader.close();
                    fileInputStream.close();
                    C7740a.m41416a("keysSet size is " + hashSet.size());
                    return hashSet;
                } catch (FileNotFoundException unused7) {
                    bufferedReader = null;
                } catch (IOException unused8) {
                    bufferedReader = null;
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (FileNotFoundException unused9) {
                inputStreamReader = null;
                bufferedReader = null;
            } catch (IOException unused10) {
                inputStreamReader = null;
                bufferedReader = null;
            } catch (Throwable th5) {
                th2 = th5;
                inputStreamReader = null;
            }
        } catch (FileNotFoundException unused11) {
            inputStreamReader = null;
            fileInputStream = null;
            bufferedReader = null;
        } catch (IOException unused12) {
            inputStreamReader = null;
            fileInputStream = null;
            bufferedReader = null;
        } catch (Throwable th6) {
            th2 = th6;
            inputStreamReader = null;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0082 A[Catch: IOException -> 0x008a, TryCatch #11 {IOException -> 0x008a, blocks: (B:33:0x007d, B:35:0x0082, B:37:0x0087), top: B:70:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0087 A[Catch: IOException -> 0x008a, TRY_LEAVE, TryCatch #11 {IOException -> 0x008a, blocks: (B:33:0x007d, B:35:0x0082, B:37:0x0087), top: B:70:0x007d }] */
    /* JADX INFO: renamed from: b */
    public static void m41429b(String str, String str2) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        FileOutputStream fileOutputStream;
        File file = new File(m41422a());
        if (!file.exists()) {
            file.mkdirs();
        }
        String str3 = m41422a() + File.separator + str2;
        File file2 = new File(str3);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException unused) {
            }
        }
        if (m41426a(str, str2)) {
            return;
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str3, true);
                try {
                    outputStreamWriter = new OutputStreamWriter(fileOutputStream, "UTF-8");
                    try {
                        BufferedWriter bufferedWriter2 = new BufferedWriter(outputStreamWriter);
                        try {
                            bufferedWriter2.write(str);
                            bufferedWriter2.newLine();
                            bufferedWriter2.close();
                            outputStreamWriter.close();
                            fileOutputStream.close();
                        } catch (FileNotFoundException unused2) {
                            bufferedWriter = bufferedWriter2;
                            if (bufferedWriter != null) {
                                bufferedWriter.close();
                            }
                            if (outputStreamWriter != null) {
                                outputStreamWriter.close();
                            }
                            if (fileOutputStream == null) {
                                return;
                            }
                            fileOutputStream.close();
                        } catch (UnsupportedEncodingException unused3) {
                            bufferedWriter = bufferedWriter2;
                            if (bufferedWriter != null) {
                                bufferedWriter.close();
                            }
                            if (outputStreamWriter != null) {
                                outputStreamWriter.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } catch (IOException unused4) {
                            bufferedWriter = bufferedWriter2;
                            if (bufferedWriter != null) {
                                bufferedWriter.close();
                            }
                            if (outputStreamWriter != null) {
                                outputStreamWriter.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedWriter = bufferedWriter2;
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                    if (outputStreamWriter != null) {
                                        outputStreamWriter.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (IOException unused5) {
                                    throw th;
                                }
                            } else {
                                if (outputStreamWriter != null) {
                                    outputStreamWriter.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException unused6) {
                    } catch (UnsupportedEncodingException unused7) {
                    } catch (IOException unused8) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (FileNotFoundException unused9) {
                    outputStreamWriter = null;
                } catch (UnsupportedEncodingException unused10) {
                    outputStreamWriter = null;
                } catch (IOException unused11) {
                    outputStreamWriter = null;
                } catch (Throwable th4) {
                    th = th4;
                    outputStreamWriter = null;
                }
            } catch (IOException unused12) {
            }
        } catch (FileNotFoundException unused13) {
            outputStreamWriter = null;
            fileOutputStream = null;
        } catch (UnsupportedEncodingException unused14) {
            outputStreamWriter = null;
            fileOutputStream = null;
        } catch (IOException unused15) {
            outputStreamWriter = null;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            outputStreamWriter = null;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m41423a(String str, int i10) {
        String strConcat;
        String strM41422a = m41422a();
        if (strM41422a == null) {
            strConcat = null;
        } else if (i10 == 0 || i10 == 2) {
            strConcat = strM41422a.concat("/track");
        } else if (i10 == 3) {
            strConcat = strM41422a.concat("/udt");
        } else if (i10 != 4) {
            strConcat = strM41422a.concat("/normal");
        } else {
            strConcat = strM41422a.concat("/npc");
        }
        if (TextUtils.isEmpty(str)) {
            return strConcat;
        }
        return strConcat + File.separator + str;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m41425a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!m41425a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m41426a(String str, String str2) throws Throwable {
        HashSet<String> hashSetM41424a = m41424a(m41422a() + File.separator + str2);
        if (hashSetM41424a == null) {
            return false;
        }
        for (String str3 : hashSetM41424a) {
            boolean zEquals = str.equals(str3);
            C7740a.m41416a("item = " + str3 + ", key = " + str + ", result = " + zEquals);
            if (zEquals) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m41422a() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("AR/ARResource");
        sb2.append(str);
        sb2.append(m41427b());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m41427b() {
        return f37522a;
    }

    /* JADX INFO: renamed from: b */
    public static void m41428b(String str) {
        f37522a = str;
    }
}
