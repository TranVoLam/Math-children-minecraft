package com.example.math_children_chill;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

// shift + F11: Bookmarks
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

import java.util.Random;


public class Fighting extends AppCompatActivity {

    ConstraintLayout backgroud_fight;
    LinearLayout vitality_enemy;

    TextView user_heart; // Số mạng của người dùng
    int u_heart = 3;  // Số mạng của người dùng (con số)
    boolean yes_or_left; // Đúng hay sai
    int level_number; // Cấp độ để thiết lập backhground
    TextView operator, operand_1, operand_2, operand_3; // Toán tử và toa hạng
    Button number_1, number_2, number_3, number_4, number_5, ok;    // Nút bấm
    Button give_up, help;   // Nút thoát và nút trợ giúp
    int op_1, op_2, result; // Dùng để gắn giá trị cho toán hạng
    int past_number;    // Dùng để tránh toán hạng lặp lại
    ImageView item_1, item_2, item_3;   // Lấy hình ảnh để biểu diễn cho số hạng
    Random random = new Random();   // Lấy ngẫu nhiên số trong phạm vi 5
    int cover_random;   // Dùng để lấy ngẫu nhiên số trong phạm vi 5

    int number = 0;
    // Mảng lưu các địa chỉ hình ảnh trong tệp tài nguyên
    int[] golden_apple = {R.drawable.golden_apple, R.drawable.golden_apple_2, R.drawable.golden_apple_3,
                          R.drawable.golden_apple_4, R.drawable.golden_apple_5};

    int[] diamond = {R.drawable.diamond, R.drawable.diamond_2, R.drawable.diamond_3,
                     R.drawable.diamond_4, R.drawable.diamond_5};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fight);

        Intent fight = getIntent(); // Lấy intent từ MainActivity
        level_number = fight.getIntExtra("level",0);    // Lấy cấp độ từ MainActivity

        user_heart = findViewById(R.id.user_heart);     // Lấy mạng của người dùng
        vitality_enemy = findViewById(R.id.vitality_enemy);     // Lấy layout để thiết lập số mạng của cấp độ

        backgroud_fight = findViewById(R.id.backgroud_fight);   // Lấy layout để thiết lập background riêng cho mỗi cấp độ

        // Set up background to fight
        level_fight();

        operator = findViewById(R.id.operator);     // Lấy toán tử
        operand_1 = findViewById(R.id.operand_1);   // Lấy toán hạng đầu
        operand_2 = findViewById(R.id.operand_2);   // Lấy toán hạng hai
        operand_3 = findViewById(R.id.operand_3);   // Lấy toán hạng 3 (Kết quả)

        // Lấy hình ảnh
        item_1 = findViewById(R.id.item_1);
        item_2 = findViewById(R.id.item_2);
        item_3 = findViewById(R.id.item_3);

        // Lấy các nút bấm
        number_1= findViewById(R.id.number_1);
        number_2= findViewById(R.id.number_2);
        number_3= findViewById(R.id.number_3);
        number_4= findViewById(R.id.number_4);
        number_5= findViewById(R.id.number_5);
        ok= findViewById(R.id.ok);

        // Lấy 2 nút bấm thoát và trợ giúp
        give_up = findViewById(R.id.give_up);
        help = findViewById(R.id.help);

        if (level_number == 1 || level_number == 3) // Thiết lập câu hỏi cho mức 1 và mức 3
        {
            operand_3.setText("?");
            items_1_3();
        } else if (level_number == 2 || level_number == 4) // Thiết lập câu ho cho mức 2 và 4
        {
            operand_2.setText("?");
            items_2_4();
        }
//        else if (level_number == 5)
//        {
//            item_5();
//        }

        // Các nút bấm
        number_1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (level_number == 1 || level_number == 3) {
                    operand_3.setText(number_1.getText());
                    summon();
                } else if (level_number == 2 || level_number == 4) // || level_number == 5
                {
                    operand_2.setText(number_1.getText());
                    summon();
                }
