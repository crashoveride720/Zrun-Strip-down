package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.android.mltcode.paycertification.utils.Constant;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class tk3 {

    /* JADX INFO: renamed from: a */
    public static final Pattern f57056a = Pattern.compile(".*\\.so$", 2);

    /* JADX INFO: renamed from: a */
    public static boolean m56165a(EnumC9392qv enumC9392qv) {
        int iOrdinal = enumC9392qv.ordinal();
        return iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5;
    }

    /* JADX INFO: renamed from: b */
    public static final EnumC9392qv m56166b(Context context, tj3 tj3Var) {
        EnumC9392qv enumC9392qv;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new sc4(f57056a));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (tj3Var != null) {
                    tj3Var.mo56158e(5017, "No .so");
                } else {
                    tj3Var = null;
                }
                enumC9392qv = EnumC9392qv.UNKNOWN;
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        byte[] bArr = new byte[20];
                        if (fileInputStream.read(bArr) == 20) {
                            byte[] bArr2 = {0, 0};
                            if (bArr[5] == 2) {
                                m56167c(bArr, null, context, tj3Var);
                                enumC9392qv = EnumC9392qv.UNSUPPORTED;
                            } else {
                                bArr2[0] = bArr[19];
                                bArr2[1] = bArr[18];
                                short s10 = ByteBuffer.wrap(bArr2).getShort();
                                if (s10 == 3) {
                                    enumC9392qv = EnumC9392qv.X86;
                                } else if (s10 == 40) {
                                    enumC9392qv = EnumC9392qv.ARM7;
                                } else if (s10 == 62) {
                                    enumC9392qv = EnumC9392qv.X86_64;
                                } else if (s10 == 183) {
                                    enumC9392qv = EnumC9392qv.ARM64;
                                } else if (s10 != 243) {
                                    m56167c(bArr, null, context, tj3Var);
                                    enumC9392qv = EnumC9392qv.UNSUPPORTED;
                                } else {
                                    enumC9392qv = EnumC9392qv.RISCV64;
                                }
                            }
                            fileInputStream.close();
                        } else {
                            fileInputStream.close();
                            enumC9392qv = EnumC9392qv.UNSUPPORTED;
                        }
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e10) {
                    m56167c(null, e10.toString(), context, tj3Var);
                }
            }
        } else {
            if (tj3Var != null) {
                tj3Var.mo56158e(5017, "No lib/");
            } else {
                tj3Var = null;
            }
            enumC9392qv = EnumC9392qv.UNKNOWN;
        }
        if (enumC9392qv == EnumC9392qv.UNKNOWN) {
            String strM56168d = m56168d(context, tj3Var);
            if (TextUtils.isEmpty(strM56168d)) {
                m56167c(null, "Empty dev arch", context, tj3Var);
                enumC9392qv = EnumC9392qv.UNSUPPORTED;
            } else if (strM56168d.equalsIgnoreCase("i686") || strM56168d.equalsIgnoreCase("x86")) {
                enumC9392qv = EnumC9392qv.X86;
            } else if (strM56168d.equalsIgnoreCase("x86_64")) {
                enumC9392qv = EnumC9392qv.X86_64;
            } else if (strM56168d.equalsIgnoreCase("arm64-v8a")) {
                enumC9392qv = EnumC9392qv.ARM64;
            } else if (strM56168d.equalsIgnoreCase("armeabi-v7a") || strM56168d.equalsIgnoreCase("armv71")) {
                enumC9392qv = EnumC9392qv.ARM7;
            } else if (strM56168d.equalsIgnoreCase("riscv64")) {
                enumC9392qv = EnumC9392qv.RISCV64;
            } else {
                m56167c(null, strM56168d, context, tj3Var);
                enumC9392qv = EnumC9392qv.UNSUPPORTED;
            }
        }
        if (tj3Var != null) {
            tj3Var.mo56158e(5018, enumC9392qv.name());
        }
        return enumC9392qv;
    }

    /* JADX INFO: renamed from: c */
    public static final void m56167c(byte[] bArr, String str, Context context, tj3 tj3Var) {
        if (tj3Var == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("os.arch:");
        sb2.append(x64.OS_ARCH.m57735a());
        sb2.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb2.append("supported_abis:");
                sb2.append(Arrays.toString(strArr));
                sb2.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb2.append("CPU_ABI:");
        sb2.append(Build.CPU_ABI);
        sb2.append(";CPU_ABI2:");
        sb2.append(Build.CPU_ABI2);
        sb2.append(";");
        if (bArr != null) {
            sb2.append("ELF:");
            sb2.append(Arrays.toString(bArr));
            sb2.append(";");
        }
        if (str != null) {
            sb2.append("dbg:");
            sb2.append(str);
            sb2.append(";");
        }
        tj3Var.mo56158e(Constant.RESULT_CODE_4007, sb2.toString());
    }

    /* JADX INFO: renamed from: d */
    public static final String m56168d(Context context, tj3 tj3Var) {
        HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
        String strM57735a = x64.OS_ARCH.m57735a();
        if (!TextUtils.isEmpty(strM57735a) && hashSet.contains(strM57735a)) {
            return strM57735a;
        }
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null && strArr.length > 0) {
                return strArr[0];
            }
        } catch (IllegalAccessException e10) {
            if (tj3Var != null) {
                tj3Var.mo56156c(2024, 0L, e10);
            }
        } catch (NoSuchFieldException e11) {
            if (tj3Var != null) {
                tj3Var.mo56156c(2024, 0L, e11);
            }
        }
        String str = Build.CPU_ABI;
        return str != null ? str : Build.CPU_ABI2;
    }
}
