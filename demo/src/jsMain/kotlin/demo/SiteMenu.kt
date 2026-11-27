package demo

import demo.page.overview.OverviewPage
import demo.page.playground.PlaygroundPage
import io.github.shijianjs.ktjs.demo.nav.DemoMenu
import io.github.shijianjs.ktjs.demo.nav.Entry
import io.github.shijianjs.ktjs.demo.nav.Group
import io.github.shijianjs.ktjs.dom.element.invoke

object SiteMenu {

    /** The monaco-editor version this demo is built against; the navbar shows it under the site name. */
    const val VERSION: String = "0.57.0"

    /** The documentation site; its pages describe the very demo next to it. */
    const val DOCS_URL: String = "https://shijianjs.github.io/ktjs-monaco-editor/"

    /** Dokka reference assembled by `pagesSite` next to the demo. */
    const val API_URL: String = "https://shijianjs.github.io/ktjs-monaco-editor/api/"

    /** Source repository, linked from the navbar's link menu. */
    const val SOURCE_URL: String = "https://github.com/shijianjs/ktjs-monaco-editor"

    /** Group ids; `SiteTexts.groupTitles` is keyed by these. */
    object Groups {
        const val EXAMPLES: String = "examples"
        const val START: String = "start"
    }

    /** Page ids; the router keys pages by them, `SiteTexts.pageTitles` is keyed by these. */
    object Pages {
        const val OVERVIEW: String = "overview"
        const val PLAYGROUND: String = "playground"
    }

    private val start: Group = Group(Groups.START, "lucide:sparkles")

    private val examples: Group = Group(Groups.EXAMPLES, "lucide:play")

    /**
     * The site: one entry per page. Adding a page means one entry here and its titles in
     * [SiteTexts]; the sidebar, the breadcrumb and the router all derive from this list.
     */
    val menu: DemoMenu = DemoMenu(
        listOf(
            Entry(Pages.OVERVIEW, start, "lucide:sparkles") { OverviewPage.NAME() },
            Entry(Pages.PLAYGROUND, examples, "lucide:square-terminal") { PlaygroundPage.NAME() },
        ),
    )
}
