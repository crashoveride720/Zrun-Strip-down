package com.gowtham.library.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.File;
import java.util.HashMap;
import java.util.regex.Pattern;
import p402j1.C14715a;
import p630t1.C18590d;

/* JADX INFO: loaded from: classes4.dex */
public class TrimmerUtils {

    /* JADX INFO: renamed from: com.gowtham.library.utils.TrimmerUtils$1 */
    public static /* synthetic */ class C107191 {
        static final /* synthetic */ int[] $SwitchMap$com$gowtham$library$utils$TrimType;

        static {
            int[] iArr = new int[TrimType.values().length];
            $SwitchMap$com$gowtham$library$utils$TrimType = iArr;
            try {
                iArr[TrimType.FIXED_DURATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$gowtham$library$utils$TrimType[TrimType.MIN_DURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$gowtham$library$utils$TrimType[TrimType.MIN_MAX_DURATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static VideoRes classifyResolution(int i10, int i11) {
        int iMax = Math.max(i10, i11);
        if (iMax >= 1920) {
            return VideoRes.FULL_HD;
        }
        if (iMax >= 1280) {
            return VideoRes.HD;
        }
        if (iMax >= 854) {
            return VideoRes.SD;
        }
        return iMax >= 640 ? VideoRes.SD_360 : VideoRes.LOWER_SD;
    }

    public static String clearNull(String str) {
        return str == null ? "" : str.trim();
    }

    public static String formatSeconds(long j10) {
        String strConcat;
        long j11 = j10 / 3600;
        long j12 = j10 - (3600 * j11);
        long j13 = j12 / 60;
        long j14 = j12 - (60 * j13);
        if (j11 >= 10 || j11 == 0) {
            strConcat = "";
        } else {
            strConcat = "0" + j11 + SystemInfoUtil.COLON;
        }
        if (j13 < 10) {
            strConcat = strConcat.concat("0");
        }
        String strConcat2 = strConcat + j13 + SystemInfoUtil.COLON;
        if (j14 < 10) {
            strConcat2 = strConcat2.concat("0");
        }
        return strConcat2 + j14;
    }

    public static long getBitRate(Activity activity, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(activity, uri);
            long j10 = Long.parseLong(mediaMetadataRetriever.extractMetadata(20));
            mediaMetadataRetriever.release();
            return j10;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 15L;
        }
    }

    public static int getColor(Context context, int i10) {
        return C14715a.m76421b(context, i10);
    }

    public static long getDuration(Activity activity, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(activity, uri);
            long j10 = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
            mediaMetadataRetriever.release();
            return j10 / 1000;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    public static long getDurationMillis(Activity activity, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(activity, uri);
            long j10 = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
            mediaMetadataRetriever.release();
            return j10;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    public static String getFileExtension(Context context, Uri uri) {
        try {
            String fileExtensionFromUrl = (uri.getScheme() == null || !uri.getScheme().equals("content")) ? MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString()) : MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
            return (fileExtensionFromUrl == null || fileExtensionFromUrl.isEmpty()) ? ".mp4" : fileExtensionFromUrl;
        } catch (Exception e10) {
            e10.printStackTrace();
            return "mp4";
        }
    }

    public static Bitmap getFrameBySec(Activity activity, Uri uri, long j10) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(activity, uri);
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(Long.parseLong(j10 + "000000"));
            mediaMetadataRetriever.release();
            return frameAtTime;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static int getFrameRate(Activity activity, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(activity, uri);
            int i10 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(32));
            mediaMetadataRetriever.release();
            return i10;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 30;
        }
    }

    public static String getLimitedTimeFormatted(long j10) {
        String string;
        String str;
        long j11 = j10 / 3600;
        long j12 = j10 - (3600 * j11);
        long j13 = j12 / 60;
        long j14 = j12 - (60 * j13);
        String str2 = "";
        if (j11 != 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(j11);
            sb2.append(" Hrs ");
            if (j13 != 0) {
                str = j13 + " Mins ";
            } else {
                str = "";
            }
            sb2.append(str);
            if (j14 != 0) {
                str2 = j14 + " Secs ";
            }
            sb2.append(str2);
            string = sb2.toString();
        } else if (j13 != 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(j13);
            sb3.append(" Mins ");
            if (j14 != 0) {
                str2 = j14 + " Secs ";
            }
            sb3.append(str2);
            string = sb3.toString();
        } else {
            string = j14 + " Secs ";
        }
        LogMessage.m61698v(string);
        return string;
    }

    public static HashMap<VideoRes, Long> getResBitRate(Activity activity, Uri uri) {
        HashMap<VideoRes, Long> map = new HashMap<>();
        long bitRate = getBitRate(activity, uri);
        map.put(VideoRes.LOWER_SD, Long.valueOf(bitRate != 0 ? bitRate : mbToBits(0.09d)));
        map.put(VideoRes.SD_360, Long.valueOf(bitRate != 0 ? Math.min(bitRate, mbToBits(0.13d)) : mbToBits(0.13d)));
        map.put(VideoRes.SD, Long.valueOf(bitRate != 0 ? Math.min(bitRate, mbToBits(0.18d)) : mbToBits(0.18d)));
        map.put(VideoRes.HD, Long.valueOf(bitRate != 0 ? Math.min(bitRate, mbToBits(0.35d)) : mbToBits(0.35d)));
        map.put(VideoRes.FULL_HD, Long.valueOf(bitRate != 0 ? Math.min(bitRate, mbToBits(0.84d)) : mbToBits(0.84d)));
        return map;
    }

    public static int getTrimType(TrimType trimType) {
        int i10 = C107191.$SwitchMap$com$gowtham$library$utils$TrimType[trimType.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    return 0;
                }
            }
        }
        return i11;
    }

    public static C18590d<Integer, Integer> getVideoRes(Activity activity, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(activity, uri);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(19);
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
            return new C18590d<>(Integer.valueOf(clearNull(strExtractMetadata2).isEmpty() ? 0 : Integer.parseInt(strExtractMetadata2)), Integer.valueOf(Integer.parseInt(strExtractMetadata)));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static int getVideoRotation(Activity activity, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(activity, uri);
            int i10 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            mediaMetadataRetriever.release();
            return i10;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public static boolean hasSpecialChar(String str) {
        return Pattern.compile("[^a-z0-9 ]", 2).matcher(clearNull(str)).find();
    }

    private static long mbToBits(double d10) {
        return (long) (d10 * 8.0d * 1024.0d * 1024.0d);
    }
}
