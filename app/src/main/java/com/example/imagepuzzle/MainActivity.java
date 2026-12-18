package com.example.imagepuzzle;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    int[][] ids = {{1, 1, 1}, {1, 1 ,1}, {1, 1, 0}};
    ImageView[][] images;
    Integer[][] imageSources;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        images = new ImageView[3][3];
        imageSources = new Integer[3][3];
        images[0][0] = findViewById(R.id.imageView);
        images[0][1] = (findViewById(R.id.imageView2));
        images[0][2] = (findViewById(R.id.imageView3));
        images[1][0] = (findViewById(R.id.imageView4));
        images[1][1] = (findViewById(R.id.imageView5));
        images[1][2] = (findViewById(R.id.imageView6));
        images[2][0] = (findViewById(R.id.imageView7));
        images[2][1] = (findViewById(R.id.imageView8));
        images[2][2] = (findViewById(R.id.imageView9));

        imageSources[0][0] = (R.drawable.im1);
        imageSources[0][1] = (R.drawable.im2);
        imageSources[0][2] = (R.drawable.im3);
        imageSources[1][0] = (R.drawable.im4);
        imageSources[1][1] = (R.drawable.im5);
        imageSources[1][2] = (R.drawable.im6);
        imageSources[2][0] = (R.drawable.im7);
        imageSources[2][1] = (R.drawable.im8);
        imageSources[2][2] = (R.drawable.square);

        for (int i = 0; i < 3; i++){
            for (int y = 0; y < 3; y++){
                int finalI = i;
                int finalY = y;
                images[i][y].setOnClickListener(
                        new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                if (finalY < 2){
                                    if (ids[finalI][finalY +1] == 0){
                                        ids[finalI][finalY +1] = 1;
                                        ids[finalI][finalY] = 0;
                                        images[finalI][finalY].setImageResource(imageSources[finalI][finalY +1]);
                                        images[finalI][finalY +1].setImageResource(imageSources[finalI][finalY]);
                                        int tempSource = imageSources[finalI][finalY];
                                        imageSources[finalI][finalY] = imageSources[finalI][finalY +1];
                                        imageSources[finalI][finalY +1] = tempSource;
                                    }
                                }
                                if (finalY > 0){
                                    if (ids[finalI][finalY -1] == 0){
                                        ids[finalI][finalY -1] = 1;
                                        ids[finalI][finalY] = 0;
                                        images[finalI][finalY].setImageResource(imageSources[finalI][finalY -1]);
                                        images[finalI][finalY -1].setImageResource(imageSources[finalI][finalY]);
                                        int tempSource = imageSources[finalI][finalY];
                                        imageSources[finalI][finalY] = imageSources[finalI][finalY -1];
                                        imageSources[finalI][finalY -1] = tempSource;
                                    }
                                }
                                if (finalI < 2){
                                    if (ids[finalI +1][finalY] == 0){
                                        ids[finalI +1][finalY] = 1;
                                        ids[finalI][finalY] = 0;
                                        images[finalI][finalY].setImageResource(imageSources[finalI +1][finalY]);
                                        images[finalI +1][finalY].setImageResource(imageSources[finalI][finalY]);
                                        int tempSource = imageSources[finalI][finalY];
                                        imageSources[finalI][finalY] = imageSources[finalI +1][finalY];
                                        imageSources[finalI +1][finalY] = tempSource;
                                    }
                                }
                                if (finalI > 0){
                                    if (ids[finalI -1][finalY] == 0){
                                        ids[finalI -1][finalY] = 1;
                                        ids[finalI][finalY] = 0;
                                        images[finalI][finalY].setImageResource(imageSources[finalI -1][finalY]);
                                        images[finalI -1][finalY].setImageResource(imageSources[finalI][finalY]);
                                        int tempSource = imageSources[finalI][finalY];
                                        imageSources[finalI][finalY] = imageSources[finalI -1][finalY];
                                        imageSources[finalI -1][finalY] = tempSource;
                                    }
                                }
                            }
                        }
                );


            }
        }


    }
}