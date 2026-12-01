package p362h6;

import android.net.Uri;
import android.os.Build;
import com.umeng.analytics.pro.C11843d0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.bouncycastle.math.C17283a;
import p748y5.C20535c;
import p748y5.C20550r;
import p748y5.EnumC20533a;
import p748y5.EnumC20543k;
import p748y5.EnumC20546n;

/* JADX INFO: renamed from: h6.v */
/* JADX INFO: loaded from: classes.dex */
public class C14176v {

    /* JADX INFO: renamed from: h6.v$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f78273a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f78274b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f78275c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f78276d;

        static {
            int[] iArr = new int[EnumC20546n.values().length];
            f78276d = iArr;
            try {
                iArr[EnumC20546n.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78276d[EnumC20546n.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC20543k.values().length];
            f78275c = iArr2;
            try {
                iArr2[EnumC20543k.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f78275c[EnumC20543k.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f78275c[EnumC20543k.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f78275c[EnumC20543k.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f78275c[EnumC20543k.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[EnumC20533a.values().length];
            f78274b = iArr3;
            try {
                iArr3[EnumC20533a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f78274b[EnumC20533a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr4 = new int[C20550r.a.values().length];
            f78273a = iArr4;
            try {
                iArr4[C20550r.a.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f78273a[C20550r.a.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f78273a[C20550r.a.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f78273a[C20550r.a.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f78273a[C20550r.a.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f78273a[C20550r.a.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m74592a(EnumC20533a enumC20533a) {
        int i10 = a.f78274b[enumC20533a.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        C17283a.m84787a("Could not convert ", enumC20533a, " to int");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static C20535c m74593b(byte[] bArr) throws Throwable {
        Throwable th2;
        ObjectInputStream objectInputStream;
        IOException e10;
        C20535c c20535c = new C20535c();
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream2 = null;
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        for (int i10 = objectInputStream.readInt(); i10 > 0; i10--) {
                            c20535c.m96924a(Uri.parse(objectInputStream.readUTF()), objectInputStream.readBoolean());
                        }
                    } catch (IOException e11) {
                        e10 = e11;
                        e10.printStackTrace();
                        if (objectInputStream != null) {
                        }
                        byteArrayInputStream.close();
                        return c20535c;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (0 != 0) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                        throw th2;
                    } catch (IOException e13) {
                        e13.printStackTrace();
                        throw th2;
                    }
                }
            } catch (IOException e14) {
                objectInputStream = null;
                e10 = e14;
            } catch (Throwable th4) {
                th2 = th4;
                if (0 != 0) {
                    objectInputStream2.close();
                }
                byteArrayInputStream.close();
                throw th2;
            }
            try {
                objectInputStream.close();
            } catch (IOException e15) {
                e15.printStackTrace();
            }
            try {
                byteArrayInputStream.close();
            } catch (IOException e16) {
                e16.printStackTrace();
            }
        }
        return c20535c;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m74594c(C20535c c20535c) throws Throwable {
        ObjectOutputStream objectOutputStream = null;
        if (c20535c.m96926c() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                try {
                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        try {
                            objectOutputStream2.writeInt(c20535c.m96926c());
                            for (C20535c.a aVar : c20535c.m96925b()) {
                                objectOutputStream2.writeUTF(aVar.m96927a().toString());
                                objectOutputStream2.writeBoolean(aVar.m96928b());
                            }
                            objectOutputStream2.close();
                        } catch (IOException e10) {
                            e = e10;
                            objectOutputStream = objectOutputStream2;
                            e.printStackTrace();
                            if (objectOutputStream != null) {
                                objectOutputStream.close();
                            }
                            byteArrayOutputStream.close();
                            return byteArrayOutputStream.toByteArray();
                        } catch (Throwable th2) {
                            th = th2;
                            objectOutputStream = objectOutputStream2;
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e12) {
                                e12.printStackTrace();
                                throw th;
                            }
                        }
                        byteArrayOutputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                } catch (IOException e14) {
                    e = e14;
                }
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e15) {
            e15.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public static EnumC20533a m74595d(int i10) {
        if (i10 == 0) {
            return EnumC20533a.EXPONENTIAL;
        }
        if (i10 == 1) {
            return EnumC20533a.LINEAR;
        }
        C11843d0.m64994a("Could not convert ", i10, " to BackoffPolicy");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static EnumC20543k m74596e(int i10) {
        if (i10 == 0) {
            return EnumC20543k.NOT_REQUIRED;
        }
        if (i10 == 1) {
            return EnumC20543k.CONNECTED;
        }
        if (i10 == 2) {
            return EnumC20543k.UNMETERED;
        }
        if (i10 == 3) {
            return EnumC20543k.NOT_ROAMING;
        }
        if (i10 == 4) {
            return EnumC20543k.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i10 == 5) {
            return EnumC20543k.TEMPORARILY_UNMETERED;
        }
        C11843d0.m64994a("Could not convert ", i10, " to NetworkType");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static EnumC20546n m74597f(int i10) {
        if (i10 == 0) {
            return EnumC20546n.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i10 == 1) {
            return EnumC20546n.DROP_WORK_REQUEST;
        }
        C11843d0.m64994a("Could not convert ", i10, " to OutOfQuotaPolicy");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static C20550r.a m74598g(int i10) {
        if (i10 == 0) {
            return C20550r.a.ENQUEUED;
        }
        if (i10 == 1) {
            return C20550r.a.RUNNING;
        }
        if (i10 == 2) {
            return C20550r.a.SUCCEEDED;
        }
        if (i10 == 3) {
            return C20550r.a.FAILED;
        }
        if (i10 == 4) {
            return C20550r.a.BLOCKED;
        }
        if (i10 == 5) {
            return C20550r.a.CANCELLED;
        }
        C11843d0.m64994a("Could not convert ", i10, " to State");
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static int m74599h(EnumC20543k enumC20543k) {
        int i10 = a.f78275c[enumC20543k.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && enumC20543k == EnumC20543k.TEMPORARILY_UNMETERED) {
            return 5;
        }
        C17283a.m84787a("Could not convert ", enumC20543k, " to int");
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public static int m74600i(EnumC20546n enumC20546n) {
        int i10 = a.f78276d[enumC20546n.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        C17283a.m84787a("Could not convert ", enumC20546n, " to int");
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public static int m74601j(C20550r.a aVar) {
        switch (a.f78273a[aVar.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                C17283a.m84787a("Could not convert ", aVar, " to int");
                return 0;
        }
    }
}
