package com.linkagelab.kamasvalidator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class PassFragment : Fragment() {
    companion object {
        fun newInstance(title: String): PassFragment {
            val fragment = PassFragment()
            val args = Bundle()
            args.putString("title", title)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_pass, container, false)
        val title = arguments?.getString("title") ?: ""
        view.findViewById<TextView>(R.id.textView).text = "$title - Pass 예시"
        return view
    }
}