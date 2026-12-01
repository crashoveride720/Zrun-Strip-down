package com.baidu.mshield.p088b.p089a;

import com.baidu.mshield.p088b.p091c.C4134a;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.baidu.mshield.b.a.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4131f {

    /* JADX INFO: renamed from: com.baidu.mshield.b.a.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f20659a;

        /* JADX INFO: renamed from: b */
        public String f20660b;

        /* JADX INFO: renamed from: c */
        public String f20661c;

        public a(int i10, String str, String str2) {
            this.f20659a = i10;
            this.f20660b = str;
            this.f20661c = str2;
        }

        public String toString() {
            return "CommandResult{result=" + this.f20659a + ", successMsg='" + this.f20660b + "', errorMsg='" + this.f20661c + "'}";
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0152 A[Catch: IOException -> 0x014e, TryCatch #5 {IOException -> 0x014e, blocks: (B:102:0x014a, B:106:0x0152, B:108:0x0157), top: B:133:0x014a }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0157 A[Catch: IOException -> 0x014e, TRY_LEAVE, TryCatch #5 {IOException -> 0x014e, blocks: (B:102:0x014a, B:106:0x0152, B:108:0x0157), top: B:133:0x014a }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0177 A[Catch: IOException -> 0x0173, TryCatch #2 {IOException -> 0x0173, blocks: (B:117:0x016f, B:121:0x0177, B:123:0x017c), top: B:131:0x016f }] */
    /* JADX WARN: Code duplicated, block: B:123:0x017c A[Catch: IOException -> 0x0173, TRY_LEAVE, TryCatch #2 {IOException -> 0x0173, blocks: (B:117:0x016f, B:121:0x0177, B:123:0x017c), top: B:131:0x016f }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0185  */
    /* JADX WARN: Code duplicated, block: B:133:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x012d A[Catch: IOException -> 0x0129, TryCatch #6 {IOException -> 0x0129, blocks: (B:86:0x0125, B:90:0x012d, B:92:0x0132), top: B:135:0x0125 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0132 A[Catch: IOException -> 0x0129, TRY_LEAVE, TryCatch #6 {IOException -> 0x0129, blocks: (B:86:0x0125, B:90:0x012d, B:92:0x0132), top: B:135:0x0125 }] */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x015e, code lost:
    
        if (r10 != 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0139, code lost:
    
        if (r10 != 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x013b, code lost:
    
        r9 = r11;
        r11 = r1;
        r1 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.String] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m17952a(String[] strArr, boolean z10, boolean z11) {
        String str;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        ?? r10;
        int i10;
        ?? r11;
        ?? r12;
        String string;
        ?? r13;
        Object obj;
        Object obj2;
        DataOutputStream dataOutputStream = null;
        String str2 = null;
        String str3 = null;
        BufferedReader bufferedReader3 = null;
        dataOutputStream = null;
        dataOutputStream = null;
        int iWaitFor = -1;
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    try {
                        z10 = Runtime.getRuntime().exec(z10 != 0 ? "su" : "sh");
                        try {
                            DataOutputStream dataOutputStream2 = new DataOutputStream(z10.getOutputStream());
                            try {
                                for (String str4 : strArr) {
                                    if (str4 != null) {
                                        dataOutputStream2.write(str4.getBytes());
                                        dataOutputStream2.writeBytes("\n");
                                        dataOutputStream2.flush();
                                    }
                                }
                                dataOutputStream2.writeBytes("exit\n");
                                dataOutputStream2.flush();
                                iWaitFor = z10.waitFor();
                                if (z11) {
                                    StringBuilder sb2 = new StringBuilder();
                                    StringBuilder sb3 = new StringBuilder();
                                    bufferedReader = new BufferedReader(new InputStreamReader(z10.getInputStream()));
                                    try {
                                        bufferedReader2 = new BufferedReader(new InputStreamReader(z10.getErrorStream()));
                                        while (true) {
                                            try {
                                                String line = bufferedReader.readLine();
                                                if (line == null) {
                                                    break;
                                                }
                                                sb2.append(line);
                                                sb2.append("|");
                                            } catch (IOException e10) {
                                                e = e10;
                                                obj2 = null;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = null;
                                            }
                                            r11 = obj2;
                                            str = str2;
                                            dataOutputStream = dataOutputStream2;
                                            i10 = iWaitFor;
                                            z10 = z10;
                                            C4134a.m17966a(e);
                                            if (dataOutputStream != null) {
                                                try {
                                                    dataOutputStream.close();
                                                    if (bufferedReader != null) {
                                                        bufferedReader.close();
                                                    }
                                                    if (bufferedReader2 != null) {
                                                        bufferedReader2.close();
                                                    }
                                                } catch (IOException e11) {
                                                    C4134a.m17966a(e11);
                                                }
                                            } else {
                                                if (bufferedReader != null) {
                                                    bufferedReader.close();
                                                }
                                                if (bufferedReader2 != null) {
                                                    bufferedReader2.close();
                                                }
                                            }
                                        }
                                        string = sb2.toString();
                                        try {
                                            if (string.length() > 0) {
                                                string = string.substring(0, string.length() - 1);
                                            }
                                            while (true) {
                                                String line2 = bufferedReader2.readLine();
                                                if (line2 == null) {
                                                    break;
                                                }
                                                sb3.append(line2);
                                                sb3.append("|");
                                            }
                                            String string2 = sb3.toString();
                                            if (string2.length() > 0) {
                                                string2 = string2.substring(0, string2.length() - 1);
                                            }
                                            r13 = string2;
                                            bufferedReader3 = bufferedReader;
                                        } catch (IOException e12) {
                                            str2 = string;
                                            e = e12;
                                            obj2 = null;
                                            r11 = obj2;
                                            str = str2;
                                            dataOutputStream = dataOutputStream2;
                                            i10 = iWaitFor;
                                            z10 = z10;
                                            C4134a.m17966a(e);
                                            if (dataOutputStream != null) {
                                                dataOutputStream.close();
                                                if (bufferedReader != null) {
                                                    bufferedReader.close();
                                                }
                                                if (bufferedReader2 != null) {
                                                    bufferedReader2.close();
                                                }
                                            } else {
                                                if (bufferedReader != null) {
                                                    bufferedReader.close();
                                                }
                                                if (bufferedReader2 != null) {
                                                    bufferedReader2.close();
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            str3 = string;
                                            th = th3;
                                            obj = null;
                                            r11 = obj;
                                            str = str3;
                                            dataOutputStream = dataOutputStream2;
                                            i10 = iWaitFor;
                                            z10 = z10;
                                            C4134a.m17966a(th);
                                            if (dataOutputStream != null) {
                                                try {
                                                    dataOutputStream.close();
                                                    if (bufferedReader != null) {
                                                        bufferedReader.close();
                                                    }
                                                    if (bufferedReader2 != null) {
                                                        bufferedReader2.close();
                                                    }
                                                } catch (IOException e13) {
                                                    C4134a.m17966a(e13);
                                                }
                                            } else {
                                                if (bufferedReader != null) {
                                                    bufferedReader.close();
                                                }
                                                if (bufferedReader2 != null) {
                                                    bufferedReader2.close();
                                                }
                                            }
                                        }
                                    } catch (IOException e14) {
                                        e = e14;
                                        str = null;
                                        bufferedReader2 = null;
                                        dataOutputStream = dataOutputStream2;
                                        r12 = z10;
                                        i10 = iWaitFor;
                                        r11 = bufferedReader2;
                                        z10 = r12;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        str = null;
                                        bufferedReader2 = null;
                                        dataOutputStream = dataOutputStream2;
                                        r10 = z10;
                                        i10 = iWaitFor;
                                        r11 = bufferedReader2;
                                        z10 = r10;
                                        C4134a.m17966a(th);
                                        if (dataOutputStream != null) {
                                            dataOutputStream.close();
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                            if (bufferedReader2 != null) {
                                                bufferedReader2.close();
                                            }
                                        } else {
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                            if (bufferedReader2 != null) {
                                                bufferedReader2.close();
                                            }
                                        }
                                    }
                                } else {
                                    string = null;
                                    r13 = 0;
                                    bufferedReader2 = null;
                                }
                                try {
                                    dataOutputStream2.close();
                                    if (bufferedReader3 != null) {
                                        bufferedReader3.close();
                                    }
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                } catch (IOException e15) {
                                    C4134a.m17966a(e15);
                                }
                            } catch (IOException e16) {
                                e = e16;
                                str = null;
                                bufferedReader = null;
                                bufferedReader2 = null;
                            } catch (Throwable th5) {
                                th = th5;
                                str = null;
                                bufferedReader = null;
                                bufferedReader2 = null;
                            }
                        } catch (IOException e17) {
                            e = e17;
                            str = null;
                            bufferedReader = null;
                            bufferedReader2 = null;
                            r12 = z10;
                            i10 = iWaitFor;
                            r11 = bufferedReader2;
                            z10 = r12;
                            C4134a.m17966a(e);
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (bufferedReader2 != null) {
                                    bufferedReader2.close();
                                }
                            } else {
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (bufferedReader2 != null) {
                                    bufferedReader2.close();
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            str = null;
                            bufferedReader = null;
                            bufferedReader2 = null;
                            r10 = z10;
                            i10 = iWaitFor;
                            r11 = bufferedReader2;
                            z10 = r10;
                            C4134a.m17966a(th);
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (bufferedReader2 != null) {
                                    bufferedReader2.close();
                                }
                            } else {
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (bufferedReader2 != null) {
                                    bufferedReader2.close();
                                }
                            }
                        }
                    } catch (IOException e18) {
                        e = e18;
                        z10 = 0;
                    } catch (Throwable th7) {
                        th = th7;
                        z10 = 0;
                    }
                    z10.destroy();
                    i10 = iWaitFor;
                    r11 = r13;
                    str = string;
                    return new a(i10, str, r11);
                }
            } catch (Throwable th8) {
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                    } catch (IOException e19) {
                        C4134a.m17966a(e19);
                        if (z10 != 0) {
                            throw th8;
                        }
                        z10.destroy();
                        throw th8;
                    }
                } else {
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                }
                if (z10 != 0) {
                    throw th8;
                }
                z10.destroy();
                throw th8;
            }
        }
        return new a(-1, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static a m17951a(String str, boolean z10) {
        return m17952a(new String[]{str}, z10, true);
    }
}
