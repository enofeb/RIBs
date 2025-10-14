package com.uber.rib.root

import com.uber.rib.core.ViewRouter
import com.uber.rib.root.logged_out.LoggedOutBuilder

/** Adds and removes children of [RootBuilder.RootScope].  */
class RootRouter internal constructor(
    view: RootView,
    interactor: RootInteractor,
    component: RootBuilder.Component,
    val loggedOutBuilder: LoggedOutBuilder
) : ViewRouter<RootView, RootInteractor>(view, interactor, component) {

    fun attachLoggedOut() {
        val loggedOutRouter = loggedOutBuilder.build(view)
        attachChild(loggedOutRouter)
        view.addView(loggedOutRouter.view)
    }
}