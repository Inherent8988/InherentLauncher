package com.tungsten.fcl.fragment

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.text.util.Linkify
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.tungsten.fcl.R
import com.tungsten.fcl.activity.SplashActivity

/**
 * InherentLauncher welcome screens, shown right after the system splash on the launcher
 * background. Three white-on-background pages with a white "Next" button; the last one
 * hands control back to [SplashActivity] which continues the normal startup.
 */
class IntroFragment : Fragment() {

    private var page = 0
    private lateinit var text: TextView
    private lateinit var next: Button

    private val pages = intArrayOf(
        R.string.intro_page_1,
        R.string.intro_page_2,
        R.string.intro_page_3
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val ctx = requireContext()
        val density = resources.displayMetrics.density
        fun dp(v: Int) = (v * density).toInt()

        text = TextView(ctx).apply {
            setTextColor(Color.WHITE)
            setLinkTextColor(Color.WHITE)
            textSize = 20f
            gravity = Gravity.CENTER
            movementMethod = LinkMovementMethod.getInstance()
        }
        next = Button(ctx).apply {
            setText(R.string.intro_next)
            isAllCaps = false
            setTextColor(Color.BLACK)
            background = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = dp(8).toFloat()
            }
            setOnClickListener { onNext() }
        }

        val root = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(32), dp(16), dp(32), dp(16))
            addView(
                text,
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
                )
            )
            addView(
                next,
                LinearLayout.LayoutParams(dp(160), dp(48)).apply { topMargin = dp(24) }
            )
        }
        page = savedInstanceState?.getInt("page") ?: 0
        showPage()
        return root
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("page", page)
    }

    private fun showPage() {
        text.setText(pages[page])
        Linkify.addLinks(text, Linkify.WEB_URLS)
    }

    private fun onNext() {
        if (page < pages.size - 1) {
            page++
            showPage()
        } else {
            (activity as? SplashActivity)?.onIntroFinished()
        }
    }
}
