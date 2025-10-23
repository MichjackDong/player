package cn.yanzhonghui.moulo;

import static com.aliyun.player.nativeclass.TrackInfo.VideoHDRType.VideoHDRType_HDR10;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.WindowManager;

import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerFactory;
import com.aliyun.player.IPlayer;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.source.UrlSource;
import com.aliyun.player.videoview.AliDisplayView;

import java.util.List;

public class HolderActivity extends AppCompatActivity {

    private AliDisplayView view;
    private AliPlayer player;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_holder);
        view = new AliDisplayView(this);
        setContentView(view);

        WindowManager wm = (WindowManager) this
                .getSystemService(Context.WINDOW_SERVICE);
        int width = wm.getDefaultDisplay().getWidth();


        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = width; //单位px
        layoutParams.height =  width *9 / 16;


        player = AliPlayerFactory.createAliPlayer(this);
        view.setPreferDisplayView(AliDisplayView.DisplayViewType.SurfaceView);

        player.setDisplayView(view);

        UrlSource source =new UrlSource();
        source.setUri("https://vod.liangdachang.com/sv/3c6d87bc-199c711bed2/3c6d87bc-199c711bed2.mp4?auth_key=1759997274-3745d706e4f8472cb6bb9b850ebbaba4-0-2db25aa078c1f13841b61ff18a98d4aa");
        player.setDataSource(source);

        player.prepare();;
        player.start();
        player.setOnPreparedListener(new IPlayer.OnPreparedListener() {
            @Override
            public void onPrepared() {

                List<TrackInfo> trackInfos = player.getMediaInfo().getTrackInfos();



                player.setRotateMode(IPlayer.RotateMode.ROTATE_90);

                for (TrackInfo trackInfo : trackInfos) {
                    if(trackInfo.getType() == TrackInfo.Type.TYPE_VOD){
                        if (trackInfo.videoHDRType == VideoHDRType_HDR10) {

                        }


                        int vodHDR = trackInfo.getVideoHDRType();

                        player.setScaleMode(IPlayer.ScaleMode.SCALE_ASPECT_FILL);
                        player.getVideoRotation();
                        player.setRotateMode(IPlayer.RotateMode.ROTATE_90);

                    }
                }

            }
        });
    }
}