//                else if (level_number == 5)
//                {
//                    operand_1.setText(number_1.getText());
//                    summon();
//                }
            }
        });

        number_2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (level_number == 1 || level_number == 3) {
                    operand_3.setText(number_2.getText());
                    summon();
                } else if (level_number == 2 || level_number == 4) // || level_number == 5
                {
                    operand_2.setText(number_2.getText());
                    summon();
                }
//                else if (level_number == 5)
//                {
//                    operand_1.setText(number_2.getText());
//                    summon();
//                }
            }
        });
        number_3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (level_number == 1 || level_number == 3) {
                    operand_3.setText(number_3.getText());
                    summon();
                } else if (level_number == 2 || level_number == 4) // || level_number == 5
                {
                    operand_2.setText(number_3.getText());
                    summon();
                }
               else if (level_number == 5)
               {
                   operand_1.setText(number_3.getText());
                   summon();
               }
            }
        });

        number_4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (level_number == 1 || level_number == 3) {
                    operand_3.setText(number_4.getText());
                    summon();
                } else if (level_number == 2 || level_number == 4) // || level_number == 5
                {
                    operand_2.setText(number_4.getText());
                    summon();
                }
//                else if (level_number == 5)
//                {
//                    operand_1.setText(number_4.getText());
//                    summon();
//                }
            }
        });

        number_5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (level_number == 1 || level_number == 3) {
                    operand_3.setText(number_5.getText());
                    summon();
                } else if (level_number == 2 || level_number == 4) // || level_number == 5
                {
                    operand_2.setText(number_5.getText());
                    summon();
                }
