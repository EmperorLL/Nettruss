package io.github.nettrussworks.nettruss;

import android.app.Application;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

import io.github.nettrussworks.nettruss.core.utils.LogUtil;
import io.github.nettrussworks.nettruss.core.utils.LogUtil.LogType;

@RunWith(AndroidJUnit4.class)
public class MachineUtilTest {

    @Test
    public void test() {
        InstrumentationRegistry.getInstrumentation().callApplicationOnCreate(new TestMyApp());
    }

    static class TestMyApp extends Application {
        @Override
        public void onCreate() {
            super.onCreate();
            LogUtil.init("UnitTest", LogType.SINGLE, LogType.SINGLE, LogType.SINGLE);
            LogUtil.i("Program initiation...");

            LogUtil.e(
                    getAndroidVer()
                    + ", " + getProductInfo()
                    + ", " + getAppVersion()
                    + ", " + getSystemVersion()
                    + ", " + getHardWareVer()
                    + ", " + getBtInfo()
                    + ", " + getLcdInfo()
                    + ", " + isSupportDarkMode());
        }
    }
}
