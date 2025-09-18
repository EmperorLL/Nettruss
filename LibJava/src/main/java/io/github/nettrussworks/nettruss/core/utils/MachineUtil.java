package io.github.nettrussworks.nettruss.core.utils;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Environment;
import android.os.RemoteException;
import android.os.StatFs;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

import com.android.internal.util.MemInfoReader;
import com.car.api.ApiBt;
import com.car.api.ApiMain;
import com.car.ipc.Connection;
import com.car.ipc.Connection.OnCallbackListener;
import com.car.ipc.ICallback;
import com.car.ipc.IRemote;

import qzd.car.core.tool.ToolProductFlavor;
import qzd.car.core.tool.ToolsPlatform;

import qzd.network.backend.R;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class MachineUtil implements DefaultLifecycleObserver {

    public static final String UNKNOWN = "unknown";

    public static final String RO_ANDROID_VERSION = "ro.android.version";
    public static final String RO_SYSTEM_TITLE = "ro.system.title";
    public static final String SUPPORT_UI_MODE = "persist.sys.support.ui_mode";
    public static final String RO_GEN_SUB_PLAT = "ro.gen.sub_plat";
    public static final String RO_GEN_PLATFORM = "ro.gen.platform";
    public static final String RO_GEN_PRODUCT_FOREIGN = "ro.gen.product.foreign";
    public static final String RO_GEN_PRODUCT_UIID = "ro.gen.product.uiid";
    public static final String SERIAL_NO1_CP2 = "ro.serialno1";
    public static final String SCREEN_SIZE = "persist.sys.SceenSize";
    public static final String APP_VER = "sys.gen.appVersion";
    public static final String SYSTEM_VER = "ro.build.date";
    public static final String SYSTEM_VER_VEN = "ro.vendor.build.date";
    public static final String RADIO_MODLE_AREAR = "ro.gen.hw.area";
    public static final String LCD_INFO = "sys.gen.lcd.info";
    public static final String PRODUCT_INFO = "ro.custom.model";
    public static final String PRODUCT_INFO_QZD = "ro.qzd.product";
    public static final String RO_BT_VERSION_TITLE = "ro.btversion.title";
    public static final String RO_BT_VERSION_PREFIX = "ro.btversion.prefix";
    public static final String RO_CPU_INFO_ALLSTR = "ro.cpuinfo.allstr";
    public static final String CPU_INFO = "ro.car.cpuinfo";
    public static final String CPU_INFO_360 = "persist.sys.out360.cpu";
    public static final String RO_SHOW_QZDMEMORY = "ro.qzdmemory";
    public static final String RO_SHOW_QZDMEMORY_360 = "persist.sys.out360.rom";
    public static final String RO_SHOW_QZDINFO = "ro.qzdinfo";
    public static final String SPRD_RAM_SIZE = "ro.ramsize";
    public static final String RAM_360 = "persist.sys.out360.ram";

    public static boolean isSupportDarkMode() {
        return SystemProperties.getBoolean(SUPPORT_UI_MODE, false);
    }

    public static String getAndroidVer() {
        if (ToolsPlatform.is8541CPlat()) {
            return SystemProperties.get(RO_ANDROID_VERSION, UNKNOWN);
        } else {
            if (!TextUtils.isEmpty(SystemProperties.get(RO_ANDROID_VERSION))) {
                return SystemProperties.get(RO_ANDROID_VERSION);
            } else if (!TextUtils.isEmpty(SystemProperties.get(RO_SYSTEM_TITLE))) {
                return SystemProperties.get(RO_SYSTEM_TITLE) + " " + android.os.Build.VERSION.RELEASE;
            } else {
                return "Android" + android.os.Build.VERSION.RELEASE;
            }
        }
    }

    public static String getProductInfo() {
        if (!TextUtils.isEmpty(SystemProperties.get(PRODUCT_INFO))) {
            return SystemProperties.get(PRODUCT_INFO, UNKNOWN);
        }
        return SystemProperties.get(PRODUCT_INFO_QZD, UNKNOWN);
    }

    public static String getCpuInfo() {
        checkInit("getCpuInfo");

        if (!TextUtils.isEmpty(SystemProperties.get(RO_CPU_INFO_ALLSTR))) {
            return SystemProperties.get(RO_CPU_INFO_ALLSTR, "");
        } else {
            if (ToolProductFlavor.getInstance().isPioneer()) {
                return "PIONEER OS TY01";
            } else {
                return get().cpuInfo();
            }
        }
    }

    public static String getRunMemory() {
        checkInit("getRunMemory");

        String retrunStr;
        if (SystemProperties.getInt(RO_SHOW_QZDINFO, 0) > 0) {
            String ramSize = get().getRamSizeFromProperty();
            int value = Integer.parseInt(ramSize.substring(0, ramSize.indexOf("G")));
            ramSize = (value + SystemProperties.getInt(RO_SHOW_QZDINFO, 0)) + "GB";
            retrunStr = ramSize;
        } else {
            if (ToolsPlatform.is8581EPlat() && ToolsPlatform.isQ5Outer360()) {
                StringBuilder sb = new StringBuilder();
                int value1 = Integer.parseInt(get().getRamSizeFromProperty().replace("GB", ""));
                int value2 = SystemProperties.getInt(RAM_360, 4);
                if (value2 > 0) {
                    sb.append("");
                    sb.append(value1 + value2);
                    sb.append("GB");
                    sb.append("(");
                    sb.append("ARM-");
                    sb.append(get().getRamSizeFromProperty());
                    sb.append(",");
                    sb.append(get().app.getString(R.string.car_settings_new_str690));
                    sb.append("-");
                    sb.append(value2);
                    sb.append("GB");
                    sb.append(")");
                } else {
                    sb.append(get().getRamSizeFromProperty());
                }
                return sb.toString();
            } else {
                retrunStr = get().getRamSizeFromProperty();
            }
        }
        if (ToolProductFlavor.getInstance().isDynavin()) {
            retrunStr = retrunStr + " Ram";
        }
        return retrunStr;
    }

    public static String getStoreMemory() {
        checkInit("getStoreMemory");

        String memory = SystemProperties.get(RO_SHOW_QZDMEMORY);
        if (!TextUtils.isEmpty(memory)) {
            return memory;
        } else {
            if (ToolsPlatform.isQ5Outer360()) {
                StringBuilder sb = new StringBuilder();
                sb.append(get().app.getString(R.string.car_settings_new_str65));
                int value1 = Integer.parseInt(get().getTotalRom().replace("GB", ""));
                int value2 = get().get360RomNum();
                if (value2 > 0) {
                    sb.append("")
                            .append(value1 + value2)
                            .append("GB")
                            .append("(")
                            .append("ARM-")
                            .append(get().getTotalRom())
                            .append(",")
                            .append(get().app.getString(R.string.car_settings_new_str690))
                            .append("-")
                            .append(value2)
                            .append("GB")
                            .append(")");
                } else {
                    sb.append(get().getTotalRom());
                }
                return sb.toString();
            } else {
                return get().app.getString(R.string.car_settings_new_str64)
                       + get().getAvailableSize(Environment.getExternalStorageDirectory().getPath())
                       + " "
                       + get().app.getString(R.string.car_settings_new_str65) + get().getTotalRom();
            }
        }
    }

    public static String getScreenSize() {
        checkInit("getScreenSize");

        if (!TextUtils.isEmpty(SystemProperties.get(SCREEN_SIZE))) {
            return SystemProperties.get(SCREEN_SIZE, UNKNOWN);
        }

        DisplayMetrics metrics = new DisplayMetrics();
        ((WindowManager) get().app.getSystemService(Context.WINDOW_SERVICE))
                .getDefaultDisplay()
                .getMetrics(metrics);
        return metrics.widthPixels + " x " + metrics.heightPixels;
    }

    public static String getAppVersion() {
        String version = SystemProperties.get(APP_VER, UNKNOWN);
        if (version.equals(UNKNOWN)) {
            version = "";
        }
        return version;
    }

    public static String getSystemVersion() {
        return isAndroid13() ?
                SystemProperties.get(SYSTEM_VER) :
                TextUtils.isEmpty(SystemProperties.get(SYSTEM_VER_VEN)) ?
                        SystemProperties.get(SYSTEM_VER) :
                        SystemProperties.get(SYSTEM_VER_VEN);
    }

    public static String getMcuVersion() {
        checkInit("getMcuVersion");

        return mcuVersion;
    }

    public static String getHardWareVer() {
        int version = ToolsPlatform.getGtHwType();
        String str = "Hardware V";
        if (version >= 100) {
            str = str + version;
        } else if (version >= 10) {
            str = str + "0" + version;
        } else {
            str = str + "00" + version;
        }
        String str2 = SystemProperties.get(RADIO_MODLE_AREAR, "");
        if (!TextUtils.isEmpty(str2)) {
            str = str + "-" + str2;
        }
        return str;
    }

    public static String getBtInfo() {
        checkInit("getBtInfo");

        if (TextUtils.isEmpty(SystemProperties.get(RO_BT_VERSION_TITLE))) {
            String prefix = "BT-Version";
            String str1 = SystemProperties.get(RO_BT_VERSION_PREFIX, "");
            if (!TextUtils.isEmpty(btVersion)) {
                prefix = str1;
            }
            return prefix + " " + btVersion;
        } else {
            return SystemProperties.get(RO_BT_VERSION_TITLE);
        }
    }

    public static String getLcdInfo() {
        String ver = SystemProperties.get(LCD_INFO);
        if (TextUtils.isEmpty(ver)) {
            return "UNKNOWN";
        } else {
            return ver.trim();
        }
    }

    /**
     * Platform ID
     * <p>
     * Example: QZD_G6
     *
     * @return {@link String} | <code>null</code>
     */
    public static String getPlatform() {
        String sub_plat = SystemProperties.get(RO_GEN_SUB_PLAT);
        if (TextUtils.isEmpty(sub_plat)) return SystemProperties.get(RO_GEN_PLATFORM);
        return sub_plat;
    }

    /**
     * UUID
     * <p>
     * Example: QZD_G6P_Joying
     *
     * @return {@link String} | <code>null</code>
     */
    public static String getPlatformUiId() {
        return SystemProperties.get(RO_GEN_PRODUCT_UIID, UNKNOWN);
    }

    /**
     * Device number
     * <p>
     * Example: G65c78029d38fd62
     *
     * @return {@link String} | <code>null</code>
     */
    public static String getSerialno() {
        return SystemProperties.get(SERIAL_NO1_CP2, UNKNOWN);
    }

    private static boolean isAndroid13() {
        return android.os.Build.VERSION.SDK_INT >= 33;
    }

    private static void checkInit(String methodName) {
        if (get().app == null) {
            throw new NullPointerException(
                    "Application instance is null. The " + methodName + "() method " +
                    "requires a properly initialized application context. " +
                    "Did you forget to call BackendConnection.init() in your Application class?");
        }
    }

    // ----------------------------------------------------------------------

    private final Connection connection;
    private Application app;

    private static String btVersion;
    private static String mcuVersion;

    private MachineUtil() {
        connection = new Connection(new OnCallbackListener() {
            @Override
            public void onConnected(IRemote iRemote, ICallback iCallback) throws RemoteException {
                iRemote.register(new String[]{
                        ApiMain.UPDATE_MCU_VERSION,
                        ApiBt.UPDATE_VER
                }, iCallback, true);
            }

            @Override
            public void onUpdate(Bundle bundle) {
                int value = 0;
                String str = "";
                if (bundle.get("value") instanceof Integer) {
                    value = bundle.getInt("value");
                } else if (bundle.get("value") instanceof String) {
                    str = bundle.getString("value");
                }
                String key = bundle.getString("id");
                if (TextUtils.isEmpty(key)) return;

                switch (key) {
                    case ApiMain.UPDATE_MCU_VERSION:
                        mcuVersion = str;
                        break;
                    case ApiBt.UPDATE_VER:
                        btVersion = str;
                        break;
                }
            }

            @Override
            public boolean isUpdateOnUIThread() {
                return false;
            }
        });
    }

    private static final class InstanceHolder {
        private static final MachineUtil INSTANCE = new MachineUtil();
    }

    public static MachineUtil get() {
        return InstanceHolder.INSTANCE;
    }

    public void bindLifecycle(@NonNull Application app, @NonNull LifecycleOwner owner) {
        this.app = app;
        connection.connect(app);
        owner.getLifecycle().addObserver(this);
    }

    @Override
    public void onDestroy(@NonNull LifecycleOwner owner) {
        owner.getLifecycle().removeObserver(this);
        connection.disconnect(app);
        app = null;
    }

    public Map<String, Object> getMachineInfo() {
        Map<String, Object> map = new HashMap<>();
        map.put("android", getAndroidVer());
        map.put("app", getAppVersion());
        map.put("bluetooth", getBtInfo());
        map.put("cpu", getCpuInfo());
        map.put("deviceLogId", System.currentTimeMillis());
        map.put("hardware", getHardWareVer());
        map.put("mcu", getMcuVersion());
        map.put("productModel", getProductInfo());
        map.put("ram", getRunMemory());
        map.put("remark", "");
        map.put("screen", getScreenSize());
        map.put("screenParam", getLcdInfo());
        map.put("storageCapacity", getStoreMemory());
        map.put("system", getSystemVersion());
        map.put("title", "Device Info");
        return map;
    }


    private String cpuInfo() {
        if (ToolsPlatform.is8541CPlat()) {
            return app.getString(R.string.car_settings_new_str82);
        } else if (ToolsPlatform.is8581EPlat()) {
            if (ToolsPlatform.isQ5Outer360()) {
                return app.getString(R.string.car_settings_new_str688) + " " +
                       (get360CpuNum() + 8) +
                       app.getString(R.string.car_settings_new_str689) + "(" +
                       app.getString(R.string.car_settings_new_str476) + "," +
                       app.getString(R.string.car_settings_new_str690) + "-" +
                       get360CpuNum() +
                       app.getString(R.string.car_settings_new_str689) + ")";
            } else {
                return app.getString(R.string.car_settings_new_str476);
            }
        } else if (ToolsPlatform.isGTPlatform()) {
            if (ToolProductFlavor.getInstance().isFlavorAErPaiUI3()) {
                return app.getString(R.string.car_settings_new_str481);
            } else if (ToolProductFlavor.getInstance().isJunXuan()) {
                return "Qualcomm snapdrangon 8core";
            } else {
                return "Qualcomm 2.0GHz, Adreno 506 GPU";
            }
        } else if (ToolsPlatform.is6125EPlat()) {
            if (ToolProductFlavor.getInstance().isDynavin()) {
                return "Qualcomm Snapdragon SC668S(QCM6125)";
            } else if (ToolProductFlavor.getInstance().isJunXuan()) {
                return "Qualcomm snapdrangon 8core";
            } else {
                String sysinfo = SystemProperties.get(CPU_INFO, "");
                if (!TextUtils.isEmpty(sysinfo)) {
                    return app.getString(R.string.car_settings_new_str621).replace("2.0", sysinfo);
                } else {
                    return app.getString(R.string.car_settings_new_str621);
                }
            }
        } else if (ToolsPlatform.is6490Plat()) {
            return "Qualcomm snapdrangon 8core 2.7Ghz, Adreno(TM)643";
        }
        return app.getString(R.string.car_settings_new_str81);
    }

    private String getAvailableSize(String path) {
        StatFs stat = new StatFs(path);
        long blockSize = stat.getBlockSizeLong();
        long availableBlocks = stat.getAvailableBlocksLong();
        return Formatter.formatFileSize(app, (availableBlocks * blockSize));
    }

    private String getTotalRom() {
        String result;
        File path = Environment.getExternalStorageDirectory();
        StatFs stat = new StatFs(path.getPath());
        long blockSize = stat.getBlockSizeLong();
        long totalBlocks = stat.getBlockCountLong();
        int size = (int) ((totalBlocks * blockSize) / 1024 / 1024 / 1024);

        if (size > 512) {
            result = "1T";
        } else if (size > 256) {
            result = "512GB";
        } else if (size > 128) {
            result = "256GB";
        } else if (size > 64) {
            result = "128GB";
        } else if (size > 32) {
            result = "64GB";
        } else if (size > 16) {
            result = "32GB";
        } else {
            result = "16GB";
        }
        return result;
    }

    private int get360CpuNum() {
        if (SystemProperties.getInt(CPU_INFO_360, 0) > 0) {
            return SystemProperties.getInt(CPU_INFO_360, 0);
        }
        return 4;
    }

    private int get360RomNum() {
        if (ToolsPlatform.is8581EPlat()) {
            if (SystemProperties.getInt(RO_SHOW_QZDMEMORY_360, -1) >= 0) {
                return SystemProperties.getInt(RO_SHOW_QZDMEMORY_360, -1);
            } else if (ToolsPlatform.getGtHwType() == ToolsPlatform.Q5_HW_TYPE_7
                       || ToolsPlatform.getGtHwType() == ToolsPlatform.Q5_HW_TYPE_8) {
                return 128;
            }
            return 0;
        }
        return 0;
    }

    private static final long KB_IN_BYTES = 1024;
    private static final long MB_IN_BYTES = KB_IN_BYTES * 1024;
    private static final long[] RAM_SIZE = new long[]{
            128 * MB_IN_BYTES, 256 * MB_IN_BYTES,
            512 * MB_IN_BYTES
    };

    private String getRamSizeFromProperty() {
        long realRamSize = 0;
        long size = SystemProperties.getLong(SPRD_RAM_SIZE, 0);
        if (size == 0) {
            return getRamSizeFromFW();
        } else {
            realRamSize = size * MB_IN_BYTES;
            return formatFileSize(realRamSize);
        }
    }

    private String formatFileSize(long formatRamSize) {

        int size = (int) (formatRamSize / 1024 / 1024);
        if (size <= 2 * 1024) {
            return "2GB";
        } else if (size <= 4 * 1024) {
            return "4GB";
        } else if (size <= 5 * 1024) {
            return "5GB";
        } else if (size <= 6 * 1024) {
            return "6GB";
        } else if (size <= 8 * 1024) {
            return "8GB";
        } else if (size <= 10 * 1024) {
            return "10GB";
        } else if (size <= 12 * 1024) {
            return "12GB";
        } else {
            return "2GB";
        }
    }

    private String getRamSizeFromFW() {
        long formatRamSize = 0;
        MemInfoReader memReader = new MemInfoReader();
        memReader.readMemInfo();
        long readTotalRam = memReader.getTotalSize();
        for (int i = 0; i < RAM_SIZE.length; i++) {
            if (readTotalRam <= RAM_SIZE[i]) {
                formatRamSize = RAM_SIZE[i];
                break;
            }
            if (i == (RAM_SIZE.length - 1)) {
                formatRamSize = roundRamSize(readTotalRam);
            }
        }
        return formatFileSize(formatRamSize);
    }

    private long roundRamSize(long size) {
        long val = 1;
        long pow = 1;
        while ((val * pow) < size) {
            val += 1;
            if (val > 512) {
                val = 1;
                pow *= 1024;
            }
        }
        return val * pow;
    }
}
