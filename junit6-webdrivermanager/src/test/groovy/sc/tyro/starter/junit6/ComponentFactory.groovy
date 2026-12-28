package sc.tyro.starter.junit6

import sc.tyro.core.component.Form

import static sc.tyro.core.Tyro.$

class ComponentFactory {
    static Form getForm() {
        $('form') as sc.tyro.bundle.html5.Form
    }
}
