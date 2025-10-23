package cn.yanzhonghui.moulo;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.aliyun.loader.MediaLoader;
import com.aliyun.player.bean.ErrorInfo;
import com.cicada.player.utils.Logger;
import com.youloft.bdlockscreen.R;


public class MainActivity extends AppCompatActivity {

    private static final String TAG = "test";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        requestPermission();

        Logger.getInstance(getBaseContext()).enableConsoleLog(true);
        Logger.getInstance(getBaseContext()).setLogLevel(Logger.LogLevel.AF_LOG_LEVEL_TRACE);
        Logger.getInstance(getBaseContext()).setLogCallback(new Logger.OnLogCallback() {
            @Override
            public void onLog(Logger.LogLevel level, String msg) {

                Log.d("debug","播放时长：");

            }
        });


        Button pus2 = findViewById(R.id.push2);
        pus2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, CacheActivity.class);
                startActivity(intent);
            }
        });

        Button push = findViewById(R.id.push11);
        push.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, HolderActivity.class);
                startActivity(intent);
            }
        });

    }

    public void requestPermission() {

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {

            Toast.makeText(this, "申请权限", Toast.LENGTH_SHORT).show();

            ActivityCompat.requestPermissions(this, new String[]{
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,

                    Manifest.permission.READ_EXTERNAL_STORAGE}, 1000);
        }
    }

    public static String convertHexToAsCall(String hex) {
        StringBuilder sb = new StringBuilder();
        String[] split = hex.split(" ");
        for (String str : split) {
            int i = Integer.parseInt(str, 16);
            if (i < 0x20 || i == 0x7F) {//过滤特殊字符
                continue;
            }
            sb.append((char) i);
        }

        return sb.toString();
    }

}
