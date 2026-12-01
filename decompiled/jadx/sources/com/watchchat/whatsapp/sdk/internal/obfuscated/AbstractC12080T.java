package com.watchchat.whatsapp.sdk.internal.obfuscated;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.T */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12080T {
    /* JADX INFO: renamed from: a */
    public static boolean m66471a(File file, Pattern pattern, int i10, int i11) {
        File[] fileArrListFiles;
        if (!file.exists()) {
            return false;
        }
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return true;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if ((name.endsWith(".bak") || name.endsWith(".new")) && pattern.matcher(name.substring(0, name.length() - 4)).matches()) {
                return true;
            }
            if (pattern.matcher(name).matches()) {
                if (file2.isFile() && file2.length() >= i10 && file2.length() <= i11) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        try {
                            if (fileInputStream.read() == 1) {
                                byte[] bArr = new byte[5];
                                bArr[0] = 1;
                                int i12 = 1;
                                while (i12 < 5) {
                                    int i13 = fileInputStream.read(bArr, i12, 5 - i12);
                                    if (i13 >= 0) {
                                        i12 += i13;
                                    }
                                }
                                int i14 = 0;
                                while (true) {
                                    byte[] bArr2 = AbstractC12082V.f69057a;
                                    if (i14 >= 4) {
                                        fileInputStream.close();
                                        return true;
                                    }
                                    int i15 = i14 + 1;
                                    if (bArr[i15] != bArr2[i14]) {
                                        fileInputStream.close();
                                        break;
                                    }
                                    i14 = i15;
                                }
                            }
                            fileInputStream.close();
                            return true;
                        } catch (Throwable th2) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (IOException unused) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
