package com.example.myapplication.utils

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import com.example.myapplication.R


class ProgressDialog() {
    private lateinit var dialog: Dialog
    @SuppressLint("ResourceAsColor")
    constructor(context: Context) : this() {
        dialog = Dialog(context, R.style.RoundedCornersDialogForProgress)
        dialog.setContentView(R.layout.porgess_dialog)
        dialog.setCancelable(false)
    }

    private fun show() {
        if (!dialog.isShowing)
            dialog.show()
    }

    private fun dismiss() {
        if (dialog.isShowing)
            dialog.dismiss()
    }

    fun setLoading(isLoading: Boolean) {
        if (isLoading)
            show()
        else
            dismiss()
    }
}