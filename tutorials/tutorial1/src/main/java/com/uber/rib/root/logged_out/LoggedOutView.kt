/*
 * Copyright (C) 2017. Uber Technologies
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.uber.rib.root.logged_out

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import com.jakewharton.rxbinding2.view.RxView
import com.uber.rib.tutorial1.R
import io.reactivex.Observable
import io.reactivex.functions.Function

/** Top level view for [LoggedOutBuilder.LoggedOutScope].  */
class LoggedOutView @JvmOverloads constructor(
    context: Context?,
    attrs: AttributeSet? = null,
    defStyle: Int = 0
) : LinearLayout(context, attrs, defStyle), LoggedOutInteractor.LoggedOutPresenter {

    override fun loginName(): Observable<String?>? {
        return RxView.clicks(findViewById<View?>(R.id.login_button))
            .map<String?>(
                Function<Any?, String?> {
                    val textView = findViewById<View?>(R.id.edit_text) as TextView
                    textView.text.toString()
                })
    }
}
