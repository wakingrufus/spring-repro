package example

import org.springframework.beans.factory.BeanRegistrarDsl

class BeanDslOne : BeanRegistrarDsl({
    registerBean<BeanOne>()
})