package com.kimikevin.oneuicalculator;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import com.kimikevin.oneuicalculator.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity{
    private ActivityMainBinding binding;
    private boolean lastNumeric = false;
    private boolean lastDot = false;
    private ClickHandler handler;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

       ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new OnApplyWindowInsetsListener() {
           @NonNull
           @Override
           public WindowInsetsCompat onApplyWindowInsets(@NonNull View v, @NonNull WindowInsetsCompat insets) {
               Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
               v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
               return insets;
           }
       });

       binding = DataBindingUtil.setContentView(this, R.layout.activity_main);
       handler = new ClickHandler(this);
       binding.setHandler(handler);
    }

    public class ClickHandler {
        Context context;

        public ClickHandler(Context context) {
            this.context = context;
        }

        public void onDigit(View view) {
            binding.tvInput.append(((Button) view).getText());
            lastNumeric = true;
            lastDot = false;
        }

        public void onClear(View view) {
            binding.tvInput.setText("");
        }

        public void onDecimalPoint(View view) {
            if (lastNumeric && !lastDot) {
                binding.tvInput.append(".");
                lastNumeric = false;
                lastDot = true;
            }
        }

        public void onOperator(View view) {
            String inputText = binding.tvInput.getText().toString();
            if (lastNumeric && !isOperatorAdded(inputText)) {
                binding.tvInput.append(((Button) view).getText().toString());
                lastNumeric = false;
                lastDot = false;
            }
        }

        public void onEqual(View view) {
            if (lastNumeric) {
                String tvValue = binding.tvInput.getText().toString();
                String prefix = "";
                try {
                    if (tvValue.startsWith("-")){
                        prefix = "-";
                        tvValue = tvValue.substring(1);
                    }

                    if (tvValue.contains("-")) {
                        String[] splitValue = tvValue.split("-");

                        String one = splitValue[0];
                        String two = splitValue[1];

                        if (!(prefix.isEmpty())){
                            one = prefix + one;
                        }

                        double result = Double.parseDouble(one) - Double.parseDouble(two);
                        binding.tvInput.setText(removeZeroAfterDot(String.valueOf(result)));
                    } else if (tvValue.contains("+")) {
                        String[] splitValue = tvValue.split("`+`");
                        
                        String one = splitValue[0];
                        String two = splitValue[1];

                        if (!(prefix.isEmpty())){
                            one = prefix + one;
                        }

                        double result = Double.parseDouble(one) + Double.parseDouble(two);
                        binding.tvInput.setText(removeZeroAfterDot(String.valueOf(result)));
                    } else if (tvValue.contains("/")) {
                        String[] splitValue = tvValue.split("/");
                        
                        String one = splitValue[0];
                        String two = splitValue[1];
                        
                        if (!(prefix.isEmpty())) {
                            one = prefix + one;
                        }
                        
                        double result = Double.parseDouble(one) / Double.parseDouble(two);
                        binding.tvInput.setText(removeZeroAfterDot(String.valueOf(result)));
                    } else if (tvValue.contains("*")) {
                        String[] splitValue = tvValue.split("`*`");

                        String one = splitValue[0];
                        String two = splitValue[1];

                        if (!(prefix.isEmpty())) {
                            one = prefix + one;
                        }

                        double result = Double.parseDouble(one) * Double.parseDouble(two);
                        binding.tvInput.setText(removeZeroAfterDot(String.valueOf(result)));
                    } else if (tvValue.contains("%")) {
                        String[] splitValue = tvValue.split("%");

                        String one = splitValue[0];
                        String two = splitValue[1];

                        if (!(prefix.isEmpty())) {
                            one = prefix + one;
                        }

                        double result = Double.parseDouble(one) % Double.parseDouble(two);
                        binding.tvInput.setText(removeZeroAfterDot(String.valueOf(result)));
                    }
                } catch (ArithmeticException error) {
                    error.printStackTrace();
                }
            }
        }

        private String removeZeroAfterDot(String result) {
            String value = result;
            if (result.contains(".0")) {
                value = result.substring(0, result.length() - 2);
            }
            return value;
        }

        private boolean isOperatorAdded(String value) {
            if (value.startsWith("-"))
            return false;
            else {
                return value.contains("/")
                        || value.contains("*")
                        || value.contains("+")
                        || value.contains("-");
            }
        }
    }
}