//                else if (level_number == 5)
//                {
//                    operand_1.setText(number_5.getText());
//                    summon();
//                }
            }
        });

        // Nút xác nhận câu trả lời
        ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                extras();
            }
        });


        // Nút bỏ cuộc
        give_up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LayoutInflater inflater = (LayoutInflater) getSystemService(LAYOUT_INFLATER_SERVICE);
                View popupView = inflater.inflate(R.layout.option,null);    // Chuyển layout option về dạng mã
                int width = RelativeLayout.LayoutParams.WRAP_CONTENT;   // Lấy chiều rộng của RelativeLayout là WRAP_CONTENT
                int height = RelativeLayout.LayoutParams.WRAP_CONTENT;
                final PopupWindow popupWindow = new PopupWindow(popupView,width,height,true);   //  Cửa sổ dùng để hiển thị
                popupWindow.showAtLocation(popupView, Gravity.CENTER, 0, 0);    // Gọi cửa sổ lên
                Button continue_fight = popupView.findViewById(R.id.continue_fight);    // Lấy nút của cửa sổ
                Button give_up_now = popupView.findViewById(R.id.give_up_now);

                continue_fight.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        popupWindow.dismiss();  // Ẩn cửa sổ
                    }
                });

                give_up_now.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        popupWindow.dismiss();
                        Intent end = new Intent(Fighting.this, MainActivity.class);
                        end.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(end);
                    }
                });
            }
        });

        // Nút trợ giúp
        help.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LayoutInflater layoutInflater = (LayoutInflater) getSystemService(LAYOUT_INFLATER_SERVICE);
                View popupview = layoutInflater.inflate(R.layout.help, null);
                int width = LinearLayout.LayoutParams.MATCH_PARENT;
                int height = LinearLayout.LayoutParams.WRAP_CONTENT;
                final PopupWindow popupWindow = new PopupWindow(popupview,width,height,true);
                popupWindow.showAtLocation(popupview,Gravity.CENTER,0,0);

                Button quit = popupview.findViewById(R.id.quit);
                quit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        popupWindow.dismiss();
                    }
                });
            }
        });
    }


    public void summon()    // Triêu hồi nút OK
    {
            ok.setVisibility(View.VISIBLE);
    }

    public void avoid()     // Tránh lặp lại toán hạng
    {
        if (level_number == 1 || level_number == 5)
        {
            while(op_1 == past_number) {
                cover_random = random.nextInt(4);
                op_1 = cover_random + 1;
            }
        }
        if (level_number == 3 || level_number == 2 || level_number == 4)
        {
            while(op_1 == past_number) {
                cover_random = random.nextInt(4)+1;
                op_1 = cover_random +1;
            }
        }
    }


    // Phép toán cho level 1 và level 3. Trả lời cho toán hang 3
    public void items_1_3() {
        if (level_number == 1) {    // level 1 (phép cộng)
            operator.setText("+");      // thiết lập toán tử +
            cover_random = random.nextInt(4);   // Lấy ngẫu nhiên từ 0 -> 3 để lây hình ảnh từ mảng
            op_1 = cover_random + 1;     // Gán toán hạng 1 = số ngẫu nhiên + 1
            avoid();    // Tránh lặp toán hạng 1
            cover_random = random.nextInt(4);   // Ngẫu nhiên tiếp
            op_2 = cover_random + 1;    // Gán toán hạng 2 = số ngẫu nhiên + 1
            while (op_1 + op_2 > 5) {       // Trường hợp tổng > 5 thì ngẫu nhiên lại để lấy lại toán hạng 2
                cover_random = random.nextInt(4);
                op_2 = cover_random + 1;
            }
            item_1.setImageResource(golden_apple[op_1] - 1);    // Thiết lập ảnh cho item 1
            operand_1.setText(String.valueOf(op_1));    // Thiết lập text cho toán hạng 1 (TextView)
            item_2.setImageResource(golden_apple[cover_random]);
            operand_2.setText(String.valueOf(op_2));
            result = op_1 + op_2; // Tổng
            if(yes_or_left) {   // ĐÚng thì thiết lập tổng về lại dấu ?
                operand_3.setText("?");
            }
        }else if (level_number == 3) {  // level 3 (Phép trừ). Tương tự
            operator.setText("-");
            cover_random = random.nextInt(4) +1;    // Vì là số bị trừ. Chạy từ 1 -> 4.
            op_1 = cover_random +1;
            avoid();
            item_1.setImageResource(diamond[cover_random]);
            cover_random = random.nextInt(4);
            op_2 = cover_random + 1;
            while (op_1 - op_2 <= 0)
            {
                cover_random = random.nextInt(4);
                op_2 = cover_random +1;
            }
            operand_1.setText(String.valueOf(op_1));
            item_2.setImageResource(diamond[cover_random]);
            operand_2.setText(String.valueOf(op_2));
            result = op_1 - op_2;
            if(yes_or_left){
                operand_3.setText("?");
            }
        }
    }

    // Phép toán cho level 2 và level 4. Trả lời cho toán hang 2
    public void items_2_4()
    {
        if (level_number == 2)
        {
            operator.setText("+");
            cover_random = random.nextInt(4)+1;
            op_1 = cover_random + 1;
            avoid();
            item_3.setImageResource(golden_apple[cover_random]);
            operand_3.setText(String.valueOf(op_1));
            cover_random = random.nextInt(4);
            op_2 = cover_random + 1;
            while (op_2 >= op_1) {
                cover_random = random.nextInt(4);
                op_2 = cover_random + 1;
            }
            operand_1.setText(String.valueOf(op_2));
            item_1.setImageResource(golden_apple[cover_random]);
            result = op_1 - op_2;
            if(yes_or_left) {
                operand_2.setText("?");
            }
        } else if (level_number == 4) {
            operator.setText("-");
            cover_random = random.nextInt(4) +1;
            op_1 = cover_random +1;
            avoid();
            item_1.setImageResource(diamond[cover_random]);
            operand_1.setText(String.valueOf(op_1));
            cover_random = random.nextInt(4);
            op_2 = cover_random + 1;
            while (op_1 - op_2 <= 0)
            {
                cover_random = random.nextInt(4);
                op_2 = cover_random +1;
            }
            operand_3.setText(String.valueOf(op_2));
            item_3.setImageResource(diamond[cover_random]);
            result = op_1 - op_2;
            if(yes_or_left){
                operand_2.setText("?");
            }
        }
    }

