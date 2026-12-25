
package com.example.kalkulator;
import android.os.Bundle;
import android.widget.Button;
import
        android.widget.EditText;
import
        android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView resultField;
    EditText numberField;
    TextView operationField;
    Double operand = null;
    String lastOperation = "=";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        resultField    = findViewById(R.id.resultField);
        numberField    = findViewById(R.id.numberField);
        operationField = findViewById(R.id.operationField);

        int[] digitIds = {R.id.n0, R.id.n1, R.id.n2, R.id.n3, R.id.n4,
                R.id.n5, R.id.n6, R.id.n7, R.id.n8, R.id.n9};
        for (int id : digitIds) {
            findViewById(id).setOnClickListener(v -> onNumberClick(((Button)
                    v).getText().toString()));
        }

        findViewById(R.id.comma).setOnClickListener(v -> onNumberClick(","));

        findViewById(R.id.add).setOnClickListener(v ->
                onOperationClick("+"));
        findViewById(R.id.sub).setOnClickListener(v -> onOperationClick("- "));
                findViewById(R.id.mul).setOnClickListener(v ->
                        onOperationClick("*"));
        findViewById(R.id.div).setOnClickListener(v ->
                onOperationClick("/"));
        findViewById(R.id.eq ).setOnClickListener(v ->
                onOperationClick("="));

        // Дополнительные функции  
        findViewById(R.id.btnClear).setOnClickListener(v ->
        {             operand = null;             lastOperation =
                "=";             numberField.setText("");
            resultField.setText("");
            operationField.setText("");
        });
        findViewById(R.id.btnPlusMinus).setOnClickListener(v ->
        {
            String s = numberField.getText().toString();
            if (!s.isEmpty()) {
                if (s.startsWith("-")) s =
                        s.substring(1);
                else s = "-" + s;
                numberField.setText(s);
            }
        });

        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            String s = numberField.getText().toString().replace(',',
                    '.');             if (!s.isEmpty()) {                 try {
                double val = Double.parseDouble(s) / 100.0;
                numberField.setText(String.valueOf(val).replace('.',
                        ','));
            } catch (NumberFormatException ignored) {}
            }
        });

        findViewById(R.id.btnSqrt).setOnClickListener(v -> {
            String s = numberField.getText().toString().replace(',',
                    '.');             if (!s.isEmpty()) {                 try {
                double val = Double.parseDouble(s);
                if (val < 0) {
                    resultField.setText("Ошибка");
                } else {
                    numberField.setText(String.valueOf(Math.sqrt(val)).replace('.', ','));
                }
            } catch (NumberFormatException ignored) {}
            }
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putString("OPERATION", lastOperation);
        if (operand != null) outState.putDouble("OPERAND", operand);
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState)


    {
        super.onRestoreInstanceState(savedInstanceState);
        lastOperation = savedInstanceState.getString("OPERATION");
        operand = savedInstanceState.getDouble("OPERAND");
        resultField.setText(operand.toString());
        operationField.setText(lastOperation);
    }
    public void onNumberClick(String number) {
        if (number.equals(",")) {
            if (numberField.getText().toString().contains(","))
                return;             if (numberField.getText().toString().isEmpty()) {
                numberField.append("0,");                 return;
            }
        }
        numberField.append(number);
    }
    public void onOperationClick(String op) {
        String number = numberField.getText().toString();
        if (number.length() > 0) {
            number = number.replace(',', '.');
            try {
                performOperation(Double.valueOf(number), op);
            } catch (NumberFormatException nfe) {
                numberField.setText("");
            }
        }
        lastOperation = op;
        operationField.setText(lastOperation);
    }
    private void performOperation(Double number, String operation)
    {         if (operand == null) {             operand = number;
    } else {
        if (lastOperation.equals("=")) {
            lastOperation = operation;
        }
        switch (lastOperation) {
            case "=":
                operand = number;
                break;                 case "/":
                if (number == 0) operand =
                        0.0;                     else operand /= number;
                break;                 case "*":
                operand *= number;                     break;
            case "+":                     operand += number;
                break;                 case "-":
                operand -= number;                     break;
        }
    }
        resultField.setText(operand.toString().replace('.', ','));
        numberField.setText("");
    }
}  