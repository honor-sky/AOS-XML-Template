package com.linkagelab.kamasvalidator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class FailFragment : Fragment() {
    companion object {
        fun newInstance(title: String): FailFragment {
            val fragment = FailFragment()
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
        val view = inflater.inflate(R.layout.fragment_fail, container, false)
        val title = arguments?.getString("title") ?: ""
        view.findViewById<TextView>(R.id.textView).text = "$title - Fail 예시"
        return view
    }
}