//    public void item_5()
//    {
//        operator.setText("-");
//        cover_random = random.nextInt(4);
//        op_1 = cover_random + 1;
//        avoid();
//        cover_random = random.nextInt(4);
//        op_2 = cover_random + 1;
//        while (op_1 + op_2 > 5) {
//            cover_random = random.nextInt(4);
//            op_2 = cover_random + 1;
//        }
//        item_2.setImageResource(diamond[op_1] - 1);
//        operand_2.setText(String.valueOf(op_1));
//        item_3.setImageResource(diamond[cover_random]);
//        operand_3.setText(String.valueOf(op_2));
//        result = op_1 + op_2;
//        if(yes_or_left) {
//            operand_1.setText("?");
//        }
//    }

//   public void item_5()
//   {
//       if (number % 2 == 0)
//       {
//           operator.setText("+");
//           cover_random = random.nextInt(4)+1;
//           op_1 = cover_random + 1;
//           avoid();
//           operand_3.setText(String.valueOf(op_1));
//           cover_random = random.nextInt(4);
//           op_2 = cover_random + 1;
//           while (op_2 >= op_1) {
//               cover_random = random.nextInt(4);
//               op_2 = cover_random + 1;
//           }
//           operand_1.setText(String.valueOf(op_2));
//           result = op_1 - op_2;
//           if(yes_or_left) {
//               operand_2.setText("?");
//           }
//       } else if (number % 2 != 0) {
//           operator.setText("-");
//           cover_random = random.nextInt(4) +1;
//           op_1 = cover_random +1;
//           avoid();
//           operand_1.setText(String.valueOf(op_1));
//           cover_random = random.nextInt(4);
//           op_2 = cover_random + 1;
//           while (op_1 - op_2 <= 0)
//           {
//               cover_random = random.nextInt(4);
//               op_2 = cover_random +1;
//           }
//           operand_3.setText(String.valueOf(op_2));
//           result = op_1 - op_2;
//           if(yes_or_left){
//               operand_2.setText("?");
//           }
//       }
//       number++;
//   }
    // Set the background and answers can be choose to each level
    public void level_fight()
    {
        if (level_number == 1) // Addition by images
        {
        }
        else if(level_number == 2) // Addition by numbers
        {
            backgroud_fight.setBackgroundResource(R.drawable.fight_level_2);
        } else if (level_number == 3) // Subtraction by images
        {
            backgroud_fight.setBackgroundResource(R.drawable.fight_level_3);
        } else if (level_number == 4) // Subtraction by numbers
        {
            backgroud_fight.setBackgroundResource(R.drawable.fight_level_4);
        } else if (level_number == 5)
        {
            backgroud_fight.setBackgroundResource(R.drawable.final_fight);
        }
    }

    // Avoid duplicate the number with the previous number


    public void extras()
    {
        health_point();
        past_number = op_1;
        if (u_heart == 0) // Tránh trường hợp tim dưới 0
        {
            ok.setVisibility(View.INVISIBLE);
        }
        if (vitality_enemy.getChildCount() > 0) {
            if (yes_or_left) {
                if (level_number == 1 || level_number == 3) { //level 1 and level 3
                    operand_3.setTextColor(getColor(R.color.green));
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            operand_3.setTextColor(getColor(R.color.WhiteSmoke));
                        }
                    }, 1000);
                    ok.setVisibility(View.INVISIBLE);
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            items_1_3();
                        }
                    }, 1100);
                } else if (level_number == 2 || level_number == 4) // || level_number == 5
                {
                    operand_2.setTextColor(getColor(R.color.green));
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            operand_2.setTextColor(getColor(R.color.WhiteSmoke));
                        }
                    }, 1000);
                    ok.setVisibility(View.INVISIBLE);
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (level_number == 2 || level_number == 4)
                            {
                                items_2_4();
                            } else
                            {
//                                item_5();
                            }
                        }
                    }, 1100);
                }
