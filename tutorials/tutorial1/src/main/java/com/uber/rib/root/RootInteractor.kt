package com.uber.rib.root

import com.uber.rib.core.Bundle
import com.uber.rib.core.Interactor
import com.uber.rib.core.RibInteractor
import javax.inject.Inject


/** Coordinates Business Logic for [RootBuilder.RootScope].  */
@RibInteractor
class RootInteractor : Interactor<RootInteractor.RootPresenter, RootRouter>() {

    override fun didBecomeActive(savedInstanceState: Bundle?) {
        super.didBecomeActive(savedInstanceState)
        router.attachLoggedOut()
        // Add attachment logic here (RxSubscriptions, etc.).
    }

    /** Presenter interface implemented by this RIB's view.  */
    interface RootPresenter
}
