package com.example.p9fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.fragment.app.DialogFragment;

public class OptionDialogFragment extends DialogFragment implements View.OnClickListener {

    private Button btnChoose, btnClose;
    private RadioGroup rgOptions;
    private RadioButton rbS1, rbKelompok;
    private OnOptionDialogListener onOptionDialogListener;

    public interface OnOptionDialogListener {
        void onOptionChoosen(String text);
    }

    public void setOnOptionDialogListener(OnOptionDialogListener listener) {
        this.onOptionDialogListener = listener;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_option_dialog, container, false);

        btnChoose = view.findViewById(R.id.btn_choose);
        btnClose = view.findViewById(R.id.btn_close);
        rgOptions = view.findViewById(R.id.rg_options);
        rbS1 = view.findViewById(R.id.rb_s1);
        rbKelompok = view.findViewById(R.id.rb_kelompok);

        btnChoose.setOnClickListener(this);
        btnClose.setOnClickListener(this);

        return view;
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn_close) {
            dismiss();
        } else if (id == R.id.btn_choose) {
            int checkedId = rgOptions.getCheckedRadioButtonId();
            String text = "";

            if (checkedId == R.id.rb_s1) {
                text = rbS1.getText().toString();
            } else if (checkedId == R.id.rb_kelompok) {
                text = rbKelompok.getText().toString();
            }

            if (onOptionDialogListener != null) {
                onOptionDialogListener.onOptionChoosen(text);
            }
            dismiss();
        }
    }
}