//                else if (level_number == 5)
//                {
//                    operand_1.setTextColor(getColor(R.color.green));
//                    new Handler().postDelayed(new Runnable() {
//                        @Override
//                        public void run() {
//                            operand_1.setTextColor(getColor(R.color.WhiteSmoke));
//                        }
//                    }, 1000);
//                    ok.setVisibility(View.INVISIBLE);
//                    new Handler().postDelayed(new Runnable() {
//                        @Override
//                        public void run() {
//                            item_5();
//                        }
//                    }, 1100);
//                }
            } else  {
                if (level_number == 2 || level_number == 4) //  || level_number == 5
                {
                    operand_2.setTextColor(getColor(R.color.red));
                    new Handler().postDelayed(new Runnable() {
                        @Override
                         public void run() {
                            operand_2.setTextColor(getColor(R.color.WhiteSmoke));
                        }
                        }, 1100);
                    } else if (level_number == 1 || level_number == 3)
                 {
                    operand_3.setTextColor(getColor(R.color.red));
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            operand_3.setTextColor(getColor(R.color.WhiteSmoke));
                        }
                    }, 1100);
                    }
//                else if (level_number == 5)
//                {
//                    operand_1.setTextColor(getColor(R.color.red));
//                    new Handler().postDelayed(new Runnable() {
//                        @Override
//                        public void run() {
//                            operand_1.setTextColor(getColor(R.color.WhiteSmoke));
//                        }
//                    }, 1100);
//                }
                }
            }
        show();
        }

    // slow motion time to end
    public void delay()
    {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent end = new Intent(Fighting.this, option_end_game.class);
                end.putExtra("level", level_number);
                if (vitality_enemy.getChildCount() == 0)
                {
                    end.putExtra("win", true);
                }
                end.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(end);
            }
        }, 1100);
    }

    // Check result is yes or not
    public void health_point()
    {
        if
        ((Integer.parseInt(operand_3.getText().toString()) == result && level_number == 1)
        || (Integer.parseInt(operand_3.getText().toString()) == result && level_number == 3)
        || (Integer.parseInt(operand_2.getText().toString()) == result && level_number == 2)
        || (Integer.parseInt(operand_2.getText().toString()) == result && level_number == 4)
//        || (Integer.parseInt(operand_1.getText().toString()) == result && level_number == 5)
        || (Integer.parseInt(operand_1.getText().toString()) == result && level_number == 5)
        )

        {
            yes_or_left = true;
        } else {
            yes_or_left = false;
        }
        if(!yes_or_left) {
            u_heart --;
            user_heart.setText(String.valueOf(u_heart));
            } else
        {
            vitality_enemy.removeViewAt(0);
        }
        if (u_heart == 0 || vitality_enemy.getChildCount() == 0) {
            delay();
        }
    }
    public void show()
    {
        LayoutInflater layoutInflater = (LayoutInflater) getSystemService(LAYOUT_INFLATER_SERVICE);
        View view = layoutInflater.inflate(R.layout.comment,null);
        int width = ViewGroup.LayoutParams.MATCH_PARENT;
        int height = ViewGroup.LayoutParams.WRAP_CONTENT;
        PopupWindow popupWindow = new PopupWindow(view,width,height,false);
        TextView good_or_bad = view.findViewById(R.id.good_bad);
        good_or_bad.setTextSize(60);
        if(!yes_or_left)
        {
            if(u_heart > 0)
            {
                good_or_bad.setText("LẠI NÈO! \uD83D\uDE1C");
                good_or_bad.setTextColor(getColor(R.color.red));
            } else {
                good_or_bad.setText("HẾT TIM ÒI \uD83D\uDE23");
                good_or_bad.setTextColor(getColor(R.color.red));
            }
        } else{
            good_or_bad.setText("GIỎI NHA! \uD83E\uDD29");
        }
        popupWindow.showAtLocation(view,Gravity.TOP,0,150);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                popupWindow.dismiss();
            }
            }, 1000);
    }
}

