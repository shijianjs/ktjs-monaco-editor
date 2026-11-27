package demo

import io.github.shijianjs.ktjs.dom.attribute.Attribute
import io.github.shijianjs.ktjs.dom.attribute.dataBooleanAttribute
import web.html.HTMLElement

/**
 * The `data-*` hooks this demo writes, each declared once.
 *
 * A `dataset["name"]` call site spells the name again, where a typo compiles and silently
 * selects nothing. Here the name exists once and the call site is a typed assignment.
 */

/** Marks the element holding the call output. */
val HTMLElement.dataCallAttr: Attribute<Boolean>
    get() = dataBooleanAttribute("call")

/** Marks the editor mount point. */
val HTMLElement.dataEditorAttr: Attribute<Boolean>
    get() = dataBooleanAttribute("editor")

/** Marks the element holding the run output. */
val HTMLElement.dataOutputAttr: Attribute<Boolean>
    get() = dataBooleanAttribute("output")
