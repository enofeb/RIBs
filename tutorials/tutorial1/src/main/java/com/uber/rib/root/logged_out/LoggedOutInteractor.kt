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

import android.util.Log
import com.uber.rib.core.Bundle
import com.uber.rib.core.Interactor
import com.uber.rib.core.RibInteractor
import io.reactivex.Observable
import io.reactivex.functions.Consumer
import javax.inject.Inject

/** Coordinates Business Logic for [LoggedOutScope].  */
@RibInteractor
class LoggedOutInteractor : Interactor<LoggedOutInteractor.LoggedOutPresenter, LoggedOutRouter>() {

    @set:Inject
    lateinit var presenter: LoggedOutPresenter

    override fun didBecomeActive(savedInstanceState: Bundle?) {
        super.didBecomeActive(savedInstanceState)
        presenter
            ?.loginName()
            ?.subscribe(
                object : Consumer<String?> {
                    @Throws(Exception::class)
                    override fun accept(t: String?) {
                        //  Log.d("MOO", t)
                        Log.e("ECCO",t.toString())
                    }
                },
                {

                }
            )
    }

    /** Presenter interface implemented by this RIB's view.  */
    interface LoggedOutPresenter {
        fun loginName(): Observable<String?>?
    }
}
