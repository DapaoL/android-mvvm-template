package com.ferhatozcelik.androidmvvmtemplate.ui.activitys

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import com.ferhatozcelik.androidmvvmtemplate.R
import com.ferhatozcelik.androidmvvmtemplate.databinding.ActivityMainBinding
import com.ferhatozcelik.androidmvvmtemplate.ui.base.BaseActivity
import com.ferhatozcelik.androidmvvmtemplate.ui.fragments.detail.DetailFragment
import com.ferhatozcelik.androidmvvmtemplate.ui.fragments.home.HomeFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity<ActivityMainBinding>(ActivityMainBinding::inflate) {
    private val TAG = MainActivity::class.java.simpleName

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(TAG, "onCreate()")


        // 默认加载首页
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, HomeFragment())
            .commit()

        binding.apply {
            bottomNav.itemRippleColor = null
            bottomNav.setOnItemSelectedListener {
                when (it.itemId) {
                    R.id.tab_home -> {
                        switch1(HomeFragment())
                    }

                    R.id.tab_msg -> {
                        switch1(DetailFragment())
                    }

                    R.id.tab_mine -> {

                    }

                }
                true
            }

        }

    }

    private fun switch1(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, fragment)
            .commit()
    }

    private fun switch(target: Fragment) {
        val transaction = supportFragmentManager.beginTransaction()

        listOf(HomeFragment(), DetailFragment()).forEach {
            if (it.isAdded) transaction.hide(it)
        }

        if (target.isAdded) {
            transaction.show(target)
        } else {
            transaction.add(R.id.nav_host_fragment, target)
        }

        transaction.commit()
    }

}