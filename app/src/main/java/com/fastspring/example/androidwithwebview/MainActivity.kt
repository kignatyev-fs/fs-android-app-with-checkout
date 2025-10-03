package com.fastspring.example.androidwithwebview

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.browser.customtabs.CustomTabsIntent
import androidx.core.widget.addTextChangedListener
import com.fastspring.example.androidwithwebview.databinding.ActivityMainBinding
import com.fastspring.example.androidwithwebview.fs.FastSpringCheckoutActivity
import com.fastspring.example.androidwithwebview.fs.FsConsts

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding

    private var urlToVisit = FsConsts.checkoutTestURL()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val navController = findNavController(R.id.nav_host_fragment_content_main)
        appBarConfiguration = AppBarConfiguration(navController.graph)
        setupActionBarWithNavController(navController, appBarConfiguration)


        val urlEditor = findViewById<EditText>(R.id.url_to_visit)

        fun setUrl(url: String) {
            urlToVisit = url
            urlEditor.setText(urlToVisit)
        }


        // Listen for changes
        urlEditor.addTextChangedListener { text ->
            val text = text.toString()
            urlToVisit = text
        }

        val buyViaWebViewButton: Button = findViewById(R.id.button_buy_web_view)
        buyViaWebViewButton.setOnClickListener {
            startWebViewActivity( urlToVisit )
        }

        val buyViaCustomTabButton: Button = findViewById(R.id.button_buy_custom_tab)
        buyViaCustomTabButton.setOnClickListener {
            invokeCustomTab( urlToVisit )
        }

        val buyViaBrowser:Button = findViewById(R.id.button_buy_via_browser)
        buyViaBrowser.setOnClickListener {
            invokeBrowser( urlToVisit )
        }

        val buySCellViaBrowserButton: Button = findViewById(R.id.button_supercell_url)
        val buyTestViaBrowserButton: Button = findViewById(R.id.button_set_test_qa_url)
        val buyProdViaBrowserButton: Button = findViewById(R.id.button_set_test_prod_url)
        buySCellViaBrowserButton.setOnClickListener {
            setUrl(FsConsts.checkoutSupercellURL())
        }
        buyTestViaBrowserButton.setOnClickListener {
            setUrl(FsConsts.checkoutTestURL())
        }
        buyProdViaBrowserButton.setOnClickListener {
            setUrl(FsConsts.checkoutProdURL())
        }
    }

    fun startWebViewActivity( url: String ) {
        val intent = Intent(this, FastSpringCheckoutActivity::class.java)
        intent.putExtra("url", url)
        startActivity(intent)
    }

    fun invokeCustomTab( url: String ) {
        val custTabIntent = CustomTabsIntent.Builder()
        .setUrlBarHidingEnabled(true)
            .setShowTitle(true)
            .build();
        custTabIntent.launchUrl(this, Uri.parse(url))
    }

    fun invokeBrowser(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url )).apply {
            // Optional: ensure only browsers handle this
            addCategory(Intent.CATEGORY_BROWSABLE)
        }
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Log.e("MainActivity", "No browser found to handle intent: $intent")
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        return when (item.itemId) {
            R.id.action_settings -> true
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }
}