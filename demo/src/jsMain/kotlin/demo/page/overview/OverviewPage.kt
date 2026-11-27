package demo.page.overview

import demo.API_URL
import demo.DOCS_URL
import demo.SOURCE_URL
import io.github.shijianjs.ktjs.demo.page.DemoPage
import io.github.shijianjs.ktjs.demo.page.Row
import io.github.shijianjs.ktjs.demo.page.SectionBlock
import io.github.shijianjs.ktjs.demo.page.ink
import io.github.shijianjs.ktjs.demo.page.opensInNewTab
import io.github.shijianjs.ktjs.dom.element.invoke
import io.github.shijianjs.ktjs.dom.element.unaryPlus
import io.github.shijianjs.ktjs.dom.i18n.Langs
import io.github.shijianjs.ktjs.dom.i18n.Translations
import io.github.shijianjs.ktjs.dom.i18n.invoke
import web.html.HtmlTagName

/**
 * Landing page: what the library wraps, how it is consumed, where the reference lives.
 *
 * The sections are plain blocks, not components: they have nothing to swap at run time, so a
 * component per section would only add indirection.
 */
internal class OverviewPage : DemoPage() {

    init {
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = DOCS_URL; opensInNewTab() }) { textContent = it.docsLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = API_URL; opensInNewTab() }) { textContent = it.apiLink })
        addLink(overviewTexts.bind(HtmlTagName.a { textContent = ""; href = SOURCE_URL; opensInNewTab() }) { textContent = it.sourceLink })

        val purpose = SectionBlock.NAME { show() }
        overviewTexts.bind(purpose.heading) { textContent = it.purposeHeading }
        val bullets = HtmlTagName.ul {
            List(3) { index -> overviewTexts.bind(+HtmlTagName.li()) { textContent = it.bullets.getOrNull(index).orEmpty() } }
        }
        purpose.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.body }, bullets)

        val worker = SectionBlock.NAME { show() }
        overviewTexts.bind(worker.heading) { textContent = it.workerHeading }
        worker.body.append(
            overviewTexts.bind(HtmlTagName.p()) { textContent = it.workerBody },
            Row.NAME { add(HtmlTagName.code { ink(); textContent = "Monaco.environment = unsafeJso<Environment> { getWorkerUrl = { _, _ -> \"editor.worker.js\" } }" }) },
        )

        val next = SectionBlock.NAME { show() }
        overviewTexts.bind(next.heading) { textContent = it.nextHeading }
        next.body.append(overviewTexts.bind(HtmlTagName.p()) { textContent = it.nextBody })

        body.append(purpose.root, worker.root, next.root)
        overviewTexts {
            val copy = it
            setTitle(copy.title)
            setSummary(copy.summary)
        }
    }

    companion object : OverviewPageDefaultReference() {

        private val overviewEnglish: OverviewTexts = OverviewTexts(
            i18nLang = Langs.EN,
            title = "Overview",
            summary = "A Kotlin/JS wrapper for monaco-editor: typed editor, model and decoration " +
                "declarations, and one place to point monaco at its worker.",
            docsLink = "Documentation",
            sourceLink = "Source repository",
            apiLink = "API reference",
            purposeHeading = "What it wraps",
            body = "monaco's own types name every option and every edit operation, and in JavaScript none of " +
                "them are checked. The wrapper declares them: `Monaco.editor.create` takes a typed " +
                "construction object, decorations are `IModelDeltaDecoration`, markers are `IMarkerData`, " +
                "and a misspelled option is a compile error.",
            bullets = listOf(
                "Monaco.editor — create, setModelLanguage, setTheme, deltaDecorations, setModelMarkers.",
                "Monaco.editor.create(host, options) — one editor over one host element.",
                "Monaco.environment — where the worker script lives, set before the first editor.",
            ),
            workerHeading = "The worker",
            workerBody = "monaco runs its language services in a worker. The wrapper does not bundle one: a " +
                "consumer emits the worker with their bundler and hands monaco its URL through " +
                "`Monaco.environment`. This demo does exactly that — the same three lines work in any " +
                "webpack or Vite project.",
            nextHeading = "Reading order",
            nextBody = "The overview, then the playground: one editor on the left, one wrapper call per " +
                "button on the right, and the Kotlin that ran underneath.",
        )
        private val overviewChinese: OverviewTexts = OverviewTexts(
            i18nLang = Langs.ZH_HANS,
            title = "概览",
            summary = "monaco-editor 的 Kotlin/JS 封装：编辑器、模型、装饰与标记都有类型，worker 的地址也只有一处要配。",
            docsLink = "使用文档",
            sourceLink = "源码仓库",
            apiLink = "API 文档",
            purposeHeading = "它封装了什么",
            body = "monaco 自己的类型给每个选项、每个编辑操作都起了名字，在 JavaScript 里这些名字一个都不检查。封装把" +
                "它们声明出来：`Monaco.editor.create` 收的是有类型的构造对象，装饰是 `IModelDeltaDecoration`，" +
                "标记是 `IMarkerData`，选项拼错就是编译错误。",
            bullets = listOf(
                "Monaco.editor —— create、setModelLanguage、setTheme、deltaDecorations、setModelMarkers。",
                "Monaco.editor.create(host, options) —— 一个宿主元素上建一个编辑器。",
                "Monaco.environment —— worker 脚本在哪里，第一个编辑器之前就要设好。",
            ),
            workerHeading = "worker 怎么来",
            workerBody = "monaco 的语言服务跑在 worker 里。封装本身不打这个包：使用方用自己的打包器产出 worker，" +
                "把地址交给 `Monaco.environment`。这个 demo 就是这么做的——同样的三行在任何 webpack 或 Vite 项目里" +
                "都能照搬。",
            nextHeading = "建议顺序",
            nextBody = "先看概览，再看演练场：左边一个编辑器，右边每个按钮一次封装调用，下面是被执行的那段 Kotlin。",
        )
        private val overviewTexts: Translations<OverviewTexts> = Translations(overviewEnglish, overviewChinese)
    }
}
